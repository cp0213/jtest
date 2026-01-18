plugins {
    java
}

dependencies {
    testImplementation(libs.junit.jupiter.engine)
    compileOnly(libs.lombok)
    annotationProcessor(libs.lombok)
    implementation(libs.logback.classic)
}
