plugins {
    java
}

dependencies {
    testImplementation(libs.junit.jupiter)
    implementation(libs.log4j.slf4j.impl)
    implementation(libs.jcl.over.slf4j)
    compileOnly(libs.lombok)
    annotationProcessor(libs.lombok)
    implementation(libs.apache.commons.lang3)
}