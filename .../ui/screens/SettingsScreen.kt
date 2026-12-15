package com.princeai.app.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.princeai.app.BuildConfig
import com.princeai.app.config.ApiConfig
import com.princeai.app.config.NoCloudBackend
import com.princeai.app.ui.components.GlassCard
import com.princeai.app.ui.theme.PrinceColors

@Composable
fun SettingsScreen() {
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Settings", color = PrinceColors.Neon, fontWeight = FontWeight.Bold)
        GlassCard {
            Text("API configuration", color = PrinceColors.Neon, fontWeight = FontWeight.Bold)
            Text(if (ApiConfig.isConfigured) "AI key: configured" else "AI key: not configured")
        }
        GlassCard {
            Text("Cloud (Firebase)", color = PrinceColors.Neon, fontWeight = FontWeight.Bold)
            Text(if (NoCloudBackend.isAvailable) "Connected" else "Not connected yet")
        }
        GlassCard {
            Text("About", color = PrinceColors.Neon, fontWeight = FontWeight.Bold)
            Text("MR PRINCE AI")
            Text("Version ${BuildConfig.VERSION_NAME}")
        }
    }
}
