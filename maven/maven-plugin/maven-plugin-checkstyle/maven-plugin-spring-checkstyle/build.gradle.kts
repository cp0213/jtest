plugins {
    java
}

dependencies {
    add("implementation", libs.spring.boot.starter)
    add("testImplementation", libs.spring.boot.starter.test)
    add("compileOnly", libs.maven.checkstyle.plugin)
    add("compileOnly", libs.checkstyle)
    add("compileOnly", libs.spring.javaformat.checkstyle)
    add("compileOnly", libs.spring.javaformat.maven.plugin)
}