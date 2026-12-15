package com.princeai.app.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.unit.dp
import com.princeai.app.ui.theme.PrinceColors

@Composable
fun GlassCard(
    modifier: Modifier = Modifier,
    content: @Composable ColumnScope.() -> Unit
) {
    val shape = RoundedCornerShape(20.dp)
    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(shape)
            .background(PrinceColors.Navy.copy(alpha = 0.75f))
            .border(1.dp, PrinceColors.Neon.copy(alpha = 0.35f), shape)
            .padding(16.dp),
        content = content
    )
}

@Composable
fun CrownLogo(modifier: Modifier = Modifier.size(96.dp)) {
    Canvas(modifier) {
        val w = size.width
        val h = size.height
        val crown = Path().apply {
            moveTo(w * 0.10f, h * 0.75f)
            lineTo(w * 0.05f, h * 0.30f)
            lineTo(w * 0.30f, h * 0.50f)
            lineTo(w * 0.50f, h * 0.20f)
            lineTo(w * 0.70f, h * 0.50f)
            lineTo(w * 0.95f, h * 0.30f)
            lineTo(w * 0.90f, h * 0.75f)
            close()
        }
        drawPath(crown, PrinceColors.Neon)
        drawRect(
            PrinceColors.Neon,
            topLeft = Offset(w * 0.10f, h * 0.80f),
            size = Size(w * 0.80f, h * 0.08f)
        )
    }
}
