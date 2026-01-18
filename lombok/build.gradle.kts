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
    
    // Testing dependencies
    testImplementation(libs.junit.jupiter)
    testRuntimeOnly(libs.junit.platform.launcher)
    
    // Logback for logging
    implementation(libs.logback.classic)
    
    // Log4j to SLF4J bridge
    implementation(libs.log4j.to.slf4j)
}