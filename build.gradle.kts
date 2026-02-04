plugins {
    id("fabric-loom") version "1.15-SNAPSHOT"
    id("maven-publish")
}

version = project.property("mod_version")!!
group = project.property("maven_group")!!

dependencies {
    val minecraft_version: String by project
    val loader_version: String by project

    minecraft("com.mojang:minecraft:$minecraft_version")
    mappings(loom.officialMojangMappings())
    modImplementation("net.fabricmc:fabric-loader:$loader_version")
}

tasks.processResources {
    inputs.property("version", project.version)

    filesMatching("fabric.mod.json") {
        expand("version" to project.version)
    }
}

tasks.withType<JavaCompile>().configureEach {
    options.encoding = "UTF-8"
    options.release.set(21)
}

java {
    withSourcesJar()
}

publishing {
    publications {
        create<MavenPublication>("mavenJava") {

            artifact(tasks.named("remapJar")) {
                builtBy(tasks.named("remapJar"))
            }

            artifact(tasks.named("sourcesJar")) {
                builtBy(tasks.named("remapSourcesJar"))
            }
        }
    }
}
