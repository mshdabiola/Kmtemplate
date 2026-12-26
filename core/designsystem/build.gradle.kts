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
import com.android.build.api.dsl.KotlinMultiplatformAndroidLibraryTarget
import org.jetbrains.kotlin.gradle.plugin.mpp.KotlinJvmCompilation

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

/*
 *abiola 2024
 */
@Suppress("DSL_SCOPE_VIOLATION")
plugins {
    id("mshdabiola.kotlin.multiplatform.library")
    id("mshdabiola.kotlin.multiplatform.library.compose")

}
//
//dependencies {
//
//    debugApi(compose.uiTooling)
//}
kotlin {

    android {
        namespace = "com.mshdabiola.designsystem"
        androidResources {
                enable = true
            }
    }

    applyDefaultHierarchyTemplate {
        common {
            group("nonJs") {
                withJvm()
                // Preferred on newer AGP/KGP withAndroid() extension; if unresolved, use the workaround below:
                withCompilations { compilation ->
                    compilation is KotlinJvmCompilation ||
                        compilation.target is KotlinMultiplatformAndroidLibraryTarget
                }
            }
        }
    }

    sourceSets {
         commonMain.dependencies {
                api(libs.runtime)
                api(libs.foundation)
                api(libs.ui)
                api(libs.material.icons.extended)
                api(libs.components.resources)
                api(libs.material3.adaptive.navigation.suite)
                api(libs.ui.tooling.preview)
                api(libs.material3.v1100alpha05)


                api(libs.androidx.nav3.ui.get())
                api(libs.kotlinx.collection.immutable)
                api(libs.androidx.lifecycle.viewmodelCompose)
                api(libs.androidx.lifecycle.runtimeCompose)
                api(libs.material3)
                api(libs.lifecycle.viewmodel.navigation3)

                api(libs.koin.compose)
                api(libs.koin.composeVM)

                api(libs.coil.kt)
                api(libs.coil.kt.compose)
                api(libs.coil.kt.svg)
                api(libs.coil.kt.network)
//                implementation(libs.components.resources)

            }

        androidMain.dependencies {

            implementation(libs.androidx.ui.text.google.fonts)

            }


//         jvmMain.dependencies {
//                api(libs.kotlinx.coroutines.swing)
//            }



    }
}
