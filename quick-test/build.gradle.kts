plugins {
    java
}

dependencies {
    // 测试依赖使用默认的spring-boot-starter-test，包含junit
    // 根据需要添加额外的测试依赖
    testImplementation(libs.junit.jupiter.engine)
    testRuntimeOnly(libs.junit.platform.launcher)
    // testruntimeonly(libs.lau)
    // SLF4J API for @Slf4j annotation
    testImplementation(libs.slf4j.api)
    
    // Lombok使用默认配置，已在root中定义
    testCompileOnly(libs.lombok)
    testAnnotationProcessor(libs.lombok)
    
    // 业务依赖
    implementation(libs.logback.classic)
    implementation(libs.spring.beans)
    implementation(libs.spring.context)
}