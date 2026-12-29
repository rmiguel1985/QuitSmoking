package org.project.quitsmoking.utils

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.graphics.vector.rememberVectorPainter

sealed interface IconResource {
    data class ImageVector(val imageVector: androidx.compose.ui.graphics.vector.ImageVector) :
        IconResource

    @Composable
    fun asPainterResource(): Painter {
        return when (this) {
            is ImageVector -> rememberVectorPainter(image = imageVector)
        }
    }

}