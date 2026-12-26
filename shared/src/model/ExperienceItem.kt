package dev.tomaswild.portfolio.model

import androidx.compose.runtime.Immutable
import org.jetbrains.compose.resources.StringResource

@Immutable
data class ExperienceItem(
    val role: StringResource,
    val companyName: StringResource,
    val period: StringResource,
    val description: StringResource,
    val technologies: List<String>,
)
