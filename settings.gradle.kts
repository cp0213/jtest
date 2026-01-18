rootProject.name = "jtest"

enableFeaturePreview("TYPESAFE_PROJECT_ACCESSORS")

// Include all modules
include("algorithm")
include("algorithm:algorithm-common")
include("algorithm:algorithm-common:algorithm-tree")
include("algorithm:algorithm-leetcode")
include("algorithm:algorithm-leetcode:leetcode-array")
include("algorithm:algorithm-leetcode:leetcode-binary")
include("algorithm:algorithm-leetcode:leetcode-dp")
include("algorithm:algorithm-leetcode:leetcode-graph")
include("algorithm:algorithm-leetcode:leetcode-hashtable")
include("algorithm:algorithm-leetcode:leetcode-list")
include("algorithm:algorithm-leetcode:leetcode-sort")
include("algorithm:algorithm-leetcode:leetcode-string")
include("algorithm:algorithm-leetcode:leetcode-tree")

include("apache")
include("apache:apache-commons")
include("apache:apache-commons:apache-commons-lang3")
include("apache:apache-commons:apache-commons-pool")
include("apache:apache-http-client")
include("apache:apache-http-client:apache-http-client-legacy-version")
include("apache:apache-http-client:apache-http-client-load-balance-impl")
include("apache:apache-http-client:apache-http-client-examples")

include("build-example")
include("build-example:build-jar")
include("build-example:build-jar:build-one-jar")
include("build-example:build-jar:build-out-jar")
include("build-example:build-jar:build-shade-jar")
include("build-example:build-jar:build-spring-boot-jar")

include("build-tools")

include("crypto")
include("crypto:national-security-algorithm")

include("ddd-template")

include("design-pattern")

include("dubbo")
include("dubbo:dubbo-api")
include("dubbo:dubbo-compatibility")
include("dubbo:dubbo-compatibility:dubbo-compatibility-api")
include("dubbo:dubbo-compatibility:dubbo-compatibility-consumer")
include("dubbo:dubbo-compatibility:dubbo-compatibility-provider")
include("dubbo:dubbo-consumer")
include("dubbo:dubbo-generic")
include("dubbo:dubbo-multiple-interface")
include("dubbo:dubbo-provider")
include("dubbo:dubbo-reference")
include("dubbo:dubbo-starter")

include("guava")

include("javassist")

include("jdk")
include("jdk:jdk-base64")
include("jdk:jdk-classloader")
include("jdk:jdk-condition")
include("jdk:jdk-date")
include("jdk:jdk-exception")
include("jdk:jdk-final")
include("jdk:jdk-finally")
include("jdk:jdk-resource")
include("jdk:jdk-runtime")
include("jdk:jdk-type")
include("jdk:jdk-uuid")
include("jdk:jdk-zip")

include("log")
include("log:log4j2")
include("log:log4j2:log4j2-async")
include("log:log4j2:log4j2-auto-delete")
include("log:log4j2:log4j2-performance")
include("log:log4j2:log4j2-template")
include("log:log4j2:log4j2-test")
include("log:logback")
include("log:logback:logback-delete")
include("log:logback:logback-logger")
include("log:logback:logback-template")

include("lombok")

include("mapstruct")

include("maven")
include("maven:maven-plugin")
include("maven:maven-plugin:maven-plugin-checkstyle")
include("maven:maven-plugin:maven-plugin-checkstyle:maven-plugin-common-checkstyle")
include("maven:maven-plugin:maven-plugin-checkstyle:maven-plugin-google-checkstyle")
include("maven:maven-plugin:maven-plugin-checkstyle:maven-plugin-spring-checkstyle")
include("maven:maven-plugin:maven-plugin-surefire")
include("maven:maven-plugin:maven-plugin-surefire-jupiter")

include("micrometer")

include("mockito")

include("mybatis")
include("mybatis:mybatis-generator")
include("mybatis:mybatis-multiple-datasource")
include("mybatis:mybatis-page-helper")
include("mybatis:mybatis-spring")

include("netty")
include("netty:netty-client")
include("netty:netty-common")
include("netty:netty-server")

include("quick-test")

include("reactive")
include("reactive:reactor")
include("reactive:rx-java")

include("serialize")
include("serialize:fastjson")
include("serialize:jackson")
include("serialize:xstream")

include("servicecomb")
include("servicecomb:servicecomb-client")
include("servicecomb:servicecomb-server")

include("shardingsphere")

// Spring modules - commented out as they don't exist in this project yet
//include("spring")
//include("spring:spring-boot")
//include("spring:spring-boot:spring-boot-web")
include("spring:spring-cloud")
include("spring:spring-cloud:spring-cloud-eureka-server")
include("spring:spring-cloud:spring-cloud-feign")
include("spring:spring-cloud:spring-cloud-feign:spring-cloud-feign-server")
include("spring:spring-cloud:spring-cloud-ribbon")
include("spring:spring-cloud:spring-cloud-ribbon:spring-cloud-ribbon-client")
include("spring:spring-cloud:spring-cloud-ribbon:spring-cloud-ribbon-server")
include("spring:spring-cloud:spring-cloud-zookeeper")
include("spring:spring-cloud:spring-cloud-zookeeper:spring-cloud-zookeeper-client")
include("spring:spring-cloud:spring-cloud-zookeeper:spring-cloud-zookeeper-server")
include("spring:spring-framework")
include("spring:spring-framework:spring-test-context")
include("spring:spring-framework:spring-test-mockito")
include("spring:spring-framework:spring-test-mysql")
include("spring:spring-framework:spring-tx")
include("spring:spring-framework:spring-web")
include("spring:spring-framework:spring-webflux")
include("spring:spring-statemachine")

include("swagger")

include("validator")
include("validator:customize-validator")
include("validator:datadic-validator")

include("grpc")
include("grpc:grpc-double-stream")
include("grpc:grpc-double-stream:grpc-double-stream-api")
include("grpc:grpc-double-stream:grpc-double-stream-client")
include("grpc:grpc-double-stream:grpc-double-stream-server")
include("grpc:grpc-double-stream:grpc-double-stream-server-transfer")

include("vertx")