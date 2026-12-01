package co.com.bancolombia.task;

import co.com.bancolombia.exceptions.CleanException;
import co.com.bancolombia.task.annotations.CATask;
import co.com.bancolombia.utils.Utils;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.gradle.api.tasks.options.Option;
import org.gradle.api.tasks.options.OptionValues;
import org.gradle.work.DisableCachingByDefault;

@CATask(
    name = "cleanArchitecture",
    shortcut = "ca",
    description = "Scaffolding clean architecture project")
@DisableCachingByDefault(because = "Generates and modifies project files, it has side effects")
public class GenerateStructureTask extends AbstractCleanArchitectureDefaultTask {
  private static final String REACTIVE = "reactive";
  private String packageName = "co.com.bancolombia";
  private ProjectType type = ProjectType.REACTIVE;
  private String name = "cleanArchitecture";
  private BooleanOption lombok = BooleanOption.TRUE;
  private BooleanOption metrics = BooleanOption.TRUE;
  private BooleanOption mutation = BooleanOption.TRUE;
  private BooleanOption otel = BooleanOption.FALSE;
  private BooleanOption withExample = BooleanOption.FALSE;
  private Integer javaVersion = JavaVersion.VERSION_25.getNumber();

  @Option(option = "package", description = "Set principal package to use in the project")
  public void setPackage(String packageName) {
    this.packageName = packageName;
  }

  @Option(option = "type", description = "Set project type")
  public void setType(ProjectType type) {
    this.type = type;
  }

  @Option(option = "name", description = "Set project name, by default is cleanArchitecture ")
  public void setName(String projectName) {
    this.name = projectName;
  }

  @Option(option = "lombok", description = "Switch the status of lombok in this project")
  public void setStatusLombok(BooleanOption lombok) {
    this.lombok = lombok;
  }

  @Option(option = "metrics", description = "Set if metrics will be enabled in this project")
  public void setMetrics(BooleanOption metrics) {
    this.metrics = metrics;
  }

  @Option(
      option = "mutation",
      description = "Set if this project should include mutation tests configuration")
  public void setMutation(BooleanOption mutation) {
    this.mutation = mutation;
  }

  @Option(
      option = "otel",
      description = "Enable OpenTelemetry Java agent conventions for app-service")
  public void setOtel(BooleanOption otel) {
    this.otel = otel;
  }

  @Option(option = "java-version", description = "Set Java version")
  public void setJavaVersion(String version) {
    this.javaVersion = JavaVersion.validateVersion(version);
  }

  @Option(option = "example", description = "Generate locally for example")
  public void setWithExample(BooleanOption withExample) {
    this.withExample = withExample;
  }

  @OptionValues("type")
  public List<ProjectType> getAvailableProjectTypes() {
    return Arrays.asList(ProjectType.values());
  }

  @OptionValues("lombok")
  public List<BooleanOption> getLombokOptions() {
    return Arrays.asList(BooleanOption.values());
  }

  @OptionValues("metrics")
  public List<BooleanOption> getMetricsOptions() {
    return Arrays.asList(BooleanOption.values());
  }

  @OptionValues("otel")
  public List<BooleanOption> getOtelOptions() {
    return Arrays.asList(BooleanOption.values());
  }

  @OptionValues("java-version")
  public List<Integer> getJavaVersions() {
    return Arrays.stream(JavaVersion.values()).map(JavaVersion::getNumber).toList();
  }

  @Override
  protected void doExecute() throws IOException, CleanException {
    logger.lifecycle("Clean Architecture plugin version: {}", Utils.getVersionPlugin());
    logger.lifecycle("Package: {}", packageName);
    logger.lifecycle("Project Type: {}", type);
    logger.lifecycle("Java Version: {}", javaVersion);
    logger.lifecycle("Project Name: {}", name);
    builder.addParamPackage(packageName);
    builder.addParam("projectName", name);
    builder.addParam(REACTIVE, type == ProjectType.REACTIVE);
    builder.addParam("lombok", lombok == BooleanOption.TRUE);
    builder.addParam("metrics", metrics == BooleanOption.TRUE);
    builder.addParam("example", withExample == BooleanOption.TRUE);
    builder.addParam("mutation", mutation == BooleanOption.TRUE);
    builder.addParam("otel", otel == BooleanOption.TRUE);
    builder.addParam("javaVersion", javaVersion);
    builder.addParam("java17", javaVersion == JavaVersion.VERSION_17.getNumber());
    builder.addParam("java21", javaVersion == JavaVersion.VERSION_21.getNumber());
    builder.addParam("java25", javaVersion == JavaVersion.VERSION_25.getNumber());

    if (lombok == BooleanOption.TRUE) {
      builder.setupFromTemplate("structure");
    } else {
      builder.setupFromTemplate("structure/without-lombok");
    }

    builder.persist();
    builder.runTask("wrapper");
  }

  @Override
  protected Optional<String> resolveAnalyticsType() {
    return Optional.of(builder.getBooleanParam(REACTIVE) ? REACTIVE : "imperative");
  }

  public enum ProjectType {
    REACTIVE,
    IMPERATIVE
  }

  @Getter
  @RequiredArgsConstructor
  public enum JavaVersion {
    VERSION_17(17),
    VERSION_21(21),
    VERSION_25(25);

    private final int number;

    public static int validateVersion(String version) {
      try {
        return validateVersion(Integer.parseInt(version.trim()));
      } catch (NumberFormatException e) {
        throw unsupportedVersion(version);
      }
    }

    public static int validateVersion(int version) {
      return Arrays.stream(values())
          .filter(v -> v.number == version)
          .findFirst()
          .map(JavaVersion::getNumber)
          .orElseThrow(() -> unsupportedVersion(String.valueOf(version)));
    }

    private static IllegalArgumentException unsupportedVersion(String version) {
      return new IllegalArgumentException(
          "Unsupported Java version: "
              + version
              + ". Supported versions: "
              + Arrays.stream(values())
                  .map(v -> String.valueOf(v.number))
                  .reduce((a, b) -> a + ", " + b)
                  .orElse(""));
    }
  }
}
