plugins {
    java
    application
}

group = "com.tigerbank"
version = "1.0-SNAPSHOT"

java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(21))
    }
}

repositories {
    mavenCentral()
}

dependencies {
    // === DI ===
    implementation("com.google.inject:guice:7.0.0")
    implementation("com.google.guava:guava:33.2.1-jre")
    implementation("javax.inject:javax.inject:1")

    // === Jackson JSON / YAML ===
    implementation("com.fasterxml.jackson.core:jackson-databind:2.17.1")
    implementation("com.fasterxml.jackson.datatype:jackson-datatype-jsr310:2.17.1")
    implementation("com.fasterxml.jackson.dataformat:jackson-dataformat-yaml:2.17.1")

    // === CSV ===
    implementation("org.apache.commons:commons-csv:1.10.0")

    // === Logging ===
    implementation("org.slf4j:slf4j-simple:2.0.7")

    testImplementation("junit:junit:4.13.2")
}
tasks.run {
    standardInput = System.`in`
}

application {
    mainClass = "com.tigerbank.Main"
}

tasks.withType<JavaCompile> {
    options.encoding = "UTF-8"
}