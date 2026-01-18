plugins {
    java
}

dependencies {
    implementation(project(":netty:netty-common"))
    implementation(libs.lombok)
    compileOnly(libs.lombok)
    annotationProcessor(libs.lombok)
    implementation(libs.slf4j.api)
    implementation(libs.netty.all)
}