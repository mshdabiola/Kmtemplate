package com.mshdabiola.kmtemplate


import co.touchlab.kermit.DefaultFormatter
import co.touchlab.kermit.Logger
import co.touchlab.kermit.Severity
import co.touchlab.kermit.loggerConfigInit
import co.touchlab.kermit.platformLogWriter
import com.mshdabiola.kmtemplate.di.appModule
import com.mshdabiola.model.AnalyticsEvent
import com.mshdabiola.model.AnalyticsHelper
import com.mshdabiola.model.Platform
import org.koin.core.context.GlobalContext.startKoin
import org.koin.dsl.bind
import org.koin.dsl.module


fun main() {
    val logger =
        Logger(
            loggerConfigInit(
                minSeverity = Severity.Error,
                logWriters = arrayOf(platformLogWriter(DefaultFormatter)),
            ),
        )
    val applicationModule = module {
        single { Platform.Web } bind Platform::class
        single {
            logger
        }
        single {
            object : AnalyticsHelper {
                override fun logEvent(event: AnalyticsEvent) {
                }
            }
        } bind AnalyticsHelper::class
    }

    startKoin {
        modules(
            appModule,
            applicationModule,
        )
    }
    app()
}
