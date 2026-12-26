package dev.tomaswild.portfolio

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFontFamilyResolver
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import dev.tomaswild.portfolio.adaptive.ScreenSize
import dev.tomaswild.portfolio.adaptive.currentScreenSize
import dev.tomaswild.portfolio.config.*
import dev.tomaswild.portfolio.layout.Footer
import dev.tomaswild.portfolio.layout.Navbar
import dev.tomaswild.portfolio.localization.AppEnvironment
import dev.tomaswild.portfolio.localization.AppLanguage
import dev.tomaswild.portfolio.navigation.NavSection
import dev.tomaswild.portfolio.navigation.listIndex
import dev.tomaswild.portfolio.resources.NotoSansSC_VariableFont_wght
import dev.tomaswild.portfolio.resources.Res
import dev.tomaswild.portfolio.resources.hero_cv_download_error
import dev.tomaswild.portfolio.section.*
import dev.tomaswild.portfolio.ui.theme.AppTheme
import io.github.vinceglb.filekit.FileKit
import io.github.vinceglb.filekit.download
import kotlinx.coroutines.launch
import org.jetbrains.compose.reload.DevelopmentEntryPoint
import org.jetbrains.compose.resources.preloadFont
import org.jetbrains.compose.resources.stringResource
import kotlin.coroutines.cancellation.CancellationException

@Composable
@Preview
@DevelopmentEntryPoint
fun App(
    initialPreferences: UserPreferences = UserPreferences(),
    preferencesRepository: UserPreferencesRepository = remember(key1 = initialPreferences) {
        InMemoryUserPreferencesRepository(initialPreferences = initialPreferences)
    },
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
    val (themeMode, language) = preferencesViewModel.preferences.collectAsStateWithLifecycle().value
    val isDarkTheme = themeMode.resolveIsDark()
    val snackbarHostState = remember { SnackbarHostState() }
    var isDownloadingCv by remember { mutableStateOf(value = false) }

    AppTheme(
        darkTheme = isDarkTheme,
    ) {
        AppEnvironment(
            language = language,
        ) {
            val screenSize = currentScreenSize()
            val horizontalPadding = when (screenSize) {
                ScreenSize.COMPACT -> 16.dp
                ScreenSize.MEDIUM -> 32.dp
                ScreenSize.EXPANDED -> 48.dp
            }

            val listState = rememberLazyListState()
            val scope = rememberCoroutineScope()
            val cvDownloadErrorMessage = stringResource(resource = Res.string.hero_cv_download_error)

            val scrollToSection: (NavSection) -> Unit = { section ->
                section.listIndex().let { index ->
                    scope.launch { listState.animateScrollToItem(index = index) }
                }
            }

            val cvFileName: String? = when (language) {
                AppLanguage.ENGLISH -> "Tomas_Wild_CV_en.pdf"
                AppLanguage.SPANISH -> "Tomas_Wild_CV_es.pdf"
                else -> null
            }

            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.TopCenter,
            ) {
                LazyColumn(
                    modifier = Modifier
                        .widthIn(max = 1100.dp)
                        .fillMaxSize(),
                    state = listState,
                    contentPadding = PaddingValues(
                        start = horizontalPadding,
                        end = horizontalPadding,
                        top = when (screenSize) {
                            ScreenSize.MEDIUM -> 24.dp + 120.dp + 24.dp
                            else -> 24.dp + 64.dp + 24.dp
                        },
                        bottom = 24.dp,
                    ),
                    verticalArrangement = Arrangement.spacedBy(space = 24.dp),
                ) {
                    item {
                        Hero(
                            screenSize = screenSize,
                            onContactClick = { scrollToSection(NavSection.CONTACT) },
                            isDownloadCvEnabled = cvFileName != null,
                            isDownloadingCv = isDownloadingCv,
                            onDownloadCvClick = {
                                val fileName = cvFileName ?: return@Hero

                                if (isDownloadingCv) {
                                    return@Hero
                                }

                                scope.launch {
                                    isDownloadingCv = true

                                    try {
                                        val bytes = Res.readBytes(path = "files/$fileName")

                                        FileKit.download(
                                            bytes = bytes,
                                            fileName = fileName,
                                        )
                                    } catch (e: CancellationException) {
                                        throw e
                                    } catch (_: Throwable) {
                                        snackbarHostState.showSnackbar(
                                            message = cvDownloadErrorMessage,
                                        )
                                    } finally {
                                        isDownloadingCv = false
                                    }
                                }
                            },
                        )
                    }

                    item {
                        About(screenSize = screenSize)
                    }

                    item {
                        Experience(screenSize = screenSize)
                    }

                    item {
                        Projects(screenSize = screenSize)
                    }

                    item {
                        Contact(
                            screenSize = screenSize,
                            onSendClick = { /* TODO */ },
                        )
                    }

                    item {
                        Footer(
                            screenSize = screenSize,
                            onNavigate = scrollToSection,
                        )
                    }
                }

                Column(
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(color = MaterialTheme.colorScheme.background)
                            .safeContentPadding(),
                        contentAlignment = Alignment.TopCenter,
                    ) {
                        Navbar(
                            modifier = Modifier
                                .widthIn(max = 1100.dp)
                                .fillMaxWidth()
                                .padding(
                                    horizontal = horizontalPadding,
                                    vertical = 24.dp,
                                ),
                            screenSize = screenSize,
                            isDarkTheme = isDarkTheme,
                            language = language,
                            onItemClick = scrollToSection,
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
                        )
                    }

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(height = 24.dp)
                            .background(
                                brush = Brush.verticalGradient(
                                    colors = listOf(MaterialTheme.colorScheme.background, Color.Transparent),
                                ),
                            ),
                    )
                }

                SnackbarHost(
                    hostState = snackbarHostState,
                    modifier = Modifier
                        .align(alignment = Alignment.BottomCenter)
                        .padding(
                            horizontal = horizontalPadding,
                            vertical = 24.dp,
                        )
                        .safeContentPadding(),
                )
            }
        }
    }
}
