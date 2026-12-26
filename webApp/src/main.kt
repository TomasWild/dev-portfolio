package dev.tomaswild.portfolio

import androidx.compose.ui.window.ComposeViewport
import dev.tomaswild.portfolio.config.AppPreferences
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.launch

fun main() {
    val repository = AppPreferences.repository

    MainScope().launch {
        val initialPreferences = repository.loadInitialPreferences()

        ComposeViewport {
            App(
                initialPreferences = initialPreferences,
                preferencesRepository = repository,
            )
        }
    }
}
