plugins {
    java
}

dependencies {
    add("compileOnly", libs.lombok)
    add("annotationProcessor", libs.lombok)
    add("testImplementation", "org.junit.jupiter:junit-jupiter-engine")
}