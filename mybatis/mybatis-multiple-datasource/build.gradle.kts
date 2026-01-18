plugins {
    java
}

dependencies {
    add("implementation", libs.spring.boot.starter)
    add("implementation", libs.mybatis.spring.boot.starter)
    add("implementation", libs.mysql.connector.j)
    add("testImplementation", libs.spring.boot.starter.test)
    add("testImplementation", libs.h2.database)
}