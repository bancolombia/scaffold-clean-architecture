# Changelog

## [v5.5.1](https://github.com/bancolombia/scaffold-clean-architecture/tree/v5.5.1) (2026-12-02)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v5.5.0...v5.5.1)

**Implemented enhancements:**

- test: add dynamic analysis / fuzzing [\#1005](https://github.com/bancolombia/scaffold-clean-architecture/issues/1005)

**Fixed bugs:**

- fix: apply the sonar properties of the root quality conventions [\#1120](https://github.com/bancolombia/scaffold-clean-architecture/pull/1120) ([luisgomez29](https://github.com/luisgomez29))
- fix: harden template path filling and regex updates against unexpected input [\#1119](https://github.com/bancolombia/scaffold-clean-architecture/pull/1119) ([luisgomez29](https://github.com/luisgomez29))

**Merged pull requests:**

- build\(deps-dev\): bump cross-spawn from 7.0.6 to 7.1.2 [\#1124](https://github.com/bancolombia/scaffold-clean-architecture/pull/1124) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): update dependencies [\#1123](https://github.com/bancolombia/scaffold-clean-architecture/pull/1123) ([app-toolkit-opensource-innersource[bot]](https://github.com/apps/app-toolkit-opensource-innersource))
- ci: use the dependabot commit prefix in the updater workflow [\#1122](https://github.com/bancolombia/scaffold-clean-architecture/pull/1122) ([luisgomez29](https://github.com/luisgomez29))
- build\(deps\): bump http-proxy-middleware from 2.0.10 to 2.0.12 in /docs [\#1121](https://github.com/bancolombia/scaffold-clean-architecture/pull/1121) ([dependabot[bot]](https://github.com/apps/dependabot))
- ci: remove the release rule for the lookup results commit [\#1118](https://github.com/bancolombia/scaffold-clean-architecture/pull/1118) ([luisgomez29](https://github.com/luisgomez29))
- build\(deps\): bump webpack-dev-middleware from 7.4.5 to 7.4.6 in /docs [\#1117](https://github.com/bancolombia/scaffold-clean-architecture/pull/1117) ([dependabot[bot]](https://github.com/apps/dependabot))

## [v5.5.0](https://github.com/bancolombia/scaffold-clean-architecture/tree/v5.5.0) (2026-11-30)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v4.7.9...v5.5.0)

**Merged pull requests:**

- ci: queue concurrent releases, fail on other branches and add a dry-run input [\#1116](https://github.com/bancolombia/scaffold-clean-architecture/pull/1116) ([luisgomez29](https://github.com/luisgomez29))
- chore: restore \#1112, \#1111 and \#1110 on master and stop force pushing it [\#1115](https://github.com/bancolombia/scaffold-clean-architecture/pull/1115) ([luisgomez29](https://github.com/luisgomez29))
- fix\(deps\): update dependencies [\#1114](https://github.com/bancolombia/scaffold-clean-architecture/pull/1114) ([app-toolkit-opensource-innersource[bot]](https://github.com/apps/app-toolkit-opensource-innersource))
- build\(deps\): bump amannn/action-semantic-pull-request from 6.1.3 to 6.1.4 [\#1113](https://github.com/bancolombia/scaffold-clean-architecture/pull/1113) ([dependabot[bot]](https://github.com/apps/dependabot))
- fix: rest clients for Spring Boot 4 \(webclient and restclient starters, Resilience4j\) [\#1108](https://github.com/bancolombia/scaffold-clean-architecture/pull/1108) ([luisgomez29](https://github.com/luisgomez29))
- chore: explicit lookup results for external operations [\#1107](https://github.com/bancolombia/scaffold-clean-architecture/pull/1107) ([luisgomez29](https://github.com/luisgomez29))
- feat: generate the OpenTelemetry agent next to the application jar in build/libs [\#1106](https://github.com/bancolombia/scaffold-clean-architecture/pull/1106) ([luisgomez29](https://github.com/luisgomez29))

## [v4.7.9](https://github.com/bancolombia/scaffold-clean-architecture/tree/v4.7.9) (2026-11-30)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v5.4.0...v4.7.9)

## [v5.4.0](https://github.com/bancolombia/scaffold-clean-architecture/tree/v5.4.0) (2026-11-26)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v5.3.0...v5.4.0)

**Security fixes:**

- docs\(security\): SECURITY.md contact email bounces; document private vulnerability reporting [\#1056](https://github.com/bancolombia/scaffold-clean-architecture/issues/1056)
- chore: remove orphan mcp-client security-config template \(permitAll + CSRF disabled\) [\#1052](https://github.com/bancolombia/scaffold-clean-architecture/issues/1052)

**Merged pull requests:**

- chore\(deps\): update dependencies [\#1105](https://github.com/bancolombia/scaffold-clean-architecture/pull/1105) ([app-toolkit-opensource-innersource[bot]](https://github.com/apps/app-toolkit-opensource-innersource))
- chore\(deps\): keep the Gradle plugin form when updating plugin versions [\#1103](https://github.com/bancolombia/scaffold-clean-architecture/pull/1103) ([luisgomez29](https://github.com/luisgomez29))
- docs\(security\): update the maintainers contact email [\#1102](https://github.com/bancolombia/scaffold-clean-architecture/pull/1102) ([luisgomez29](https://github.com/luisgomez29))
- ci: fix sonar and docs deploy on master and remove the Codecov upload [\#1101](https://github.com/bancolombia/scaffold-clean-architecture/pull/1101) ([luisgomez29](https://github.com/luisgomez29))
- chore: remove orphan mcp-client templates [\#1100](https://github.com/bancolombia/scaffold-clean-architecture/pull/1100) ([lyn1dev](https://github.com/lyn1dev))
- feat: add gRPC client consumer driven adapter for imperative projects [\#1030](https://github.com/bancolombia/scaffold-clean-architecture/pull/1030) ([Daniel7R](https://github.com/Daniel7R))

## [v5.3.0](https://github.com/bancolombia/scaffold-clean-architecture/tree/v5.3.0) (2026-11-24)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v5.2.1...v5.3.0)

**Security fixes:**

- chore: MCP CORS template default profile allows any origin with credentials [\#1054](https://github.com/bancolombia/scaffold-clean-architecture/issues/1054)

**Closed issues:**

- chore: analytics notice shown but AnalyticsExporter endpoint is empty [\#1051](https://github.com/bancolombia/scaffold-clean-architecture/issues/1051)
- ci: pin GitHub Actions to commit SHAs and version semantic-release [\#1049](https://github.com/bancolombia/scaffold-clean-architecture/issues/1049)
- community: tag issues with 'good first issue' for new contributors [\#1004](https://github.com/bancolombia/scaffold-clean-architecture/issues/1004)
- chore: triage unlabeled issues and close stale milestone [\#1003](https://github.com/bancolombia/scaffold-clean-architecture/issues/1003)
- docs: add CONTRIBUTING.md redirect in repository root [\#1001](https://github.com/bancolombia/scaffold-clean-architecture/issues/1001)
- docs: add CODE\_OF\_CONDUCT.md [\#1000](https://github.com/bancolombia/scaffold-clean-architecture/issues/1000)

**Merged pull requests:**

- build\(deps\): bump amannn/action-semantic-pull-request from 6.1.2 to 6.1.3 [\#1099](https://github.com/bancolombia/scaffold-clean-architecture/pull/1099) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump step-security/harden-runner from 2.22.4 to 2.23.0 [\#1098](https://github.com/bancolombia/scaffold-clean-architecture/pull/1098) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump actions/create-github-app-token from 3.3.0 to 3.4.0 [\#1097](https://github.com/bancolombia/scaffold-clean-architecture/pull/1097) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump ossf/scorecard-action from 2.5.0 to 2.6.0 [\#1096](https://github.com/bancolombia/scaffold-clean-architecture/pull/1096) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump actions/dependency-review-action from 5.0.0 to 5.0.1 [\#1095](https://github.com/bancolombia/scaffold-clean-architecture/pull/1095) ([dependabot[bot]](https://github.com/apps/dependabot))
- docs: add CODE\_OF\_CONDUCT.md \(\#1000\) [\#1094](https://github.com/bancolombia/scaffold-clean-architecture/pull/1094) ([kidnapperblack](https://github.com/kidnapperblack))
- build\(deps-dev\): bump semantic-release from 25.0.9 to 26.0.1 [\#1093](https://github.com/bancolombia/scaffold-clean-architecture/pull/1093) ([dependabot[bot]](https://github.com/apps/dependabot))
- chore\(deps\): update dependencies [\#1092](https://github.com/bancolombia/scaffold-clean-architecture/pull/1092) ([app-toolkit-opensource-innersource[bot]](https://github.com/apps/app-toolkit-opensource-innersource))
- chore: use existing bug and enhancement labels in the issue templates [\#1091](https://github.com/bancolombia/scaffold-clean-architecture/pull/1091) ([luisgomez29](https://github.com/luisgomez29))
- ci: pin GitHub Actions to commit SHAs and install semantic-release with npm ci [\#1090](https://github.com/bancolombia/scaffold-clean-architecture/pull/1090) ([luisgomez29](https://github.com/luisgomez29))
- chore: restrict the MCP CORS config to configured origins and generate MCP config in the project package [\#1089](https://github.com/bancolombia/scaffold-clean-architecture/pull/1089) ([luisgomez29](https://github.com/luisgomez29))
- chore: skip the analytics request when the endpoint is not configured [\#1088](https://github.com/bancolombia/scaffold-clean-architecture/pull/1088) ([luisgomez29](https://github.com/luisgomez29))
- chore: avoid clean u failing on build outputs and document the Gradle wrapper configured by the plugin [\#1086](https://github.com/bancolombia/scaffold-clean-architecture/pull/1086) ([luisgomez29](https://github.com/luisgomez29))
- docs: add CONTRIBUTING.MD redirect in repository root [\#1085](https://github.com/bancolombia/scaffold-clean-architecture/pull/1085) ([JCarolina11](https://github.com/JCarolina11))
- feat: support for generating domain models from an OpenAPI v3 contract [\#1068](https://github.com/bancolombia/scaffold-clean-architecture/pull/1068) ([isabelvallejo](https://github.com/isabelvallejo))

## [v5.2.1](https://github.com/bancolombia/scaffold-clean-architecture/tree/v5.2.1) (2026-11-11)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v5.2.0...v5.2.1)

**Closed issues:**

- chore: remove unreachable /h2-console permitAll rule from MCP security template [\#1053](https://github.com/bancolombia/scaffold-clean-architecture/issues/1053)
- build: add distributionSha256Sum to gradle-wrapper.properties [\#1050](https://github.com/bancolombia/scaffold-clean-architecture/issues/1050)
- docs: document Java-only scope and Kotlin removal \(v3.17.3\) [\#1006](https://github.com/bancolombia/scaffold-clean-architecture/issues/1006)

**Merged pull requests:**

- chore: align jackson-annotations with the overridden Jackson 3 version and use JsonMapper in the architecture test [\#1084](https://github.com/bancolombia/scaffold-clean-architecture/pull/1084) ([luisgomez29](https://github.com/luisgomez29))
- fix: run tests on the JUnit Platform with the required JVM arguments and align the merged JaCoCo report path [\#1083](https://github.com/bancolombia/scaffold-clean-architecture/pull/1083) ([luisgomez29](https://github.com/luisgomez29))
- chore\(deps\): update dependencies [\#1082](https://github.com/bancolombia/scaffold-clean-architecture/pull/1082) ([app-toolkit-opensource-innersource[bot]](https://github.com/apps/app-toolkit-opensource-innersource))
- docs: state that Java is the only supported language [\#1081](https://github.com/bancolombia/scaffold-clean-architecture/pull/1081) ([luisgomez29](https://github.com/luisgomez29))
- chore: remove unreachable H2 console config and generate it only for imperative JPA projects [\#1080](https://github.com/bancolombia/scaffold-clean-architecture/pull/1080) ([luisgomez29](https://github.com/luisgomez29))

## [v5.2.0](https://github.com/bancolombia/scaffold-clean-architecture/tree/v5.2.0) (2026-11-09)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v4.7.8...v5.2.0)

**Fixed bugs:**

- fix: dependency updater breaks on dotted artifactIds, unquoted regex and '$' in replacement [\#1047](https://github.com/bancolombia/scaffold-clean-architecture/issues/1047)

**Closed issues:**

- fix: OpenTelemetry agent is only applied to bootRun, not to the generated Docker image [\#1046](https://github.com/bancolombia/scaffold-clean-architecture/issues/1046)

**Merged pull requests:**

- chore\(deps\): update dependencies [\#1079](https://github.com/bancolombia/scaffold-clean-architecture/pull/1079) ([app-toolkit-opensource-innersource[bot]](https://github.com/apps/app-toolkit-opensource-innersource))
- chore: add upgrade hint to the release notes [\#1078](https://github.com/bancolombia/scaffold-clean-architecture/pull/1078) ([luisgomez29](https://github.com/luisgomez29))
- feat: add distributionSha256Sum to the Gradle wrapper and keep it in sync on updates [\#1077](https://github.com/bancolombia/scaffold-clean-architecture/pull/1077) ([luisgomez29](https://github.com/luisgomez29))
- chore: document Rule\_1.5 and reading secrets at startup [\#1076](https://github.com/bancolombia/scaffold-clean-architecture/pull/1076) ([luisgomez29](https://github.com/luisgomez29))
- chore: update the acceptance test templates to Karate 2 [\#1075](https://github.com/bancolombia/scaffold-clean-architecture/pull/1075) ([luisgomez29](https://github.com/luisgomez29))
- chore: use the AWS SDK default credentials provider in the generated AWS clients [\#1074](https://github.com/bancolombia/scaffold-clean-architecture/pull/1074) ([luisgomez29](https://github.com/luisgomez29))
- chore: fix read plugin versions from the Gradle plugin portal by major version [\#1073](https://github.com/bancolombia/scaffold-clean-architecture/pull/1073) ([luisgomez29](https://github.com/luisgomez29))
- chore: fix gradle build by declaring task caching and updating functional tests [\#1070](https://github.com/bancolombia/scaffold-clean-architecture/pull/1070) ([luisgomez29](https://github.com/luisgomez29))
- chore: stop FileUtilsTest from generating src/test/resources/userHome [\#1069](https://github.com/bancolombia/scaffold-clean-architecture/pull/1069) ([luisgomez29](https://github.com/luisgomez29))
- chore: harden generated Jenkins, CircleCI, GitHub and Azure pipeline templates [\#1067](https://github.com/bancolombia/scaffold-clean-architecture/pull/1067) ([luisgomez29](https://github.com/luisgomez29))
- chore: fail on non-successful HTTP responses in RestConsumer [\#1066](https://github.com/bancolombia/scaffold-clean-architecture/pull/1066) ([luisgomez29](https://github.com/luisgomez29))
- chore: fix dependency updater matching, metadata URL and replacement [\#1065](https://github.com/bancolombia/scaffold-clean-architecture/pull/1065) ([luisgomez29](https://github.com/luisgomez29))
- chore: declare spring-boot-devtools as developmentOnly in app-service [\#1064](https://github.com/bancolombia/scaffold-clean-architecture/pull/1064) ([luisgomez29](https://github.com/luisgomez29))
- chore: attach OpenTelemetry agent to the generated Docker image [\#1063](https://github.com/bancolombia/scaffold-clean-architecture/pull/1063) ([luisgomez29](https://github.com/luisgomez29))
- chore: enable org.gradle.tooling.parallel and update docs [\#1061](https://github.com/bancolombia/scaffold-clean-architecture/pull/1061) ([luisgomez29](https://github.com/luisgomez29))
- chore: run Dockerfile as non-root user and add compact object headers upgrade [\#1059](https://github.com/bancolombia/scaffold-clean-architecture/pull/1059) ([luisgomez29](https://github.com/luisgomez29))
- build\(deps\): bump follow-redirects from 1.16.1 to 1.16.2 in /docs [\#1058](https://github.com/bancolombia/scaffold-clean-architecture/pull/1058) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump joi from 17.13.8 to 17.13.9 in /docs [\#1057](https://github.com/bancolombia/scaffold-clean-architecture/pull/1057) ([dependabot[bot]](https://github.com/apps/dependabot))

## [v4.7.8](https://github.com/bancolombia/scaffold-clean-architecture/tree/v4.7.8) (2026-11-07)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v4.7.7...v4.7.8)

**Fixed bugs:**

- fix: RestConsumer ignores HTTP status codes and never closes responses [\#1048](https://github.com/bancolombia/scaffold-clean-architecture/issues/1048)
- fix: spring-boot-devtools is packaged into bootJar \(runtimeOnly instead of developmentOnly\) [\#1045](https://github.com/bancolombia/scaffold-clean-architecture/issues/1045)

**Closed issues:**

- chore: harden generated pipeline templates \(Jenkins token, CircleCI image, unpinned actions\) [\#1055](https://github.com/bancolombia/scaffold-clean-architecture/issues/1055)
- fix: generated Dockerfile cannot start \(missing appuser, OpenJ9-only -Xshareclasses on Temurin\) [\#1044](https://github.com/bancolombia/scaffold-clean-architecture/issues/1044)

## [v4.7.7](https://github.com/bancolombia/scaffold-clean-architecture/tree/v4.7.7) (2026-11-06)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v5.1.0...v4.7.7)

## [v5.1.0](https://github.com/bancolombia/scaffold-clean-architecture/tree/v5.1.0) (2026-10-31)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v4.7.6...v5.1.0)

**Closed issues:**

- chore: add config.yml to issue templates [\#1002](https://github.com/bancolombia/scaffold-clean-architecture/issues/1002)

**Merged pull requests:**

- feat: include opentelemetry agent download  [\#1043](https://github.com/bancolombia/scaffold-clean-architecture/pull/1043) ([juancgalvis](https://github.com/juancgalvis))
- ci: add config.yml file to configure the issue template chooser [\#1041](https://github.com/bancolombia/scaffold-clean-architecture/pull/1041) ([luisgomez29](https://github.com/luisgomez29))
- docs: Update migration docs [\#1040](https://github.com/bancolombia/scaffold-clean-architecture/pull/1040) ([luisgomez29](https://github.com/luisgomez29))
- ci: Update GitHub Actions task versions [\#1039](https://github.com/bancolombia/scaffold-clean-architecture/pull/1039) ([luisgomez29](https://github.com/luisgomez29))
- chore: Update sample projects to scaffold 5 [\#1038](https://github.com/bancolombia/scaffold-clean-architecture/pull/1038) ([luisgomez29](https://github.com/luisgomez29))

## [v4.7.6](https://github.com/bancolombia/scaffold-clean-architecture/tree/v4.7.6) (2026-10-27)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v5.0.5...v4.7.6)

## [v5.0.5](https://github.com/bancolombia/scaffold-clean-architecture/tree/v5.0.5) (2026-10-27)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v5.0.4...v5.0.5)

**Merged pull requests:**

- fix: add blockhound and exclude platform from validate structure [\#1037](https://github.com/bancolombia/scaffold-clean-architecture/pull/1037) ([juancgalvis](https://github.com/juancgalvis))
- build\(deps\): bump postcss-selector-parser from 6.1.4 to 6.1.5 in /docs [\#1036](https://github.com/bancolombia/scaffold-clean-architecture/pull/1036) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump fast-uri from 3.1.8 to 3.1.9 in /docs [\#1035](https://github.com/bancolombia/scaffold-clean-architecture/pull/1035) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump dompurify from 3.4.16 to 3.4.17 in /docs [\#1034](https://github.com/bancolombia/scaffold-clean-architecture/pull/1034) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump body-parser from 1.20.8 to 1.20.9 in /docs [\#1033](https://github.com/bancolombia/scaffold-clean-architecture/pull/1033) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump step-security/harden-runner from 2.22.1 to 2.22.2 [\#1031](https://github.com/bancolombia/scaffold-clean-architecture/pull/1031) ([dependabot[bot]](https://github.com/apps/dependabot))

## [v5.0.4](https://github.com/bancolombia/scaffold-clean-architecture/tree/v5.0.4) (2026-10-26)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v5.0.3...v5.0.4)

**Merged pull requests:**

- fix\(deps\): update dependencies [\#1032](https://github.com/bancolombia/scaffold-clean-architecture/pull/1032) ([app-toolkit-opensource-innersource[bot]](https://github.com/apps/app-toolkit-opensource-innersource))

## [v5.0.3](https://github.com/bancolombia/scaffold-clean-architecture/tree/v5.0.3) (2026-10-21)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v4.7.5...v5.0.3)

**Merged pull requests:**

- build\(deps\): bump launch-editor from 2.14.1 to 2.14.2 in /docs [\#1029](https://github.com/bancolombia/scaffold-clean-architecture/pull/1029) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump follow-redirects from 1.16.0 to 1.16.1 in /docs [\#1028](https://github.com/bancolombia/scaffold-clean-architecture/pull/1028) ([dependabot[bot]](https://github.com/apps/dependabot))
- docs: update migration guide version [\#1027](https://github.com/bancolombia/scaffold-clean-architecture/pull/1027) ([juancgalvis](https://github.com/juancgalvis))
- fix\(deps\): update dependencies [\#1026](https://github.com/bancolombia/scaffold-clean-architecture/pull/1026) ([app-toolkit-opensource-innersource[bot]](https://github.com/apps/app-toolkit-opensource-innersource))

## [v4.7.5](https://github.com/bancolombia/scaffold-clean-architecture/tree/v4.7.5) (2026-10-21)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v5.0.2...v4.7.5)

## [v5.0.2](https://github.com/bancolombia/scaffold-clean-architecture/tree/v5.0.2) (2026-10-19)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v4.7.4...v5.0.2)

## [v4.7.4](https://github.com/bancolombia/scaffold-clean-architecture/tree/v4.7.4) (2026-10-19)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v5.0.1...v4.7.4)

## [v5.0.1](https://github.com/bancolombia/scaffold-clean-architecture/tree/v5.0.1) (2026-10-15)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v5.0.0...v5.0.1)

**Merged pull requests:**

- build\(deps\): bump actions/create-github-app-token from 3.2.0 to 3.3.0 [\#1024](https://github.com/bancolombia/scaffold-clean-architecture/pull/1024) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump ossf/scorecard-action from 2.4.4 to 2.5.0 [\#1023](https://github.com/bancolombia/scaffold-clean-architecture/pull/1023) ([dependabot[bot]](https://github.com/apps/dependabot))
- fix\(deps\): update dependencies [\#1015](https://github.com/bancolombia/scaffold-clean-architecture/pull/1015) ([app-toolkit-opensource-innersource[bot]](https://github.com/apps/app-toolkit-opensource-innersource))
- build\(deps\): bump launch-editor from 2.12.0 to 2.14.1 in /docs [\#889](https://github.com/bancolombia/scaffold-clean-architecture/pull/889) ([dependabot[bot]](https://github.com/apps/dependabot))

## [v5.0.0](https://github.com/bancolombia/scaffold-clean-architecture/tree/v5.0.0) (2026-10-14)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v4.7.3...v5.0.0)

**Merged pull requests:**

- build\(deps\): bump actions/upload-artifact from 7.0.1 to 7.0.2 [\#1018](https://github.com/bancolombia/scaffold-clean-architecture/pull/1018) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump step-security/harden-runner from 2.21.1 to 2.22.1 [\#1017](https://github.com/bancolombia/scaffold-clean-architecture/pull/1017) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump actions/setup-node from 7.0.0 to 7.1.0 [\#1016](https://github.com/bancolombia/scaffold-clean-architecture/pull/1016) ([dependabot[bot]](https://github.com/apps/dependabot))
- feat\(plugin\)!: implement generic plugin conventions to avoid boilerplate configurations in main.gradle and build.gradle [\#1013](https://github.com/bancolombia/scaffold-clean-architecture/pull/1013) ([juancgalvis](https://github.com/juancgalvis))

## [v4.7.3](https://github.com/bancolombia/scaffold-clean-architecture/tree/v4.7.3) (2026-10-09)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v5.0.0-beta1...v4.7.3)

**Merged pull requests:**

- fix: implement updater to scaffold v5 [\#1014](https://github.com/bancolombia/scaffold-clean-architecture/pull/1014) ([juancgalvis](https://github.com/juancgalvis))

## [v5.0.0-beta1](https://github.com/bancolombia/scaffold-clean-architecture/tree/v5.0.0-beta1) (2026-10-09)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v4.7.2...v5.0.0-beta1)

## [v4.7.2](https://github.com/bancolombia/scaffold-clean-architecture/tree/v4.7.2) (2026-10-06)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v4.7.1...v4.7.2)

**Fixed bugs:**

- Generated reactive project with --lombok=false does not compile \(sqs-sender, sqs-listener, ArchitectureTest\) [\#993](https://github.com/bancolombia/scaffold-clean-architecture/issues/993)

**Merged pull requests:**

- fix\(template\): update Jackson dependency versions to fix vulnerabilities [\#1011](https://github.com/bancolombia/scaffold-clean-architecture/pull/1011) ([luisgomez29](https://github.com/luisgomez29))
- build: disable Gradle configuration cache [\#1010](https://github.com/bancolombia/scaffold-clean-architecture/pull/1010) ([luisgomez29](https://github.com/luisgomez29))

## [v4.7.1](https://github.com/bancolombia/scaffold-clean-architecture/tree/v4.7.1) (2026-10-05)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v4.7.0...v4.7.1)

**Implemented enhancements:**

- \[BUG\] Broken Reactive Kafka Adapters in Spring Boot 4.x due to Library Discontinuation [\#855](https://github.com/bancolombia/scaffold-clean-architecture/issues/855)

**Fixed bugs:**

- fix: build reactive projects generated with --lombok=false [\#994](https://github.com/bancolombia/scaffold-clean-architecture/pull/994) ([0103juan](https://github.com/0103juan))

**Closed issues:**

- docs: add CONTRIBUTING.md to guide external contributors [\#999](https://github.com/bancolombia/scaffold-clean-architecture/issues/999)

**Merged pull requests:**

- build\(deps\): update dependencies [\#998](https://github.com/bancolombia/scaffold-clean-architecture/pull/998) ([app-toolkit-opensource-innersource[bot]](https://github.com/apps/app-toolkit-opensource-innersource))

## [v4.7.0](https://github.com/bancolombia/scaffold-clean-architecture/tree/v4.7.0) (2026-10-01)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v4.6.2...v4.7.0)

**Merged pull requests:**

- feat: migrate the Reactor Kafka implementation to Reactive Commons Kafka. [\#990](https://github.com/bancolombia/scaffold-clean-architecture/pull/990) ([luisgomez29](https://github.com/luisgomez29))
- build\(deps\): bump gradle/actions/setup-gradle from 6.3.0 to 6.4.0 [\#989](https://github.com/bancolombia/scaffold-clean-architecture/pull/989) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump github/codeql-action/autobuild from 4.38.0 to 4.38.1 [\#983](https://github.com/bancolombia/scaffold-clean-architecture/pull/983) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump github/codeql-action/init from 4.38.0 to 4.38.1 [\#982](https://github.com/bancolombia/scaffold-clean-architecture/pull/982) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump github/codeql-action/analyze from 4.38.0 to 4.38.1 [\#981](https://github.com/bancolombia/scaffold-clean-architecture/pull/981) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump github/codeql-action/upload-sarif from 4.38.0 to 4.38.1 [\#980](https://github.com/bancolombia/scaffold-clean-architecture/pull/980) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump github/codeql-action/analyze from 4.37.9 to 4.38.0 [\#978](https://github.com/bancolombia/scaffold-clean-architecture/pull/978) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump github/codeql-action/autobuild from 4.37.9 to 4.38.0 [\#977](https://github.com/bancolombia/scaffold-clean-architecture/pull/977) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump github/codeql-action/init from 4.37.9 to 4.38.0 [\#976](https://github.com/bancolombia/scaffold-clean-architecture/pull/976) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump github/codeql-action/upload-sarif from 4.37.9 to 4.38.0 [\#975](https://github.com/bancolombia/scaffold-clean-architecture/pull/975) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump actions/setup-java from 6.0.0 to 6.0.1 [\#974](https://github.com/bancolombia/scaffold-clean-architecture/pull/974) ([dependabot[bot]](https://github.com/apps/dependabot))

## [v4.6.2](https://github.com/bancolombia/scaffold-clean-architecture/tree/v4.6.2) (2026-09-10)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v4.6.1...v4.6.2)

**Merged pull requests:**

- fix\(tests\): improve metrics publisher coverage and fix WebFluxTest imports for Spring Boot 4 [\#972](https://github.com/bancolombia/scaffold-clean-architecture/pull/972) ([juan-campuzano](https://github.com/juan-campuzano))
- build\(deps\): bump step-security/harden-runner from 2.21.0 to 2.21.1 [\#967](https://github.com/bancolombia/scaffold-clean-architecture/pull/967) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump github/codeql-action/init from 4.37.8 to 4.37.9 [\#966](https://github.com/bancolombia/scaffold-clean-architecture/pull/966) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump github/codeql-action/autobuild from 4.37.8 to 4.37.9 [\#965](https://github.com/bancolombia/scaffold-clean-architecture/pull/965) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump github/codeql-action/analyze from 4.37.8 to 4.37.9 [\#964](https://github.com/bancolombia/scaffold-clean-architecture/pull/964) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump github/codeql-action/upload-sarif from 4.37.8 to 4.37.9 [\#963](https://github.com/bancolombia/scaffold-clean-architecture/pull/963) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump actions/setup-java from 5.7.0 to 6.0.0 [\#962](https://github.com/bancolombia/scaffold-clean-architecture/pull/962) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump github/codeql-action/init from 4.37.7 to 4.37.8 [\#960](https://github.com/bancolombia/scaffold-clean-architecture/pull/960) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump github/codeql-action/autobuild from 4.37.7 to 4.37.8 [\#959](https://github.com/bancolombia/scaffold-clean-architecture/pull/959) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump github/codeql-action/analyze from 4.37.7 to 4.37.8 [\#958](https://github.com/bancolombia/scaffold-clean-architecture/pull/958) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump github/codeql-action/upload-sarif from 4.37.7 to 4.37.8 [\#957](https://github.com/bancolombia/scaffold-clean-architecture/pull/957) ([dependabot[bot]](https://github.com/apps/dependabot))

## [v4.6.1](https://github.com/bancolombia/scaffold-clean-architecture/tree/v4.6.1) (2026-08-21)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v4.6.0...v4.6.1)

**Merged pull requests:**

- fix\(deps\): update dependencies [\#956](https://github.com/bancolombia/scaffold-clean-architecture/pull/956) ([luisgomez29](https://github.com/luisgomez29))
- build\(deps\): bump github/codeql-action/analyze from 4.37.6 to 4.37.7 [\#954](https://github.com/bancolombia/scaffold-clean-architecture/pull/954) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump github/codeql-action/autobuild from 4.37.6 to 4.37.7 [\#953](https://github.com/bancolombia/scaffold-clean-architecture/pull/953) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump github/codeql-action/init from 4.37.6 to 4.37.7 [\#952](https://github.com/bancolombia/scaffold-clean-architecture/pull/952) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump github/codeql-action/upload-sarif from 4.37.6 to 4.37.7 [\#951](https://github.com/bancolombia/scaffold-clean-architecture/pull/951) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump step-security/harden-runner from 2.20.1 to 2.21.0 [\#950](https://github.com/bancolombia/scaffold-clean-architecture/pull/950) ([dependabot[bot]](https://github.com/apps/dependabot))

## [v4.6.0](https://github.com/bancolombia/scaffold-clean-architecture/tree/v4.6.0) (2026-08-12)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v4.5.1...v4.6.0)

**Merged pull requests:**

- feat: Add gRPC entry point type [\#902](https://github.com/bancolombia/scaffold-clean-architecture/pull/902) ([Daniel7R](https://github.com/Daniel7R))

## [v4.5.1](https://github.com/bancolombia/scaffold-clean-architecture/tree/v4.5.1) (2026-08-12)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v4.5.0...v4.5.1)

**Merged pull requests:**

- chore\(upgrades\): normalize leftover Jackson 2.x version after tools.jackson migration [\#949](https://github.com/bancolombia/scaffold-clean-architecture/pull/949) ([luisgomez29](https://github.com/luisgomez29))
- chore: Update Pitest configuration and dependency versions [\#948](https://github.com/bancolombia/scaffold-clean-architecture/pull/948) ([luisgomez29](https://github.com/luisgomez29))
- build\(deps\): bump dorny/paths-filter from 4.0.2 to 4.0.3 [\#947](https://github.com/bancolombia/scaffold-clean-architecture/pull/947) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump github/codeql-action/analyze from 4.37.4 to 4.37.6 [\#944](https://github.com/bancolombia/scaffold-clean-architecture/pull/944) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump github/codeql-action/autobuild from 4.37.4 to 4.37.6 [\#943](https://github.com/bancolombia/scaffold-clean-architecture/pull/943) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump github/codeql-action/upload-sarif from 4.37.4 to 4.37.6 [\#942](https://github.com/bancolombia/scaffold-clean-architecture/pull/942) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump step-security/harden-runner from 2.20.0 to 2.20.1 [\#941](https://github.com/bancolombia/scaffold-clean-architecture/pull/941) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump github/codeql-action/init from 4.37.4 to 4.37.6 [\#940](https://github.com/bancolombia/scaffold-clean-architecture/pull/940) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump gradle/actions/setup-gradle from 6.2.0 to 6.3.0 [\#935](https://github.com/bancolombia/scaffold-clean-architecture/pull/935) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump github/codeql-action/upload-sarif from 4.37.3 to 4.37.4 [\#932](https://github.com/bancolombia/scaffold-clean-architecture/pull/932) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump actions/setup-java from 5.6.0 to 5.7.0 [\#931](https://github.com/bancolombia/scaffold-clean-architecture/pull/931) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump github/codeql-action/autobuild from 4.37.3 to 4.37.4 [\#930](https://github.com/bancolombia/scaffold-clean-architecture/pull/930) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump github/codeql-action/init from 4.37.3 to 4.37.4 [\#929](https://github.com/bancolombia/scaffold-clean-architecture/pull/929) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump github/codeql-action/analyze from 4.37.3 to 4.37.4 [\#928](https://github.com/bancolombia/scaffold-clean-architecture/pull/928) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump ossf/scorecard-action from 2.4.3 to 2.4.4 [\#926](https://github.com/bancolombia/scaffold-clean-architecture/pull/926) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump github/codeql-action/init from 4.37.2 to 4.37.3 [\#925](https://github.com/bancolombia/scaffold-clean-architecture/pull/925) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump github/codeql-action/upload-sarif from 4.37.2 to 4.37.3 [\#924](https://github.com/bancolombia/scaffold-clean-architecture/pull/924) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump github/codeql-action/autobuild from 4.37.2 to 4.37.3 [\#923](https://github.com/bancolombia/scaffold-clean-architecture/pull/923) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump github/codeql-action/analyze from 4.37.2 to 4.37.3 [\#922](https://github.com/bancolombia/scaffold-clean-architecture/pull/922) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump github/codeql-action/init from 4.37.1 to 4.37.2 [\#920](https://github.com/bancolombia/scaffold-clean-architecture/pull/920) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump github/codeql-action/analyze from 4.37.1 to 4.37.2 [\#919](https://github.com/bancolombia/scaffold-clean-architecture/pull/919) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump github/codeql-action/autobuild from 4.37.1 to 4.37.2 [\#918](https://github.com/bancolombia/scaffold-clean-architecture/pull/918) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump github/codeql-action/upload-sarif from 4.37.1 to 4.37.2 [\#917](https://github.com/bancolombia/scaffold-clean-architecture/pull/917) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump actions/checkout from 7.0.0 to 7.0.1 [\#916](https://github.com/bancolombia/scaffold-clean-architecture/pull/916) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump actions/setup-java from 5.5.0 to 5.6.0 [\#915](https://github.com/bancolombia/scaffold-clean-architecture/pull/915) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump github/codeql-action/init from 4.37.0 to 4.37.1 [\#914](https://github.com/bancolombia/scaffold-clean-architecture/pull/914) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump github/codeql-action/analyze from 4.37.0 to 4.37.1 [\#913](https://github.com/bancolombia/scaffold-clean-architecture/pull/913) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump github/codeql-action/autobuild from 4.37.0 to 4.37.1 [\#912](https://github.com/bancolombia/scaffold-clean-architecture/pull/912) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump github/codeql-action/upload-sarif from 4.37.0 to 4.37.1 [\#911](https://github.com/bancolombia/scaffold-clean-architecture/pull/911) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump actions/setup-node from 6.4.0 to 7.0.0 [\#910](https://github.com/bancolombia/scaffold-clean-architecture/pull/910) ([dependabot[bot]](https://github.com/apps/dependabot))
- ci: add issue templates for error reporting and enhancement requests [\#909](https://github.com/bancolombia/scaffold-clean-architecture/pull/909) ([luisgomez29](https://github.com/luisgomez29))
- build\(deps\): update dependencies [\#908](https://github.com/bancolombia/scaffold-clean-architecture/pull/908) ([app-toolkit-opensource-innersource[bot]](https://github.com/apps/app-toolkit-opensource-innersource))
- build\(deps\): bump github/codeql-action/autobuild from 4.36.3 to 4.37.0 [\#906](https://github.com/bancolombia/scaffold-clean-architecture/pull/906) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump github/codeql-action/upload-sarif from 4.36.3 to 4.37.0 [\#905](https://github.com/bancolombia/scaffold-clean-architecture/pull/905) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump github/codeql-action/init from 4.36.3 to 4.37.0 [\#904](https://github.com/bancolombia/scaffold-clean-architecture/pull/904) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump github/codeql-action/analyze from 4.36.3 to 4.37.0 [\#903](https://github.com/bancolombia/scaffold-clean-architecture/pull/903) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump actions/setup-java from 5.4.0 to 5.5.0 [\#901](https://github.com/bancolombia/scaffold-clean-architecture/pull/901) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump step-security/harden-runner from 2.19.4 to 2.20.0 [\#900](https://github.com/bancolombia/scaffold-clean-architecture/pull/900) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump github/codeql-action/upload-sarif from 4.36.2 to 4.36.3 [\#899](https://github.com/bancolombia/scaffold-clean-architecture/pull/899) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump dorny/paths-filter from 4.0.1 to 4.0.2 [\#898](https://github.com/bancolombia/scaffold-clean-architecture/pull/898) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump github/codeql-action/init from 4.36.2 to 4.36.3 [\#897](https://github.com/bancolombia/scaffold-clean-architecture/pull/897) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump github/codeql-action/autobuild from 4.36.2 to 4.36.3 [\#896](https://github.com/bancolombia/scaffold-clean-architecture/pull/896) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump github/codeql-action/analyze from 4.36.2 to 4.36.3 [\#895](https://github.com/bancolombia/scaffold-clean-architecture/pull/895) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump actions/setup-java from 5.3.0 to 5.4.0 [\#894](https://github.com/bancolombia/scaffold-clean-architecture/pull/894) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump actions/checkout from 6.0.3 to 7.0.0 [\#892](https://github.com/bancolombia/scaffold-clean-architecture/pull/892) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump actions/setup-java from 5.2.0 to 5.3.0 [\#891](https://github.com/bancolombia/scaffold-clean-architecture/pull/891) ([dependabot[bot]](https://github.com/apps/dependabot))
- chore\(deps\): update dependencies [\#888](https://github.com/bancolombia/scaffold-clean-architecture/pull/888) ([app-toolkit-opensource-innersource[bot]](https://github.com/apps/app-toolkit-opensource-innersource))
- build\(deps\): bump gradle/actions from 6.1.1 to 6.2.0 [\#887](https://github.com/bancolombia/scaffold-clean-architecture/pull/887) ([dependabot[bot]](https://github.com/apps/dependabot))
- chore\(agent\): add agent type entry point and align testing models [\#886](https://github.com/bancolombia/scaffold-clean-architecture/pull/886) ([kenyodarz](https://github.com/kenyodarz))

## [v4.5.0](https://github.com/bancolombia/scaffold-clean-architecture/tree/v4.5.0) (2026-06-11)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v4.4.1...v4.5.0)

**Merged pull requests:**

- build\(deps\): bump gradle/actions from 6.1.0 to 6.1.1 [\#884](https://github.com/bancolombia/scaffold-clean-architecture/pull/884) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump github/codeql-action from 4.36.1 to 4.36.2 [\#883](https://github.com/bancolombia/scaffold-clean-architecture/pull/883) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump actions/checkout from 6.0.2 to 6.0.3 [\#882](https://github.com/bancolombia/scaffold-clean-architecture/pull/882) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump github/codeql-action from 4.36.0 to 4.36.1 [\#881](https://github.com/bancolombia/scaffold-clean-architecture/pull/881) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump github/codeql-action from 4.35.5 to 4.36.0 [\#880](https://github.com/bancolombia/scaffold-clean-architecture/pull/880) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump step-security/harden-runner from 2.19.3 to 2.19.4 [\#877](https://github.com/bancolombia/scaffold-clean-architecture/pull/877) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump github/codeql-action from 4.35.4 to 4.35.5 [\#876](https://github.com/bancolombia/scaffold-clean-architecture/pull/876) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump step-security/harden-runner from 2.19.1 to 2.19.3 [\#875](https://github.com/bancolombia/scaffold-clean-architecture/pull/875) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump actions/create-github-app-token from 3.1.1 to 3.2.0 [\#873](https://github.com/bancolombia/scaffold-clean-architecture/pull/873) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump actions/dependency-review-action from 4.9.0 to 5.0.0 [\#872](https://github.com/bancolombia/scaffold-clean-architecture/pull/872) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump github/codeql-action from 4.35.3 to 4.35.4 [\#868](https://github.com/bancolombia/scaffold-clean-architecture/pull/868) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump github/codeql-action from 4.35.2 to 4.35.3 [\#867](https://github.com/bancolombia/scaffold-clean-architecture/pull/867) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump step-security/harden-runner from 2.19.0 to 2.19.1 [\#866](https://github.com/bancolombia/scaffold-clean-architecture/pull/866) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump step-security/harden-runner from 2.18.0 to 2.19.0 [\#865](https://github.com/bancolombia/scaffold-clean-architecture/pull/865) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump actions/setup-node from 6.3.0 to 6.4.0 [\#864](https://github.com/bancolombia/scaffold-clean-architecture/pull/864) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump github/codeql-action from 4.35.1 to 4.35.2 [\#863](https://github.com/bancolombia/scaffold-clean-architecture/pull/863) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump step-security/harden-runner from 2.17.0 to 2.18.0 [\#862](https://github.com/bancolombia/scaffold-clean-architecture/pull/862) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump actions/upload-pages-artifact from 4 to 5 [\#860](https://github.com/bancolombia/scaffold-clean-architecture/pull/860) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump peter-evans/create-pull-request from 8.1.0 to 8.1.1 [\#859](https://github.com/bancolombia/scaffold-clean-architecture/pull/859) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump actions/create-github-app-token from 3.0.0 to 3.1.1 [\#858](https://github.com/bancolombia/scaffold-clean-architecture/pull/858) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump actions/upload-artifact from 7.0.0 to 7.0.1 [\#857](https://github.com/bancolombia/scaffold-clean-architecture/pull/857) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump step-security/harden-runner from 2.16.1 to 2.17.0 [\#856](https://github.com/bancolombia/scaffold-clean-architecture/pull/856) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump gradle/actions from 6.0.1 to 6.1.0 [\#853](https://github.com/bancolombia/scaffold-clean-architecture/pull/853) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump step-security/harden-runner from 2.16.0 to 2.16.1 [\#852](https://github.com/bancolombia/scaffold-clean-architecture/pull/852) ([dependabot[bot]](https://github.com/apps/dependabot))
- fix\(deps\): update dependencies [\#841](https://github.com/bancolombia/scaffold-clean-architecture/pull/841) ([app-toolkit-opensource-innersource[bot]](https://github.com/apps/app-toolkit-opensource-innersource))

## [v4.4.1](https://github.com/bancolombia/scaffold-clean-architecture/tree/v4.4.1) (2026-03-30)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v4.4.0...v4.4.1)

**Merged pull requests:**

- fix\(deps\): update dependencies and add pitest-history-plugin support [\#851](https://github.com/bancolombia/scaffold-clean-architecture/pull/851) ([luisgomez29](https://github.com/luisgomez29))
- build\(deps\): bump github/codeql-action from 4.34.1 to 4.35.1 [\#848](https://github.com/bancolombia/scaffold-clean-architecture/pull/848) ([dependabot[bot]](https://github.com/apps/dependabot))

## [v4.4.0](https://github.com/bancolombia/scaffold-clean-architecture/tree/v4.4.0) (2026-03-27)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v4.3.0...v4.4.0)

**Merged pull requests:**

- build\(deps\): bump actions/deploy-pages from 4 to 5 [\#846](https://github.com/bancolombia/scaffold-clean-architecture/pull/846) ([dependabot[bot]](https://github.com/apps/dependabot))
- feat\(entrypoint\): add -parameters flag for JavaCompile in MCP server configuration [\#844](https://github.com/bancolombia/scaffold-clean-architecture/pull/844) ([kenyodarz](https://github.com/kenyodarz))
- build\(deps\): bump gradle/actions from 6.0.0 to 6.0.1 [\#843](https://github.com/bancolombia/scaffold-clean-architecture/pull/843) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump gradle/actions from 5.0.2 to 6.0.0 [\#842](https://github.com/bancolombia/scaffold-clean-architecture/pull/842) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump github/codeql-action from 4.33.0 to 4.34.1 [\#840](https://github.com/bancolombia/scaffold-clean-architecture/pull/840) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump step-security/harden-runner from 2.15.1 to 2.16.0 [\#839](https://github.com/bancolombia/scaffold-clean-architecture/pull/839) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump github/codeql-action from 4.32.6 to 4.33.0 [\#838](https://github.com/bancolombia/scaffold-clean-architecture/pull/838) ([dependabot[bot]](https://github.com/apps/dependabot))
- refactor\(ModuleBuilder\): change childBuildFiles and childProjectDirs to use File objects [\#837](https://github.com/bancolombia/scaffold-clean-architecture/pull/837) ([luisgomez29](https://github.com/luisgomez29))

## [v4.3.0](https://github.com/bancolombia/scaffold-clean-architecture/tree/v4.3.0) (2026-03-16)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v4.2.0...v4.3.0)

**Merged pull requests:**

- refactor\(gradle\): implement Gradle version retrieval from API [\#836](https://github.com/bancolombia/scaffold-clean-architecture/pull/836) ([luisgomez29](https://github.com/luisgomez29))
- build\(deps\): bump dorny/paths-filter from 4.0.0 to 4.0.1 [\#835](https://github.com/bancolombia/scaffold-clean-architecture/pull/835) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump actions/create-github-app-token from 2.2.1 to 3.0.0 [\#834](https://github.com/bancolombia/scaffold-clean-architecture/pull/834) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump dorny/paths-filter from 3.0.2 to 4.0.0 [\#833](https://github.com/bancolombia/scaffold-clean-architecture/pull/833) ([dependabot[bot]](https://github.com/apps/dependabot))
- chore\(upgradeAction\): update Lombok and Jackson versions for compatiblity [\#832](https://github.com/bancolombia/scaffold-clean-architecture/pull/832) ([luisgomez29](https://github.com/luisgomez29))
- chore\(upgradeAction\): update pitestReportAggregate for Gradle configuration cache compatibility [\#831](https://github.com/bancolombia/scaffold-clean-architecture/pull/831) ([luisgomez29](https://github.com/luisgomez29))
- refactor\(ModuleBuilder\): streamline file and directory operations in FileUtils [\#830](https://github.com/bancolombia/scaffold-clean-architecture/pull/830) ([luisgomez29](https://github.com/luisgomez29))
- chore\(templates\): handle notifications in AsyncEventHandler and introduce DirectGateway for ReactiveDirectAsyncGateway [\#829](https://github.com/bancolombia/scaffold-clean-architecture/pull/829) ([andres620x](https://github.com/andres620x))
- feat\(agent\): add Kafka producer and consumer configurations, implement chat gateway and response handling [\#824](https://github.com/bancolombia/scaffold-clean-architecture/pull/824) ([kenyodarz](https://github.com/kenyodarz))
- build\(deps\): update dependencies [\#819](https://github.com/bancolombia/scaffold-clean-architecture/pull/819) ([app-toolkit-opensource-innersource[bot]](https://github.com/apps/app-toolkit-opensource-innersource))

## [v4.2.0](https://github.com/bancolombia/scaffold-clean-architecture/tree/v4.2.0) (2026-03-09)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v4.1.1...v4.2.0)

**Merged pull requests:**

- feat: Add support for Gradle Configuration Cache [\#828](https://github.com/bancolombia/scaffold-clean-architecture/pull/828) ([luisgomez29](https://github.com/luisgomez29))
- build\(deps\): bump github/codeql-action from 4.32.5 to 4.32.6 [\#827](https://github.com/bancolombia/scaffold-clean-architecture/pull/827) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump step-security/harden-runner from 2.15.0 to 2.15.1 [\#826](https://github.com/bancolombia/scaffold-clean-architecture/pull/826) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump actions/dependency-review-action from 4.8.3 to 4.9.0 [\#822](https://github.com/bancolombia/scaffold-clean-architecture/pull/822) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump actions/setup-node from 6.2.0 to 6.3.0 [\#821](https://github.com/bancolombia/scaffold-clean-architecture/pull/821) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump github/codeql-action from 4.32.4 to 4.32.5 [\#820](https://github.com/bancolombia/scaffold-clean-architecture/pull/820) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump actions/upload-artifact from 5.0.0 to 7.0.0 [\#818](https://github.com/bancolombia/scaffold-clean-architecture/pull/818) ([dependabot[bot]](https://github.com/apps/dependabot))

## [v4.1.1](https://github.com/bancolombia/scaffold-clean-architecture/tree/v4.1.1) (2026-02-25)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v4.1.0...v4.1.1)

**Closed issues:**

- Hardcoded package name in Utils.java.mustache [\#810](https://github.com/bancolombia/scaffold-clean-architecture/issues/810)

**Merged pull requests:**

- build\(deps\): bump step-security/harden-runner from 2.14.2 to 2.15.0 [\#817](https://github.com/bancolombia/scaffold-clean-architecture/pull/817) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump gradle/actions from 5.0.1 to 5.0.2 [\#816](https://github.com/bancolombia/scaffold-clean-architecture/pull/816) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump github/codeql-action from 4.32.3 to 4.32.4 [\#815](https://github.com/bancolombia/scaffold-clean-architecture/pull/815) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump actions/dependency-review-action from 4.8.2 to 4.8.3 [\#813](https://github.com/bancolombia/scaffold-clean-architecture/pull/813) ([dependabot[bot]](https://github.com/apps/dependabot))
- ci: update GitHub app token action [\#812](https://github.com/bancolombia/scaffold-clean-architecture/pull/812) ([luisgomez29](https://github.com/luisgomez29))
- chore\(utils\): update import statements to use package placeholder [\#811](https://github.com/bancolombia/scaffold-clean-architecture/pull/811) ([luisgomez29](https://github.com/luisgomez29))
- docs: update package-lock.json [\#809](https://github.com/bancolombia/scaffold-clean-architecture/pull/809) ([luisgomez29](https://github.com/luisgomez29))
- chore: update GitHub app token action and clean up documentation [\#808](https://github.com/bancolombia/scaffold-clean-architecture/pull/808) ([luisgomez29](https://github.com/luisgomez29))
- build\(deps\): bump github/codeql-action from 4.32.2 to 4.32.3 [\#807](https://github.com/bancolombia/scaffold-clean-architecture/pull/807) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump step-security/harden-runner from 2.14.1 to 2.14.2 [\#806](https://github.com/bancolombia/scaffold-clean-architecture/pull/806) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump github/codeql-action from 4.32.1 to 4.32.2 [\#805](https://github.com/bancolombia/scaffold-clean-architecture/pull/805) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump github/codeql-action from 4.32.0 to 4.32.1 [\#803](https://github.com/bancolombia/scaffold-clean-architecture/pull/803) ([dependabot[bot]](https://github.com/apps/dependabot))
- fix\(deps\): update dependencies [\#802](https://github.com/bancolombia/scaffold-clean-architecture/pull/802) ([app-toolkit-opensource-innersource[bot]](https://github.com/apps/app-toolkit-opensource-innersource))
- build\(deps\): bump gradle/actions from 5.0.0 to 5.0.1 [\#801](https://github.com/bancolombia/scaffold-clean-architecture/pull/801) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump step-security/harden-runner from 2.13.3 to 2.14.1 [\#800](https://github.com/bancolombia/scaffold-clean-architecture/pull/800) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump github/codeql-action from 4.31.11 to 4.32.0 [\#799](https://github.com/bancolombia/scaffold-clean-architecture/pull/799) ([dependabot[bot]](https://github.com/apps/dependabot))

## [v4.1.0](https://github.com/bancolombia/scaffold-clean-architecture/tree/v4.1.0) (2026-01-26)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v4.0.5...v4.1.0)

**Merged pull requests:**

- build\(deps\): bump github/codeql-action from 4.31.10 to 4.31.11 [\#798](https://github.com/bancolombia/scaffold-clean-architecture/pull/798) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump actions/checkout from 6.0.1 to 6.0.2 [\#797](https://github.com/bancolombia/scaffold-clean-architecture/pull/797) ([dependabot[bot]](https://github.com/apps/dependabot))
- feat\(entrypoint\): Add MCP Security and Audit capabilities, configuration, and dependencies [\#796](https://github.com/bancolombia/scaffold-clean-architecture/pull/796) ([kenyodarz](https://github.com/kenyodarz))
- build\(deps\): bump peter-evans/create-pull-request from 7.0.9 to 8.1.0 [\#795](https://github.com/bancolombia/scaffold-clean-architecture/pull/795) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump actions/setup-java from 5.0.0 to 5.2.0 [\#794](https://github.com/bancolombia/scaffold-clean-architecture/pull/794) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): fix update plugin version [\#792](https://github.com/bancolombia/scaffold-clean-architecture/pull/792) ([luisgomez29](https://github.com/luisgomez29))
- build\(deps\): bump actions/setup-node from 6.1.0 to 6.2.0 [\#791](https://github.com/bancolombia/scaffold-clean-architecture/pull/791) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump github/codeql-action from 4.31.9 to 4.31.10 [\#790](https://github.com/bancolombia/scaffold-clean-architecture/pull/790) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): update dependencies [\#789](https://github.com/bancolombia/scaffold-clean-architecture/pull/789) ([app-toolkit-opensource-innersource[bot]](https://github.com/apps/app-toolkit-opensource-innersource))
- build\(deps\): bump qs and express in /docs [\#788](https://github.com/bancolombia/scaffold-clean-architecture/pull/788) ([dependabot[bot]](https://github.com/apps/dependabot))

## [v4.0.5](https://github.com/bancolombia/scaffold-clean-architecture/tree/v4.0.5) (2025-12-29)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v4.0.4...v4.0.5)

**Merged pull requests:**

- fix\(deps\): update dependencies [\#787](https://github.com/bancolombia/scaffold-clean-architecture/pull/787) ([app-toolkit-opensource-innersource[bot]](https://github.com/apps/app-toolkit-opensource-innersource))

## [v4.0.4](https://github.com/bancolombia/scaffold-clean-architecture/tree/v4.0.4) (2025-12-23)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v4.0.3...v4.0.4)

**Merged pull requests:**

- fix\(sonar\): project and generated projects issues [\#785](https://github.com/bancolombia/scaffold-clean-architecture/pull/785) ([juancgalvis](https://github.com/juancgalvis))

## [v4.0.3](https://github.com/bancolombia/scaffold-clean-architecture/tree/v4.0.3) (2025-12-22)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v4.0.2...v4.0.3)

**Merged pull requests:**

- fix\(upgradeAction\): update package references for Spring Boot 4 compatibility [\#784](https://github.com/bancolombia/scaffold-clean-architecture/pull/784) ([luisgomez29](https://github.com/luisgomez29))

## [v4.0.2](https://github.com/bancolombia/scaffold-clean-architecture/tree/v4.0.2) (2025-12-22)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v4.0.1...v4.0.2)

**Merged pull requests:**

- fix\(deps\): update dependencies [\#783](https://github.com/bancolombia/scaffold-clean-architecture/pull/783) ([app-toolkit-opensource-innersource[bot]](https://github.com/apps/app-toolkit-opensource-innersource))

## [v4.0.1](https://github.com/bancolombia/scaffold-clean-architecture/tree/v4.0.1) (2025-12-19)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v4.0.0...v4.0.1)

**Closed issues:**

- Update generic issue format for external issues of ArchUnit [\#606](https://github.com/bancolombia/scaffold-clean-architecture/issues/606)

**Merged pull requests:**

- fix\(deps\): update dependencies [\#782](https://github.com/bancolombia/scaffold-clean-architecture/pull/782) ([app-toolkit-opensource-innersource[bot]](https://github.com/apps/app-toolkit-opensource-innersource))
- build\(deps\): bump github/codeql-action from 4.31.6 to 4.31.9 [\#781](https://github.com/bancolombia/scaffold-clean-architecture/pull/781) ([dependabot[bot]](https://github.com/apps/dependabot))

## [v4.0.0](https://github.com/bancolombia/scaffold-clean-architecture/tree/v4.0.0) (2025-12-17)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v3.28.0...v4.0.0)

**Merged pull requests:**

- build: add git dependency for semantic release [\#780](https://github.com/bancolombia/scaffold-clean-architecture/pull/780) ([juancgalvis](https://github.com/juancgalvis))
- feat!: Support for Java 25 and Spring Boot 4 [\#777](https://github.com/bancolombia/scaffold-clean-architecture/pull/777) ([luisgomez29](https://github.com/luisgomez29))

## [v3.28.0](https://github.com/bancolombia/scaffold-clean-architecture/tree/v3.28.0) (2025-12-03)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v3.27.0...v3.28.0)

**Merged pull requests:**

- build\(deps\): bump step-security/harden-runner from 2.13.2 to 2.13.3 [\#770](https://github.com/bancolombia/scaffold-clean-architecture/pull/770) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump actions/setup-node from 6.0.0 to 6.1.0 [\#769](https://github.com/bancolombia/scaffold-clean-architecture/pull/769) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump actions/checkout from 5.0.1 to 6.0.1 [\#768](https://github.com/bancolombia/scaffold-clean-architecture/pull/768) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump github/codeql-action from 4.31.4 to 4.31.6 [\#767](https://github.com/bancolombia/scaffold-clean-architecture/pull/767) ([dependabot[bot]](https://github.com/apps/dependabot))
- feat\(entrypoint\): add MCP \(Model Context Protocol\) for Spring AI servers [\#765](https://github.com/bancolombia/scaffold-clean-architecture/pull/765) ([kenyodarz](https://github.com/kenyodarz))
- build\(deps\): bump peter-evans/create-pull-request from 7.0.8 to 7.0.9 [\#761](https://github.com/bancolombia/scaffold-clean-architecture/pull/761) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump github/codeql-action from 4.31.3 to 4.31.4 [\#759](https://github.com/bancolombia/scaffold-clean-architecture/pull/759) ([dependabot[bot]](https://github.com/apps/dependabot))

## [v3.27.0](https://github.com/bancolombia/scaffold-clean-architecture/tree/v3.27.0) (2025-11-19)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v3.26.4...v3.27.0)

**Merged pull requests:**

- feat\(swagger\): migrate from SpringFox to springdoc-openapi [\#753](https://github.com/bancolombia/scaffold-clean-architecture/pull/753) ([emerdeveloper](https://github.com/emerdeveloper))

## [v3.26.4](https://github.com/bancolombia/scaffold-clean-architecture/tree/v3.26.4) (2025-11-19)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v3.26.3...v3.26.4)

**Merged pull requests:**

- build\(deps\): bump github/codeql-action from 4.31.2 to 4.31.3 [\#758](https://github.com/bancolombia/scaffold-clean-architecture/pull/758) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump actions/dependency-review-action from 4.8.1 to 4.8.2 [\#757](https://github.com/bancolombia/scaffold-clean-architecture/pull/757) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump actions/checkout from 5.0.0 to 5.0.1 [\#756](https://github.com/bancolombia/scaffold-clean-architecture/pull/756) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): update dependencies [\#754](https://github.com/bancolombia/scaffold-clean-architecture/pull/754) ([app-toolkit-opensource-innersource[bot]](https://github.com/apps/app-toolkit-opensource-innersource))

## [v3.26.3](https://github.com/bancolombia/scaffold-clean-architecture/tree/v3.26.3) (2025-11-15)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v3.26.2...v3.26.3)

**Merged pull requests:**

- build\(deps\): bump step-security/harden-runner from 2.13.1 to 2.13.2 [\#752](https://github.com/bancolombia/scaffold-clean-architecture/pull/752) ([dependabot[bot]](https://github.com/apps/dependabot))
- docs\(ca\): include short form command in project generation docs [\#751](https://github.com/bancolombia/scaffold-clean-architecture/pull/751) ([harlanenciso112](https://github.com/harlanenciso112))
- build\(deps\): bump github/codeql-action from 3.30.6 to 4.31.2 [\#750](https://github.com/bancolombia/scaffold-clean-architecture/pull/750) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump actions/upload-artifact from 4.6.2 to 5.0.0 [\#748](https://github.com/bancolombia/scaffold-clean-architecture/pull/748) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump actions/setup-node from 5.0.0 to 6.0.0 [\#745](https://github.com/bancolombia/scaffold-clean-architecture/pull/745) ([dependabot[bot]](https://github.com/apps/dependabot))
- fix\(deps\): update dependencies [\#744](https://github.com/bancolombia/scaffold-clean-architecture/pull/744) ([app-toolkit-opensource-innersource[bot]](https://github.com/apps/app-toolkit-opensource-innersource))
- build\(deps\): bump actions/dependency-review-action from 4.8.0 to 4.8.1 [\#742](https://github.com/bancolombia/scaffold-clean-architecture/pull/742) ([dependabot[bot]](https://github.com/apps/dependabot))

## [v3.26.2](https://github.com/bancolombia/scaffold-clean-architecture/tree/v3.26.2) (2025-10-07)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v3.26.1...v3.26.2)

**Merged pull requests:**

- build\(deps\): bump github/codeql-action from 3.30.0 to 3.30.6 [\#739](https://github.com/bancolombia/scaffold-clean-architecture/pull/739) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump gradle/actions from 4.4.2 to 5.0.0 [\#738](https://github.com/bancolombia/scaffold-clean-architecture/pull/738) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump ossf/scorecard-action from 2.4.2 to 2.4.3 [\#737](https://github.com/bancolombia/scaffold-clean-architecture/pull/737) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump actions/dependency-review-action from 4.7.3 to 4.8.0 [\#734](https://github.com/bancolombia/scaffold-clean-architecture/pull/734) ([dependabot[bot]](https://github.com/apps/dependabot))
- fix\(gradle\): refactor gradle tasks to use lazy property providers for configuration caching [\#723](https://github.com/bancolombia/scaffold-clean-architecture/pull/723) ([luisgomez29](https://github.com/luisgomez29))
- build\(deps\): bump step-security/harden-runner from 2.13.0 to 2.13.1 [\#719](https://github.com/bancolombia/scaffold-clean-architecture/pull/719) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump actions/setup-node from 4 to 5 [\#716](https://github.com/bancolombia/scaffold-clean-architecture/pull/716) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump actions/setup-java from 4.7.1 to 5.0.0 [\#715](https://github.com/bancolombia/scaffold-clean-architecture/pull/715) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump actions/upload-pages-artifact from 3 to 4 [\#714](https://github.com/bancolombia/scaffold-clean-architecture/pull/714) ([dependabot[bot]](https://github.com/apps/dependabot))

## [v3.26.1](https://github.com/bancolombia/scaffold-clean-architecture/tree/v3.26.1) (2025-09-03)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v3.26.0...v3.26.1)

**Merged pull requests:**

- build\(deps\): bump github/codeql-action from 3.29.2 to 3.30.0 [\#713](https://github.com/bancolombia/scaffold-clean-architecture/pull/713) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump actions/dependency-review-action from 4.7.1 to 4.7.3 [\#711](https://github.com/bancolombia/scaffold-clean-architecture/pull/711) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump amannn/action-semantic-pull-request from 5.5.3 to 6.1.1 [\#708](https://github.com/bancolombia/scaffold-clean-architecture/pull/708) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump actions/checkout from 4 to 5 [\#701](https://github.com/bancolombia/scaffold-clean-architecture/pull/701) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump gradle/actions from 3.5.0 to 4.4.2 [\#697](https://github.com/bancolombia/scaffold-clean-architecture/pull/697) ([dependabot[bot]](https://github.com/apps/dependabot))
- fix\(deps\): update dependencies [\#690](https://github.com/bancolombia/scaffold-clean-architecture/pull/690) ([app-toolkit-opensource-innersource[bot]](https://github.com/apps/app-toolkit-opensource-innersource))

## [v3.26.0](https://github.com/bancolombia/scaffold-clean-architecture/tree/v3.26.0) (2025-09-03)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v3.25.0...v3.26.0)

**Merged pull requests:**

- feat\(eda-kaizen\):  subscripcion a topicos con kafka strimzi ep y da [\#712](https://github.com/bancolombia/scaffold-clean-architecture/pull/712) ([HP0281](https://github.com/HP0281))
- feat\(docs\): improve generate driven adapter [\#709](https://github.com/bancolombia/scaffold-clean-architecture/pull/709) ([santitigaga](https://github.com/santitigaga))

## [v3.25.0](https://github.com/bancolombia/scaffold-clean-architecture/tree/v3.25.0) (2025-08-06)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v3.24.0...v3.25.0)

**Merged pull requests:**

- feat\(docs\): Add Comprehensive Guide to Gradle Caching [\#696](https://github.com/bancolombia/scaffold-clean-architecture/pull/696) ([luisgomez29](https://github.com/luisgomez29))

## [v3.24.0](https://github.com/bancolombia/scaffold-clean-architecture/tree/v3.24.0) (2025-08-01)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v3.23.2...v3.24.0)

**Merged pull requests:**

- feat: add update action for SonarQube properties [\#694](https://github.com/bancolombia/scaffold-clean-architecture/pull/694) ([luisgomez29](https://github.com/luisgomez29))

## [v3.23.2](https://github.com/bancolombia/scaffold-clean-architecture/tree/v3.23.2) (2025-07-18)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v3.23.1...v3.23.2)

**Merged pull requests:**

- fix\(release\): Update dependencies and release [\#689](https://github.com/bancolombia/scaffold-clean-architecture/pull/689) ([juancgalvis](https://github.com/juancgalvis))
- build\(deps\): bump on-headers and compression in /docs [\#688](https://github.com/bancolombia/scaffold-clean-architecture/pull/688) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump step-security/harden-runner from 2.12.1 to 2.13.0 [\#687](https://github.com/bancolombia/scaffold-clean-architecture/pull/687) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump github/codeql-action from 3.29.0 to 3.29.2 [\#684](https://github.com/bancolombia/scaffold-clean-architecture/pull/684) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump brace-expansion from 1.1.11 to 1.1.12 in /docs [\#682](https://github.com/bancolombia/scaffold-clean-architecture/pull/682) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump github/codeql-action from 3.28.19 to 3.29.0 [\#681](https://github.com/bancolombia/scaffold-clean-architecture/pull/681) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump step-security/harden-runner from 2.12.0 to 2.12.1 [\#680](https://github.com/bancolombia/scaffold-clean-architecture/pull/680) ([dependabot[bot]](https://github.com/apps/dependabot))

## [v3.23.1](https://github.com/bancolombia/scaffold-clean-architecture/tree/v3.23.1) (2025-06-05)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v3.23.0...v3.23.1)

**Merged pull requests:**

- build\(deps\): bump github/codeql-action from 3.28.15 to 3.28.19 [\#678](https://github.com/bancolombia/scaffold-clean-architecture/pull/678) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump ossf/scorecard-action from 2.4.1 to 2.4.2 [\#677](https://github.com/bancolombia/scaffold-clean-architecture/pull/677) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump actions/dependency-review-action from 4.6.0 to 4.7.1 [\#674](https://github.com/bancolombia/scaffold-clean-architecture/pull/674) ([dependabot[bot]](https://github.com/apps/dependabot))
- fix\(deps\): update dependencies [\#671](https://github.com/bancolombia/scaffold-clean-architecture/pull/671) ([app-toolkit-opensource-innersource[bot]](https://github.com/apps/app-toolkit-opensource-innersource))
- build\(deps\): bump step-security/harden-runner from 2.11.1 to 2.12.0 [\#669](https://github.com/bancolombia/scaffold-clean-architecture/pull/669) ([dependabot[bot]](https://github.com/apps/dependabot))

## [v3.23.0](https://github.com/bancolombia/scaffold-clean-architecture/tree/v3.23.0) (2025-05-23)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v3.22.4...v3.23.0)

**Merged pull requests:**

- feat\(gradle\): Add gradle cache upgrade action [\#676](https://github.com/bancolombia/scaffold-clean-architecture/pull/676) ([luisgomez29](https://github.com/luisgomez29))

## [v3.22.4](https://github.com/bancolombia/scaffold-clean-architecture/tree/v3.22.4) (2025-04-21)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v3.22.3...v3.22.4)

**Merged pull requests:**

- fix\(build\): update release actions [\#666](https://github.com/bancolombia/scaffold-clean-architecture/pull/666) ([juancgalvis](https://github.com/juancgalvis))

## [v3.22.3](https://github.com/bancolombia/scaffold-clean-architecture/tree/v3.22.3) (2025-04-21)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v3.22.2...v3.22.3)

**Merged pull requests:**

- fix\(deps\): update dependencies [\#663](https://github.com/bancolombia/scaffold-clean-architecture/pull/663) ([app-toolkit-opensource-innersource[bot]](https://github.com/apps/app-toolkit-opensource-innersource))

## [v3.22.2](https://github.com/bancolombia/scaffold-clean-architecture/tree/v3.22.2) (2025-04-21)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v3.22.1...v3.22.2)

**Merged pull requests:**

- fix\(acceptance-test\): Configure karate and gradle tasks for Acceptance Test project template [\#665](https://github.com/bancolombia/scaffold-clean-architecture/pull/665) ([santicalleg](https://github.com/santicalleg))
- build\(deps\): bump http-proxy-middleware from 2.0.7 to 2.0.9 in /docs [\#664](https://github.com/bancolombia/scaffold-clean-architecture/pull/664) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump actions/setup-java from 4.7.0 to 4.7.1 [\#662](https://github.com/bancolombia/scaffold-clean-architecture/pull/662) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump github/codeql-action from 3.28.13 to 3.28.15 [\#661](https://github.com/bancolombia/scaffold-clean-architecture/pull/661) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump actions/dependency-review-action from 4.5.0 to 4.6.0 [\#660](https://github.com/bancolombia/scaffold-clean-architecture/pull/660) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump actions/upload-artifact from 4.6.0 to 4.6.2 [\#659](https://github.com/bancolombia/scaffold-clean-architecture/pull/659) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump estree-util-value-to-estree from 3.1.2 to 3.3.3 in /docs [\#658](https://github.com/bancolombia/scaffold-clean-architecture/pull/658) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(examples-ca\): update dependencies [\#657](https://github.com/bancolombia/scaffold-clean-architecture/pull/657) ([luisgomez29](https://github.com/luisgomez29))

## [v3.22.1](https://github.com/bancolombia/scaffold-clean-architecture/tree/v3.22.1) (2025-04-08)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v3.22.0...v3.22.1)

**Merged pull requests:**

- fix\(deps\): update dependencies [\#636](https://github.com/bancolombia/scaffold-clean-architecture/pull/636) ([app-toolkit-opensource-innersource[bot]](https://github.com/apps/app-toolkit-opensource-innersource))

## [v3.22.0](https://github.com/bancolombia/scaffold-clean-architecture/tree/v3.22.0) (2025-04-08)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v3.21.0...v3.22.0)

**Merged pull requests:**

- build\(deps\): bump @babel/runtime from 7.24.4 to 7.27.0 in /docs [\#656](https://github.com/bancolombia/scaffold-clean-architecture/pull/656) ([dependabot[bot]](https://github.com/apps/dependabot))
- feat\(gradle\): set Java version 21 as default to generate a new project [\#646](https://github.com/bancolombia/scaffold-clean-architecture/pull/646) ([luisgomez29](https://github.com/luisgomez29))

## [v3.21.0](https://github.com/bancolombia/scaffold-clean-architecture/tree/v3.21.0) (2025-04-07)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v3.20.15...v3.21.0)

**Closed issues:**

- Imperative Driven Adapter Generated Instead of Reactive for JPA with gradle gda --type jpa [\#642](https://github.com/bancolombia/scaffold-clean-architecture/issues/642)

**Merged pull requests:**

- build\(deps\): bump image-size from 1.1.1 to 1.2.1 in /docs [\#655](https://github.com/bancolombia/scaffold-clean-architecture/pull/655) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump step-security/harden-runner from 2.10.4 to 2.11.1 [\#654](https://github.com/bancolombia/scaffold-clean-architecture/pull/654) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump github/codeql-action from 3.28.2 to 3.28.13 [\#652](https://github.com/bancolombia/scaffold-clean-architecture/pull/652) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump @babel/helpers from 7.24.4 to 7.26.10 in /docs [\#650](https://github.com/bancolombia/scaffold-clean-architecture/pull/650) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump @babel/runtime-corejs3 from 7.24.4 to 7.26.10 in /docs [\#649](https://github.com/bancolombia/scaffold-clean-architecture/pull/649) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump prismjs from 1.29.0 to 1.30.0 in /docs [\#648](https://github.com/bancolombia/scaffold-clean-architecture/pull/648) ([dependabot[bot]](https://github.com/apps/dependabot))
- feat\(gradle\): add UpgradeAction for gradle 8.13 [\#645](https://github.com/bancolombia/scaffold-clean-architecture/pull/645) ([luisgomez29](https://github.com/luisgomez29))
- build\(deps\): bump peter-evans/create-pull-request from 7.0.6 to 7.0.8 [\#643](https://github.com/bancolombia/scaffold-clean-architecture/pull/643) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump ossf/scorecard-action from 2.4.0 to 2.4.1 [\#639](https://github.com/bancolombia/scaffold-clean-architecture/pull/639) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump actions/setup-java from 4.6.0 to 4.7.0 [\#630](https://github.com/bancolombia/scaffold-clean-architecture/pull/630) ([dependabot[bot]](https://github.com/apps/dependabot))

## [v3.20.15](https://github.com/bancolombia/scaffold-clean-architecture/tree/v3.20.15) (2025-02-03)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v3.20.14...v3.20.15)

**Merged pull requests:**

- fix\(deps\): update dependencies [\#628](https://github.com/bancolombia/scaffold-clean-architecture/pull/628) ([app-toolkit-opensource-innersource[bot]](https://github.com/apps/app-toolkit-opensource-innersource))

## [v3.20.14](https://github.com/bancolombia/scaffold-clean-architecture/tree/v3.20.14) (2025-02-03)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v3.20.13...v3.20.14)

**Merged pull requests:**

- fix: replace System.out.println with logging in command and even… [\#634](https://github.com/bancolombia/scaffold-clean-architecture/pull/634) ([AndresFelipe11](https://github.com/AndresFelipe11))

## [v3.20.13](https://github.com/bancolombia/scaffold-clean-architecture/tree/v3.20.13) (2025-01-23)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v3.20.12...v3.20.13)

**Merged pull requests:**

- fix: Add api performance-test when reactive-web or api-rest modules exists [\#625](https://github.com/bancolombia/scaffold-clean-architecture/pull/625) ([santicalleg](https://github.com/santicalleg))

## [v3.20.12](https://github.com/bancolombia/scaffold-clean-architecture/tree/v3.20.12) (2025-01-22)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v3.20.11...v3.20.12)

**Merged pull requests:**

- build\(deps\): bump path-to-regexp, serve-handler and express in /docs [\#623](https://github.com/bancolombia/scaffold-clean-architecture/pull/623) ([dependabot[bot]](https://github.com/apps/dependabot))
- fix\(update\): Check versions when updating dependencies to avoid downgrades [\#622](https://github.com/bancolombia/scaffold-clean-architecture/pull/622) ([juancgalvis](https://github.com/juancgalvis))

## [v3.20.11](https://github.com/bancolombia/scaffold-clean-architecture/tree/v3.20.11) (2025-01-22)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v3.20.10...v3.20.11)

**Merged pull requests:**

- build\(deps\): bump github/codeql-action from 3.28.1 to 3.28.2 [\#621](https://github.com/bancolombia/scaffold-clean-architecture/pull/621) ([dependabot[bot]](https://github.com/apps/dependabot))
- fix\(acceptance-test\): New acceptance test when reactive-web or api-rest component exists [\#620](https://github.com/bancolombia/scaffold-clean-architecture/pull/620) ([santicalleg](https://github.com/santicalleg))
- build\(deps\): bump step-security/harden-runner from 2.10.3 to 2.10.4 [\#619](https://github.com/bancolombia/scaffold-clean-architecture/pull/619) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump github/codeql-action from 3.28.0 to 3.28.1 [\#616](https://github.com/bancolombia/scaffold-clean-architecture/pull/616) ([dependabot[bot]](https://github.com/apps/dependabot))

## [v3.20.10](https://github.com/bancolombia/scaffold-clean-architecture/tree/v3.20.10) (2025-01-13)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v3.20.9...v3.20.10)

**Merged pull requests:**

- fix: add config test when router option is true [\#618](https://github.com/bancolombia/scaffold-clean-architecture/pull/618) ([santicalleg](https://github.com/santicalleg))

## [v3.20.9](https://github.com/bancolombia/scaffold-clean-architecture/tree/v3.20.9) (2025-01-10)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v3.20.8...v3.20.9)

**Merged pull requests:**

- build\(deps\): bump actions/upload-artifact from 4.5.0 to 4.6.0 [\#615](https://github.com/bancolombia/scaffold-clean-architecture/pull/615) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump step-security/harden-runner from 2.10.2 to 2.10.3 [\#614](https://github.com/bancolombia/scaffold-clean-architecture/pull/614) ([dependabot[bot]](https://github.com/apps/dependabot))
- test: add entry points tests to cover cors and security headers [\#613](https://github.com/bancolombia/scaffold-clean-architecture/pull/613) ([santicalleg](https://github.com/santicalleg))
- fix\(deps\): update dependencies [\#611](https://github.com/bancolombia/scaffold-clean-architecture/pull/611) ([app-toolkit-opensource-innersource[bot]](https://github.com/apps/app-toolkit-opensource-innersource))
- build\(deps\): bump peter-evans/create-pull-request from 7.0.5 to 7.0.6 [\#610](https://github.com/bancolombia/scaffold-clean-architecture/pull/610) ([dependabot[bot]](https://github.com/apps/dependabot))

## [v3.20.8](https://github.com/bancolombia/scaffold-clean-architecture/tree/v3.20.8) (2024-12-28)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v3.20.7...v3.20.8)

**Merged pull requests:**

- fix\(deps\): update dependencies [\#609](https://github.com/bancolombia/scaffold-clean-architecture/pull/609) ([app-toolkit-opensource-innersource[bot]](https://github.com/apps/app-toolkit-opensource-innersource))
- build\(deps\): bump github/codeql-action from 3.27.9 to 3.28.0 [\#608](https://github.com/bancolombia/scaffold-clean-architecture/pull/608) ([dependabot[bot]](https://github.com/apps/dependabot))

## [v3.20.7](https://github.com/bancolombia/scaffold-clean-architecture/tree/v3.20.7) (2024-12-19)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v3.20.6...v3.20.7)

**Merged pull requests:**

- fix\(kafka-test\): Add unit tests to driven adapter async event bus  [\#607](https://github.com/bancolombia/scaffold-clean-architecture/pull/607) ([juancgalvis](https://github.com/juancgalvis))

## [v3.20.6](https://github.com/bancolombia/scaffold-clean-architecture/tree/v3.20.6) (2024-12-19)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v3.20.5...v3.20.6)

**Merged pull requests:**

- build\(deps\): bump actions/upload-artifact from 4.4.3 to 4.5.0 [\#605](https://github.com/bancolombia/scaffold-clean-architecture/pull/605) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump actions/setup-java from 4.5.0 to 4.6.0 [\#604](https://github.com/bancolombia/scaffold-clean-architecture/pull/604) ([dependabot[bot]](https://github.com/apps/dependabot))
- fix\(deps\): update dependencies [\#603](https://github.com/bancolombia/scaffold-clean-architecture/pull/603) ([app-toolkit-opensource-innersource[bot]](https://github.com/apps/app-toolkit-opensource-innersource))
- build\(deps\): bump github/codeql-action from 3.27.7 to 3.27.9 [\#602](https://github.com/bancolombia/scaffold-clean-architecture/pull/602) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump nanoid from 3.3.7 to 3.3.8 in /docs [\#601](https://github.com/bancolombia/scaffold-clean-architecture/pull/601) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump github/codeql-action from 3.27.6 to 3.27.7 [\#600](https://github.com/bancolombia/scaffold-clean-architecture/pull/600) ([dependabot[bot]](https://github.com/apps/dependabot))

## [v3.20.5](https://github.com/bancolombia/scaffold-clean-architecture/tree/v3.20.5) (2024-12-09)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v3.20.4...v3.20.5)

**Merged pull requests:**

- ci\(pr\): check pull request branch [\#597](https://github.com/bancolombia/scaffold-clean-architecture/pull/597) ([juancgalvis](https://github.com/juancgalvis))
- ci\(pr\): check pull request branch [\#596](https://github.com/bancolombia/scaffold-clean-architecture/pull/596) ([juancgalvis](https://github.com/juancgalvis))
- build\(deps\): bump github/codeql-action from 3.27.5 to 3.27.6 [\#594](https://github.com/bancolombia/scaffold-clean-architecture/pull/594) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump eclipse-temurin from 21-jdk-alpine to 23-jdk-alpine in /examples-ca/channel-operations/deployment [\#593](https://github.com/bancolombia/scaffold-clean-architecture/pull/593) ([dependabot[bot]](https://github.com/apps/dependabot))
- fix\(deps\): update dependencies [\#591](https://github.com/bancolombia/scaffold-clean-architecture/pull/591) ([app-toolkit-opensource-innersource[bot]](https://github.com/apps/app-toolkit-opensource-innersource))

## [v3.20.4](https://github.com/bancolombia/scaffold-clean-architecture/tree/v3.20.4) (2024-12-04)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v3.20.3...v3.20.4)

**Merged pull requests:**

- fix\(release\): Setup java 17 in release action [\#595](https://github.com/bancolombia/scaffold-clean-architecture/pull/595) ([juancgalvis](https://github.com/juancgalvis))

## [v3.20.3](https://github.com/bancolombia/scaffold-clean-architecture/tree/v3.20.3) (2024-11-25)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v3.20.2...v3.20.3)

**Merged pull requests:**

- fix\(build\): Update commons templates [\#590](https://github.com/bancolombia/scaffold-clean-architecture/pull/590) ([juparog](https://github.com/juparog))

## [v3.20.2](https://github.com/bancolombia/scaffold-clean-architecture/tree/v3.20.2) (2024-11-21)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v3.20.1...v3.20.2)

**Closed issues:**

- UpgradeAction for gradle 8.11 duplicates java block if this is executed in multiple times [\#585](https://github.com/bancolombia/scaffold-clean-architecture/issues/585)

**Merged pull requests:**

- fix\(build\): Update reactive commons templates [\#589](https://github.com/bancolombia/scaffold-clean-architecture/pull/589) ([juancgalvis](https://github.com/juancgalvis))
- build\(deps\): bump github/codeql-action from 3.27.4 to 3.27.5 [\#588](https://github.com/bancolombia/scaffold-clean-architecture/pull/588) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump actions/dependency-review-action from 4.4.0 to 4.5.0 [\#587](https://github.com/bancolombia/scaffold-clean-architecture/pull/587) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump step-security/harden-runner from 2.10.1 to 2.10.2 [\#584](https://github.com/bancolombia/scaffold-clean-architecture/pull/584) ([dependabot[bot]](https://github.com/apps/dependabot))

## [v3.20.1](https://github.com/bancolombia/scaffold-clean-architecture/tree/v3.20.1) (2024-11-20)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v3.20.0...v3.20.1)

**Closed issues:**

- No es claro donde debe estar el archivo yaml para el comando de creación de entry point webflux [\#570](https://github.com/bancolombia/scaffold-clean-architecture/issues/570)

**Merged pull requests:**

- fix\(gradle\): fix UpgradeAction for gradle 8.11 [\#586](https://github.com/bancolombia/scaffold-clean-architecture/pull/586) ([luisgomez29](https://github.com/luisgomez29))
- refactor\(resources\): update configuration properties with records [\#525](https://github.com/bancolombia/scaffold-clean-architecture/pull/525) ([luisgomez29](https://github.com/luisgomez29))

## [v3.20.0](https://github.com/bancolombia/scaffold-clean-architecture/tree/v3.20.0) (2024-11-18)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v3.19.0...v3.20.0)

**Merged pull requests:**

- feat\(entry point\): add versioning property to generate entrypoint [\#582](https://github.com/bancolombia/scaffold-clean-architecture/pull/582) ([santitigaga](https://github.com/santitigaga))
- build\(deps\): update dependencies [\#581](https://github.com/bancolombia/scaffold-clean-architecture/pull/581) ([app-toolkit-opensource-innersource[bot]](https://github.com/apps/app-toolkit-opensource-innersource))

## [v3.19.0](https://github.com/bancolombia/scaffold-clean-architecture/tree/v3.19.0) (2024-11-18)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v3.18.2...v3.19.0)

**Merged pull requests:**

- build\(deps\): bump cross-spawn from 7.0.3 to 7.0.5 in /docs [\#583](https://github.com/bancolombia/scaffold-clean-architecture/pull/583) ([dependabot[bot]](https://github.com/apps/dependabot))
- feat\(gradle\): add UpgradeAction for gradle 8.11 [\#580](https://github.com/bancolombia/scaffold-clean-architecture/pull/580) ([luisgomez29](https://github.com/luisgomez29))
- build\(deps\): bump github/codeql-action from 3.27.3 to 3.27.4 [\#579](https://github.com/bancolombia/scaffold-clean-architecture/pull/579) ([dependabot[bot]](https://github.com/apps/dependabot))

## [v3.18.2](https://github.com/bancolombia/scaffold-clean-architecture/tree/v3.18.2) (2024-11-14)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v3.18.1...v3.18.2)

**Closed issues:**

- No es posible implementar paginación en un proyecto webflux? [\#574](https://github.com/bancolombia/scaffold-clean-architecture/issues/574)
- Actualización de ejemplos [\#556](https://github.com/bancolombia/scaffold-clean-architecture/issues/556)

**Merged pull requests:**

- build\(deps\): bump github/codeql-action from 3.26.13 to 3.27.3 [\#578](https://github.com/bancolombia/scaffold-clean-architecture/pull/578) ([dependabot[bot]](https://github.com/apps/dependabot))
- ci\(sonar\): Update gradle.yml [\#576](https://github.com/bancolombia/scaffold-clean-architecture/pull/576) ([santitigaga](https://github.com/santitigaga))
- build\(deps\): bump actions/dependency-review-action from 4.3.4 to 4.4.0 [\#575](https://github.com/bancolombia/scaffold-clean-architecture/pull/575) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump http-proxy-middleware from 2.0.6 to 2.0.7 in /docs [\#573](https://github.com/bancolombia/scaffold-clean-architecture/pull/573) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(examples-ca\): update dependencies [\#572](https://github.com/bancolombia/scaffold-clean-architecture/pull/572) ([luisgomez29](https://github.com/luisgomez29))
- build\(deps\): bump actions/setup-java from 4.4.0 to 4.5.0 [\#571](https://github.com/bancolombia/scaffold-clean-architecture/pull/571) ([dependabot[bot]](https://github.com/apps/dependabot))
- fix\(deps\): update dependencies [\#567](https://github.com/bancolombia/scaffold-clean-architecture/pull/567) ([app-toolkit-opensource-innersource[bot]](https://github.com/apps/app-toolkit-opensource-innersource))

## [v3.18.1](https://github.com/bancolombia/scaffold-clean-architecture/tree/v3.18.1) (2024-10-18)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v3.18.0...v3.18.1)

**Merged pull requests:**

- fix\(deps\): Add junit-platform-launcher if not exists [\#566](https://github.com/bancolombia/scaffold-clean-architecture/pull/566) ([juancgalvis](https://github.com/juancgalvis))

## [v3.18.0](https://github.com/bancolombia/scaffold-clean-architecture/tree/v3.18.0) (2024-10-18)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v3.17.26...v3.18.0)

**Merged pull requests:**

- feat\(pitest\): Add UpgradeAction for pitest settings [\#565](https://github.com/bancolombia/scaffold-clean-architecture/pull/565) ([juancgalvis](https://github.com/juancgalvis))
- build\(deps\): bump github/codeql-action from 3.26.12 to 3.26.13 [\#564](https://github.com/bancolombia/scaffold-clean-architecture/pull/564) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump cookie and express in /docs [\#563](https://github.com/bancolombia/scaffold-clean-architecture/pull/563) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump actions/upload-artifact from 4.4.0 to 4.4.3 [\#562](https://github.com/bancolombia/scaffold-clean-architecture/pull/562) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump github/codeql-action from 3.26.11 to 3.26.12 [\#560](https://github.com/bancolombia/scaffold-clean-architecture/pull/560) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump github/codeql-action from 3.26.10 to 3.26.11 [\#557](https://github.com/bancolombia/scaffold-clean-architecture/pull/557) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump github/codeql-action from 3.26.9 to 3.26.10 [\#555](https://github.com/bancolombia/scaffold-clean-architecture/pull/555) ([dependabot[bot]](https://github.com/apps/dependabot))
- fix\(deps\): update dependencies [\#554](https://github.com/bancolombia/scaffold-clean-architecture/pull/554) ([app-toolkit-opensource-innersource[bot]](https://github.com/apps/app-toolkit-opensource-innersource))
- build\(deps\): bump actions/setup-java from 4.3.0 to 4.4.0 [\#553](https://github.com/bancolombia/scaffold-clean-architecture/pull/553) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump github/codeql-action from 3.26.8 to 3.26.9 [\#552](https://github.com/bancolombia/scaffold-clean-architecture/pull/552) ([dependabot[bot]](https://github.com/apps/dependabot))

## [v3.17.26](https://github.com/bancolombia/scaffold-clean-architecture/tree/v3.17.26) (2024-09-23)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v3.17.25...v3.17.26)

**Closed issues:**

- Error applying update with name 3.6.1-\>3.6.2: Add ArchUnit issues export to sonar [\#512](https://github.com/bancolombia/scaffold-clean-architecture/issues/512)
- Error applying update with name 3.6.1-\>3.6.2: Add ArchUnit issues export to sonar [\#436](https://github.com/bancolombia/scaffold-clean-architecture/issues/436)

**Merged pull requests:**

- fix\(deps\): update dependencies [\#551](https://github.com/bancolombia/scaffold-clean-architecture/pull/551) ([app-toolkit-opensource-innersource[bot]](https://github.com/apps/app-toolkit-opensource-innersource))
- build\(deps\): bump github/codeql-action from 3.26.7 to 3.26.8 [\#550](https://github.com/bancolombia/scaffold-clean-architecture/pull/550) ([dependabot[bot]](https://github.com/apps/dependabot))

## [v3.17.25](https://github.com/bancolombia/scaffold-clean-architecture/tree/v3.17.25) (2024-09-19)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v3.17.24...v3.17.25)

**Closed issues:**

- \[Enhancement\] The architecture naming rules should be configurable [\#393](https://github.com/bancolombia/scaffold-clean-architecture/issues/393)
- \[Documentation\] Add to documentation how skip Architecture Tests [\#392](https://github.com/bancolombia/scaffold-clean-architecture/issues/392)

**Merged pull requests:**

- fix\(archunitsonar\): Fix UpgradeAction for jacoco merged report adding arch unit issues to sonar [\#549](https://github.com/bancolombia/scaffold-clean-architecture/pull/549) ([juancgalvis](https://github.com/juancgalvis))

## [v3.17.24](https://github.com/bancolombia/scaffold-clean-architecture/tree/v3.17.24) (2024-09-19)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v3.17.23...v3.17.24)

**Merged pull requests:**

- fix\(archunit\): Update ArchUnit template, validate names when generating model or usecases [\#548](https://github.com/bancolombia/scaffold-clean-architecture/pull/548) ([juancgalvis](https://github.com/juancgalvis))

## [v3.17.23](https://github.com/bancolombia/scaffold-clean-architecture/tree/v3.17.23) (2024-09-19)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v3.17.22...v3.17.23)

**Closed issues:**

- Error al arrancar proyecto [\#494](https://github.com/bancolombia/scaffold-clean-architecture/issues/494)

**Merged pull requests:**

- docs\(version\): Update dependencies and docs [\#547](https://github.com/bancolombia/scaffold-clean-architecture/pull/547) ([juancgalvis](https://github.com/juancgalvis))
- build\(deps\): bump peter-evans/create-pull-request from 7.0.3 to 7.0.5 [\#546](https://github.com/bancolombia/scaffold-clean-architecture/pull/546) ([dependabot[bot]](https://github.com/apps/dependabot))
- fix\(charset\): read file with charset or as bytes [\#545](https://github.com/bancolombia/scaffold-clean-architecture/pull/545) ([juancgalvis](https://github.com/juancgalvis))
- build\(deps\): bump peter-evans/create-pull-request from 7.0.1 to 7.0.3 [\#544](https://github.com/bancolombia/scaffold-clean-architecture/pull/544) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): update dependencies [\#543](https://github.com/bancolombia/scaffold-clean-architecture/pull/543) ([app-toolkit-opensource-innersource[bot]](https://github.com/apps/app-toolkit-opensource-innersource))
- build\(deps\): bump github/codeql-action from 3.26.6 to 3.26.7 [\#542](https://github.com/bancolombia/scaffold-clean-architecture/pull/542) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump step-security/harden-runner from 2.9.1 to 2.10.1 [\#540](https://github.com/bancolombia/scaffold-clean-architecture/pull/540) ([dependabot[bot]](https://github.com/apps/dependabot))

## [v3.17.22](https://github.com/bancolombia/scaffold-clean-architecture/tree/v3.17.22) (2024-09-10)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v3.17.21...v3.17.22)

**Merged pull requests:**

- build\(deps\): bump actions/setup-java from 4.2.2 to 4.3.0 [\#534](https://github.com/bancolombia/scaffold-clean-architecture/pull/534) ([dependabot[bot]](https://github.com/apps/dependabot))
- fix\(deps\): update dependencies [\#533](https://github.com/bancolombia/scaffold-clean-architecture/pull/533) ([app-toolkit-opensource-innersource[bot]](https://github.com/apps/app-toolkit-opensource-innersource))
- docs: Update docs version to keep it updated [\#532](https://github.com/bancolombia/scaffold-clean-architecture/pull/532) ([juancgalvis](https://github.com/juancgalvis))
- build\(deps\): bump peter-evans/create-pull-request from 7.0.0 to 7.0.1 [\#531](https://github.com/bancolombia/scaffold-clean-architecture/pull/531) ([dependabot[bot]](https://github.com/apps/dependabot))
- docs: Update 2-getting-started.md [\#530](https://github.com/bancolombia/scaffold-clean-architecture/pull/530) ([santitigaga](https://github.com/santitigaga))

## [v3.17.21](https://github.com/bancolombia/scaffold-clean-architecture/tree/v3.17.21) (2024-09-04)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v3.17.20...v3.17.21)

**Merged pull requests:**

- build\(deps\): bump peter-evans/create-pull-request from 6.1.0 to 7.0.0 [\#529](https://github.com/bancolombia/scaffold-clean-architecture/pull/529) ([dependabot[bot]](https://github.com/apps/dependabot))
- fix\(deps\): update dependencies [\#528](https://github.com/bancolombia/scaffold-clean-architecture/pull/528) ([app-toolkit-opensource-innersource[bot]](https://github.com/apps/app-toolkit-opensource-innersource))

## [v3.17.20](https://github.com/bancolombia/scaffold-clean-architecture/tree/v3.17.20) (2024-09-02)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v3.17.19...v3.17.20)

**Merged pull requests:**

- build\(deps\): bump actions/upload-artifact from 4.3.6 to 4.4.0 [\#527](https://github.com/bancolombia/scaffold-clean-architecture/pull/527) ([dependabot[bot]](https://github.com/apps/dependabot))
- build: update dependencies [\#526](https://github.com/bancolombia/scaffold-clean-architecture/pull/526) ([luisgomez29](https://github.com/luisgomez29))
- build\(deps\): bump webpack from 5.91.0 to 5.94.0 in /docs [\#524](https://github.com/bancolombia/scaffold-clean-architecture/pull/524) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump micromatch from 4.0.5 to 4.0.8 in /docs [\#523](https://github.com/bancolombia/scaffold-clean-architecture/pull/523) ([dependabot[bot]](https://github.com/apps/dependabot))

## [v3.17.19](https://github.com/bancolombia/scaffold-clean-architecture/tree/v3.17.19) (2024-08-30)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v3.17.18...v3.17.19)

**Closed issues:**

- The documentation was deleted [\#514](https://github.com/bancolombia/scaffold-clean-architecture/issues/514)

**Merged pull requests:**

- fix\(deps\): update dependencies [\#521](https://github.com/bancolombia/scaffold-clean-architecture/pull/521) ([app-toolkit-opensource-innersource[bot]](https://github.com/apps/app-toolkit-opensource-innersource))
- fix\(sqs\): Fix visibility timeout value, because set to 10000 seconds [\#519](https://github.com/bancolombia/scaffold-clean-architecture/pull/519) ([juancgalvis](https://github.com/juancgalvis))
- build\(deps\): bump github/codeql-action from 3.26.1 to 3.26.4 [\#518](https://github.com/bancolombia/scaffold-clean-architecture/pull/518) ([dependabot[bot]](https://github.com/apps/dependabot))
- fix\(deps\): update dependencies [\#516](https://github.com/bancolombia/scaffold-clean-architecture/pull/516) ([app-toolkit-opensource-innersource[bot]](https://github.com/apps/app-toolkit-opensource-innersource))
- build\(deps\): bump github/codeql-action from 3.26.0 to 3.26.1 [\#513](https://github.com/bancolombia/scaffold-clean-architecture/pull/513) ([dependabot[bot]](https://github.com/apps/dependabot))
- docs\(docusaurus\): fix broken links [\#511](https://github.com/bancolombia/scaffold-clean-architecture/pull/511) ([juancgalvis](https://github.com/juancgalvis))
- docs\(docusaurus\): Add docusaurus page [\#510](https://github.com/bancolombia/scaffold-clean-architecture/pull/510) ([juancgalvis](https://github.com/juancgalvis))

## [v3.17.18](https://github.com/bancolombia/scaffold-clean-architecture/tree/v3.17.18) (2024-08-12)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v3.17.17...v3.17.18)

**Merged pull requests:**

- fix\(deps\): update dependencies [\#509](https://github.com/bancolombia/scaffold-clean-architecture/pull/509) ([app-toolkit-opensource-innersource[bot]](https://github.com/apps/app-toolkit-opensource-innersource))
- build\(deps\): bump actions/upload-artifact from 4.3.5 to 4.3.6 [\#508](https://github.com/bancolombia/scaffold-clean-architecture/pull/508) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump github/codeql-action from 3.25.15 to 3.26.0 [\#507](https://github.com/bancolombia/scaffold-clean-architecture/pull/507) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump step-security/harden-runner from 2.9.0 to 2.9.1 [\#506](https://github.com/bancolombia/scaffold-clean-architecture/pull/506) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump actions/setup-java from 4.2.1 to 4.2.2 [\#505](https://github.com/bancolombia/scaffold-clean-architecture/pull/505) ([dependabot[bot]](https://github.com/apps/dependabot))

## [v3.17.17](https://github.com/bancolombia/scaffold-clean-architecture/tree/v3.17.17) (2024-08-05)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v3.17.16...v3.17.17)

**Merged pull requests:**

- fix\(deps\): update dependencies [\#504](https://github.com/bancolombia/scaffold-clean-architecture/pull/504) ([app-toolkit-opensource-innersource[bot]](https://github.com/apps/app-toolkit-opensource-innersource))
- build\(deps\): bump actions/upload-artifact from 4.3.4 to 4.3.5 [\#502](https://github.com/bancolombia/scaffold-clean-architecture/pull/502) ([dependabot[bot]](https://github.com/apps/dependabot))

## [v3.17.16](https://github.com/bancolombia/scaffold-clean-architecture/tree/v3.17.16) (2024-07-29)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v3.17.15...v3.17.16)

**Merged pull requests:**

- fix\(deps\): update dependencies [\#501](https://github.com/bancolombia/scaffold-clean-architecture/pull/501) ([app-toolkit-opensource-innersource[bot]](https://github.com/apps/app-toolkit-opensource-innersource))
- build\(deps\): bump github/codeql-action from 3.25.14 to 3.25.15 [\#500](https://github.com/bancolombia/scaffold-clean-architecture/pull/500) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump ossf/scorecard-action from 2.3.3 to 2.4.0 [\#499](https://github.com/bancolombia/scaffold-clean-architecture/pull/499) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump github/codeql-action from 3.25.13 to 3.25.14 [\#498](https://github.com/bancolombia/scaffold-clean-architecture/pull/498) ([dependabot[bot]](https://github.com/apps/dependabot))

## [v3.17.15](https://github.com/bancolombia/scaffold-clean-architecture/tree/v3.17.15) (2024-07-23)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v3.17.14...v3.17.15)

**Merged pull requests:**

- fix\(deps\): update dependencies [\#496](https://github.com/bancolombia/scaffold-clean-architecture/pull/496) ([app-toolkit-opensource-innersource[bot]](https://github.com/apps/app-toolkit-opensource-innersource))
- build\(deps\): bump github/codeql-action from 3.25.12 to 3.25.13 [\#495](https://github.com/bancolombia/scaffold-clean-architecture/pull/495) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump step-security/harden-runner from 2.8.1 to 2.9.0 [\#493](https://github.com/bancolombia/scaffold-clean-architecture/pull/493) ([dependabot[bot]](https://github.com/apps/dependabot))

## [v3.17.14](https://github.com/bancolombia/scaffold-clean-architecture/tree/v3.17.14) (2024-07-15)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v3.17.13...v3.17.14)

**Merged pull requests:**

- fix\(deps\): update dependencies [\#492](https://github.com/bancolombia/scaffold-clean-architecture/pull/492) ([app-toolkit-opensource-innersource[bot]](https://github.com/apps/app-toolkit-opensource-innersource))
- build\(deps\): bump github/codeql-action from 3.25.11 to 3.25.12 [\#491](https://github.com/bancolombia/scaffold-clean-architecture/pull/491) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump actions/dependency-review-action from 4.3.3 to 4.3.4 [\#490](https://github.com/bancolombia/scaffold-clean-architecture/pull/490) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump actions/setup-node from 4.0.2 to 4.0.3 [\#489](https://github.com/bancolombia/scaffold-clean-architecture/pull/489) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump dorny/paths-filter from 2.11.1 to 3.0.2 [\#488](https://github.com/bancolombia/scaffold-clean-architecture/pull/488) ([dependabot[bot]](https://github.com/apps/dependabot))

## [v3.17.13](https://github.com/bancolombia/scaffold-clean-architecture/tree/v3.17.13) (2024-07-09)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v3.17.12...v3.17.13)

**Merged pull requests:**

- build\(conditions\): Use github app only with main branch [\#487](https://github.com/bancolombia/scaffold-clean-architecture/pull/487) ([juancgalvis](https://github.com/juancgalvis))
- build\(deps\): bump actions/dependency-review-action from 2.5.1 to 4.3.3 [\#486](https://github.com/bancolombia/scaffold-clean-architecture/pull/486) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump actions/upload-artifact from 4.3.3 to 4.3.4 [\#485](https://github.com/bancolombia/scaffold-clean-architecture/pull/485) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump step-security/harden-runner from 1.4.3 to 2.8.1 [\#484](https://github.com/bancolombia/scaffold-clean-architecture/pull/484) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump actions/checkout from 3.6.0 to 4.1.7 [\#483](https://github.com/bancolombia/scaffold-clean-architecture/pull/483) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump heinrichreimer/github-changelog-generator-action from 2.3 to 2.4 [\#482](https://github.com/bancolombia/scaffold-clean-architecture/pull/482) ([dependabot[bot]](https://github.com/apps/dependabot))
- fix\(deps\): update dependencies [\#481](https://github.com/bancolombia/scaffold-clean-architecture/pull/481) ([app-toolkit-opensource-innersource[bot]](https://github.com/apps/app-toolkit-opensource-innersource))
- build\(deps\): bump peter-evans/create-pull-request from 6.0.5 to 6.1.0 [\#480](https://github.com/bancolombia/scaffold-clean-architecture/pull/480) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump actions/setup-java from 3.13.0 to 4.2.1 [\#479](https://github.com/bancolombia/scaffold-clean-architecture/pull/479) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump github/codeql-action from 3.25.6 to 3.25.11 [\#478](https://github.com/bancolombia/scaffold-clean-architecture/pull/478) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump amannn/action-semantic-pull-request from 5.4.0 to 5.5.3 [\#477](https://github.com/bancolombia/scaffold-clean-architecture/pull/477) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump tibdex/github-app-token from 1 to 2 [\#476](https://github.com/bancolombia/scaffold-clean-architecture/pull/476) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump eclipse-temurin from 17-jdk-alpine to 21-jdk-alpine in /examples-ca/example-article/deployment [\#475](https://github.com/bancolombia/scaffold-clean-architecture/pull/475) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump eclipse-temurin from 17-jdk-alpine to 21-jdk-alpine in /examples-ca/s3-example/deployment [\#474](https://github.com/bancolombia/scaffold-clean-architecture/pull/474) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump eclipse-temurin from 17-jdk-alpine to 21-jdk-alpine in /examples-ca/channel-operations/deployment [\#473](https://github.com/bancolombia/scaffold-clean-architecture/pull/473) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump eclipse-temurin from 17-jdk-alpine to 21-jdk-alpine in /examples-ca/example-rest-consumer/rest-consumer-server/deployment [\#472](https://github.com/bancolombia/scaffold-clean-architecture/pull/472) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump eclipse-temurin from 17-jdk-alpine to 21-jdk-alpine in /examples-ca/example-r2dbc/deployment [\#471](https://github.com/bancolombia/scaffold-clean-architecture/pull/471) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump eclipse-temurin from 17-jdk-alpine to 21-jdk-alpine in /examples-ca/example-dynamo/deployment [\#470](https://github.com/bancolombia/scaffold-clean-architecture/pull/470) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump eclipse-temurin from 17-jdk-alpine to 21-jdk-alpine in /examples-ca/example-rest-consumer/rest-consumer-client/deployment [\#469](https://github.com/bancolombia/scaffold-clean-architecture/pull/469) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump eclipse-temurin from 17-jdk-alpine to 21-jdk-alpine in /examples-ca/example-mongo/deployment [\#468](https://github.com/bancolombia/scaffold-clean-architecture/pull/468) ([dependabot[bot]](https://github.com/apps/dependabot))
- build\(deps\): bump eclipse-temurin from 17-jdk-alpine to 21-jdk-alpine in /examples-ca/example-redis/deployment [\#467](https://github.com/bancolombia/scaffold-clean-architecture/pull/467) ([dependabot[bot]](https://github.com/apps/dependabot))
- fix\(scanner\): Update scorecard and secret scanner actions [\#456](https://github.com/bancolombia/scaffold-clean-architecture/pull/456) ([dhfherna](https://github.com/dhfherna))

## [v3.17.12](https://github.com/bancolombia/scaffold-clean-architecture/tree/v3.17.12) (2024-07-02)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v3.17.11...v3.17.12)

**Closed issues:**

- No se puede ejecutar el jar generado [\#465](https://github.com/bancolombia/scaffold-clean-architecture/issues/465)
- Problema al generar el jar [\#464](https://github.com/bancolombia/scaffold-clean-architecture/issues/464)

**Merged pull requests:**

- fix\(deps\): update dependencies [\#466](https://github.com/bancolombia/scaffold-clean-architecture/pull/466) ([app-toolkit-opensource-innersource[bot]](https://github.com/apps/app-toolkit-opensource-innersource))

## [v3.17.11](https://github.com/bancolombia/scaffold-clean-architecture/tree/v3.17.11) (2024-06-24)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v3.17.10...v3.17.11)

**Merged pull requests:**

- fix\(deps\): update dependencies [\#463](https://github.com/bancolombia/scaffold-clean-architecture/pull/463) ([app-toolkit-opensource-innersource[bot]](https://github.com/apps/app-toolkit-opensource-innersource))

## [v3.17.10](https://github.com/bancolombia/scaffold-clean-architecture/tree/v3.17.10) (2024-06-17)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v3.17.9...v3.17.10)

**Merged pull requests:**

- feat: add pitest support [\#462](https://github.com/bancolombia/scaffold-clean-architecture/pull/462) ([gabheadz](https://github.com/gabheadz))

## [v3.17.9](https://github.com/bancolombia/scaffold-clean-architecture/tree/v3.17.9) (2024-06-17)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v3.17.8...v3.17.9)

**Merged pull requests:**

- fix\(deps\): update dependencies [\#461](https://github.com/bancolombia/scaffold-clean-architecture/pull/461) ([app-toolkit-opensource-innersource[bot]](https://github.com/apps/app-toolkit-opensource-innersource))

## [v3.17.8](https://github.com/bancolombia/scaffold-clean-architecture/tree/v3.17.8) (2024-06-13)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v3.17.7...v3.17.8)

**Merged pull requests:**

- fix: dependency tree traversing [\#460](https://github.com/bancolombia/scaffold-clean-architecture/pull/460) ([gabheadz](https://github.com/gabheadz))

## [v3.17.7](https://github.com/bancolombia/scaffold-clean-architecture/tree/v3.17.7) (2024-06-11)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v3.17.6...v3.17.7)

**Merged pull requests:**

- fix\(deps\): update dependencies [\#459](https://github.com/bancolombia/scaffold-clean-architecture/pull/459) ([app-toolkit-opensource-innersource[bot]](https://github.com/apps/app-toolkit-opensource-innersource))

## [v3.17.6](https://github.com/bancolombia/scaffold-clean-architecture/tree/v3.17.6) (2024-06-04)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v3.17.5...v3.17.6)

**Merged pull requests:**

- fix\(deps\): update dependencies [\#458](https://github.com/bancolombia/scaffold-clean-architecture/pull/458) ([app-toolkit-opensource-innersource[bot]](https://github.com/apps/app-toolkit-opensource-innersource))

## [v3.17.5](https://github.com/bancolombia/scaffold-clean-architecture/tree/v3.17.5) (2024-05-31)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v3.17.4...v3.17.5)

**Closed issues:**

- Error al ejecutar el comando gradle u en la versión 3.16.4 y superiores [\#455](https://github.com/bancolombia/scaffold-clean-architecture/issues/455)

**Merged pull requests:**

- fix\(concurrent\): fix map concurrency error [\#457](https://github.com/bancolombia/scaffold-clean-architecture/pull/457) ([juancgalvis](https://github.com/juancgalvis))

## [v3.17.4](https://github.com/bancolombia/scaffold-clean-architecture/tree/v3.17.4) (2024-05-27)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v3.17.3...v3.17.4)

**Closed issues:**

- \[Deprecate\] - Kotlin Scaffold [\#452](https://github.com/bancolombia/scaffold-clean-architecture/issues/452)

**Merged pull requests:**

- fix\(deps\): update dependencies [\#454](https://github.com/bancolombia/scaffold-clean-architecture/pull/454) ([app-toolkit-opensource-innersource[bot]](https://github.com/apps/app-toolkit-opensource-innersource))

## [v3.17.3](https://github.com/bancolombia/scaffold-clean-architecture/tree/v3.17.3) (2024-05-15)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v3.17.2...v3.17.3)

**Merged pull requests:**

- fix\(kotlin\): Remove kotlin support since 3.17.3 [\#453](https://github.com/bancolombia/scaffold-clean-architecture/pull/453) ([juancgalvis](https://github.com/juancgalvis))

## [v3.17.2](https://github.com/bancolombia/scaffold-clean-architecture/tree/v3.17.2) (2024-05-13)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v3.17.1...v3.17.2)

**Merged pull requests:**

- fix\(deps\): update dependencies [\#451](https://github.com/bancolombia/scaffold-clean-architecture/pull/451) ([app-toolkit-opensource-innersource[bot]](https://github.com/apps/app-toolkit-opensource-innersource))

## [v3.17.1](https://github.com/bancolombia/scaffold-clean-architecture/tree/v3.17.1) (2024-05-07)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v3.17.0...v3.17.1)

**Merged pull requests:**

- fix\(mode\): Enable mode selection to use updater in non clean architec… [\#450](https://github.com/bancolombia/scaffold-clean-architecture/pull/450) ([juancgalvis](https://github.com/juancgalvis))

## [v3.17.0](https://github.com/bancolombia/scaffold-clean-architecture/tree/v3.17.0) (2024-05-07)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v3.16.5...v3.17.0)

**Merged pull requests:**

- feat\(updater\): Export updater logic as task for another non clean architecture projects [\#449](https://github.com/bancolombia/scaffold-clean-architecture/pull/449) ([juancgalvis](https://github.com/juancgalvis))

## [v3.16.5](https://github.com/bancolombia/scaffold-clean-architecture/tree/v3.16.5) (2024-05-07)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v3.16.4...v3.16.5)

**Merged pull requests:**

- fix\(graphql\): Graphql update [\#448](https://github.com/bancolombia/scaffold-clean-architecture/pull/448) ([maocq](https://github.com/maocq))

## [v3.16.4](https://github.com/bancolombia/scaffold-clean-architecture/tree/v3.16.4) (2024-05-06)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v3.16.3...v3.16.4)

**Merged pull requests:**

- ci\(deps\): Autoupdate dependencies [\#447](https://github.com/bancolombia/scaffold-clean-architecture/pull/447) ([juancgalvis](https://github.com/juancgalvis))
- fix\(deps\): update dependencies [\#446](https://github.com/bancolombia/scaffold-clean-architecture/pull/446) ([app-toolkit-opensource-innersource[bot]](https://github.com/apps/app-toolkit-opensource-innersource))
- ci\(autoupdate\): Update build.gradle [\#445](https://github.com/bancolombia/scaffold-clean-architecture/pull/445) ([juancgalvis](https://github.com/juancgalvis))

## [v3.16.3](https://github.com/bancolombia/scaffold-clean-architecture/tree/v3.16.3) (2024-05-06)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v3.16.2...v3.16.3)

**Merged pull requests:**

- fix\(ci\): Skip ci when automatic release push [\#444](https://github.com/bancolombia/scaffold-clean-architecture/pull/444) ([juancgalvis](https://github.com/juancgalvis))

## [v3.16.2](https://github.com/bancolombia/scaffold-clean-architecture/tree/v3.16.2) (2024-05-06)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v3.16.1...v3.16.2)

**Merged pull requests:**

- fix\(deps\): Update deps [\#443](https://github.com/bancolombia/scaffold-clean-architecture/pull/443) ([juancgalvis](https://github.com/juancgalvis))

## [v3.16.1](https://github.com/bancolombia/scaffold-clean-architecture/tree/v3.16.1) (2024-04-22)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v3.16.0...v3.16.1)

**Closed issues:**

- The coverage plugin Cobertura is not being maintained [\#439](https://github.com/bancolombia/scaffold-clean-architecture/issues/439)

**Merged pull requests:**

- fix\(deps\): Update dependencies, add semantic release tasks to use git… [\#441](https://github.com/bancolombia/scaffold-clean-architecture/pull/441) ([juancgalvis](https://github.com/juancgalvis))

## [v3.16.0](https://github.com/bancolombia/scaffold-clean-architecture/tree/v3.16.0) (2024-04-16)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v3.15.1...v3.16.0)

**Closed issues:**

- Arquitectura de Bancolombia  [\#435](https://github.com/bancolombia/scaffold-clean-architecture/issues/435)

**Merged pull requests:**

- feat: remove cobertura plugin [\#440](https://github.com/bancolombia/scaffold-clean-architecture/pull/440) ([santitigaga](https://github.com/santitigaga))

## [v3.15.1](https://github.com/bancolombia/scaffold-clean-architecture/tree/v3.15.1) (2024-02-08)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v3.15.0...v3.15.1)

**Merged pull requests:**

- fix\(commonjms\): Update commons jms to 2.0.1 version and generated code [\#434](https://github.com/bancolombia/scaffold-clean-architecture/pull/434) ([juancgalvis](https://github.com/juancgalvis))

## [v3.15.0](https://github.com/bancolombia/scaffold-clean-architecture/tree/v3.15.0) (2024-01-24)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v3.14.1...v3.15.0)

**Merged pull requests:**

- feat\(cognito\): Add cognito token provider with cache [\#433](https://github.com/bancolombia/scaffold-clean-architecture/pull/433) ([juancgalvis](https://github.com/juancgalvis))

## [v3.14.1](https://github.com/bancolombia/scaffold-clean-architecture/tree/v3.14.1) (2024-01-23)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v3.14.0...v3.14.1)

**Closed issues:**

- Add support for vault when generating secrets driven adapter [\#428](https://github.com/bancolombia/scaffold-clean-architecture/issues/428)
- Improve maintainability on unit tests [\#420](https://github.com/bancolombia/scaffold-clean-architecture/issues/420)

**Merged pull requests:**

- fix\(spring\): update spring boot and aws bom [\#432](https://github.com/bancolombia/scaffold-clean-architecture/pull/432) ([juancgalvis](https://github.com/juancgalvis))
- test\(unit\): Update unit tests to improve maintainability [\#431](https://github.com/bancolombia/scaffold-clean-architecture/pull/431) ([juancgalvis](https://github.com/juancgalvis))

## [v3.14.0](https://github.com/bancolombia/scaffold-clean-architecture/tree/v3.14.0) (2024-01-22)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v3.13.1...v3.14.0)

**Closed issues:**

- Add option to select secrets backend in secrets driven adapter [\#419](https://github.com/bancolombia/scaffold-clean-architecture/issues/419)

**Merged pull requests:**

- feat\(vault\): Add vault secrets support [\#430](https://github.com/bancolombia/scaffold-clean-architecture/pull/430) ([gabheadz](https://github.com/gabheadz))

## [v3.13.1](https://github.com/bancolombia/scaffold-clean-architecture/tree/v3.13.1) (2024-01-22)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v3.13.0...v3.13.1)

**Implemented enhancements:**

- Automate project dependecies update. [\#421](https://github.com/bancolombia/scaffold-clean-architecture/issues/421)

**Merged pull requests:**

- fix\(sonar\): exclude dependency and skip compile from sonar task [\#429](https://github.com/bancolombia/scaffold-clean-architecture/pull/429) ([juancgalvis](https://github.com/juancgalvis))

## [v3.13.0](https://github.com/bancolombia/scaffold-clean-architecture/tree/v3.13.0) (2024-01-19)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v3.12.4...v3.13.0)

**Merged pull requests:**

- feat\(deps\): Update dependencies and create script to update dependencies [\#427](https://github.com/bancolombia/scaffold-clean-architecture/pull/427) ([juancgalvis](https://github.com/juancgalvis))

## [v3.12.4](https://github.com/bancolombia/scaffold-clean-architecture/tree/v3.12.4) (2024-01-16)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v3.12.3...v3.12.4)

**Merged pull requests:**

- ci\(commits\): Verify commit message with semantic release standard [\#426](https://github.com/bancolombia/scaffold-clean-architecture/pull/426) ([juancgalvis](https://github.com/juancgalvis))
- ci\(hooks\): add commit message git hook to validate correct commit mes… [\#425](https://github.com/bancolombia/scaffold-clean-architecture/pull/425) ([juancgalvis](https://github.com/juancgalvis))
- Update Dynamo DB configuration for AWS SDK 2.x [\#424](https://github.com/bancolombia/scaffold-clean-architecture/pull/424) ([luisgomez29](https://github.com/luisgomez29))

## [v3.12.3](https://github.com/bancolombia/scaffold-clean-architecture/tree/v3.12.3) (2024-01-16)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v3.12.2...v3.12.3)

**Merged pull requests:**

- fix\(scan\): Solves some issues compiling and scanning generated code [\#423](https://github.com/bancolombia/scaffold-clean-architecture/pull/423) ([juancgalvis](https://github.com/juancgalvis))
- ci\(deps\): Upgrade semantic release and nodejs version [\#422](https://github.com/bancolombia/scaffold-clean-architecture/pull/422) ([juancgalvis](https://github.com/juancgalvis))

## [v3.12.2](https://github.com/bancolombia/scaffold-clean-architecture/tree/v3.12.2) (2024-01-10)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v3.12.1...v3.12.2)

**Merged pull requests:**

- fix\(sonar\): Update deprecated sonarqube task to sonar [\#418](https://github.com/bancolombia/scaffold-clean-architecture/pull/418) ([juancgalvis](https://github.com/juancgalvis))
- docs\(readme\): Update java version options in readme [\#417](https://github.com/bancolombia/scaffold-clean-architecture/pull/417) ([juancgalvis](https://github.com/juancgalvis))

## [v3.12.1](https://github.com/bancolombia/scaffold-clean-architecture/tree/v3.12.1) (2024-01-10)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v3.12.0...v3.12.1)

**Implemented enhancements:**

- \[Feature\] Support  Java 21 [\#397](https://github.com/bancolombia/scaffold-clean-architecture/issues/397)

**Merged pull requests:**

- fix\(gradle\): Fix jackson compilation error and specify gradle version in readme [\#416](https://github.com/bancolombia/scaffold-clean-architecture/pull/416) ([juancgalvis](https://github.com/juancgalvis))

## [v3.12.0](https://github.com/bancolombia/scaffold-clean-architecture/tree/v3.12.0) (2024-01-09)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v3.11.0...v3.12.0)

**Closed issues:**

- Add optional property  in task generatePipeline [\#271](https://github.com/bancolombia/scaffold-clean-architecture/issues/271)

**Merged pull requests:**

- feat\(gradlew\): Allow update version to java 21, generate gradle wrapper [\#415](https://github.com/bancolombia/scaffold-clean-architecture/pull/415) ([juancgalvis](https://github.com/juancgalvis))

## [v3.11.0](https://github.com/bancolombia/scaffold-clean-architecture/tree/v3.11.0) (2024-01-03)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v3.10.1...v3.11.0)

**Merged pull requests:**

- feat: add optional parameter in pipeline task [\#414](https://github.com/bancolombia/scaffold-clean-architecture/pull/414) ([santitigaga](https://github.com/santitigaga))

## [v3.10.1](https://github.com/bancolombia/scaffold-clean-architecture/tree/v3.10.1) (2023-12-18)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v3.10.0...v3.10.1)

**Implemented enhancements:**

- Add metrics wih micrometer for kotlin [\#260](https://github.com/bancolombia/scaffold-clean-architecture/issues/260)
- Add entry point SQS for Kotlin imperative [\#258](https://github.com/bancolombia/scaffold-clean-architecture/issues/258)
- Add entry point SQS for Kotlin reactive [\#257](https://github.com/bancolombia/scaffold-clean-architecture/issues/257)
- Add driven adapter SQS for Kotlin imperative [\#256](https://github.com/bancolombia/scaffold-clean-architecture/issues/256)
- Generate Code From curl [\#172](https://github.com/bancolombia/scaffold-clean-architecture/issues/172)
- Support Projects KTOR [\#166](https://github.com/bancolombia/scaffold-clean-architecture/issues/166)
- Add Kubernetes resources  [\#163](https://github.com/bancolombia/scaffold-clean-architecture/issues/163)

**Fixed bugs:**

- Fix code scanning alert - Dependency-Update-Tool [\#211](https://github.com/bancolombia/scaffold-clean-architecture/issues/211)
- Fix code scanning alert - Security-Policy [\#210](https://github.com/bancolombia/scaffold-clean-architecture/issues/210)

**Closed issues:**

- Add a JWT filter [\#350](https://github.com/bancolombia/scaffold-clean-architecture/issues/350)
- Support Wiki [\#177](https://github.com/bancolombia/scaffold-clean-architecture/issues/177)
- Use Examples  [\#176](https://github.com/bancolombia/scaffold-clean-architecture/issues/176)
- Contribution Page [\#175](https://github.com/bancolombia/scaffold-clean-architecture/issues/175)
- Refactor Code Legacy - Java [\#173](https://github.com/bancolombia/scaffold-clean-architecture/issues/173)
- Documentation [\#171](https://github.com/bancolombia/scaffold-clean-architecture/issues/171)
- Several projects in same workspace in Eclipse [\#141](https://github.com/bancolombia/scaffold-clean-architecture/issues/141)

**Merged pull requests:**

- fix\(deps\): Update base dependencies [\#413](https://github.com/bancolombia/scaffold-clean-architecture/pull/413) ([juancgalvis](https://github.com/juancgalvis))

## [v3.10.0](https://github.com/bancolombia/scaffold-clean-architecture/tree/v3.10.0) (2023-12-18)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v3.9.0...v3.10.0)

**Merged pull requests:**

- feat\(okhttp-rest-consumer-from-swagger\): Generates Rest consumer driven adapter for imperative projects [\#411](https://github.com/bancolombia/scaffold-clean-architecture/pull/411) ([juancgalvis](https://github.com/juancgalvis))

## [v3.9.0](https://github.com/bancolombia/scaffold-clean-architecture/tree/v3.9.0) (2023-12-15)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v3.8.0...v3.9.0)

**Merged pull requests:**

- Fix Sonar properties [\#412](https://github.com/bancolombia/scaffold-clean-architecture/pull/412) ([JorgeA1206](https://github.com/JorgeA1206))
- Add authorization with jwt token in entrypoint webflux [\#410](https://github.com/bancolombia/scaffold-clean-architecture/pull/410) ([braduran](https://github.com/braduran))
- feat\(rest-client-from-swagger\): Generate reactive http client from sw… [\#409](https://github.com/bancolombia/scaffold-clean-architecture/pull/409) ([juancgalvis](https://github.com/juancgalvis))

## [v3.8.0](https://github.com/bancolombia/scaffold-clean-architecture/tree/v3.8.0) (2023-12-07)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v3.7.0...v3.8.0)

**Merged pull requests:**

- fix\(actions\): enable push for automatic release [\#408](https://github.com/bancolombia/scaffold-clean-architecture/pull/408) ([juancgalvis](https://github.com/juancgalvis))
- feat\(kafka\): Add reactive kafka consumer, update archunit and resilience [\#407](https://github.com/bancolombia/scaffold-clean-architecture/pull/407) ([juancgalvis](https://github.com/juancgalvis))
- Update ArchUnit version [\#406](https://github.com/bancolombia/scaffold-clean-architecture/pull/406) ([juancgalvis](https://github.com/juancgalvis))
- Add basic reactive kafka consumer [\#405](https://github.com/bancolombia/scaffold-clean-architecture/pull/405) ([juancgalvis](https://github.com/juancgalvis))

## [v3.7.0](https://github.com/bancolombia/scaffold-clean-architecture/tree/v3.7.0) (2023-12-06)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v3.6.4...v3.7.0)

**Closed issues:**

- \[BUG\] Architecture test fails in the restconsumer [\#395](https://github.com/bancolombia/scaffold-clean-architecture/issues/395)

**Merged pull requests:**

- Generate entry point rest from swagger file [\#404](https://github.com/bancolombia/scaffold-clean-architecture/pull/404) ([juancgalvis](https://github.com/juancgalvis))
- Add authorization with jwt token in entrypoint restmvc [\#402](https://github.com/bancolombia/scaffold-clean-architecture/pull/402) ([braduran](https://github.com/braduran))
- Use springdoc-openapi-starter to generate API documentation [\#401](https://github.com/bancolombia/scaffold-clean-architecture/pull/401) ([luisgomez29](https://github.com/luisgomez29))
- Upgrade to Gradle 8.4 [\#400](https://github.com/bancolombia/scaffold-clean-architecture/pull/400) ([luisgomez29](https://github.com/luisgomez29))
- Upgrade sample microservices to Java 17 and Spring Boot 3 [\#399](https://github.com/bancolombia/scaffold-clean-architecture/pull/399) ([luisgomez29](https://github.com/luisgomez29))

## [v3.6.4](https://github.com/bancolombia/scaffold-clean-architecture/tree/v3.6.4) (2023-10-27)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v3.6.3...v3.6.4)

**Closed issues:**

- \[Bug\] Fail in ArchitectureTest Creation [\#391](https://github.com/bancolombia/scaffold-clean-architecture/issues/391)

**Merged pull requests:**

- fix: Add @value annotation in the constructor [\#396](https://github.com/bancolombia/scaffold-clean-architecture/pull/396) ([luisgomez29](https://github.com/luisgomez29))

## [v3.6.3](https://github.com/bancolombia/scaffold-clean-architecture/tree/v3.6.3) (2023-10-04)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v3.6.2...v3.6.3)

**Merged pull requests:**

- fix: scape \ for windows, Closes \#391 [\#394](https://github.com/bancolombia/scaffold-clean-architecture/pull/394) ([juancgalvis](https://github.com/juancgalvis))

## [v3.6.2](https://github.com/bancolombia/scaffold-clean-architecture/tree/v3.6.2) (2023-10-02)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v3.6.1...v3.6.2)

**Closed issues:**

- Add automountServiceAccountToken: false to app.yaml [\#385](https://github.com/bancolombia/scaffold-clean-architecture/issues/385)
- `jacocoMergedReport` task fails on Gradle 8 when invoked after `test` task [\#384](https://github.com/bancolombia/scaffold-clean-architecture/issues/384)
- Error with task updateCleanArchitecture  [\#378](https://github.com/bancolombia/scaffold-clean-architecture/issues/378)
- Error applying update with name 3.0.3-\>3.0.4: Add block hound validations [\#366](https://github.com/bancolombia/scaffold-clean-architecture/issues/366)
- Fix package name when driven adapter contains '-' [\#351](https://github.com/bancolombia/scaffold-clean-architecture/issues/351)
- Use new sonar task instead of sonarqube [\#346](https://github.com/bancolombia/scaffold-clean-architecture/issues/346)
- Prepare for gradle 8 migration [\#345](https://github.com/bancolombia/scaffold-clean-architecture/issues/345)
- Non Spring modules should not be bootJars also should not be asociated to the framework context [\#269](https://github.com/bancolombia/scaffold-clean-architecture/issues/269)

**Merged pull requests:**

- fix\(jacoco\): Dependency on test task, Closes \#384 [\#390](https://github.com/bancolombia/scaffold-clean-architecture/pull/390) ([juancgalvis](https://github.com/juancgalvis))
- Fix upgrade blockhound [\#389](https://github.com/bancolombia/scaffold-clean-architecture/pull/389) ([juancgalvis](https://github.com/juancgalvis))
- fix dash generic modules [\#388](https://github.com/bancolombia/scaffold-clean-architecture/pull/388) ([juancgalvis](https://github.com/juancgalvis))
- Translate ArchUnit violations to sonar issues [\#387](https://github.com/bancolombia/scaffold-clean-architecture/pull/387) ([juancgalvis](https://github.com/juancgalvis))
- Fix delete v character of plugin version when update project [\#386](https://github.com/bancolombia/scaffold-clean-architecture/pull/386) ([braduran](https://github.com/braduran))

## [v3.6.1](https://github.com/bancolombia/scaffold-clean-architecture/tree/v3.6.1) (2023-08-01)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v3.6.0...v3.6.1)

**Closed issues:**

- aws s3 driven adapter, generates a OOM when reading a file big enough.  [\#374](https://github.com/bancolombia/scaffold-clean-architecture/issues/374)

**Merged pull requests:**

- Feature/eda [\#383](https://github.com/bancolombia/scaffold-clean-architecture/pull/383) ([juancgalvis](https://github.com/juancgalvis))
- Fix downloading files from S3. [\#381](https://github.com/bancolombia/scaffold-clean-architecture/pull/381) ([gabheadz](https://github.com/gabheadz))

## [v3.6.0](https://github.com/bancolombia/scaffold-clean-architecture/tree/v3.6.0) (2023-07-18)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v3.5.0...v3.6.0)

**Merged pull requests:**

- feat\(performanceTest\): SQS Queues Template [\#379](https://github.com/bancolombia/scaffold-clean-architecture/pull/379) ([gpescoba](https://github.com/gpescoba))

## [v3.5.0](https://github.com/bancolombia/scaffold-clean-architecture/tree/v3.5.0) (2023-07-18)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v3.4.0...v3.5.0)

**Merged pull requests:**

- feat\(unit-test\): Unit test [\#380](https://github.com/bancolombia/scaffold-clean-architecture/pull/380) ([jksalazar](https://github.com/jksalazar))

## [v3.4.0](https://github.com/bancolombia/scaffold-clean-architecture/tree/v3.4.0) (2023-07-05)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v3.3.1...v3.4.0)

**Merged pull requests:**

- feat\(performanceTest\): Template colasMQ performa [\#377](https://github.com/bancolombia/scaffold-clean-architecture/pull/377) ([Kathechicae](https://github.com/Kathechicae))
- Revert "feat\(performanceTest\): Cambio de rama" [\#376](https://github.com/bancolombia/scaffold-clean-architecture/pull/376) ([Kathechicae](https://github.com/Kathechicae))
- feat\(performanceTest\): Cambio de rama [\#375](https://github.com/bancolombia/scaffold-clean-architecture/pull/375) ([Kathechicae](https://github.com/Kathechicae))
- update springboot [\#372](https://github.com/bancolombia/scaffold-clean-architecture/pull/372) ([juancgalvis](https://github.com/juancgalvis))

## [v3.3.1](https://github.com/bancolombia/scaffold-clean-architecture/tree/v3.3.1) (2023-06-22)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v3.3.0...v3.3.1)

**Merged pull requests:**

- fix\(type\): missing type parameter [\#371](https://github.com/bancolombia/scaffold-clean-architecture/pull/371) ([juancgalvis](https://github.com/juancgalvis))

## [v3.3.0](https://github.com/bancolombia/scaffold-clean-architecture/tree/v3.3.0) (2023-06-22)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v3.2.1...v3.3.0)

**Merged pull requests:**

- feat\(circuit breaker\): Applied to rest consumer [\#370](https://github.com/bancolombia/scaffold-clean-architecture/pull/370) ([juancgalvis](https://github.com/juancgalvis))

## [v3.2.1](https://github.com/bancolombia/scaffold-clean-architecture/tree/v3.2.1) (2023-06-09)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v3.2.0...v3.2.1)

**Merged pull requests:**

- fix\(library release\): library release as job [\#368](https://github.com/bancolombia/scaffold-clean-architecture/pull/368) ([juancgalvis](https://github.com/juancgalvis))

## [v3.2.0](https://github.com/bancolombia/scaffold-clean-architecture/tree/v3.2.0) (2023-06-09)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v3.1.2...v3.2.0)

**Merged pull requests:**

- feat\(cors-security-headers\): add cors and security headers to rest en… [\#367](https://github.com/bancolombia/scaffold-clean-architecture/pull/367) ([juancgalvis](https://github.com/juancgalvis))

## [v3.1.2](https://github.com/bancolombia/scaffold-clean-architecture/tree/v3.1.2) (2023-06-01)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v3.1.1...v3.1.2)

**Merged pull requests:**

- Fix spring plugin in root project [\#364](https://github.com/bancolombia/scaffold-clean-architecture/pull/364) ([juancgalvis](https://github.com/juancgalvis))

## [v3.1.1](https://github.com/bancolombia/scaffold-clean-architecture/tree/v3.1.1) (2023-06-01)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v3.1.0...v3.1.1)

**Merged pull requests:**

- fix\(refactor\): refactor utils name for clarity, remove lifecycle logs [\#363](https://github.com/bancolombia/scaffold-clean-architecture/pull/363) ([juancgalvis](https://github.com/juancgalvis))

## [v3.1.0](https://github.com/bancolombia/scaffold-clean-architecture/tree/v3.1.0) (2023-05-31)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v3.0.9...v3.1.0)

**Merged pull requests:**

- feat\(after task hook\): Add hook that finds a module factory with patt… [\#362](https://github.com/bancolombia/scaffold-clean-architecture/pull/362) ([juancgalvis](https://github.com/juancgalvis))
- Add archunit tests with default rules [\#355](https://github.com/bancolombia/scaffold-clean-architecture/pull/355) ([juancgalvis](https://github.com/juancgalvis))

## [v3.0.9](https://github.com/bancolombia/scaffold-clean-architecture/tree/v3.0.9) (2023-05-30)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v3.0.8...v3.0.9)

## [v3.0.8](https://github.com/bancolombia/scaffold-clean-architecture/tree/v3.0.8) (2023-05-30)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v3.0.7...v3.0.8)

## [v3.0.7](https://github.com/bancolombia/scaffold-clean-architecture/tree/v3.0.7) (2023-05-30)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v3.0.6...v3.0.7)

**Merged pull requests:**

- fix\(actions\) to GitHub repo [\#361](https://github.com/bancolombia/scaffold-clean-architecture/pull/361) ([juancgalvis](https://github.com/juancgalvis))

## [v3.0.6](https://github.com/bancolombia/scaffold-clean-architecture/tree/v3.0.6) (2023-05-30)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v3.0.5...v3.0.6)

**Merged pull requests:**

- fix\(github actions\): signing dependency removed, remove prefix of v i… [\#360](https://github.com/bancolombia/scaffold-clean-architecture/pull/360) ([juancgalvis](https://github.com/juancgalvis))

## [v3.0.5](https://github.com/bancolombia/scaffold-clean-architecture/tree/v3.0.5) (2023-05-29)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v3.0.4...v3.0.5)

**Merged pull requests:**

- Feature/automatic factory type detection [\#359](https://github.com/bancolombia/scaffold-clean-architecture/pull/359) ([juancgalvis](https://github.com/juancgalvis))
- fix release pipeline [\#358](https://github.com/bancolombia/scaffold-clean-architecture/pull/358) ([santitigaga](https://github.com/santitigaga))

## [v3.0.4](https://github.com/bancolombia/scaffold-clean-architecture/tree/v3.0.4) (2023-05-17)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v1.0.0...v3.0.4)

## [v1.0.0](https://github.com/bancolombia/scaffold-clean-architecture/tree/v1.0.0) (2023-05-17)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/3.0.3...v1.0.0)

**Closed issues:**

- Draft [\#354](https://github.com/bancolombia/scaffold-clean-architecture/issues/354)

**Merged pull requests:**

- Fix semantic release [\#357](https://github.com/bancolombia/scaffold-clean-architecture/pull/357) ([santitigaga](https://github.com/santitigaga))
- Use semantic release [\#356](https://github.com/bancolombia/scaffold-clean-architecture/pull/356) ([santitigaga](https://github.com/santitigaga))
- add block hound validations to reactive projects [\#353](https://github.com/bancolombia/scaffold-clean-architecture/pull/353) ([juancgalvis](https://github.com/juancgalvis))

## [3.0.3](https://github.com/bancolombia/scaffold-clean-architecture/tree/3.0.3) (2023-04-25)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/3.0.2...3.0.3)

**Merged pull requests:**

- Feature/charsets [\#352](https://github.com/bancolombia/scaffold-clean-architecture/pull/352) ([juancgalvis](https://github.com/juancgalvis))

## [3.0.2](https://github.com/bancolombia/scaffold-clean-architecture/tree/3.0.2) (2023-04-10)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/3.0.1...3.0.2)

**Merged pull requests:**

- Performance test update and test fix [\#349](https://github.com/bancolombia/scaffold-clean-architecture/pull/349) ([maocq](https://github.com/maocq))

## [3.0.1](https://github.com/bancolombia/scaffold-clean-architecture/tree/3.0.1) (2023-03-31)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/3.0.0...3.0.1)

**Merged pull requests:**

- fix upgrade junit [\#348](https://github.com/bancolombia/scaffold-clean-architecture/pull/348) ([juancgalvis](https://github.com/juancgalvis))
- Feature/generated code analysis [\#347](https://github.com/bancolombia/scaffold-clean-architecture/pull/347) ([juancgalvis](https://github.com/juancgalvis))

## [3.0.0](https://github.com/bancolombia/scaffold-clean-architecture/tree/3.0.0) (2023-02-27)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/3.0.0-alpha...3.0.0)

**Closed issues:**

- Change the automatic use of @Data as a good practice of Clean Code [\#332](https://github.com/bancolombia/scaffold-clean-architecture/issues/332)

**Merged pull requests:**

- fix release task [\#344](https://github.com/bancolombia/scaffold-clean-architecture/pull/344) ([santitigaga](https://github.com/santitigaga))
- replace @Data [\#333](https://github.com/bancolombia/scaffold-clean-architecture/pull/333) ([santitigaga](https://github.com/santitigaga))

## [3.0.0-alpha](https://github.com/bancolombia/scaffold-clean-architecture/tree/3.0.0-alpha) (2023-02-16)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/2.4.10...3.0.0-alpha)

**Closed issues:**

- Validate Spring Boot 3 - DYNAMODB [\#328](https://github.com/bancolombia/scaffold-clean-architecture/issues/328)
- Validate Spring Boot 3 - S3 [\#327](https://github.com/bancolombia/scaffold-clean-architecture/issues/327)
- Validate Spring Boot 3 - SECRETS [\#326](https://github.com/bancolombia/scaffold-clean-architecture/issues/326)
- Validate Spring Boot 3 - KMS [\#325](https://github.com/bancolombia/scaffold-clean-architecture/issues/325)
- Validate Spring Boot 3 - R2DBC [\#324](https://github.com/bancolombia/scaffold-clean-architecture/issues/324)
- Validate Spring Boot 3 - REDIS [\#323](https://github.com/bancolombia/scaffold-clean-architecture/issues/323)
- Validate Spring Boot 3 - MONGODB [\#321](https://github.com/bancolombia/scaffold-clean-architecture/issues/321)
- Validate Spring Boot 3 - JPA [\#320](https://github.com/bancolombia/scaffold-clean-architecture/issues/320)
- Validate Spring Boot 3 - MQ [\#319](https://github.com/bancolombia/scaffold-clean-architecture/issues/319)
- Validate Spring Boot 3 - ASYNCEVENTHANDLER - ASYNCEVENTBUS [\#318](https://github.com/bancolombia/scaffold-clean-architecture/issues/318)
- Validate Spring Boot 3 - RESTMVC [\#317](https://github.com/bancolombia/scaffold-clean-architecture/issues/317)
- Validate Spring Boot 3 - GraphQL [\#316](https://github.com/bancolombia/scaffold-clean-architecture/issues/316)
- Add configuration parameter to indicate spring boot track [\#314](https://github.com/bancolombia/scaffold-clean-architecture/issues/314)
- Update each adapter or helper module for compatibility with Spring Boot 3 [\#311](https://github.com/bancolombia/scaffold-clean-architecture/issues/311)
- Update base structure with required changes for Spring Boot 3 [\#310](https://github.com/bancolombia/scaffold-clean-architecture/issues/310)

**Merged pull requests:**

- Update rest entrypoint RequestMapping path [\#343](https://github.com/bancolombia/scaffold-clean-architecture/pull/343) ([juancgalvis](https://github.com/juancgalvis))
- Add new updates from sb2 to sb3 [\#342](https://github.com/bancolombia/scaffold-clean-architecture/pull/342) ([juancgalvis](https://github.com/juancgalvis))
- Feature/spring boot 3.0.x [\#341](https://github.com/bancolombia/scaffold-clean-architecture/pull/341) ([juancgalvis](https://github.com/juancgalvis))

## [2.4.10](https://github.com/bancolombia/scaffold-clean-architecture/tree/2.4.10) (2023-02-06)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/2.4.9...2.4.10)

**Closed issues:**

- Validate Spring Boot 3 - RESTCONSUMER [\#322](https://github.com/bancolombia/scaffold-clean-architecture/issues/322)
- Validate Spring Boot 3 - RSocket [\#315](https://github.com/bancolombia/scaffold-clean-architecture/issues/315)
- Validate Spring Boot 3 - SQS [\#313](https://github.com/bancolombia/scaffold-clean-architecture/issues/313)
- Validate Spring Boot 3 - WEBFLUX [\#312](https://github.com/bancolombia/scaffold-clean-architecture/issues/312)
- Generate changelog automatically [\#259](https://github.com/bancolombia/scaffold-clean-architecture/issues/259)

**Merged pull requests:**

- Feature/r2dbc unit test [\#330](https://github.com/bancolombia/scaffold-clean-architecture/pull/330) ([santicalleg](https://github.com/santicalleg))
- Feature/webflux unit tests [\#309](https://github.com/bancolombia/scaffold-clean-architecture/pull/309) ([gabheadz](https://github.com/gabheadz))
- Add project language metric [\#308](https://github.com/bancolombia/scaffold-clean-architecture/pull/308) ([juancgalvis](https://github.com/juancgalvis))

## [2.4.9](https://github.com/bancolombia/scaffold-clean-architecture/tree/2.4.9) (2023-01-20)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/2.4.8...2.4.9)

**Closed issues:**

- Add AdapterOperations for r2dbc adapter [\#281](https://github.com/bancolombia/scaffold-clean-architecture/issues/281)

**Merged pull requests:**

- Add changelog generation [\#307](https://github.com/bancolombia/scaffold-clean-architecture/pull/307) ([juancgalvis](https://github.com/juancgalvis))
- update r2dbc driven adapter, use new r2dbc postgresql library [\#306](https://github.com/bancolombia/scaffold-clean-architecture/pull/306) ([juancgalvis](https://github.com/juancgalvis))

## [2.4.8](https://github.com/bancolombia/scaffold-clean-architecture/tree/2.4.8) (2023-01-19)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/2.4.7...2.4.8)

## [2.4.7](https://github.com/bancolombia/scaffold-clean-architecture/tree/2.4.7) (2023-01-19)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/2.4.6...2.4.7)

**Closed issues:**

- Add API schema validation based on OAS to acceptance test [\#297](https://github.com/bancolombia/scaffold-clean-architecture/issues/297)
- Metrics with Google Analitics [\#289](https://github.com/bancolombia/scaffold-clean-architecture/issues/289)

**Merged pull requests:**

- Functional test and analytics in Performance test task [\#305](https://github.com/bancolombia/scaffold-clean-architecture/pull/305) ([maocq](https://github.com/maocq))
- Generate usage analytics to improve project efforts, closes \#289 [\#303](https://github.com/bancolombia/scaffold-clean-architecture/pull/303) ([juancgalvis](https://github.com/juancgalvis))
- Performance test [\#302](https://github.com/bancolombia/scaffold-clean-architecture/pull/302) ([maocq](https://github.com/maocq))

## [2.4.6](https://github.com/bancolombia/scaffold-clean-architecture/tree/2.4.6) (2023-01-13)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/2.4.5...2.4.6)

**Implemented enhancements:**

- IDE's Plugin Extension [\#174](https://github.com/bancolombia/scaffold-clean-architecture/issues/174)
- Add api schema validation for oas [\#299](https://github.com/bancolombia/scaffold-clean-architecture/pull/299) ([LG-LopezBC](https://github.com/LG-LopezBC))

**Closed issues:**

- Intended implementation of business logic in UseCases [\#295](https://github.com/bancolombia/scaffold-clean-architecture/issues/295)
- Creting JPA driven Adapter Without Secret Dependency [\#294](https://github.com/bancolombia/scaffold-clean-architecture/issues/294)
- add pluginManagement in settings.gradle file [\#293](https://github.com/bancolombia/scaffold-clean-architecture/issues/293)
- Bad folder name JAVA [\#290](https://github.com/bancolombia/scaffold-clean-architecture/issues/290)
- Error when validating Model submodule, using custom BOM. [\#280](https://github.com/bancolombia/scaffold-clean-architecture/issues/280)
- Junit test not working [\#164](https://github.com/bancolombia/scaffold-clean-architecture/issues/164)

**Merged pull requests:**

- add pluginManagement closes \#293 [\#301](https://github.com/bancolombia/scaffold-clean-architecture/pull/301) ([juancgalvis](https://github.com/juancgalvis))
- Feature/jpa secret [\#300](https://github.com/bancolombia/scaffold-clean-architecture/pull/300) ([juancgalvis](https://github.com/juancgalvis))
- update dependencies [\#298](https://github.com/bancolombia/scaffold-clean-architecture/pull/298) ([juancgalvis](https://github.com/juancgalvis))
- feat\(model\_validation\): added extension property to white list dependencies [\#296](https://github.com/bancolombia/scaffold-clean-architecture/pull/296) ([gabheadz](https://github.com/gabheadz))
- Fix language name, closes \#290 [\#291](https://github.com/bancolombia/scaffold-clean-architecture/pull/291) ([juancgalvis](https://github.com/juancgalvis))

## [2.4.5](https://github.com/bancolombia/scaffold-clean-architecture/tree/2.4.5) (2022-09-22)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/2.4.4...2.4.5)

**Merged pull requests:**

- update dependencies [\#288](https://github.com/bancolombia/scaffold-clean-architecture/pull/288) ([juancgalvis](https://github.com/juancgalvis))
- use junit platform [\#287](https://github.com/bancolombia/scaffold-clean-architecture/pull/287) ([santitigaga](https://github.com/santitigaga))

## [2.4.4](https://github.com/bancolombia/scaffold-clean-architecture/tree/2.4.4) (2022-08-09)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/2.4.3...2.4.4)

**Implemented enhancements:**

- Upgrade okhttp client to latest 4.x versions [\#267](https://github.com/bancolombia/scaffold-clean-architecture/issues/267)
- Add driven adapter SQS for Kotlin reactive [\#255](https://github.com/bancolombia/scaffold-clean-architecture/issues/255)
- New feacture added to generate SQS reactive delivery adapter for the kotlin language [\#273](https://github.com/bancolombia/scaffold-clean-architecture/pull/273) ([AlexixsGit](https://github.com/AlexixsGit))

**Fixed bugs:**

- Fix  Some unit test failled in Windows [\#245](https://github.com/bancolombia/scaffold-clean-architecture/issues/245)

**Closed issues:**

- Upgrade project to Spring Boot 2.7 [\#268](https://github.com/bancolombia/scaffold-clean-architecture/issues/268)

**Merged pull requests:**

- Use primitive boolean instead of Boolean class [\#285](https://github.com/bancolombia/scaffold-clean-architecture/pull/285) ([juancgalvis](https://github.com/juancgalvis))
- Preparing for compatibility with next gradle 8 [\#284](https://github.com/bancolombia/scaffold-clean-architecture/pull/284) ([juancgalvis](https://github.com/juancgalvis))
- Update okhttp3 to latest version 4.x [\#283](https://github.com/bancolombia/scaffold-clean-architecture/pull/283) ([juancgalvis](https://github.com/juancgalvis))
- Upgrade root dependencies [\#282](https://github.com/bancolombia/scaffold-clean-architecture/pull/282) ([juancgalvis](https://github.com/juancgalvis))
- Added new imperative SQS driven adapter for kotlin [\#279](https://github.com/bancolombia/scaffold-clean-architecture/pull/279) ([AlexixsGit](https://github.com/AlexixsGit))

## [2.4.3](https://github.com/bancolombia/scaffold-clean-architecture/tree/2.4.3) (2022-06-30)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/2.4.2...2.4.3)

**Implemented enhancements:**

- add circleci pipeline [\#275](https://github.com/bancolombia/scaffold-clean-architecture/pull/275) ([davidpolaniaac](https://github.com/davidpolaniaac))

**Closed issues:**

- Update dynamodb sdk to version 2 for non reactive projects [\#249](https://github.com/bancolombia/scaffold-clean-architecture/issues/249)

**Merged pull requests:**

- fix unit tests [\#277](https://github.com/bancolombia/scaffold-clean-architecture/pull/277) ([davidpolaniaac](https://github.com/davidpolaniaac))
- fix functional tests [\#276](https://github.com/bancolombia/scaffold-clean-architecture/pull/276) ([davidpolaniaac](https://github.com/davidpolaniaac))
- fix azure devops pipeline [\#274](https://github.com/bancolombia/scaffold-clean-architecture/pull/274) ([davidpolaniaac](https://github.com/davidpolaniaac))
- Revert "Update aws sdk version for dynamodb" [\#272](https://github.com/bancolombia/scaffold-clean-architecture/pull/272) ([santitigaga](https://github.com/santitigaga))
- Update aws sdk version for dynamodb [\#265](https://github.com/bancolombia/scaffold-clean-architecture/pull/265) ([dhfherna](https://github.com/dhfherna))

## [2.4.2](https://github.com/bancolombia/scaffold-clean-architecture/tree/2.4.2) (2022-06-21)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/2.4.1...2.4.2)

**Implemented enhancements:**

- Make minor update to Spring Boot 2.6.8 [\#261](https://github.com/bancolombia/scaffold-clean-architecture/issues/261)
- Pipeline Support For Jenkins [\#170](https://github.com/bancolombia/scaffold-clean-architecture/issues/170)

**Merged pull requests:**

- Add Jenkins pipeline [\#270](https://github.com/bancolombia/scaffold-clean-architecture/pull/270) ([davidpolaniaac](https://github.com/davidpolaniaac))
- Create codeql.yml [\#266](https://github.com/bancolombia/scaffold-clean-architecture/pull/266) ([dericop](https://github.com/dericop))
- Update Constants.java [\#264](https://github.com/bancolombia/scaffold-clean-architecture/pull/264) ([dhfherna](https://github.com/dhfherna))
- upgrade to latest commons jms library with reconnections [\#262](https://github.com/bancolombia/scaffold-clean-architecture/pull/262) ([juancgalvis](https://github.com/juancgalvis))
- Update Dockerfile [\#254](https://github.com/bancolombia/scaffold-clean-architecture/pull/254) ([JorgeA1206](https://github.com/JorgeA1206))

## [2.4.1](https://github.com/bancolombia/scaffold-clean-architecture/tree/2.4.1) (2022-06-03)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/2.4.0...2.4.1)

**Merged pull requests:**

- Create SQS sender for imperative projects [\#253](https://github.com/bancolombia/scaffold-clean-architecture/pull/253) ([juancgalvis](https://github.com/juancgalvis))
- Create SQS listener for imperative projects [\#252](https://github.com/bancolombia/scaffold-clean-architecture/pull/252) ([juancgalvis](https://github.com/juancgalvis))
- Activate secrets scannning tool [\#251](https://github.com/bancolombia/scaffold-clean-architecture/pull/251) ([dhfherna](https://github.com/dhfherna))

## [2.4.0](https://github.com/bancolombia/scaffold-clean-architecture/tree/2.4.0) (2022-05-25)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/2.3.4...2.4.0)

**Merged pull requests:**

- Feature/metrics [\#250](https://github.com/bancolombia/scaffold-clean-architecture/pull/250) ([juancgalvis](https://github.com/juancgalvis))
- Fix security alerts [\#248](https://github.com/bancolombia/scaffold-clean-architecture/pull/248) ([dhfherna](https://github.com/dhfherna))
- Fix code scanning alerts [\#246](https://github.com/bancolombia/scaffold-clean-architecture/pull/246) ([dhfherna](https://github.com/dhfherna))

## [2.3.4](https://github.com/bancolombia/scaffold-clean-architecture/tree/2.3.4) (2022-05-17)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/2.3.3...2.3.4)

**Merged pull requests:**

- Update github action [\#247](https://github.com/bancolombia/scaffold-clean-architecture/pull/247) ([santitigaga](https://github.com/santitigaga))
- Feature SQS sender [\#243](https://github.com/bancolombia/scaffold-clean-architecture/pull/243) ([juancgalvis](https://github.com/juancgalvis))
- SQS entry point [\#242](https://github.com/bancolombia/scaffold-clean-architecture/pull/242) ([juancgalvis](https://github.com/juancgalvis))
- Update project sample [\#241](https://github.com/bancolombia/scaffold-clean-architecture/pull/241) ([JuanDGiraldoM](https://github.com/JuanDGiraldoM))

## [2.3.3](https://github.com/bancolombia/scaffold-clean-architecture/tree/2.3.3) (2022-05-05)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/2.3.2...2.3.3)

**Merged pull requests:**

- fix boolean property in ca task, set specific jar name in Dockerfile [\#240](https://github.com/bancolombia/scaffold-clean-architecture/pull/240) ([juancgalvis](https://github.com/juancgalvis))

## [2.3.2](https://github.com/bancolombia/scaffold-clean-architecture/tree/2.3.2) (2022-05-04)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/2.3.1...2.3.2)

**Closed issues:**

- Include aws dependency bom [\#219](https://github.com/bancolombia/scaffold-clean-architecture/issues/219)
- These dependencies are in the app service but it should be in the entrypoint configuration [\#182](https://github.com/bancolombia/scaffold-clean-architecture/issues/182)
- Upgrade dependencies and Spring Boot version [\#181](https://github.com/bancolombia/scaffold-clean-architecture/issues/181)
- Missing import Redis adapter [\#162](https://github.com/bancolombia/scaffold-clean-architecture/issues/162)

**Merged pull requests:**

- Fix  code smells [\#239](https://github.com/bancolombia/scaffold-clean-architecture/pull/239) ([juancgalvis](https://github.com/juancgalvis))
- Add gradle validate project task update, regenerate base project files [\#238](https://github.com/bancolombia/scaffold-clean-architecture/pull/238) ([juancgalvis](https://github.com/juancgalvis))
- Feature AWS maven bom [\#237](https://github.com/bancolombia/scaffold-clean-architecture/pull/237) ([juancgalvis](https://github.com/juancgalvis))
- fix server exclusions for restmvc entrypoint close \#182 [\#236](https://github.com/bancolombia/scaffold-clean-architecture/pull/236) ([juancgalvis](https://github.com/juancgalvis))
- Fix Duration class import in redis adapter close \#162 [\#235](https://github.com/bancolombia/scaffold-clean-architecture/pull/235) ([juancgalvis](https://github.com/juancgalvis))

## [2.3.1](https://github.com/bancolombia/scaffold-clean-architecture/tree/2.3.1) (2022-05-03)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/2.3.0...2.3.1)

**Merged pull requests:**

- Fix upgrades [\#234](https://github.com/bancolombia/scaffold-clean-architecture/pull/234) ([juancgalvis](https://github.com/juancgalvis))

## [2.3.0](https://github.com/bancolombia/scaffold-clean-architecture/tree/2.3.0) (2022-05-02)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/2.2.5...2.3.0)

**Merged pull requests:**

- Feature/plugin upgrade [\#233](https://github.com/bancolombia/scaffold-clean-architecture/pull/233) ([juancgalvis](https://github.com/juancgalvis))

## [2.2.5](https://github.com/bancolombia/scaffold-clean-architecture/tree/2.2.5) (2022-04-28)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/2.2.4...2.2.5)

**Merged pull requests:**

- Upgrade commit actions task [\#232](https://github.com/bancolombia/scaffold-clean-architecture/pull/232) ([juancgalvis](https://github.com/juancgalvis))
- Feature upgrade commons jms [\#231](https://github.com/bancolombia/scaffold-clean-architecture/pull/231) ([juancgalvis](https://github.com/juancgalvis))
- upgrade spring boot dependency version and set specific output jar name [\#230](https://github.com/bancolombia/scaffold-clean-architecture/pull/230) ([juancgalvis](https://github.com/juancgalvis))

## [2.2.4](https://github.com/bancolombia/scaffold-clean-architecture/tree/2.2.4) (2022-04-05)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/2.2.3...2.2.4)

**Implemented enhancements:**

- Rest Build Support Based On YML Or Swagger [\#169](https://github.com/bancolombia/scaffold-clean-architecture/issues/169)
- add example rest consumer [\#228](https://github.com/bancolombia/scaffold-clean-architecture/pull/228) ([jakspok](https://github.com/jakspok))
- add example r2dbc [\#227](https://github.com/bancolombia/scaffold-clean-architecture/pull/227) ([jakspok](https://github.com/jakspok))
- Add driver adapter bin stash [\#222](https://github.com/bancolombia/scaffold-clean-architecture/pull/222) ([jakspok](https://github.com/jakspok))
- add swagger to rest entry-points include reactive [\#220](https://github.com/bancolombia/scaffold-clean-architecture/pull/220) ([ElvertMora](https://github.com/ElvertMora))

**Merged pull requests:**

- upgrade springboot version [\#229](https://github.com/bancolombia/scaffold-clean-architecture/pull/229) ([juancgalvis](https://github.com/juancgalvis))
- fix config files [\#226](https://github.com/bancolombia/scaffold-clean-architecture/pull/226) ([ElvertMora](https://github.com/ElvertMora))
- example s3 [\#225](https://github.com/bancolombia/scaffold-clean-architecture/pull/225) ([ElvertMora](https://github.com/ElvertMora))
- example mongo reactive [\#224](https://github.com/bancolombia/scaffold-clean-architecture/pull/224) ([ElvertMora](https://github.com/ElvertMora))
- redis example and dinamoDb example [\#223](https://github.com/bancolombia/scaffold-clean-architecture/pull/223) ([ElvertMora](https://github.com/ElvertMora))
- upgrade reactive commons [\#208](https://github.com/bancolombia/scaffold-clean-architecture/pull/208) ([juancgalvis](https://github.com/juancgalvis))
- Refactor and clean plugin  [\#194](https://github.com/bancolombia/scaffold-clean-architecture/pull/194) ([jakspok](https://github.com/jakspok))

## [2.2.3](https://github.com/bancolombia/scaffold-clean-architecture/tree/2.2.3) (2022-02-25)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/2.2.2...2.2.3)

**Merged pull requests:**

- Improve DynamoDB Adapter [\#218](https://github.com/bancolombia/scaffold-clean-architecture/pull/218) ([santitigaga](https://github.com/santitigaga))

## [2.2.2](https://github.com/bancolombia/scaffold-clean-architecture/tree/2.2.2) (2022-02-07)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/2.2.1...2.2.2)

**Implemented enhancements:**

- Driven Adapter  for DynamoDb [\#198](https://github.com/bancolombia/scaffold-clean-architecture/issues/198)
- add driven adapter dynamo DB to kotlin and java [\#212](https://github.com/bancolombia/scaffold-clean-architecture/pull/212) ([ElvertMora](https://github.com/ElvertMora))

**Merged pull requests:**

- Reactive r2dbc and CA example [\#135](https://github.com/bancolombia/scaffold-clean-architecture/pull/135) ([dericop](https://github.com/dericop))

## [2.2.1](https://github.com/bancolombia/scaffold-clean-architecture/tree/2.2.1) (2022-01-28)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/2.2.0...2.2.1)

**Merged pull requests:**

- Update java version [\#214](https://github.com/bancolombia/scaffold-clean-architecture/pull/214) ([maocq](https://github.com/maocq))

## [2.2.0](https://github.com/bancolombia/scaffold-clean-architecture/tree/2.2.0) (2022-01-19)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/2.1.4...2.2.0)

**Implemented enhancements:**

- Driven adapter client ktor [\#204](https://github.com/bancolombia/scaffold-clean-architecture/pull/204) ([ElvertMora](https://github.com/ElvertMora))

**Merged pull requests:**

- Feature/upgrade commons jms [\#207](https://github.com/bancolombia/scaffold-clean-architecture/pull/207) ([juancgalvis](https://github.com/juancgalvis))

## [2.1.4](https://github.com/bancolombia/scaffold-clean-architecture/tree/2.1.4) (2022-01-14)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/2.1.3...2.1.4)

**Implemented enhancements:**

- New entry point type - Scheduled [\#117](https://github.com/bancolombia/scaffold-clean-architecture/issues/117)

**Merged pull requests:**

- Feature/upgrade commons jms [\#206](https://github.com/bancolombia/scaffold-clean-architecture/pull/206) ([juancgalvis](https://github.com/juancgalvis))

## [2.1.3](https://github.com/bancolombia/scaffold-clean-architecture/tree/2.1.3) (2022-01-14)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/2.1.2...2.1.3)

**Merged pull requests:**

- upgrade commons-jms [\#205](https://github.com/bancolombia/scaffold-clean-architecture/pull/205) ([juancgalvis](https://github.com/juancgalvis))

## [2.1.2](https://github.com/bancolombia/scaffold-clean-architecture/tree/2.1.2) (2022-01-12)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/2.1.1...2.1.2)

**Merged pull requests:**

- Publish artifact in github packages [\#201](https://github.com/bancolombia/scaffold-clean-architecture/pull/201) ([santitigaga](https://github.com/santitigaga))

## [2.1.1](https://github.com/bancolombia/scaffold-clean-architecture/tree/2.1.1) (2022-01-11)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/2.1.0...2.1.1)

**Implemented enhancements:**

- New task to update the plugin and dependencies. [\#195](https://github.com/bancolombia/scaffold-clean-architecture/issues/195)

**Closed issues:**

- Version 2.x doesn't read gradle.properties file [\#197](https://github.com/bancolombia/scaffold-clean-architecture/issues/197)
- Support for Eclipse [\#168](https://github.com/bancolombia/scaffold-clean-architecture/issues/168)

**Merged pull requests:**

- Java 11 [\#200](https://github.com/bancolombia/scaffold-clean-architecture/pull/200) ([maocq](https://github.com/maocq))
- Fix error in functional tests [\#199](https://github.com/bancolombia/scaffold-clean-architecture/pull/199) ([santitigaga](https://github.com/santitigaga))
- Change the right title for kotlin structure picture [\#196](https://github.com/bancolombia/scaffold-clean-architecture/pull/196) ([XYF001](https://github.com/XYF001))

## [2.1.0](https://github.com/bancolombia/scaffold-clean-architecture/tree/2.1.0) (2021-12-07)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/2.0.0...2.1.0)

**Implemented enhancements:**

- Task to update plugin and dependencies [\#193](https://github.com/bancolombia/scaffold-clean-architecture/pull/193) ([santitigaga](https://github.com/santitigaga))
- Add task module delete kotlin [\#192](https://github.com/bancolombia/scaffold-clean-architecture/pull/192) ([jakspok](https://github.com/jakspok))

**Merged pull requests:**

- Scaffold kotlin code Add EntryPoints Missing [\#190](https://github.com/bancolombia/scaffold-clean-architecture/pull/190) ([jakspok](https://github.com/jakspok))
- Drivers adapters kotlin code 2 [\#189](https://github.com/bancolombia/scaffold-clean-architecture/pull/189) ([ElvertMora](https://github.com/ElvertMora))

## [2.0.0](https://github.com/bancolombia/scaffold-clean-architecture/tree/2.0.0) (2021-11-17)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/untagged-e6951c62b2620cdb7ffd...2.0.0)

## [untagged-e6951c62b2620cdb7ffd](https://github.com/bancolombia/scaffold-clean-architecture/tree/untagged-e6951c62b2620cdb7ffd) (2021-11-16)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v2.0.0RELEASE...untagged-e6951c62b2620cdb7ffd)

## [v2.0.0RELEASE](https://github.com/bancolombia/scaffold-clean-architecture/tree/v2.0.0RELEASE) (2021-11-16)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/1.9.9...v2.0.0RELEASE)

**Implemented enhancements:**

- Scaffold kotlin code [\#188](https://github.com/bancolombia/scaffold-clean-architecture/pull/188) ([jakspok](https://github.com/jakspok))

**Closed issues:**

- Scala project support [\#179](https://github.com/bancolombia/scaffold-clean-architecture/issues/179)
- Kotlin Pojects Supports [\#178](https://github.com/bancolombia/scaffold-clean-architecture/issues/178)

**Merged pull requests:**

- Update handler.java.mustache [\#187](https://github.com/bancolombia/scaffold-clean-architecture/pull/187) ([dbuos](https://github.com/dbuos))
- Create LICENSE [\#185](https://github.com/bancolombia/scaffold-clean-architecture/pull/185) ([jakspok](https://github.com/jakspok))

## [1.9.9](https://github.com/bancolombia/scaffold-clean-architecture/tree/1.9.9) (2021-10-19)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/1.9.8...1.9.9)

**Fixed bugs:**

- Rename router class - Webflux entrypoint [\#161](https://github.com/bancolombia/scaffold-clean-architecture/pull/161) ([santitigaga](https://github.com/santitigaga))

**Closed issues:**

- Soporte para kotlin [\#165](https://github.com/bancolombia/scaffold-clean-architecture/issues/165)

**Merged pull requests:**

- Replace compile to implementation [\#180](https://github.com/bancolombia/scaffold-clean-architecture/pull/180) ([santitigaga](https://github.com/santitigaga))
- upgrade reactive commons dependency version [\#167](https://github.com/bancolombia/scaffold-clean-architecture/pull/167) ([juancgalvis](https://github.com/juancgalvis))

## [1.9.8](https://github.com/bancolombia/scaffold-clean-architecture/tree/1.9.8) (2021-09-20)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/1.9.7...1.9.8)

**Merged pull requests:**

- Update commons jms [\#160](https://github.com/bancolombia/scaffold-clean-architecture/pull/160) ([juancgalvis](https://github.com/juancgalvis))

## [1.9.7](https://github.com/bancolombia/scaffold-clean-architecture/tree/1.9.7) (2021-08-10)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/1.9.6...1.9.7)

**Implemented enhancements:**

- Helper task [\#159](https://github.com/bancolombia/scaffold-clean-architecture/pull/159) ([santitigaga](https://github.com/santitigaga))

## [1.9.6](https://github.com/bancolombia/scaffold-clean-architecture/tree/1.9.6) (2021-08-04)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/1.9.5...1.9.6)

**Fixed bugs:**

- Problemas con Gradle 7.0 [\#148](https://github.com/bancolombia/scaffold-clean-architecture/issues/148)
- Upgrade configurations gradle 7 [\#158](https://github.com/bancolombia/scaffold-clean-architecture/pull/158) ([santitigaga](https://github.com/santitigaga))

## [1.9.5](https://github.com/bancolombia/scaffold-clean-architecture/tree/1.9.5) (2021-07-21)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/1.9.4...1.9.5)

**Implemented enhancements:**

- Enable JMS [\#116](https://github.com/bancolombia/scaffold-clean-architecture/issues/116)
- Extract mq common as library [\#156](https://github.com/bancolombia/scaffold-clean-architecture/pull/156) ([juancgalvis](https://github.com/juancgalvis))
- Acceptance Test With Karate Framework [\#155](https://github.com/bancolombia/scaffold-clean-architecture/pull/155) ([santitigaga](https://github.com/santitigaga))

**Closed issues:**

- Missing semicolons [\#150](https://github.com/bancolombia/scaffold-clean-architecture/issues/150)

**Merged pull requests:**

- Feature/jms mq [\#154](https://github.com/bancolombia/scaffold-clean-architecture/pull/154) ([juancgalvis](https://github.com/juancgalvis))
- improve web client reactor [\#153](https://github.com/bancolombia/scaffold-clean-architecture/pull/153) ([santitigaga](https://github.com/santitigaga))

## [1.9.4](https://github.com/bancolombia/scaffold-clean-architecture/tree/1.9.4) (2021-05-20)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/1.9.3...1.9.4)

**Implemented enhancements:**

- Append ValidateStructure in Build Task [\#152](https://github.com/bancolombia/scaffold-clean-architecture/pull/152) ([santitigaga](https://github.com/santitigaga))

**Fixed bugs:**

- Added missing semicolons [\#151](https://github.com/bancolombia/scaffold-clean-architecture/pull/151) ([D-Jurado](https://github.com/D-Jurado))

**Merged pull requests:**

- Update documentation of beans  [\#149](https://github.com/bancolombia/scaffold-clean-architecture/pull/149) ([santitigaga](https://github.com/santitigaga))

## [1.9.3](https://github.com/bancolombia/scaffold-clean-architecture/tree/1.9.3) (2021-04-20)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v1.9.2.RELEASE...1.9.3)

**Merged pull requests:**

- Upgrade common configuration [\#147](https://github.com/bancolombia/scaffold-clean-architecture/pull/147) ([santitigaga](https://github.com/santitigaga))
- Upgrade version automatically [\#146](https://github.com/bancolombia/scaffold-clean-architecture/pull/146) ([santitigaga](https://github.com/santitigaga))
- Set default gradle wrapper version [\#145](https://github.com/bancolombia/scaffold-clean-architecture/pull/145) ([santitigaga](https://github.com/santitigaga))

## [v1.9.2.RELEASE](https://github.com/bancolombia/scaffold-clean-architecture/tree/v1.9.2.RELEASE) (2021-04-13)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v1.9.1.RELEASE...v1.9.2.RELEASE)

**Merged pull requests:**

- Autodiscover of use cases [\#144](https://github.com/bancolombia/scaffold-clean-architecture/pull/144) ([santitigaga](https://github.com/santitigaga))

## [v1.9.1.RELEASE](https://github.com/bancolombia/scaffold-clean-architecture/tree/v1.9.1.RELEASE) (2021-04-13)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v1.9.0.RELEASE...v1.9.1.RELEASE)

**Implemented enhancements:**

- ObjectMapper Bean Missing [\#140](https://github.com/bancolombia/scaffold-clean-architecture/issues/140)

**Closed issues:**

- Node.js version [\#134](https://github.com/bancolombia/scaffold-clean-architecture/issues/134)
- Imperative projects should not be able to generate reactive driven adapters or entry points. [\#131](https://github.com/bancolombia/scaffold-clean-architecture/issues/131)

**Merged pull requests:**

- Add ObjectMapper generation [\#143](https://github.com/bancolombia/scaffold-clean-architecture/pull/143) ([juancgalvis](https://github.com/juancgalvis))
- Move loadPackage to generic method, enable task validations [\#142](https://github.com/bancolombia/scaffold-clean-architecture/pull/142) ([juancgalvis](https://github.com/juancgalvis))

## [v1.9.0.RELEASE](https://github.com/bancolombia/scaffold-clean-architecture/tree/v1.9.0.RELEASE) (2021-03-26)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v1.8.9.RELEASE...v1.9.0.RELEASE)

**Implemented enhancements:**

- New S3 driven adapter [\#115](https://github.com/bancolombia/scaffold-clean-architecture/issues/115)

**Merged pull requests:**

- Change Name Constructor S3Operations Without Lombok [\#139](https://github.com/bancolombia/scaffold-clean-architecture/pull/139) ([Gaviria9601](https://github.com/Gaviria9601))

## [v1.8.9.RELEASE](https://github.com/bancolombia/scaffold-clean-architecture/tree/v1.8.9.RELEASE) (2021-03-26)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v1.8.8.RELEASE...v1.8.9.RELEASE)

**Merged pull requests:**

- Sonarqube automatic module and sources settings [\#138](https://github.com/bancolombia/scaffold-clean-architecture/pull/138) ([juancgalvis](https://github.com/juancgalvis))
- Feature/driven adapter s3 [\#137](https://github.com/bancolombia/scaffold-clean-architecture/pull/137) ([Gaviria9601](https://github.com/Gaviria9601))
- Fixed bug in the package "co.com.bancolombia" by variable "{{package}}" on creating the entry-point webflux. [\#136](https://github.com/bancolombia/scaffold-clean-architecture/pull/136) ([jsierra93](https://github.com/jsierra93))
- Automatic code formatting [\#133](https://github.com/bancolombia/scaffold-clean-architecture/pull/133) ([santitigaga](https://github.com/santitigaga))

## [v1.8.8.RELEASE](https://github.com/bancolombia/scaffold-clean-architecture/tree/v1.8.8.RELEASE) (2021-03-04)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v1.8.7.RELEASE...v1.8.8.RELEASE)

**Implemented enhancements:**

- New event subscriptions entry point [\#100](https://github.com/bancolombia/scaffold-clean-architecture/issues/100)
- Feature: new entry point for events, commands and async queries handler. [\#130](https://github.com/bancolombia/scaffold-clean-architecture/pull/130) ([juancgalvis](https://github.com/juancgalvis))

**Fixed bugs:**

- Mongo Client for reactive project is blocking and deprecated [\#128](https://github.com/bancolombia/scaffold-clean-architecture/issues/128)

## [v1.8.7.RELEASE](https://github.com/bancolombia/scaffold-clean-architecture/tree/v1.8.7.RELEASE) (2021-03-03)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v1.8.6.RELEASE...v1.8.7.RELEASE)

**Implemented enhancements:**

- New Entry point Graphql server [\#123](https://github.com/bancolombia/scaffold-clean-architecture/issues/123)

**Fixed bugs:**

- Upgrade secrets manager dependency [\#111](https://github.com/bancolombia/scaffold-clean-architecture/issues/111)
- Feature/secretsmanager [\#127](https://github.com/bancolombia/scaffold-clean-architecture/pull/127) ([andmagom](https://github.com/andmagom))

**Merged pull requests:**

- Fix mongo client factory for reactive projects [\#129](https://github.com/bancolombia/scaffold-clean-architecture/pull/129) ([juancgalvis](https://github.com/juancgalvis))

## [v1.8.6.RELEASE](https://github.com/bancolombia/scaffold-clean-architecture/tree/v1.8.6.RELEASE) (2021-03-02)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v1.8.5.RELEASE...v1.8.6.RELEASE)

**Implemented enhancements:**

- New KMS driven adapter [\#119](https://github.com/bancolombia/scaffold-clean-architecture/issues/119)
- New Entry point and driven adapter Rsocket [\#118](https://github.com/bancolombia/scaffold-clean-architecture/issues/118)
- Driven Adapter KMS [\#124](https://github.com/bancolombia/scaffold-clean-architecture/pull/124) ([santitigaga](https://github.com/santitigaga))

**Fixed bugs:**

- Upgrade gradle to 6.0 or greater [\#113](https://github.com/bancolombia/scaffold-clean-architecture/issues/113)
- org.springframework.boot plugin removed [\#126](https://github.com/bancolombia/scaffold-clean-architecture/pull/126) ([alejobtc](https://github.com/alejobtc))

**Merged pull requests:**

- Feature/graphql server [\#125](https://github.com/bancolombia/scaffold-clean-architecture/pull/125) ([sandro30](https://github.com/sandro30))

## [v1.8.5.RELEASE](https://github.com/bancolombia/scaffold-clean-architecture/tree/v1.8.5.RELEASE) (2021-02-25)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v1.8.4.RELEASE...v1.8.5.RELEASE)

**Implemented enhancements:**

- Feature/rsocket components Driven adapter and Entry point [\#122](https://github.com/bancolombia/scaffold-clean-architecture/pull/122) ([sandro30](https://github.com/sandro30))

## [v1.8.4.RELEASE](https://github.com/bancolombia/scaffold-clean-architecture/tree/v1.8.4.RELEASE) (2021-02-24)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v1.8.3.RELEASE...v1.8.4.RELEASE)

**Implemented enhancements:**

- R2DBC Driven Adapter for reactive projects [\#112](https://github.com/bancolombia/scaffold-clean-architecture/issues/112)

**Merged pull requests:**

- R2dbc driven adapter templates [\#121](https://github.com/bancolombia/scaffold-clean-architecture/pull/121) ([dericop](https://github.com/dericop))

## [v1.8.3.RELEASE](https://github.com/bancolombia/scaffold-clean-architecture/tree/v1.8.3.RELEASE) (2021-02-23)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v1.8.2.RELEASE...v1.8.3.RELEASE)

**Implemented enhancements:**

- Driven Adapter for Redis [\#110](https://github.com/bancolombia/scaffold-clean-architecture/issues/110)

**Merged pull requests:**

- Upgrade gradle and spring version [\#120](https://github.com/bancolombia/scaffold-clean-architecture/pull/120) ([santitigaga](https://github.com/santitigaga))

## [v1.8.2.RELEASE](https://github.com/bancolombia/scaffold-clean-architecture/tree/v1.8.2.RELEASE) (2021-02-11)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v1.8.1.RELEASE...v1.8.2.RELEASE)

**Merged pull requests:**

- New Redis Driven Adapter [\#114](https://github.com/bancolombia/scaffold-clean-architecture/pull/114) ([juancgalvis](https://github.com/juancgalvis))

## [v1.8.1.RELEASE](https://github.com/bancolombia/scaffold-clean-architecture/tree/v1.8.1.RELEASE) (2021-02-05)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v1.8.0.RELEASE...v1.8.1.RELEASE)

**Fixed bugs:**

- Fix compatibility [\#109](https://github.com/bancolombia/scaffold-clean-architecture/pull/109) ([santitigaga](https://github.com/santitigaga))

## [v1.8.0.RELEASE](https://github.com/bancolombia/scaffold-clean-architecture/tree/v1.8.0.RELEASE) (2021-02-04)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v1.7.1.RELEASE...v1.8.0.RELEASE)

**Implemented enhancements:**

- New Driven adapter to consume API Rest Service [\#79](https://github.com/bancolombia/scaffold-clean-architecture/issues/79)
- Add/adapter client consumer \#79 [\#107](https://github.com/bancolombia/scaffold-clean-architecture/pull/107) ([sandro30](https://github.com/sandro30))

**Fixed bugs:**

- java 11 updated in pipelines [\#108](https://github.com/bancolombia/scaffold-clean-architecture/pull/108) ([santitigaga](https://github.com/santitigaga))

## [v1.7.1.RELEASE](https://github.com/bancolombia/scaffold-clean-architecture/tree/v1.7.1.RELEASE) (2021-01-27)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v1.7.0.RELEASE...v1.7.1.RELEASE)

**Implemented enhancements:**

- New Driven adapter to listen an event bus [\#87](https://github.com/bancolombia/scaffold-clean-architecture/issues/87)
- Disable Lombok [\#86](https://github.com/bancolombia/scaffold-clean-architecture/issues/86)
- Handler and Router [\#85](https://github.com/bancolombia/scaffold-clean-architecture/issues/85)
- Parallel download of dependencies not being used in default gradle wrapper properties [\#80](https://github.com/bancolombia/scaffold-clean-architecture/issues/80)
- Can use router functions in webflux [\#105](https://github.com/bancolombia/scaffold-clean-architecture/pull/105) ([santitigaga](https://github.com/santitigaga))
- Lombok will can be disabled [\#104](https://github.com/bancolombia/scaffold-clean-architecture/pull/104) ([santitigaga](https://github.com/santitigaga))
- github Action [\#103](https://github.com/bancolombia/scaffold-clean-architecture/pull/103) ([santitigaga](https://github.com/santitigaga))
- Implementation for issue \#94 [\#101](https://github.com/bancolombia/scaffold-clean-architecture/pull/101) ([D-Jurado](https://github.com/D-Jurado))

**Fixed bugs:**

- The plugin is not adding the libraries in project main [\#95](https://github.com/bancolombia/scaffold-clean-architecture/issues/95)
- Fix and upgrade new version springboot [\#106](https://github.com/bancolombia/scaffold-clean-architecture/pull/106) ([santitigaga](https://github.com/santitigaga))
- Fix validate structure, and refactor arrayLists [\#102](https://github.com/bancolombia/scaffold-clean-architecture/pull/102) ([santitigaga](https://github.com/santitigaga))

**Closed issues:**

- Error validating structure when generate a reactive project. [\#99](https://github.com/bancolombia/scaffold-clean-architecture/issues/99)
- Use Application Server Undertow when generating an imperative structure [\#94](https://github.com/bancolombia/scaffold-clean-architecture/issues/94)
- Add Github Actions in pipelines as a code [\#92](https://github.com/bancolombia/scaffold-clean-architecture/issues/92)

**Merged pull requests:**

- Issue and pull request template [\#98](https://github.com/bancolombia/scaffold-clean-architecture/pull/98) ([santitigaga](https://github.com/santitigaga))

## [v1.7.0.RELEASE](https://github.com/bancolombia/scaffold-clean-architecture/tree/v1.7.0.RELEASE) (2020-11-11)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v1.6.9.RELEASE...v1.7.0.RELEASE)

**Closed issues:**

- LocalContainerEntityManagerFactoryBean cannot resolve setPackagesToScan [\#96](https://github.com/bancolombia/scaffold-clean-architecture/issues/96)

**Merged pull requests:**

- Fix JPA Driven Adapter Dependencies [\#97](https://github.com/bancolombia/scaffold-clean-architecture/pull/97) ([juancgalvis](https://github.com/juancgalvis))
- Feature/readme [\#93](https://github.com/bancolombia/scaffold-clean-architecture/pull/93) ([JuanDGiraldoM](https://github.com/JuanDGiraldoM))

## [v1.6.9.RELEASE](https://github.com/bancolombia/scaffold-clean-architecture/tree/v1.6.9.RELEASE) (2020-09-15)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v1.6.8.RELEASE...v1.6.9.RELEASE)

**Merged pull requests:**

- Feature/readme [\#91](https://github.com/bancolombia/scaffold-clean-architecture/pull/91) ([JuanDGiraldoM](https://github.com/JuanDGiraldoM))
- Update gradle task for sonarqube integration [\#90](https://github.com/bancolombia/scaffold-clean-architecture/pull/90) ([JuanDGiraldoM](https://github.com/JuanDGiraldoM))
- Improve code coverage in sonar with lombok [\#89](https://github.com/bancolombia/scaffold-clean-architecture/pull/89) ([JuanDGiraldoM](https://github.com/JuanDGiraldoM))

## [v1.6.8.RELEASE](https://github.com/bancolombia/scaffold-clean-architecture/tree/v1.6.8.RELEASE) (2020-08-25)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v1.6.7.RELEASE...v1.6.8.RELEASE)

**Merged pull requests:**

- Update mongo-repository.java.mustache [\#88](https://github.com/bancolombia/scaffold-clean-architecture/pull/88) ([juancgalvis](https://github.com/juancgalvis))
- Se corrige documentación [\#84](https://github.com/bancolombia/scaffold-clean-architecture/pull/84) ([gonchalo620](https://github.com/gonchalo620))

## [v1.6.7.RELEASE](https://github.com/bancolombia/scaffold-clean-architecture/tree/v1.6.7.RELEASE) (2020-08-12)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v1.6.6.RELEASE...v1.6.7.RELEASE)

**Implemented enhancements:**

- Task to validate the project [\#10](https://github.com/bancolombia/scaffold-clean-architecture/issues/10)
- Ignore hprof files [\#83](https://github.com/bancolombia/scaffold-clean-architecture/pull/83) ([santitigaga](https://github.com/santitigaga))

**Fixed bugs:**

- Fix setup of unit testing in usecase and model tasks [\#82](https://github.com/bancolombia/scaffold-clean-architecture/pull/82) ([santitigaga](https://github.com/santitigaga))

**Merged pull requests:**

- Typo error fixed in readme file [\#81](https://github.com/bancolombia/scaffold-clean-architecture/pull/81) ([andmagom](https://github.com/andmagom))

## [v1.6.6.RELEASE](https://github.com/bancolombia/scaffold-clean-architecture/tree/v1.6.6.RELEASE) (2020-07-03)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v1.6.5.RELEASE...v1.6.6.RELEASE)

**Implemented enhancements:**

- Feature/validate structure [\#75](https://github.com/bancolombia/scaffold-clean-architecture/pull/75) ([santitigaga](https://github.com/santitigaga))

**Closed issues:**

- Tarea gradle para generar reporte cobertura con jacoco [\#77](https://github.com/bancolombia/scaffold-clean-architecture/issues/77)

## [v1.6.5.RELEASE](https://github.com/bancolombia/scaffold-clean-architecture/tree/v1.6.5.RELEASE) (2020-06-30)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v1.6.4.RELEASE...v1.6.5.RELEASE)

**Implemented enhancements:**

- Enable creation of MongoDB driven adapter for reactive projects [\#70](https://github.com/bancolombia/scaffold-clean-architecture/issues/70)
- print help on error task usage [\#76](https://github.com/bancolombia/scaffold-clean-architecture/pull/76) ([juancgalvis](https://github.com/juancgalvis))

**Closed issues:**

- Add new documentation to readme file [\#61](https://github.com/bancolombia/scaffold-clean-architecture/issues/61)
- Improve gradle tasks cli usability [\#60](https://github.com/bancolombia/scaffold-clean-architecture/issues/60)

## [v1.6.4.RELEASE](https://github.com/bancolombia/scaffold-clean-architecture/tree/v1.6.4.RELEASE) (2020-06-26)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v1.6.3.RELEASE...v1.6.4.RELEASE)

**Implemented enhancements:**

- Feature/reactive mongodb [\#74](https://github.com/bancolombia/scaffold-clean-architecture/pull/74) ([juancgalvis](https://github.com/juancgalvis))

**Merged pull requests:**

- Add new documentation to readme file [\#73](https://github.com/bancolombia/scaffold-clean-architecture/pull/73) ([santitigaga](https://github.com/santitigaga))

## [v1.6.3.RELEASE](https://github.com/bancolombia/scaffold-clean-architecture/tree/v1.6.3.RELEASE) (2020-06-24)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v1.6.2.RELEASE...v1.6.3.RELEASE)

**Implemented enhancements:**

- Delete existent entry point or driven adapter [\#63](https://github.com/bancolombia/scaffold-clean-architecture/issues/63)
- Update reactive-commons version [\#56](https://github.com/bancolombia/scaffold-clean-architecture/issues/56)

**Merged pull requests:**

- Update README.md [\#72](https://github.com/bancolombia/scaffold-clean-architecture/pull/72) ([juancardona90](https://github.com/juancardona90))
- Feature/versions [\#71](https://github.com/bancolombia/scaffold-clean-architecture/pull/71) ([juancgalvis](https://github.com/juancgalvis))
- Feature/cobertura [\#69](https://github.com/bancolombia/scaffold-clean-architecture/pull/69) ([juancgalvis](https://github.com/juancgalvis))

## [v1.6.2.RELEASE](https://github.com/bancolombia/scaffold-clean-architecture/tree/v1.6.2.RELEASE) (2020-06-19)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v1.6.1.RELEASE...v1.6.2.RELEASE)

**Implemented enhancements:**

- Decouple secrets manager library usage from JPA driven adapter [\#64](https://github.com/bancolombia/scaffold-clean-architecture/issues/64)
- Task that allows delete existing subproject [\#68](https://github.com/bancolombia/scaffold-clean-architecture/pull/68) ([juancgalvis](https://github.com/juancgalvis))

**Merged pull requests:**

- Update README.md [\#67](https://github.com/bancolombia/scaffold-clean-architecture/pull/67) ([santitigaga](https://github.com/santitigaga))

## [v1.6.1.RELEASE](https://github.com/bancolombia/scaffold-clean-architecture/tree/v1.6.1.RELEASE) (2020-06-17)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v1.6.0.RELEASE...v1.6.1.RELEASE)

**Implemented enhancements:**

- Extract modules as mustache templates [\#62](https://github.com/bancolombia/scaffold-clean-architecture/issues/62)
- Application build.gradle is getting wrong [\#58](https://github.com/bancolombia/scaffold-clean-architecture/issues/58)
- Generate generic entry point [\#31](https://github.com/bancolombia/scaffold-clean-architecture/issues/31)
- Generate generic driven adapter [\#19](https://github.com/bancolombia/scaffold-clean-architecture/issues/19)

**Fixed bugs:**

- Reactive commons domain model interface mismatch [\#57](https://github.com/bancolombia/scaffold-clean-architecture/issues/57)

**Merged pull requests:**

- Decouple secrets manager library usage [\#66](https://github.com/bancolombia/scaffold-clean-architecture/pull/66) ([juancgalvis](https://github.com/juancgalvis))

## [v1.6.0.RELEASE](https://github.com/bancolombia/scaffold-clean-architecture/tree/v1.6.0.RELEASE) (2020-06-13)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v1.5.5.RELEASE...v1.6.0.RELEASE)

**Implemented enhancements:**

- Update gradle wrapper version  [\#55](https://github.com/bancolombia/scaffold-clean-architecture/issues/55)

**Fixed bugs:**

- Error when execute any tasks in Gradle  6.3 [\#53](https://github.com/bancolombia/scaffold-clean-architecture/issues/53)

**Merged pull requests:**

- Feature/mustache [\#65](https://github.com/bancolombia/scaffold-clean-architecture/pull/65) ([juancgalvis](https://github.com/juancgalvis))

## [v1.5.5.RELEASE](https://github.com/bancolombia/scaffold-clean-architecture/tree/v1.5.5.RELEASE) (2020-06-04)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v1.5.4.RELEASE...v1.5.5.RELEASE)

**Fixed bugs:**

- Change of cobertura plugin for jacoco plugin [\#59](https://github.com/bancolombia/scaffold-clean-architecture/pull/59) ([juancgalvis](https://github.com/juancgalvis))

## [v1.5.4.RELEASE](https://github.com/bancolombia/scaffold-clean-architecture/tree/v1.5.4.RELEASE) (2020-05-01)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/v1.5.2.RELEASE...v1.5.4.RELEASE)

**Implemented enhancements:**

- New task to generate pipeline for Azure DevOps [\#47](https://github.com/bancolombia/scaffold-clean-architecture/issues/47)
- Change secrets manager implementation [\#44](https://github.com/bancolombia/scaffold-clean-architecture/issues/44)
- Add net.saliman plugin [\#43](https://github.com/bancolombia/scaffold-clean-architecture/issues/43)
- Add Jacoco report unification [\#35](https://github.com/bancolombia/scaffold-clean-architecture/issues/35)
- Integrate with Sonar Scanner [\#33](https://github.com/bancolombia/scaffold-clean-architecture/issues/33)
- Feature/azure pipeline [\#49](https://github.com/bancolombia/scaffold-clean-architecture/pull/49) ([juanes1a](https://github.com/juanes1a))
- Removing jacoco pluging and adding cobertura plugin [\#46](https://github.com/bancolombia/scaffold-clean-architecture/pull/46) ([juanes1a](https://github.com/juanes1a))
- Feature/change secrets impl [\#45](https://github.com/bancolombia/scaffold-clean-architecture/pull/45) ([juanes1a](https://github.com/juanes1a))

**Fixed bugs:**

- Generate Driver Adapter JPA Repository [\#38](https://github.com/bancolombia/scaffold-clean-architecture/issues/38)
- fix path on unit test and removing properties from build.gradle [\#48](https://github.com/bancolombia/scaffold-clean-architecture/pull/48) ([juanes1a](https://github.com/juanes1a))
- Update Dependence helper-jpa [\#40](https://github.com/bancolombia/scaffold-clean-architecture/pull/40) ([Gaviria9601](https://github.com/Gaviria9601))

**Closed issues:**

- Structure error on Application.yaml [\#23](https://github.com/bancolombia/scaffold-clean-architecture/issues/23)

**Merged pull requests:**

- Updated com.gradle.plugin-publish critical vulnerability [\#52](https://github.com/bancolombia/scaffold-clean-architecture/pull/52) ([santitigaga](https://github.com/santitigaga))
- Fix task Run sonarqube [\#51](https://github.com/bancolombia/scaffold-clean-architecture/pull/51) ([santitigaga](https://github.com/santitigaga))
- New release [\#50](https://github.com/bancolombia/scaffold-clean-architecture/pull/50) ([santitigaga](https://github.com/santitigaga))
- Update gradle.yml [\#42](https://github.com/bancolombia/scaffold-clean-architecture/pull/42) ([santitigaga](https://github.com/santitigaga))
- add stacktrace github action [\#41](https://github.com/bancolombia/scaffold-clean-architecture/pull/41) ([santitigaga](https://github.com/santitigaga))
- Update gradle.yml [\#37](https://github.com/bancolombia/scaffold-clean-architecture/pull/37) ([santitigaga](https://github.com/santitigaga))
- Update README.md [\#36](https://github.com/bancolombia/scaffold-clean-architecture/pull/36) ([santitigaga](https://github.com/santitigaga))
- Feature/sonar cloud [\#34](https://github.com/bancolombia/scaffold-clean-architecture/pull/34) ([santitigaga](https://github.com/santitigaga))

## [v1.5.2.RELEASE](https://github.com/bancolombia/scaffold-clean-architecture/tree/v1.5.2.RELEASE) (2020-02-12)

[Full Changelog](https://github.com/bancolombia/scaffold-clean-architecture/compare/d0ac5c05e70ad612008b7820f924624633675025...v1.5.2.RELEASE)

**Implemented enhancements:**

- Task to generate entry points [\#5](https://github.com/bancolombia/scaffold-clean-architecture/issues/5)
- Task to generate driven adapters [\#4](https://github.com/bancolombia/scaffold-clean-architecture/issues/4)
- Task to generate models [\#3](https://github.com/bancolombia/scaffold-clean-architecture/issues/3)
- Task to generate usecase [\#2](https://github.com/bancolombia/scaffold-clean-architecture/issues/2)
- Feature/validate task [\#14](https://github.com/bancolombia/scaffold-clean-architecture/pull/14) ([santitigaga](https://github.com/santitigaga))

**Fixed bugs:**

- Feature/fix [\#16](https://github.com/bancolombia/scaffold-clean-architecture/pull/16) ([santitigaga](https://github.com/santitigaga))

**Closed issues:**

- Error on package name at MainApplication class [\#22](https://github.com/bancolombia/scaffold-clean-architecture/issues/22)
- JPA Repository has no reference for JPA Repository Adapter [\#21](https://github.com/bancolombia/scaffold-clean-architecture/issues/21)
- Include the "UseCase" Word [\#20](https://github.com/bancolombia/scaffold-clean-architecture/issues/20)
- Unit Test [\#15](https://github.com/bancolombia/scaffold-clean-architecture/issues/15)
- Complete Task cleanArchitecture [\#6](https://github.com/bancolombia/scaffold-clean-architecture/issues/6)
- Generate Functional Test [\#1](https://github.com/bancolombia/scaffold-clean-architecture/issues/1)

**Merged pull requests:**

- Feature/pipelines CI CD [\#30](https://github.com/bancolombia/scaffold-clean-architecture/pull/30) ([dericop](https://github.com/dericop))
- Feature/action [\#29](https://github.com/bancolombia/scaffold-clean-architecture/pull/29) ([santitigaga](https://github.com/santitigaga))
- Updated use case, fix JPA Repository [\#28](https://github.com/bancolombia/scaffold-clean-architecture/pull/28) ([santitigaga](https://github.com/santitigaga))
- Fix gramatical error, and refactor constants [\#27](https://github.com/bancolombia/scaffold-clean-architecture/pull/27) ([santitigaga](https://github.com/santitigaga))
- Fix pipeline travis [\#25](https://github.com/bancolombia/scaffold-clean-architecture/pull/25) ([santitigaga](https://github.com/santitigaga))
- Feature/issues [\#24](https://github.com/bancolombia/scaffold-clean-architecture/pull/24) ([santitigaga](https://github.com/santitigaga))
- Feature/issues [\#18](https://github.com/bancolombia/scaffold-clean-architecture/pull/18) ([santitigaga](https://github.com/santitigaga))
- Feature/issues [\#17](https://github.com/bancolombia/scaffold-clean-architecture/pull/17) ([santitigaga](https://github.com/santitigaga))
- coverage [\#13](https://github.com/bancolombia/scaffold-clean-architecture/pull/13) ([santitigaga](https://github.com/santitigaga))
- version [\#12](https://github.com/bancolombia/scaffold-clean-architecture/pull/12) ([santitigaga](https://github.com/santitigaga))
- Feature/validate task [\#11](https://github.com/bancolombia/scaffold-clean-architecture/pull/11) ([santitigaga](https://github.com/santitigaga))
- Feature/generate model [\#9](https://github.com/bancolombia/scaffold-clean-architecture/pull/9) ([santitigaga](https://github.com/santitigaga))
- Corrections on grammar has been made [\#8](https://github.com/bancolombia/scaffold-clean-architecture/pull/8) ([juanes1a](https://github.com/juanes1a))
- se agregan más excepciones en el archivo gitignore [\#7](https://github.com/bancolombia/scaffold-clean-architecture/pull/7) ([juanes1a](https://github.com/juanes1a))



