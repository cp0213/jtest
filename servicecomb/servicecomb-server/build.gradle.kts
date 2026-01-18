plugins {
    java
}

dependencies {
    add("implementation", libs.lombok)
    add("compileOnly", libs.lombok)
    add("annotationProcessor", libs.lombok)
    add("implementation", libs.slf4j.api)
    add("implementation", libs.jackson.core)
    add("implementation", libs.jackson.databind)
    add("implementation", libs.spring.boot.starter)
    add("implementation", libs.spring.context)
    add("implementation", libs.servicecomb.solution.basic)
    add("implementation", libs.servicecomb.registry.zero.config)
}