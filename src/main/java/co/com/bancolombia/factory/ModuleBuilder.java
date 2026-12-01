package co.com.bancolombia.factory;

import static co.com.bancolombia.Constants.MainFiles.APPLICATION_PROPERTIES;
import static org.gradle.internal.logging.text.StyledTextOutput.Style.*;

import co.com.bancolombia.Constants;
import co.com.bancolombia.exceptions.CleanException;
import co.com.bancolombia.exceptions.ValidationException;
import co.com.bancolombia.factory.adapters.DrivenAdapterSecrets;
import co.com.bancolombia.factory.upgrades.UpdateUtils;
import co.com.bancolombia.factory.validations.Validation;
import co.com.bancolombia.models.FileModel;
import co.com.bancolombia.models.Release;
import co.com.bancolombia.models.TemplateDefinition;
import co.com.bancolombia.task.AbstractCleanArchitectureDefaultTask;
import co.com.bancolombia.utils.FileUpdater;
import co.com.bancolombia.utils.FileUtils;
import co.com.bancolombia.utils.Utils;
import co.com.bancolombia.utils.operations.ExternalOperations;
import co.com.bancolombia.utils.operations.OperationsProvider;
import com.github.mustachejava.DefaultMustacheFactory;
import com.github.mustachejava.MustacheFactory;
import com.github.mustachejava.resolver.DefaultResolver;
import java.io.File;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;
import java.util.stream.Stream;
import lombok.Getter;
import lombok.Setter;
import lombok.SneakyThrows;
import org.gradle.api.Project;
import org.gradle.api.logging.Logger;
import org.gradle.internal.logging.text.StyledTextOutput;
import org.gradle.tooling.GradleConnector;
import org.gradle.tooling.ProjectConnection;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.node.ObjectNode;

public class ModuleBuilder {
  private static final String DEFINITION_FILES = "definition.json";
  public static final String LATEST_RELEASE = "latestRelease";
  public static final String SETTINGS_GRADLE = "settings.gradle";
  private final DefaultResolver resolver = new DefaultResolver();
  private final MustacheFactory mustacheFactory = new DefaultMustacheFactory();
  private final Map<String, FileModel> files = new ConcurrentHashMap<>();
  private boolean latestReleaseChecked;
  private final List<String> dirs = new ArrayList<>();
  private final List<String> dirsToDelete = new ArrayList<>();
  private final Map<String, Object> params = new HashMap<>();
  private final ObjectMapper mapper = new ObjectMapper();
  @Getter private final Logger logger;
  @Getter private final File projectDir;
  @Getter private final String projectName;
  @Getter private Map<String, File> childBuildFiles = new HashMap<>();
  @Getter private Map<String, File> childProjectDirs = new HashMap<>();
  private ObjectNode properties;

  @Setter private StyledTextOutput styledLogger;
  private final ExternalOperations operations;

  public ModuleBuilder(Project project) {
    this(project, OperationsProvider.fromDefault());
  }

  public ModuleBuilder(Project project, ExternalOperations operations) {
    this(project.getProjectDir(), project.getName(), project.getLogger(), operations);
    project
        .getChildProjects()
        .forEach(
            (name, child) -> {
              childBuildFiles.put(name, child.getBuildFile());
              childProjectDirs.put(name, child.getProjectDir());
            });
  }

  public ModuleBuilder(File projectDir, String projectName, Logger logger) {
    this(projectDir, projectName, logger, OperationsProvider.fromDefault());
  }

  public ModuleBuilder(
      File projectDir, String projectName, Logger logger, ExternalOperations operations) {
    this.projectDir = projectDir;
    this.projectName = projectName;
    this.logger = logger;
    this.operations = operations;
    initialize();
  }

  public void setChildProjects(Map<String, File> buildFiles, Map<String, File> projectDirs) {
    if (buildFiles != null) this.childBuildFiles = buildFiles;
    if (projectDirs != null) this.childProjectDirs = projectDirs;
  }

  public File resolveFile(String path) {
    return FileUtils.resolveFile(projectDir, path);
  }

  public boolean hasFile(String path) {
    String relativePath = FileUtils.toRelative(path);
    return files.containsKey(relativePath) || resolveFile(relativePath).exists();
  }

  private void initialize() {
    params.put("projectName", projectName);
    params.put("projectNameLower", projectName.toLowerCase());
    params.put("lombok", isEnableLombok());
    params.put("metrics", withMetrics());
    addConstantsFromClassToModuleBuilder(this, Constants.class);
    loadPackage();
    loadIsExample();
  }

