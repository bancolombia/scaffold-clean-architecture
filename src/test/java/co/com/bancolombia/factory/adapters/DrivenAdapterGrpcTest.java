package co.com.bancolombia.factory.adapters;

import static co.com.bancolombia.TestUtils.assertFileContains;
import static co.com.bancolombia.TestUtils.assertFilesExistsInDir;
import static co.com.bancolombia.TestUtils.createTask;
import static co.com.bancolombia.TestUtils.deleteStructure;
import static co.com.bancolombia.TestUtils.getTask;
import static co.com.bancolombia.TestUtils.getTestDir;
import static co.com.bancolombia.TestUtils.setupProject;
import static org.junit.jupiter.api.Assertions.assertFalse;

import co.com.bancolombia.exceptions.CleanException;
import co.com.bancolombia.task.GenerateDrivenAdapterTask;
import co.com.bancolombia.task.GenerateStructureTask;
import co.com.bancolombia.task.GenerateStructureTask.ProjectType;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import org.gradle.api.Project;
import org.gradle.testfixtures.ProjectBuilder;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;

class DrivenAdapterGrpcTest {
  private static final String TEST_DIR = getTestDir(DrivenAdapterGrpcTest.class);
  private static final String MODULE_DIR =
      TEST_DIR + "/infrastructure/driven-adapters/grpc-consumer/";
  private static final String JAVA_DIR =
      MODULE_DIR + "src/main/java/co/com/bancolombia/grpc/consumer/";

  @AfterEach
  void tearDown() {
    deleteStructure(Path.of(TEST_DIR));
  }

  @ParameterizedTest
  @EnumSource(
      value = ProjectType.class,
      names = {"IMPERATIVE", "REACTIVE"})
  void shouldGenerateGrpcDrivenAdapter(ProjectType type) throws IOException, CleanException {
    // Act
    generateGrpcAdapter(type);

    // Assert
    assertFilesExistsInDir(
        MODULE_DIR,
        "build.gradle",
        "src/main/java/co/com/bancolombia/grpc/consumer/GrpcConsumerAdapter.java",
        "src/main/java/co/com/bancolombia/grpc/consumer/config/GrpcClientConfig.java",
        "src/main/proto/consumer.proto",
        "src/test/java/co/com/bancolombia/grpc/consumer/GrpcConsumerAdapterTest.java");
  }

  @ParameterizedTest
  @EnumSource(
      value = ProjectType.class,
      names = {"IMPERATIVE", "REACTIVE"})
  void shouldGenerateBuildGradleWithProtobufPlugin(ProjectType type)
      throws IOException, CleanException {
    // Act
    generateGrpcAdapter(type);

    // Assert
    assertFileContains(
        MODULE_DIR + "build.gradle",
        "com.google.protobuf",
        "spring-boot-starter-grpc-client",
        "protobuf {");
  }

  @ParameterizedTest
  @EnumSource(
      value = ProjectType.class,
      names = {"IMPERATIVE", "REACTIVE"})
  void shouldGenerateProtoFile(ProjectType type) throws IOException, CleanException {
    // Act
    generateGrpcAdapter(type);

    // Assert
    assertFileContains(
        MODULE_DIR + "src/main/proto/consumer.proto",
        "syntax = \"proto3\"",
        "service CustomService",
        "package grpc;",
        "java_package = \"co.com.bancolombia.grpc.consumer\"",
        "rpc getById");
  }

  @ParameterizedTest
  @EnumSource(
      value = ProjectType.class,
      names = {"IMPERATIVE", "REACTIVE"})
  void shouldGenerateAdapterAndNamedChannelConfig(ProjectType type)
      throws IOException, CleanException {
    // Act
    generateGrpcAdapter(type);

    // Assert
    assertFileContains(JAVA_DIR + "GrpcConsumerAdapter.java", "public class GrpcConsumerAdapter");
    assertFileContains(JAVA_DIR + "config/GrpcClientConfig.java", "createChannel(CHANNEL_NAME)");
  }

  @ParameterizedTest
  @EnumSource(
      value = ProjectType.class,
      names = {"IMPERATIVE", "REACTIVE"})
  void shouldAddGrpcClientConfigToProperties(ProjectType type) throws IOException, CleanException {
    // Act
    generateGrpcAdapter(type);

    // Assert
    assertFileContains(
        TEST_DIR + "/applications/app-service/src/main/resources/application.yaml",
        "grpc:",
        "channel:",
        "example-service:",
        "target:",
        "static://localhost:9090",
        "default:",
        "deadline:");
  }

  @Test
  void shouldGenerateBlockingAdapterForImperativeProjects() throws IOException, CleanException {
    // Act
    generateGrpcAdapter(ProjectType.IMPERATIVE);

    // Assert
    assertFileContains(
        JAVA_DIR + "GrpcConsumerAdapter.java",
        "CustomServiceGrpc.CustomServiceBlockingStub",
        "public String getById(String id)");
    assertFileContains(JAVA_DIR + "config/GrpcClientConfig.java", "newBlockingStub(");
    assertFalse(
        Files.readString(Path.of(MODULE_DIR + "build.gradle")).contains("io.projectreactor"),
        "Imperative gRPC consumer must not depend on Reactor");
  }

  @Test
  void shouldGenerateNonBlockingAdapterForReactiveProjects() throws IOException, CleanException {
    // Act
    generateGrpcAdapter(ProjectType.REACTIVE);

    // Assert
    assertFileContains(
        JAVA_DIR + "GrpcConsumerAdapter.java",
        "CustomServiceGrpc.CustomServiceStub",
        "public Mono<String> getById(String id)",
        "ClientResponseObserver");
    assertFileContains(JAVA_DIR + "config/GrpcClientConfig.java", "newStub(");
    assertFileContains(
        MODULE_DIR + "build.gradle",
        "io.projectreactor:reactor-core",
        "io.projectreactor:reactor-test");
    assertFileContains(
        MODULE_DIR + "src/test/java/co/com/bancolombia/grpc/consumer/GrpcConsumerAdapterTest.java",
        "StepVerifier");
  }

  private void generateGrpcAdapter(ProjectType type) throws IOException, CleanException {
    deleteStructure(Path.of(TEST_DIR));
    Project project = setupProject(DrivenAdapterGrpcTest.class, GenerateStructureTask.class);

    GenerateStructureTask taskStructure = getTask(project, GenerateStructureTask.class);
    taskStructure.setType(type);
    taskStructure.execute();

    ProjectBuilder.builder()
        .withName("app-service")
        .withProjectDir(new File(TEST_DIR + "/applications/app-service"))
        .withParent(project)
        .build();

    GenerateDrivenAdapterTask task = createTask(project, GenerateDrivenAdapterTask.class);
    task.setType("GRPC");
    task.execute();
  }
}
