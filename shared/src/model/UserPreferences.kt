package dev.tomaswild.portfolio.model

import androidx.compose.runtime.Immutable

@Immutable
data class UserPreferences(
    val themeMode: ThemeMode = ThemeMode.SYSTEM,
    val language: AppLanguage = AppLanguage.ENGLISH,
)
