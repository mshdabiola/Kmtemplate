/*
 * Designed and developed by 2024 mshdabiola (lawal abiola)
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 * http://www.apache.org/licenses/LICENSE-2.
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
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
