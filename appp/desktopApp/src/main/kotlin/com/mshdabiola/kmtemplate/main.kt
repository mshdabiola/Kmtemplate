package com.mshdabiola.kmtemplate

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "Kmtemplate",
    ) {
        App()
    }
}
