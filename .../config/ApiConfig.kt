package com.princeai.app.config

import com.princeai.app.BuildConfig

object ApiConfig {
    val aiApiKey: String get() = BuildConfig.AI_API_KEY
    val isConfigured: Boolean get() = aiApiKey.isNotBlank()
}
