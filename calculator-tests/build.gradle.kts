plugins {
    id("java")
}

dependencies {
    testImplementation(project(":calculator"))
    testImplementation("org.junit.jupiter:junit-jupiter:latest.release")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher:latest.release")
}

tasks.test {
    useJUnitPlatform()
}