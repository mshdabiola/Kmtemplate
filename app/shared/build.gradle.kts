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
    id("mshdabiola.spotless")
}
//
//dependencies {
//
//    debugApi(compose.uiTooling)
//}
kotlin {

    android {
        namespace = "com.mshdabiola.kmtemplate.app.shared"
    }

    applyDefaultHierarchyTemplate {
        common {
            group("nonJs") {
                withAndroidTarget()
                // withIos()
                withJvm()
            }
        }
    }

    sourceSets {
        commonMain.dependencies {
            implementation(libs.koin.core)

            implementation(projects.core.designsystem)
            implementation(projects.core.data)
            implementation(projects.core.ui)
            implementation(projects.core.model)
//            implementation(projects.core.analytics)
            implementation(libs.androidx.nav3.ui)
            implementation(libs.ui.tooling.preview)
            implementation(libs.lifecycle.viewmodel.navigation3)


            implementation(projects.feature.main)
            implementation(projects.feature.detail)
            implementation(projects.feature.setting)

            // Logger
            implementation(libs.kermit)

            implementation(libs.androidx.compose.material3.adaptive)
            implementation(libs.androidx.compose.material3.adaptive.layout)
            implementation(libs.androidx.compose.material3.adaptive.navigation)
            implementation(libs.components.resources)

        }
    }
}
