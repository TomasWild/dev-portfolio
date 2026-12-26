package dev.tomaswild.portfolio

import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.*
import androidx.compose.ui.platform.LocalFontFamilyResolver
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import dev.tomaswild.portfolio.core.adaptive.currentScreenSize
import dev.tomaswild.portfolio.core.localization.AppEnvironment
import dev.tomaswild.portfolio.data.content.PortfolioContent
import dev.tomaswild.portfolio.data.cv.CvDownloader
import dev.tomaswild.portfolio.data.cv.ResourceCvDownloader
import dev.tomaswild.portfolio.data.preferences.InMemoryUserPreferencesRepository
import dev.tomaswild.portfolio.data.preferences.UserPreferencesRepository
import dev.tomaswild.portfolio.model.UserPreferences
import dev.tomaswild.portfolio.presentation.cv.CvDownloadEvent
import dev.tomaswild.portfolio.presentation.cv.CvDownloadViewModel
import dev.tomaswild.portfolio.presentation.preferences.UserPreferencesAction
import dev.tomaswild.portfolio.presentation.preferences.UserPreferencesViewModel
import dev.tomaswild.portfolio.resources.NotoSansSC_VariableFont_wght
import dev.tomaswild.portfolio.resources.Res
import dev.tomaswild.portfolio.resources.hero_cv_download_error
import dev.tomaswild.portfolio.ui.PortfolioScreen
import dev.tomaswild.portfolio.ui.theme.AppTheme
import dev.tomaswild.portfolio.ui.theme.resolveIsDark
import org.jetbrains.compose.reload.DevelopmentEntryPoint
import org.jetbrains.compose.resources.preloadFont
import org.jetbrains.compose.resources.stringResource

@Composable
@Preview
@DevelopmentEntryPoint
fun App(
    initialPreferences: UserPreferences = UserPreferences(),
    preferencesRepository: UserPreferencesRepository = remember(key1 = initialPreferences) {
        InMemoryUserPreferencesRepository(initialPreferences = initialPreferences)
    },
    cvDownloader: CvDownloader = remember { ResourceCvDownloader() },
) {
    val fontFamilyResolver = LocalFontFamilyResolver.current
    val font by preloadFont(resource = Res.font.NotoSansSC_VariableFont_wght)

    LaunchedEffect(key1 = font) {
        font?.let {
            fontFamilyResolver.preload(
                fontFamily = FontFamily(it),
            )
        }
    }

    val preferencesViewModel: UserPreferencesViewModel = viewModel {
        UserPreferencesViewModel(
            repository = preferencesRepository,
            initialPreferences = initialPreferences,
        )
    }
    val cvDownloadViewModel: CvDownloadViewModel = viewModel {
        CvDownloadViewModel(cvDownloader = cvDownloader)
    }

    val (themeMode, language) = preferencesViewModel.preferences.collectAsStateWithLifecycle().value
    val cvDownloadState by cvDownloadViewModel.uiState.collectAsStateWithLifecycle()
    val isDarkTheme = themeMode.resolveIsDark()
    val snackbarHostState = remember { SnackbarHostState() }

    AppTheme(
        darkTheme = isDarkTheme,
    ) {
        AppEnvironment(
            language = language,
        ) {
            val cvDownloadErrorMessage by rememberUpdatedState(
                newValue = stringResource(resource = Res.string.hero_cv_download_error),
            )

            LaunchedEffect(key1 = cvDownloadViewModel) {
                cvDownloadViewModel.events.collect { event ->
                    when (event) {
                        CvDownloadEvent.DownloadFailed -> {
                            snackbarHostState.showSnackbar(message = cvDownloadErrorMessage)
                        }
                    }
                }
            }

            PortfolioScreen(
                screenSize = currentScreenSize(),
                isDarkTheme = isDarkTheme,
                language = language,
                isDownloadCvEnabled = PortfolioContent.cvFileName(language = language) != null,
                isDownloadingCv = cvDownloadState.isDownloading,
                snackbarHostState = snackbarHostState,
                onToggleTheme = {
                    preferencesViewModel.onAction(
                        action = UserPreferencesAction.ToggleTheme(isCurrentlyDark = isDarkTheme),
                    )
                },
                onLanguageChange = {
                    preferencesViewModel.onAction(
                        action = UserPreferencesAction.SetLanguage(language = it),
                    )
                },
                onDownloadCvClick = {
                    cvDownloadViewModel.downloadCv(language = language)
                },
                onContactSendClick = { /* TODO */ },
            )
        }
    }
}
