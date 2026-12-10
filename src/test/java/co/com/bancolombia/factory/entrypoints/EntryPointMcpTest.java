package co.com.bancolombia.factory.entrypoints;

import static co.com.bancolombia.TestUtils.*;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import co.com.bancolombia.exceptions.CleanException;
import co.com.bancolombia.factory.ModuleBuilder;
import co.com.bancolombia.task.GenerateStructureTask;
import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import org.gradle.api.Project;
import org.gradle.testfixtures.ProjectBuilder;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class EntryPointMcpTest {
  private static final String TEST_DIR = getTestDir(EntryPointMcpTest.class);
  private static final String APP_CONFIG_DIR =
      "applications/app-service/src/main/java/co/com/bancolombia/config";
  private static final String MCP_DIR =
      "infrastructure/entry-points/mcp-server/src/main/java/co/com/bancolombia/mcp";
  private static final String MCP_TEST_DIR =
      "infrastructure/entry-points/mcp-server/src/test/java/co/com/bancolombia/mcp";

  private ModuleBuilder builder;
  private EntryPointMcp entryPointMcp;

  @BeforeEach
  void setup() throws IOException, CleanException {
    deleteStructure(Path.of(TEST_DIR));
    Project project = setupProject(EntryPointMcpTest.class, GenerateStructureTask.class);

    GenerateStructureTask taskStructure = getTask(project, GenerateStructureTask.class);
    taskStructure.setType(GenerateStructureTask.ProjectType.REACTIVE);
    taskStructure.execute();

    ProjectBuilder.builder()
        .withName("app-service")
        .withProjectDir(new File(TEST_DIR + "/applications/app-service"))
        .withParent(project)
        .build();

    builder = new ModuleBuilder(project);
    builder.addParam("mcp-enable-tools", true);
    builder.addParam("mcp-enable-resources", false);
    builder.addParam("mcp-enable-prompts", false);
    builder.addParam("mcp-enable-security", false);
    entryPointMcp = new EntryPointMcp();
  }

  @AfterEach
  void tearDown() {
    deleteStructure(Path.of(TEST_DIR));
  }

  @Test
  void shouldGenerateCorsConfigRestrictedToConfiguredOrigins() throws IOException, CleanException {
    entryPointMcp.buildModule(builder);

    String corsConfig = builder.readFile(APP_CONFIG_DIR + "/McpCorsConfig.java");
    assertTrue(corsConfig.contains("package co.com.bancolombia.config;"));
    assertTrue(corsConfig.contains("@Value(\"${cors.allowed-origins}\") List<String> origins"));
    assertFalse(corsConfig.contains("setAllowedOriginPatterns"));
    assertFalse(corsConfig.contains("@Profile"));
    assertEquals("http://localhost:6274", allowedOrigins());
  }

  @Test
  void shouldKeepExistingCorsAllowedOrigins() throws IOException, CleanException {
    builder.appendToProperties("cors").put("allowed-origins", "http://localhost:4200");

    entryPointMcp.buildModule(builder);

    assertEquals("http://localhost:4200", allowedOrigins());
  }

  @Test
  void shouldKeepExistingJwtSettings() throws IOException, CleanException {
    builder.addParam("mcp-enable-security", true);
    builder
        .appendToProperties("spring.security.oauth2.resourceserver.jwt")
        .put("issuer-uri", "https://contoso.b2clogin.com/tid/v2.0/")
        .put("client-id", "b2c-client-id");
    builder.appendToProperties("jwt").put("issuers", "https://contoso.b2clogin.com/tid/v2.0/");

    entryPointMcp.buildModule(builder);

    var resourceServerJwt = builder.appendToProperties("spring.security.oauth2.resourceserver.jwt");
    assertEquals(
        "https://contoso.b2clogin.com/tid/v2.0/", resourceServerJwt.path("issuer-uri").asString());
    assertEquals("b2c-client-id", resourceServerJwt.path("client-id").asString());
    assertEquals(
        "https://contoso.b2clogin.com/tid/v2.0/",
        builder.appendToProperties("jwt").path("issuers").asString());
  }

  @Test
  void shouldNotGenerateSecurityNorAuditWhenDisabled() throws IOException, CleanException {
    entryPointMcp.buildModule(builder);

    assertThrows(
        IOException.class, () -> builder.readFile(APP_CONFIG_DIR + "/McpSecurityConfig.java"));
    assertThrows(IOException.class, () -> builder.readFile(MCP_DIR + "/audit/McpAuditAspect.java"));
    assertThrows(
        IOException.class,
        () -> builder.readFile(MCP_TEST_DIR + "/audit/McpAuditPointcutTest.java"));
  }

  @Test
  void shouldGenerateSecurityAndAuditInProjectPackageWhenEnabled()
      throws IOException, CleanException {
    builder.addParam("mcp-enable-security", true);
    builder.addParam("mcp-enable-audit", true);

    entryPointMcp.buildModule(builder);

    assertTrue(
        builder
            .readFile(APP_CONFIG_DIR + "/McpSecurityConfig.java")
            .startsWith("package co.com.bancolombia.config;"));
    assertTrue(
        builder
            .readFile(
                "applications/app-service/src/test/java/co/com/bancolombia/config/"
                    + "McpSecurityConfigTest.java")
            .startsWith("package co.com.bancolombia.config;"));
    assertTrue(
        builder
            .readFile(MCP_DIR + "/audit/McpAuditAspect.java")
            .startsWith("package co.com.bancolombia.mcp.audit;"));
  }

  @ParameterizedTest
  @ValueSource(booleans = {true, false})
  void shouldAuditToolCallsAnnotatedWithMcpTool(boolean enableSecurity)
      throws IOException, CleanException {
    builder.addParam("mcp-enable-security", enableSecurity);
    builder.addParam("mcp-enable-audit", true);

    entryPointMcp.buildModule(builder);

    String auditAspect = builder.readFile(MCP_DIR + "/audit/McpAuditAspect.java");
    String exampleTool = builder.readFile(MCP_DIR + "/tools/ExampleTool.java");
    assertTrue(exampleTool.contains("@McpTool("));
    assertTrue(
        auditAspect.contains(
            "@Around(\"@annotation(org.springframework.ai.mcp.annotation.McpTool)\")"));
    assertFalse(auditAspect.contains("org.springframework.ai.tool.annotation.Tool"));
    assertTrue(auditAspect.contains("{@code @McpTool}"));
    assertFalse(auditAspect.contains(" * @McpTool"));
    assertEquals(
        enableSecurity, auditAspect.contains("Mono.justOrEmpty(context.getAuthentication())"));
    assertTrue(
        builder
            .readFile(MCP_TEST_DIR + "/audit/McpAuditPointcutTest.java")
            .contains("pointcutOf(\"auditToolCall\")"));
  }

  private String allowedOrigins() {
    return builder.appendToProperties("cors").path("allowed-origins").asString();
  }

  @Test
  void shouldNotAddSpringSecurityDependenciesWhenSecurityDisabledEvenWithAuditEnabled()
      throws IOException, CleanException {
    builder.addParam("mcp-enable-security", false);
    builder.addParam("mcp-enable-audit", true);

    entryPointMcp.buildModule(builder);

    String mcpBuildGradle = builder.readFile("infrastructure/entry-points/mcp-server/build.gradle");
    assertFalse(mcpBuildGradle.contains("spring-boot-starter-security"));
    assertFalse(mcpBuildGradle.contains("spring-boot-starter-security-oauth2-resource-server"));

    String auditAspect = builder.readFile(MCP_DIR + "/audit/McpAuditAspect.java");
    assertFalse(auditAspect.contains("ReactiveSecurityContextHolder"));
    assertTrue(auditAspect.contains("return Mono.just(ANONYMOUS);"));

    String exampleTool = builder.readFile(MCP_DIR + "/tools/ExampleTool.java");
    assertFalse(exampleTool.contains("@PreAuthorize"));
  }

  @Test
  void shouldGenerateHardenedSecurityConfigAndRoleEnforcementWhenSecurityEnabled()
      throws IOException, CleanException {
    builder.addParam("mcp-enable-security", true);
    builder.addParam("mcp-enable-audit", true);

    entryPointMcp.buildModule(builder);

    String mcpBuildGradle = builder.readFile("infrastructure/entry-points/mcp-server/build.gradle");
    assertTrue(mcpBuildGradle.contains("spring-boot-starter-security"));
    assertTrue(mcpBuildGradle.contains("spring-boot-starter-security-oauth2-resource-server"));

    assertEquals(
        "https://login.microsoftonline.com/${TENANT_ID}/v2.0,https://sts.windows.net/${TENANT_ID}/",
        builder.appendToProperties("jwt").path("issuers").asString());

    String securityConfig = builder.readFile(APP_CONFIG_DIR + "/McpSecurityConfig.java");
    assertTrue(
        securityConfig.contains("JwtClaimValidator<String>(JwtClaimNames.ISS, issuers::contains)"));
    assertTrue(
        securityConfig.contains(
            "audience.contains(clientId) || audience.contains(expectedV1Audience)"));
    assertFalse(securityConfig.contains("jwt.getClaimAsString(\"azp\")"));
    assertFalse(securityConfig.contains("jwt.getClaimAsString(\"appid\")"));
    assertFalse(securityConfig.contains("aud.contains(clientId)"));

    String exampleTool = builder.readFile(MCP_DIR + "/tools/ExampleTool.java");
    assertTrue(exampleTool.contains("@PreAuthorize(\"hasRole('MCP_USER')\")"));

    String auditAspect = builder.readFile(MCP_DIR + "/audit/McpAuditAspect.java");
    assertTrue(auditAspect.contains("ReactiveSecurityContextHolder"));
  }
}
