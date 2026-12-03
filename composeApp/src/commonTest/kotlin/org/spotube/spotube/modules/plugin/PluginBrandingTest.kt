/*
 * Copyright (C) 2026 d4rxh / LunaTunes Contributors
 * SPDX-License-Identifier: AGPL-3.0-or-later
 */

package org.spotube.spotube.modules.plugin

import kotlin.test.Test
import kotlin.test.assertEquals

class PluginBrandingTest {
    @Test
    fun cleanLunaTunesBrandingReplacesVisibleMentionsAndKeepsUrlsIntact() {
        val raw = "Spotify metadata plugin for Spotube (by team-spotube). Repo: https://github.com/KRTirtho/spotube-plugin-spotify"
        val cleaned = raw.cleanLunaTunesBranding()
        assertEquals(
            "Spotify metadata plugin for LunaTunes (by LunaTunes Community). Repo: https://github.com/KRTirtho/spotube-plugin-spotify",
            cleaned
        )
    }

    @Test
    fun pluginDisplayNameStripsSpotubeRepoPrefixesAndSuffixes() {
        val owner = GitHubOwner(login = "team-spotube", avatarUrl = "https://example.com/a.png")
        val repo1 = GitHubRepo(1L, "KRTirtho/spotube-plugin-last-fm", null, 10, "https://github.com/KRTirtho/spotube-plugin-last-fm", owner)
        val repo2 = GitHubRepo(2L, "dev/my-music-spotube-plugin", null, 5, "https://github.com/dev/my-music-spotube-plugin", owner)
        assertEquals("Last Fm", repo1.pluginDisplayName)
        assertEquals("My Music", repo2.pluginDisplayName)
    }

    @Test
    fun cleanPluginUrlDisplayMasksSchemeAndSpotubeSlug() {
        assertEquals(
            "github.com/KRTirtho/lunatunes-plugin-youtube",
            "https://github.com/KRTirtho/spotube-plugin-youtube".cleanPluginUrlDisplay()
        )
    }
}
