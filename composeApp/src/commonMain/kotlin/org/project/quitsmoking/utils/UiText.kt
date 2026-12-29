package org.project.quitsmoking.utils

import androidx.compose.runtime.Composable
import org.jetbrains.compose.resources.stringResource

sealed interface UiText {
    class StringResource(
        val resId: org.jetbrains.compose.resources.StringResource,
        vararg val args: Any
    ) : UiText

    @Composable
    fun asString(): String {
        return when (this) {
            is StringResource -> stringResource(resId, *args)
        }
    }
}