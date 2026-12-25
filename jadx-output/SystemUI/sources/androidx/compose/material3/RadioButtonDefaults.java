package androidx.compose.material3;

import androidx.compose.material3.tokens.RadioButtonTokens;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class RadioButtonDefaults {
    public static final RadioButtonDefaults INSTANCE = new RadioButtonDefaults();

    public final RadioButtonColors colors(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1191566130, i, -1, "androidx.compose.material3.RadioButtonDefaults.colors (RadioButton.kt:135)");
        }
        RadioButtonColors defaultRadioButtonColors$material3 = getDefaultRadioButtonColors$material3(MaterialTheme.INSTANCE.getColorScheme(composer, 6));
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return defaultRadioButtonColors$material3;
    }

    /* renamed from: colors-ro_MJ88, reason: not valid java name */
    public final RadioButtonColors m1548colorsro_MJ88(long j, long j2, long j3, long j4, Composer composer, int i, int i2) {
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
            j4 = Color.Companion.m3028getUnspecified0d7_KjU();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-351083046, i, -1, "androidx.compose.material3.RadioButtonDefaults.colors (RadioButton.kt:155)");
        }
        long j5 = j2;
        long j6 = j;
        RadioButtonColors radioButtonColorsM1543copyjRlVdoo = getDefaultRadioButtonColors$material3(MaterialTheme.INSTANCE.getColorScheme(composer, 6)).m1543copyjRlVdoo(j6, j5, j3, j4);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return radioButtonColorsM1543copyjRlVdoo;
    }

    public final RadioButtonColors getDefaultRadioButtonColors$material3(ColorScheme colorScheme) {
        RadioButtonColors defaultRadioButtonColorsCached$material3 = colorScheme.getDefaultRadioButtonColorsCached$material3();
        if (defaultRadioButtonColorsCached$material3 != null) {
            return defaultRadioButtonColorsCached$material3;
        }
        RadioButtonTokens radioButtonTokens = RadioButtonTokens.INSTANCE;
        long jFromToken = ColorSchemeKt.fromToken(colorScheme, radioButtonTokens.getSelectedIconColor());
        long jFromToken2 = ColorSchemeKt.fromToken(colorScheme, radioButtonTokens.getUnselectedIconColor());
        long jFromToken3 = ColorSchemeKt.fromToken(colorScheme, radioButtonTokens.getDisabledSelectedIconColor());
        long jColor = ColorKt.Color(Color.m3002getRedimpl(jFromToken3), Color.m3001getGreenimpl(jFromToken3), Color.m2999getBlueimpl(jFromToken3), 0.38f, Color.m3000getColorSpaceimpl(jFromToken3));
        long jFromToken4 = ColorSchemeKt.fromToken(colorScheme, radioButtonTokens.getDisabledUnselectedIconColor());
        RadioButtonColors radioButtonColors = new RadioButtonColors(jFromToken, jFromToken2, jColor, ColorKt.Color(Color.m3002getRedimpl(jFromToken4), Color.m3001getGreenimpl(jFromToken4), Color.m2999getBlueimpl(jFromToken4), 0.38f, Color.m3000getColorSpaceimpl(jFromToken4)));
        colorScheme.setDefaultRadioButtonColorsCached$material3(radioButtonColors);
        return radioButtonColors;
    }
}
