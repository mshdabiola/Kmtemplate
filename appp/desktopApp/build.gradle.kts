import org.jetbrains.compose.desktop.application.dsl.TargetFormat

plugins {
    alias(libs.plugins.kotlin.jvm)
    alias(libs.plugins.jetbrainsCompose)
    alias(libs.plugins.compose.compiler)
}

dependencies {
    implementation(project(":appp:shared"))

    implementation(libs.ui)
    implementation(libs.kotlinx.coroutines.swing)
    implementation(libs.ui.tooling.preview)

}

compose.desktop {
    application {
        mainClass = "com.mshdabiola.kmtemplate.MainKt"

        nativeDistributions {
            targetFormats(TargetFormat.Dmg, TargetFormat.Msi, TargetFormat.Deb)
            packageName = "com.mshdabiola.kmtemplate"
            packageVersion = "1.0.0"
        }
    }
}
