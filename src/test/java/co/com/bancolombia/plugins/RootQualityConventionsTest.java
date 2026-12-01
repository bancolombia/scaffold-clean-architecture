package co.com.bancolombia.plugins;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.File;
import java.util.Map;
import org.gradle.api.Action;
import org.gradle.api.Project;
import org.gradle.testfixtures.ProjectBuilder;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.sonarqube.gradle.SonarExtension;
import org.sonarqube.gradle.SonarTask;

class RootQualityConventionsTest {

  @Test
  void shouldApplySonarPropertiesToTheSonarExtension(@TempDir File projectDir) {
    Project root = ProjectBuilder.builder().withName("root").withProjectDir(projectDir).build();
    ProjectBuilder.builder()
        .withName("app-service")
        .withProjectDir(new File(projectDir, "applications/app-service"))
        .withParent(root)
        .build();
    root.getPluginManager().apply("org.sonarqube");

    new RootQualityConventions().configure(root);

    Map<String, String> properties =
        ((SonarTask) root.getTasks().getByName("sonar")).getProperties().get();
    assertEquals(
        "**/MainApplication.java,**/**.bin,**/deployment/**", properties.get("sonar.exclusions"));
    assertEquals("UTF-8", properties.get("sonar.sourceEncoding"));
    assertEquals(":app-service", properties.get("sonar.modules"));
  }

  @Test
  void shouldKeepSonarPropertiesSetByTheUser(@TempDir File projectDir) {
    Project root = ProjectBuilder.builder().withName("root").withProjectDir(projectDir).build();
    root.getPluginManager().apply("org.sonarqube");
    new RootQualityConventions().configure(root);

    root.getExtensions()
        .getByType(SonarExtension.class)
        .properties(properties -> properties.property("sonar.exclusions", "**/custom/**"));

    Map<String, String> properties =
        ((SonarTask) root.getTasks().getByName("sonar")).getProperties().get();
    assertEquals("**/custom/**", properties.get("sonar.exclusions"));
    assertEquals("UTF-8", properties.get("sonar.sourceEncoding"));
  }

  @Test
  void shouldSkipSonarPropertiesThatFail(@TempDir File projectDir) {
    Project root = ProjectBuilder.builder().withName("root").withProjectDir(projectDir).build();
    FailingSonarProperties properties = new FailingSonarProperties();
    root.getExtensions().add("sonar", new FakeSonarExtension(properties));

    assertDoesNotThrow(() -> new RootQualityConventions().configure(root));
    assertTrue(properties.calls > 1);
  }

  @Test
  void shouldSkipSonarPropertiesWithoutPropertyMethod(@TempDir File projectDir) {
    Project root = ProjectBuilder.builder().withName("root").withProjectDir(projectDir).build();
    root.getExtensions().add("sonar", new FakeSonarExtension(new Object()));

    assertDoesNotThrow(() -> new RootQualityConventions().configure(root));
  }

  @Test
  void shouldIgnoreSonarExtensionsThatFail(@TempDir File projectDir) {
    Project root = ProjectBuilder.builder().withName("root").withProjectDir(projectDir).build();
    root.getExtensions().add("sonar", new FailingSonarExtension());

    assertDoesNotThrow(() -> new RootQualityConventions().configure(root));
  }

  @Test
  void shouldIgnoreSonarExtensionsWithoutPropertiesMethod(@TempDir File projectDir) {
    Project root = ProjectBuilder.builder().withName("root").withProjectDir(projectDir).build();
    root.getExtensions().add("sonar", "not a sonar extension");

    assertDoesNotThrow(() -> new RootQualityConventions().configure(root));
  }

  public static class FakeSonarExtension {
    private final Object properties;

    public FakeSonarExtension(Object properties) {
      this.properties = properties;
    }

    public void properties(Action<Object> action) {
      action.execute(properties);
    }
  }

  public static class FailingSonarExtension {
    public void properties(Action<Object> action) {
      throw new IllegalStateException("sonar extension failure");
    }
  }

  public static class FailingSonarProperties {
    private int calls;

    public void property(String key, Object value) {
      calls++;
      throw new IllegalStateException("sonar property failure: " + key);
    }
  }
}
