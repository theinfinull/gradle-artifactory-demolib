import java.io.FileNotFoundException
import java.util.Properties

// docs : https://docs.gradle.org/9.1.0/userguide/building_java_projects.html in the Gradle documentation.

plugins {
    `java-library`
    `maven-publish`
    signing
}

group = findProperty("GROUP") as String
version = findProperty("VERSION") as String
val artifactId: String = ((findProperty("ARTIFACT_ID") as String?)?.takeIf { it.isNotBlank() } ?: name)

repositories {
    mavenCentral()
}

dependencies {
    // testing
    testImplementation(libs.junit.jupiter)
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")

    // annotations
    implementation("org.jetbrains:annotations:24.0.1")
}

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(25)
    }
    withSourcesJar() // creates sourcesJar task implicitly
}

tasks.named<Test>("test") {
    useJUnitPlatform()
}

fun loadSecrets(): Properties {
    val props = Properties()
    val secretsFile = rootProject.file("secrets.properties")
    if (secretsFile.exists()) {
        secretsFile.inputStream().use { props.load(it) }
    } else {
        println("secrets.properties file not found in root project directory.")
        throw FileNotFoundException("secrets.properties file not found in root project directory.")
    }
    return props
}

publishing {
    publications {

        create<MavenPublication>("mavenJava") {
            groupId = group.toString()
            artifactId = artifactId
            version = project.version.toString()
            from(components["java"])

            pom {
                name.set(findProperty("POM_NAME") as String)
                description.set(findProperty("POM_DESCRIPTION") as String)
                url.set(findProperty("POM_SCM_URL") as String)
                licenses {
                    license {
                        name.set(findProperty("POM_LICENSE_NAME") as String)
                        url.set(findProperty("POM_LICENSE_URL") as String)
                        distribution.set(findProperty("POM_LICENSE_DIST") as String)
                    }
                }
                developers {
                    developer {
                        id.set(findProperty("DEVELOPER_ID") as String)
                        name.set(findProperty("DEVELOPER_NAME") as String)
                        email.set(findProperty("DEVELOPER_EMAIL") as String)
                    }
                }
                scm {
                    val scmUrl = (findProperty("POM_SCM_URL") as String)
                    url.set(scmUrl)
                    connection.set(findProperty("POM_SCM_CONNECTION") as String)
                    developerConnection.set(findProperty("POM_SCM_DEV_CONNECTION") as String)
                }
            }
        }
    }

    repositories {
        val artifactoryProps = loadSecrets()
        val cloudsmithUrl = artifactoryProps["ARTIFACTORY_MAVEN_URL"].toString().trimEnd('/') + "/"
        val repoName = artifactoryProps["ARTIFACTORY_NAME"].toString()
        val userName = artifactoryProps["ARTIFACTORY_USER_NAME"].toString()
        val apiKey = artifactoryProps["ARTIFACTORY_API_KEY"].toString()

        maven {
            name = repoName
            url = if (project.version.toString().endsWith("SNAPSHOT"))
                uri(cloudsmithUrl + "snapshots/")
            else
                uri(cloudsmithUrl + "releases/")
            credentials {
                username = userName
                password = apiKey
            }
        }
    }
}

gradle.taskGraph.whenReady {
    if (!hasProperty("signing.keyId")) {
        println("[info] Signing disabled (no signing.* properties found).")
    }
    println("[info] Ready to publish ${project.group}:${artifactId}:${project.version} to cloudsmith.")
}
