package com.example.amphibians

import android.app.Application
import com.example.amphibians.data.AppContainer
import com.example.amphibians.data.DefaultAppContainer

/**
 * Custom [Application] class to manage application-level dependency injection.
 */
class AmphibiansApplication : Application() {
    /**
     * AppContainer instance used by the rest of classes to obtain dependencies.
     */
    lateinit var container: AppContainer

    override fun onCreate() {
        super.onCreate()
        container = DefaultAppContainer()
    }
}
