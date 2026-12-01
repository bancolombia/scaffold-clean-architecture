package co.com.bancolombia.factory;

import static co.com.bancolombia.Constants.MainFiles.APPLICATION_PROPERTIES;
import static co.com.bancolombia.TestUtils.deleteStructure;
import static co.com.bancolombia.TestUtils.getTask;
import static co.com.bancolombia.TestUtils.getTestDir;
import static co.com.bancolombia.TestUtils.setupProject;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.atLeastOnce;
import static org.mockito.Mockito.lenient;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import co.com.bancolombia.exceptions.CleanException;
import co.com.bancolombia.exceptions.ValidationException;
import co.com.bancolombia.models.Release;
import co.com.bancolombia.task.GenerateStructureTask;
import co.com.bancolombia.utils.FileUtils;
import co.com.bancolombia.utils.Utils;
import co.com.bancolombia.utils.operations.ExternalOperations;
import co.com.bancolombia.utils.operations.LookupResult;
import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.time.OffsetDateTime;
import org.gradle.api.Project;
import org.gradle.internal.logging.text.StyledTextOutput;
import org.gradle.testfixtures.ProjectBuilder;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class ModuleBuilderTest {
  private static final String TEST_DIR = getTestDir(ModuleBuilderTest.class);
  private ModuleBuilder builder;
  @Mock private StyledTextOutput styledTextOutput;
  @Mock private ExternalOperations operations;

  @BeforeEach
  void setup() throws IOException, CleanException {
    lenient().when(operations.findLatestPluginVersion()).thenReturn(LookupResult.notFound("test"));
    lenient().when(operations.findLatestGradleVersion()).thenReturn(LookupResult.notFound("test"));
    lenient()
        .when(operations.findGradleDistributionSha256(anyString(), anyString()))
        .thenReturn(LookupResult.notFound("test"));
    lenient()
        .when(operations.findLatestDependency(any()))
        .thenReturn(LookupResult.notFound("test"));
    lenient()
        .when(operations.findLatestGradlePlugin(any()))
        .thenReturn(LookupResult.notFound("test"));
    deleteStructure(Path.of(TEST_DIR));
    Project project = setupProject(ModuleBuilderTest.class, GenerateStructureTask.class);

    GenerateStructureTask taskStructure = getTask(project, GenerateStructureTask.class);
    taskStructure.setType(GenerateStructureTask.ProjectType.IMPERATIVE);
    taskStructure.execute();

    ProjectBuilder.builder()
        .withName("app-service")
        .withProjectDir(new File(TEST_DIR + "/applications/app-service"))
        .withParent(project)
        .build();

    builder = new ModuleBuilder(project, operations);
    builder.setStyledLogger(styledTextOutput);
  }

  @AfterAll
  static void tearDown() {
    deleteStructure(Path.of(TEST_DIR));
  }

  private void setupMocks() {
    when(styledTextOutput.style(any())).thenReturn(styledTextOutput);
    when(styledTextOutput.append(any())).thenReturn(styledTextOutput);
  }

  @Test
  void shouldAppendProperties() throws IOException {
    setupMocks();
    builder.appendToProperties("spring.datasource").put("url", "mydburl");
    builder.appendToProperties("").put("test", "myUnitTes");
    builder.appendToProperties("server").put("port", 8000);
    builder.removeDir(null);
    builder.persist();
    builder.updateFile(
        APPLICATION_PROPERTIES,
        content -> {
          assertTrue(content.contains("myUnitTes"));
          return content;
        });
  }

  @Test
  void shouldReturnErrorBecauseNoProperty() {
    assertThrows(IOException.class, () -> builder.analyticsEnabled());
  }

  @Test
  void shouldReturnAnalyticsState() throws IOException {
    FileUtils.setGradleProperty(TEST_DIR, "analytics", "true");
    assertTrue(builder.analyticsEnabled());
  }

  @Test
  void shouldPrintVersionMissMatch() {
    setupMocks();
    Release release = new Release();
    release.setTagName("999.0.0");
    release.setPublishedAt(OffsetDateTime.now());
    when(operations.findLatestPluginVersion()).thenReturn(LookupResult.found(release));
    // Act
    Release loaded = builder.getLatestRelease();
    // Assert
    assertEquals(release, loaded);
    verify(styledTextOutput, atLeastOnce()).append("gradle u");
  }

  @Test
  void shouldHaveNoLatestReleaseWhenItCanNotBeChecked() {
    when(operations.findLatestPluginVersion())
        .thenReturn(LookupResult.failed("https://plugins.gradle.org", "HTTP 503"));

    assertNull(builder.getLatestRelease());
    assertNull(builder.getLatestRelease());
    verify(styledTextOutput, never()).append("gradle u");
    verify(operations, times(1)).findLatestPluginVersion();
  }

  @Test
  void shouldNotSuggestUpdateWhenPluginIsNewerThanLatestRelease() {
    Release release = new Release();
    release.setTagName("0.0.1");
    release.setPublishedAt(OffsetDateTime.now());
    when(operations.findLatestPluginVersion()).thenReturn(LookupResult.found(release));
    // Act
    Release loaded = builder.getLatestRelease();
    // Assert
    assertEquals(release, loaded);
    verify(styledTextOutput, never()).append("gradle u");
  }

  @Test
  void shouldNotSuggestUpdateWhenPluginIsTheLatestRelease() {
    Release release = new Release();
    release.setTagName(Utils.getVersionPlugin());
    release.setPublishedAt(OffsetDateTime.now());
    when(operations.findLatestPluginVersion()).thenReturn(LookupResult.found(release));
    // Act
    builder.getLatestRelease();
    // Assert
    verify(styledTextOutput, never()).append("gradle u");
  }

  @Test
  void shouldRejectTemplatePathsOutsideTheProject() {
    builder.addParam("modelName", "../".repeat(30) + "outside-model");
    builder.addParam("modelClassName", "Outside");
    ValidationException exception =
        assertThrows(ValidationException.class, () -> builder.setupFromTemplate("model"));
    assertTrue(exception.getMessage().contains("outside the project directory"));
  }
}
