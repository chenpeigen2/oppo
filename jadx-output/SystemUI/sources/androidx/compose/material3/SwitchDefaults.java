package androidx.compose.material3;

import androidx.compose.material3.tokens.SwitchTokens;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.unit.Dp;
import com.heytap.accessory.constant.FastPairConstants;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SwitchDefaults {
    public static final SwitchDefaults INSTANCE = new SwitchDefaults();
    public static final float IconSize = Dp.m4514constructorimpl(16.0f);

    public final SwitchColors colors(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(435552781, i, -1, "androidx.compose.material3.SwitchDefaults.colors (Switch.kt:314)");
        }
        SwitchColors defaultSwitchColors$material3 = getDefaultSwitchColors$material3(MaterialTheme.INSTANCE.getColorScheme(composer, 6));
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return defaultSwitchColors$material3;
    }

    /* renamed from: colors-V1nXRL4, reason: not valid java name */
    public final SwitchColors m1662colorsV1nXRL4(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, Composer composer, int i, int i2, int i3) {
        long j17;
        long j18;
        long jM3037compositeOverOWjLjI;
        long j19;
        long jM3037compositeOverOWjLjI2;
        long j20;
        long j21;
        int i4;
        long jM3037compositeOverOWjLjI3;
        long j22;
        long jM3037compositeOverOWjLjI4;
        long j23;
        int i5;
        long jM3037compositeOverOWjLjI5;
        long j24;
        long jM3037compositeOverOWjLjI6;
        long jM3037compositeOverOWjLjI7;
        long value = (i3 & 1) != 0 ? ColorSchemeKt.getValue(SwitchTokens.INSTANCE.getSelectedHandleColor(), composer, 6) : j;
        long value2 = (i3 & 2) != 0 ? ColorSchemeKt.getValue(SwitchTokens.INSTANCE.getSelectedTrackColor(), composer, 6) : j2;
        long jM3027getTransparent0d7_KjU = (i3 & 4) != 0 ? Color.Companion.m3027getTransparent0d7_KjU() : j3;
        long value3 = (i3 & 8) != 0 ? ColorSchemeKt.getValue(SwitchTokens.INSTANCE.getSelectedIconColor(), composer, 6) : j4;
        long value4 = (i3 & 16) != 0 ? ColorSchemeKt.getValue(SwitchTokens.INSTANCE.getUnselectedHandleColor(), composer, 6) : j5;
        long value5 = (i3 & 32) != 0 ? ColorSchemeKt.getValue(SwitchTokens.INSTANCE.getUnselectedTrackColor(), composer, 6) : j6;
        long value6 = (i3 & 64) != 0 ? ColorSchemeKt.getValue(SwitchTokens.INSTANCE.getUnselectedFocusTrackOutlineColor(), composer, 6) : j7;
        long value7 = (i3 & 128) != 0 ? ColorSchemeKt.getValue(SwitchTokens.INSTANCE.getUnselectedIconColor(), composer, 6) : j8;
        if ((i3 & 256) != 0) {
            SwitchTokens switchTokens = SwitchTokens.INSTANCE;
            j17 = value;
            long value8 = ColorSchemeKt.getValue(switchTokens.getDisabledSelectedHandleColor(), composer, 6);
            j18 = value2;
            jM3037compositeOverOWjLjI = ColorKt.m3037compositeOverOWjLjI(ColorKt.Color(Color.m3002getRedimpl(value8), Color.m3001getGreenimpl(value8), Color.m2999getBlueimpl(value8), switchTokens.getDisabledSelectedHandleOpacity(), Color.m3000getColorSpaceimpl(value8)), MaterialTheme.INSTANCE.getColorScheme(composer, 6).m1189getSurface0d7_KjU());
        } else {
            j17 = value;
            j18 = value2;
            jM3037compositeOverOWjLjI = j9;
        }
        if ((i3 & 512) != 0) {
            SwitchTokens switchTokens2 = SwitchTokens.INSTANCE;
            long value9 = ColorSchemeKt.getValue(switchTokens2.getDisabledSelectedTrackColor(), composer, 6);
            j19 = jM3037compositeOverOWjLjI;
            jM3037compositeOverOWjLjI2 = ColorKt.m3037compositeOverOWjLjI(ColorKt.Color(Color.m3002getRedimpl(value9), Color.m3001getGreenimpl(value9), Color.m2999getBlueimpl(value9), switchTokens2.getDisabledTrackOpacity(), Color.m3000getColorSpaceimpl(value9)), MaterialTheme.INSTANCE.getColorScheme(composer, 6).m1189getSurface0d7_KjU());
        } else {
            j19 = jM3037compositeOverOWjLjI;
            jM3037compositeOverOWjLjI2 = j10;
        }
        long jM3027getTransparent0d7_KjU2 = (i3 & 1024) != 0 ? Color.Companion.m3027getTransparent0d7_KjU() : j11;
        if ((i3 & 2048) != 0) {
            SwitchTokens switchTokens3 = SwitchTokens.INSTANCE;
            j20 = jM3037compositeOverOWjLjI2;
            j21 = jM3027getTransparent0d7_KjU2;
            i4 = 6;
            long value10 = ColorSchemeKt.getValue(switchTokens3.getDisabledSelectedIconColor(), composer, 6);
            jM3037compositeOverOWjLjI3 = ColorKt.m3037compositeOverOWjLjI(ColorKt.Color(Color.m3002getRedimpl(value10), Color.m3001getGreenimpl(value10), Color.m2999getBlueimpl(value10), switchTokens3.getDisabledSelectedIconOpacity(), Color.m3000getColorSpaceimpl(value10)), MaterialTheme.INSTANCE.getColorScheme(composer, 6).m1189getSurface0d7_KjU());
        } else {
            j20 = jM3037compositeOverOWjLjI2;
            j21 = jM3027getTransparent0d7_KjU2;
            i4 = 6;
            jM3037compositeOverOWjLjI3 = j12;
        }
        if ((i3 & 4096) != 0) {
            SwitchTokens switchTokens4 = SwitchTokens.INSTANCE;
            long value11 = ColorSchemeKt.getValue(switchTokens4.getDisabledUnselectedHandleColor(), composer, i4);
            j22 = jM3037compositeOverOWjLjI3;
            jM3037compositeOverOWjLjI4 = ColorKt.m3037compositeOverOWjLjI(ColorKt.Color(Color.m3002getRedimpl(value11), Color.m3001getGreenimpl(value11), Color.m2999getBlueimpl(value11), switchTokens4.getDisabledUnselectedHandleOpacity(), Color.m3000getColorSpaceimpl(value11)), MaterialTheme.INSTANCE.getColorScheme(composer, i4).m1189getSurface0d7_KjU());
        } else {
            j22 = jM3037compositeOverOWjLjI3;
            jM3037compositeOverOWjLjI4 = j13;
        }
        if ((i3 & 8192) != 0) {
            SwitchTokens switchTokens5 = SwitchTokens.INSTANCE;
            j23 = jM3037compositeOverOWjLjI4;
            i5 = 6;
            long value12 = ColorSchemeKt.getValue(switchTokens5.getDisabledUnselectedTrackColor(), composer, 6);
            jM3037compositeOverOWjLjI5 = ColorKt.m3037compositeOverOWjLjI(ColorKt.Color(Color.m3002getRedimpl(value12), Color.m3001getGreenimpl(value12), Color.m2999getBlueimpl(value12), switchTokens5.getDisabledTrackOpacity(), Color.m3000getColorSpaceimpl(value12)), MaterialTheme.INSTANCE.getColorScheme(composer, 6).m1189getSurface0d7_KjU());
        } else {
            j23 = jM3037compositeOverOWjLjI4;
            i5 = 6;
            jM3037compositeOverOWjLjI5 = j14;
        }
        if ((i3 & FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR) != 0) {
            SwitchTokens switchTokens6 = SwitchTokens.INSTANCE;
            j24 = jM3037compositeOverOWjLjI5;
            long value13 = ColorSchemeKt.getValue(switchTokens6.getDisabledUnselectedTrackOutlineColor(), composer, i5);
            jM3037compositeOverOWjLjI6 = ColorKt.m3037compositeOverOWjLjI(ColorKt.Color(Color.m3002getRedimpl(value13), Color.m3001getGreenimpl(value13), Color.m2999getBlueimpl(value13), switchTokens6.getDisabledTrackOpacity(), Color.m3000getColorSpaceimpl(value13)), MaterialTheme.INSTANCE.getColorScheme(composer, i5).m1189getSurface0d7_KjU());
        } else {
            j24 = jM3037compositeOverOWjLjI5;
            jM3037compositeOverOWjLjI6 = j15;
        }
        if ((i3 & 32768) != 0) {
            SwitchTokens switchTokens7 = SwitchTokens.INSTANCE;
            long value14 = ColorSchemeKt.getValue(switchTokens7.getDisabledUnselectedIconColor(), composer, i5);
            jM3037compositeOverOWjLjI7 = ColorKt.m3037compositeOverOWjLjI(ColorKt.Color(Color.m3002getRedimpl(value14), Color.m3001getGreenimpl(value14), Color.m2999getBlueimpl(value14), switchTokens7.getDisabledUnselectedIconOpacity(), Color.m3000getColorSpaceimpl(value14)), MaterialTheme.INSTANCE.getColorScheme(composer, i5).m1189getSurface0d7_KjU());
        } else {
            jM3037compositeOverOWjLjI7 = j16;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1937926421, i, i2, "androidx.compose.material3.SwitchDefaults.colors (Switch.kt:377)");
        }
        SwitchColors switchColors = new SwitchColors(j17, j18, jM3027getTransparent0d7_KjU, value3, value4, value5, value6, value7, j19, j20, j21, j22, j23, j24, jM3037compositeOverOWjLjI6, jM3037compositeOverOWjLjI7);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return switchColors;
    }

    public final SwitchColors getDefaultSwitchColors$material3(ColorScheme colorScheme) {
        SwitchColors defaultSwitchColorsCached$material3 = colorScheme.getDefaultSwitchColorsCached$material3();
        if (defaultSwitchColorsCached$material3 != null) {
            return defaultSwitchColorsCached$material3;
        }
        SwitchTokens switchTokens = SwitchTokens.INSTANCE;
        long jFromToken = ColorSchemeKt.fromToken(colorScheme, switchTokens.getSelectedHandleColor());
        long jFromToken2 = ColorSchemeKt.fromToken(colorScheme, switchTokens.getSelectedTrackColor());
        Color.Companion companion = Color.Companion;
        long jM3027getTransparent0d7_KjU = companion.m3027getTransparent0d7_KjU();
        long jFromToken3 = ColorSchemeKt.fromToken(colorScheme, switchTokens.getSelectedIconColor());
        long jFromToken4 = ColorSchemeKt.fromToken(colorScheme, switchTokens.getUnselectedHandleColor());
        long jFromToken5 = ColorSchemeKt.fromToken(colorScheme, switchTokens.getUnselectedTrackColor());
        long jFromToken6 = ColorSchemeKt.fromToken(colorScheme, switchTokens.getUnselectedFocusTrackOutlineColor());
        long jFromToken7 = ColorSchemeKt.fromToken(colorScheme, switchTokens.getUnselectedIconColor());
        long jFromToken8 = ColorSchemeKt.fromToken(colorScheme, switchTokens.getDisabledSelectedHandleColor());
        long jM3037compositeOverOWjLjI = ColorKt.m3037compositeOverOWjLjI(ColorKt.Color(Color.m3002getRedimpl(jFromToken8), Color.m3001getGreenimpl(jFromToken8), Color.m2999getBlueimpl(jFromToken8), switchTokens.getDisabledSelectedHandleOpacity(), Color.m3000getColorSpaceimpl(jFromToken8)), colorScheme.m1189getSurface0d7_KjU());
        long jFromToken9 = ColorSchemeKt.fromToken(colorScheme, switchTokens.getDisabledSelectedTrackColor());
        long jM3037compositeOverOWjLjI2 = ColorKt.m3037compositeOverOWjLjI(ColorKt.Color(Color.m3002getRedimpl(jFromToken9), Color.m3001getGreenimpl(jFromToken9), Color.m2999getBlueimpl(jFromToken9), switchTokens.getDisabledTrackOpacity(), Color.m3000getColorSpaceimpl(jFromToken9)), colorScheme.m1189getSurface0d7_KjU());
        long jM3027getTransparent0d7_KjU2 = companion.m3027getTransparent0d7_KjU();
        long jFromToken10 = ColorSchemeKt.fromToken(colorScheme, switchTokens.getDisabledSelectedIconColor());
        long jM3037compositeOverOWjLjI3 = ColorKt.m3037compositeOverOWjLjI(ColorKt.Color(Color.m3002getRedimpl(jFromToken10), Color.m3001getGreenimpl(jFromToken10), Color.m2999getBlueimpl(jFromToken10), switchTokens.getDisabledSelectedIconOpacity(), Color.m3000getColorSpaceimpl(jFromToken10)), colorScheme.m1189getSurface0d7_KjU());
        long jFromToken11 = ColorSchemeKt.fromToken(colorScheme, switchTokens.getDisabledUnselectedHandleColor());
        long jM3037compositeOverOWjLjI4 = ColorKt.m3037compositeOverOWjLjI(ColorKt.Color(Color.m3002getRedimpl(jFromToken11), Color.m3001getGreenimpl(jFromToken11), Color.m2999getBlueimpl(jFromToken11), switchTokens.getDisabledUnselectedHandleOpacity(), Color.m3000getColorSpaceimpl(jFromToken11)), colorScheme.m1189getSurface0d7_KjU());
        long jFromToken12 = ColorSchemeKt.fromToken(colorScheme, switchTokens.getDisabledUnselectedTrackColor());
        long jM3037compositeOverOWjLjI5 = ColorKt.m3037compositeOverOWjLjI(ColorKt.Color(Color.m3002getRedimpl(jFromToken12), Color.m3001getGreenimpl(jFromToken12), Color.m2999getBlueimpl(jFromToken12), switchTokens.getDisabledTrackOpacity(), Color.m3000getColorSpaceimpl(jFromToken12)), colorScheme.m1189getSurface0d7_KjU());
        long jFromToken13 = ColorSchemeKt.fromToken(colorScheme, switchTokens.getDisabledUnselectedTrackOutlineColor());
        long jM3037compositeOverOWjLjI6 = ColorKt.m3037compositeOverOWjLjI(ColorKt.Color(Color.m3002getRedimpl(jFromToken13), Color.m3001getGreenimpl(jFromToken13), Color.m2999getBlueimpl(jFromToken13), switchTokens.getDisabledTrackOpacity(), Color.m3000getColorSpaceimpl(jFromToken13)), colorScheme.m1189getSurface0d7_KjU());
        long jFromToken14 = ColorSchemeKt.fromToken(colorScheme, switchTokens.getDisabledUnselectedIconColor());
        SwitchColors switchColors = new SwitchColors(jFromToken, jFromToken2, jM3027getTransparent0d7_KjU, jFromToken3, jFromToken4, jFromToken5, jFromToken6, jFromToken7, jM3037compositeOverOWjLjI, jM3037compositeOverOWjLjI2, jM3027getTransparent0d7_KjU2, jM3037compositeOverOWjLjI3, jM3037compositeOverOWjLjI4, jM3037compositeOverOWjLjI5, jM3037compositeOverOWjLjI6, ColorKt.m3037compositeOverOWjLjI(ColorKt.Color(Color.m3002getRedimpl(jFromToken14), Color.m3001getGreenimpl(jFromToken14), Color.m2999getBlueimpl(jFromToken14), switchTokens.getDisabledUnselectedIconOpacity(), Color.m3000getColorSpaceimpl(jFromToken14)), colorScheme.m1189getSurface0d7_KjU()));
        colorScheme.setDefaultSwitchColorsCached$material3(switchColors);
        return switchColors;
    }

    /* renamed from: getIconSize-D9Ej5fM, reason: not valid java name */
    public final float m1663getIconSizeD9Ej5fM() {
        return IconSize;
    }
}
