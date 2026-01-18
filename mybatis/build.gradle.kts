plugins {
    java
}

dependencies {
    add("testImplementation", libs.spring.test)
    add("testImplementation", libs.junit.jupiter.engine)
    add("implementation", libs.logback.classic)
    add("testImplementation", libs.awaitility)
    add("compileOnly", libs.lombok)
    add("annotationProcessor", libs.lombok)
    add("implementation", libs.mybatis.spring.boot.starter)
}