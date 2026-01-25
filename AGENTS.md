# AGENTS.md

## Project Overview
JTest is a Java 21 multi-module project using Gradle (Kotlin DSL) for build management. This is a learning/testing repository with modules covering algorithms, Spring ecosystem, JDK features, and various libraries (Netty, Dubbo, gRPC, etc.).

## Build Commands

### All Modules
```bash
./gradlew build           # Build all modules
./gradlew test            # Run all tests
./gradlew clean           # Clean build artifacts
./gradlew assemble        # Build without tests
./gradlew check           # Run tests + code quality checks
```

### Specific Module
```bash
./gradlew :module-name:build
./gradlew :module-name:test
./gradlew :module-name:clean
```

### Running a Single Test
```bash
# Run specific test class
./gradlew :module-name:test --tests TestClassName

# Run specific test method
./gradlew :module-name:test --tests TestClassName.testMethodName

# Run all tests matching pattern
./gradlew :module-name:test --tests "*Tests"
```

### Spring Boot Applications
```bash
./gradlew :module:submodule:bootRun
```

### MyBatis Generator (when applicable)
```bash
./gradlew :mybatis:mybatis-generator:mybatisGenerate
```

## Code Style Guidelines

### Formatting
- **Indentation**: 4 spaces (tabs prohibited)
- **Max line length**: 120 characters
- **Encoding**: UTF-8
- **Line ending**: LF
- **File ending**: Final newline required, trailing whitespace trimmed

### Imports
- No unused imports
- One top-level class per file
- Outer type filename must match class name

### Naming Conventions
- **Packages**: `^[a-z]+(\.[a-z][a-z0-9]*)*$` - lowercase, dot-separated
- **Classes/Interfaces**: PascalCase (e.g., `MyClass`, `UserService`)
- **Methods**: camelCase, can include underscores (e.g., `myMethod`, `do_something`)
- **Fields/Variables**: camelCase, lowercase first letter (e.g., `myField`, `userName`)
- **Parameters**: camelCase, lowercase first letter
- **Constants**: UPPER_SNAKE_CASE
- **Generic types**: PascalCase ending with single T (e.g., `T`, `EK`, `VType`)

### Code Structure
- Use braces for all control flow statements (`if`, `else`, `for`, `while`)
- Opening braces on same line for control flow, new line for class/method definitions
- Default case required in all switch statements
- Fall-through in switch must be commented
- Empty catch blocks only allowed if variable named "expected"
- Private constructors for utility classes

### Lombok
- **Logging**: Use `@Slf4j` annotation for logger injection
- **Data classes**: Use `@Data` for POJOs with getters/setters
- **Builders**: Use `@Builder` for immutable objects
- **Other**: Common annotations: `@Getter`, `@Setter`, `@ToString`, `@EqualsAndHashCode`, `@AllArgsConstructor`, `@NoArgsConstructor`

### Javadoc
- Required for all public methods and classes
- Tag order: `@param`, `@return`, `@throws`, `@deprecated`
- Summary Javadoc should not start with "This method returns"
- Public classes/interfaces require Javadoc

### Error Handling
- Prefer unchecked exceptions for runtime problems
- Checked exceptions must be declared in throws clause
- Never suppress exceptions in catch blocks
- Use specific exception types over generic Exception

### Testing with JUnit 5
- Use `@Test` annotation from `org.junit.jupiter.api.Test`
- Use `Assertions` class for assertions (JUnit Jupiter)
- For async tests, use `Awaitility` library
- Test class suffix: `*Test` or `*Tests`

## Dependency Management
All dependency versions are centrally managed in `gradle/libs.versions.toml`. When adding dependencies:
1. Check if library already exists in libs.versions.toml
2. Add new version/library to the toml file if needed
3. Reference using type-safe accessors in module build.gradle.kts: `libs.bom-name.artifact-name`

## Module Creation
1. Add module to `settings.gradle.kts` with `include("module-name")`
2. Create module directory structure
3. Create `build.gradle.kts` with standard plugins:
   ```kotlin
   plugins {
       java
   }
   dependencies {
       // Add dependencies using libs accessors
   }
   ```

## Linting
Checkstyle is configured in `build-tools/checkstyle/` but commented out at project root. To enable, uncomment `apply(plugin = "checkstyle")` in root `build.gradle.kts`.

## Compiler Options
- Warnings enabled: `-Xlint:all` (except processing)
- `-Werror` disabled during migration
- Encoding UTF-8
- Java toolchain: 21
