/*
 * Copyright (C) 2026 Kingkor Roy Tirtho and Spotube Contributors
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

package org.spotube.spotube.core.ui.component

import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.composeunstyled.Text
import org.jetbrains.compose.resources.painterResource
import org.spotube.spotube.core.ui.theming.AppTheme
import spotube.composeapp.generated.resources.Res
import spotube.composeapp.generated.resources.spotube_logo

/** Renders the LunaTunes emblem next to the two-tone white and sky-blue wordmark. */
@Composable
fun LunaTunesBrandMark(
    modifier: Modifier = Modifier,
    showIcon: Boolean = true,
    iconSize: Dp = 30.dp,
    fontSize: TextUnit = 24.sp,
) {
    val colors = AppTheme.colors
    val cornerRadius = (iconSize * 0.24f)
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        if (showIcon) {
            val shape = RoundedCornerShape(cornerRadius)
            Image(
                painter = painterResource(Res.drawable.spotube_logo),
                contentDescription = "LunaTunes",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(iconSize)
                    .clip(shape)
                    .border(1.dp, colors.primary.copy(alpha = 0.65f), shape),
            )
        }
        Text(
            text = buildAnnotatedString {
                withStyle(SpanStyle(color = colors.onSurface, fontWeight = FontWeight.Bold)) {
                    append("Luna")
                }
                withStyle(SpanStyle(color = colors.primary, fontWeight = FontWeight.ExtraBold)) {
                    append("Tunes")
                }
            },
            style = AppTheme.typography.titleLarge.copy(
                fontFamily = FontFamily.SansSerif,
                fontSize = fontSize,
                lineHeight = fontSize * 1.15f,
                letterSpacing = (-0.4).sp,
            ),
            color = colors.onSurface,
        )
    }
}
