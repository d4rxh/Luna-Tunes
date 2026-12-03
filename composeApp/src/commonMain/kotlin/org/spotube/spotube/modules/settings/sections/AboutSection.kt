/*
 * Copyright (C) 2026 d4rxh / LunaTunes Contributors
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU Affero General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU Affero General Public License for more details.
 *
 * You should have received a copy of the GNU Affero General Public License
 * along with this program.  If not, see <https://www.gnu.org/licenses/>.
 */

package org.spotube.spotube.modules.settings.sections

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.composeunstyled.Text
import org.jetbrains.compose.resources.stringResource
import org.spotube.spotube.AppBuildInfo
import org.spotube.spotube.core.ui.component.LunaTunesBrandMark
import org.spotube.spotube.core.ui.theming.AppTheme
import org.spotube.spotube.getPlatform
import org.spotube.spotube.modules.settings.components.SettingCardItem
import org.spotube.spotube.openUrlInBrowser
import org.spotube.spotube.resources.iconsax.CarbonGithubLogo
import org.spotube.spotube.resources.iconsax.Iconsax
import org.spotube.spotube.resources.iconsax.IconsaxDirectboxReceive
import org.spotube.spotube.resources.iconsax.IconsaxDocumentText
import org.spotube.spotube.resources.iconsax.IconsaxHeart2
import org.spotube.spotube.resources.iconsax.IconsaxInformation
import spotube.composeapp.generated.resources.Res
import spotube.composeapp.generated.resources.about_license_subtitle
import spotube.composeapp.generated.resources.about_license_title
import spotube.composeapp.generated.resources.about_privacy_subtitle
import spotube.composeapp.generated.resources.about_privacy_title
import spotube.composeapp.generated.resources.about_releases_subtitle
import spotube.composeapp.generated.resources.about_releases_title
import spotube.composeapp.generated.resources.about_source_subtitle
import spotube.composeapp.generated.resources.about_source_title
import spotube.composeapp.generated.resources.about_tagline
import spotube.composeapp.generated.resources.about_version_subtitle
import spotube.composeapp.generated.resources.about_version_title
import spotube.composeapp.generated.resources.settings_section_about

/** About card in Settings: app identity, runtime version, source repo, releases, privacy & license. */
internal fun LazyListScope.aboutSection(includeHeader: Boolean = true) {
    if (includeHeader) {
        settingsSectionHeader(Res.string.settings_section_about)
    }
    settingsSectionCard(
        items = listOf(
            {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 14.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                    LunaTunesBrandMark(iconSize = 34.dp, fontSize = 22.sp)
                    Text(
                        text = stringResource(Res.string.about_tagline),
                        style = AppTheme.typography.bodySmall,
                        color = AppTheme.colors.onSurfaceVariant,
                    )
                }
            },
            {
                val platformName = remember { getPlatform().name }
                SettingCardItem(
                    title = stringResource(Res.string.about_version_title),
                    subtitle = stringResource(
                        Res.string.about_version_subtitle,
                        AppBuildInfo.VERSION,
                        AppBuildInfo.BUILD_NUMBER,
                        platformName,
                    ),
                    icon = {
                        SettingsItemIcon(
                            imageVector = Iconsax.IconsaxInformation,
                            contentDescription = stringResource(Res.string.about_version_title),
                        )
                    },
                    onClick = { openUrlInBrowser("${AppBuildInfo.REPOSITORY_URL}/releases") },
                )
            },
            {
                SettingCardItem(
                    title = stringResource(Res.string.about_source_title),
                    subtitle = stringResource(Res.string.about_source_subtitle),
                    icon = {
                        SettingsItemIcon(
                            imageVector = Iconsax.CarbonGithubLogo,
                            contentDescription = stringResource(Res.string.about_source_title),
                        )
                    },
                    onClick = { openUrlInBrowser(AppBuildInfo.REPOSITORY_URL) },
                )
            },
            {
                SettingCardItem(
                    title = stringResource(Res.string.about_releases_title),
                    subtitle = stringResource(Res.string.about_releases_subtitle),
                    icon = {
                        SettingsItemIcon(
                            imageVector = Iconsax.IconsaxDirectboxReceive,
                            contentDescription = stringResource(Res.string.about_releases_title),
                        )
                    },
                    onClick = { openUrlInBrowser("${AppBuildInfo.REPOSITORY_URL}/releases/latest") },
                )
            },
            {
                SettingCardItem(
                    title = stringResource(Res.string.about_privacy_title),
                    subtitle = stringResource(Res.string.about_privacy_subtitle),
                    icon = {
                        SettingsItemIcon(
                            imageVector = Iconsax.IconsaxHeart2,
                            contentDescription = stringResource(Res.string.about_privacy_title),
                        )
                    },
                    onClick = { openUrlInBrowser("${AppBuildInfo.REPOSITORY_URL}/blob/main/PRIVACY_POLICY.md") },
                )
            },
            {
                SettingCardItem(
                    title = stringResource(Res.string.about_license_title),
                    subtitle = stringResource(Res.string.about_license_subtitle),
                    icon = {
                        SettingsItemIcon(
                            imageVector = Iconsax.IconsaxDocumentText,
                            contentDescription = stringResource(Res.string.about_license_title),
                        )
                    },
                    onClick = { openUrlInBrowser("${AppBuildInfo.REPOSITORY_URL}/blob/main/LICENSE") },
                )
            },
        ),
    )
}
