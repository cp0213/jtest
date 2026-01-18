plugins {
    java
}

dependencies {
    add("implementation", libs.lombok)
    add("compileOnly", libs.lombok)
    add("annotationProcessor", libs.lombok)
    add("implementation", libs.slf4j.api)
    add("implementation", libs.mybatis.spring)
    add("implementation", libs.mybatis)
    add("implementation", libs.druid)
    add("implementation", libs.mysql.connector.j)
    add("implementation", libs.jackson.core)
    add("implementation", libs.jackson.databind)
    add("implementation", libs.spring.context)
    add("implementation", libs.spring.jdbc)
    add("implementation", libs.spring.aspects)
    add("testImplementation", libs.h2.database)
}