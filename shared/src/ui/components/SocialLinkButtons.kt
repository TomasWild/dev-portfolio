package dev.tomaswild.portfolio.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import dev.tomaswild.portfolio.data.content.PortfolioContent
import dev.tomaswild.portfolio.model.SocialLink
import org.jetbrains.compose.resources.painterResource

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SocialLinkButtons(
    modifier: Modifier = Modifier,
    links: List<SocialLink> = PortfolioContent.socialLinks,
    iconSize: Dp = 24.dp,
    spacing: Dp = 4.dp,
) {
    val uriHandler = LocalUriHandler.current

    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(space = spacing),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        links.forEach { (val label, val url, val icon) ->
            TooltipBox(
                positionProvider = TooltipDefaults.rememberTooltipPositionProvider(
                    positioning = TooltipAnchorPosition.Below,
                ),
                tooltip = {
                    PlainTooltip {
                        Text(text = label)
                    }
                },
                state = rememberTooltipState(),
            ) {
                IconButton(
                    onClick = {
                        uriHandler.openUri(uri = url)
                    },
                ) {
                    Icon(
                        painter = painterResource(resource = icon),
                        contentDescription = label,
                        modifier = Modifier.size(size = iconSize),
                    )
                }
            }
        }
    }
}
