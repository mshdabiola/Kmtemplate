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
import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    alias(libs.plugins.kotlinMultiplatform)

    alias(libs.plugins.android.kotlin.multiplatform.library)

}

/**
 * Retrieves the [android][com.android.build.api.dsl.KotlinMultiplatformAndroidLibraryTarget] extension.
 */
//val org.jetbrains.kotlin.gradle.dsl.KotlinMultiplatformExtension.`android`: com.android.build.api.dsl.KotlinMultiplatformAndroidLibraryTarget get() =
//    (this as org.gradle.api.plugins.ExtensionAware).extensions.getByName("android") as com.android.build.api.dsl.KotlinMultiplatformAndroidLibraryTarget

/**
 * Configures the [android][com.android.build.api.dsl.KotlinMultiplatformAndroidLibraryTarget] extension.
 */
//fun org.jetbrains.kotlin.gradle.dsl.KotlinMultiplatformExtension.`android`(configure: Action<com.android.build.api.dsl.KotlinMultiplatformAndroidLibraryTarget>): Unit =
//    (this as org.gradle.api.plugins.ExtensionAware).extensions.configure("android", configure)

kotlin {



    jvm()

    js {
        browser()
        binaries.executable()
    }

    wasmJs {
        browser()
        binaries.executable()
    }

    android {
        namespace = "com.mshdabiola.model"
        compileSdk {
            version = release(37) {
                minorApiLevel = 1
            }
        }
        minSdk = 24

        compilerOptions {
            jvmTarget = JvmTarget.JVM_11
        }
        androidResources {
            enable = true
        }
        withHostTest {
            isIncludeAndroidResources = true
        }
        withDeviceTestBuilder {
            sourceSetTreeName = "test"
        }.configure {
            instrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        }
    }

    sourceSets {
        androidMain.dependencies {

        }
        commonMain.dependencies {
         }
        commonTest.dependencies {
        }
        jsMain.dependencies {
        }
    }
}
