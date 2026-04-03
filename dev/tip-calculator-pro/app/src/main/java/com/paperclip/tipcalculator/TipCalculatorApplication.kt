package com.paperclip.tipcalculator

import android.app.Application
import com.paperclip.tipcalculator.data.SettingsRepository

class TipCalculatorApplication : Application() {
    lateinit var settingsRepository: SettingsRepository
        private set
    
    override fun onCreate() {
        super.onCreate()
        settingsRepository = SettingsRepository(this)
    }
}