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

package org.spotube.spotube.core.ui.theming.engine

/**
 * Themes that ship inside the app. They are ordinary theme documents (same engine, same format a
 * theme author uses) with no assets, so they need no package and can't be removed.
 */
object BuiltInThemes {
    /** The plain Luna Classic look; its accent (Sky/Orange/Lime) is `UserSettings.palette`. Older `builtin:<palette>` ids mean this too. */
    const val MILLENNIUM_ID = "builtin:millennium"

    /** Settings value of `UserSettings.selectedThemeId` for the default Luna Spotify Black theme. */
    const val LUNA_ID = "builtin:luna"

    /** Settings value of `UserSettings.selectedThemeId` for Luna Deep Sky theme. */
    const val LUNA_ABYSS_ID = "builtin:luna-abyss"

    /** Settings value of `UserSettings.selectedThemeId` for Luna Moon Ice theme. */
    const val LUNA_FROST_ID = "builtin:luna-frost"

    /** Settings value of `UserSettings.selectedThemeId` for the Modern minimal theme. */
    const val MODERN_ID = "builtin:modern"

    /** Whether [id] names a JSON-backed built-in theme provided by this object. */
    fun isBuiltIn(id: String?): Boolean =
        id == LUNA_ID || id == LUNA_ABYSS_ID || id == LUNA_FROST_ID || id == MODERN_ID

    private val luna: ThemePackage by lazy { ThemePackage(LUNA_JSON, emptyMap()) }
    private val lunaAbyss: ThemePackage by lazy { ThemePackage(LUNA_ABYSS_JSON, emptyMap()) }
    private val lunaFrost: ThemePackage by lazy { ThemePackage(LUNA_FROST_JSON, emptyMap()) }
    private val modern: ThemePackage by lazy { ThemePackage(MODERN_JSON, emptyMap()) }

    private fun loadBuiltInPackage(pkg: ThemePackage, name: String, cacheDir: String): LoadedTheme =
        requireNotNull(loadTheme(pkg, cacheDir, LinkedHashSet())) { "built-in $name theme is invalid" }

    /** Parses the default Luna Spotify Black theme (`builtin:luna`). */
    fun loadLuna(cacheDir: String): LoadedTheme = loadBuiltInPackage(luna, "Luna", cacheDir)

    /** Parses the Luna Deep Sky theme (`builtin:luna-abyss`). */
    fun loadLunaAbyss(cacheDir: String): LoadedTheme = loadBuiltInPackage(lunaAbyss, "Luna Abyss", cacheDir)

    /** Parses the Luna Moon Ice theme (`builtin:luna-frost`). */
    fun loadLunaFrost(cacheDir: String): LoadedTheme = loadBuiltInPackage(lunaFrost, "Luna Frost", cacheDir)

    /** Parses the Modern theme; the id inside its JSON is internal, the selectable id is [MODERN_ID]. */
    fun loadModern(cacheDir: String): LoadedTheme {
        val base = requireNotNull(loadTheme(modern, cacheDir, LinkedHashSet())) { "built-in Modern theme is invalid" }
        // Modern swaps the Iconsax set for Lucide. Vectors can't be expressed in JSON (a package can't ship
        // code), so only built-in themes carry them; MillenniumIcon applies them to every icon it draws.
        val icons = lucideIconReplacements.mapValues { ThemeIcon.Vector(it.value) }
        return LoadedTheme(
            doc = base.doc, assets = ThemeAssets(icons = icons), problems = base.problems,
            usesItemContext = base.usesItemContext, usesLiveContext = base.usesLiveContext, fontFileCount = 0, iconCount = 0, packageBytes = base.packageBytes,
        )
    }
}

/**
 * "Modern": a neutral, flat look in the spirit of shadcn/ui's zinc palette. Solid surfaces, 1px hairline
 * borders, small radii, no gloss, no hover scaling; the primary action is the foreground colour. Icons are Lucide.
 */
