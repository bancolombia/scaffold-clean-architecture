package co.com.bancolombia.utils;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.params.provider.Arguments.arguments;

import co.com.bancolombia.exceptions.ParamNotFoundException;
import co.com.bancolombia.models.TemplateDefinition;
import com.github.mustachejava.DefaultMustacheFactory;
import com.github.mustachejava.MustacheFactory;
import com.github.mustachejava.resolver.DefaultResolver;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import org.gradle.api.Project;
import org.gradle.testfixtures.ProjectBuilder;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import tools.jackson.databind.json.JsonMapper;
import tools.jackson.databind.node.ObjectNode;
import tools.jackson.dataformat.yaml.YAMLMapper;

public class FileUtilsTest {

  @Test
  void readPropertiesExist() throws Exception {
    String property = "package";
    assertEquals("co.com.bancolombia", FileUtils.readProperties(".", property));
  }

  @Test
  void readPropertiesNonExists() {
    String property = "packageName";
    assertThrows(IOException.class, () -> FileUtils.readProperties("build", property));
  }

  @ParameterizedTest
  @MethodSource("encodings")
  void readFileWithEncodings(String file, String expected) throws IOException {
    Project project =
        ProjectBuilder.builder()
            .withProjectDir(new File("src/test/resources"))
            .withGradleUserHomeDir(new File("build/tmp/userHome"))
            .build();
    String response = FileUtils.readFile(project, file);

    assertEquals(expected, response);
  }

  static Stream<Arguments> encodings() {
    return Stream.of(
        arguments("temp.txt", "hello"),
        arguments("temp-iso-8859-1.txt", "¿cómo funcionará?"),
        arguments("temp-other.txt", "*\u00ADx>e\u0001%ËØ´£/!vd\u0007"));
  }

  @Test
  void readFileFromResources() throws IOException {
    DefaultResolver resolver = new DefaultResolver();
    String response = FileUtils.getResourceAsString(resolver, "temp.txt");

    assertEquals("hello", response);
  }

  @Test
  void readYaml() {
    File file = new File("src/test/resources/application.yaml");
    ObjectNode yaml = FileUtils.getFromYaml(file);

    assertEquals(8080, yaml.get("server").get("port").asInt());
  }

  @Test
  void parseToYaml() {
    File file = new File("src/test/resources/application.yaml");
    ObjectNode yaml = FileUtils.getFromYaml(file);
    ((ObjectNode) yaml.get("server")).put("port", 8081);
    String expected = "server:\n  port: 8081";

    String result = FileUtils.parseToYaml(yaml);

    assertEquals(expected, result.substring(0, expected.length()));
  }

  @Test
  void writeString() throws IOException {
    Project project = ProjectBuilder.builder().withProjectDir(new File("build/tmp")).build();
    FileUtils.writeString(project, "temp.txt", "hello");
    String response = FileUtils.readFile(project, "temp.txt");

    assertEquals("hello", response);
  }

  @Test
  void finderSubProjects() {
    List<File> files = FileUtils.finderSubProjects("src/test/resources");

    assertEquals(0, files.size());

    List<File> files2 = FileUtils.finderSubProjects("src/test/resources/finderSubProjects/");

    assertEquals(2, files2.size());
  }

  // Assert
  @Test
  void shouldHandleErrorWhenNotParamReplacePlaceholders() {
    // Arrange
    String fillablePath = "default/driven-adapters/{{name}}/src/main/{{className}}";
    Map<String, Object> params = new HashMap<>();
    params.put("className", "Redis.java");
    // Act
    assertThrows(ParamNotFoundException.class, () -> Utils.fillPath(fillablePath, params));
  }

  @Test
  void shouldExtractDir() {
    // Arrange
    String classPath = "default/driven-adapters/package/src/main/Model.java";
    // Act
    String result = Utils.extractDir(classPath);
    // Assert
    assertEquals("default/driven-adapters/package/src/main", result);
  }

  @Test
  void shouldExtractDirWhenNoPath() {
    // Arrange
    String classPath = "Model.java";
    // Act
    String result = Utils.extractDir(classPath);
    // Assert
    assertNull(result);
  }

  @Test
  void shouldFormatTaskOptions() {
    // Arrange
    List<?> options = Arrays.asList(Options.values());
    // Act
    String result = Utils.formatTaskOptions(options);
    // Assert
    assertEquals("[A|BC|D]", result);
  }

  @Test
  void shouldFormatTaskOptionsSingle() {
    // Arrange
    List<?> options = Collections.singletonList("A");
    // Act
    String result = Utils.formatTaskOptions(options);
    // Assert
    assertEquals("[A]", result);
  }

