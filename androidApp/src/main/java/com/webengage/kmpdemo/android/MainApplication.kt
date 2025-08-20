package com.webengage.kmpdemo.android

import android.app.Application
import android.util.Log
import com.webengage.sdk.android.WebEngageConfig
import com.webengage.sdk.android.WebEngageActivityLifeCycleCallbacks

class MainApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        Log.d("WebEngage", "Application created")
        
        val webEngageConfig = WebEngageConfig.Builder()
            .setWebEngageKey("YOUR_WEBENGAGE_LICENSE_CODE") // Replace with your WebEngage license code
            .setDebugMode(true) // Set to false in production
            .build()
            
        registerActivityLifecycleCallbacks(
            WebEngageActivityLifeCycleCallbacks(
                this,
                webEngageConfig
            )
        )
    }
}