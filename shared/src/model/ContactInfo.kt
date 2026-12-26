package dev.tomaswild.portfolio.model

import androidx.compose.runtime.Immutable

@Immutable
data class ContactInfo(
    val email: String,
    val phone: String,
    val location: String,
)
