# JTest

JTest - Java Technology Experiments and Testing

[![GitHub Workflow Status (branch)](https://img.shields.io/github/actions/workflow/status/leleact/jtest/test.yml?style=for-the-badge)](https://github.com/leleact/jtest)

## Build System

This project uses **Gradle** as the primary build system. The project has been migrated from Maven to Gradle to improve build performance and modernize the build process.

### Prerequisites

- Java 21 or later
- Gradle 8.0 or later (gradle wrapper is included)

## Quick Start

### Build the entire project
```bash
./gradlew build
```

### Run tests
```bash
./gradlew test
```

### Build specific module
```bash
./gradlew :module-name:build
```

### Build Spring Boot application
```bash
./gradlew :spring:spring-boot:spring-boot-web:bootRun
```

## Module Structure

This is a multi-module project organized into the following main categories:

- **ai** - Spring AI integration examples
- **algorithm** - Data structures and algorithms implementations
- **apache** - Apache Commons library examples
- **build-example** - Various build configuration examples
- **crypto** - Cryptography and security examples
- **dubbo** - Apache Dubbo RPC framework examples
- **grpc** - gRPC communication examples
- **jdk** - Java JDK feature demonstrations
- **log** - Logging framework examples (Log4j2, Logback)
- **netty** - Netty networking framework examples
- **reactive** - Reactive programming examples
- **serialize** - Serialization frameworks comparison
- **servicecomb** - Apache ServiceComb examples
- **spring** - Spring framework and ecosystem examples
- **swagger** - API documentation examples
- **validator** - Custom validation implementations
- **vertx** - Eclipse Vert.x reactive toolkit examples

## Common Gradle Tasks

### Build Commands
- `./gradlew build` - Build all modules
- `./gradlew assemble` - Build without running tests
- `./gradlew clean` - Clean build artifacts

### Testing Commands
- `./gradlew test` - Run all tests
- `./gradlew :module-name:test` - Run tests for specific module
- `./gradlew check` - Run tests and code quality checks

### Application Commands
- `./gradlew :spring:spring-boot:spring-boot-web:bootRun` - Run Spring Boot app
- `./gradlew :module-name:jar` - Build JAR for specific module

### Publishing Commands
- `./gradlew publishToMavenLocal` - Publish to local Maven repository

## IDE Integration

### IntelliJ IDEA
1. Open the project root directory
2. IntelliJ IDEA will automatically detect the Gradle project
3. Wait for Gradle synchronization to complete

### Eclipse
1. Run `./gradlew eclipse` to generate Eclipse project files
2. Import the project into Eclipse

## Configuration

### Dependency Management
All dependency versions are centrally managed in the root `build.gradle.kts` using Gradle's `resolutionStrategy`.

### Java Toolchain
The project is configured to use Java 21. Gradle will automatically download and use the required Java version if not available.

### Source JARs
Source JARs are automatically generated for all modules using `java.withSourcesJar()`.

## Migration from Maven

This project was migrated from Maven to Gradle. Key changes:

| Maven | Gradle |
|--------|--------|
| `mvn clean install` | `./gradlew clean build` |
| `mvn test` | `./gradlew test` |
| `mvn spring-boot:run` | `./gradlew bootRun` |
| `pom.xml` | `build.gradle.kts` |
| `mvn dependency:tree` | `./gradlew dependencies` |

## Development

### Adding Dependencies
Dependencies should be added to individual module `build.gradle.kts` files. Versions are managed centrally in the root build file.

### Creating New Modules
1. Add the module to `settings.gradle.kts`
2. Create the module directory with a `build.gradle.kts` file
3. Apply the standard plugins: `java`, `java-library`

### MyBatis Generator
For modules with MyBatis generation:
```bash
./gradlew :mybatis:mybatis-generator:mybatisGenerate
```