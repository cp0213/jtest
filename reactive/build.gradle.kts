plugins {
    java
}

dependencies {
    add("testImplementation", libs.junit.jupiter.engine)
    add("compileOnly", libs.lombok)
    add("annotationProcessor", libs.lombok)
    add("implementation", libs.logback.classic)
}