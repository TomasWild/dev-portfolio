package dev.tomaswild.portfolio.model

import androidx.compose.runtime.Immutable
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.StringResource

@Immutable
data class Project(
    val title: StringResource,
    val description: StringResource,
    val image: DrawableResource? = null,
    val tags: List<String>,
    val repositoryUrl: String? = null,
    val liveUrl: String? = null,
)
