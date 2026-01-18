plugins {
    java
}

dependencies {
    implementation(libs.apache.commons.pool2)
    compileOnly(libs.lombok)
    annotationProcessor(libs.lombok)
    implementation(libs.logback.classic)
    testImplementation(libs.junit.jupiter.engine)
}