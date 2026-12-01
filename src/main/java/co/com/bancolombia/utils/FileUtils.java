package co.com.bancolombia.utils;

import com.github.mustachejava.DefaultMustacheFactory;
import com.github.mustachejava.Mustache;
import com.github.mustachejava.MustacheFactory;
import com.github.mustachejava.resolver.DefaultResolver;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.io.StringWriter;
import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.CodingErrorAction;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.InvalidPathException;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.function.Consumer;
import java.util.stream.Collectors;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import org.apache.commons.io.IOUtils;
import org.gradle.api.Project;
import org.gradle.api.logging.Logger;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.node.ObjectNode;
import tools.jackson.dataformat.yaml.YAMLMapper;
import tools.jackson.dataformat.yaml.YAMLWriteFeature;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class FileUtils {
  private static final String GRADLE_PROPERTIES = "/gradle.properties";

  public static File resolveFile(File projectDir, String filePath) {
    File file = new File(filePath);
    if (file.isAbsolute()) {
      return file;
    }
    return new File(projectDir, filePath);
  }

  public static boolean isInsideDir(File dir, String filePath) {
    try {
      Path base = dir.getCanonicalFile().toPath();
      Path target = resolveFile(dir, filePath).getCanonicalFile().toPath();
      return target.startsWith(base);
    } catch (IOException | InvalidPathException e) {
      return false;
    }
  }

  public static void writeString(Project project, String filePath, String content)
      throws IOException {
    writeString(project.getProjectDir(), filePath, content, project.getLogger());
  }

  public static void writeString(File projectDir, String filePath, String content, Logger logger)
      throws IOException {
    File file = resolveFile(projectDir, filePath).getAbsoluteFile();
    logger.debug(file.getAbsolutePath());
    writeContentToFile(content, file);
  }

  public static void writeContentToFile(String content, File file) throws IOException {
    try (FileWriter fileWriter = new FileWriter(file)) {
      fileWriter.write(content);
    }
  }

  public static String readFile(Project project, String filePath) throws IOException {
    return readFile(project.getProjectDir(), filePath, project.getLogger());
  }

  public static String readFile(File projectDir, String filePath, Logger logger)
      throws IOException {
    File file = resolveFile(projectDir, filePath).getAbsoluteFile();
    logger.debug(file.getAbsolutePath());
    return readFileAsString(file, logger);
  }

  /**
   * Reads a file once, as UTF-8 when its bytes are valid UTF-8 and as ISO-8859-1 otherwise, which
   * decodes any byte. Line breaks become \\n and the last one is dropped. A file that does not
   * exist fails at once with {@link NoSuchFileException}.
   */
  public static String readFileAsString(File file, Logger logger) throws IOException {
    Path path = file.toPath();
    if (Files.notExists(path)) {
      throw new NoSuchFileException(file.getAbsolutePath());
    }
    return decode(Files.readAllBytes(path), file, logger).lines().collect(Collectors.joining("\n"));
  }

  private static String decode(byte[] bytes, File file, Logger logger) {
    try {
      return StandardCharsets.UTF_8
          .newDecoder()
          .onMalformedInput(CodingErrorAction.REPORT)
          .onUnmappableCharacter(CodingErrorAction.REPORT)
          .decode(ByteBuffer.wrap(bytes))
          .toString();
    } catch (CharacterCodingException e) {
      if (logger != null) {
        logger.debug("{} is not UTF-8, reading it as ISO-8859-1", file.getAbsolutePath());
      }
      return new String(bytes, StandardCharsets.ISO_8859_1);
    }
  }

  public static List<File> finderSubProjects(String dirPath) {
    File[] directories = new File(dirPath).getAbsoluteFile().listFiles(File::isDirectory);
    FilenameFilter filter = (file, s) -> s.contains("build.gradle");
    List<File> textFiles = new ArrayList<>();
    if (directories != null) {
      for (File dir : directories) {
        textFiles.addAll(Arrays.asList(dir.listFiles(filter)));
      }
    }
    return textFiles;
  }

  public static String readProperties(String variable) throws IOException {
    return readProperties(".", variable);
  }

  public static String readProperties(String projectPath, String variable) throws IOException {
    Properties properties = new Properties();
    try (BufferedReader br = new BufferedReader(new FileReader(projectPath + GRADLE_PROPERTIES))) {
      properties.load(br);
    }
    if (properties.getProperty(variable) != null) {
      return properties.getProperty(variable);
    } else {
      throw new IOException("No parameter " + variable + " in gradle.properties file");
    }
  }

  public static boolean readBooleanProperty(String variable) {
    try {
      return "true".equals(readProperties(variable));
    } catch (IOException ignored) {
      return false;
    }
  }

  public static void setGradleProperty(String projectPath, String variable, String value)
      throws IOException {
    try (FileInputStream fis = new FileInputStream(projectPath + GRADLE_PROPERTIES)) {
      Properties properties = new Properties();
      properties.load(fis);
      properties.setProperty(variable, value);
      try (FileOutputStream fos = new FileOutputStream(projectPath + GRADLE_PROPERTIES)) {
        properties.store(fos, null);
      }
    }
  }

  public static String getResourceAsString(DefaultResolver resolver, String path)
      throws IOException {
    Reader reader = resolver.getReader(path);
    return IOUtils.toString(reader);
  }

  public static ObjectNode getFromYaml(File file) {
    ObjectMapper mapper =
        YAMLMapper.builder().disable(YAMLWriteFeature.WRITE_DOC_START_MARKER).build();
    Object object = mapper.readTree(file);
    return (ObjectNode) object;
  }

  public static String parseToYaml(ObjectNode node) {
    ObjectMapper mapper =
        YAMLMapper.builder().disable(YAMLWriteFeature.WRITE_DOC_START_MARKER).build();
    return mapper.writeValueAsString(node);
  }

  public static boolean exists(String dir, String file) {
    return Files.exists(Paths.get(dir, file));
  }

  public static String toRelative(String path) {
    if (path.startsWith("./")) {
      return path;
    }
    if (path.startsWith(".\\")) {
      return path;
    }
    if (Paths.get(path).isAbsolute()) {
      return path;
    }
    return "./" + path;
  }

  public static void allFiles(final File root, final Consumer<File> handler) {
    allFiles(root, handler, (dir, name) -> true);
  }

  public static void allFiles(
      final File root, final Consumer<File> handler, final FilenameFilter filter) {
    if (root.isDirectory()) {
      File[] files = root.listFiles();
      if (files != null) {
        Arrays.stream(files).forEach(file -> allFiles(file, handler, filter));
      }
    } else {
      if (filter.accept(root.getParentFile(), root.getName())) {
        handler.accept(root);
      }
    }
  }

  public static String readFileFromZip(Path zip, String file) throws IOException {
    try (ZipFile zipFile = new ZipFile(zip.toFile())) {
      // Get all entries in the ZIP file
      Enumeration<? extends ZipEntry> entries = zipFile.entries();

      while (entries.hasMoreElements()) {
        ZipEntry entry = entries.nextElement();

        // Check if the entry is the one you're looking for
        if (entry.getName().equals(file)) {
          // Get the InputStream for the entry
          InputStream inputStream = zipFile.getInputStream(entry);

          // Read the content from the InputStream
          byte[] buffer = new byte[1024];
          int bytesRead;
          StringBuilder content = new StringBuilder();

          while ((bytesRead = inputStream.read(buffer)) != -1) {
            content.append(new String(buffer, 0, bytesRead));
          }
          // Close the InputStream when done
          inputStream.close();
          return content.toString();
        }
      }
    }
    throw new IOException("File not found in zip file");
  }

  public static void deleteFileOrDir(File projectDir, String path, Logger logger) {
    File file = resolveFile(projectDir, path);
    if (file.isDirectory()) {
      deleteDirectory(file, path, logger);
    } else {
      deleteFile(file, path, logger);
    }
  }

  public static void deleteDirectory(File dir, String path, Logger logger) {
    try {
      org.apache.commons.io.FileUtils.deleteDirectory(dir);
    } catch (IOException e) {
      if (logger != null) {
        logger.error("Error deleting directory {}: {}", path, e.getMessage());
      }
    }
  }

  public static void deleteFile(File file, String path, Logger logger) {
    try {
      Files.delete(file.toPath());
    } catch (IOException e) {
      if (logger != null) {
        logger.debug("Could not delete file {}: {}", path, e.getMessage());
      }
    }
  }

  public static ObjectNode getOrCreateNode(ObjectNode node, List<String> attributes) {
    if (attributes.isEmpty()) {
      return node;
    }
    String attribute = attributes.remove(0);
    ObjectNode current =
        node.has(attribute) ? (ObjectNode) node.get(attribute) : node.putObject(attribute);
    return getOrCreateNode(current, attributes);
  }

  public static <T> T loadTemplateDefinition(
      DefaultResolver resolver,
      ObjectMapper mapper,
      String resourceGroup,
      String definitionFile,
      Class<T> type)
      throws IOException {
    String targetString =
        getResourceAsString(resolver, Utils.joinPath(resourceGroup, definitionFile));
    return mapper.readValue(targetString, type);
  }

  public static String buildFromTemplate(
      String resource, Map<String, Object> params, MustacheFactory mustacheFactory) {
    Mustache mustache = mustacheFactory.compile(resource);
    StringWriter stringWriter = new StringWriter();
    mustache.execute(stringWriter, params);
    return stringWriter.toString();
  }

  public static String buildFromTemplate(String resource, Map<String, Object> params) {
    return buildFromTemplate(resource, params, new DefaultMustacheFactory());
  }

  public static boolean getBooleanProperty(
      String projectPath, String property, boolean defaultValue, Logger logger) {
    try {
      String value = readProperties(projectPath, property);
      return "true".equals(value);
    } catch (IOException e) {
      if (logger != null) {
        logger.info(e.getMessage());
        logger.info(
            "WARN: variable {} not present, if your project use {} please add {}=true to gradle.properties and relaunch this task",
            property,
            property,
            property);
      }
      return defaultValue;
    }
  }
}
