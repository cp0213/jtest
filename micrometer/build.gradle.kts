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
    
    // Micrometer core
    implementation(libs.micrometer.core)
    
// Log4j SLF4J 2 Implementation  
implementation(libs.log4j.slf4j2.impl)
    
    // Disruptor for async logging
    implementation(libs.disruptor)
    
    // Testing dependencies
    testImplementation(libs.junit.jupiter)
    testImplementation(libs.awaitility)
    testRuntimeOnly(libs.junit.platform.launcher)
}