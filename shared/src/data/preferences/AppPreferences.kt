package dev.tomaswild.portfolio.data.preferences

import androidx.datastore.core.DataStoreFactory
import androidx.datastore.core.handlers.ReplaceFileCorruptionHandler
import androidx.datastore.core.okio.WebLocalStorage
import androidx.datastore.preferences.core.PreferencesSerializer
import androidx.datastore.preferences.core.emptyPreferences
import dev.tomaswild.portfolio.core.localization.detectBrowserLanguage
import dev.tomaswild.portfolio.model.ThemeMode
import dev.tomaswild.portfolio.model.UserPreferences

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
