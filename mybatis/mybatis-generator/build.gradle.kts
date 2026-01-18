plugins {
    java
}

dependencies {
    add("implementation", libs.spring.boot.starter)
    add("testImplementation", libs.spring.boot.starter.test)
    add("implementation", libs.mysql.connector.j)
    add("implementation", libs.mybatis)
}