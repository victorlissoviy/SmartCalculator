rootProject.name = "smart"

include("calculator", "calculator-tests", "server")

dependencyResolutionManagement {
    repositories {
        mavenCentral()
    }
}
