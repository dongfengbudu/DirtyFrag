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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.ui.input.nestedscroll.nestedScroll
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
import top.yukonga.miuix.kmp.basic.MiuixScrollBehavior
import top.yukonga.miuix.kmp.basic.Scaffold
import top.yukonga.miuix.kmp.basic.SmallTitle
import top.yukonga.miuix.kmp.basic.Text
import top.yukonga.miuix.kmp.basic.TopAppBar
import top.yukonga.miuix.kmp.preference.RadioButtonPreference
import top.yukonga.miuix.kmp.theme.MiuixTheme
import top.yukonga.miuix.kmp.utils.overScrollVertical
import top.yukonga.miuix.kmp.utils.scrollEndHaptic

@Composable
fun SettingsScreen(
    palette: ThemePalette,
    choice: Int,
    onChoiceChanged: (Int) -> Unit,
    onBack: () -> Unit,
) {
    val colors = MiuixTheme.colorScheme
    val scrollBehavior = MiuixScrollBehavior()

    Scaffold(
        containerColor = colors.background,
        topBar = {
            TopAppBar(
                title = stringResource(R.string.appearance_title),
                titleColor = colors.onBackground,
                color = colors.background,
                actions = {
                    Box(
                        modifier = Modifier
                            .defaultMinSize(minWidth = 48.dp, minHeight = 48.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .clickable(role = Role.Button, onClick = onBack),
                        contentAlignment = Alignment.Center,
                    ) {
                        Text(
                            text = stringResource(R.string.appearance_done),
                            color = colors.primary,
                            fontSize = 17.sp,
                            fontWeight = FontWeight.Medium,
                        )
                    }
                },
                scrollBehavior = scrollBehavior,
            )
        },
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .overScrollVertical()
                .scrollEndHaptic()
                .nestedScroll(scrollBehavior.nestedScrollConnection),
            contentPadding = PaddingValues(
                top = paddingValues.calculateTopPadding() + 12.dp,
                bottom = paddingValues.calculateBottomPadding() + 12.dp,
            ),
            overscrollEffect = null,
        ) {
            appearanceChoices(choice, onChoiceChanged)

            item { SmallTitle(stringResource(R.string.appearance_preview)) }
            item {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp)
                        .padding(bottom = 12.dp),
                    insideMargin = PaddingValues(0.dp),
                    colors = CardColors(
                        color = Color(palette.surface),
                        contentColor = Color(palette.onSurface),
                    ),
                ) {
                    ConsolePreview(palette)
                }
            }
            item {
                Text(
                    text = stringResource(R.string.appearance_behavior),
                    modifier = Modifier.padding(start = 28.dp, end = 28.dp, top = 4.dp),
                    color = colors.onBackgroundVariant,
                    fontSize = 13.sp,
                    lineHeight = 18.sp,
                )
            }
        }
    }
}

private fun LazyListScope.appearanceChoices(
    choice: Int,
    onChoiceChanged: (Int) -> Unit,
) {
    item { SmallTitle(stringResource(R.string.appearance_theme)) }
    item {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp)
                .padding(bottom = 12.dp),
        ) {
            RadioButtonPreference(
                title = stringResource(R.string.appearance_light),
                summary = stringResource(R.string.appearance_light_summary),
                selected = choice == ThemePalette.APPEARANCE_LIGHT,
                onClick = { onChoiceChanged(ThemePalette.APPEARANCE_LIGHT) },
            )
            HorizontalDivider(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
            )
            RadioButtonPreference(
                title = stringResource(R.string.appearance_dark),
                summary = stringResource(R.string.appearance_dark_summary),
                selected = choice == ThemePalette.APPEARANCE_DARK,
                onClick = { onChoiceChanged(ThemePalette.APPEARANCE_DARK) },
            )
            HorizontalDivider(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
            )
            RadioButtonPreference(
                title = stringResource(R.string.appearance_system),
                summary = stringResource(R.string.appearance_system_summary),
                selected = choice == ThemePalette.APPEARANCE_SYSTEM,
                onClick = { onChoiceChanged(ThemePalette.APPEARANCE_SYSTEM) },
            )
        }
    }
}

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
