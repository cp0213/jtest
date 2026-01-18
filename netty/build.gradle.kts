plugins {
    java
}

dependencies {
    testImplementation(libs.junit.jupiter.engine)
    testImplementation(libs.awaitility)
    compileOnly(libs.lombok)
    annotationProcessor(libs.lombok)
    implementation(libs.log4j.slf4j2.impl)
    implementation(libs.netty.all)
}