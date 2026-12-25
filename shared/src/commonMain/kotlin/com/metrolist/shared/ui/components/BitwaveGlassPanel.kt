package com.metrolist.shared.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.metrolist.shared.ui.utils.artworkBlur

@Composable
fun BitwaveGlassPanel(
    modifier: Modifier = Modifier,
    shape: Shape = RoundedCornerShape(24.dp),
    blurRadius: Dp = 18.dp,
    containerAlpha: Float = 0.62f,
    borderWidth: Dp = 1.dp,
    contentPadding: Dp = 0.dp,
    content: @Composable BoxScope.() -> Unit,
) {
    val scheme = MaterialTheme.colorScheme
    val isLight =
        scheme.background.red * 0.299f +
            scheme.background.green * 0.587f +
            scheme.background.blue * 0.114f > 0.5f

    val baseBackdrop =
        if (isLight) {
            Color.White
        } else {
            scheme.surface
        }

    val glassColor =
        if (isLight) {
            Color.White.copy(alpha = containerAlpha.coerceIn(0.58f, 0.88f))
        } else {
            scheme.surface.copy(alpha = containerAlpha.coerceIn(0.48f, 0.82f))
        }

    val rimBrush =
        Brush.verticalGradient(
            colors =
                if (isLight) {
                    listOf(
                        Color.White.copy(alpha = 0.88f),
                        scheme.primary.copy(alpha = 0.20f),
                        Color.Black.copy(alpha = 0.06f),
                    )
                } else {
                    listOf(
                        Color.White.copy(alpha = 0.28f),
                        scheme.primary.copy(alpha = 0.16f),
                        Color.White.copy(alpha = 0.05f),
                    )
                },
        )

    Box(
        modifier = modifier.clip(shape),
    ) {
        Box(
            modifier =
                Modifier
                    .matchParentSize()
                    .artworkBlur(
                        radius = blurRadius,
                        backgroundColor = baseBackdrop,
                    ),
        )

        Surface(
            modifier = Modifier.matchParentSize(),
            shape = shape,
            color = glassColor,
            tonalElevation = 0.dp,
            shadowElevation = 10.dp,
            border = BorderStroke(borderWidth, rimBrush),
        ) {}

        Box(
            modifier =
                Modifier
                    .matchParentSize()
                    .background(
                        Brush.verticalGradient(
                            colors =
                                listOf(
                                    Color.White.copy(alpha = if (isLight) 0.24f else 0.09f),
                                    Color.Transparent,
                                ),
                        ),
                    ),
        )

        Box(
            modifier =
                Modifier
                    .then(if (contentPadding > 0.dp) Modifier.padding(contentPadding) else Modifier),
            content = content,
        )
    }
}