internal const val MODERN_JSON = """
{
  "schema": "1.3.0",
  "id": "modern",
  "name": "Modern",
  "version": "1.0.0",
  "author": "LunaTunes",
  "description": "Neutral, flat and minimal.",

  "parameters": {
    "accent": {
      "type": "enum", "label": "Accent color", "default": "zinc",
      "options": [
        { "value": "zinc",   "label": "Zinc",   "color": "#18181b" },
        { "value": "blue",   "label": "Blue",   "color": "#2563eb" },
        { "value": "green",  "label": "Green",  "color": "#16a34a" },
        { "value": "orange", "label": "Orange", "color": "#ea580c" },
        { "value": "rose",   "label": "Rose",   "color": "#e11d48" },
        { "value": "violet", "label": "Violet", "color": "#7c3aed" }
      ]
    },
    "radius": { "type": "number", "label": "Corner radius", "default": 6, "min": 0, "max": 16, "step": 1 },
    "density": {
      "type": "enum", "label": "Density", "default": "comfortable",
      "options": [
        { "value": "compact", "label": "Compact" },
        { "value": "comfortable", "label": "Comfortable" },
        { "value": "spacious", "label": "Spacious" }
      ]
    }
  },

  "vars": {
    "none":      { "type": "color", "default": "#00000000" },
    "r":     { "type": "number", "value": "{params.radius}" },
    "rSm":   { "type": "number", "value": ["max", 0, ["sub", "{params.radius}", 2]] },
    "rLg":   { "type": "number", "value": ["add", "{params.radius}", 2] },
    "rXl":   { "type": "number", "value": ["add", "{params.radius}", 6] },
    "padH":  { "type": "number", "value": ["match", "{params.density}", { "compact": 12, "comfortable": 16, "spacious": 20 }] },
    "padV":  { "type": "number", "value": ["match", "{params.density}", { "compact": 6, "comfortable": 8, "spacious": 12 }] },
    "ctl":   { "type": "number", "value": ["match", "{params.density}", { "compact": 34, "comfortable": 40, "spacious": 48 }] },
    "rowH":  { "type": "number", "value": ["match", "{params.density}", { "compact": 44, "comfortable": 56, "spacious": 68 }] },
    "rowPadH": { "type": "number", "value": ["match", "{params.density}", { "compact": 10, "comfortable": 14, "spacious": 18 }] },
    "rowPadV": { "type": "number", "value": ["match", "{params.density}", { "compact": 6, "comfortable": 10, "spacious": 14 }] },
    "bg":        { "type": "color", "value": { "light": "#ffffff", "dark": "#09090b" } },
    "fg":        { "type": "color", "value": { "light": "#09090b", "dark": "#fafafa" } },
    "muted":     { "type": "color", "value": { "light": "#f4f4f5", "dark": "#27272a" } },
    "mutedFg":   { "type": "color", "value": { "light": "#71717a", "dark": "#a1a1aa" } },
    "border":    { "type": "color", "value": { "light": "#e4e4e7", "dark": "#27272a" } },
    "primary":   { "type": "color", "value": ["match", "{params.accent}", {
      "zinc":   { "light": "#18181b", "dark": "#fafafa" },
      "blue":   { "light": "#2563eb", "dark": "#3b82f6" },
      "green":  { "light": "#16a34a", "dark": "#22c55e" },
      "orange": { "light": "#ea580c", "dark": "#f97316" },
      "rose":   { "light": "#e11d48", "dark": "#f43f5e" },
      "violet": { "light": "#7c3aed", "dark": "#8b5cf6" }
    }] },
    "primaryFg": { "type": "color", "value": ["match", "{params.accent}", {
      "zinc": { "light": "#fafafa", "dark": "#18181b" },
      "default": "#ffffff"
    }] },
    "primaryHover": { "type": "color", "value": ["alpha", "{vars.primary}", 0.9] },
    "destructive":   { "type": "color", "value": { "light": "#ef4444", "dark": "#7f1d1d" } },
    "destructiveFg": { "type": "color", "default": "#fafafa" },
    "destructiveHover": { "type": "color", "value": ["alpha", "{vars.destructive}", 0.9] },
    "ring":      { "type": "color", "value": { "light": "#a1a1aa", "dark": "#d4d4d8" } },
    "wash":      { "type": "color", "value": { "light": "#0000000a", "dark": "#ffffff12" } },
    "shadow":    { "type": "color", "value": { "light": "#0000001a", "dark": "#00000080" } }
  },

  "tokens": {
    "color": {
      "background": "{vars.bg}", "surface": "{vars.bg}", "inset": "{vars.muted}",
      "raised": { "light": "#ffffff", "dark": "#18181b" },
      "text": "{vars.fg}", "muted": "{vars.mutedFg}", "border": "{vars.border}", "highlight": "{vars.none}",
      "accent": "{vars.primary}", "accentTop": "{vars.primary}", "accentBottom": "{vars.primary}", "onAccent": "{vars.primaryFg}",
      "success": { "light": "#16a34a", "dark": "#22c55e" }, "danger": { "light": "#dc2626", "dark": "#ef4444" },
      "scrim": "#00000080"
    },
    "shape": { "small": "{vars.rSm}", "medium": "{vars.r}", "large": "{vars.rLg}" },
    "interaction": { "lighting": false },
    "surface": { "shadows": false, "glow": false }
  },

  "defaults": { "shape": "{vars.r}", "innerGlowColor": "{vars.none}", "bottomRimColor": null },

  "components": {
    "button": {
      "base": {
        "borderWidth": 0, "shadows": ["{vars.none}"], "shadowElevation": 0, "minSize": [40, "{vars.ctl}"], "padding": ["{vars.padH}", "{vars.padV}"],
        "interactionOverlay": "{vars.none}", "interactionRim": "{vars.none}", "labelShadow": false,
        "motion": { "hoverScale": 1, "pressedScale": 1 },
        "textStyle": { "fontSize": 14, "lineHeight": 20, "fontWeight": 500 }
      },
      "states": {
        "focused":  { "borderWidth": 2 },
        "disabled": { "alpha": 0.5 }
      },
      "variants": {
        "primary": {
          "base": { "background": "{vars.primary}", "foreground": "{vars.primaryFg}", "borderColor": "{vars.none}" },
          "states": { "hovered": { "background": "{vars.primaryHover}" }, "pressed": { "background": "{vars.primaryHover}" }, "focused": { "borderColor": "{vars.ring}" } }
        },
        "secondary": {
          "base": { "background": "{vars.bg}", "foreground": "{vars.fg}", "borderWidth": 1, "borderColor": "{vars.border}" },
          "states": { "hovered": { "background": "{vars.muted}" }, "pressed": { "background": "{vars.muted}" }, "focused": { "borderColor": "{vars.ring}", "borderWidth": 2 } }
        },
        "quiet": {
          "base": { "background": "{vars.none}", "foreground": "{vars.fg}", "borderColor": "{vars.none}" },
          "states": { "hovered": { "background": "{vars.muted}", "borderWidth": 0 }, "pressed": { "background": "{vars.muted}", "borderWidth": 0 }, "focused": { "borderColor": "{vars.ring}" } }
        },
        "danger": {
          "base": { "background": "{vars.destructive}", "foreground": "{vars.destructiveFg}", "borderColor": "{vars.none}" },
          "states": { "hovered": { "background": "{vars.destructiveHover}" }, "pressed": { "background": "{vars.destructiveHover}" }, "focused": { "borderColor": "{vars.ring}" } }
        }
      }
    },

    "iconButton": {
      "base": {
        "orb": false, "borderWidth": 0, "shadows": ["{vars.none}"], "shadowElevation": 0, "iconSize": 16,
        "interactionOverlay": "{vars.none}", "interactionRim": "{vars.none}", "motion": { "hoverScale": 1, "pressedScale": 1 }
      },
      "states": { "focused": { "borderWidth": 2, "borderColor": "{vars.ring}" }, "disabled": { "alpha": 0.5 } },
      "variants": {
        "primary":   { "base": { "background": "{vars.primary}", "foreground": "{vars.primaryFg}" }, "states": { "hovered": { "background": "{vars.primaryHover}" } } },
        "secondary": { "base": { "background": "{vars.bg}", "foreground": "{vars.fg}", "borderWidth": 1, "borderColor": "{vars.border}" }, "states": { "hovered": { "background": "{vars.muted}" } } },
        "quiet":     { "base": { "background": "{vars.none}", "foreground": "{vars.fg}" }, "states": { "hovered": { "background": "{vars.muted}" } } },
        "danger":    { "base": { "background": "{vars.destructive}", "foreground": "{vars.destructiveFg}" }, "states": { "hovered": { "background": "{vars.destructiveHover}" } } }
      }
    },

    "toggleSwitch": {
      "base": {
        "trackSize": [44, 24], "trackShape": "pill", "thumbShape": "pill",
        "trackBackground": "{vars.border}", "selectedTrackBackground": "{vars.primary}",
        "trackBorderColor": "{vars.none}", "trackGlowColor": "{vars.none}", "trackBottomRimColor": null,
        "thumbBackground": "{vars.bg}", "thumbBorderColor": "{vars.none}", "thumbGlowColor": "{vars.none}", "thumbBottomRimColor": null,
        "thumbElevation": 0, "trackInteractionOverlay": "{vars.none}", "thumbInteractionOverlay": "{vars.none}",
        "thumbHoverScaleX": 1, "thumbHoverScaleY": 1, "thumbPressedScaleX": 1, "thumbPressedScaleY": 1
      },
      "states": { "disabled": { "alpha": 0.5 }, "focused": { "trackBorderColor": "{vars.ring}" } }
    },

    "checkbox": {
      "base": {
        "faceShape": "{vars.rSm}", "faceSize": [16, 16], "faceBackground": "{vars.bg}", "faceBorderColor": "{vars.primary}", "faceBorderWidth": 1,
        "selectedFaceBackground": "{vars.primary}", "selectedFaceBorderColor": "{vars.primary}", "selectedFaceForeground": "{vars.primaryFg}",
        "faceGlowColor": "{vars.none}", "selectedFaceGlowColor": "{vars.none}", "faceElevation": 0, "faceBottomRimColor": null,
        "faceInteractionOverlay": "{vars.none}", "faceHoverScale": 1, "facePressedScale": 1
      },
      "states": { "disabled": { "faceAlpha": 0.5 }, "focused": { "faceBorderColor": "{vars.ring}", "faceBorderWidth": 2 } }
    },

    "slider": {
      "base": {
        "trackBackground": "{vars.muted}", "trackBorderColor": "{vars.none}", "trackInsetShadeColor": "{vars.none}", "trackShape": "pill",
        "trackInnerGlowColor": "{vars.none}", "trackBottomRimColor": null,
        "activeTrackBackground": "{vars.primary}", "activeTrackShape": "pill", "activeTrackGlowColor": "{vars.none}",
        "thumbBackground": "{vars.bg}", "thumbBorderColor": "{vars.primary}", "thumbBorderWidth": 2, "thumbShape": "pill",
        "thumbGlowColor": "{vars.none}", "thumbBottomRimColor": null, "thumbElevation": 0,
        "trackInteractionOverlay": "{vars.none}", "thumbInteractionOverlay": "{vars.none}"
      },
      "states": { "disabled": { "alpha": 0.5 } }
    },

    "progress": {
      "base": {
        "shape": "pill", "height": 8, "trackBackground": "{vars.muted}", "borderColor": "{vars.none}", "borderWidth": 0,
        "progressBackground": "{vars.primary}", "progressShape": "pill", "progressInnerGlowColor": "{vars.none}", "progressBottomRimColor": null,
        "trackBottomRimColor": null
      }
    },

    "textField": {
      "base": {
        "background": "{vars.bg}", "borderColor": "{vars.border}", "borderWidth": 1, "shape": "{vars.r}", "minimumHeight": "{vars.ctl}",
        "insetShadeColor": "{vars.none}", "cursorColor": "{vars.fg}", "interactionOverlay": "{vars.none}",
        "placeholderColor": "{vars.mutedFg}", "labelColor": "{vars.fg}"
      },
      "states": { "focused": { "borderColor": "{vars.ring}", "borderWidth": 2 }, "disabled": { "alpha": 0.5 } }
    },

    "card": {
      "base": {
        "shape": "{vars.rXl}", "background": "{vars.bg}", "borderColor": "{vars.border}", "borderWidth": 1,
        "shadowElevation": 1, "shadowColor": "{vars.shadow}", "insetShadeColor": "{vars.none}", "interactionOverlay": "{vars.none}"
      }
    },

    "listTile": {
      "base": {
        "shape": "{vars.r}", "contentPadding": ["{vars.rowPadH}", "{vars.rowPadV}"], "minimumHeight": "{vars.rowH}", "background": "{vars.none}", "selectedBackground": "{vars.muted}", "borderWidth": 0, "shadowElevation": 0,
        "titleForeground": "{vars.fg}", "subtitleForeground": "{vars.mutedFg}",
        "selectedTitleForeground": "{vars.fg}", "selectedSubtitleForeground": "{vars.mutedFg}",
        "interactionOverlay": "{vars.none}"
      },
      "states": {
        "hovered": { "interactionOverlay": ["gradient", "{vars.wash}", "{vars.wash}"] },
        "pressed": { "interactionOverlay": ["gradient", "{vars.wash}", "{vars.wash}"] },
        "focused": { "interactionOverlay": ["gradient", "{vars.wash}", "{vars.wash}"] }
      }
    },

    "icon": { "base": { "size": 16 } },

    "separator": { "base": { "color": "{vars.border}", "highlightColor": "{vars.none}", "thickness": 1 } },

    "dialog": {
      "base": {
        "shape": "{vars.rLg}", "panelBackground": "{vars.bg}", "panelBorderColor": "{vars.border}", "panelBorderWidth": 1,
        "panelGlowColor": "{vars.none}", "panelBottomRimColor": null, "panelShadowElevation": 18, "panelShadowColor": "{vars.shadow}",
        "titleBarBackground": "{vars.bg}", "titleBarForeground": "{vars.fg}", "titleBarBorderColor": "{vars.none}", "titleBarDividerThickness": 0,
        "footerBackground": "{vars.bg}", "footerBorderColor": "{vars.none}", "footerDividerThickness": 0,
        "scrimColor": "#00000080", "descriptionForeground": "{vars.mutedFg}",
        "closeCapBackground": "{vars.none}", "closeCapForeground": "{vars.mutedFg}", "closeCapBorderColor": "{vars.none}", "closeCapBorderWidth": 0,
        "closeCapGlowColor": "{vars.none}", "closeCapShape": "{vars.rSm}", "closeCapElevation": 0, "closeCapRaisedElevation": 0, "closeCapPressedElevation": 0,
        "closeCapTint": "{vars.none}", "closeCapFocusBorderColor": "{vars.ring}", "closeScaleHover": 1, "closeScalePressed": 1
      },
      "states": {
        "hovered": { "closeCapBackground": "{vars.muted}", "closeCapForeground": "{vars.fg}" },
        "pressed": { "closeCapBackground": "{vars.muted}", "closeCapForeground": "{vars.fg}" },
        "focused": { "closeCapForeground": "{vars.fg}" }
      }
    },

    "dropdownMenu": {
      "base": {
        "panelBackground": "{vars.bg}", "panelShape": "{vars.r}", "panelBorderColor": "{vars.border}", "panelBorderWidth": 1, "panelGlowColor": "{vars.none}",
        "panelShadowElevation": 6, "panelShadowColor": "{vars.shadow}", "iconSize": 16, "itemShape": "{vars.rSm}", "itemForeground": "{vars.fg}",
        "itemActiveBackground": "{vars.muted}", "itemSelectedBackground": "{vars.muted}", "itemActiveForeground": "{vars.fg}", "itemActiveElevation": 0,
        "itemHoverScale": 1, "itemPressedScale": 1, "itemMutedForeground": "{vars.mutedFg}", "groupLabelForeground": "{vars.mutedFg}",
        "separatorBrush": "{vars.border}", "separatorThickness": 1,
        "itemBorderColor": "{vars.none}", "itemBorderWidth": 0, "itemGlowColor": "{vars.none}", "itemActiveBorderColor": "{vars.none}",
        "itemOrbColor": null, "itemBottomRimColor": null, "itemShadowColor": "{vars.none}", "itemOverlayBrush": "{vars.none}",
        "itemIconTint": "{vars.mutedFg}", "itemDestructiveBackground": "{vars.muted}", "itemDestructiveForeground": "{vars.destructive}"
      },
      "states": {
        "hovered":  { "itemIconTint": "{vars.fg}", "itemBackground": "{vars.muted}" },
        "focused":  { "itemIconTint": "{vars.fg}", "itemBackground": "{vars.muted}" },
        "pressed":  { "itemIconTint": "{vars.fg}", "itemBackground": "{vars.muted}" },
        "selected": { "itemIconTint": "{vars.fg}", "itemBackground": "{vars.muted}" }
      }
    },

    "tooltip": {
      "base": { "background": "{vars.primary}", "foreground": "{vars.primaryFg}", "shape": "{vars.r}", "borderWidth": 0, "shadowElevation": 0 }
    },

    "autocomplete": {
      "base": {
        "panelBackground": "{vars.bg}", "panelShape": "{vars.r}", "panelBorderColor": "{vars.border}", "panelBorderWidth": 1, "panelGlowColor": "{vars.none}",
        "panelShadowElevation": 6, "panelShadowColor": "{vars.shadow}", "panelBottomRimColor": null,
        "dividerColor": "{vars.border}", "dividerSecondaryColor": "{vars.none}",
        "itemBackground": "{vars.none}", "highlightedItemBackground": "{vars.muted}", "itemForeground": "{vars.fg}", "highlightedItemForeground": "{vars.fg}",
        "itemShape": "{vars.rSm}", "itemBorderColor": "{vars.none}", "itemBorderWidth": 0, "itemShadowElevation": 0, "itemInnerGlowColor": "{vars.none}",
        "itemInteractionOverlay": "{vars.none}", "itemInteractionTint": "{vars.none}", "itemHoverScale": 1, "itemPressedScale": 1
      },
      "states": {
        "hovered": { "itemBackground": "{vars.muted}" },
        "focused": { "itemBackground": "{vars.muted}" },
        "pressed": { "itemBackground": "{vars.muted}" }
      }
    },

    "bottomSheet": {
      "base": {
        "background": "{vars.bg}", "foreground": "{vars.fg}", "shape": ["{vars.rXl}", "{vars.rXl}", 0, 0], "borderColor": "{vars.border}", "borderWidth": 1,
        "shadowElevation": 0, "shadowColor": "{vars.shadow}", "innerGlowColor": "{vars.none}", "bottomRimColor": null, "orbColor": null, "overlayBrush": "{vars.none}",
        "handleColor": "{vars.border}", "handleBrush": "{vars.border}"
      }
    },

    "modalBottomSheet": {
      "base": {
        "background": "{vars.bg}", "foreground": "{vars.fg}", "shape": ["{vars.rXl}", "{vars.rXl}", 0, 0], "borderColor": "{vars.border}", "borderWidth": 1,
        "shadowElevation": 0, "shadowColor": "{vars.shadow}", "innerGlowColor": "{vars.none}", "bottomRimColor": null, "orbColor": null, "overlayBrush": "{vars.none}",
        "handleColor": "{vars.border}", "handleBrush": "{vars.border}", "scrimColor": "#00000080", "scrimBrush": "#00000080"
      }
    },

    "drawer": {
      "base": {
        "background": "{vars.bg}", "foreground": "{vars.fg}", "shape": "rect", "borderColor": "{vars.border}", "borderWidth": 1,
        "shadowElevation": 0, "shadowColor": "{vars.shadow}", "innerGlowColor": "{vars.none}", "bottomRimColor": null, "orbColor": null, "overlayBrush": "{vars.none}",
        "scrimColor": "#00000080", "scrimBrush": "#00000080"
      }
    },

    "loading": {
      "base": {
        "color": "{vars.primary}", "trackColor": "{vars.muted}", "fillBrush": "{vars.primary}", "glossBrush": "{vars.none}", "highlightColor": "{vars.none}",
        "trackBackground": "{vars.muted}", "trackBorderColor": "{vars.none}", "trackBorderWidth": 0, "trackGlowColor": "{vars.none}", "trackBottomRimColor": null,
        "linearShape": "pill", "segmentBackground": "{vars.primary}", "segmentBorderColor": "{vars.none}", "ringBorderColor": "{vars.none}",
        "skeletonBackground": "{vars.muted}", "skeletonShimmerColor": "{vars.wash}"
      }
    },

    "avatar": {
      "base": {
        "shape": "pill", "background": "{vars.muted}", "initialsBackground": "{vars.muted}", "foreground": "{vars.fg}", "borderColor": "{vars.none}", "borderWidth": 0,
        "borderBrush": "{vars.none}", "shadowElevation": 0, "shadowColor": "{vars.none}", "innerGlowColor": "{vars.none}", "bottomRimColor": null,
        "imageOverlay": "{vars.none}", "interactionOverlay": "{vars.none}"
      }
    },

    "radioGroup": {
      "base": {
        "indicatorShape": "pill", "indicatorBackground": "{vars.bg}", "selectedIndicatorBackground": "{vars.bg}", "indicatorSize": [16, 16], "dotSize": 8,
        "dotColor": "{vars.primary}", "dotBrush": "{vars.primary}", "dotShape": "pill", "indicatorBorderColor": "{vars.primary}", "indicatorBorderWidth": 1,
        "labelColor": "{vars.fg}", "selectedLabelColor": "{vars.fg}", "indicatorGlowColor": "{vars.none}", "indicatorElevation": 0, "indicatorBottomRimColor": null,
        "indicatorShadows": ["{vars.none}"], "indicatorHoverScale": 1, "indicatorPressedScale": 1,
        "indicatorInteractionOverlay": "{vars.none}", "indicatorInteractionRim": "{vars.none}", "indicatorInteractionTint": "{vars.none}"
      },
      "states": { "disabled": { "alpha": 0.5 }, "focused": { "indicatorBorderColor": "{vars.ring}", "indicatorBorderWidth": 2 } }
    },

    "triStateCheckbox": {
      "base": {
        "faceShape": "{vars.rSm}", "faceSize": [16, 16], "faceBackground": "{vars.bg}", "faceBorderColor": "{vars.primary}", "faceBorderWidth": 1,
        "selectedFaceBackground": "{vars.primary}", "indeterminateFaceBackground": "{vars.primary}", "selectedFaceBorderColor": "{vars.primary}",
        "selectedFaceForeground": "{vars.primaryFg}", "dashBrush": "{vars.primaryFg}", "faceGlowColor": "{vars.none}", "selectedFaceGlowColor": "{vars.none}",
        "faceElevation": 0, "faceBottomRimColor": null, "faceShadows": ["{vars.none}"], "faceInteractionOverlay": "{vars.none}", "faceInteractionRim": "{vars.none}",
        "faceInteractionTint": "{vars.none}", "faceHoverScale": 1, "facePressedScale": 1
      },
      "states": { "disabled": { "faceAlpha": 0.5 }, "focused": { "faceBorderColor": "{vars.ring}", "faceBorderWidth": 2 } }
    },

    "disclosure": {
      "base": {
        "background": "{vars.bg}", "foreground": "{vars.fg}", "shape": "{vars.r}", "borderColor": "{vars.border}", "borderWidth": 1, "shadowElevation": 0,
        "shadows": ["{vars.none}"], "innerGlowColor": "{vars.none}", "bottomRimColor": null, "headerBackground": "{vars.none}", "contentBackground": "{vars.none}",
        "chevronForeground": "{vars.mutedFg}", "headerPressedScale": 1,
        "headerInteractionOverlay": "{vars.none}", "headerInteractionRim": "{vars.none}", "headerInteractionTint": "{vars.none}"
      },
      "states": {
        "hovered": { "headerBackground": "{vars.muted}" },
        "pressed": { "headerBackground": "{vars.muted}" },
        "focused": { "headerBackground": "{vars.muted}", "borderColor": "{vars.ring}" }
      }
    },

    "pullToRefresh": {
      "base": {
        "indicatorShape": "pill", "indicatorBackground": "{vars.bg}", "indicatorBorderColor": "{vars.border}", "indicatorBorderWidth": 1, "indicatorShadowElevation": 2,
        "indicatorShadowColor": "{vars.shadow}", "indicatorInnerGlowColor": "{vars.none}", "indicatorBottomRimColor": null,
        "indicatorTrackBackground": "{vars.muted}", "indicatorProgressBackground": "{vars.primary}"
      }
    },

    "tabGroup": {
      "base": {
        "listBackground": "{vars.muted}", "listShape": "{vars.r}", "listBorderColor": "{vars.none}", "listBorderWidth": 0, "listShadowElevation": 0,
        "tabShape": "{vars.rSm}", "selectedTabBackground": "{vars.bg}", "selectedTabForeground": "{vars.fg}", "unselectedTabForeground": "{vars.mutedFg}",
        "selectedTabBorderColor": "{vars.none}", "tabGlowColor": "{vars.none}", "tabElevation": 1, "tabHoverScale": 1, "tabPressedScale": 1
      }
    },

    "segmentedButton": {
      "base": {
        "background": "{vars.bg}", "foreground": "{vars.fg}", "borderColor": "{vars.border}", "borderWidth": 1, "shadowElevation": 0,
        "interactionOverlay": "{vars.none}", "interactionRim": "{vars.none}", "motion": { "hoverScale": 1, "pressedScale": 1 }
      },
      "states": { "hovered": { "background": "{vars.muted}" }, "selected": { "background": "{vars.muted}" } }
    },

    "scrollbar": {
      "base": { "trackBackground": "{vars.none}", "thumbBackground": "{vars.border}", "thumbBorderColor": "{vars.none}", "thumbInnerGlowColor": "{vars.none}", "thumbBottomRimColor": null, "trackInnerGlowColor": "{vars.none}", "trackBottomRimColor": null, "thumbInteractionOverlay": "{vars.none}" },
      "states": { "hovered": { "thumbBackground": "{vars.mutedFg}" }, "pressed": { "thumbBackground": "{vars.mutedFg}" } }
    },

    "snackbar": {
      "base": { "background": "{vars.bg}", "foreground": "{vars.fg}", "borderColor": "{vars.border}", "borderWidth": 1, "shape": "{vars.r}", "shadowElevation": 8, "shadowColor": "{vars.shadow}" }
    },

    "topAppBar": { "base": { "background": "{vars.bg}", "separatorColor": "{vars.border}" } },

    "bottomNavigationBar": {
      "variants": {
        "main": {
          "base": {
            "background": "{vars.bg}", "foreground": "{vars.fg}", "shape": "rect", "borderWidth": 0, "shadowElevation": 0,
            "minimumHeight": 64, "contentPadding": [8, 6], "itemSpacing": 4,
            "overlayBrush": ["linear", 180, ["{vars.border}", 0], ["{vars.border}", 0.02], ["#00000000", 0.02], ["#00000000", 1]]
          }
        },
        "item": {
          "base": {
            "background": "{vars.none}", "foreground": "{vars.mutedFg}", "shape": "{vars.r}", "minimumHeight": 52, "iconSize": 20, "borderWidth": 0, "borderColor": "{vars.none}",
            "shadowElevation": 0, "innerGlowColor": "{vars.none}", "bottomRimColor": null, "orbColor": null, "overlayBrush": "{vars.none}",
            "hoverScale": 1, "pressedScale": 1, "labelStyle": { "fontSize": 12, "fontWeight": 500 }
          },
          "states": {
            "hovered":  { "background": "{vars.muted}", "foreground": "{vars.fg}" },
            "pressed":  { "background": "{vars.muted}", "foreground": "{vars.fg}" },
            "focused":  { "background": "{vars.muted}", "foreground": "{vars.fg}", "borderWidth": 2, "borderColor": "{vars.ring}" },
            "selected": { "background": "{vars.muted}", "foreground": "{vars.fg}", "labelStyle": { "fontWeight": 700 } },
            "disabled": { "alpha": 0.5 }
          }
        }
      }
    },

    "sidebar": {
      "variants": {
        "root": {
          "base": {
            "background": "{vars.bg}", "foreground": "{vars.fg}", "shape": "rect", "borderWidth": 0, "shadowElevation": 0,
            "overlayBrush": ["linear", 90, ["#00000000", 0], ["#00000000", 0.995], ["{vars.border}", 0.995], ["{vars.border}", 1]]
          }
        },
        "header": { "base": { "background": "{vars.none}", "dividerColor": "{vars.none}", "dividerWidth": 0, "dividerHighlightColor": "{vars.none}" } },
        "footer": { "base": { "background": "{vars.none}", "dividerColor": "{vars.border}", "dividerWidth": 1, "dividerHighlightColor": "{vars.none}" } },
        "group": {
          "base": {
            "labelForeground": "{vars.mutedFg}", "labelHoveredBackground": "{vars.muted}", "labelFocusedBackground": "{vars.muted}", "labelPressedBackground": "{vars.muted}",
            "labelBorderColor": "{vars.none}", "labelBorderWidth": 0, "labelInnerGlowColor": "{vars.none}", "labelShape": "{vars.r}", "labelOverlayBrush": "{vars.none}",
            "separatorBrush": "{vars.border}"
          }
        },
        "item": {
          "base": {
            "background": "{vars.none}", "foreground": "{vars.fg}", "iconTint": "{vars.mutedFg}", "iconSize": 16, "shape": "{vars.r}", "borderWidth": 0, "borderColor": "{vars.none}",
            "shadowElevation": 0, "innerGlowColor": "{vars.none}", "bottomRimColor": null, "orbColor": null, "overlayBrush": "{vars.none}",
            "hoverScale": 1, "pressedScale": 1, "hoverBackground": "{vars.muted}", "focusBackground": "{vars.muted}", "pressedBackground": "{vars.muted}",
            "selectedBackground": "{vars.muted}", "selectedIndicatorColor": "{vars.none}", "selectedIndicatorBrush": "{vars.none}", "selectedIndicatorWidth": 0
          },
          "states": {
            "hovered":  { "background": "{vars.muted}", "iconTint": "{vars.fg}" },
            "focused":  { "background": "{vars.muted}", "iconTint": "{vars.fg}", "borderWidth": 2, "borderColor": "{vars.ring}" },
            "pressed":  { "background": "{vars.muted}", "iconTint": "{vars.fg}" },
            "selected": { "background": "{vars.muted}", "iconTint": "{vars.fg}", "labelStyle": { "fontWeight": 600 } }
          }
        }
      }
    },

    "mediaCard": {
      "variants": {
        "root": {
          "base": { "shape": "{vars.rLg}", "borderWidth": 1 },
          "states": {
            "hovered": { "highlightBackground": ["gradient", "{vars.wash}", "{vars.wash}"], "borderColor": "{vars.border}", "shadowElevation": 0, "innerGlowColor": "{vars.none}" },
            "pressed": { "highlightBackground": ["gradient", "{vars.wash}", "{vars.wash}"], "borderColor": "{vars.border}", "shadowElevation": 0, "innerGlowColor": "{vars.none}", "scale": 1 },
            "focused": { "highlightBackground": ["gradient", "{vars.wash}", "{vars.wash}"], "borderColor": "{vars.ring}", "borderWidth": 2, "shadowElevation": 0, "innerGlowColor": "{vars.none}" },
            "error":   { "background": ["alpha", "{vars.destructive}", 0.12] }
          }
        },
        "artwork": { "base": { "shape": "{vars.r}" } },
        "info": { "base": { "titleStyle": { "fontSize": 14, "fontWeight": 500 } } }
      }
    },

    "mediaListTile": {
      "base": { "shape": "{vars.r}" },
      "states": {
        "hovered":  { "background": ["gradient", "{vars.wash}", "{vars.wash}"] },
        "pressed":  { "background": ["gradient", "{vars.wash}", "{vars.wash}"] },
        "selected": { "background": "{vars.muted}" }
      }
    },

    "mediaArtwork": { "base": { "shape": "{vars.r}", "background": "{vars.muted}", "borderColor": "{vars.border}", "borderWidth": 1 } },

    "floatingPlayer": {
      "variants": {
        "root": { "base": { "background": "{vars.bg}", "shape": ["{vars.rXl}", "{vars.rXl}", 0, 0], "borderColor": "{vars.border}", "borderWidth": 1, "shadowElevation": 0 } },
        "artwork": { "base": { "shape": "{vars.r}", "background": "{vars.muted}" } },
        "info": { "base": { "titleStyle": { "fontWeight": 500 } } }
      }
    },

    "largePlayer": {
      "variants": {
        "artwork": { "base": { "shape": "{vars.r}", "background": "{vars.muted}" } },
        "info": { "base": { "titleStyle": { "fontWeight": 500 } } }
      }
    },

    "expandedPlayer": {
      "variants": {
        "artwork": { "base": { "shape": "{vars.rXl}", "background": "{vars.muted}" } },
        "info": { "base": { "titleStyle": { "fontWeight": 600 } } },
        "lyrics": { "base": { "shadowElevation": 0 } }
      }
    },

    "playerQueue": {
      "variants": {
        "row": {
          "base": { "thumbShape": "{vars.rSm}", "thumbBackground": "{vars.muted}" },
          "states": { "selected": { "titleStyle": { "fontWeight": 600 } } }
        }
      }
    },

    "trackList": {
      "variants": {
        "row": {
          "base": { "artworkShape": "{vars.rSm}" },
          "states": { "selected": { "titleStyle": { "fontWeight": 600 } } }
        }
      }
    },

    "trackOptions": { "base": { "headerArtworkShape": "{vars.r}" } },

    "collectionHeader": { "base": { "artworkShape": "{vars.rLg}", "collapsedArtworkShape": "{vars.rSm}" } },

    "featuredCarousel": { "base": { "cardShape": "{vars.rXl}" } },

    "emptyState": { "base": { "iconBoxShape": "{vars.r}", "iconBoxBackground": "{vars.muted}", "iconBoxBorderColor": "{vars.border}" } },

    "loginRequired": { "base": { "badgeShape": "{vars.r}", "badgeBackground": "{vars.muted}" } },

    "connectBanner": {
      "variants": { "row": { "base": { "shape": "{vars.r}" } } }
    }
  }
}
"""

