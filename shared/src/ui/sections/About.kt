package dev.tomaswild.portfolio.ui.sections

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import dev.tomaswild.portfolio.core.adaptive.ScreenSize
import dev.tomaswild.portfolio.data.content.PortfolioContent
import dev.tomaswild.portfolio.model.Highlight
import dev.tomaswild.portfolio.resources.*
import dev.tomaswild.portfolio.ui.components.SectionHeader
import org.jetbrains.compose.resources.stringResource

@Composable
fun About(
    screenSize: ScreenSize,
    modifier: Modifier = Modifier,
    highlights: List<Highlight> = PortfolioContent.aboutHighlights,
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(
                vertical = when (screenSize) {
                    ScreenSize.COMPACT -> 24.dp
                    ScreenSize.MEDIUM -> 40.dp
                    ScreenSize.EXPANDED -> 56.dp
                },
            ),
        verticalArrangement = Arrangement.spacedBy(space = 32.dp),
    ) {
        SectionHeader(
            title = stringResource(resource = Res.string.about_title),
            eyebrow = stringResource(resource = Res.string.about_eyebrow),
            titleStyle = MaterialTheme.typography.headlineLarge,
            titleFontWeight = null,
        )

        when (screenSize) {
            ScreenSize.COMPACT -> Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(space = 24.dp),
            ) {
                AboutStory(modifier = Modifier.fillMaxWidth())

                AboutHighlights(
                    highlights = highlights,
                    modifier = Modifier.fillMaxWidth(),
                )
            }

            else -> Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(
                    space = if (screenSize == ScreenSize.EXPANDED) {
                        64.dp
                    } else {
                        40.dp
                    },
                ),
                verticalAlignment = Alignment.Top,
            ) {
                AboutStory(modifier = Modifier.weight(weight = 3F))

                AboutHighlights(
                    highlights = highlights,
                    modifier = Modifier.weight(weight = 2F),
                )
            }
        }
    }
}

@Composable
private fun AboutStory(
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(space = 16.dp),
    ) {
        Text(
            text = stringResource(resource = Res.string.about_paragraph_1),
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Justify,
        )

        Text(
            text = stringResource(resource = Res.string.about_paragraph_2),
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Justify,
        )

        Text(
            text = stringResource(resource = Res.string.about_paragraph_3),
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Justify,
        )
    }
}

@Composable
private fun AboutHighlights(
    highlights: List<Highlight>,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(space = 12.dp),
    ) {
        highlights.forEach { (val value, val label) ->
            HighlightCard(
                value = stringResource(resource = value),
                label = stringResource(resource = label),
                modifier = Modifier.fillMaxWidth(),
            )
        }
    }
}

@Composable
private fun HighlightCard(
    value: String,
    label: String,
    modifier: Modifier = Modifier,
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(size = 20.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainer,
        ),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(all = 20.dp),
            verticalArrangement = Arrangement.spacedBy(space = 4.dp),
        ) {
            Text(
                text = value,
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.primary,
            )

            Text(
                text = label,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Justify,
            )
        }
    }
}
