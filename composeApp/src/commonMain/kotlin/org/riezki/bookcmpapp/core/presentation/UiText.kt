package org.riezki.bookcmpapp.core.presentation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import org.jetbrains.compose.resources.StringResource
import org.jetbrains.compose.resources.stringResource

/**
 * @author riezky maisyar
 */

sealed interface UiText {
    data class DynamicString(val value: String) : UiText
    class StringResourceId(
        val id: StringResource,
        vararg val args: Array<Any> = emptyArray()
    ) : UiText

    @Composable
    fun asString(
        modifier: Modifier = Modifier
    ): String {
        return when (this) {
            is DynamicString -> value
            is StringResourceId -> stringResource(resource = id, formatArgs = args)
        }
    }
}