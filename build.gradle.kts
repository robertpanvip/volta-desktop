plugins {
    java
    id("org.jetbrains.kotlin.jvm") version "2.0.20"
    application
}

group = "com.pan"
version = "1.3.1"

repositories {
    mavenCentral()
}

dependencies {
    implementation("org.jetbrains.kotlin:kotlin-stdlib:2.0.20")
    implementation("com.google.code.gson:gson:2.10.1")
    implementation("com.formdev:flatlaf:3.5")
    implementation("org.apache.xmlgraphics:batik-transcoder:1.17")
    implementation("org.apache.xmlgraphics:batik-codec:1.17")
}

application {
    mainClass.set("com.pan.volta.standalone.MainKt")
    applicationName = "volta-easy"
    applicationDefaultJvmArgs = listOf(
        "-Dfile.encoding=UTF-8",
        "-Dsun.jnu.encoding=UTF-8"
    )
}

tasks {
    withType<JavaCompile> {
        sourceCompatibility = "17"
        targetCompatibility = "17"
        options.encoding = "UTF-8"
    }
    withType<org.jetbrains.kotlin.gradle.tasks.KotlinCompile> {
        compilerOptions {
            jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_17)
        }
    }
}

tasks.jar {
    manifest {
        attributes["Main-Class"] = "com.pan.volta.standalone.MainKt"
    }
    duplicatesStrategy = DuplicatesStrategy.EXCLUDE

    from(configurations.runtimeClasspath.get().map { if (it.isDirectory) it else zipTree(it) })
}

sourceSets {
    main {
        java {
            srcDir("src/main/java")
        }
        kotlin {
            srcDir("src/main/kotlin")
            srcDir("../plugin/src/main/kotlin")
        }
        resources {
            srcDir("../plugin/src/main/resources")
        }
    }
}

tasks.distZip {
    dependsOn(tasks.jar)

    into("volta-app") {
        from(tasks.jar.get().archiveFile)
        from("src/main/resources/launcher") {
            include("*.bat", "*.sh")
        }
    }
}
