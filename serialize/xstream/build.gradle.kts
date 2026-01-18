plugins {
    java
}

dependencies {
    add("implementation", libs.xstream)
    add("implementation", libs.log4j.slf4j.impl)
    add("compileOnly", libs.lombok)
    add("annotationProcessor", libs.lombok)
    add("testImplementation", libs.junit.jupiter.engine)
}