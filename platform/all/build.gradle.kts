plugins {
    id("com.gradleup.shadow") version ("9.1.0")
}

dependencies {
    implementation(project(":platform:paper"))
    implementation(project(":platform:velocity"))
}

tasks {
    build {
        dependsOn("shadowJar")
    }

    shadowJar {

        archiveBaseName.set(rootProject.name)
        archiveVersion.set(rootProject.version.toString())
        archiveClassifier.set(project.name)

    }

}