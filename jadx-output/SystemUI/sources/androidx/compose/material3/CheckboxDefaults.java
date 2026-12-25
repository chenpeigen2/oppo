package androidx.compose.material3;

import androidx.compose.material3.tokens.CheckboxTokens;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.unit.Dp;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class CheckboxDefaults {
    public static final CheckboxDefaults INSTANCE = new CheckboxDefaults();
    public static final float StrokeWidth = Dp.m4514constructorimpl(2.0f);

    public final CheckboxColors colors(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-9530498, i, -1, "androidx.compose.material3.CheckboxDefaults.colors (Checkbox.kt:333)");
        }
        CheckboxColors defaultCheckboxColors$material3 = getDefaultCheckboxColors$material3(MaterialTheme.INSTANCE.getColorScheme(composer, 6));
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return defaultCheckboxColors$material3;
    }

    /* renamed from: colors-5tl4gsc, reason: not valid java name */
    public final CheckboxColors m1149colors5tl4gsc(long j, long j2, long j3, long j4, long j5, long j6, Composer composer, int i, int i2) {
        long jM3028getUnspecified0d7_KjU = (i2 & 1) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j;
        long jM3028getUnspecified0d7_KjU2 = (i2 & 2) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j2;
        long jM3028getUnspecified0d7_KjU3 = (i2 & 4) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j3;
        long jM3028getUnspecified0d7_KjU4 = (i2 & 8) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j4;
        long jM3028getUnspecified0d7_KjU5 = (i2 & 16) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j5;
        long jM3028getUnspecified0d7_KjU6 = (i2 & 32) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j6;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-89536160, i, -1, "androidx.compose.material3.CheckboxDefaults.colors (Checkbox.kt:359)");
        }
        CheckboxColors defaultCheckboxColors$material3 = getDefaultCheckboxColors$material3(MaterialTheme.INSTANCE.getColorScheme(composer, 6));
        Color.Companion companion = Color.Companion;
        CheckboxColors checkboxColorsM1134copydaRQuJA = defaultCheckboxColors$material3.m1134copydaRQuJA(jM3028getUnspecified0d7_KjU3, companion.m3027getTransparent0d7_KjU(), jM3028getUnspecified0d7_KjU, companion.m3027getTransparent0d7_KjU(), jM3028getUnspecified0d7_KjU4, companion.m3027getTransparent0d7_KjU(), jM3028getUnspecified0d7_KjU6, jM3028getUnspecified0d7_KjU, jM3028getUnspecified0d7_KjU2, jM3028getUnspecified0d7_KjU4, jM3028getUnspecified0d7_KjU5, jM3028getUnspecified0d7_KjU6, jM3028getUnspecified0d7_KjU3);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return checkboxColorsM1134copydaRQuJA;
    }

    /* renamed from: colors-kwJvTHA, reason: not valid java name */
    public final CheckboxColors m1150colorskwJvTHA(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, Composer composer, int i, int i2, int i3) {
        long j14;
        long j15;
        long jM3028getUnspecified0d7_KjU = (i3 & 1) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j;
        long jM3028getUnspecified0d7_KjU2 = (i3 & 2) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j2;
        long jM3028getUnspecified0d7_KjU3 = (i3 & 4) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j3;
        long jM3028getUnspecified0d7_KjU4 = (i3 & 8) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j4;
        long jM3028getUnspecified0d7_KjU5 = (i3 & 16) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j5;
        long jM3028getUnspecified0d7_KjU6 = (i3 & 32) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j6;
        long jM3028getUnspecified0d7_KjU7 = (i3 & 64) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j7;
        long jM3028getUnspecified0d7_KjU8 = (i3 & 128) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j8;
        long j16 = jM3028getUnspecified0d7_KjU;
        long jM3028getUnspecified0d7_KjU9 = (i3 & 256) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j9;
        long jM3028getUnspecified0d7_KjU10 = (i3 & 512) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j10;
        long jM3028getUnspecified0d7_KjU11 = (i3 & 1024) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j11;
        long jM3028getUnspecified0d7_KjU12 = (i3 & 2048) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j12;
        long jM3028getUnspecified0d7_KjU13 = (i3 & 4096) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j13;
        if (ComposerKt.isTraceInProgress()) {
            j14 = jM3028getUnspecified0d7_KjU12;
            j15 = jM3028getUnspecified0d7_KjU2;
            ComposerKt.traceEventStart(1465157505, i, i2, "androidx.compose.material3.CheckboxDefaults.colors (Checkbox.kt:413)");
        } else {
            j14 = jM3028getUnspecified0d7_KjU12;
            j15 = jM3028getUnspecified0d7_KjU2;
        }
        CheckboxColors checkboxColorsM1134copydaRQuJA = getDefaultCheckboxColors$material3(MaterialTheme.INSTANCE.getColorScheme(composer, 6)).m1134copydaRQuJA(j16, j15, jM3028getUnspecified0d7_KjU4, jM3028getUnspecified0d7_KjU5, jM3028getUnspecified0d7_KjU6, jM3028getUnspecified0d7_KjU7, jM3028getUnspecified0d7_KjU8, jM3028getUnspecified0d7_KjU9, jM3028getUnspecified0d7_KjU10, jM3028getUnspecified0d7_KjU11, j14, jM3028getUnspecified0d7_KjU13, jM3028getUnspecified0d7_KjU3);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return checkboxColorsM1134copydaRQuJA;
    }

    public final CheckboxColors getDefaultCheckboxColors$material3(ColorScheme colorScheme) {
        CheckboxColors defaultCheckboxColorsCached$material3 = colorScheme.getDefaultCheckboxColorsCached$material3();
        if (defaultCheckboxColorsCached$material3 != null) {
            return defaultCheckboxColorsCached$material3;
        }
        CheckboxTokens checkboxTokens = CheckboxTokens.INSTANCE;
        long jFromToken = ColorSchemeKt.fromToken(colorScheme, checkboxTokens.getSelectedIconColor());
        Color.Companion companion = Color.Companion;
        long jM3027getTransparent0d7_KjU = companion.m3027getTransparent0d7_KjU();
        long jFromToken2 = ColorSchemeKt.fromToken(colorScheme, checkboxTokens.getSelectedDisabledIconColor());
        long jFromToken3 = ColorSchemeKt.fromToken(colorScheme, checkboxTokens.getSelectedContainerColor());
        long jM3027getTransparent0d7_KjU2 = companion.m3027getTransparent0d7_KjU();
        long jFromToken4 = ColorSchemeKt.fromToken(colorScheme, checkboxTokens.getSelectedDisabledContainerColor());
        long jColor = ColorKt.Color(Color.m3002getRedimpl(jFromToken4), Color.m3001getGreenimpl(jFromToken4), Color.m2999getBlueimpl(jFromToken4), checkboxTokens.getSelectedDisabledContainerOpacity(), Color.m3000getColorSpaceimpl(jFromToken4));
        long jM3027getTransparent0d7_KjU3 = companion.m3027getTransparent0d7_KjU();
        long jFromToken5 = ColorSchemeKt.fromToken(colorScheme, checkboxTokens.getSelectedDisabledContainerColor());
        long jColor2 = ColorKt.Color(Color.m3002getRedimpl(jFromToken5), Color.m3001getGreenimpl(jFromToken5), Color.m2999getBlueimpl(jFromToken5), checkboxTokens.getSelectedDisabledContainerOpacity(), Color.m3000getColorSpaceimpl(jFromToken5));
        long jFromToken6 = ColorSchemeKt.fromToken(colorScheme, checkboxTokens.getSelectedContainerColor());
        long jFromToken7 = ColorSchemeKt.fromToken(colorScheme, checkboxTokens.getUnselectedOutlineColor());
        long jFromToken8 = ColorSchemeKt.fromToken(colorScheme, checkboxTokens.getSelectedDisabledContainerColor());
        long jColor3 = ColorKt.Color(Color.m3002getRedimpl(jFromToken8), Color.m3001getGreenimpl(jFromToken8), Color.m2999getBlueimpl(jFromToken8), checkboxTokens.getSelectedDisabledContainerOpacity(), Color.m3000getColorSpaceimpl(jFromToken8));
        long jFromToken9 = ColorSchemeKt.fromToken(colorScheme, checkboxTokens.getUnselectedDisabledOutlineColor());
        long jColor4 = ColorKt.Color(Color.m3002getRedimpl(jFromToken9), Color.m3001getGreenimpl(jFromToken9), Color.m2999getBlueimpl(jFromToken9), checkboxTokens.getUnselectedDisabledContainerOpacity(), Color.m3000getColorSpaceimpl(jFromToken9));
        long jFromToken10 = ColorSchemeKt.fromToken(colorScheme, checkboxTokens.getSelectedDisabledContainerColor());
        CheckboxColors checkboxColors = new CheckboxColors(jFromToken, jM3027getTransparent0d7_KjU, jFromToken3, jM3027getTransparent0d7_KjU2, jColor, jM3027getTransparent0d7_KjU3, jColor2, jFromToken6, jFromToken7, jColor3, jColor4, ColorKt.Color(Color.m3002getRedimpl(jFromToken10), Color.m3001getGreenimpl(jFromToken10), Color.m2999getBlueimpl(jFromToken10), checkboxTokens.getSelectedDisabledContainerOpacity(), Color.m3000getColorSpaceimpl(jFromToken10)), jFromToken2);
        colorScheme.setDefaultCheckboxColorsCached$material3(checkboxColors);
        return checkboxColors;
    }

    /* renamed from: getStrokeWidth-D9Ej5fM, reason: not valid java name */
    public final float m1151getStrokeWidthD9Ej5fM() {
        return StrokeWidth;
    }
}
