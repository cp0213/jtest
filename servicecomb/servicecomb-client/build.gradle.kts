plugins {
    java
}

dependencies {
    implementation(libs.lombok)
    compileOnly(libs.lombok)
    annotationProcessor(libs.lombok)
    implementation(libs.slf4j.api)
    implementation(libs.jackson.core)
    implementation(libs.jackson.databind)
    implementation(libs.spring.boot.starter)
    implementation(libs.spring.context)
    implementation(libs.servicecomb.solution.basic)
    implementation(libs.servicecomb.registry.zero.config)
}