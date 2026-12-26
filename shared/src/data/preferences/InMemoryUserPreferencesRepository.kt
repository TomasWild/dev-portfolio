package dev.tomaswild.portfolio.data.preferences

import dev.tomaswild.portfolio.model.AppLanguage
import dev.tomaswild.portfolio.model.ThemeMode
import dev.tomaswild.portfolio.model.UserPreferences
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class InMemoryUserPreferencesRepository(
    initialPreferences: UserPreferences = UserPreferences(),
) : UserPreferencesRepository {
    private val state = MutableStateFlow(value = initialPreferences)

    override val preferences: Flow<UserPreferences> = state.asStateFlow()

    override suspend fun loadInitialPreferences(): UserPreferences = state.value

    override suspend fun setThemeMode(themeMode: ThemeMode) {
        state.update {
            it.copy(themeMode = themeMode)
        }
    }

    override suspend fun setLanguage(language: AppLanguage) {
        state.update {
            it.copy(language = language)
        }
    }
}
