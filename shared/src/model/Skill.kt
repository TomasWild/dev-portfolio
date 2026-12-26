package dev.tomaswild.portfolio.model

import androidx.compose.runtime.Immutable
import org.jetbrains.compose.resources.DrawableResource

@Immutable
data class Skill(
    val name: String,
    val icon: DrawableResource,
)
