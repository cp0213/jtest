plugins {
    java
}

dependencies {
    add("testImplementation", libs.junit.jupiter.engine)
    add("implementation", libs.log4j.slf4j.impl)
    add("implementation", libs.jcl.over.slf4j)
    add("implementation", libs.httpclient)
    add("implementation", libs.httpmime)
    add("compileOnly", libs.lombok)
    add("annotationProcessor", libs.lombok)
}