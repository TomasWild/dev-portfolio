package dev.tomaswild.portfolio.presentation.preferences

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dev.tomaswild.portfolio.data.preferences.UserPreferencesRepository
import dev.tomaswild.portfolio.model.AppLanguage
import dev.tomaswild.portfolio.model.ThemeMode
import dev.tomaswild.portfolio.model.UserPreferences
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

sealed interface UserPreferencesAction {
    data class ToggleTheme(val isCurrentlyDark: Boolean) : UserPreferencesAction
    data class SetLanguage(val language: AppLanguage) : UserPreferencesAction
}

class UserPreferencesViewModel(
    private val repository: UserPreferencesRepository,
    initialPreferences: UserPreferences,
) : ViewModel() {
    private val _preferences = MutableStateFlow(value = initialPreferences)
    val preferences: StateFlow<UserPreferences> = _preferences.asStateFlow()

    init {
        viewModelScope.launch {
            repository.preferences.collect { persisted ->
                _preferences.value = persisted
            }
        }
    }

    fun onAction(action: UserPreferencesAction) {
        when (action) {
            is UserPreferencesAction.ToggleTheme -> toggleTheme(isCurrentlyDark = action.isCurrentlyDark)
            is UserPreferencesAction.SetLanguage -> setLanguage(language = action.language)
        }
    }

    private fun toggleTheme(isCurrentlyDark: Boolean) {
        val nextMode = if (isCurrentlyDark) {
            ThemeMode.LIGHT
        } else {
            ThemeMode.DARK
        }

        _preferences.update {
            it.copy(themeMode = nextMode)
        }

        viewModelScope.launch {
            repository.setThemeMode(themeMode = nextMode)
        }
    }

    private fun setLanguage(language: AppLanguage) {
        _preferences.update {
            it.copy(language = language)
        }

        viewModelScope.launch {
            repository.setLanguage(language = language)
        }
    }
}
