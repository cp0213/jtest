plugins {
    java
}

dependencies {
    implementation(libs.junit.jupiter.engine)
    implementation(libs.jackson.databind)
    implementation(libs.logback.classic)
    compileOnly(libs.lombok)
    annotationProcessor(libs.lombok)
    
    // Testing dependencies
    testImplementation(libs.spring.boot.starter.test)
    testImplementation(libs.lombok)
    testAnnotationProcessor(libs.lombok)
}