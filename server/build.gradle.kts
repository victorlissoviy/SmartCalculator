plugins {
    id("java")
    id("org.springframework.boot") version "latest.release"
}

dependencies {
    implementation(platform("org.springframework.boot:spring-boot-dependencies:latest.release"))
    implementation(project(":calculator"))
    implementation("org.springframework.boot:spring-boot-starter-web")
    implementation("org.springframework.boot:spring-boot-starter-validation")

    testImplementation("org.springframework.boot:spring-boot-starter-test")
    testImplementation("org.springframework.boot:spring-boot-webmvc-test")
}

tasks.test {
    useJUnitPlatform()
}