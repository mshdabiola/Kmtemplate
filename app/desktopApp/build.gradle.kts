import org.jetbrains.compose.desktop.application.dsl.TargetFormat

plugins {
    alias(libs.plugins.kotlin.jvm)
    alias(libs.plugins.jetbrainsCompose)
    alias(libs.plugins.compose.compiler)
    alias(libs.plugins.conveyor)
    id("mshdabiola.kover")
    id("mshdabiola.spotless")

}

group = "com.mshdabiola.kmtemplate"
version = libs.versions.desktopCode.get()

dependencies {
    implementation(projects.app.shared)
    implementation(libs.koin.core)
    implementation(libs.kermit)
    implementation(projects.core.model)
    implementation(libs.bugsnag)
    implementation(libs.kermit.koin)
    implementation(libs.ui)
    implementation(libs.kotlinx.coroutines.swing)
    implementation(libs.ui.tooling.preview)
    testImplementation(projects.core.testing)
}
compose.desktop {
    application {
        mainClass = "com.mshdabiola.kmtemplate.MainAppKt"


        buildTypes.release.proguard {
            configurationFiles.from(project.file("compose-desktop.pro"))
            obfuscate.set(true)
            version.set("7.4.2")
        }

    }


}


//
//configurations.configureEach {
//    exclude("androidx.window.core", "window-core")
//}
