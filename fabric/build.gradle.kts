plugins {
    id("multiloader-loader")
    alias(libs.plugins.loom)
}

val modId = project.property("modId")

dependencies {
    minecraft(libs.minecraft)
    implementation(libs.bundles.fabric)
}

fabricApi {
    configureDataGeneration {
        client = true
    }
}

loom {
    val ct = project(":common").file("src/main/resources/${modId}.classtweaker")
    if (ct.exists()) {
        accessWidenerPath.set(ct)
    }
    runs {
        getByName("client") {
            client()
            displayName = "Fabric Client"
            generateRunConfig = true
            runDirectory = file("runs/client")
        }
        getByName("server") {
            server()
            displayName = "Fabric Server"
            generateRunConfig = true
            runDirectory = file("runs/server")
        }
    }
}

// Implement mcgradleconventions loader attribute
val loaderAttribute = Attribute.of("io.github.mcgradleconventions.loader", String::class.java)
arrayOf("apiElements", "runtimeElements", "sourcesElements", "javadocElements", "modCompileClasspath").forEach { variant ->
    configurations.named(variant) {
        attributes {
            attribute(loaderAttribute, "fabric")
        }
    }
}
sourceSets.configureEach {
    arrayOf(compileClasspathConfigurationName, runtimeClasspathConfigurationName).forEach { variant->
        configurations.named(variant) {
            attributes {
                attribute(loaderAttribute, "fabric")
            }
        }
    }
}