/** Builds a LunaTunes dark sky-blue JSON theme from its core palette tokens without duplicating structure. */
internal fun lunaThemeJson(
    id: String,
    name: String,
    description: String,
    defaultAccent: String = "sky",
    bgDark: String = "#000000",
    bgTopDark: String = "#051120",
    surfaceDark: String = "#0C1017",
    raisedDark: String = "#131B27",
    mutedDark: String = "#172233",
    borderDark: String = "#1D2E45",
    skyBorderDark: String = "#38BDF84D",
): String = """
{
  "schema": "1.4.0",
  "id": "$id",
  "name": "$name",
  "version": "1.0.0",
  "author": "d4rxh / LunaTunes",
  "description": "$description",

  "parameters": {
    "accent": {
      "type": "enum", "label": "Sky accent", "default": "$defaultAccent",
      "options": [
        { "value": "sky",    "label": "Sky Blue",       "color": "#38BDF8" },
        { "value": "ice",    "label": "Moon Ice",       "color": "#7DD3FC" },
        { "value": "azure",  "label": "Electric Azure", "color": "#0EA5E9" },
        { "value": "cobalt", "label": "Deep Cobalt",    "color": "#3B82F6" }
      ]
    },
    "radius": { "type": "number", "label": "Corner radius", "default": 12, "min": 4, "max": 20, "step": 1 },
    "density": {
      "type": "enum", "label": "Density", "default": "comfortable",
      "options": [
        { "value": "compact", "label": "Compact" },
        { "value": "comfortable", "label": "Comfortable" },
        { "value": "spacious", "label": "Spacious" }
      ]
    }
  },

  "vars": {
    "none":      { "type": "color", "default": "#00000000" },
    "r":         { "type": "number", "value": "{params.radius}" },
    "rSm":       { "type": "number", "value": ["max", 2, ["sub", "{params.radius}", 4]] },
    "rLg":       { "type": "number", "value": ["add", "{params.radius}", 4] },
    "rXl":       { "type": "number", "value": ["add", "{params.radius}", 8] },
    "padH":      { "type": "number", "value": ["match", "{params.density}", { "compact": 12, "comfortable": 16, "spacious": 20 }] },
    "padV":      { "type": "number", "value": ["match", "{params.density}", { "compact": 6, "comfortable": 8, "spacious": 12 }] },
    "ctl":       { "type": "number", "value": ["match", "{params.density}", { "compact": 36, "comfortable": 42, "spacious": 48 }] },
    "rowH":      { "type": "number", "value": ["match", "{params.density}", { "compact": 46, "comfortable": 58, "spacious": 70 }] },
    "rowPadH":   { "type": "number", "value": ["match", "{params.density}", { "compact": 10, "comfortable": 14, "spacious": 18 }] },
    "rowPadV":   { "type": "number", "value": ["match", "{params.density}", { "compact": 6, "comfortable": 10, "spacious": 14 }] },
    "bg":        { "type": "color", "value": { "light": "#F8FCFF", "dark": "$bgDark" } },
    "surface":   { "type": "color", "value": { "light": "#FFFFFF", "dark": "$surfaceDark" } },
    "raised":    { "type": "color", "value": { "light": "#F0F9FF", "dark": "$raisedDark" } },
    "muted":     { "type": "color", "value": { "light": "#E0F2FE", "dark": "$mutedDark" } },
    "fg":        { "type": "color", "value": { "light": "#082F49", "dark": "#F8FAFC" } },
    "mutedFg":   { "type": "color", "value": { "light": "#0369A1", "dark": "#94B8D7" } },
    "border":    { "type": "color", "value": { "light": "#BAE6FD", "dark": "$borderDark" } },
    "skyBorder": { "type": "color", "value": { "light": "#7DD3FC", "dark": "$skyBorderDark" } },
    "primary": { "type": "color", "value": ["match", "{params.accent}", {
      "sky":    { "light": "#0284C7", "dark": "#38BDF8" },
      "ice":    { "light": "#0EA5E9", "dark": "#7DD3FC" },
      "azure":  { "light": "#0369A1", "dark": "#0EA5E9" },
      "cobalt": { "light": "#2563EB", "dark": "#60A5FA" }
    }] },
    "primaryTop":       { "type": "color", "value": { "light": "#38BDF8", "dark": "#7DD3FC" } },
    "primaryBottom":    { "type": "color", "value": { "light": "#0369A1", "dark": "#0284C7" } },
    "primaryFg":        { "type": "color", "value": { "light": "#FFFFFF", "dark": "#020617" } },
    "primaryHover":     { "type": "color", "value": ["alpha", "{vars.primary}", 0.88] },
    "accentWash":       { "type": "color", "value": ["alpha", "{vars.primary}", 0.16] },
    "destructive":      { "type": "color", "value": { "light": "#DC2626", "dark": "#F87171" } },
    "destructiveFg":    { "type": "color", "default": "#020617" },
    "destructiveHover": { "type": "color", "value": ["alpha", "{vars.destructive}", 0.88] },
    "ring":             { "type": "color", "value": "{vars.primary}" },
    "wash":             { "type": "color", "value": { "light": "#0284C712", "dark": "#38BDF818" } },
    "shadow":           { "type": "color", "value": { "light": "#0284C722", "dark": "#000000A0" } }
  },

  "tokens": {
    "app": {
      "background": { "light": ["gradient", "#FFFFFF", "#F0F9FF"], "dark": ["gradient", "$bgTopDark", "$bgDark", "$bgDark"] },
      "panel":      { "light": "#FFFFFF", "dark": ["gradient", "$raisedDark", "$surfaceDark"] },
      "bevel":      { "light": "#E0F2FE", "dark": "$mutedDark" }
    },
    "color": {
      "background": "{vars.bg}",
      "surface": "{vars.surface}",
      "inset": "{vars.muted}",
      "raised": "{vars.raised}",
      "text": "{vars.fg}",
      "muted": "{vars.mutedFg}",
      "border": "{vars.border}",
      "highlight": "{vars.accentWash}",
      "accent": "{vars.primary}",
      "accentTop": "{vars.primaryTop}",
      "accentBottom": "{vars.primaryBottom}",
      "onAccent": "{vars.primaryFg}",
      "success": { "light": "#0EA5E9", "dark": "#38BDF8" },
      "danger": "{vars.destructive}",
      "scrim": "#000000B3"
    },
    "shape": { "small": "{vars.rSm}", "medium": "{vars.r}", "large": "{vars.rLg}" },
    "interaction": { "lighting": false },
    "surface": { "shadows": false, "glow": false }
  },

  "defaults": { "shape": "{vars.r}", "innerGlowColor": "{vars.none}", "bottomRimColor": null },

  "components": {
    "button": {
      "base": {
        "borderWidth": 0, "shadows": ["{vars.none}"], "shadowElevation": 0, "minSize": [40, "{vars.ctl}"], "padding": ["{vars.padH}", "{vars.padV}"],
        "interactionOverlay": "{vars.none}", "interactionRim": "{vars.none}", "labelShadow": false,
        "motion": { "hoverScale": 1.01, "pressedScale": 0.98 },
        "textStyle": { "fontSize": 14, "lineHeight": 20, "fontWeight": 600 }
      },
      "states": {
        "focused":  { "borderWidth": 2 },
        "disabled": { "alpha": 0.45 }
      },
      "variants": {
        "primary": {
          "base": { "background": "{vars.primary}", "foreground": "{vars.primaryFg}", "borderColor": "{vars.none}" },
          "states": { "hovered": { "background": "{vars.primaryHover}" }, "pressed": { "background": "{vars.primaryHover}" }, "focused": { "borderColor": "{vars.ring}" } }
        },
        "secondary": {
          "base": { "background": "{vars.raised}", "foreground": "{vars.fg}", "borderWidth": 1, "borderColor": "{vars.skyBorder}" },
          "states": { "hovered": { "background": "{vars.muted}" }, "pressed": { "background": "{vars.muted}" }, "focused": { "borderColor": "{vars.ring}", "borderWidth": 2 } }
        },
        "quiet": {
          "base": { "background": "{vars.none}", "foreground": "{vars.fg}", "borderColor": "{vars.none}" },
          "states": { "hovered": { "background": "{vars.wash}", "borderWidth": 0 }, "pressed": { "background": "{vars.wash}", "borderWidth": 0 }, "focused": { "borderColor": "{vars.ring}" } }
        },
        "danger": {
          "base": { "background": "{vars.destructive}", "foreground": "{vars.destructiveFg}", "borderColor": "{vars.none}" },
          "states": { "hovered": { "background": "{vars.destructiveHover}" }, "pressed": { "background": "{vars.destructiveHover}" }, "focused": { "borderColor": "{vars.ring}" } }
        }
      }
    },

    "iconButton": {
      "base": {
        "orb": false, "borderWidth": 0, "shadows": ["{vars.none}"], "shadowElevation": 0, "iconSize": 18,
        "interactionOverlay": "{vars.none}", "interactionRim": "{vars.none}", "motion": { "hoverScale": 1.04, "pressedScale": 0.95 }
      },
      "states": { "focused": { "borderWidth": 2, "borderColor": "{vars.ring}" }, "disabled": { "alpha": 0.45 } },
      "variants": {
        "primary":   { "base": { "background": "{vars.primary}", "foreground": "{vars.primaryFg}" }, "states": { "hovered": { "background": "{vars.primaryHover}" } } },
        "secondary": { "base": { "background": "{vars.raised}", "foreground": "{vars.fg}", "borderWidth": 1, "borderColor": "{vars.skyBorder}" }, "states": { "hovered": { "background": "{vars.muted}" } } },
        "quiet":     { "base": { "background": "{vars.none}", "foreground": "{vars.fg}" }, "states": { "hovered": { "background": "{vars.wash}" } } },
        "danger":    { "base": { "background": "{vars.destructive}", "foreground": "{vars.destructiveFg}" }, "states": { "hovered": { "background": "{vars.destructiveHover}" } } }
      }
    },

    "toggleSwitch": {
      "base": {
        "trackSize": [46, 26], "trackShape": "pill", "thumbShape": "pill",
        "trackBackground": "{vars.border}", "selectedTrackBackground": "{vars.primary}",
        "trackBorderColor": "{vars.none}", "trackGlowColor": "{vars.none}", "trackBottomRimColor": null,
        "thumbBackground": "{vars.fg}", "thumbBorderColor": "{vars.none}", "thumbGlowColor": "{vars.none}", "thumbBottomRimColor": null,
        "thumbElevation": 0, "trackInteractionOverlay": "{vars.none}", "thumbInteractionOverlay": "{vars.none}",
        "thumbHoverScaleX": 1, "thumbHoverScaleY": 1, "thumbPressedScaleX": 1, "thumbPressedScaleY": 1
      },
      "states": { "disabled": { "alpha": 0.45 }, "focused": { "trackBorderColor": "{vars.ring}" } }
    },

    "checkbox": {
      "base": {
        "faceShape": "{vars.rSm}", "faceSize": [18, 18], "faceBackground": "{vars.surface}", "faceBorderColor": "{vars.primary}", "faceBorderWidth": 1,
        "selectedFaceBackground": "{vars.primary}", "selectedFaceBorderColor": "{vars.primary}", "selectedFaceForeground": "{vars.primaryFg}",
        "faceGlowColor": "{vars.none}", "selectedFaceGlowColor": "{vars.none}", "faceElevation": 0, "faceBottomRimColor": null,
        "faceInteractionOverlay": "{vars.none}", "faceHoverScale": 1, "facePressedScale": 1
      },
      "states": { "disabled": { "faceAlpha": 0.45 }, "focused": { "faceBorderColor": "{vars.ring}", "faceBorderWidth": 2 } }
    },

    "slider": {
      "base": {
        "trackBackground": "{vars.muted}", "trackBorderColor": "{vars.none}", "trackInsetShadeColor": "{vars.none}", "trackShape": "pill",
        "trackInnerGlowColor": "{vars.none}", "trackBottomRimColor": null,
        "activeTrackBackground": "{vars.primary}", "activeTrackShape": "pill", "activeTrackGlowColor": "{vars.none}",
        "thumbBackground": "{vars.fg}", "thumbBorderColor": "{vars.primary}", "thumbBorderWidth": 2, "thumbShape": "pill",
        "thumbGlowColor": "{vars.none}", "thumbBottomRimColor": null, "thumbElevation": 0,
        "trackInteractionOverlay": "{vars.none}", "thumbInteractionOverlay": "{vars.none}"
      },
      "states": { "disabled": { "alpha": 0.45 } }
    },

    "progress": {
      "base": {
        "shape": "pill", "height": 5, "trackBackground": "{vars.muted}", "borderColor": "{vars.none}", "borderWidth": 0,
        "progressBackground": "{vars.primary}", "progressShape": "pill", "progressInnerGlowColor": "{vars.none}", "progressBottomRimColor": null,
        "trackBottomRimColor": null
      }
    },

    "textField": {
      "base": {
        "background": "{vars.surface}", "borderColor": "{vars.border}", "borderWidth": 1, "shape": "pill", "minimumHeight": "{vars.ctl}",
        "insetShadeColor": "{vars.none}", "cursorColor": "{vars.primary}", "interactionOverlay": "{vars.none}",
        "placeholderColor": "{vars.mutedFg}", "labelColor": "{vars.fg}"
      },
      "states": { "focused": { "borderColor": "{vars.primary}", "borderWidth": 2 }, "disabled": { "alpha": 0.45 } }
    },

    "card": {
      "base": {
        "shape": "{vars.rLg}", "background": "{vars.surface}", "borderColor": "{vars.border}", "borderWidth": 1,
        "shadowElevation": 0, "shadowColor": "{vars.shadow}", "insetShadeColor": "{vars.none}", "interactionOverlay": "{vars.none}"
      }
    },

    "listTile": {
      "base": {
        "shape": "{vars.r}", "contentPadding": ["{vars.rowPadH}", "{vars.rowPadV}"], "minimumHeight": "{vars.rowH}", "background": "{vars.none}", "selectedBackground": "{vars.accentWash}", "borderWidth": 0, "shadowElevation": 0,
        "titleForeground": "{vars.fg}", "subtitleForeground": "{vars.mutedFg}",
        "selectedTitleForeground": "{vars.primary}", "selectedSubtitleForeground": "{vars.mutedFg}",
        "interactionOverlay": "{vars.none}"
      },
      "states": {
        "hovered": { "interactionOverlay": ["gradient", "{vars.wash}", "{vars.wash}"] },
        "pressed": { "interactionOverlay": ["gradient", "{vars.wash}", "{vars.wash}"] },
        "focused": { "interactionOverlay": ["gradient", "{vars.wash}", "{vars.wash}"] }
      }
    },

    "icon": { "base": { "size": 18 } },

    "separator": { "base": { "color": "{vars.border}", "highlightColor": "{vars.none}", "thickness": 1 } },

    "dialog": {
      "base": {
        "shape": "{vars.rLg}", "panelBackground": "{vars.surface}", "panelBorderColor": "{vars.skyBorder}", "panelBorderWidth": 1,
        "panelGlowColor": "{vars.none}", "panelBottomRimColor": null, "panelShadowElevation": 0, "panelShadowColor": "{vars.shadow}",
        "titleBarBackground": "{vars.surface}", "titleBarForeground": "{vars.fg}", "titleBarBorderColor": "{vars.none}", "titleBarDividerThickness": 0,
        "footerBackground": "{vars.surface}", "footerBorderColor": "{vars.none}", "footerDividerThickness": 0,
        "scrimColor": "#000000B3", "descriptionForeground": "{vars.mutedFg}",
        "closeCapBackground": "{vars.none}", "closeCapForeground": "{vars.mutedFg}", "closeCapBorderColor": "{vars.none}", "closeCapBorderWidth": 0,
        "closeCapGlowColor": "{vars.none}", "closeCapShape": "{vars.rSm}", "closeCapElevation": 0, "closeCapRaisedElevation": 0, "closeCapPressedElevation": 0,
        "closeCapTint": "{vars.none}", "closeCapFocusBorderColor": "{vars.ring}", "closeScaleHover": 1, "closeScalePressed": 1
      },
      "states": {
        "hovered": { "closeCapBackground": "{vars.wash}", "closeCapForeground": "{vars.primary}" },
        "pressed": { "closeCapBackground": "{vars.wash}", "closeCapForeground": "{vars.primary}" },
        "focused": { "closeCapForeground": "{vars.primary}" }
      }
    },

    "dropdownMenu": {
      "base": {
        "panelBackground": "{vars.raised}", "panelShape": "{vars.r}", "panelBorderColor": "{vars.skyBorder}", "panelBorderWidth": 1, "panelGlowColor": "{vars.none}",
        "panelShadowElevation": 0, "panelShadowColor": "{vars.shadow}", "iconSize": 16, "itemShape": "{vars.rSm}", "itemForeground": "{vars.fg}",
        "itemActiveBackground": "{vars.accentWash}", "itemSelectedBackground": "{vars.accentWash}", "itemActiveForeground": "{vars.primary}", "itemActiveElevation": 0,
        "itemHoverScale": 1, "itemPressedScale": 1, "itemMutedForeground": "{vars.mutedFg}", "groupLabelForeground": "{vars.mutedFg}",
        "separatorBrush": "{vars.border}", "separatorThickness": 1,
        "itemBorderColor": "{vars.none}", "itemBorderWidth": 0, "itemGlowColor": "{vars.none}", "itemActiveBorderColor": "{vars.none}",
        "itemOrbColor": null, "itemBottomRimColor": null, "itemShadowColor": "{vars.none}", "itemOverlayBrush": "{vars.none}",
        "itemIconTint": "{vars.mutedFg}", "itemDestructiveBackground": "{vars.muted}", "itemDestructiveForeground": "{vars.destructive}"
      },
      "states": {
        "hovered":  { "itemIconTint": "{vars.primary}", "itemBackground": "{vars.wash}" },
        "focused":  { "itemIconTint": "{vars.primary}", "itemBackground": "{vars.wash}" },
        "pressed":  { "itemIconTint": "{vars.primary}", "itemBackground": "{vars.wash}" },
        "selected": { "itemIconTint": "{vars.primary}", "itemBackground": "{vars.accentWash}" }
      }
    },

    "tooltip": {
      "base": { "background": "{vars.primary}", "foreground": "{vars.primaryFg}", "shape": "{vars.rSm}", "borderWidth": 0, "shadowElevation": 0 }
    },

    "autocomplete": {
      "base": {
        "panelBackground": "{vars.raised}", "panelShape": "{vars.r}", "panelBorderColor": "{vars.skyBorder}", "panelBorderWidth": 1, "panelGlowColor": "{vars.none}",
        "panelShadowElevation": 0, "panelShadowColor": "{vars.shadow}", "panelBottomRimColor": null,
        "dividerColor": "{vars.border}", "dividerSecondaryColor": "{vars.none}",
        "itemBackground": "{vars.none}", "highlightedItemBackground": "{vars.wash}", "itemForeground": "{vars.fg}", "highlightedItemForeground": "{vars.primary}",
        "itemShape": "{vars.rSm}", "itemBorderColor": "{vars.none}", "itemBorderWidth": 0, "itemShadowElevation": 0, "itemInnerGlowColor": "{vars.none}",
        "itemInteractionOverlay": "{vars.none}", "itemInteractionTint": "{vars.none}", "itemHoverScale": 1, "itemPressedScale": 1
      },
      "states": {
        "hovered": { "itemBackground": "{vars.wash}" },
        "focused": { "itemBackground": "{vars.wash}" },
        "pressed": { "itemBackground": "{vars.wash}" }
      }
    },

    "bottomSheet": {
      "base": {
        "background": "{vars.surface}", "foreground": "{vars.fg}", "shape": ["{vars.rXl}", "{vars.rXl}", 0, 0], "borderColor": "{vars.skyBorder}", "borderWidth": 1,
        "shadowElevation": 0, "shadowColor": "{vars.shadow}", "innerGlowColor": "{vars.none}", "bottomRimColor": null, "orbColor": null, "overlayBrush": "{vars.none}",
        "handleColor": "{vars.primary}", "handleBrush": "{vars.primary}"
      }
    },

    "modalBottomSheet": {
      "base": {
        "background": "{vars.surface}", "foreground": "{vars.fg}", "shape": ["{vars.rXl}", "{vars.rXl}", 0, 0], "borderColor": "{vars.skyBorder}", "borderWidth": 1,
        "shadowElevation": 0, "shadowColor": "{vars.shadow}", "innerGlowColor": "{vars.none}", "bottomRimColor": null, "orbColor": null, "overlayBrush": "{vars.none}",
        "handleColor": "{vars.primary}", "handleBrush": "{vars.primary}", "scrimColor": "#000000B3", "scrimBrush": "#000000B3"
      }
    },

    "drawer": {
      "base": {
        "background": "{vars.surface}", "foreground": "{vars.fg}", "shape": "rect", "borderColor": "{vars.border}", "borderWidth": 1,
        "shadowElevation": 0, "shadowColor": "{vars.shadow}", "innerGlowColor": "{vars.none}", "bottomRimColor": null, "orbColor": null, "overlayBrush": "{vars.none}",
        "scrimColor": "#000000B3", "scrimBrush": "#000000B3"
      }
    },

    "loading": {
      "base": {
        "color": "{vars.primary}", "trackColor": "{vars.muted}", "fillBrush": "{vars.primary}", "glossBrush": "{vars.none}", "highlightColor": "{vars.none}",
        "trackBackground": "{vars.muted}", "trackBorderColor": "{vars.none}", "trackBorderWidth": 0, "trackGlowColor": "{vars.none}", "trackBottomRimColor": null,
        "linearShape": "pill", "segmentBackground": "{vars.primary}", "segmentBorderColor": "{vars.none}", "ringBorderColor": "{vars.none}",
        "skeletonBackground": "{vars.muted}", "skeletonShimmerColor": "{vars.wash}"
      }
    },

    "avatar": {
      "base": {
        "shape": "pill", "background": "{vars.muted}", "initialsBackground": "{vars.muted}", "foreground": "{vars.fg}", "borderColor": "{vars.skyBorder}", "borderWidth": 1,
        "borderBrush": "{vars.none}", "shadowElevation": 0, "shadowColor": "{vars.none}", "innerGlowColor": "{vars.none}", "bottomRimColor": null,
        "imageOverlay": "{vars.none}", "interactionOverlay": "{vars.none}"
      }
    },

    "radioGroup": {
      "base": {
        "indicatorShape": "pill", "indicatorBackground": "{vars.surface}", "selectedIndicatorBackground": "{vars.surface}", "indicatorSize": [18, 18], "dotSize": 9,
        "dotColor": "{vars.primary}", "dotBrush": "{vars.primary}", "dotShape": "pill", "indicatorBorderColor": "{vars.primary}", "indicatorBorderWidth": 1,
        "labelColor": "{vars.fg}", "selectedLabelColor": "{vars.primary}", "indicatorGlowColor": "{vars.none}", "indicatorElevation": 0, "indicatorBottomRimColor": null,
        "indicatorShadows": ["{vars.none}"], "indicatorHoverScale": 1, "indicatorPressedScale": 1,
        "indicatorInteractionOverlay": "{vars.none}", "indicatorInteractionRim": "{vars.none}", "indicatorInteractionTint": "{vars.none}"
      },
      "states": { "disabled": { "alpha": 0.45 }, "focused": { "indicatorBorderColor": "{vars.ring}", "indicatorBorderWidth": 2 } }
    },

    "triStateCheckbox": {
      "base": {
        "faceShape": "{vars.rSm}", "faceSize": [18, 18], "faceBackground": "{vars.surface}", "faceBorderColor": "{vars.primary}", "faceBorderWidth": 1,
        "selectedFaceBackground": "{vars.primary}", "indeterminateFaceBackground": "{vars.primary}", "selectedFaceBorderColor": "{vars.primary}",
        "selectedFaceForeground": "{vars.primaryFg}", "dashBrush": "{vars.primaryFg}", "faceGlowColor": "{vars.none}", "selectedFaceGlowColor": "{vars.none}",
        "faceElevation": 0, "faceBottomRimColor": null, "faceShadows": ["{vars.none}"], "faceInteractionOverlay": "{vars.none}", "faceInteractionRim": "{vars.none}",
        "faceInteractionTint": "{vars.none}", "faceHoverScale": 1, "facePressedScale": 1
      },
      "states": { "disabled": { "faceAlpha": 0.45 }, "focused": { "faceBorderColor": "{vars.ring}", "faceBorderWidth": 2 } }
    },

    "disclosure": {
      "base": {
        "background": "{vars.surface}", "foreground": "{vars.fg}", "shape": "{vars.r}", "borderColor": "{vars.border}", "borderWidth": 1, "shadowElevation": 0,
        "shadows": ["{vars.none}"], "innerGlowColor": "{vars.none}", "bottomRimColor": null, "headerBackground": "{vars.none}", "contentBackground": "{vars.none}",
        "chevronForeground": "{vars.mutedFg}", "headerPressedScale": 1,
        "headerInteractionOverlay": "{vars.none}", "headerInteractionRim": "{vars.none}", "headerInteractionTint": "{vars.none}"
      },
      "states": {
        "hovered": { "headerBackground": "{vars.wash}" },
        "pressed": { "headerBackground": "{vars.wash}" },
        "focused": { "headerBackground": "{vars.wash}", "borderColor": "{vars.ring}" }
      }
    },

    "pullToRefresh": {
      "base": {
        "indicatorShape": "pill", "indicatorBackground": "{vars.raised}", "indicatorBorderColor": "{vars.skyBorder}", "indicatorBorderWidth": 1, "indicatorShadowElevation": 0,
        "indicatorShadowColor": "{vars.shadow}", "indicatorInnerGlowColor": "{vars.none}", "indicatorBottomRimColor": null,
        "indicatorTrackBackground": "{vars.muted}", "indicatorProgressBackground": "{vars.primary}"
      }
    },

    "tabGroup": {
      "base": {
        "listBackground": "{vars.muted}", "listShape": "pill", "listBorderColor": "{vars.border}", "listBorderWidth": 1, "listShadowElevation": 0,
        "tabShape": "pill", "selectedTabBackground": "{vars.primary}", "selectedTabForeground": "{vars.primaryFg}", "unselectedTabForeground": "{vars.mutedFg}",
        "selectedTabBorderColor": "{vars.none}", "tabGlowColor": "{vars.none}", "tabElevation": 0, "tabHoverScale": 1, "tabPressedScale": 1
      }
    },

    "segmentedButton": {
      "base": {
        "background": "{vars.surface}", "foreground": "{vars.fg}", "borderColor": "{vars.border}", "borderWidth": 1, "shadowElevation": 0,
        "interactionOverlay": "{vars.none}", "interactionRim": "{vars.none}", "motion": { "hoverScale": 1, "pressedScale": 1 }
      },
      "states": { "hovered": { "background": "{vars.wash}" }, "selected": { "background": "{vars.accentWash}" } }
    },

    "scrollbar": {
      "base": { "trackBackground": "{vars.none}", "thumbBackground": "{vars.border}", "thumbBorderColor": "{vars.none}", "thumbInnerGlowColor": "{vars.none}", "thumbBottomRimColor": null, "trackInnerGlowColor": "{vars.none}", "trackBottomRimColor": null, "thumbInteractionOverlay": "{vars.none}" },
      "states": { "hovered": { "thumbBackground": "{vars.primary}" }, "pressed": { "thumbBackground": "{vars.primary}" } }
    },

    "snackbar": {
      "base": { "background": "{vars.raised}", "foreground": "{vars.fg}", "borderColor": "{vars.skyBorder}", "borderWidth": 1, "shape": "{vars.r}", "shadowElevation": 0, "shadowColor": "{vars.shadow}" }
    },

    "topAppBar": { "base": { "background": "{vars.bg}", "separatorColor": "{vars.none}" } },

    "bottomNavigationBar": {
      "variants": {
        "main": {
          "base": {
            "background": "{vars.bg}", "foreground": "{vars.fg}", "shape": "rect", "borderWidth": 0, "shadowElevation": 0,
            "minimumHeight": 64, "contentPadding": [8, 6], "itemSpacing": 4,
            "overlayBrush": ["linear", 180, ["{vars.border}", 0], ["{vars.border}", 0.02], ["#00000000", 0.02], ["#00000000", 1]]
          }
        },
        "item": {
          "base": {
            "background": "{vars.none}", "foreground": "{vars.mutedFg}", "shape": "pill", "minimumHeight": 50, "iconSize": 20, "borderWidth": 0, "borderColor": "{vars.none}",
            "shadowElevation": 0, "innerGlowColor": "{vars.none}", "bottomRimColor": null, "orbColor": null, "overlayBrush": "{vars.none}",
            "hoverScale": 1, "pressedScale": 1, "labelStyle": { "fontSize": 12, "fontWeight": 500 }
          },
          "states": {
            "hovered":  { "background": "{vars.wash}", "foreground": "{vars.fg}" },
            "pressed":  { "background": "{vars.wash}", "foreground": "{vars.fg}" },
            "focused":  { "background": "{vars.wash}", "foreground": "{vars.fg}", "borderWidth": 2, "borderColor": "{vars.ring}" },
            "selected": { "background": "{vars.accentWash}", "foreground": "{vars.primary}", "labelStyle": { "fontWeight": 700 } },
            "disabled": { "alpha": 0.45 }
          }
        }
      }
    },

    "sidebar": {
      "variants": {
        "root": {
          "base": {
            "background": "{vars.bg}", "foreground": "{vars.fg}", "shape": "rect", "borderWidth": 0, "shadowElevation": 0,
            "overlayBrush": ["linear", 90, ["#00000000", 0], ["#00000000", 0.995], ["{vars.border}", 0.995], ["{vars.border}", 1]]
          }
        },
        "header": { "base": { "background": "{vars.none}", "dividerColor": "{vars.none}", "dividerWidth": 0, "dividerHighlightColor": "{vars.none}" } },
        "footer": { "base": { "background": "{vars.none}", "dividerColor": "{vars.border}", "dividerWidth": 1, "dividerHighlightColor": "{vars.none}" } },
        "group": {
          "base": {
            "labelForeground": "{vars.mutedFg}", "labelHoveredBackground": "{vars.wash}", "labelFocusedBackground": "{vars.wash}", "labelPressedBackground": "{vars.wash}",
            "labelBorderColor": "{vars.none}", "labelBorderWidth": 0, "labelInnerGlowColor": "{vars.none}", "labelShape": "{vars.r}", "labelOverlayBrush": "{vars.none}",
            "separatorBrush": "{vars.border}"
          }
        },
        "item": {
          "base": {
            "background": "{vars.none}", "foreground": "{vars.fg}", "iconTint": "{vars.mutedFg}", "iconSize": 18, "shape": "{vars.r}", "borderWidth": 0, "borderColor": "{vars.none}",
            "shadowElevation": 0, "innerGlowColor": "{vars.none}", "bottomRimColor": null, "orbColor": null, "overlayBrush": "{vars.none}",
            "hoverScale": 1, "pressedScale": 1, "hoverBackground": "{vars.wash}", "focusBackground": "{vars.wash}", "pressedBackground": "{vars.wash}",
            "selectedBackground": "{vars.accentWash}", "selectedIndicatorColor": "{vars.primary}", "selectedIndicatorBrush": "{vars.primary}", "selectedIndicatorWidth": 3
          },
          "states": {
            "hovered":  { "background": "{vars.wash}", "iconTint": "{vars.primary}" },
            "focused":  { "background": "{vars.wash}", "iconTint": "{vars.primary}", "borderWidth": 2, "borderColor": "{vars.ring}" },
            "pressed":  { "background": "{vars.wash}", "iconTint": "{vars.primary}" },
            "selected": { "background": "{vars.accentWash}", "foreground": "{vars.primary}", "iconTint": "{vars.primary}", "labelStyle": { "fontWeight": 700 } }
          }
        }
      }
    },

    "mediaCard": {
      "variants": {
        "root": {
          "base": { "background": "{vars.none}", "shape": "{vars.rLg}", "borderWidth": 0, "borderColor": "{vars.none}" },
          "states": {
            "hovered": { "highlightBackground": ["gradient", "{vars.wash}", "{vars.wash}"], "borderWidth": 1, "borderColor": "{vars.primary}", "shadowElevation": 0, "innerGlowColor": "{vars.none}" },
            "pressed": { "highlightBackground": ["gradient", "{vars.wash}", "{vars.wash}"], "borderWidth": 1, "borderColor": "{vars.primary}", "shadowElevation": 0, "innerGlowColor": "{vars.none}", "scale": 0.98 },
            "focused": { "highlightBackground": ["gradient", "{vars.wash}", "{vars.wash}"], "borderColor": "{vars.ring}", "borderWidth": 2, "shadowElevation": 0, "innerGlowColor": "{vars.none}" },
            "error":   { "background": ["alpha", "{vars.destructive}", 0.14] }
          }
        },
        "artwork": { "base": { "shape": "{vars.r}" } },
        "info": { "base": { "titleStyle": { "fontSize": 14, "fontWeight": 700 } } }
      }
    },

    "mediaListTile": {
      "base": { "shape": "{vars.r}" },
      "states": {
        "hovered":  { "background": ["gradient", "{vars.wash}", "{vars.wash}"] },
        "pressed":  { "background": ["gradient", "{vars.wash}", "{vars.wash}"] },
        "selected": { "background": "{vars.accentWash}", "titleForeground": "{vars.primary}" }
      }
    },

    "mediaArtwork": { "base": { "shape": "{vars.r}", "background": "{vars.muted}", "borderColor": "{vars.skyBorder}", "borderWidth": 1 } },

    "floatingPlayer": {
      "variants": {
        "root": { "base": { "background": "{vars.raised}", "shape": ["{vars.rLg}", "{vars.rLg}", "{vars.r}", "{vars.r}"], "borderColor": "{vars.skyBorder}", "borderWidth": 1, "shadowElevation": 0, "horizontalMargin": 10 } },
        "artwork": { "base": { "shape": "{vars.rSm}", "background": "{vars.muted}" } },
        "info": { "base": { "titleStyle": { "fontWeight": 700 } } }
      }
    },

    "largePlayer": {
      "variants": {
        "artwork": { "base": { "shape": "{vars.r}", "background": "{vars.muted}" } },
        "info": { "base": { "titleStyle": { "fontWeight": 700 } } },
        "transport": { "base": { "activeTint": "{vars.primary}", "inactiveTint": "{vars.mutedFg}" } }
      }
    },

    "expandedPlayer": {
      "variants": {
        "artwork": { "base": { "shape": "{vars.rXl}", "background": "{vars.muted}" } },
        "info": { "base": { "titleStyle": { "fontWeight": 700 } } },
        "transport": { "base": { "activeTint": "{vars.primary}", "inactiveTint": "{vars.mutedFg}", "playIconSize": 28 } },
        "lyrics": { "base": { "shadowElevation": 0 } }
      }
    },

    "playerQueue": {
      "variants": {
        "row": {
          "base": { "thumbShape": "{vars.rSm}", "thumbBackground": "{vars.muted}" },
          "states": { "selected": { "titleStyle": { "fontWeight": 700, "color": "{vars.primary}" } } }
        }
      }
    },

    "trackList": {
      "variants": {
        "row": {
          "base": { "artworkShape": "{vars.rSm}" },
          "states": { "selected": { "background": "{vars.accentWash}", "titleStyle": { "fontWeight": 700, "color": "{vars.primary}" } } }
        }
      }
    },

    "trackOptions": { "base": { "headerArtworkShape": "{vars.r}" } },

    "collectionHeader": { "base": { "artworkShape": "{vars.rLg}", "collapsedArtworkShape": "{vars.rSm}" } },

    "featuredCarousel": { "base": { "cardShape": "{vars.rXl}" } },

    "section": { "header": { "base": { "titleStyle": { "fontSize": 20, "fontWeight": 700 } } } },

    "emptyState": { "base": { "iconBoxShape": "{vars.r}", "iconBoxBackground": "{vars.muted}", "iconBoxBorderColor": "{vars.skyBorder}" } },

    "loginRequired": { "base": { "badgeShape": "{vars.r}", "badgeBackground": "{vars.muted}" } },

    "connectBanner": {
      "variants": { "row": { "base": { "shape": "{vars.r}" } } }
    }
  }
}
"""

