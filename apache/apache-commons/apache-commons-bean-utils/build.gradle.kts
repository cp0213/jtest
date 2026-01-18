plugins {
    java
}

dependencies {
    testImplementation(libs.junit.jupiter)
    implementation(libs.apache.commons.beanutils)
    implementation(libs.log4j.slf4j.impl)
    implementation(libs.jcl.over.slf4j)
    compileOnly(libs.lombok)
    annotationProcessor(libs.lombok)
}