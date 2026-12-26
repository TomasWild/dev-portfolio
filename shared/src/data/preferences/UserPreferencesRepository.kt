package dev.tomaswild.portfolio.data.preferences

import dev.tomaswild.portfolio.model.AppLanguage
import dev.tomaswild.portfolio.model.ThemeMode
import dev.tomaswild.portfolio.model.UserPreferences
import kotlinx.coroutines.flow.Flow

interface UserPreferencesRepository {
    val preferences: Flow<UserPreferences>

    suspend fun loadInitialPreferences(): UserPreferences
    suspend fun setThemeMode(themeMode: ThemeMode)
    suspend fun setLanguage(language: AppLanguage)
}
