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
@file:OptIn(ExperimentalKotlinGradlePluginApi::class)

import com.android.build.api.dsl.KotlinMultiplatformAndroidLibraryTarget
import org.jetbrains.kotlin.gradle.ExperimentalKotlinGradlePluginApi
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

plugins {
    id("mshdabiola.kotlin.multiplatform.library")
//    id("mshdabiola.android.room")
    alias(libs.plugins.ksp)
    alias(libs.plugins.room)
    alias(libs.plugins.kotlin.serialization)




}
room {
    schemaDirectory("$projectDir/schemas")
}
dependencies {
    //add("implementation", libs.findLibrary("room.runtime").get())
    //add("implementation", libs.findLibrary("room.ktx").get())
    //add("implementation", libs.findLibrary("room.paging").get())
    //add("ksp", libs.findLibrary("room.compiler").get())
     add("kspAndroid", libs.room.compiler)
    add("kspJvm", libs.room.compiler)


}
kotlin {

    android {
        namespace = "com.mshdabiola.database"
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
        all {
            languageSettings.optIn("kotlin.experimental.ExperimentalObjCName")
        }

        wasmJsMain.dependencies{
            implementation(libs.kstore.storage)
            implementation(libs.kstore)
//            implementation(libs.kotlinx.browser)
            implementation(libs.kotlinx.serialization.json)


        }
        val nonJsMain by getting {
            dependencies {
                implementation(libs.room.runtime)
            }
        }
        jvmMain.dependencies {
           implementation(libs.sqlite.bundled)
        }
    }
}
