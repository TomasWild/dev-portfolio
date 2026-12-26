package dev.tomaswild.portfolio.localization

import androidx.compose.runtime.*
import androidx.compose.ui.text.intl.Locale
import kotlinx.browser.window

enum class AppLanguage(
    val code: String,
    val displayName: String,
) {
    ENGLISH(code = "en", displayName = "English"),
    SPANISH(code = "es", displayName = "Español"),
    CHINESE(code = "zh", displayName = "中文 - 简体"),
}

object AppLocale {
    private val localAppLocale = staticCompositionLocalOf { Locale.current }

    val current: String
        @Composable get() = localAppLocale.current.toString()

    @Composable
    infix fun provides(value: String?): ProvidedValue<*> {
        updateCustomLocale(value?.replace(oldChar = '_', newChar = '-'))

        return localAppLocale.provides(value = Locale.current)
    }
}

@Composable
fun AppEnvironment(
    language: AppLanguage,
    content: @Composable () -> Unit,
) {
    CompositionLocalProvider(value = AppLocale provides language.code) {
        key(language.code) {
            content()
        }
    }
}

fun detectBrowserLanguage(): AppLanguage = try {
    val browser = window.navigator.language.substringBefore(delimiter = '-')

    AppLanguage.entries.firstOrNull { it.code == browser } ?: AppLanguage.ENGLISH
} catch (_: Throwable) {
    AppLanguage.ENGLISH
}

@OptIn(ExperimentalWasmJsInterop::class)
private fun updateCustomLocale(value: String?) {
    js(
        code = """
        if (window.__customLocale !== value) {
            window.__customLocale = value;
            window.dispatchEvent(new Event("languagechange"));
        }
        """
    )
}