/** Default Spotify-inspired OLED Black & Sky-Blue theme. */
internal val LUNA_JSON: String = lunaThemeJson(
    id = "luna",
    name = "Luna Spotify Black",
    description = "Spotify-inspired pitch-black OLED canvas paired with electric sky-blue accents.",
    defaultAccent = "sky",
    bgDark = "#000000",
    bgTopDark = "#061324",
    surfaceDark = "#0D1117",
    raisedDark = "#141C28",
    mutedDark = "#1A2638",
    borderDark = "#1E3048",
    skyBorderDark = "#38BDF855",
)

/** Deep cosmic obsidian with saturated electric azure glow. */
internal val LUNA_ABYSS_JSON: String = lunaThemeJson(
    id = "luna-abyss",
    name = "Luna Deep Sky",
    description = "Deep abyssal black surfaces with neon electric azure highlights.",
    defaultAccent = "azure",
    bgDark = "#020307",
    bgTopDark = "#071A33",
    surfaceDark = "#070E18",
    raisedDark = "#0D1A2B",
    mutedDark = "#132540",
    borderDark = "#1B3B64",
    skyBorderDark = "#0EA5E966",
)

/** Frosted dark slate with crisp moonlight ice-blue accents. */
internal val LUNA_FROST_JSON: String = lunaThemeJson(
    id = "luna-frost",
    name = "Luna Moon Ice",
    description = "Midnight slate-black surfaces illuminated with bright moonlight ice-blue.",
    defaultAccent = "ice",
    bgDark = "#05070B",
    bgTopDark = "#0B1626",
    surfaceDark = "#0C121C",
    raisedDark = "#141E2E",
    mutedDark = "#1B2940",
    borderDark = "#263B57",
    skyBorderDark = "#7DD3FC55",
)
