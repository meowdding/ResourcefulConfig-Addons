pluginManagement {
    repositories {
        mavenCentral()
        gradlePluginPortal()
        maven("https://maven.fabricmc.net/") { name = "FabricMC" }
        maven("https://maven.kikugie.dev/releases/") { name = "KikuGie Releases" }
    }
}

plugins {
    id("dev.kikugie.stonecutter") version "0.10.1"

    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}

val versions = listOf("26.4", "26.3", "26.2")

stonecutter {
    create(rootProject) {
        versions.forEach {
            version(it)
        }
        vcsVersion = versions.first()
    }
}


gradle.lifecycle.beforeProject {
    repositories {
        fun strictMaven(url: String, alias: String, vararg groups: String) = exclusiveContent {
            forRepository { maven(url) { name = alias } }
            filter { groups.forEach(::includeGroup) }
        }
        strictMaven("https://www.cursemaven.com", "CurseForge", "curse.maven")
        strictMaven("https://api.modrinth.com/maven", "Modrinth", "maven.modrinth")
        maven("https://maven.teamresourceful.com/repository/maven-public/")
    }
}

rootProject.name = "ResourcefulConfig Addons"

dependencyResolutionManagement {
    versionCatalogs {
        versions.forEach {
            val name = it.replace(".", "")
            create("libs$name") {
                from(
                    files(
                        rootProject.projectDir.resolve("gradle/${it.replace(".", "_")}.versions.toml")
                    )
                )
            }
        }
    }
}
