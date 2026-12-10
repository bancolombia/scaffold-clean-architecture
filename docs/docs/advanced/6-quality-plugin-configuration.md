---
sidebar_position: 6
---

# Quality Plugin Configuration

Scaffold v5 supplies root quality defaults and shared `app-service` conventions. Configure project-
specific values in the generated root or module `build.gradle` files after the plugins block.

## Sonar

The root convention configures the `sonar` task with these defaults:

| Property                               | Default                                                                          |
|----------------------------------------|----------------------------------------------------------------------------------|
| `sonar.sourceEncoding`                 | `UTF-8`                                                                          |
| `sonar.modules`                        | Computed by the SonarQube Gradle plugin from the Gradle subprojects              |
| `sonar.sources`                        | `src,deployment,settings.gradle,build.gradle`, plus each module's `build.gradle` |
| `sonar.exclusions`                     | `**/MainApplication.java,**/**.bin,**/deployment/**`                             |
| `sonar.tests`                          | `src/test`                                                                       |
| `sonar.java.binaries`                  | `**/build/classes/java/main`                                                     |
| `sonar.junit.reportsPath`              | `**/build/test-results/test`                                                     |
| `sonar.java.coveragePlugin`            | `jacoco`                                                                         |
| `sonar.coverage.jacoco.xmlReportPaths` | `build/reports/jacoco/jacocoMergedReport/jacocoMergedReport.xml`                 |
| `sonar.pitest.reportPaths`             | `build/reports/pitest/mutations.xml`                                             |
| `sonar.externalIssuesReportPaths`      | `build/issues.json`                                                              |

The root `sonar` task depends on `jacocoMergedReport`. When Pitest is declared, it also depends on
`pitestReportAggregate`.

You can customize or replace properties in the root `build.gradle`:

```groovy
sonar {
    properties {
        property "sonar.exclusions", "**/generated/**,**/config/**"
        property "sonar.sources", "src/main/java"
        property "sonar.projectKey", "my-service"
    }
}
```

## Pitest

Pitest is configured by the child convention in each subproject where the Pitest plugin is applied.
The defaults are:

| Setting                                  | Default                                         |
|------------------------------------------|-------------------------------------------------|
| `targetClasses`                          | The configured project package followed by `.*` |
| `excludedClasses`, `excludedTestClasses` | Empty                                           |
| `pitestVersion`                          | `Constants.PITEST_VERSION`                      |
| `verbose`                                | `false`                                         |
| `outputFormats`                          | `XML`, `HTML`                                   |
| `threads`                                | Available processors                            |
| `exportLineCoverage`                     | `true`                                          |
| `useClasspathFile`                       | `true`                                          |
| `withHistory`                            | `true`                                          |
| `timestampedReports`                     | `false`                                         |
| `junit5PluginVersion`                    | `Constants.PITEST_JUNIT5_VERSION`               |
| `failWhenNoMutations`                    | `false`                                         |
| `jvmArgs`                                | `-XX:+AllowRedefinitionToAddDeleteMethods`      |
| `fileExtensionsToFilter`                 | `xml`, `orbit`                                  |

Because Pitest is applied to child projects, configure its extension inside `subprojects` in the root
`build.gradle`. This block runs after the scaffold defaults, so values set here override them:

```groovy
subprojects {
    pitest {
        targetClasses = ['com.example.service.*']
        outputFormats = ['XML']
        threads = 4
    }
}
```

Pitest settings and aggregation are active only when `info.solidsoft.pitest` is declared in the
root `plugins {}` block. The `ca --mutation=false` generator option omits that declaration from a
new project.

## Java Compilation

The child convention adds these `javac` options to the Java compile tasks of each subproject. It passes
them separately from `options.compilerArgs`, so they are kept even if a build script reassigns that list:

| Option                                        | Purpose                                                                                                                                                                                                                         |
|-----------------------------------------------|---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| `-parameters`                                 | Keeps method parameter names in the bytecode, in main and test sources. Spring AI uses them to name MCP tool parameters, because `@McpToolParam` has no `name` attribute, and Spring uses them for annotations such as `@RequestParam` without an explicit name. |
| `-Amapstruct.suppressGeneratorTimestamp=true` | Leaves the date out of MapStruct's `@Generated` annotation, so builds are reproducible. Only added to a compile task whose processor configuration declares `org.mapstruct:mapstruct-processor` directly: `annotationProcessor` for `compileJava`, `testAnnotationProcessor` for `compileTestJava`, because `javac` warns about options that no processor recognizes. If MapStruct reaches the processor path another way, for example transitively, add the option with `options.compilerArgs.add(...)`. |

To add options, append them to `options.compilerArgs` with `add` (one option) or `addAll` (several).
In the root `build.gradle` this applies them to every module:

```groovy title="build.gradle"
subprojects {
    tasks.withType(JavaCompile).configureEach {
        options.compilerArgs.addAll(['-Xlint:unchecked', '-Xlint:deprecation'])
    }
}
```

:::warning[Append to compilerArgs, don't reassign it]
`options.compilerArgs = [...]` replaces the whole list, so it removes the options that other plugins or
build scripts added to it.
:::

## App Service Defaults

The root convention applies Spring Boot to `app-service` unless the user already applied it, then
sets up the standard packaging tasks. It also adds these dependencies when they are not already
present:

| Configuration        | Dependency                                                    |
|----------------------|---------------------------------------------------------------|
| `implementation`     | `org.springframework.boot:spring-boot-starter`                |
| `runtimeOnly`        | `org.springframework.boot:spring-boot-devtools`               |
| `testImplementation` | `tools.jackson.core:jackson-databind`                         |
| `testImplementation` | `com.tngtech.archunit:archunit:<Constants.ARCH_UNIT_VERSION>` |

If the developer declares ArchUnit in any `app-service` configuration, the convention leaves that
dependency and its version unchanged.

Packaging defaults:

- The standard `jar` task is disabled.
- `explodedJar` copies the plain jar contents into `build/exploded`.
- `bootJar` is named `<root-project-name>.jar`.

## OpenTelemetry Java agent

When `cleanPlugin.otel` is `true` (or the project was generated with `ca --otel=true`), the root
convention configures `app-service` with:

- An `otelAgent` configuration depending on `io.opentelemetry.javaagent:opentelemetry-javaagent`
  at the plugin-managed version. It is resolvable but not consumable by other projects.
- A `copyOtelAgent` task that copies the agent to `applications/app-service/build/libs/opentelemetry-javaagent.jar`,
  next to the `bootJar`.
- `bootJar` depending on `copyOtelAgent`.
- `bootRun` attaching the agent via `-javaagent`.

:::warning[Don't forget the agent in your Docker image]
The generated `Dockerfile` expects `opentelemetry-javaagent.jar` next to the `bootJar` in the Docker build context.
Both are generated in `applications/app-service/build/libs`, so use that folder as the build context (the generated
pipelines already publish it as the artifact), otherwise the image build will fail.
:::

:::tip[Verify the agent dependency]
A Java agent runs with the same privileges as your application. Enable
[Gradle dependency verification](https://docs.gradle.org/current/userguide/dependency_verification.html)
(`gradle/verification-metadata.xml`) so the build fails if the downloaded agent jar is not the expected one:

```bash
./gradlew --write-verification-metadata sha256
```
:::

Enable it in an existing project:

```groovy title="build.gradle"
cleanPlugin {
    otel = true
}
```
