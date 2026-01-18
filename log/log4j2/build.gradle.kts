plugins {
    java
}

dependencies {
    implementation(libs.log4j.slf4j2.impl)
    implementation(libs.disruptor)
    testImplementation(libs.junit.jupiter.engine)
    implementation(libs.findbugs.annotations)
}