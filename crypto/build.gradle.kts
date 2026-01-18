plugins {
    java
}

dependencies {
    add("testImplementation", libs.junit.jupiter.engine)
    add("testImplementation", libs.awaitility)
    add("compileOnly", libs.lombok)
    add("annotationProcessor", libs.lombok)
    add("implementation", libs.logback.classic)
    add("implementation", libs.bouncycastle)
}