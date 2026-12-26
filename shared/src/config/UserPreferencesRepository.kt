package dev.tomaswild.portfolio.config

import androidx.datastore.core.DataStore
import androidx.datastore.core.DataStoreFactory
import androidx.datastore.core.handlers.ReplaceFileCorruptionHandler
import androidx.datastore.core.okio.WebLocalStorage
import androidx.datastore.preferences.core.*
import dev.tomaswild.portfolio.localization.AppLanguage
import dev.tomaswild.portfolio.localization.detectBrowserLanguage
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.*

interface UserPreferencesRepository {
    val preferences: Flow<UserPreferences>

    suspend fun loadInitialPreferences(): UserPreferences
    suspend fun setThemeMode(themeMode: ThemeMode)
    suspend fun setLanguage(language: AppLanguage)
}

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

object AppPreferences {
    private const val DATA_STORE_NAME = "portfolio_preferences.preferences_pb"

    val repository: UserPreferencesRepository by lazy {
        try {
            DataStoreUserPreferencesRepository(
                dataStore = DataStoreFactory.create(
                    storage = WebLocalStorage(
                        serializer = PreferencesSerializer,
                        name = DATA_STORE_NAME,
                    ),
                    corruptionHandler = ReplaceFileCorruptionHandler { emptyPreferences() },
                ),
            )
        } catch (_: Throwable) {
            InMemoryUserPreferencesRepository(
                initialPreferences = UserPreferences(
                    themeMode = ThemeMode.SYSTEM,
                    language = detectBrowserLanguage(),
                ),
            )
        }
    }
}