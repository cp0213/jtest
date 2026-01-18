plugins {
    java
}

dependencies {
    add("implementation", libs.lombok)
    add("compileOnly", libs.lombok)
    add("annotationProcessor", libs.lombok)
    add("implementation", libs.slf4j.api)
    add("implementation", libs.reactor.core)
}