package com.mshdabiola.kmtemplate

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.WindowPlacement
import androidx.compose.ui.window.WindowPosition
import androidx.compose.ui.window.application
import androidx.compose.ui.window.rememberWindowState
import com.mshdabiola.designsystem.component.SplashScreen
import com.mshdabiola.kmtemplate.ui.KmtApp
import com.mshdabiola.model.BuildConfig
import kmtemplate.appp.shared.generated.resources.Res
import kmtemplate.appp.shared.generated.resources.desktopicon
import kotlinx.coroutines.delay
import org.jetbrains.compose.resources.painterResource


fun mainApp() {
    application {
        val windowState =
            rememberWindowState(
                size = DpSize(width = 1100.dp, height = 600.dp),
                placement = WindowPlacement.Maximized,
                position = WindowPosition.Aligned(Alignment.Center),
            )

        Window(
            onCloseRequest = ::exitApplication,
            title = "${BuildConfig.BRAND_NAME} v${BuildConfig.VERSION_NAME}",
            icon = painterResource(Res.drawable.desktopicon),
            state = windowState,
        ) {
            val show = remember { mutableStateOf(true) }
            LaunchedEffect(Unit) {
                delay(2000)
                show.value = false
            }
            Box(Modifier.fillMaxSize()) {
                KmtApp()
                if (show.value) {
                    SplashScreen(brand = BuildConfig.BRAND_NAME)
                }
            }
        }
    }
}
