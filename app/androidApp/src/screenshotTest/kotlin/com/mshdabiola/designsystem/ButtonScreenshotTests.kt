/*
 * Designed and developed by 2024 mshdabiola (lawal abiola)
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.mshdabiola.designsystem

import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.android.tools.screenshot.PreviewTest
import com.mshdabiola.designsystem.component.KmtButton
import com.mshdabiola.designsystem.drawable.KmtIcons
import com.mshdabiola.designsystem.theme.KmtTheme

class ButtonScreenshotTests {

    @PreviewTest
    @Preview
    @Composable
    fun Button() {
        KmtTheme {
            KmtButton(onClick = {}, text = { Text(" Button") })
        }
    }

    @PreviewTest
    @Preview
    @Composable
    fun ButtonWithLeadIcon() {
        KmtTheme {
            KmtButton(
                onClick = {},
                text = { Text("Icon Button") },
                leadingIcon = { Icon(imageVector = KmtIcons.Add, contentDescription = null) },
            )
        }
    }
}
