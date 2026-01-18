plugins {
    java
}

dependencies {
    add("implementation", libs.spring.boot.starter)
    add("testImplementation", libs.spring.boot.starter.test)
    add("compileOnly", libs.checkstyle)
}