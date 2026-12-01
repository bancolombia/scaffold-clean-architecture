package co.com.bancolombia.plugins;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.File;
import java.util.Map;
import org.gradle.api.Project;
import org.gradle.testfixtures.ProjectBuilder;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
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
}
