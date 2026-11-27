package df.root.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import df.root.R
import df.root.ThemePalette
import top.yukonga.miuix.kmp.basic.Surface
import top.yukonga.miuix.kmp.basic.Text
import top.yukonga.miuix.kmp.theme.MiuixTheme

/**
 * The appearance screen. Three choices rather than a switch: "follow the system" is the
 * state most phones want, and a two-state switch cannot express it - which is how the
 * first cut ended up dark-only.
 */
@Composable
fun SettingsScreen(
    choice: Int,
    onChoiceChanged: (Int) -> Unit,
    onBack: () -> Unit,
) {
    // Stateless on purpose: the activity owns the choice, because the same value also
    // picks the colour scheme this very screen is drawn in.
    val colors = MiuixTheme.colorScheme

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(colors.background)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = 18.dp),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            Text(
                text = stringResource(R.string.appearance_title),
                color = colors.onBackground,
                fontSize = 24.sp,
            )
            Text(
                text = stringResource(R.string.appearance_done),
                color = colors.primary,
                modifier = Modifier
                    .padding(8.dp)
                    .clickable(onClick = onBack),
            )
        }
        Spacer(Modifier.height(18.dp))

        Surface(
            modifier = Modifier.fillMaxWidth(),
            color = colors.surface,
        ) {
            Column(modifier = Modifier.padding(18.dp)) {
                Text(
                    text = stringResource(R.string.appearance_theme),
                    color = colors.onSurface,
                    fontSize = 18.sp,
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    text = stringResource(R.string.appearance_theme_description),
                    color = colors.onSurfaceVariantSummary,
                    fontSize = 14.sp,
                )
            }
        }

        Spacer(Modifier.height(12.dp))

        ChoiceRow(
            label = stringResource(R.string.appearance_system),
            selected = choice == ThemePalette.APPEARANCE_SYSTEM,
            onClick = { onChoiceChanged(ThemePalette.APPEARANCE_SYSTEM) },
        )
        Spacer(Modifier.height(8.dp))
        ChoiceRow(
            label = stringResource(R.string.appearance_light),
            selected = choice == ThemePalette.APPEARANCE_LIGHT,
            onClick = { onChoiceChanged(ThemePalette.APPEARANCE_LIGHT) },
        )
        Spacer(Modifier.height(8.dp))
        ChoiceRow(
            label = stringResource(R.string.appearance_dark),
            selected = choice == ThemePalette.APPEARANCE_DARK,
            onClick = { onChoiceChanged(ThemePalette.APPEARANCE_DARK) },
        )

        Spacer(Modifier.height(16.dp))
        Text(
            text = stringResource(R.string.appearance_behavior),
            color = colors.onSurfaceVariantSummary,
            fontSize = 13.sp,
            modifier = Modifier.padding(horizontal = 4.dp),
        )
    }
}

/** One selectable appearance: a card that lights up its accent when it is the choice. */
@Composable
private fun ChoiceRow(label: String, selected: Boolean, onClick: () -> Unit) {
    val colors = MiuixTheme.colorScheme
    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = if (selected) colors.primaryContainer else colors.surface,
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clickable(onClick = onClick)
                .padding(horizontal = 18.dp, vertical = 16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            Text(
                text = label,
                color = if (selected) colors.onPrimaryContainer else colors.onSurface,
                fontSize = 16.sp,
            )
            if (selected) {
                Text(
                    text = "✓",
                    color = colors.onPrimaryContainer,
                    fontSize = 16.sp,
                )
            }
        }
    }
}
