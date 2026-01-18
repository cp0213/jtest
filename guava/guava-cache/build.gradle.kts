plugins {
    java
}

dependencies {
    implementation(libs.guava)
    implementation(libs.jsr305)
    implementation(libs.log4j.slf4j2.impl)
    compileOnly(libs.lombok)
    annotationProcessor(libs.lombok)
    testImplementation(libs.junit.jupiter.engine)
}