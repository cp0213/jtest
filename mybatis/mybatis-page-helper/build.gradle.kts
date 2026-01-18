plugins {
    java
}

dependencies {
    add("implementation", libs.lombok)
    add("compileOnly", libs.lombok)
    add("annotationProcessor", libs.lombok)
    add("implementation", libs.spring.boot.starter.test)
    add("implementation", libs.h2.database)
    add("implementation", libs.pagehelper.spring.boot.starter)
}