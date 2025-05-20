import com.github.gradle.node.npm.task.NpmTask
import org.openapitools.generator.gradle.plugin.tasks.GenerateTask
import org.springframework.boot.gradle.plugin.ResolveMainClassName
import org.springframework.boot.gradle.tasks.bundling.BootJar

plugins {
    jacoco
    id("java")
    id("org.springframework.boot") version "3.3.2"
    id("io.spring.dependency-management") version "1.1.6"

    id("org.openapi.generator") version "7.7.0"
    id("io.swagger.core.v3.swagger-gradle-plugin") version "2.2.20"
    id("com.github.node-gradle.node") version "7.0.1"
    id("com.dorongold.task-tree") version "2.1.1"
}

group = "ru.be.prog.platform"
version = "1.0-SNAPSHOT"

val oasSpecLocation = "docs/openapi.yaml"
val oasGenOutputDir = project.layout.buildDirectory.dir("generated-server").get()
val oasPackage = "ru.be.prog.platform.course.service.generated"

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(21)
    }
    sourceSets["main"].apply {
        java.srcDir("$oasGenOutputDir/src/main/java")
    }
}

tasks.bootJar {
    archiveFileName = "app.jar"
}

node {
    nodeProjectDir = file("${project.projectDir}/docs/openapi/openapi-toolset")
}

repositories {
    mavenCentral()
    maven(url = uri("https://plugins.gradle.org/m2/"))
}

dependencies {
    // Spring Boot dependencies
    implementation("org.springframework.boot:spring-boot-starter")
    implementation("org.springframework.boot:spring-boot-starter-web")
    implementation("org.springframework.boot:spring-boot-autoconfigure")
    implementation("org.springframework.boot:spring-boot-starter-actuator")
    implementation("org.springframework.boot:spring-boot-starter-validation")
    implementation("org.springframework.boot:spring-boot-starter-data-jdbc")

    // DB
    implementation("org.postgresql:postgresql:42.6.0")
    implementation("org.liquibase:liquibase-core")

    // Lombok
    compileOnly("org.projectlombok:lombok:1.18.36")
    annotationProcessor("org.projectlombok:lombok:1.18.36")

    // Jackson
    implementation("com.fasterxml.jackson.dataformat:jackson-dataformat-yaml")
    implementation("com.fasterxml.jackson.dataformat:jackson-dataformat-xml")
    implementation("com.fasterxml.jackson.datatype:jackson-datatype-jsr310")

    // Swagger generated code
    implementation("io.springfox:springfox-boot-starter:3.0.0")
    implementation("io.swagger.core.v3:swagger-annotations:2.2.20")
    implementation("io.springfox:springfox-oas:3.0.0")
    compileOnly("javax.servlet:javax.servlet-api:4.0.1")
    implementation("org.springdoc:springdoc-openapi-ui:1.7.0")

    // Other
    implementation("jakarta.validation:jakarta.validation-api")
    implementation("jakarta.annotation:jakarta.annotation-api:2.1.0")
    implementation("javax.validation:validation-api:2.0.1.Final")
    annotationProcessor("org.springframework.boot:spring-boot-configuration-processor")
    implementation("io.sentry:sentry-spring-boot-starter-jakarta:7.14.0")
    implementation("javax.annotation:javax.annotation-api:1.3.2")

    // Tests
    testImplementation("org.jetbrains.kotlin:kotlin-test-junit5")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
    testImplementation("org.springframework.boot:spring-boot-starter-test")
    testImplementation("org.junit.jupiter:junit-jupiter-params")
    testImplementation("org.mockito.kotlin:mockito-kotlin:5.4.0")

    testImplementation("io.mockk:mockk:1.13.9")
    testImplementation("com.ninja-squad:springmockk:4.0.2")

    testImplementation("org.testcontainers:testcontainers:1.19.3")
    testImplementation("org.testcontainers:junit-jupiter:1.19.3")
    testImplementation("org.testcontainers:postgresql:1.19.3")
    testImplementation("org.springframework.boot:spring-boot-testcontainers")
    testImplementation("org.springframework.boot:spring-boot-test")
    testImplementation("org.springframework.boot:spring-boot-starter-data-jpa")
}

springBoot {
    buildInfo {
    }
}

tasks.compileJava {
    dependsOn("generateServer")
    dependsOn("generateHtmlSpec")
    dependsOn("generateMergedSpec")
}

tasks.jacocoTestReport {
    classDirectories.setFrom(
        files(classDirectories.files.map {
            fileTree(it) {
                exclude("**/generated/**")
            }
        })
    )
}
tasks.withType<Test> {
    group = "testing"
    useJUnitPlatform()
    jvmArgs("-Dspring.profiles.active=unit-test")

    finalizedBy(tasks.jacocoTestReport)
}