  @Test
  void shouldAddDependency() {
    // Arrange
    String build =
        """
        apply plugin: 'org.springframework.boot'

        dependencies {
        	implementation project(':model')
        	implementation project(':usecase')
        	implementation 'org.springframework.boot:spring-boot-starter'
        }
        """;

    String expected =
        """
            apply plugin: 'org.springframework.boot'

            dependencies {
            	implementation project(':my-module')
            	implementation project(':model')
            	implementation project(':usecase')
            	implementation 'org.springframework.boot:spring-boot-starter'
            }
            """;
    // Act
    String result = Utils.addDependency(build, "implementation project(':my-module')");
    // Assert
    assertEquals(expected, result);
  }

  @Test
  void shouldReadContentFromZip() throws IOException {
    // Arrange
    String zipFilePath = "build/sample.zip";
    String textFileName = "sample.txt";
    String textContent = "This is the content of the text file.";
    Path tempFilePath = createTempTextFile("build/" + textFileName, textContent);
    createZipFile(zipFilePath, tempFilePath, textFileName);
    // Act
    String result = FileUtils.readFileFromZip(Path.of(zipFilePath), textFileName);
    // Assert
    assertEquals(textContent, result);
  }

  @Test
  void shouldDeleteFile() throws IOException {
    // Arrange
    File tempDir = new File("build/tmp/test-delete");
    tempDir.mkdirs();
    File tempFile = new File(tempDir, "to-delete.txt");
    tempFile.createNewFile();
    assertTrue(tempFile.exists());
    // Act
    FileUtils.deleteFile(tempFile, tempFile.getPath(), null);
    // Assert
    assertFalse(tempFile.exists());
  }

  @Test
  void shouldDeleteDirectory() throws IOException {
    // Arrange
    File tempDir = new File("build/tmp/test-delete-dir");
    tempDir.mkdirs();
    new File(tempDir, "inner.txt").createNewFile();
    assertTrue(tempDir.exists());
    // Act
    FileUtils.deleteDirectory(tempDir, tempDir.getPath(), null);
    // Assert
    assertFalse(tempDir.exists());
  }

  @Test
  void shouldDeleteFileOrDirWhenFile() throws IOException {
    // Arrange
    new File("build/tmp").mkdirs();
    File tempFile = new File("build/tmp/test-delete-for-dir.txt");
    tempFile.createNewFile();
    assertTrue(tempFile.exists());
    // Act
    FileUtils.deleteFileOrDir(new File("build/tmp"), "test-delete-for-dir.txt", null);
    // Assert
    assertFalse(tempFile.exists());
  }

  @Test
  void shouldDeleteFileOrDirWhenDirectory() {
    // Arrange
    File tempDir = new File("build/tmp/test-delete-for-dir");
    tempDir.mkdirs();
    assertTrue(tempDir.exists());
    // Act
    FileUtils.deleteFileOrDir(new File("build/tmp"), "test-delete-for-dir", null);
    // Assert
    assertFalse(tempDir.exists());
  }

  @Test
  void shouldGetOrCreateNode() {
    // Arrange
    YAMLMapper mapper = new YAMLMapper();
    ObjectNode root = mapper.createObjectNode();
    List<String> attributes = new ArrayList<>(Arrays.asList("spring", "datasource"));
    // Act
    ObjectNode result = FileUtils.getOrCreateNode(root, attributes);
    // Assert
    assertNotNull(result);
    assertTrue(root.has("spring"));
    assertTrue(root.get("spring").has("datasource"));
  }

  @Test
  void shouldGetOrCreateNodeReturnsRootWhenEmptyAttributes() {
    // Arrange
    YAMLMapper mapper = new YAMLMapper();
    ObjectNode root = mapper.createObjectNode();
    List<String> attributes = new ArrayList<>();
    // Act
    ObjectNode result = FileUtils.getOrCreateNode(root, attributes);
    // Assert
    assertEquals(root, result);
  }

  @Test
  void shouldBuildFromTemplate() {
    // Arrange
    Map<String, Object> params = new HashMap<>();
    params.put("name", "World");
    MustacheFactory factory = new DefaultMustacheFactory();
    // Act
    String result = FileUtils.buildFromTemplate("template-test/hello.mustache", params, factory);
    // Assert
    assertTrue(result.contains("World"));
  }

  @Test
  void shouldBuildFromTemplateWithDefaultFactory() {
    // Arrange
    Map<String, Object> params = new HashMap<>();
    params.put("name", "Copilot");
    // Act
    String result = FileUtils.buildFromTemplate("template-test/hello.mustache", params);
    // Assert
    assertTrue(result.contains("Copilot"));
  }

