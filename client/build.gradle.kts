import com.vanniktech.maven.publish.JavadocJar
import com.vanniktech.maven.publish.KotlinJvm
import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    kotlin("jvm")
    kotlin("plugin.serialization")
    id("com.vanniktech.maven.publish")
}

// The library is compiled for Java 11 bytecode, which Android (API 24+) and every JVM 11+ load.
// The tests run on the JDK named by -PtestJava (default 11), so CI proves 11 and the current LTS.
kotlin {
    jvmToolchain(11)
    compilerOptions {
        jvmTarget.set(JvmTarget.JVM_11)
    }
}

dependencies {
    api("com.squareup.okhttp3:okhttp:4.12.0")
    api("org.jetbrains.kotlinx:kotlinx-serialization-json:1.9.0")
    api("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.10.2")

    testImplementation(kotlin("test"))
    testImplementation("org.junit.jupiter:junit-jupiter:5.11.4")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher:1.11.4")
    testImplementation("com.squareup.okhttp3:mockwebserver:4.12.0")
    testImplementation("org.jetbrains.kotlinx:kotlinx-coroutines-test:1.10.2")
}

// The schema hash the client was generated from (ExponentialClient.schemaHash) travels in the jar
tasks.processResources {
    from(rootProject.file("schema/SOURCE.json")) { into("earth/exponential/client") }
}

tasks.test {
    useJUnitPlatform()
    val testJava = providers.gradleProperty("testJava").orElse("11").get().toInt()
    javaLauncher.set(javaToolchains.launcherFor { languageVersion.set(JavaLanguageVersion.of(testJava)) })
    testLogging { events("passed", "failed", "skipped"); exceptionFormat = org.gradle.api.tasks.testing.logging.TestExceptionFormat.FULL }
}

mavenPublishing {
    configure(KotlinJvm(javadocJar = JavadocJar.Empty(), sourcesJar = true))
    coordinates("earth.exponential", "exponentialcms-client", version.toString())
    // Maven Central (Central Portal): credentials and the signing key come only from the release workflow's secrets
    publishToMavenCentral()
    if (providers.gradleProperty("signingInMemoryKey").isPresent) {
        signAllPublications()
    }
    pom {
        name.set("exponentialcms-client")
        description.set("Kotlin and Java client of the Exponential CMS content REST API, generated from the kernel's headless contract (OpenAPI 3.1).")
        url.set("https://github.com/se7enxweb/exponentialcms-client-kotlin")
        inceptionYear.set("2026")
        licenses {
            license {
                name.set("MIT")
                url.set("https://spdx.org/licenses/MIT.html")
            }
            license {
                name.set("LGPL-2.1-or-later")
                url.set("https://spdx.org/licenses/LGPL-2.1-or-later.html")
            }
            license {
                name.set("GPL-2.0-or-later")
                url.set("https://spdx.org/licenses/GPL-2.0-or-later.html")
            }
        }
        developers {
            developer {
                id.set("se7enxweb")
                name.set("7x")
                email.set("info@se7enx.com")
                url.set("https://se7enx.com")
            }
        }
        scm {
            url.set("https://github.com/se7enxweb/exponentialcms-client-kotlin")
            connection.set("scm:git:https://github.com/se7enxweb/exponentialcms-client-kotlin.git")
            developerConnection.set("scm:git:ssh://git@github.com/se7enxweb/exponentialcms-client-kotlin.git")
        }
    }
}

// GitHub Packages, with the workflow's own GITHUB_TOKEN (release.yml); no other credential is involved
publishing {
    repositories {
        maven {
            name = "GitHubPackages"
            url = uri("https://maven.pkg.github.com/se7enxweb/exponentialcms-client-kotlin")
            credentials {
                username = System.getenv("GITHUB_ACTOR")
                password = System.getenv("GITHUB_TOKEN")
            }
        }
    }
}
