plugins {
    java
}

dependencies {
    add("implementation", libs.spring.boot.starter.log4j2)
    add("testImplementation", libs.junit4)
    add("implementation", libs.fastjson)
    add("compileOnly", libs.lombok)
    add("annotationProcessor", libs.lombok)
}