package androidx.compose.material3;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.material3.tokens.FilledIconButtonTokens;
import androidx.compose.material3.tokens.FilledTonalIconButtonTokens;
import androidx.compose.material3.tokens.LargeIconButtonTokens;
import androidx.compose.material3.tokens.MediumIconButtonTokens;
import androidx.compose.material3.tokens.OutlinedIconButtonTokens;
import androidx.compose.material3.tokens.SmallIconButtonTokens;
import androidx.compose.material3.tokens.StandardIconButtonTokens;
import androidx.compose.material3.tokens.XLargeIconButtonTokens;
import androidx.compose.material3.tokens.XSmallIconButtonTokens;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.DpKt;
import com.heytap.accessory.constant.AFConstants;
import kotlin.ULong;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class IconButtonDefaults {
    public static final IconButtonDefaults INSTANCE = new IconButtonDefaults();
    public static final float extraSmallIconSize = XSmallIconButtonTokens.INSTANCE.m2576getIconSizeD9Ej5fM();
    public static final float smallIconSize = SmallIconButtonTokens.INSTANCE.m2445getIconSizeD9Ej5fM();
    public static final float mediumIconSize = MediumIconButtonTokens.INSTANCE.m2269getIconSizeD9Ej5fM();
    public static final float largeIconSize = LargeIconButtonTokens.INSTANCE.m2218getIconSizeD9Ej5fM();
    public static final float extraLargeIconSize = XLargeIconButtonTokens.INSTANCE.m2567getIconSizeD9Ej5fM();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class IconButtonWidthOption {
        public static final Companion Companion = new Companion();

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Companion {
            /* renamed from: getNarrow-rc6NtMs, reason: not valid java name */
            public final int m1367getNarrowrc6NtMs() {
                return 0;
            }

            /* renamed from: getUniform-rc6NtMs, reason: not valid java name */
            public final int m1368getUniformrc6NtMs() {
                return 1;
            }

            /* renamed from: getWide-rc6NtMs, reason: not valid java name */
            public final int m1369getWiderc6NtMs() {
                return 2;
            }
        }

        /* renamed from: toString-impl, reason: not valid java name */
        public static String m1366toStringimpl(int i) {
            return i == 0 ? "Narrow" : i == 1 ? "Uniform" : i == 2 ? "Wide" : "Unknown";
        }
    }

    /* renamed from: getExtraLargeIconSize-D9Ej5fM$annotations, reason: not valid java name */
    public static /* synthetic */ void m1339getExtraLargeIconSizeD9Ej5fM$annotations() {
    }

    /* renamed from: getExtraSmallIconSize-D9Ej5fM$annotations, reason: not valid java name */
    public static /* synthetic */ void m1340getExtraSmallIconSizeD9Ej5fM$annotations() {
    }

    /* renamed from: getLargeIconSize-D9Ej5fM$annotations, reason: not valid java name */
    public static /* synthetic */ void m1341getLargeIconSizeD9Ej5fM$annotations() {
    }

    /* renamed from: getMediumIconSize-D9Ej5fM$annotations, reason: not valid java name */
    public static /* synthetic */ void m1342getMediumIconSizeD9Ej5fM$annotations() {
    }

    /* renamed from: getSmallIconSize-D9Ej5fM$annotations, reason: not valid java name */
    public static /* synthetic */ void m1343getSmallIconSizeD9Ej5fM$annotations() {
    }

    /* renamed from: smallContainerSize-N-wlBFI$default, reason: not valid java name */
    public static long m1344smallContainerSizeNwlBFI$default(IconButtonDefaults iconButtonDefaults) {
        float fM4514constructorimpl;
        IconButtonWidthOption.Companion companion = IconButtonWidthOption.Companion;
        int iM1368getUniformrc6NtMs = companion.m1368getUniformrc6NtMs();
        iconButtonDefaults.getClass();
        if (iM1368getUniformrc6NtMs == companion.m1367getNarrowrc6NtMs()) {
            SmallIconButtonTokens smallIconButtonTokens = SmallIconButtonTokens.INSTANCE;
            fM4514constructorimpl = Dp.m4514constructorimpl(smallIconButtonTokens.m2447getNarrowTrailingSpaceD9Ej5fM() + smallIconButtonTokens.m2446getNarrowLeadingSpaceD9Ej5fM());
        } else if (iM1368getUniformrc6NtMs == companion.m1368getUniformrc6NtMs()) {
            SmallIconButtonTokens smallIconButtonTokens2 = SmallIconButtonTokens.INSTANCE;
            fM4514constructorimpl = Dp.m4514constructorimpl(smallIconButtonTokens2.m2443getDefaultLeadingSpaceD9Ej5fM() + smallIconButtonTokens2.m2443getDefaultLeadingSpaceD9Ej5fM());
        } else if (iM1368getUniformrc6NtMs == companion.m1369getWiderc6NtMs()) {
            SmallIconButtonTokens smallIconButtonTokens3 = SmallIconButtonTokens.INSTANCE;
            fM4514constructorimpl = Dp.m4514constructorimpl(smallIconButtonTokens3.m2450getWideTrailingSpaceD9Ej5fM() + smallIconButtonTokens3.m2449getWideLeadingSpaceD9Ej5fM());
        } else {
            fM4514constructorimpl = Dp.m4514constructorimpl(0.0f);
        }
        SmallIconButtonTokens smallIconButtonTokens4 = SmallIconButtonTokens.INSTANCE;
        return DpKt.m4523DpSizeYgX7TsA(Dp.m4514constructorimpl(smallIconButtonTokens4.m2445getIconSizeD9Ej5fM() + fM4514constructorimpl), smallIconButtonTokens4.m2442getContainerHeightD9Ej5fM());
    }

    /* renamed from: defaultIconButtonColors-4WTKRHQ$material3, reason: not valid java name */
    public final IconButtonColors m1345defaultIconButtonColors4WTKRHQ$material3(ColorScheme colorScheme, long j) {
        IconButtonColors defaultIconButtonColorsCached$material3 = colorScheme.getDefaultIconButtonColorsCached$material3();
        if (defaultIconButtonColorsCached$material3 != null) {
            return defaultIconButtonColorsCached$material3;
        }
        Color.Companion companion = Color.Companion;
        IconButtonColors iconButtonColors = new IconButtonColors(companion.m3027getTransparent0d7_KjU(), j, companion.m3027getTransparent0d7_KjU(), ColorKt.Color(Color.m3002getRedimpl(j), Color.m3001getGreenimpl(j), Color.m2999getBlueimpl(j), StandardIconButtonTokens.INSTANCE.getDisabledOpacity(), Color.m3000getColorSpaceimpl(j)));
        colorScheme.setDefaultIconButtonColorsCached$material3(iconButtonColors);
        return iconButtonColors;
    }

    public final IconButtonColors defaultIconButtonVibrantColors$material3(ColorScheme colorScheme) {
        IconButtonColors defaultIconButtonVibrantColorsCached$material3 = colorScheme.getDefaultIconButtonVibrantColorsCached$material3();
        if (defaultIconButtonVibrantColorsCached$material3 != null) {
            return defaultIconButtonVibrantColorsCached$material3;
        }
        Color.Companion companion = Color.Companion;
        long jM3027getTransparent0d7_KjU = companion.m3027getTransparent0d7_KjU();
        StandardIconButtonTokens standardIconButtonTokens = StandardIconButtonTokens.INSTANCE;
        long jFromToken = ColorSchemeKt.fromToken(colorScheme, standardIconButtonTokens.getColor());
        long jM3027getTransparent0d7_KjU2 = companion.m3027getTransparent0d7_KjU();
        long jFromToken2 = ColorSchemeKt.fromToken(colorScheme, standardIconButtonTokens.getDisabledColor());
        IconButtonColors iconButtonColors = new IconButtonColors(jM3027getTransparent0d7_KjU, jFromToken, jM3027getTransparent0d7_KjU2, ColorKt.Color(Color.m3002getRedimpl(jFromToken2), Color.m3001getGreenimpl(jFromToken2), Color.m2999getBlueimpl(jFromToken2), standardIconButtonTokens.getDisabledOpacity(), Color.m3000getColorSpaceimpl(jFromToken2)));
        colorScheme.setDefaultIconButtonVibrantColorsCached$material3(iconButtonColors);
        return iconButtonColors;
    }

    /* renamed from: defaultIconToggleButtonColors-4WTKRHQ$material3, reason: not valid java name */
    public final IconToggleButtonColors m1346defaultIconToggleButtonColors4WTKRHQ$material3(ColorScheme colorScheme, long j) {
        IconToggleButtonColors defaultIconToggleButtonColorsCached$material3 = colorScheme.getDefaultIconToggleButtonColorsCached$material3();
        if (defaultIconToggleButtonColorsCached$material3 != null) {
            return defaultIconToggleButtonColorsCached$material3;
        }
        Color.Companion companion = Color.Companion;
        long jM3027getTransparent0d7_KjU = companion.m3027getTransparent0d7_KjU();
        long jM3027getTransparent0d7_KjU2 = companion.m3027getTransparent0d7_KjU();
        StandardIconButtonTokens standardIconButtonTokens = StandardIconButtonTokens.INSTANCE;
        IconToggleButtonColors iconToggleButtonColors = new IconToggleButtonColors(jM3027getTransparent0d7_KjU, j, jM3027getTransparent0d7_KjU2, ColorKt.Color(Color.m3002getRedimpl(j), Color.m3001getGreenimpl(j), Color.m2999getBlueimpl(j), standardIconButtonTokens.getDisabledOpacity(), Color.m3000getColorSpaceimpl(j)), companion.m3027getTransparent0d7_KjU(), ColorSchemeKt.fromToken(colorScheme, standardIconButtonTokens.getSelectedColor()));
        colorScheme.setDefaultIconToggleButtonColorsCached$material3(iconToggleButtonColors);
        return iconToggleButtonColors;
    }

    public final IconToggleButtonColors defaultIconToggleButtonVibrantColors$material3(ColorScheme colorScheme) {
        IconToggleButtonColors defaultIconToggleButtonVibrantColorsCached$material3 = colorScheme.getDefaultIconToggleButtonVibrantColorsCached$material3();
        if (defaultIconToggleButtonVibrantColorsCached$material3 != null) {
            return defaultIconToggleButtonVibrantColorsCached$material3;
        }
        Color.Companion companion = Color.Companion;
        long jM3027getTransparent0d7_KjU = companion.m3027getTransparent0d7_KjU();
        StandardIconButtonTokens standardIconButtonTokens = StandardIconButtonTokens.INSTANCE;
        long jFromToken = ColorSchemeKt.fromToken(colorScheme, standardIconButtonTokens.getUnselectedColor());
        long jM3027getTransparent0d7_KjU2 = companion.m3027getTransparent0d7_KjU();
        long jFromToken2 = ColorSchemeKt.fromToken(colorScheme, standardIconButtonTokens.getDisabledColor());
        IconToggleButtonColors iconToggleButtonColors = new IconToggleButtonColors(jM3027getTransparent0d7_KjU, jFromToken, jM3027getTransparent0d7_KjU2, ColorKt.Color(Color.m3002getRedimpl(jFromToken2), Color.m3001getGreenimpl(jFromToken2), Color.m2999getBlueimpl(jFromToken2), standardIconButtonTokens.getDisabledOpacity(), Color.m3000getColorSpaceimpl(jFromToken2)), companion.m3027getTransparent0d7_KjU(), ColorSchemeKt.fromToken(colorScheme, standardIconButtonTokens.getSelectedColor()));
        colorScheme.setDefaultIconToggleButtonVibrantColorsCached$material3(iconToggleButtonColors);
        return iconToggleButtonColors;
    }

    /* renamed from: defaultOutlinedIconButtonColors-4WTKRHQ$material3, reason: not valid java name */
    public final IconButtonColors m1347defaultOutlinedIconButtonColors4WTKRHQ$material3(ColorScheme colorScheme, long j) {
        IconButtonColors defaultOutlinedIconButtonColorsCached$material3 = colorScheme.getDefaultOutlinedIconButtonColorsCached$material3();
        if (defaultOutlinedIconButtonColorsCached$material3 != null) {
            return defaultOutlinedIconButtonColorsCached$material3;
        }
        Color.Companion companion = Color.Companion;
        IconButtonColors iconButtonColors = new IconButtonColors(companion.m3027getTransparent0d7_KjU(), j, companion.m3027getTransparent0d7_KjU(), ColorKt.Color(Color.m3002getRedimpl(j), Color.m3001getGreenimpl(j), Color.m2999getBlueimpl(j), OutlinedIconButtonTokens.INSTANCE.getDisabledOpacity(), Color.m3000getColorSpaceimpl(j)));
        colorScheme.setDefaultOutlinedIconButtonColorsCached$material3(iconButtonColors);
        return iconButtonColors;
    }

    public final IconButtonColors defaultOutlinedIconButtonVibrantColors$material3(ColorScheme colorScheme) {
        IconButtonColors defaultOutlinedIconButtonVibrantColorsCached$material3 = colorScheme.getDefaultOutlinedIconButtonVibrantColorsCached$material3();
        if (defaultOutlinedIconButtonVibrantColorsCached$material3 != null) {
            return defaultOutlinedIconButtonVibrantColorsCached$material3;
        }
        Color.Companion companion = Color.Companion;
        long jM3027getTransparent0d7_KjU = companion.m3027getTransparent0d7_KjU();
        OutlinedIconButtonTokens outlinedIconButtonTokens = OutlinedIconButtonTokens.INSTANCE;
        long jFromToken = ColorSchemeKt.fromToken(colorScheme, outlinedIconButtonTokens.getColor());
        long jM3027getTransparent0d7_KjU2 = companion.m3027getTransparent0d7_KjU();
        long jFromToken2 = ColorSchemeKt.fromToken(colorScheme, outlinedIconButtonTokens.getDisabledColor());
        IconButtonColors iconButtonColors = new IconButtonColors(jM3027getTransparent0d7_KjU, jFromToken, jM3027getTransparent0d7_KjU2, ColorKt.Color(Color.m3002getRedimpl(jFromToken2), Color.m3001getGreenimpl(jFromToken2), Color.m2999getBlueimpl(jFromToken2), outlinedIconButtonTokens.getDisabledOpacity(), Color.m3000getColorSpaceimpl(jFromToken2)));
        colorScheme.setDefaultOutlinedIconButtonVibrantColorsCached$material3(iconButtonColors);
        return iconButtonColors;
    }

    /* renamed from: defaultOutlinedIconToggleButtonColors-4WTKRHQ$material3, reason: not valid java name */
    public final IconToggleButtonColors m1348defaultOutlinedIconToggleButtonColors4WTKRHQ$material3(ColorScheme colorScheme, long j) {
        IconToggleButtonColors defaultIconToggleButtonColorsCached$material3 = colorScheme.getDefaultIconToggleButtonColorsCached$material3();
        if (defaultIconToggleButtonColorsCached$material3 != null) {
            return defaultIconToggleButtonColorsCached$material3;
        }
        Color.Companion companion = Color.Companion;
        long jM3027getTransparent0d7_KjU = companion.m3027getTransparent0d7_KjU();
        long jM3027getTransparent0d7_KjU2 = companion.m3027getTransparent0d7_KjU();
        OutlinedIconButtonTokens outlinedIconButtonTokens = OutlinedIconButtonTokens.INSTANCE;
        IconToggleButtonColors iconToggleButtonColors = new IconToggleButtonColors(jM3027getTransparent0d7_KjU, j, jM3027getTransparent0d7_KjU2, ColorKt.Color(Color.m3002getRedimpl(j), Color.m3001getGreenimpl(j), Color.m2999getBlueimpl(j), outlinedIconButtonTokens.getDisabledOpacity(), Color.m3000getColorSpaceimpl(j)), ColorSchemeKt.fromToken(colorScheme, outlinedIconButtonTokens.getSelectedContainerColor()), ColorSchemeKt.m1204contentColorFor4WTKRHQ(colorScheme, ColorSchemeKt.fromToken(colorScheme, outlinedIconButtonTokens.getSelectedContainerColor())));
        colorScheme.setDefaultOutlinedIconToggleButtonColorsCached$material3(iconToggleButtonColors);
        return iconToggleButtonColors;
    }

    public final IconToggleButtonColors defaultOutlinedIconToggleButtonVibrantColors$material3(ColorScheme colorScheme) {
        IconToggleButtonColors defaultOutlinedIconToggleButtonVibrantColorsCached$material3 = colorScheme.getDefaultOutlinedIconToggleButtonVibrantColorsCached$material3();
        if (defaultOutlinedIconToggleButtonVibrantColorsCached$material3 != null) {
            return defaultOutlinedIconToggleButtonVibrantColorsCached$material3;
        }
        Color.Companion companion = Color.Companion;
        long jM3027getTransparent0d7_KjU = companion.m3027getTransparent0d7_KjU();
        OutlinedIconButtonTokens outlinedIconButtonTokens = OutlinedIconButtonTokens.INSTANCE;
        long jFromToken = ColorSchemeKt.fromToken(colorScheme, outlinedIconButtonTokens.getUnselectedColor());
        long jM3027getTransparent0d7_KjU2 = companion.m3027getTransparent0d7_KjU();
        long jFromToken2 = ColorSchemeKt.fromToken(colorScheme, outlinedIconButtonTokens.getDisabledColor());
        IconToggleButtonColors iconToggleButtonColors = new IconToggleButtonColors(jM3027getTransparent0d7_KjU, jFromToken, jM3027getTransparent0d7_KjU2, ColorKt.Color(Color.m3002getRedimpl(jFromToken2), Color.m3001getGreenimpl(jFromToken2), Color.m2999getBlueimpl(jFromToken2), outlinedIconButtonTokens.getDisabledOpacity(), Color.m3000getColorSpaceimpl(jFromToken2)), ColorSchemeKt.fromToken(colorScheme, outlinedIconButtonTokens.getSelectedContainerColor()), ColorSchemeKt.fromToken(colorScheme, outlinedIconButtonTokens.getSelectedColor()));
        colorScheme.setDefaultOutlinedIconToggleButtonColorsCached$material3(iconToggleButtonColors);
        return iconToggleButtonColors;
    }

    public final IconButtonColors filledIconButtonColors(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-958304265, i, -1, "androidx.compose.material3.IconButtonDefaults.filledIconButtonColors (IconButtonDefaults.kt:306)");
        }
        IconButtonColors defaultFilledIconButtonColors$material3 = getDefaultFilledIconButtonColors$material3(MaterialTheme.INSTANCE.getColorScheme(composer, 6));
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return defaultFilledIconButtonColors$material3;
    }

    /* renamed from: filledIconButtonColors-ro_MJ88, reason: not valid java name */
    public final IconButtonColors m1349filledIconButtonColorsro_MJ88(long j, long j2, long j3, long j4, Composer composer, int i, int i2) {
        if ((i2 & 1) != 0) {
            j = Color.Companion.m3028getUnspecified0d7_KjU();
        }
        if ((i2 & 2) != 0) {
            j2 = ColorSchemeKt.m1205contentColorForek8zF_U(j, composer, i & 14);
        }
        if ((i2 & 4) != 0) {
            j3 = Color.Companion.m3028getUnspecified0d7_KjU();
        }
        if ((i2 & 8) != 0) {
            j4 = Color.Companion.m3028getUnspecified0d7_KjU();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-245481051, i, -1, "androidx.compose.material3.IconButtonDefaults.filledIconButtonColors (IconButtonDefaults.kt:323)");
        }
        long j5 = j2;
        long j6 = j;
        IconButtonColors iconButtonColorsM1334copyjRlVdoo = getDefaultFilledIconButtonColors$material3(MaterialTheme.INSTANCE.getColorScheme(composer, 6)).m1334copyjRlVdoo(j6, j5, j3, j4);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return iconButtonColorsM1334copyjRlVdoo;
    }

    public final IconToggleButtonColors filledIconToggleButtonColors(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1455160689, i, -1, "androidx.compose.material3.IconButtonDefaults.filledIconToggleButtonColors (IconButtonDefaults.kt:352)");
        }
        IconToggleButtonColors defaultFilledIconToggleButtonColors$material3 = getDefaultFilledIconToggleButtonColors$material3(MaterialTheme.INSTANCE.getColorScheme(composer, 6));
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return defaultFilledIconToggleButtonColors$material3;
    }

    /* renamed from: filledIconToggleButtonColors-5tl4gsc, reason: not valid java name */
    public final IconToggleButtonColors m1350filledIconToggleButtonColors5tl4gsc(long j, long j2, long j3, long j4, long j5, long j6, Composer composer, int i, int i2) {
        long j7;
        long jM3028getUnspecified0d7_KjU = (i2 & 1) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j;
        long jM3028getUnspecified0d7_KjU2 = (i2 & 2) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j2;
        long jM3028getUnspecified0d7_KjU3 = (i2 & 4) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j3;
        long jM3028getUnspecified0d7_KjU4 = (i2 & 8) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j4;
        long jM3028getUnspecified0d7_KjU5 = (i2 & 16) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j5;
        long jM1205contentColorForek8zF_U = (i2 & 32) != 0 ? ColorSchemeKt.m1205contentColorForek8zF_U(jM3028getUnspecified0d7_KjU5, composer, (i >> 12) & 14) : j6;
        if (ComposerKt.isTraceInProgress()) {
            j7 = jM3028getUnspecified0d7_KjU;
            ComposerKt.traceEventStart(1473292947, i, -1, "androidx.compose.material3.IconButtonDefaults.filledIconToggleButtonColors (IconButtonDefaults.kt:376)");
        } else {
            j7 = jM3028getUnspecified0d7_KjU;
        }
        IconToggleButtonColors iconToggleButtonColorsM1374copytNS2XkQ = getDefaultFilledIconToggleButtonColors$material3(MaterialTheme.INSTANCE.getColorScheme(composer, 6)).m1374copytNS2XkQ(j7, jM3028getUnspecified0d7_KjU2, jM3028getUnspecified0d7_KjU3, jM3028getUnspecified0d7_KjU4, jM3028getUnspecified0d7_KjU5, jM1205contentColorForek8zF_U);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return iconToggleButtonColorsM1374copytNS2XkQ;
    }

    public final IconButtonColors filledTonalIconButtonColors(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1145002745, i, -1, "androidx.compose.material3.IconButtonDefaults.filledTonalIconButtonColors (IconButtonDefaults.kt:413)");
        }
        IconButtonColors defaultFilledTonalIconButtonColors$material3 = getDefaultFilledTonalIconButtonColors$material3(MaterialTheme.INSTANCE.getColorScheme(composer, 6));
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return defaultFilledTonalIconButtonColors$material3;
    }

    /* renamed from: filledTonalIconButtonColors-ro_MJ88, reason: not valid java name */
    public final IconButtonColors m1351filledTonalIconButtonColorsro_MJ88(long j, long j2, long j3, long j4, Composer composer, int i, int i2) {
        if ((i2 & 1) != 0) {
            j = Color.Companion.m3028getUnspecified0d7_KjU();
        }
        if ((i2 & 2) != 0) {
            j2 = ColorSchemeKt.m1205contentColorForek8zF_U(j, composer, i & 14);
        }
        if ((i2 & 4) != 0) {
            j3 = Color.Companion.m3028getUnspecified0d7_KjU();
        }
        if ((i2 & 8) != 0) {
            j4 = Color.Companion.m3028getUnspecified0d7_KjU();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(562762851, i, -1, "androidx.compose.material3.IconButtonDefaults.filledTonalIconButtonColors (IconButtonDefaults.kt:431)");
        }
        long j5 = j2;
        long j6 = j;
        IconButtonColors iconButtonColorsM1334copyjRlVdoo = getDefaultFilledTonalIconButtonColors$material3(MaterialTheme.INSTANCE.getColorScheme(composer, 6)).m1334copyjRlVdoo(j6, j5, j3, j4);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return iconButtonColorsM1334copyjRlVdoo;
    }

    public final IconToggleButtonColors filledTonalIconToggleButtonColors(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(656374417, i, -1, "androidx.compose.material3.IconButtonDefaults.filledTonalIconToggleButtonColors (IconButtonDefaults.kt:460)");
        }
        IconToggleButtonColors defaultFilledTonalIconToggleButtonColors$material3 = getDefaultFilledTonalIconToggleButtonColors$material3(MaterialTheme.INSTANCE.getColorScheme(composer, 6));
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return defaultFilledTonalIconToggleButtonColors$material3;
    }

    /* renamed from: filledTonalIconToggleButtonColors-5tl4gsc, reason: not valid java name */
    public final IconToggleButtonColors m1352filledTonalIconToggleButtonColors5tl4gsc(long j, long j2, long j3, long j4, long j5, long j6, Composer composer, int i, int i2) {
        long j7;
        long jM3028getUnspecified0d7_KjU = (i2 & 1) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j;
        long jM1205contentColorForek8zF_U = (i2 & 2) != 0 ? ColorSchemeKt.m1205contentColorForek8zF_U(jM3028getUnspecified0d7_KjU, composer, i & 14) : j2;
        long jM3028getUnspecified0d7_KjU2 = (i2 & 4) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j3;
        long jM3028getUnspecified0d7_KjU3 = (i2 & 8) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j4;
        long jM3028getUnspecified0d7_KjU4 = (i2 & 16) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j5;
        long jM1205contentColorForek8zF_U2 = (i2 & 32) != 0 ? ColorSchemeKt.m1205contentColorForek8zF_U(jM3028getUnspecified0d7_KjU4, composer, (i >> 12) & 14) : j6;
        if (ComposerKt.isTraceInProgress()) {
            j7 = jM3028getUnspecified0d7_KjU;
            ComposerKt.traceEventStart(2130748241, i, -1, "androidx.compose.material3.IconButtonDefaults.filledTonalIconToggleButtonColors (IconButtonDefaults.kt:482)");
        } else {
            j7 = jM3028getUnspecified0d7_KjU;
        }
        IconToggleButtonColors iconToggleButtonColorsM1374copytNS2XkQ = getDefaultFilledTonalIconToggleButtonColors$material3(MaterialTheme.INSTANCE.getColorScheme(composer, 6)).m1374copytNS2XkQ(j7, jM1205contentColorForek8zF_U, jM3028getUnspecified0d7_KjU2, jM3028getUnspecified0d7_KjU3, jM3028getUnspecified0d7_KjU4, jM1205contentColorForek8zF_U2);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return iconToggleButtonColorsM1374copytNS2XkQ;
    }

    public final IconButtonColors getDefaultFilledIconButtonColors$material3(ColorScheme colorScheme) {
        IconButtonColors defaultFilledIconButtonColorsCached$material3 = colorScheme.getDefaultFilledIconButtonColorsCached$material3();
        if (defaultFilledIconButtonColorsCached$material3 != null) {
            return defaultFilledIconButtonColorsCached$material3;
        }
        FilledIconButtonTokens filledIconButtonTokens = FilledIconButtonTokens.INSTANCE;
        long jFromToken = ColorSchemeKt.fromToken(colorScheme, filledIconButtonTokens.getContainerColor());
        long jFromToken2 = ColorSchemeKt.fromToken(colorScheme, filledIconButtonTokens.getColor());
        long jFromToken3 = ColorSchemeKt.fromToken(colorScheme, filledIconButtonTokens.getDisabledContainerColor());
        long jColor = ColorKt.Color(Color.m3002getRedimpl(jFromToken3), Color.m3001getGreenimpl(jFromToken3), Color.m2999getBlueimpl(jFromToken3), filledIconButtonTokens.getDisabledContainerOpacity(), Color.m3000getColorSpaceimpl(jFromToken3));
        long jFromToken4 = ColorSchemeKt.fromToken(colorScheme, filledIconButtonTokens.getDisabledColor());
        IconButtonColors iconButtonColors = new IconButtonColors(jFromToken, jFromToken2, jColor, ColorKt.Color(Color.m3002getRedimpl(jFromToken4), Color.m3001getGreenimpl(jFromToken4), Color.m2999getBlueimpl(jFromToken4), filledIconButtonTokens.getDisabledOpacity(), Color.m3000getColorSpaceimpl(jFromToken4)));
        colorScheme.setDefaultFilledIconButtonColorsCached$material3(iconButtonColors);
        return iconButtonColors;
    }

    public final IconToggleButtonColors getDefaultFilledIconToggleButtonColors$material3(ColorScheme colorScheme) {
        IconToggleButtonColors defaultFilledIconToggleButtonColorsCached$material3 = colorScheme.getDefaultFilledIconToggleButtonColorsCached$material3();
        if (defaultFilledIconToggleButtonColorsCached$material3 != null) {
            return defaultFilledIconToggleButtonColorsCached$material3;
        }
        FilledIconButtonTokens filledIconButtonTokens = FilledIconButtonTokens.INSTANCE;
        long jFromToken = ColorSchemeKt.fromToken(colorScheme, filledIconButtonTokens.getUnselectedContainerColor());
        long jFromToken2 = ColorSchemeKt.fromToken(colorScheme, filledIconButtonTokens.getUnselectedColor());
        long jFromToken3 = ColorSchemeKt.fromToken(colorScheme, filledIconButtonTokens.getDisabledContainerColor());
        long jColor = ColorKt.Color(Color.m3002getRedimpl(jFromToken3), Color.m3001getGreenimpl(jFromToken3), Color.m2999getBlueimpl(jFromToken3), filledIconButtonTokens.getDisabledContainerOpacity(), Color.m3000getColorSpaceimpl(jFromToken3));
        long jFromToken4 = ColorSchemeKt.fromToken(colorScheme, filledIconButtonTokens.getDisabledColor());
        IconToggleButtonColors iconToggleButtonColors = new IconToggleButtonColors(jFromToken, jFromToken2, jColor, ColorKt.Color(Color.m3002getRedimpl(jFromToken4), Color.m3001getGreenimpl(jFromToken4), Color.m2999getBlueimpl(jFromToken4), filledIconButtonTokens.getDisabledOpacity(), Color.m3000getColorSpaceimpl(jFromToken4)), ColorSchemeKt.fromToken(colorScheme, filledIconButtonTokens.getSelectedContainerColor()), ColorSchemeKt.fromToken(colorScheme, filledIconButtonTokens.getSelectedColor()));
        colorScheme.setDefaultFilledIconToggleButtonColorsCached$material3(iconToggleButtonColors);
        return iconToggleButtonColors;
    }

    public final IconButtonColors getDefaultFilledTonalIconButtonColors$material3(ColorScheme colorScheme) {
        IconButtonColors defaultFilledTonalIconButtonColorsCached$material3 = colorScheme.getDefaultFilledTonalIconButtonColorsCached$material3();
        if (defaultFilledTonalIconButtonColorsCached$material3 != null) {
            return defaultFilledTonalIconButtonColorsCached$material3;
        }
        FilledTonalIconButtonTokens filledTonalIconButtonTokens = FilledTonalIconButtonTokens.INSTANCE;
        long jFromToken = ColorSchemeKt.fromToken(colorScheme, filledTonalIconButtonTokens.getContainerColor());
        long jFromToken2 = ColorSchemeKt.fromToken(colorScheme, filledTonalIconButtonTokens.getColor());
        long jFromToken3 = ColorSchemeKt.fromToken(colorScheme, filledTonalIconButtonTokens.getDisabledContainerColor());
        long jColor = ColorKt.Color(Color.m3002getRedimpl(jFromToken3), Color.m3001getGreenimpl(jFromToken3), Color.m2999getBlueimpl(jFromToken3), filledTonalIconButtonTokens.getDisabledContainerOpacity(), Color.m3000getColorSpaceimpl(jFromToken3));
        long jFromToken4 = ColorSchemeKt.fromToken(colorScheme, filledTonalIconButtonTokens.getDisabledColor());
        IconButtonColors iconButtonColors = new IconButtonColors(jFromToken, jFromToken2, jColor, ColorKt.Color(Color.m3002getRedimpl(jFromToken4), Color.m3001getGreenimpl(jFromToken4), Color.m2999getBlueimpl(jFromToken4), filledTonalIconButtonTokens.getDisabledOpacity(), Color.m3000getColorSpaceimpl(jFromToken4)));
        colorScheme.setDefaultFilledTonalIconButtonColorsCached$material3(iconButtonColors);
        return iconButtonColors;
    }

    public final IconToggleButtonColors getDefaultFilledTonalIconToggleButtonColors$material3(ColorScheme colorScheme) {
        IconToggleButtonColors defaultFilledTonalIconToggleButtonColorsCached$material3 = colorScheme.getDefaultFilledTonalIconToggleButtonColorsCached$material3();
        if (defaultFilledTonalIconToggleButtonColorsCached$material3 != null) {
            return defaultFilledTonalIconToggleButtonColorsCached$material3;
        }
        FilledTonalIconButtonTokens filledTonalIconButtonTokens = FilledTonalIconButtonTokens.INSTANCE;
        long jFromToken = ColorSchemeKt.fromToken(colorScheme, filledTonalIconButtonTokens.getUnselectedContainerColor());
        long jFromToken2 = ColorSchemeKt.fromToken(colorScheme, filledTonalIconButtonTokens.getUnselectedColor());
        long jFromToken3 = ColorSchemeKt.fromToken(colorScheme, filledTonalIconButtonTokens.getDisabledContainerColor());
        long jColor = ColorKt.Color(Color.m3002getRedimpl(jFromToken3), Color.m3001getGreenimpl(jFromToken3), Color.m2999getBlueimpl(jFromToken3), filledTonalIconButtonTokens.getDisabledContainerOpacity(), Color.m3000getColorSpaceimpl(jFromToken3));
        long jFromToken4 = ColorSchemeKt.fromToken(colorScheme, filledTonalIconButtonTokens.getDisabledColor());
        IconToggleButtonColors iconToggleButtonColors = new IconToggleButtonColors(jFromToken, jFromToken2, jColor, ColorKt.Color(Color.m3002getRedimpl(jFromToken4), Color.m3001getGreenimpl(jFromToken4), Color.m2999getBlueimpl(jFromToken4), filledTonalIconButtonTokens.getDisabledOpacity(), Color.m3000getColorSpaceimpl(jFromToken4)), ColorSchemeKt.fromToken(colorScheme, filledTonalIconButtonTokens.getSelectedContainerColor()), ColorSchemeKt.fromToken(colorScheme, filledTonalIconButtonTokens.getSelectedColor()));
        colorScheme.setDefaultFilledTonalIconToggleButtonColorsCached$material3(iconToggleButtonColors);
        return iconToggleButtonColors;
    }

    public final IconButtonShapes getDefaultIconButtonShapes$material3(Shapes shapes) {
        IconButtonShapes defaultIconButtonShapesCached$material3 = shapes.getDefaultIconButtonShapesCached$material3();
        if (defaultIconButtonShapesCached$material3 != null) {
            return defaultIconButtonShapesCached$material3;
        }
        SmallIconButtonTokens smallIconButtonTokens = SmallIconButtonTokens.INSTANCE;
        IconButtonShapes iconButtonShapes = new IconButtonShapes(ShapesKt.fromToken(shapes, smallIconButtonTokens.getContainerShapeRound()), ShapesKt.fromToken(shapes, smallIconButtonTokens.getPressedContainerShape()));
        shapes.setDefaultIconButtonShapesCached$material3(iconButtonShapes);
        return iconButtonShapes;
    }

    public final IconToggleButtonShapes getDefaultIconToggleButtonShapes$material3(Shapes shapes) {
        IconToggleButtonShapes defaultIconToggleButtonShapesCached$material3 = shapes.getDefaultIconToggleButtonShapesCached$material3();
        if (defaultIconToggleButtonShapesCached$material3 != null) {
            return defaultIconToggleButtonShapesCached$material3;
        }
        SmallIconButtonTokens smallIconButtonTokens = SmallIconButtonTokens.INSTANCE;
        IconToggleButtonShapes iconToggleButtonShapes = new IconToggleButtonShapes(ShapesKt.fromToken(shapes, smallIconButtonTokens.getContainerShapeRound()), ShapesKt.fromToken(shapes, smallIconButtonTokens.getPressedContainerShape()), ShapesKt.fromToken(shapes, smallIconButtonTokens.getSelectedContainerShapeRound()));
        shapes.setDefaultIconToggleButtonShapesCached$material3(iconToggleButtonShapes);
        return iconToggleButtonShapes;
    }

    /* renamed from: getExtraLargeIconSize-D9Ej5fM, reason: not valid java name */
    public final float m1353getExtraLargeIconSizeD9Ej5fM() {
        return extraLargeIconSize;
    }

    public final Shape getExtraLargePressedShape(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(481568179, i, -1, "androidx.compose.material3.IconButtonDefaults.<get-extraLargePressedShape> (IconButtonDefaults.kt:978)");
        }
        Shape value = ShapesKt.getValue(XLargeIconButtonTokens.INSTANCE.getPressedContainerShape(), composer, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return value;
    }

    public final Shape getExtraLargeRoundShape(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1371354061, i, -1, "androidx.compose.material3.IconButtonDefaults.<get-extraLargeRoundShape> (IconButtonDefaults.kt:968)");
        }
        Shape value = ShapesKt.getValue(XLargeIconButtonTokens.INSTANCE.getContainerShapeRound(), composer, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return value;
    }

    public final Shape getExtraLargeSelectedRoundShape(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1450837075, i, -1, "androidx.compose.material3.IconButtonDefaults.<get-extraLargeSelectedRoundShape> (IconButtonDefaults.kt:983)");
        }
        Shape value = ShapesKt.getValue(XLargeIconButtonTokens.INSTANCE.getSelectedContainerShapeRound(), composer, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return value;
    }

    public final Shape getExtraLargeSelectedSquareShape(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-116183833, i, -1, "androidx.compose.material3.IconButtonDefaults.<get-extraLargeSelectedSquareShape> (IconButtonDefaults.kt:988)");
        }
        Shape value = ShapesKt.getValue(XLargeIconButtonTokens.INSTANCE.getSelectedContainerShapeSquare(), composer, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return value;
    }

    public final Shape getExtraLargeSquareShape(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1416839217, i, -1, "androidx.compose.material3.IconButtonDefaults.<get-extraLargeSquareShape> (IconButtonDefaults.kt:973)");
        }
        Shape value = ShapesKt.getValue(XLargeIconButtonTokens.INSTANCE.getContainerShapeSquare(), composer, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return value;
    }

    /* renamed from: getExtraSmallIconSize-D9Ej5fM, reason: not valid java name */
    public final float m1354getExtraSmallIconSizeD9Ej5fM() {
        return extraSmallIconSize;
    }

    public final Shape getExtraSmallPressedShape(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1061421875, i, -1, "androidx.compose.material3.IconButtonDefaults.<get-extraSmallPressedShape> (IconButtonDefaults.kt:878)");
        }
        Shape value = ShapesKt.getValue(XSmallIconButtonTokens.INSTANCE.getPressedContainerShape(), composer, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return value;
    }

    public final Shape getExtraSmallRoundShape(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1321634995, i, -1, "androidx.compose.material3.IconButtonDefaults.<get-extraSmallRoundShape> (IconButtonDefaults.kt:868)");
        }
        Shape value = ShapesKt.getValue(XSmallIconButtonTokens.INSTANCE.getContainerShapeRound(), composer, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return value;
    }

    public final Shape getExtraSmallSelectedRoundShape(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(370391251, i, -1, "androidx.compose.material3.IconButtonDefaults.<get-extraSmallSelectedRoundShape> (IconButtonDefaults.kt:883)");
        }
        Shape value = ShapesKt.getValue(XSmallIconButtonTokens.INSTANCE.getSelectedContainerShapeRound(), composer, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return value;
    }

    public final Shape getExtraSmallSelectedSquareShape(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(814033279, i, -1, "androidx.compose.material3.IconButtonDefaults.<get-extraSmallSelectedSquareShape> (IconButtonDefaults.kt:888)");
        }
        Shape value = ShapesKt.getValue(XSmallIconButtonTokens.INSTANCE.getSelectedContainerShapeSquare(), composer, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return value;
    }

    public final Shape getExtraSmallSquareShape(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(219275465, i, -1, "androidx.compose.material3.IconButtonDefaults.<get-extraSmallSquareShape> (IconButtonDefaults.kt:873)");
        }
        Shape value = ShapesKt.getValue(XSmallIconButtonTokens.INSTANCE.getContainerShapeSquare(), composer, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return value;
    }

    public final Shape getFilledShape(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1542796069, i, -1, "androidx.compose.material3.IconButtonDefaults.<get-filledShape> (IconButtonDefaults.kt:859)");
        }
        Shape value = ShapesKt.getValue(SmallIconButtonTokens.INSTANCE.getContainerShapeRound(), composer, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return value;
    }

    /* renamed from: getLargeIconSize-D9Ej5fM, reason: not valid java name */
    public final float m1355getLargeIconSizeD9Ej5fM() {
        return largeIconSize;
    }

    public final Shape getLargePressedShape(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1695211601, i, -1, "androidx.compose.material3.IconButtonDefaults.<get-largePressedShape> (IconButtonDefaults.kt:953)");
        }
        Shape value = ShapesKt.getValue(LargeIconButtonTokens.INSTANCE.getPressedContainerShape(), composer, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return value;
    }

    public final Shape getLargeRoundShape(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1926537991, i, -1, "androidx.compose.material3.IconButtonDefaults.<get-largeRoundShape> (IconButtonDefaults.kt:943)");
        }
        Shape value = ShapesKt.getValue(LargeIconButtonTokens.INSTANCE.getContainerShapeRound(), composer, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return value;
    }

    public final Shape getLargeSelectedRoundShape(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-987878831, i, -1, "androidx.compose.material3.IconButtonDefaults.<get-largeSelectedRoundShape> (IconButtonDefaults.kt:958)");
        }
        Shape value = ShapesKt.getValue(LargeIconButtonTokens.INSTANCE.getSelectedContainerShapeRound(), composer, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return value;
    }

    public final Shape getLargeSelectedSquareShape(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-577828301, i, -1, "androidx.compose.material3.IconButtonDefaults.<get-largeSelectedSquareShape> (IconButtonDefaults.kt:963)");
        }
        Shape value = ShapesKt.getValue(LargeIconButtonTokens.INSTANCE.getSelectedContainerShapeSquare(), composer, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return value;
    }

    public final Shape getLargeSquareShape(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-137453869, i, -1, "androidx.compose.material3.IconButtonDefaults.<get-largeSquareShape> (IconButtonDefaults.kt:948)");
        }
        Shape value = ShapesKt.getValue(LargeIconButtonTokens.INSTANCE.getContainerShapeSquare(), composer, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return value;
    }

    /* renamed from: getMediumIconSize-D9Ej5fM, reason: not valid java name */
    public final float m1356getMediumIconSizeD9Ej5fM() {
        return mediumIconSize;
    }

    public final Shape getMediumPressedShape(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(72043507, i, -1, "androidx.compose.material3.IconButtonDefaults.<get-mediumPressedShape> (IconButtonDefaults.kt:928)");
        }
        Shape value = ShapesKt.getValue(MediumIconButtonTokens.INSTANCE.getPressedContainerShape(), composer, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return value;
    }

    public final Shape getMediumRoundShape(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-2111840525, i, -1, "androidx.compose.material3.IconButtonDefaults.<get-mediumRoundShape> (IconButtonDefaults.kt:918)");
        }
        Shape value = ShapesKt.getValue(MediumIconButtonTokens.INSTANCE.getContainerShapeRound(), composer, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return value;
    }

    public final Shape getMediumSelectedRoundShape(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1651572077, i, -1, "androidx.compose.material3.IconButtonDefaults.<get-mediumSelectedRoundShape> (IconButtonDefaults.kt:933)");
        }
        Shape value = ShapesKt.getValue(MediumIconButtonTokens.INSTANCE.getSelectedContainerShapeRound(), composer, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return value;
    }

    public final Shape getMediumSelectedSquareShape(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1224712133, i, -1, "androidx.compose.material3.IconButtonDefaults.<get-mediumSelectedSquareShape> (IconButtonDefaults.kt:938)");
        }
        Shape value = ShapesKt.getValue(MediumIconButtonTokens.INSTANCE.getSelectedContainerShapeSquare(), composer, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return value;
    }

    public final Shape getMediumSquareShape(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1471824891, i, -1, "androidx.compose.material3.IconButtonDefaults.<get-mediumSquareShape> (IconButtonDefaults.kt:923)");
        }
        Shape value = ShapesKt.getValue(MediumIconButtonTokens.INSTANCE.getContainerShapeSquare(), composer, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return value;
    }

    public final Shape getOutlinedShape(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1706356635, i, -1, "androidx.compose.material3.IconButtonDefaults.<get-outlinedShape> (IconButtonDefaults.kt:863)");
        }
        Shape value = ShapesKt.getValue(SmallIconButtonTokens.INSTANCE.getContainerShapeRound(), composer, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return value;
    }

    /* renamed from: getSmallIconSize-D9Ej5fM, reason: not valid java name */
    public final float m1357getSmallIconSizeD9Ej5fM() {
        return smallIconSize;
    }

    public final Shape getSmallPressedShape(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-915829737, i, -1, "androidx.compose.material3.IconButtonDefaults.<get-smallPressedShape> (IconButtonDefaults.kt:903)");
        }
        Shape value = ShapesKt.getValue(SmallIconButtonTokens.INSTANCE.getPressedContainerShape(), composer, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return value;
    }

    public final Shape getSmallRoundShape(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(2020124271, i, -1, "androidx.compose.material3.IconButtonDefaults.<get-smallRoundShape> (IconButtonDefaults.kt:893)");
        }
        Shape value = ShapesKt.getValue(SmallIconButtonTokens.INSTANCE.getContainerShapeRound(), composer, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return value;
    }

    public final Shape getSmallSelectedRoundShape(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1359654471, i, -1, "androidx.compose.material3.IconButtonDefaults.<get-smallSelectedRoundShape> (IconButtonDefaults.kt:908)");
        }
        Shape value = ShapesKt.getValue(SmallIconButtonTokens.INSTANCE.getSelectedContainerShapeRound(), composer, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return value;
    }

    public final Shape getSmallSelectedSquareShape(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1665942605, i, -1, "androidx.compose.material3.IconButtonDefaults.<get-SmallSelectedSquareShape> (IconButtonDefaults.kt:913)");
        }
        Shape value = ShapesKt.getValue(SmallIconButtonTokens.INSTANCE.getSelectedContainerShapeSquare(), composer, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return value;
    }

    public final Shape getSmallSquareShape(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(309880915, i, -1, "androidx.compose.material3.IconButtonDefaults.<get-smallSquareShape> (IconButtonDefaults.kt:898)");
        }
        Shape value = ShapesKt.getValue(SmallIconButtonTokens.INSTANCE.getContainerShapeSquare(), composer, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return value;
    }

    public final Shape getStandardShape(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-377108005, i, -1, "androidx.compose.material3.IconButtonDefaults.<get-standardShape> (IconButtonDefaults.kt:855)");
        }
        Shape value = ShapesKt.getValue(SmallIconButtonTokens.INSTANCE.getContainerShapeRound(), composer, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return value;
    }

    public final IconButtonColors iconButtonColors(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1037266503, i, -1, "androidx.compose.material3.IconButtonDefaults.iconButtonColors (IconButtonDefaults.kt:48)");
        }
        long j = ((Color) composer.consume(ContentColorKt.getLocalContentColor())).value;
        IconButtonColors iconButtonColorsM1345defaultIconButtonColors4WTKRHQ$material3 = m1345defaultIconButtonColors4WTKRHQ$material3(MaterialTheme.INSTANCE.getColorScheme(composer, 6), j);
        if (!ULong.m10838equalsimpl0(iconButtonColorsM1345defaultIconButtonColors4WTKRHQ$material3.m1336getContentColor0d7_KjU(), j)) {
            iconButtonColorsM1345defaultIconButtonColors4WTKRHQ$material3 = iconButtonColorsM1345defaultIconButtonColors4WTKRHQ$material3.m1334copyjRlVdoo(iconButtonColorsM1345defaultIconButtonColors4WTKRHQ$material3.containerColor, j, iconButtonColorsM1345defaultIconButtonColors4WTKRHQ$material3.disabledContainerColor, ColorKt.Color(Color.m3002getRedimpl(j), Color.m3001getGreenimpl(j), Color.m2999getBlueimpl(j), StandardIconButtonTokens.INSTANCE.getDisabledOpacity(), Color.m3000getColorSpaceimpl(j)));
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return iconButtonColorsM1345defaultIconButtonColors4WTKRHQ$material3;
    }

    /* renamed from: iconButtonColors-ro_MJ88, reason: not valid java name */
    public final IconButtonColors m1358iconButtonColorsro_MJ88(long j, long j2, long j3, long j4, Composer composer, int i, int i2) {
        if ((i2 & 1) != 0) {
            j = Color.Companion.m3028getUnspecified0d7_KjU();
        }
        if ((i2 & 2) != 0) {
            j2 = ((Color) composer.consume(ContentColorKt.getLocalContentColor())).value;
        }
        if ((i2 & 4) != 0) {
            j3 = Color.Companion.m3028getUnspecified0d7_KjU();
        }
        if ((i2 & 8) != 0) {
            j4 = ColorKt.Color(Color.m3002getRedimpl(j2), Color.m3001getGreenimpl(j2), Color.m2999getBlueimpl(j2), StandardIconButtonTokens.INSTANCE.getDisabledOpacity(), Color.m3000getColorSpaceimpl(j2));
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1639168605, i, -1, "androidx.compose.material3.IconButtonDefaults.iconButtonColors (IconButtonDefaults.kt:84)");
        }
        long j5 = j2;
        long j6 = j;
        IconButtonColors iconButtonColorsM1334copyjRlVdoo = m1345defaultIconButtonColors4WTKRHQ$material3(MaterialTheme.INSTANCE.getColorScheme(composer, 6), ((Color) composer.consume(ContentColorKt.getLocalContentColor())).value).m1334copyjRlVdoo(j6, j5, j3, j4);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return iconButtonColorsM1334copyjRlVdoo;
    }

    public final IconButtonColors iconButtonVibrantColors(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(111454247, i, -1, "androidx.compose.material3.IconButtonDefaults.iconButtonVibrantColors (IconButtonDefaults.kt:116)");
        }
        IconButtonColors iconButtonColorsDefaultIconButtonVibrantColors$material3 = defaultIconButtonVibrantColors$material3(MaterialTheme.INSTANCE.getColorScheme(composer, 6));
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return iconButtonColorsDefaultIconButtonVibrantColors$material3;
    }

    /* renamed from: iconButtonVibrantColors-ro_MJ88, reason: not valid java name */
    public final IconButtonColors m1359iconButtonVibrantColorsro_MJ88(long j, long j2, long j3, long j4, Composer composer, int i, int i2) {
        if ((i2 & 1) != 0) {
            j = Color.Companion.m3028getUnspecified0d7_KjU();
        }
        if ((i2 & 2) != 0) {
            j2 = Color.Companion.m3028getUnspecified0d7_KjU();
        }
        if ((i2 & 4) != 0) {
            j3 = Color.Companion.m3028getUnspecified0d7_KjU();
        }
        if ((i2 & 8) != 0) {
            j4 = ColorKt.Color(Color.m3002getRedimpl(j2), Color.m3001getGreenimpl(j2), Color.m2999getBlueimpl(j2), StandardIconButtonTokens.INSTANCE.getDisabledOpacity(), Color.m3000getColorSpaceimpl(j2));
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1036440437, i, -1, "androidx.compose.material3.IconButtonDefaults.iconButtonVibrantColors (IconButtonDefaults.kt:138)");
        }
        long j5 = j2;
        long j6 = j;
        IconButtonColors iconButtonColorsM1334copyjRlVdoo = defaultIconButtonVibrantColors$material3(MaterialTheme.INSTANCE.getColorScheme(composer, 6)).m1334copyjRlVdoo(j6, j5, j3, j4);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return iconButtonColorsM1334copyjRlVdoo;
    }

    public final IconToggleButtonColors iconToggleButtonColors(Composer composer, int i) {
        composer.startReplaceGroup(-1355771567);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1355771567, i, -1, "androidx.compose.material3.IconButtonDefaults.iconToggleButtonColors (IconButtonDefaults.kt:170)");
        }
        long j = ((Color) composer.consume(ContentColorKt.getLocalContentColor())).value;
        IconToggleButtonColors iconToggleButtonColorsM1346defaultIconToggleButtonColors4WTKRHQ$material3 = m1346defaultIconToggleButtonColors4WTKRHQ$material3(MaterialTheme.INSTANCE.getColorScheme(composer, 6), j);
        if (ULong.m10838equalsimpl0(iconToggleButtonColorsM1346defaultIconToggleButtonColors4WTKRHQ$material3.m1378getContentColor0d7_KjU(), j)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
            return iconToggleButtonColorsM1346defaultIconToggleButtonColors4WTKRHQ$material3;
        }
        IconToggleButtonColors iconToggleButtonColorsM1374copytNS2XkQ = iconToggleButtonColorsM1346defaultIconToggleButtonColors4WTKRHQ$material3.m1374copytNS2XkQ(iconToggleButtonColorsM1346defaultIconToggleButtonColors4WTKRHQ$material3.containerColor, j, iconToggleButtonColorsM1346defaultIconToggleButtonColors4WTKRHQ$material3.disabledContainerColor, ColorKt.Color(Color.m3002getRedimpl(j), Color.m3001getGreenimpl(j), Color.m2999getBlueimpl(j), StandardIconButtonTokens.INSTANCE.getDisabledOpacity(), Color.m3000getColorSpaceimpl(j)), iconToggleButtonColorsM1346defaultIconToggleButtonColors4WTKRHQ$material3.checkedContainerColor, iconToggleButtonColorsM1346defaultIconToggleButtonColors4WTKRHQ$material3.checkedContentColor);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return iconToggleButtonColorsM1374copytNS2XkQ;
    }

    /* renamed from: iconToggleButtonColors-5tl4gsc, reason: not valid java name */
    public final IconToggleButtonColors m1360iconToggleButtonColors5tl4gsc(long j, long j2, long j3, long j4, long j5, long j6, Composer composer, int i, int i2) {
        long j7;
        long jM3028getUnspecified0d7_KjU = (i2 & 1) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j;
        long j8 = (i2 & 2) != 0 ? ((Color) composer.consume(ContentColorKt.getLocalContentColor())).value : j2;
        long jM3028getUnspecified0d7_KjU2 = (i2 & 4) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j3;
        long jColor = (i2 & 8) != 0 ? ColorKt.Color(Color.m3002getRedimpl(j8), Color.m3001getGreenimpl(j8), Color.m2999getBlueimpl(j8), StandardIconButtonTokens.INSTANCE.getDisabledOpacity(), Color.m3000getColorSpaceimpl(j8)) : j4;
        long jM3028getUnspecified0d7_KjU3 = (i2 & 16) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j5;
        long jM3028getUnspecified0d7_KjU4 = (i2 & 32) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j6;
        if (ComposerKt.isTraceInProgress()) {
            j7 = jM3028getUnspecified0d7_KjU;
            ComposerKt.traceEventStart(1402082449, i, -1, "androidx.compose.material3.IconButtonDefaults.iconToggleButtonColors (IconButtonDefaults.kt:209)");
        } else {
            j7 = jM3028getUnspecified0d7_KjU;
        }
        IconToggleButtonColors iconToggleButtonColorsM1374copytNS2XkQ = m1346defaultIconToggleButtonColors4WTKRHQ$material3(MaterialTheme.INSTANCE.getColorScheme(composer, 6), ((Color) composer.consume(ContentColorKt.getLocalContentColor())).value).m1374copytNS2XkQ(j7, j8, jM3028getUnspecified0d7_KjU2, jColor, jM3028getUnspecified0d7_KjU3, jM3028getUnspecified0d7_KjU4);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return iconToggleButtonColorsM1374copytNS2XkQ;
    }

    public final IconToggleButtonColors iconToggleButtonVibrantColors(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1755001127, i, -1, "androidx.compose.material3.IconButtonDefaults.iconToggleButtonVibrantColors (IconButtonDefaults.kt:247)");
        }
        IconToggleButtonColors iconToggleButtonColorsDefaultIconToggleButtonVibrantColors$material3 = defaultIconToggleButtonVibrantColors$material3(MaterialTheme.INSTANCE.getColorScheme(composer, 6));
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return iconToggleButtonColorsDefaultIconToggleButtonVibrantColors$material3;
    }

    /* renamed from: iconToggleButtonVibrantColors-5tl4gsc, reason: not valid java name */
    public final IconToggleButtonColors m1361iconToggleButtonVibrantColors5tl4gsc(long j, long j2, long j3, long j4, long j5, long j6, Composer composer, int i, int i2) {
        long jM3028getUnspecified0d7_KjU = (i2 & 1) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j;
        long jM3028getUnspecified0d7_KjU2 = (i2 & 2) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j2;
        long jM3028getUnspecified0d7_KjU3 = (i2 & 4) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j3;
        long jColor = (i2 & 8) != 0 ? ColorKt.Color(Color.m3002getRedimpl(jM3028getUnspecified0d7_KjU2), Color.m3001getGreenimpl(jM3028getUnspecified0d7_KjU2), Color.m2999getBlueimpl(jM3028getUnspecified0d7_KjU2), StandardIconButtonTokens.INSTANCE.getDisabledOpacity(), Color.m3000getColorSpaceimpl(jM3028getUnspecified0d7_KjU2)) : j4;
        long jM3028getUnspecified0d7_KjU4 = (i2 & 16) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j5;
        long jM3028getUnspecified0d7_KjU5 = (i2 & 32) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j6;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1027328773, i, -1, "androidx.compose.material3.IconButtonDefaults.iconToggleButtonVibrantColors (IconButtonDefaults.kt:273)");
        }
        IconToggleButtonColors iconToggleButtonColorsM1374copytNS2XkQ = defaultIconToggleButtonVibrantColors$material3(MaterialTheme.INSTANCE.getColorScheme(composer, 6)).m1374copytNS2XkQ(jM3028getUnspecified0d7_KjU, jM3028getUnspecified0d7_KjU2, jM3028getUnspecified0d7_KjU3, jColor, jM3028getUnspecified0d7_KjU4, jM3028getUnspecified0d7_KjU5);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return iconToggleButtonColorsM1374copytNS2XkQ;
    }

    public final BorderStroke outlinedIconButtonBorder(boolean z, Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1270640488, i, -1, "androidx.compose.material3.IconButtonDefaults.outlinedIconButtonBorder (IconButtonDefaults.kt:824)");
        }
        long jColor = ((Color) composer.consume(ContentColorKt.getLocalContentColor())).value;
        if (!z) {
            jColor = ColorKt.Color(Color.m3002getRedimpl(jColor), Color.m3001getGreenimpl(jColor), Color.m2999getBlueimpl(jColor), OutlinedIconButtonTokens.INSTANCE.getDisabledOpacity(), Color.m3000getColorSpaceimpl(jColor));
        }
        boolean zChanged = composer.changed(jColor);
        Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
            objRememberedValue = BorderStrokeKt.m156BorderStrokecXLIe8U(SmallIconButtonTokens.INSTANCE.m2448getOutlinedOutlineWidthD9Ej5fM(), jColor);
            composer.updateRememberedValue(objRememberedValue);
        }
        BorderStroke borderStroke = (BorderStroke) objRememberedValue;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return borderStroke;
    }

    public final IconButtonColors outlinedIconButtonColors(Composer composer, int i) {
        composer.startReplaceGroup(1591384183);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1591384183, i, -1, "androidx.compose.material3.IconButtonDefaults.outlinedIconButtonColors (IconButtonDefaults.kt:519)");
        }
        long j = ((Color) composer.consume(ContentColorKt.getLocalContentColor())).value;
        IconButtonColors iconButtonColorsM1347defaultOutlinedIconButtonColors4WTKRHQ$material3 = m1347defaultOutlinedIconButtonColors4WTKRHQ$material3(MaterialTheme.INSTANCE.getColorScheme(composer, 6), j);
        if (ULong.m10838equalsimpl0(iconButtonColorsM1347defaultOutlinedIconButtonColors4WTKRHQ$material3.m1336getContentColor0d7_KjU(), j)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
            return iconButtonColorsM1347defaultOutlinedIconButtonColors4WTKRHQ$material3;
        }
        IconButtonColors iconButtonColorsM1334copyjRlVdoo = iconButtonColorsM1347defaultOutlinedIconButtonColors4WTKRHQ$material3.m1334copyjRlVdoo(iconButtonColorsM1347defaultOutlinedIconButtonColors4WTKRHQ$material3.containerColor, j, iconButtonColorsM1347defaultOutlinedIconButtonColors4WTKRHQ$material3.disabledContainerColor, ColorKt.Color(Color.m3002getRedimpl(j), Color.m3001getGreenimpl(j), Color.m2999getBlueimpl(j), OutlinedIconButtonTokens.INSTANCE.getDisabledOpacity(), Color.m3000getColorSpaceimpl(j)));
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return iconButtonColorsM1334copyjRlVdoo;
    }

    /* renamed from: outlinedIconButtonColors-ro_MJ88, reason: not valid java name */
    public final IconButtonColors m1362outlinedIconButtonColorsro_MJ88(long j, long j2, long j3, long j4, Composer composer, int i, int i2) {
        if ((i2 & 1) != 0) {
            j = Color.Companion.m3028getUnspecified0d7_KjU();
        }
        if ((i2 & 2) != 0) {
            j2 = ((Color) composer.consume(ContentColorKt.getLocalContentColor())).value;
        }
        if ((i2 & 4) != 0) {
            j3 = Color.Companion.m3028getUnspecified0d7_KjU();
        }
        if ((i2 & 8) != 0) {
            j4 = ColorKt.Color(Color.m3002getRedimpl(j2), Color.m3001getGreenimpl(j2), Color.m2999getBlueimpl(j2), OutlinedIconButtonTokens.INSTANCE.getDisabledOpacity(), Color.m3000getColorSpaceimpl(j2));
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1335916251, i, -1, "androidx.compose.material3.IconButtonDefaults.outlinedIconButtonColors (IconButtonDefaults.kt:553)");
        }
        long j5 = j2;
        long j6 = j;
        IconButtonColors iconButtonColorsM1334copyjRlVdoo = m1347defaultOutlinedIconButtonColors4WTKRHQ$material3(MaterialTheme.INSTANCE.getColorScheme(composer, 6), ((Color) composer.consume(ContentColorKt.getLocalContentColor())).value).m1334copyjRlVdoo(j6, j5, j3, j4);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return iconButtonColorsM1334copyjRlVdoo;
    }

    public final BorderStroke outlinedIconButtonVibrantBorder(boolean z, Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-2139728858, i, -1, "androidx.compose.material3.IconButtonDefaults.outlinedIconButtonVibrantBorder (IconButtonDefaults.kt:842)");
        }
        OutlinedIconButtonTokens outlinedIconButtonTokens = OutlinedIconButtonTokens.INSTANCE;
        long value = ColorSchemeKt.getValue(outlinedIconButtonTokens.getOutlineColor(), composer, 6);
        if (!z) {
            value = ColorKt.Color(Color.m3002getRedimpl(value), Color.m3001getGreenimpl(value), Color.m2999getBlueimpl(value), outlinedIconButtonTokens.getDisabledOpacity(), Color.m3000getColorSpaceimpl(value));
        }
        boolean zChanged = composer.changed(value);
        Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
            objRememberedValue = BorderStrokeKt.m156BorderStrokecXLIe8U(SmallIconButtonTokens.INSTANCE.m2448getOutlinedOutlineWidthD9Ej5fM(), value);
            composer.updateRememberedValue(objRememberedValue);
        }
        BorderStroke borderStroke = (BorderStroke) objRememberedValue;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return borderStroke;
    }

    public final IconButtonColors outlinedIconButtonVibrantColors(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-899469399, i, -1, "androidx.compose.material3.IconButtonDefaults.outlinedIconButtonVibrantColors (IconButtonDefaults.kt:587)");
        }
        IconButtonColors iconButtonColorsDefaultOutlinedIconButtonVibrantColors$material3 = defaultOutlinedIconButtonVibrantColors$material3(MaterialTheme.INSTANCE.getColorScheme(composer, 6));
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return iconButtonColorsDefaultOutlinedIconButtonVibrantColors$material3;
    }

    /* renamed from: outlinedIconButtonVibrantColors-ro_MJ88, reason: not valid java name */
    public final IconButtonColors m1363outlinedIconButtonVibrantColorsro_MJ88(long j, long j2, long j3, long j4, Composer composer, int i, int i2) {
        if ((i2 & 1) != 0) {
            j = Color.Companion.m3028getUnspecified0d7_KjU();
        }
        if ((i2 & 2) != 0) {
            j2 = Color.Companion.m3028getUnspecified0d7_KjU();
        }
        if ((i2 & 4) != 0) {
            j3 = Color.Companion.m3028getUnspecified0d7_KjU();
        }
        if ((i2 & 8) != 0) {
            j4 = ColorKt.Color(Color.m3002getRedimpl(j2), Color.m3001getGreenimpl(j2), Color.m2999getBlueimpl(j2), OutlinedIconButtonTokens.INSTANCE.getDisabledOpacity(), Color.m3000getColorSpaceimpl(j2));
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-278201933, i, -1, "androidx.compose.material3.IconButtonDefaults.outlinedIconButtonVibrantColors (IconButtonDefaults.kt:609)");
        }
        long j5 = j2;
        long j6 = j;
        IconButtonColors iconButtonColorsM1334copyjRlVdoo = defaultOutlinedIconButtonVibrantColors$material3(MaterialTheme.INSTANCE.getColorScheme(composer, 6)).m1334copyjRlVdoo(j6, j5, j3, j4);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return iconButtonColorsM1334copyjRlVdoo;
    }

    public final BorderStroke outlinedIconToggleButtonBorder(boolean z, boolean z2, Composer composer, int i) {
        composer.startReplaceGroup(1933433512);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1933433512, i, -1, "androidx.compose.material3.IconButtonDefaults.outlinedIconToggleButtonBorder (IconButtonDefaults.kt:792)");
        }
        if (z2) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
            return null;
        }
        BorderStroke borderStrokeOutlinedIconButtonBorder = outlinedIconButtonBorder(z, composer, (i & 14) | ((i >> 3) & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT));
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return borderStrokeOutlinedIconButtonBorder;
    }

    public final IconToggleButtonColors outlinedIconToggleButtonColors(Composer composer, int i) {
        composer.startReplaceGroup(-834376945);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-834376945, i, -1, "androidx.compose.material3.IconButtonDefaults.outlinedIconToggleButtonColors (IconButtonDefaults.kt:642)");
        }
        long j = ((Color) composer.consume(ContentColorKt.getLocalContentColor())).value;
        IconToggleButtonColors iconToggleButtonColorsM1348defaultOutlinedIconToggleButtonColors4WTKRHQ$material3 = m1348defaultOutlinedIconToggleButtonColors4WTKRHQ$material3(MaterialTheme.INSTANCE.getColorScheme(composer, 6), j);
        if (ULong.m10838equalsimpl0(iconToggleButtonColorsM1348defaultOutlinedIconToggleButtonColors4WTKRHQ$material3.m1378getContentColor0d7_KjU(), j)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
            return iconToggleButtonColorsM1348defaultOutlinedIconToggleButtonColors4WTKRHQ$material3;
        }
        IconToggleButtonColors iconToggleButtonColorsM1374copytNS2XkQ = iconToggleButtonColorsM1348defaultOutlinedIconToggleButtonColors4WTKRHQ$material3.m1374copytNS2XkQ(iconToggleButtonColorsM1348defaultOutlinedIconToggleButtonColors4WTKRHQ$material3.containerColor, j, iconToggleButtonColorsM1348defaultOutlinedIconToggleButtonColors4WTKRHQ$material3.disabledContainerColor, ColorKt.Color(Color.m3002getRedimpl(j), Color.m3001getGreenimpl(j), Color.m2999getBlueimpl(j), OutlinedIconButtonTokens.INSTANCE.getDisabledOpacity(), Color.m3000getColorSpaceimpl(j)), iconToggleButtonColorsM1348defaultOutlinedIconToggleButtonColors4WTKRHQ$material3.checkedContainerColor, iconToggleButtonColorsM1348defaultOutlinedIconToggleButtonColors4WTKRHQ$material3.checkedContentColor);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return iconToggleButtonColorsM1374copytNS2XkQ;
    }

    /* renamed from: outlinedIconToggleButtonColors-5tl4gsc, reason: not valid java name */
    public final IconToggleButtonColors m1364outlinedIconToggleButtonColors5tl4gsc(long j, long j2, long j3, long j4, long j5, long j6, Composer composer, int i, int i2) {
        long j7;
        long jM3028getUnspecified0d7_KjU = (i2 & 1) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j;
        long j8 = (i2 & 2) != 0 ? ((Color) composer.consume(ContentColorKt.getLocalContentColor())).value : j2;
        long jM3028getUnspecified0d7_KjU2 = (i2 & 4) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j3;
        long jColor = (i2 & 8) != 0 ? ColorKt.Color(Color.m3002getRedimpl(j8), Color.m3001getGreenimpl(j8), Color.m2999getBlueimpl(j8), OutlinedIconButtonTokens.INSTANCE.getDisabledOpacity(), Color.m3000getColorSpaceimpl(j8)) : j4;
        long jM3028getUnspecified0d7_KjU3 = (i2 & 16) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j5;
        long jM1205contentColorForek8zF_U = (i2 & 32) != 0 ? ColorSchemeKt.m1205contentColorForek8zF_U(jM3028getUnspecified0d7_KjU3, composer, (i >> 12) & 14) : j6;
        if (ComposerKt.isTraceInProgress()) {
            j7 = jM3028getUnspecified0d7_KjU;
            ComposerKt.traceEventStart(-514625005, i, -1, "androidx.compose.material3.IconButtonDefaults.outlinedIconToggleButtonColors (IconButtonDefaults.kt:681)");
        } else {
            j7 = jM3028getUnspecified0d7_KjU;
        }
        IconToggleButtonColors iconToggleButtonColorsM1374copytNS2XkQ = m1348defaultOutlinedIconToggleButtonColors4WTKRHQ$material3(MaterialTheme.INSTANCE.getColorScheme(composer, 6), ((Color) composer.consume(ContentColorKt.getLocalContentColor())).value).m1374copytNS2XkQ(j7, j8, jM3028getUnspecified0d7_KjU2, jColor, jM3028getUnspecified0d7_KjU3, jM1205contentColorForek8zF_U);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return iconToggleButtonColorsM1374copytNS2XkQ;
    }

    public final BorderStroke outlinedIconToggleButtonVibrantBorder(boolean z, boolean z2, Composer composer, int i) {
        composer.startReplaceGroup(394022990);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(394022990, i, -1, "androidx.compose.material3.IconButtonDefaults.outlinedIconToggleButtonVibrantBorder (IconButtonDefaults.kt:807)");
        }
        if (z2) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
            return null;
        }
        BorderStroke borderStrokeOutlinedIconButtonVibrantBorder = outlinedIconButtonVibrantBorder(z, composer, (i & 14) | ((i >> 3) & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT));
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return borderStrokeOutlinedIconButtonVibrantBorder;
    }

    public final IconToggleButtonColors outlinedIconToggleButtonVibrantColors(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1236236887, i, -1, "androidx.compose.material3.IconButtonDefaults.outlinedIconToggleButtonVibrantColors (IconButtonDefaults.kt:725)");
        }
        IconToggleButtonColors iconToggleButtonColorsDefaultOutlinedIconToggleButtonVibrantColors$material3 = defaultOutlinedIconToggleButtonVibrantColors$material3(MaterialTheme.INSTANCE.getColorScheme(composer, 6));
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return iconToggleButtonColorsDefaultOutlinedIconToggleButtonVibrantColors$material3;
    }

    /* renamed from: outlinedIconToggleButtonVibrantColors-5tl4gsc, reason: not valid java name */
    public final IconToggleButtonColors m1365outlinedIconToggleButtonVibrantColors5tl4gsc(long j, long j2, long j3, long j4, long j5, long j6, Composer composer, int i, int i2) {
        long j7;
        long jM3028getUnspecified0d7_KjU = (i2 & 1) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j;
        long jM3028getUnspecified0d7_KjU2 = (i2 & 2) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j2;
        long jM3028getUnspecified0d7_KjU3 = (i2 & 4) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j3;
        long jColor = (i2 & 8) != 0 ? ColorKt.Color(Color.m3002getRedimpl(jM3028getUnspecified0d7_KjU2), Color.m3001getGreenimpl(jM3028getUnspecified0d7_KjU2), Color.m2999getBlueimpl(jM3028getUnspecified0d7_KjU2), OutlinedIconButtonTokens.INSTANCE.getDisabledOpacity(), Color.m3000getColorSpaceimpl(jM3028getUnspecified0d7_KjU2)) : j4;
        long jM3028getUnspecified0d7_KjU4 = (i2 & 16) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j5;
        long jM1205contentColorForek8zF_U = (i2 & 32) != 0 ? ColorSchemeKt.m1205contentColorForek8zF_U(jM3028getUnspecified0d7_KjU4, composer, (i >> 12) & 14) : j6;
        if (ComposerKt.isTraceInProgress()) {
            j7 = jM3028getUnspecified0d7_KjU;
            ComposerKt.traceEventStart(-142016199, i, -1, "androidx.compose.material3.IconButtonDefaults.outlinedIconToggleButtonVibrantColors (IconButtonDefaults.kt:751)");
        } else {
            j7 = jM3028getUnspecified0d7_KjU;
        }
        IconToggleButtonColors iconToggleButtonColorsM1374copytNS2XkQ = defaultOutlinedIconToggleButtonVibrantColors$material3(MaterialTheme.INSTANCE.getColorScheme(composer, 6)).m1374copytNS2XkQ(j7, jM3028getUnspecified0d7_KjU2, jM3028getUnspecified0d7_KjU3, jColor, jM3028getUnspecified0d7_KjU4, jM1205contentColorForek8zF_U);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return iconToggleButtonColorsM1374copytNS2XkQ;
    }

    public final IconButtonShapes shapes(Shape shape, Shape shape2, Composer composer, int i, int i2) {
        if ((i2 & 1) != 0) {
            shape = null;
        }
        if ((i2 & 2) != 0) {
            shape2 = null;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1165993094, i, -1, "androidx.compose.material3.IconButtonDefaults.shapes (IconButtonDefaults.kt:1001)");
        }
        IconButtonShapes iconButtonShapesCopy = getDefaultIconButtonShapes$material3(MaterialTheme.INSTANCE.getShapes(composer, 6)).copy(shape, shape2);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return iconButtonShapesCopy;
    }

    public final IconToggleButtonShapes toggleableShapes(Shape shape, Shape shape2, Shape shape3, Composer composer, int i, int i2) {
        if ((i2 & 1) != 0) {
            shape = null;
        }
        if ((i2 & 2) != 0) {
            shape2 = null;
        }
        if ((i2 & 4) != 0) {
            shape3 = null;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1794821771, i, -1, "androidx.compose.material3.IconButtonDefaults.toggleableShapes (IconButtonDefaults.kt:1042)");
        }
        IconToggleButtonShapes iconToggleButtonShapesCopy = getDefaultIconToggleButtonShapes$material3(MaterialTheme.INSTANCE.getShapes(composer, 6)).copy(shape, shape2, shape3);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return iconToggleButtonShapesCopy;
    }

    public final IconButtonShapes shapes(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1198298816, i, -1, "androidx.compose.material3.IconButtonDefaults.shapes (IconButtonDefaults.kt:1013)");
        }
        IconButtonShapes defaultIconButtonShapes$material3 = getDefaultIconButtonShapes$material3(MaterialTheme.INSTANCE.getShapes(composer, 6));
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return defaultIconButtonShapes$material3;
    }

    public final IconToggleButtonShapes toggleableShapes(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(2022759230, i, -1, "androidx.compose.material3.IconButtonDefaults.toggleableShapes (IconButtonDefaults.kt:1056)");
        }
        IconToggleButtonShapes defaultIconToggleButtonShapes$material3 = getDefaultIconToggleButtonShapes$material3(MaterialTheme.INSTANCE.getShapes(composer, 6));
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return defaultIconToggleButtonShapes$material3;
    }
}
