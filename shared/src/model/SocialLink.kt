package dev.tomaswild.portfolio.model

import androidx.compose.runtime.Immutable
import org.jetbrains.compose.resources.DrawableResource

@Immutable
data class SocialLink(
    val label: String,
    val url: String,
    val icon: DrawableResource,
)
