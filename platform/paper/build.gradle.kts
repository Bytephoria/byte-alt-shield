plugins {
    id("com.gradleup.shadow") version ("9.1.0")
    id("de.eldoria.plugin-yml.paper") version ("0.8.0")
}

repositories {
    maven {
        name = "papermc"
        url = uri("https://repo.papermc.io/repository/maven-public/")
    }
}

dependencies {
    compileOnly("io.papermc.paper:paper-api:1.20.2-R0.1-SNAPSHOT")
    api(project(":core"))

    paperLibrary("org.spongepowered:configurate-yaml:4.2.0")
    implementation(project(":infra:config"))
    implementation(project(":infra:adventure"))
}

paper {
    name = getProjectName(rootProject.name)
    main = "${rootProject.group}.${rootProject.name.replace("-", "")}.platform.paper.PaperPlugin"
    loader = "${rootProject.group}.${rootProject.name.replace("-", "")}.platform.paper.PaperPluginLoader"
    description = rootProject.description
    version = rootProject.version.toString()

    author = "Bytephoria"
    website = "https://bytephoria.team"
    apiVersion = "1.20"
    generateLibrariesJson = true
    foliaSupported = true

}

tasks {

    generatePaperPluginDescription {
        useGoogleMavenCentralProxy()
    }

    build {
        dependsOn(shadowJar)
    }

    shadowJar {
        archiveBaseName.set(rootProject.name)
        archiveVersion.set(rootProject.version.toString())
        archiveClassifier.set(project.name)
    }
}

/**
 * Converts a hyphen-separated project name into PascalCase.
 */
fun getProjectName(baseName: String): String {
    return baseName.split("-")
        .joinToString("") {
                part -> part.replaceFirstChar {
            it.uppercase()
        }
        }
}