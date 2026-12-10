package co.com.bancolombia.utils;

import co.com.bancolombia.Constants;
import co.com.bancolombia.exceptions.ParamNotFoundException;
import java.io.IOException;
import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.SimpleFileVisitor;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.OptionalInt;
import java.util.Set;
import java.util.regex.MatchResult;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import org.jspecify.annotations.NonNull;
import tools.jackson.databind.node.ObjectNode;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class Utils {
  private static final String SEPARATOR = "/";
  private static final String PARAM_START = "{{";
  private static final String PARAM_END = "}}";
  private static final int PARAM_LENGTH = 2;
  public static final String INCLUDE_MODULE_JAVA =
      "\ninclude ':module'\nproject(':module').projectDir = file('./baseDir/module')";

  // Keeps a value the user already set, for example when a generator runs again
  public static void putIfAbsent(ObjectNode node, String key, String value) {
    if (!node.has(key)) {
      node.put(key, value);
    }
  }

  public static String capitalize(String data) {
    if (data == null || data.isEmpty()) {
      return data;
    }
    char[] c = data.toCharArray();
    c[0] = Character.toUpperCase(c[0]);
    return new String(c);
  }

  public static String decapitalize(String data) {
    if (data == null || data.isEmpty()) {
      return data;
    }
    char[] c = data.toCharArray();
    c[0] = Character.toLowerCase(c[0]);
    return new String(c);
  }

  public static String getVersionPlugin() {
    return Constants.PLUGIN_VERSION;
  }

  public static String joinPath(String... args) {
    return String.join(SEPARATOR, args);
  }

  public static String fillPath(String path, Map<String, Object> params)
      throws ParamNotFoundException {
    StringBuilder result = new StringBuilder(path.length());
    int position = 0;
    int start = path.indexOf(PARAM_START);
    while (start != -1) {
      int end = path.indexOf(PARAM_END, start + PARAM_LENGTH);
      if (end == -1) {
        throw new ParamNotFoundException(path.substring(start));
      }
      String key = path.substring(start + PARAM_LENGTH, end);
      Object value = params.get(key);
      if (value == null) {
        throw new ParamNotFoundException(key);
      }
      // Values are copied as they are: a value that contains a placeholder is not filled again
      result.append(path, position, start).append(value);
      position = end + PARAM_LENGTH;
      start = path.indexOf(PARAM_START, position);
    }
    return result.append(path, position, path.length()).toString();
  }

  public static String extractDir(String path) {
    int index = path.lastIndexOf(SEPARATOR);
    if (index != -1) {
      return path.substring(0, index);
    } else {
      return null;
    }
  }

  public static String formatTaskOptions(List<?> options) {
    return "["
        + options.stream().map(Object::toString).sorted().collect(Collectors.joining("|"))
        + "]";
  }

  public static String addDependency(String build, String dependency) {
    if (build.contains(dependency)) {
      return build;
    }
    int start = build.indexOf("dependencies");
    int realStart = build.indexOf('{', start);
    return build.substring(0, realStart + 1) + "\n\t" + dependency + build.substring(realStart + 1);
  }

  public static String addConfiguration(String build, String configuration) {
    if (!build.contains("configurations")) {
      build += "\n\nconfigurations{\n}";
    }
    if (build.contains(configuration)) {
      return build;
    }
    int start = build.indexOf("configurations");
    int realStart = build.indexOf('{', start);
    return build.substring(0, realStart + 1)
        + "\n\t"
        + configuration
        + build.substring(realStart + 1);
  }

  public static String toDashName(String name) {
    String regex = "(?=[A-Z][a-z])";
    String subst = "-";
    Pattern pattern = Pattern.compile(regex);
    Matcher matcher = pattern.matcher(name);
    String res = matcher.replaceAll(subst).toLowerCase();
    if (res.startsWith("-")) {
      return res.substring(1);
    }
    return res;
  }

  public static String buildImplementationFromProject(String module) {
    return "implementation project('" + module + "')";
  }

  public static String buildImplementation(String dependency) {
    return "implementation '" + dependency + "'";
  }

  public static String buildTestImplementation(String dependency) {
    return "testImplementation '" + dependency + "'";
  }

  public static String addModule(String settings, String include, String module, String baseDir) {
    String toAppend = include.replace("module", module).replace("baseDir", baseDir);
    if (settings.contains(toAppend)) {
      return settings;
    }
    return settings.concat(toAppend);
  }

  public static String removeLinesIncludes(String content, String key) {
    return Arrays.stream(content.split("\\n"))
        .filter(line -> !line.contains(key))
        .collect(Collectors.joining("\n"));
  }

  public static String replaceExpression(String content, String regex, String replaceValue) {
    return content.replaceAll(regex, replaceValue);
  }

  public static List<String> getAllFilesWithGradleExtension(String base) throws IOException {
    Path root = Paths.get(base);
    List<String> paths = new ArrayList<>();
    Files.walkFileTree(
        root,
        new SimpleFileVisitor<>() {
          @Override
          public @NonNull FileVisitResult preVisitDirectory(
              @NonNull Path dir, @NonNull BasicFileAttributes attrs) {
            boolean buildOutput = !dir.equals(root) && "build".equals(dir.getFileName().toString());
            return buildOutput ? FileVisitResult.SKIP_SUBTREE : FileVisitResult.CONTINUE;
          }

          @Override
          public @NonNull FileVisitResult visitFile(
              @NonNull Path file, @NonNull BasicFileAttributes attrs) {
            paths.add(file.toString());
            return FileVisitResult.CONTINUE;
          }

          @Override
          public @NonNull FileVisitResult visitFileFailed(
              @NonNull Path file, @NonNull IOException exception) {
            return FileVisitResult.CONTINUE;
          }
        });
    return paths.stream()
        .filter(f -> f.endsWith("gradle") && !f.contains(".git"))
        .filter(f -> !f.contains("settings.gradle"))
        .map(f -> f.replace("\\", "/"))
        .filter(f -> !f.contains("/bin/"))
        .filter(f -> !f.contains("/resources/"))
        .filter(f -> !f.contains("/examples-ca/"))
        .map(p -> p.replace("build/functionalTest/", ""))
        .map(p -> p.replace("build/unitTest/", ""))
        .toList();
  }

  public static String replaceGroup(
      final String source, final String regex, final String replacement, final int group) {
    Matcher m = Pattern.compile(regex).matcher(source);
    StringBuilder result = new StringBuilder(source.length());
    int position = 0;
    while (m.find()) {
      if (m.start(group) == -1) {
        continue;
      }
      result.append(source, position, m.start(group)).append(replacement);
      position = m.end(group);
    }
    return result.append(source, position, source.length()).toString();
  }

  public static Set<String> findExpressions(String content, String regex) {
    return Pattern.compile(regex)
        .matcher(content)
        .results()
        .map(MatchResult::group)
        .map(s -> s.replace("'", ""))
        .map(s -> s.replace("\"", ""))
        // In the order of the file, so lookups and logs are the same on every run
        .collect(Collectors.toCollection(LinkedHashSet::new));
  }

  /** The major version of a release, or empty for a placeholder such as CURRENT_LOCAL_VERSION. */
  public static OptionalInt majorVersionOf(String version) {
    try {
      return OptionalInt.of(Integer.parseInt(version.split("\\.")[0]));
    } catch (NumberFormatException e) {
      return OptionalInt.empty();
    }
  }

  public static boolean isStableVersion(String version) {
    String lowerCaseVersion = version.toLowerCase();
    return !(lowerCaseVersion.contains("alpha")
        || lowerCaseVersion.contains("beta")
        || lowerCaseVersion.contains("rc")
        || lowerCaseVersion.contains("snapshot")
        || lowerCaseVersion.contains("preview")
        || lowerCaseVersion.contains("-m"));
  }
}
