package dev.tomaswild.portfolio.config

import androidx.compose.runtime.Immutable
import dev.tomaswild.portfolio.localization.AppLanguage

@Immutable
data class UserPreferences(
    val themeMode: ThemeMode = ThemeMode.SYSTEM,
    val language: AppLanguage = AppLanguage.ENGLISH,
)