  public static void addConstantsFromClassToModuleBuilder(ModuleBuilder builder, Class<?> clazz) {
    Arrays.stream(clazz.getDeclaredFields())
        .filter(
            field ->
                Modifier.isStatic(field.getModifiers()) && Modifier.isFinal(field.getModifiers()))
        .forEach(field -> builder.addParam(field.getName(), extract(field)));
  }

  @SneakyThrows
  private static Object extract(Field field) {
    return field.get(field.getType());
  }

  public void persist() {
    styledLogger.style(Header).println("Applying changes on disk");

    styledLogger
        .style(Header)
        .append("files: ")
        .style(Success)
        .append(Integer.toString(files.size()))
        .style(Header)
        .append(", dirs: ")
        .style(Success)
        .append(Integer.toString(dirs.size()))
        .style(Header)
        .append(", deleted dirs: ")
        .style(Success)
        .append(Integer.toString(dirsToDelete.size()))
        .println();

    dirs.forEach(
        dir -> {
          resolveFile(dir).mkdirs();
          logger.debug("creating dir {}", dir);
        });
    if (properties != null) {
      styledLogger.style(Normal).println("Updating application properties");
      addFile(APPLICATION_PROPERTIES, FileUtils.parseToYaml(properties));
    }

    files.forEach(
        (key, file) -> {
          try {
            FileUtils.writeString(projectDir, file.getPath(), file.getContent(), logger);
          } catch (IOException e) {
            logger.error("error to write file {}", file.getPath());
            throw new RuntimeException(e.getMessage(), e);
          }
          logger.debug("file {} written", file.getPath());
        });

    dirsToDelete.forEach(
        dir -> {
          FileUtils.deleteFileOrDir(projectDir, dir, logger);
          logger.debug("deleting dir {}", dir);
        });
    styledLogger.style(Success).println("Changes successfully applied");
    getLatestRelease();
  }

  public void setupFromTemplate(String resourceGroup) throws IOException, CleanException {
    TemplateDefinition definition =
        FileUtils.loadTemplateDefinition(
            resolver, mapper, resourceGroup, DEFINITION_FILES, TemplateDefinition.class);

    for (String folder : definition.getFolders()) {
      addDir(fillProjectPath(folder));
    }
    Map<String, String> projectFiles = new HashMap<>(definition.getFiles());
    for (Map.Entry<String, String> fileEntry : projectFiles.entrySet()) {
      String path = fillProjectPath(fileEntry.getValue());
      String content = FileUtils.buildFromTemplate(fileEntry.getKey(), params, mustacheFactory);
      addDir(Utils.extractDir(path));
      addFile(path, content);
    }
  }

  private String fillProjectPath(String templatePath) throws CleanException {
    String path = Utils.fillPath(templatePath, params);
    if (!FileUtils.isInsideDir(projectDir, path)) {
      throw new ValidationException(
          "Invalid path '"
              + path
              + "': it resolves outside the project directory. Check the --name/--package values.");
    }
    return path;
  }

  public boolean updateExpression(String path, String regex, String value) throws IOException {
    return updateFile(path, content -> Utils.replaceExpression(content, regex, value));
  }

  @SneakyThrows
  public Set<String> findExpressions(String path, String regex) {
    logger.debug(
        "{} dependencies found in {}",
        Pattern.compile(regex).matcher(readFile(path)).results().count(),
        path);
    return Utils.findExpressions(readFile(path), regex);
  }

  public String getSecretsBackendEnabled() {
    String fileName = "applications/app-service/build.gradle";
    if (!findExpressions(fileName, "com.github.bancolombia:aws-secrets").isEmpty()) {
      return "AWS_SECRETS_MANAGER";
    } else if (!findExpressions(fileName, "com.github.bancolombia:vault").isEmpty()) {
      return "VAULT";
    } else {
      return "NONE";
    }
  }

  public void setUpSecretsInAdapter() throws CleanException, IOException {
    boolean includeSecrets = getBooleanParam("include-secret");
    if (!includeSecrets) {
      return;
    }
    String secretsBackend = getSecretsBackendEnabled();
    if (secretsBackend.equals("NONE")) {
      new DrivenAdapterSecrets().buildModule(this);
      // when new secrets backend is added, the default is aws
      addParam("include-awssecrets", AbstractCleanArchitectureDefaultTask.BooleanOption.TRUE);
    } else {
      addParam("include-awssecrets", "AWS_SECRETS_MANAGER".equalsIgnoreCase(secretsBackend));
      addParam("include-vaultsecrets", "VAULT".equalsIgnoreCase(secretsBackend));
    }
  }

