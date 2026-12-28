plugins {
    id("net.fabricmc.fabric-loom")
    id("versioned-catalogues")
}

val archiveName = "ResourcefulConfig Addons"
base.archivesName = archiveName

sourceSets.register("testmod") {
    compileClasspath += sourceSets.main.get().compileClasspath
    runtimeClasspath += sourceSets.main.get().runtimeClasspath
}

loom {
    fabricModJsonPath = rootProject.file("src/main/resources/fabric.mod.json")
    accessWidenerPath = sc.process(
        rootProject.file("src/main/resources/resourcefulconfig-addons.ct"),
        "build/processed.ct"
    )

    decompilerOptions.named("vineflower") {
        options.put("mark-corresponding-synthetics", "1")
    }

    runConfigs["client"].apply {
        preferGradleTask = true
        generateRunConfig = true
        runDirectory = rootProject.file("run")
        jvmArguments.addAll("-Dfabric.modsFolder=${stonecutter.current.version.replace(".", "")}Mods")
    }

    runs {
        register("testmod") {
            client()
            preferGradleTask = true
            generateRunConfig = true
            runDirectory = rootProject.file("run")
            jvmArguments.addAll("-Dfabric.modsFolder=${stonecutter.current.version.replace(".", "")}Mods")

            sourceSet = "testmod"
        }
    }
}

dependencies {
    minecraft(versionedCatalog["minecraft"])

    implementation(versionedCatalog["fabric-loader"])
    implementation(versionedCatalog["fabric-api"])

    implementation(versionedCatalog["resourceful.lib"])
    implementation(versionedCatalog["resourceful.config"])


    "testmodImplementation"(sourceSets.main.get().output)
}

java {
    withSourcesJar()
    targetCompatibility = JavaVersion.VERSION_25
    sourceCompatibility = JavaVersion.VERSION_25

    toolchain {
        vendor = JvmVendorSpec.ADOPTIUM
        languageVersion = JavaLanguageVersion.of(JavaVersion.VERSION_25.majorVersion)
    }
}

tasks.named<Jar>("jar") {
    archiveClassifier.set("${stonecutter.current.version}-main")
    archiveFileName.set("${archiveName}-${project.version}+${stonecutter.current.version}.jar")
}

tasks.named<Jar>("sourcesJar") {
    archiveClassifier.set("${stonecutter.current.version}-sources")
    archiveFileName.set("${archiveName}-${project.version}+${stonecutter.current.version}-sources.jar")
    duplicatesStrategy = DuplicatesStrategy.INCLUDE
}

tasks.withType<Jar> {
    archiveBaseName = archiveName
}

tasks {
    withType<ProcessResources>().configureEach {
        val mixinJava = "JAVA_${JavaVersion.VERSION_25.majorVersion}"
        filesMatching("*.mixins.json") { expand("java" to mixinJava) }
    }

    processResources {
        val props = mapOf(
            "version" to project.version,
            "minecraft" to versionedCatalog.version("minecraft-range"),
            "loader" to versionedCatalog.version("fabric-loader"),
            "rconfig" to versionedCatalog.version("resourceful-config"),
        )
        inputs.properties(props)

        filesMatching("fabric.mod.json") { expand(props) }
    }
}
