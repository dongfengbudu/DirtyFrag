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
import top.yukonga.miuix.kmp.basic.Card
import top.yukonga.miuix.kmp.basic.Text
import top.yukonga.miuix.kmp.preference.RadioButtonPreference
import top.yukonga.miuix.kmp.theme.MiuixTheme

/**
 * The appearance screen, built from Miuix's own components rather than laid out by hand:
 * a [Card] at CardDefaults.CornerRadius (16dp squircle) holding [RadioButtonPreference]
 * rows, which bring BasicComponentDefaults.InsideMargin (16dp) and the type ramp -
 * headline1 17sp for a row's title, body2 14sp for its summary - with them.
 *
 * <p>Three choices rather than a switch: "follow the system" is the state most phones want,
 * and a two-state control cannot express it. That is how the first cut ended up dark-only.
 */
@Composable
fun SettingsScreen(
    choice: Int,
    onChoiceChanged: (Int) -> Unit,
    onBack: () -> Unit,
) {
    val colors = MiuixTheme.colorScheme

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(colors.background)
            .verticalScroll(rememberScrollState())
            .padding(bottom = 24.dp),
    ) {
        // The header: a page title at TextStyles.title3 (20sp), with the dismiss action
        // set in the accent the way a Miuix bar sets its action.
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 26.dp, end = 16.dp, top = 20.dp, bottom = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            Text(
                text = stringResource(R.string.appearance_title),
                color = colors.onBackground,
                fontSize = 20.sp,
            )
            Text(
                text = stringResource(R.string.appearance_done),
                color = colors.primary,
                fontSize = 17.sp,
                modifier = Modifier
                    .clickable(onClick = onBack)
                    .padding(horizontal = 8.dp, vertical = 4.dp),
            )
        }

        // SmallTitleDefaults.InsideMargin: a group label sits 28dp in, 8dp down.
        Text(
            text = stringResource(R.string.appearance_theme),
            color = colors.onBackgroundVariant,
            fontSize = 13.sp,
            modifier = Modifier.padding(start = 28.dp, end = 28.dp, top = 8.dp, bottom = 8.dp),
        )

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

        Spacer(Modifier.height(12.dp))
        Text(
            text = stringResource(R.string.appearance_behavior),
            color = colors.onBackgroundVariant,
            fontSize = 13.sp,
            modifier = Modifier.padding(horizontal = 20.dp),
        )
    }
}