  public void appendDependencyToModule(String module, String dependency) throws IOException {
    String buildFilePath = childBuildFiles.get(module).getPath().replace(projectDir.getPath(), ".");
    updateFile(
        buildFilePath,
        current -> {
          String res = Utils.addDependency(current, dependency);
          if (!current.equals(res)) {
            logger.lifecycle("adding dependency {} to module {}", dependency, module);
          }
          return res;
        });
  }

  public void appendConfigurationToModule(String module, String configuration) throws IOException {
    logger.lifecycle("adding configuration {} to module {}", configuration, module);
    String buildFilePath = childBuildFiles.get(module).getPath().replace(projectDir.getPath(), ".");
    updateFile(buildFilePath, current -> Utils.addConfiguration(current, configuration));
  }

  public void removeDependencyFromModule(String module, String dependency) throws IOException {
    logger.lifecycle("removing dependency {} from module {}", dependency, module);
    String buildFilePath = childBuildFiles.get(module).getPath().replace(projectDir.getPath(), ".");
    updateFile(buildFilePath, current -> Utils.removeLinesIncludes(current, dependency));
  }

  public void deleteModule(String module) {
    File moduleProjectDir = childProjectDirs.get(module);
    logger.lifecycle(
        "deleting module {} from dir {}",
        module,
        moduleProjectDir.getPath().replace(projectDir.getPath(), ""));
    removeDir(moduleProjectDir.getPath());
  }

  public ObjectNode appendToProperties(String path) {
    if (properties == null) {
      File yamlFile = resolveFile(APPLICATION_PROPERTIES);
      properties = FileUtils.getFromYaml(yamlFile);
    }
    if (path.isEmpty()) {
      return properties;
    }
    List<String> attributes = new ArrayList<>(Arrays.asList(path.split("\\.")));
    return FileUtils.getOrCreateNode(properties, attributes);
  }

  public void addParam(String key, Object value) {
    this.params.put(key, value);
  }

  public void addParamPackage(String packageName) {
    this.params.put("package", packageName.toLowerCase());
    this.params.put("packagePath", packageName.replace('.', '/').toLowerCase());
  }

  @SneakyThrows
  public void addFile(String path, String content) {
    String relativePath = FileUtils.toRelative(path);
    this.files.put(
        getMapPath(relativePath), FileModel.builder().path(relativePath).content(content).build());
  }

  public void addDir(String path) {
    if (path != null) {
      this.dirs.add(path);
    }
  }

  public void removeDir(String path) {
    if (path != null) {
      this.dirsToDelete.add(path);
    }
  }

  public String getStringParam(String key) {
    return (String) params.get(key);
  }

  public Object getParam(String key) {
    return params.get(key);
  }

  public boolean getBooleanParam(String key) {
    return (Boolean) params.getOrDefault(key, false);
  }

  public boolean isReactive() {
    return getABooleanProperty("reactive", false);
  }

  public boolean analyticsEnabled() throws IOException {
    String value = FileUtils.readProperties(projectDir.getPath(), "analytics");
    return "true".equals(value);
  }

  public boolean isEnableLombok() {
    return getABooleanProperty("lombok", true);
  }

  public boolean withMetrics() {
    return getABooleanProperty("metrics", true);
  }

  public boolean withMutation() {
    return getABooleanProperty("mutation", false);
  }

  @SafeVarargs
  public final <T extends Validation> void runValidations(Class<T>... validations)
      throws ValidationException {
    for (Iterator<Class<T>> it = Arrays.stream(validations).iterator(); it.hasNext(); ) {
      try {
        T validation = it.next().getDeclaredConstructor().newInstance();
        validation.validate(this);
      } catch (InstantiationException
          | IllegalAccessException
          | InvocationTargetException
          | NoSuchMethodException e) {
        logger.warn("Error instantiating validator: {}", e.getMessage());
      }
    }
  }

