// Exclude Spring Boot test dependencies to avoid version conflicts
configurations {
    testImplementation {
        exclude(group = "org.springframework.boot", module = "spring-boot-starter-test")
    }
}

dependencies {
    implementation(libs.lombok)
    compileOnly(libs.lombok)
    annotationProcessor(libs.lombok)
    testCompileOnly(libs.lombok)
    testAnnotationProcessor(libs.lombok)
    
    // Vert.x core and web
    implementation(libs.vertx.core)
    implementation(libs.vertx.web)
    
    // Log4j SLF4J 2 Implementation
    implementation(libs.log4j.slf4j2.impl)
    
    // Testing dependencies
    testImplementation(libs.junit.jupiter)
    testImplementation(libs.awaitility)
    testRuntimeOnly(libs.junit.platform.launcher)
}

// Configure annotation processors for Vert.x code generation
tasks.withType<JavaCompile>().configureEach {
    options.annotationProcessorPath = files(
        configurations.annotationProcessor.get().filter { 
            it.name.contains("vertx-codegen") || it.name.contains("vertx-service-proxy") 
        }
    )
    options.compilerArgs.clear()
    options.compilerArgs.addAll(listOf("-Xlint:all", "-Xlint:-processing"))
    // Remove -Werror for Vert.x due to third-party library warnings
}

dependencies {
    // Vert.x annotation processors
    annotationProcessor(libs.vertx.codegen) {
        artifact {
            classifier = "processor"
        }
    }
    annotationProcessor(libs.vertx.service.proxy)
}