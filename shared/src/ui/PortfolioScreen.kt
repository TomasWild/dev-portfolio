package dev.tomaswild.portfolio.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import dev.tomaswild.portfolio.core.adaptive.ScreenSize
import dev.tomaswild.portfolio.core.navigation.NavSection
import dev.tomaswild.portfolio.core.navigation.listIndex
import dev.tomaswild.portfolio.model.AppLanguage
import dev.tomaswild.portfolio.ui.layout.Footer
import dev.tomaswild.portfolio.ui.layout.Navbar
import dev.tomaswild.portfolio.ui.sections.*
import kotlinx.coroutines.launch

@Composable
fun PortfolioScreen(
    screenSize: ScreenSize,
    isDarkTheme: Boolean,
    language: AppLanguage,
    isDownloadCvEnabled: Boolean,
    isDownloadingCv: Boolean,
    snackbarHostState: SnackbarHostState,
    onToggleTheme: () -> Unit,
    onLanguageChange: (AppLanguage) -> Unit,
    onDownloadCvClick: () -> Unit,
    onContactSendClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val horizontalPadding = when (screenSize) {
        ScreenSize.COMPACT -> 16.dp
        ScreenSize.MEDIUM -> 32.dp
        ScreenSize.EXPANDED -> 48.dp
    }

    val listState = rememberLazyListState()
    val scope = rememberCoroutineScope()

    val scrollToSection: (NavSection) -> Unit = { section ->
        section.listIndex().let { index ->
            scope.launch {
                listState.animateScrollToItem(index = index)
            }
        }
    }

    Box(
        modifier = modifier.fillMaxSize(),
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
                    isDownloadCvEnabled = isDownloadCvEnabled,
                    isDownloadingCv = isDownloadingCv,
                    onDownloadCvClick = onDownloadCvClick,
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
                    onSendClick = onContactSendClick,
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
                    onToggleTheme = onToggleTheme,
                    onLanguageChange = onLanguageChange,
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