  /**
   * The files with the given name in a folder of the project or its subfolders, on disk or pending
   * to be written, sorted, so each is updated once and in the same order.
   */
  public List<String> findFiles(String folder, String fileName) throws IOException {
    File root = FileUtils.resolveFile(projectDir, folder).getCanonicalFile();
    Set<String> found = new TreeSet<>();
    if (root.isDirectory()) {
      try (Stream<Path> paths = Files.walk(root.toPath())) {
        paths
            .filter(Files::isRegularFile)
            .filter(path -> fileName.equals(path.getFileName().toString()))
            .map(path -> path.toFile().getAbsolutePath())
            .forEach(found::add);
      } catch (UncheckedIOException e) {
        // Files.walk reports a folder that can't be read this way
        throw e.getCause();
      }
    }
    String prefix = root.getPath() + File.separator;
    files.keySet().stream()
        .filter(path -> path.startsWith(prefix))
        .filter(path -> fileName.equals(new File(path).getName()))
        .forEach(found::add);
    return List.copyOf(found);
  }

  public boolean updateFile(String path, FileUpdater updater) throws IOException {
    String content = readFile(path);
    String newContent = updater.update(content);
    boolean changed = !content.equals(newContent);
    if (changed) {
      addFile(path, newContent);
    }
    return changed;
  }

  public Release getLatestRelease() {
    // Checked once per run, also when it can't be checked, so it is not queried and warned again
    if (!latestReleaseChecked) {
      latestReleaseChecked = true;
      loadLatestRelease();
    }
    return (Release) params.get(LATEST_RELEASE);
  }

  public void runTask(String name) {
    this.runTask(name, projectDir);
  }

  public void runTask(String name, String projectPath) {
    File taskProjectDir = new File(projectPath);
    this.runTask(name, taskProjectDir);
  }

  private void runTask(String name, File taskProjectDir) {
    logger.lifecycle("Connecting to project to run task {}", name);
    logger.lifecycle("Project Directory {}", taskProjectDir);
    try (ProjectConnection connection =
        GradleConnector.newConnector()
            .useGradleVersion(Constants.GRADLE_WRAPPER_VERSION)
            .forProjectDirectory(taskProjectDir)
            .connect()) {
      logger.lifecycle("Connected! executing task {}", name);
      connection.newBuild().forTasks(name).run();
    } catch (Exception e) {
      logger.warn(
          "Error executing 'gradle {}', please run it you manually: {}", name, e.getMessage());
    }
  }

  private void loadPackage() {
    try {
      addParamPackage(FileUtils.readProperties(projectDir.getPath(), "package"));
    } catch (IOException e) {
      logger.debug("cannot read package from gradle.properties");
    }
  }

  private void loadIsExample() {
    final String param = "example";
    try {
      this.params.put(param, "true".equals(FileUtils.readProperties(projectDir.getPath(), param)));
    } catch (IOException e) {
      logger.debug("cannot read example from gradle.properties");
      this.params.put(param, false);
    }
  }

  private void loadLatestRelease() {
    if (Utils.majorVersionOf(Utils.getVersionPlugin()).isEmpty()) {
      // Local builds use a placeholder version that has no releases to compare with
      logger.debug("Plugin version {} has no releases", Utils.getVersionPlugin());
      return;
    }
    Release latestRelease =
        operations
            .findLatestPluginVersion()
            .valueOrWarn(logger, "the latest plugin version")
            .orElse(null);
    if (latestRelease != null) {
      String latest = latestRelease.getTagName();
      if (latest.equals(Utils.getVersionPlugin())) {
        logger.lifecycle("You have the latest plugin version {}", latest);
      } else if (UpdateUtils.isNewerVersion(Utils.getVersionPlugin(), latest)) {
        styledLogger
            .style(Description)
            .append("You have an old version of the plugin ")
            .style(Normal)
            .append("the latest version is: ")
            .style(Header)
            .append(latest)
            .style(Normal)
            .append(" to update it please run: ")
            .style(Success)
            .append("gradle u")
            .println();
      } else {
        logger.lifecycle(
            "You are using the plugin version {}, newer than the latest release {}",
            Utils.getVersionPlugin(),
            latest);
      }
      params.put(LATEST_RELEASE, latestRelease);
    }
  }

  private boolean getABooleanProperty(String property, boolean defaultValue) {
    return FileUtils.getBooleanProperty(projectDir.getPath(), property, defaultValue, logger);
  }

  public String readFile(String path) throws IOException {
    String relativePath = FileUtils.toRelative(path);
    String mapPath = getMapPath(relativePath);
    FileModel current = files.get(mapPath);
    String content;
    if (current == null) {
      content = FileUtils.readFile(projectDir, relativePath, logger);
    } else {
      content = current.getContent();
    }
    return content;
  }

  @SneakyThrows
  private String getMapPath(String relativePath) {
    File file = FileUtils.resolveFile(projectDir, relativePath).getAbsoluteFile();
    return file.getCanonicalPath();
  }
}