tasks.register<Test>("strongTest") {
    group = "testing"
    useJUnitPlatform()
    jvmArgs("-Dspring.profiles.active=integration-test")
    testLogging.showStandardStreams = true

    finalizedBy(tasks.jacocoTestReport)
}

tasks.bootTestRun {
    jvmArgs("-Dspring.profiles.active=integration-test")
}

// Генерируем код к нашему сервису по openapi сервиса
val generateServer = tasks.register("generateServer", GenerateTask::class) {
    group = "Code Generation"
    dependsOn("generateMergedSpec")
    dependsOn(generateHtmlSpec)

    input = project.file(oasSpecLocation).path
    outputDir.set(oasGenOutputDir.toString())
    modelPackage.set("$oasPackage.model")
    apiPackage.set("$oasPackage.api")
    packageName.set(oasPackage)

    // Как будет происходить генерация
    generatorName.set("spring")
    configOptions.set(
        mapOf(
            "dateLibrary" to "java8",
            "interfaceOnly" to "true",
            "useTags" to "true",
            "useBeanValidation" to "true",
            "serviceInterface" to "false",
            "openApiNullable" to "false",
            "exceptionHandler" to "false",
            "generateModelTests" to "true",
            "hideGenerationTimestamp" to "true",
            "enumPropertyNaming" to "UPPERCASE",
            "sortParamsByRequiredFlag" to "true",
            "documentationProvider" to "none",
            "additionalModelTypeAnnotations" to "@com.fasterxml.jackson.annotation.JsonIgnoreProperties(ignoreUnknown = true)",
        )
    )

    // Удаляем не нужный сгенеренный хлам
    doLast {
        delete(
            "$oasGenOutputDir/.openapi-generator",
            "$oasGenOutputDir/.openapi-generator-ignore",
            "$oasGenOutputDir/build.gradle.kts",
            "$oasGenOutputDir/pom.xml",
            "$oasGenOutputDir/README.md",
            "$oasGenOutputDir/settings.gradle",
            "$oasGenOutputDir/src/main/kotlin/org/openapitools/api/Exceptions.kt",
        )
    }
}

// Генерируем красивую документацию к нашей спеке
val generateHtmlSpec = tasks.register("generateHtmlSpec", GenerateTask::class) {
    group = "Code Generation"
    generatorName.set("html2")
    input = project.file(oasSpecLocation).path
    outputDir.set(oasGenOutputDir.toString())

    // Удаляем не нужный сгенеренный хлам
    doLast {
        delete(
            "$oasGenOutputDir/.openapi-generator",
            "$oasGenOutputDir/.openapi-generator-ignore",
        )
    }
}

val generateMergedSpec = tasks.register("generateMergedSpec", GenerateTask::class) {
    group = "Code Generation"
    input = project.file(oasSpecLocation).path
    outputDir.set(oasGenOutputDir.toString())
    generatorName.set("openapi-yaml")
    configOptions.set(
        mapOf(
            "identifierNamingConvention" to "camel_case",
        )
    )
}

tasks.register("installNpm", NpmTask::class) {
    args = listOf("install")
}

tasks.register("buildSpec", NpmTask::class) {
    group = "Code Generation"
    dependsOn("installNpm")
    args = listOf("run", "build")
}

// С помощью этой таски мы перенесем html-спеку в ресурсы приложения, чтобы она попала в jar-ник
val copyOpenApiHtml = tasks.register<Copy>("copyOpenApiHtml") {
    dependsOn(generateHtmlSpec)
    dependsOn(generateServer)
    dependsOn(generateMergedSpec)
    dependsOn(copyOpenApiYaml)
    from(layout.buildDirectory.dir("$oasGenOutputDir/index.html"))
    into(layout.buildDirectory.dir("resources/main/static"))
}

// С помощью этой таски мы перенесем yaml-спеку в ресурсы приложения, чтобы она попала в jar-ник
val copyOpenApiYaml = tasks.register<Copy>("copyOpenApiYaml") {
    dependsOn(generateHtmlSpec)
    dependsOn(generateServer)
    dependsOn(generateMergedSpec)
    from(layout.buildDirectory.dir("$oasGenOutputDir/openapi/openapi.yaml"))
    into(layout.buildDirectory.dir("resources/main/static"))

}

val bootJarTask: BootJar = tasks.bootJar.get()
bootJarTask.dependsOn(copyOpenApiHtml)

val resolveMainClassName: ResolveMainClassName = tasks.resolveMainClassName.get()
resolveMainClassName.dependsOn(copyOpenApiHtml)

var jarTask = tasks.jar.get()
jarTask.dependsOn(copyOpenApiHtml)

tasks.test.get().dependsOn(copyOpenApiHtml)
