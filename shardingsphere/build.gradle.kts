// Exclude Spring Boot test dependencies to avoid version conflicts
configurations {
    testImplementation {
        exclude(group = "org.springframework.boot", module = "spring-boot-starter-test")
    }
}

dependencies {
    implementation(libs.lombok)
    compileOnly(libs.lombok)
    annotationProcessor(libs.lombok)
    testCompileOnly(libs.lombok)
    testAnnotationProcessor(libs.lombok)
    
    // Log4j SLF4J 2 Implementation  
    implementation(libs.log4j.slf4j2.impl)
    
    // Disruptor for async logging
    implementation(libs.disruptor)
    
    // ShardingSphere
    implementation(libs.shardingsphere)
    
    // Druid datasource
    implementation(libs.druid)
    
    // MySQL connector
    implementation(libs.mysql.connector.j)
    
    // Apache Commons Lang3
    implementation(libs.apache.commons.lang3)
    
    // Apache Commons IO
    implementation(libs.apache.commons.io)
    
     // JAXB API
    implementation(libs.jaxb.api)
    implementation(libs.jaxb.impl)

    // Testing dependencies
    testImplementation(libs.junit.jupiter)
    testImplementation(libs.awaitility)
    testImplementation(libs.h2.database)
    testImplementation(libs.mariadb4j)
    testImplementation(libs.mariadb.java.client)
    testRuntimeOnly(libs.junit.platform.launcher)
}

tasks.test {
    jvmArgs("--add-opens", "java.base/java.lang=ALL-UNNAMED")
}