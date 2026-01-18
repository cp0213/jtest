plugins {
    java
}

dependencies {
    add("implementation", libs.servicecomb.solution.basic)
    add("implementation", libs.servicecomb.registry.zero.config)
    add("testImplementation", libs.junit.jupiter.engine)
    add("testImplementation", libs.awaitility)
    add("implementation", libs.log4j.slf4j.impl)
}