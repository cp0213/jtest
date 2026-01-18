plugins {
    java
}

dependencies {
    implementation(libs.lombok)
    compileOnly(libs.lombok)
    annotationProcessor(libs.lombok)
    implementation(libs.netty.all)
    implementation(libs.slf4j.api)
}