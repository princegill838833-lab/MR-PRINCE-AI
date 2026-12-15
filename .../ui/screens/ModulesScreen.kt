package com.princeai.app.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.princeai.app.ui.components.GlassCard
import com.princeai.app.ui.theme.PrinceColors

private val modules = listOf(
    "Vision Intelligence" to "Live camera analysis",
    "Voice Intelligence" to "Hindi and English voice control",
    "Memory Intelligence" to "Remembers your projects and preferences",
    "News Intelligence" to "Live news and emergency alerts",
    "Body Language Analysis" to "Behaviour and expression analysis"
)

@Composable
fun ModulesScreen() {
    LazyColumn(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(modules) { (name, desc) ->
            GlassCard {
                Text(name, color = PrinceColors.Neon, fontWeight = FontWeight.Bold)
                Text(desc)
                Text("Not available yet", color = PrinceColors.Muted)
            }
        }
    }
}
