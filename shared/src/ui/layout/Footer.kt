package dev.tomaswild.portfolio.ui.layout

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import dev.tomaswild.portfolio.core.adaptive.ScreenSize
import dev.tomaswild.portfolio.core.navigation.NavSection
import dev.tomaswild.portfolio.data.content.PortfolioContent
import dev.tomaswild.portfolio.model.SocialLink
import dev.tomaswild.portfolio.resources.Res
import dev.tomaswild.portfolio.resources.footer_copyright
import dev.tomaswild.portfolio.ui.components.SocialLinkButtons
import kotlinx.datetime.TimeZone
import kotlinx.datetime.todayIn
import org.jetbrains.compose.resources.stringResource
import kotlin.time.Clock

@Composable
fun Footer(
    screenSize: ScreenSize,
    onNavigate: (NavSection) -> Unit,
    modifier: Modifier = Modifier,
    logo: String = PortfolioContent.BRAND_LOGO,
    socialLinks: List<SocialLink> = PortfolioContent.socialLinks,
) {
    val currentYear = Clock.System
        .todayIn(TimeZone.currentSystemDefault())
        .year

    val copyright = stringResource(resource = Res.string.footer_copyright, currentYear)

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(space = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

        when (screenSize) {
            ScreenSize.COMPACT -> Column(
                verticalArrangement = Arrangement.spacedBy(space = 8.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                SocialLinkButtons(
                    links = socialLinks,
                    iconSize = 20.dp,
                    spacing = 4.dp,
                )

                FooterNavigation(onNavigate = onNavigate)

                FooterInfo(
                    logo = logo,
                    copyright = copyright,
                    centered = true,
                )
            }

            ScreenSize.MEDIUM -> Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(space = 16.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                FooterInfo(
                    logo = logo,
                    copyright = copyright,
                    centered = false,
                    modifier = Modifier.weight(weight = 1F),
                )

                FooterNavigation(
                    onNavigate = onNavigate,
                    modifier = Modifier.weight(weight = 1F),
                )

                SocialLinkButtons(
                    links = socialLinks,
                    iconSize = 20.dp,
                    spacing = 4.dp,
                )
            }

            else -> Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                FooterInfo(
                    logo = logo,
                    copyright = copyright,
                    centered = false,
                )

                FooterNavigation(onNavigate = onNavigate)

                SocialLinkButtons(
                    links = socialLinks,
                    iconSize = 20.dp,
                    spacing = 4.dp,
                )
            }
        }
    }
}

@Composable
private fun FooterInfo(
    logo: String,
    copyright: String,
    centered: Boolean,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(space = 4.dp),
        horizontalAlignment = if (centered) {
            Alignment.CenterHorizontally
        } else {
            Alignment.Start
        },
    ) {
        Text(
            text = logo,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurface,
        )

        Text(
            text = copyright,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = if (centered) {
                TextAlign.Center
            } else {
                TextAlign.Start
            },
        )
    }
}

@Composable
private fun FooterNavigation(
    onNavigate: (NavSection) -> Unit,
    modifier: Modifier = Modifier,
) {
    FlowRow(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(
            space = 8.dp,
            alignment = Alignment.CenterHorizontally,
        ),
        verticalArrangement = Arrangement.spacedBy(space = 4.dp),
    ) {
        NavSection.entries
            .filter { section -> section != NavSection.HOME }
            .forEach { section ->
                Text(
                    text = stringResource(resource = section.label),
                    modifier = Modifier
                        .clip(shape = MaterialTheme.shapes.small)
                        .clickable(role = Role.Button) {
                            onNavigate(section)
                        }
                        .padding(
                            horizontal = 8.dp,
                            vertical = 4.dp,
                        ),
                    style = MaterialTheme.typography.bodyMedium,
                )
            }
    }
}
