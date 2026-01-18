plugins {
    java
}

dependencies {
    add("compileOnly", libs.lombok)
    add("annotationProcessor", libs.lombok)
    add("testImplementation", libs.junit.jupiter)
    add("implementation", libs.jakarta.validation.api)
    add("implementation", libs.hibernate.validator)
    add("implementation", libs.jakarta.el)
    add("implementation", libs.glassfish.expressly)
}