package dev.tomaswild.portfolio.model

import androidx.compose.runtime.Immutable
import org.jetbrains.compose.resources.StringResource

@Immutable
data class Highlight(
    val value: StringResource,
    val label: StringResource,
)
