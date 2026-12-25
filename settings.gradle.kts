
pluginManagement {
    repositories {
        includeBuild("build-logic")
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}
plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}

enableFeaturePreview("TYPESAFE_PROJECT_ACCESSORS")

dependencyResolutionManagement {
    repositories {
        google()
        mavenCentral()
        maven(url = "https://www.jitpack.io")
        maven(url = "https://maven.pkg.jetbrains.space/public/p/compose/dev")
        maven(url = "https://maven.pkg.jetbrains.space/kotlin/p/kotlin/kotlin-js-wrappers")
        maven(url = "https://maven.pkg.jetbrains.space/public/p/kotlinx-coroutines/maven")
        maven(url = "https://androidx.dev/storage/compose-compiler/repository/")
        maven(url = "https://maven.pkg.jetbrains.space/kotlin/p/wasm/experimental")
    }
}
rootProject.name = "Kmtemplate"
include(":core:database")
include(":core:designsystem")
include(":core:model")
include(":core:network")
include(":core:data")
include(":core:testing")
include(":core:ui")
//include(":core:analytics")

include(":core:datastore")

include(":benchmarks")
include(":app")
include(":appp:androidApp")
include(":appp:desktopApp")
include(":appp:shared")
include(":appp:webApp")


include(":feature:main")
include(":feature:detail")
include(":feature:setting")
// include(":lint")
include(":ktlint")
