package com.princeai.app.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.princeai.app.config.ApiConfig
import com.princeai.app.config.NoCloudBackend
import com.princeai.app.ui.components.CrownLogo
import com.princeai.app.ui.components.GlassCard
import com.princeai.app.ui.theme.PrinceColors

@Composable
fun HomeScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            CrownLogo(Modifier.size(52.dp))
            Spacer(Modifier.width(12.dp))
            Column {
                Text(
                    "MR PRINCE AI",
                    color = PrinceColors.Neon,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold
                )
                Text("Your Personal Intelligence", color = PrinceColors.Muted)
            }
        }
        GlassCard {
            Text("System Status", color = PrinceColors.Neon, fontWeight = FontWeight.Bold)
            Text(if (ApiConfig.isConfigured) "AI key: configured" else "AI key: not configured")
            Text(if (NoCloudBackend.isAvailable) "Cloud: connected" else "Cloud: not connected")
        }
        GlassCard {
            Text("Dashboard", color = PrinceColors.Neon, fontWeight = FontWeight.Bold)
            Text("Foundation is ready. Use the bottom bar to open Chat, Modules and Settings.")
        }
    }
}
