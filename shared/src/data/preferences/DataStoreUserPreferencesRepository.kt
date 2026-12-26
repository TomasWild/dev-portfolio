package dev.tomaswild.portfolio.data.preferences

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.core.stringPreferencesKey
import dev.tomaswild.portfolio.core.localization.detectBrowserLanguage
import dev.tomaswild.portfolio.model.AppLanguage
import dev.tomaswild.portfolio.model.ThemeMode
import dev.tomaswild.portfolio.model.UserPreferences
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map

class DataStoreUserPreferencesRepository(
    private val dataStore: DataStore<Preferences>,
    private val defaultLanguageProvider: () -> AppLanguage = ::detectBrowserLanguage,
) : UserPreferencesRepository {
    private companion object {
        val KEY_THEME_MODE = stringPreferencesKey(name = "theme_mode")
        val KEY_LANGUAGE = stringPreferencesKey(name = "language")
    }

    override val preferences: Flow<UserPreferences> = dataStore.data
        .catch { exception ->
            if (exception is CancellationException) {
                throw exception
            }

            emit(value = emptyPreferences())
        }
        .map { prefs -> prefs.toUserPreferences() }

    override suspend fun loadInitialPreferences(): UserPreferences = try {
        preferences.first()
    } catch (e: CancellationException) {
        throw e
    } catch (_: Throwable) {
        UserPreferences(
            themeMode = ThemeMode.SYSTEM,
            language = defaultLanguageProvider(),
        )
    }

    override suspend fun setThemeMode(themeMode: ThemeMode) {
        try {
            dataStore.edit { prefs ->
                prefs[KEY_THEME_MODE] = themeMode.name
            }
        } catch (e: CancellationException) {
            throw e
        } catch (_: Throwable) {
        }
    }

    override suspend fun setLanguage(language: AppLanguage) {
        try {
            dataStore.edit { prefs ->
                prefs[KEY_LANGUAGE] = language.code
            }
        } catch (e: CancellationException) {
            throw e
        } catch (_: Throwable) {
        }
    }

    private fun Preferences.toUserPreferences(): UserPreferences {
        val storedThemeMode = this[KEY_THEME_MODE]
        val themeMode = ThemeMode.entries.firstOrNull { it.name == storedThemeMode }
            ?: ThemeMode.SYSTEM

        val storedLanguage = this[KEY_LANGUAGE]
        val language = AppLanguage.entries.firstOrNull { it.code == storedLanguage }
            ?: defaultLanguageProvider()

        return UserPreferences(
            themeMode = themeMode,
            language = language,
        )
    }
}
