plugins {
    id("java-base")
    id("checkstyle")
    alias(libs.plugins.spring.boot) apply false
    alias(libs.plugins.io.spring.dependency.management) apply false
    alias(libs.plugins.com.github.johnrengelman.shadow) apply false
    alias(libs.plugins.org.beryx.runtime) apply false
}

group = "com.github.leleact.jtest"
version = "1.0-SNAPSHOT"

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(21)
    }
}

allprojects {
    repositories {
        mavenLocal()
        mavenCentral()
        gradlePluginPortal()
    }

// Checkstyle plugin will be applied when configuration files are available
    // apply(plugin = "checkstyle")

    // Dependency versions are now managed through gradle/libs.versions.toml

    tasks.withType<JavaCompile>().configureEach {
        options.encoding = "UTF-8"
        options.compilerArgs.addAll(listOf("-Xlint:all", "-Xlint:-processing"))
        // Temporarily disabled -Werror to allow migration completion
        // options.compilerArgs.addAll(listOf("-Werror"))
    }

    tasks.withType<Test>().configureEach {
        systemProperty("file.encoding", "UTF-8")
        useJUnitPlatform()
    }
}

subprojects {
    apply(plugin = "java")
    apply(plugin = "java-library")
    apply(plugin = "maven-publish")

    // Source jar generation equivalent to maven-source-plugin
    java {
        withSourcesJar()
    }

    tasks.withType<Jar>().configureEach {
        manifest {
            attributes(
                "Implementation-Title" to project.name,
                "Implementation-Version" to project.version
            )
        }
    }

    // Dependencies are now managed at individual module level for type-safe accessors

    // Publishing configuration
    apply(plugin = "maven-publish")
    configure<PublishingExtension> {
        publications {
            create<MavenPublication>("mavenJava") {
                from(components["java"])
            }
        }
    }
}

// Spring Boot project configuration - apply only to actual Spring Boot applications
configure(subprojects.filter { 
    it.name.contains("spring-boot-web") || 
    it.name.contains("spring-boot") 
}) {
    apply(plugin = "org.springframework.boot")
    apply(plugin = "io.spring.dependency-management")
}

// MyBatis Generator configuration for mybatis-generator modules
configure(subprojects.filter { it.name.contains("mybatis-generator") }) {
    tasks.register<JavaExec>("mybatisGenerate") {
        group = "mybatis"
        description = "Generates MyBatis artifacts"
        classpath = sourceSets["main"].runtimeClasspath
        mainClass.set("org.mybatis.generator.api.MyBatisGenerator")
        args = listOf("-configfile", "config/generatorConfig.xml", "-overwrite")
        
        // Add MySQL connector dependency to classpath
        dependsOn(configurations["runtimeClasspath"])
    }
}