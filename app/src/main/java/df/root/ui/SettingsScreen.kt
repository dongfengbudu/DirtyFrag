package df.root.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import df.root.R
import df.root.ThemePalette
import top.yukonga.miuix.kmp.basic.Card
import top.yukonga.miuix.kmp.basic.CardColors
import top.yukonga.miuix.kmp.basic.HorizontalDivider
import top.yukonga.miuix.kmp.basic.SmallTitle
import top.yukonga.miuix.kmp.basic.Text
import top.yukonga.miuix.kmp.preference.RadioButtonPreference
import top.yukonga.miuix.kmp.theme.MiuixTheme

/**
 * The appearance screen.
 *
 * <p>Three choices rather than a switch: "follow the system" is the state most phones want,
 * and a two-state control cannot express it. The bar stays put while the list scrolls, so
 * the way out is always under the thumb, and everything paints from the palette this screen
 * was handed - a selection here is visible immediately, in the list and in the console
 * preview under it.
 */
@Composable
fun SettingsScreen(
    palette: ThemePalette,
    choice: Int,
    onChoiceChanged: (Int) -> Unit,
    onBack: () -> Unit,
) {
    val colors = MiuixTheme.colorScheme

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(colors.background)
            .safeDrawingPadding(),
    ) {
        PageBar(
            title = stringResource(R.string.appearance_title),
            action = stringResource(R.string.appearance_done),
            onAction = onBack,
        )

        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(bottom = 24.dp),
        ) {
            SmallTitle(stringResource(R.string.appearance_theme))

            Card(modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp)) {
                RadioButtonPreference(
                    title = stringResource(R.string.appearance_light),
                    summary = stringResource(R.string.appearance_light_summary),
                    selected = choice == ThemePalette.APPEARANCE_LIGHT,
                    onClick = { onChoiceChanged(ThemePalette.APPEARANCE_LIGHT) },
                )
                RadioButtonPreference(
                    title = stringResource(R.string.appearance_dark),
                    summary = stringResource(R.string.appearance_dark_summary),
                    selected = choice == ThemePalette.APPEARANCE_DARK,
                    onClick = { onChoiceChanged(ThemePalette.APPEARANCE_DARK) },
                )
                RadioButtonPreference(
                    title = stringResource(R.string.appearance_system),
                    summary = stringResource(R.string.appearance_system_summary),
                    selected = choice == ThemePalette.APPEARANCE_SYSTEM,
                    onClick = { onChoiceChanged(ThemePalette.APPEARANCE_SYSTEM) },
                )
            }

            // The console, in the theme on screen. A list of three words does not answer
            // "what will the app look like" - this does, and it repaints with every pick.
            Spacer(Modifier.height(8.dp))
            SmallTitle(stringResource(R.string.appearance_preview))
            Card(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
                insideMargin = PaddingValues(0.dp),
                colors = CardColors(
                    color = Color(palette.surface),
                    contentColor = Color(palette.onSurface),
                ),
            ) {
                ConsolePreview(palette)
            }

            Text(
                text = stringResource(R.string.appearance_behavior),
                modifier = Modifier.padding(start = 28.dp, end = 28.dp, top = 12.dp),
                color = colors.onBackgroundVariant,
                fontSize = 13.sp,
                lineHeight = 18.sp,
            )
        }
    }
}

/**
 * The page bar: a 20sp title, and one text action on the right. The action gets a 48dp
 * square to be pressed in rather than the height of its own word, which is what the old
 * bare [Text] offered - and a role, so a screen reader announces it as a button.
 */
@Composable
private fun PageBar(title: String, action: String, onAction: () -> Unit) {
    val colors = MiuixTheme.colorScheme
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 56.dp)
            .padding(start = 26.dp, end = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            text = title,
            modifier = Modifier.weight(1f),
            color = colors.onBackground,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
        Box(
            modifier = Modifier
                .defaultMinSize(minWidth = 48.dp, minHeight = 48.dp)
                .clip(RoundedCornerShape(12.dp))
                .clickable(role = Role.Button, onClick = onAction),
            contentAlignment = Alignment.Center,
        ) {
            Text(
                text = action,
                color = colors.primary,
                fontSize = 17.sp,
                fontWeight = FontWeight.Medium,
            )
        }
    }
}

/**
 * A miniature of the exploit screen, drawn from the same palette roles the console uses:
 * the toolbar with its title and overflow dots, a card row with a switch, the run pill and
 * the two-step progress track. Nothing here is interactive; it is one picture of the
 * theme, and a screen reader gets one sentence for it instead of seven stray labels.
 */
@Composable
private fun ConsolePreview(palette: ThemePalette) {
    val description = stringResource(
        R.string.appearance_preview_description,
        stringResource(if (palette.dark) R.string.appearance_dark else R.string.appearance_light),
    )
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clearAndSetSemantics { contentDescription = description }
            .padding(horizontal = 14.dp, vertical = 12.dp),
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                Modifier
                    .size(7.dp)
                    .clip(CircleShape)
                    .background(Color(palette.primary)),
            )
            Spacer(Modifier.width(7.dp))
            Text(
                text = stringResource(R.string.app_name),
                modifier = Modifier.weight(1f),
                color = Color(palette.onSurface),
                fontSize = 13.sp,
                fontWeight = FontWeight.SemiBold,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
            // The overflow glyph: three dots, the toolbar's own button.
            Row(horizontalArrangement = Arrangement.spacedBy(2.dp)) {
                repeat(3) {
                    Box(
                        Modifier
                            .size(2.dp)
                            .clip(CircleShape)
                            .background(Color(palette.textSecondary)),
                    )
                }
            }
        }

        HorizontalDivider(
            modifier = Modifier.padding(vertical = 10.dp),
            thickness = 1.dp,
            color = Color(palette.divider),
        )

        Row(verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                Text(
                    text = stringResource(R.string.su_manager),
                    color = Color(palette.onSurface),
                    fontSize = 12.sp,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                Text(
                    text = stringResource(R.string.su_manager_required),
                    color = Color(palette.textSecondary),
                    fontSize = 11.sp,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }
            Spacer(Modifier.width(12.dp))
            PreviewSwitch(on = false, palette = palette)
        }

        Spacer(Modifier.height(12.dp))

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(34.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(Color(palette.pillFill)),
            contentAlignment = Alignment.Center,
        ) {
            Text(
                text = stringResource(R.string.run_exploit),
                color = Color(palette.pillText),
                fontSize = 13.sp,
                fontWeight = FontWeight.SemiBold,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        }

        Spacer(Modifier.height(10.dp))

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(6.dp)
                .clip(RoundedCornerShape(3.dp))
                .background(Color(palette.progressTrack)),
        ) {
            Box(
                Modifier
                    .fillMaxWidth(0.62f)
                    .fillMaxHeight()
                    .background(Color(palette.progressFill)),
            )
        }
    }
}

/** The console's switch, small enough for the preview. Off, like an untouched card. */
@Composable
private fun PreviewSwitch(on: Boolean, palette: ThemePalette) {
    Box(
        modifier = Modifier
            .width(34.dp)
            .height(20.dp)
            .clip(CircleShape)
            .background(Color(if (on) palette.switchOnTrack else palette.switchOffTrack)),
        contentAlignment = if (on) Alignment.CenterEnd else Alignment.CenterStart,
    ) {
        Box(
            Modifier
                .padding(2.dp)
                .size(16.dp)
                .clip(CircleShape)
                .background(Color(if (on) palette.switchOnThumb else palette.switchOffThumb)),
        )
    }
}