  @Test
  void shouldLoadTemplateDefinition() throws IOException {
    // Arrange
    DefaultResolver resolver = new DefaultResolver();
    JsonMapper mapper = new JsonMapper();
    // Act
    TemplateDefinition definition =
        FileUtils.loadTemplateDefinition(
            resolver, mapper, "template-test", "definition.json", TemplateDefinition.class);
    // Assert
    assertNotNull(definition);
    assertNotNull(definition.getFolders());
    assertFalse(definition.getFolders().isEmpty());
    assertNotNull(definition.getFiles());
    assertFalse(definition.getFiles().isEmpty());
  }

  @Test
  void shouldGetBooleanPropertyReturnsTrueWhenSet() throws IOException {
    // Arrange
    FileUtils.setGradleProperty(".", "testBoolProp", "true");
    // Act
    boolean result = FileUtils.getBooleanProperty(".", "testBoolProp", false, null);
    // Assert
    assertTrue(result);
    // Cleanup
    FileUtils.setGradleProperty(".", "testBoolProp", "false");
  }

  @Test
  void shouldGetBooleanPropertyReturnsDefaultWhenMissing() {
    // Act
    boolean result = FileUtils.getBooleanProperty("nonexistent-path", "anyProp", true, null);
    // Assert
    assertTrue(result);
  }

  // Utilities
  public static Path createTempTextFile(String fileName, String content) throws IOException {
    Path tempFilePath = Paths.get(fileName);
    try (BufferedWriter writer = new BufferedWriter(new FileWriter(tempFilePath.toFile()))) {
      writer.write(content);
    }
    return tempFilePath;
  }

  public static void createZipFile(String zipFilePath, Path fileToAdd, String entryName)
      throws IOException {
    try (ZipOutputStream zipOutputStream =
        new ZipOutputStream(new java.io.FileOutputStream(zipFilePath))) {
      // Add the file to the ZIP archive
      ZipEntry zipEntry = new ZipEntry(entryName);
      zipOutputStream.putNextEntry(zipEntry);

      // Write the file content to the ZIP archive
      byte[] bytes = java.nio.file.Files.readAllBytes(fileToAdd);
      zipOutputStream.write(bytes, 0, bytes.length);

      // Close the entry
      zipOutputStream.closeEntry();
    }
  }

  private enum Options {
    A,
    BC,
    D
  }

  @Test
  void shouldFailAtOnceWhenTheFileDoesNotExist() {
    java.io.File missing = new java.io.File("build/not-existing/Dockerfile");

    assertThrows(
        java.nio.file.NoSuchFileException.class, () -> FileUtils.readFileAsString(missing, null));
  }

  @Test
  void shouldReadUtf8AndIso88591FilesAndNormalizeLineBreaks() throws java.io.IOException {
    java.nio.file.Path dir = java.nio.file.Files.createTempDirectory("charsets");
    java.nio.file.Path utf8 = dir.resolve("utf8.txt");
    java.nio.file.Path iso = dir.resolve("iso.txt");
    java.nio.file.Files.writeString(utf8, "canción\r\nañó\n");
    java.nio.file.Files.writeString(
        iso, "canción\r\nañó\n", java.nio.charset.StandardCharsets.ISO_8859_1);

    assertEquals("canción\nañó", FileUtils.readFileAsString(utf8.toFile(), null));
    assertEquals("canción\nañó", FileUtils.readFileAsString(iso.toFile(), null));
  }

  @ParameterizedTest
  @MethodSource("pathsToCheck")
  void shouldCheckIfPathIsInsideDir(String path, boolean expected, @TempDir File dir) {
    assertEquals(expected, FileUtils.isInsideDir(dir, path));
  }

  @Test
  void shouldAcceptPathsInsideTheFilesystemRoot() {
    File root = new File(File.separator).getAbsoluteFile();
    assertTrue(FileUtils.isInsideDir(root, "a/b/C.java"));
    assertFalse(FileUtils.isInsideDir(root.toPath().resolve("a").toFile(), "../b"));
  }

  private static Stream<Arguments> pathsToCheck() {
    String outsideAbsolute = new File(System.getProperty("java.io.tmpdir")).getAbsolutePath();
    return Stream.of(
        arguments("a/b/C.java", true),
        arguments("./a/b", true),
        arguments("a/../b", true),
        arguments(".", true),
        arguments("..", false),
        arguments("../../x", false),
        arguments("a/../../x", false),
        arguments("a/b/../../../x/C.java", false),
        arguments(outsideAbsolute, false),
        arguments("a\u0000b", false));
  }
}
