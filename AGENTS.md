# AGENTS.md

## Overview

`jtest` (`com.github.leleact.jtest:jtest:1.0-SNAPSHOT`) is a multi-module Maven Java 21 repository containing focused experiments and tests for the JDK and JVM ecosystem libraries. Most modules hold JUnit 5 tests under `src/test/java`.

## Environment & Versions

- **JDK**: 21 (`maven.compiler.release` / `source` / `target` = `21`, Temurin 21 in CI)
- **Build tool**: Apache Maven
- **Default branch**: `main`
- **Root-managed versions** (`pom.xml`):
  - Spring Boot `3.5.6`, Spring Cloud `2025.0.0`, Spring Statemachine `4.0.1`
  - Log4j `2.25.1`, Disruptor `4.0.0`
  - MyBatis `3.5.19`, MyBatis Spring / Spring Boot Starter `3.0.5`, MySQL Connector/J `9.2.0`, Druid `1.2.27`, ShardingSphere `5.5.2`
  - Dubbo `3.3.5`, ZooKeeper `3.9.3`
  - Guava `33.4.0-jre`, MapStruct `1.6.3`, Javassist `3.30.2-GA`, Vert.x `4.5.22`, Bouncy Castle `1.80`, Checkstyle `10.12.0`
  - gRPC protobuf `4.33.0` (`grpc/pom.xml`), ServiceComb Java Chassis `2.8.15` (`servicecomb/pom.xml`)

## Build, Test & Check Commands

- **Full CI build & test** (`.github/workflows/test.yml`):
  ```bash
  mvn -B -U package --file pom.xml
  ```
- **Test a single module** (include `-am` so reactor dependencies such as `build-tools` are available):
  ```bash
  mvn -pl <module-path> -am test
  # Example:
  mvn -pl jdk/jdk-map -am test
  ```
- **Run a single test class or method**:
  ```bash
  mvn -pl jdk/jdk-map -am -Dtest=HashMapTests test
  mvn -pl jdk/jdk-map -am -Dtest=HashMapTests#nullKeyTest test
  ```
- **Compile only** (no tests):
  ```bash
  mvn -pl <module-path> -am test-compile
  ```
- **Checkstyle**:
  - Configured in root `pom.xml` `<pluginManagement>` using `build-tools` (`checkstyle/checkstyle.xml`, `checkstyle/suppressions.xml`, `checkstyle/checkstyle-checker.properties`), bound to the `validate` phase with `failOnViolation=true` and `failsOnError=true`.
  - Enabled in modules that declare `maven-checkstyle-plugin` in `<build><plugins>` (currently `quick-test` and `maven/maven-plugin/maven-plugin-checkstyle/*`).
  - Note: `quick-test/pom.xml` overrides `puppycrawl-tools-checkstyle.version` to `8.30`.
  - To skip checkstyle temporarily (only when appropriate): `-Ddisable.checks=true`.
  - When changing `build-tools`, install or build it with `-am` before running checkstyle in other modules.

## Compiler Strictness

- Root `pom.xml` configures `maven-compiler-plugin` with:
  - `showWarnings=true`, `showDeprecation=true`, `failOnWarning=true`
  - `-Xlint:all` and `-Xlint:-processing`
- Treat warnings as errors in new code. Some existing modules explicitly override `<failOnWarning>false</failOnWarning>` (including `apache`, `dubbo`, `servicecomb`, `serialize/xstream`, `jdk/jdk-format`, `jdk/jdk-type`, `jdk/jdk-finally`, and `jdk/jdk-zip`).

## Repository Structure

29 top-level modules declared in root `pom.xml`:

- **Core Java & fundamentals**: `jdk` (36 topic submodules), `algorithm`, `design-pattern`, `crypto`, `ddd-template`, `quick-test`
- **Frameworks & RPC**: `spring` (`spring-boot`, `spring-cloud`, `spring-framework`, `spring-statemachine`), `dubbo`, `grpc` (`protobuf-maven-plugin`), `servicecomb`, `netty`, `vertx`, `reactive` (`reactor`, `rx-java`)
- **Data & persistence**: `mybatis` (`mybatis-generator`, `mybatis-multiple-datasource`, `mybatis-page-helper`, `mybatis-spring`), `shardingsphere`
- **Utilities, tooling & testing**: `apache` (`apache-commons`, `apache-http-client`), `guava`, `javassist`, `log` (`log4j2`, `logback`), `lombok`, `mapstruct`, `micrometer`, `mockito`, `serialize` (`fastjson`, `jackson`, `xstream`), `swagger`, `validator`, `maven` (`maven-plugin`), `build-example`, `build-tools`

## Code Style & Conventions

- **Formatting** (`.editorconfig`):
  - UTF-8, LF line endings, final newline required.
  - `*.java`, `*.sql`, `*.properties`: 4-space indentation, trim trailing whitespace, `max_line_length = 120`.
  - `*.xml`: 2-space indentation.
  - `*.md`: preserve trailing whitespace.
- **Checkstyle** (`build-tools/src/main/resources/checkstyle/checkstyle.xml` and `suppressions.xml`):
  - No tabs, no unused imports, one top-level class per file, braces required (`NeedBraces`).
  - 4-space indentation (`basicOffset`, `caseIndent`, `throwsIndent`, `lineWrappingIndentation`, `arrayInitIndent`).
  - Line wrapping: operators, dots (`.`), and method references (`::`) wrap at the start of the new line; commas, ellipsis, and array declarators wrap at EOL.
  - Javadoc is required on public types/methods in `src/main/java` (suppressed in `src/test/java` and `*Tests.java`). Allowed un-documented annotations include `@Override`, `@Test`, `@Bean`, `@PreDestroy`, `@RabbitListener`.
- **Import order** (`.vscode/settings.json`): non-JDK/third-party, `javax`, `java`, static imports (`#`).
- **Packages & tests**:
  - Package root: `com.github.leleact.jtest.<module>...`
  - JUnit 5 (`org.junit.jupiter.api.Test`, `Assertions`); test classes typically use the `*Tests.java` suffix.
  - Surefire runs with `-Dfile.encoding=UTF-8`.
- **MyBatis Generator**: `mybatis-generator-maven-plugin` is configured in root `<pluginManagement>` with `<phase>none</phase>` and reads `config/generatorConfig.xml` (run explicitly when needed).
- **Commits**: Conventional Commits style (`feat(scope): ...`, `fix(scope): ...`, `test(scope): ...`, `chore(scope): ...`).
