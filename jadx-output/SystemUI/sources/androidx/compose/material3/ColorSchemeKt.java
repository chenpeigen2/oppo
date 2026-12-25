package androidx.compose.material3;

import androidx.car.app.navigation.model.Maneuver;
import androidx.compose.material3.tokens.ColorDarkTokens;
import androidx.compose.material3.tokens.ColorLightTokens;
import androidx.compose.material3.tokens.ColorSchemeKeyTokens;
import androidx.compose.material3.tokens.PaletteTokens;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.unit.Dp;
import com.heytap.accessory.constant.FastPairConstants;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.ULong;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class ColorSchemeKt {
    public static final /* synthetic */ int $r8$clinit = 0;
    private static final ProvidableCompositionLocal<Boolean> LocalTonalElevationEnabled = CompositionLocalKt.staticCompositionLocalOf(new ColorSchemeKt$$ExternalSyntheticLambda0());

    /* renamed from: applyTonalElevation-RFCenO8, reason: not valid java name */
    public static final long m1203applyTonalElevationRFCenO8(ColorScheme colorScheme, long j, float f, Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1610977682, i, -1, "androidx.compose.material3.applyTonalElevation (ColorScheme.kt:1547)");
        }
        boolean zBooleanValue = ((Boolean) composer.consume(LocalTonalElevationEnabled)).booleanValue();
        long jM1189getSurface0d7_KjU = colorScheme.m1189getSurface0d7_KjU();
        Color.Companion companion = Color.Companion;
        if (ULong.m10838equalsimpl0(j, jM1189getSurface0d7_KjU) && zBooleanValue) {
            j = m1210surfaceColorAtElevation3ABfNKs(colorScheme, f);
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return j;
    }

    /* renamed from: contentColorFor-4WTKRHQ, reason: not valid java name */
    public static final long m1204contentColorFor4WTKRHQ(ColorScheme colorScheme, long j) {
        long jM1180getPrimary0d7_KjU = colorScheme.m1180getPrimary0d7_KjU();
        Color.Companion companion = Color.Companion;
        if (ULong.m10838equalsimpl0(j, jM1180getPrimary0d7_KjU)) {
            return colorScheme.m1164getOnPrimary0d7_KjU();
        }
        if (ULong.m10838equalsimpl0(j, colorScheme.m1185getSecondary0d7_KjU())) {
            return colorScheme.m1168getOnSecondary0d7_KjU();
        }
        if (ULong.m10838equalsimpl0(j, colorScheme.m1199getTertiary0d7_KjU())) {
            return colorScheme.m1174getOnTertiary0d7_KjU();
        }
        if (ULong.m10838equalsimpl0(j, colorScheme.m1155getBackground0d7_KjU())) {
            return colorScheme.m1161getOnBackground0d7_KjU();
        }
        if (ULong.m10838equalsimpl0(j, colorScheme.m1156getError0d7_KjU())) {
            return colorScheme.m1162getOnError0d7_KjU();
        }
        if (ULong.m10838equalsimpl0(j, colorScheme.m1181getPrimaryContainer0d7_KjU())) {
            return colorScheme.m1165getOnPrimaryContainer0d7_KjU();
        }
        if (ULong.m10838equalsimpl0(j, colorScheme.m1186getSecondaryContainer0d7_KjU())) {
            return colorScheme.m1169getOnSecondaryContainer0d7_KjU();
        }
        if (ULong.m10838equalsimpl0(j, colorScheme.m1200getTertiaryContainer0d7_KjU())) {
            return colorScheme.m1175getOnTertiaryContainer0d7_KjU();
        }
        if (ULong.m10838equalsimpl0(j, colorScheme.m1157getErrorContainer0d7_KjU())) {
            return colorScheme.m1163getOnErrorContainer0d7_KjU();
        }
        if (ULong.m10838equalsimpl0(j, colorScheme.m1160getInverseSurface0d7_KjU())) {
            return colorScheme.m1158getInverseOnSurface0d7_KjU();
        }
        if (ULong.m10838equalsimpl0(j, colorScheme.m1189getSurface0d7_KjU())) {
            return colorScheme.m1172getOnSurface0d7_KjU();
        }
        if (ULong.m10838equalsimpl0(j, colorScheme.m1198getSurfaceVariant0d7_KjU())) {
            return colorScheme.m1173getOnSurfaceVariant0d7_KjU();
        }
        if (!ULong.m10838equalsimpl0(j, colorScheme.m1190getSurfaceBright0d7_KjU()) && !ULong.m10838equalsimpl0(j, colorScheme.m1191getSurfaceContainer0d7_KjU()) && !ULong.m10838equalsimpl0(j, colorScheme.m1192getSurfaceContainerHigh0d7_KjU()) && !ULong.m10838equalsimpl0(j, colorScheme.m1193getSurfaceContainerHighest0d7_KjU()) && !ULong.m10838equalsimpl0(j, colorScheme.m1194getSurfaceContainerLow0d7_KjU()) && !ULong.m10838equalsimpl0(j, colorScheme.m1195getSurfaceContainerLowest0d7_KjU()) && !ULong.m10838equalsimpl0(j, colorScheme.m1196getSurfaceDim0d7_KjU())) {
            if (!ULong.m10838equalsimpl0(j, colorScheme.m1182getPrimaryFixed0d7_KjU()) && !ULong.m10838equalsimpl0(j, colorScheme.m1183getPrimaryFixedDim0d7_KjU())) {
                if (!ULong.m10838equalsimpl0(j, colorScheme.m1187getSecondaryFixed0d7_KjU()) && !ULong.m10838equalsimpl0(j, colorScheme.m1188getSecondaryFixedDim0d7_KjU())) {
                    if (!ULong.m10838equalsimpl0(j, colorScheme.m1201getTertiaryFixed0d7_KjU()) && !ULong.m10838equalsimpl0(j, colorScheme.m1202getTertiaryFixedDim0d7_KjU())) {
                        return Color.Companion.m3028getUnspecified0d7_KjU();
                    }
                    return colorScheme.m1176getOnTertiaryFixed0d7_KjU();
                }
                return colorScheme.m1170getOnSecondaryFixed0d7_KjU();
            }
            return colorScheme.m1166getOnPrimaryFixed0d7_KjU();
        }
        return colorScheme.m1172getOnSurface0d7_KjU();
    }

    /* renamed from: contentColorFor-ek8zF_U, reason: not valid java name */
    public static final long m1205contentColorForek8zF_U(long j, Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(509589638, i, -1, "androidx.compose.material3.contentColorFor (ColorScheme.kt:1125)");
        }
        composer.startReplaceGroup(89373914);
        long jM1204contentColorFor4WTKRHQ = m1204contentColorFor4WTKRHQ(MaterialTheme.INSTANCE.getColorScheme(composer, 6), j);
        if (jM1204contentColorFor4WTKRHQ == 16) {
            jM1204contentColorFor4WTKRHQ = ((Color) composer.consume(ContentColorKt.getLocalContentColor())).value;
        }
        composer.endReplaceGroup();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return jM1204contentColorFor4WTKRHQ;
    }

    /* renamed from: darkColorScheme-_VG5OTI, reason: not valid java name */
    public static final ColorScheme m1206darkColorScheme_VG5OTI(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, long j32, long j33, long j34, long j35, long j36, long j37, long j38, long j39, long j40, long j41, long j42, long j43, long j44, long j45, long j46, long j47, long j48) {
        return new ColorScheme(j, j2, j3, j4, j5, j6, j7, j8, j9, j10, j11, j12, j13, j14, j15, j16, j17, j18, j19, j20, j21, j22, j23, j24, j25, j26, j27, j28, j29, j30, j36, j31, j32, j33, j34, j35, j37, j38, j39, j40, j41, j42, j43, j44, j45, j46, j47, j48);
    }

    /* renamed from: darkColorScheme-_VG5OTI$default, reason: not valid java name */
    public static /* synthetic */ ColorScheme m1207darkColorScheme_VG5OTI$default(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, long j32, long j33, long j34, long j35, long j36, long j37, long j38, long j39, long j40, long j41, long j42, long j43, long j44, int i, int i2) {
        long jM2045getPrimary0d7_KjU = (i & 1) != 0 ? ColorDarkTokens.INSTANCE.m2045getPrimary0d7_KjU() : j;
        long jM2029getOnPrimary0d7_KjU = (i & 2) != 0 ? ColorDarkTokens.INSTANCE.m2029getOnPrimary0d7_KjU() : j2;
        long jM2046getPrimaryContainer0d7_KjU = (i & 4) != 0 ? ColorDarkTokens.INSTANCE.m2046getPrimaryContainer0d7_KjU() : j3;
        long jM2030getOnPrimaryContainer0d7_KjU = (i & 8) != 0 ? ColorDarkTokens.INSTANCE.m2030getOnPrimaryContainer0d7_KjU() : j4;
        long jM2024getInversePrimary0d7_KjU = (i & 16) != 0 ? ColorDarkTokens.INSTANCE.m2024getInversePrimary0d7_KjU() : j5;
        long jM2050getSecondary0d7_KjU = (i & 32) != 0 ? ColorDarkTokens.INSTANCE.m2050getSecondary0d7_KjU() : j6;
        long jM2033getOnSecondary0d7_KjU = (i & 64) != 0 ? ColorDarkTokens.INSTANCE.m2033getOnSecondary0d7_KjU() : j7;
        long jM2051getSecondaryContainer0d7_KjU = (i & 128) != 0 ? ColorDarkTokens.INSTANCE.m2051getSecondaryContainer0d7_KjU() : j8;
        long jM2034getOnSecondaryContainer0d7_KjU = (i & 256) != 0 ? ColorDarkTokens.INSTANCE.m2034getOnSecondaryContainer0d7_KjU() : j9;
        long jM2064getTertiary0d7_KjU = (i & 512) != 0 ? ColorDarkTokens.INSTANCE.m2064getTertiary0d7_KjU() : j10;
        long jM2039getOnTertiary0d7_KjU = (i & 1024) != 0 ? ColorDarkTokens.INSTANCE.m2039getOnTertiary0d7_KjU() : j11;
        long jM2065getTertiaryContainer0d7_KjU = (i & 2048) != 0 ? ColorDarkTokens.INSTANCE.m2065getTertiaryContainer0d7_KjU() : j12;
        long jM2040getOnTertiaryContainer0d7_KjU = (i & 4096) != 0 ? ColorDarkTokens.INSTANCE.m2040getOnTertiaryContainer0d7_KjU() : j13;
        long jM2020getBackground0d7_KjU = (i & 8192) != 0 ? ColorDarkTokens.INSTANCE.m2020getBackground0d7_KjU() : j14;
        long jM2026getOnBackground0d7_KjU = (i & FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR) != 0 ? ColorDarkTokens.INSTANCE.m2026getOnBackground0d7_KjU() : j15;
        long jM2054getSurface0d7_KjU = (i & 32768) != 0 ? ColorDarkTokens.INSTANCE.m2054getSurface0d7_KjU() : j16;
        long jM2037getOnSurface0d7_KjU = (65536 & i) != 0 ? ColorDarkTokens.INSTANCE.m2037getOnSurface0d7_KjU() : j17;
        long jM2063getSurfaceVariant0d7_KjU = (131072 & i) != 0 ? ColorDarkTokens.INSTANCE.m2063getSurfaceVariant0d7_KjU() : j18;
        long jM2038getOnSurfaceVariant0d7_KjU = (262144 & i) != 0 ? ColorDarkTokens.INSTANCE.m2038getOnSurfaceVariant0d7_KjU() : j19;
        long j45 = (524288 & i) != 0 ? jM2045getPrimary0d7_KjU : j20;
        long jM2025getInverseSurface0d7_KjU = (1048576 & i) != 0 ? ColorDarkTokens.INSTANCE.m2025getInverseSurface0d7_KjU() : j21;
        long jM2023getInverseOnSurface0d7_KjU = (2097152 & i) != 0 ? ColorDarkTokens.INSTANCE.m2023getInverseOnSurface0d7_KjU() : j22;
        ColorDarkTokens colorDarkTokens = ColorDarkTokens.INSTANCE;
        return m1206darkColorScheme_VG5OTI(jM2045getPrimary0d7_KjU, jM2029getOnPrimary0d7_KjU, jM2046getPrimaryContainer0d7_KjU, jM2030getOnPrimaryContainer0d7_KjU, jM2024getInversePrimary0d7_KjU, jM2050getSecondary0d7_KjU, jM2033getOnSecondary0d7_KjU, jM2051getSecondaryContainer0d7_KjU, jM2034getOnSecondaryContainer0d7_KjU, jM2064getTertiary0d7_KjU, jM2039getOnTertiary0d7_KjU, jM2065getTertiaryContainer0d7_KjU, jM2040getOnTertiaryContainer0d7_KjU, jM2020getBackground0d7_KjU, jM2026getOnBackground0d7_KjU, jM2054getSurface0d7_KjU, jM2037getOnSurface0d7_KjU, jM2063getSurfaceVariant0d7_KjU, jM2038getOnSurfaceVariant0d7_KjU, j45, jM2025getInverseSurface0d7_KjU, jM2023getInverseOnSurface0d7_KjU, colorDarkTokens.m2021getError0d7_KjU(), colorDarkTokens.m2027getOnError0d7_KjU(), colorDarkTokens.m2022getErrorContainer0d7_KjU(), colorDarkTokens.m2028getOnErrorContainer0d7_KjU(), (i & 67108864) != 0 ? colorDarkTokens.m2043getOutline0d7_KjU() : j23, (i & 134217728) != 0 ? colorDarkTokens.m2044getOutlineVariant0d7_KjU() : j24, (i & 268435456) != 0 ? colorDarkTokens.m2049getScrim0d7_KjU() : j25, (i & 536870912) != 0 ? colorDarkTokens.m2055getSurfaceBright0d7_KjU() : j26, (i & 1073741824) != 0 ? colorDarkTokens.m2056getSurfaceContainer0d7_KjU() : j27, (i & Integer.MIN_VALUE) != 0 ? colorDarkTokens.m2057getSurfaceContainerHigh0d7_KjU() : j28, (i2 & 1) != 0 ? colorDarkTokens.m2058getSurfaceContainerHighest0d7_KjU() : j29, (i2 & 2) != 0 ? colorDarkTokens.m2059getSurfaceContainerLow0d7_KjU() : j30, (i2 & 4) != 0 ? colorDarkTokens.m2060getSurfaceContainerLowest0d7_KjU() : j31, (i2 & 8) != 0 ? colorDarkTokens.m2061getSurfaceDim0d7_KjU() : j32, (i2 & 16) != 0 ? colorDarkTokens.m2047getPrimaryFixed0d7_KjU() : j33, (i2 & 32) != 0 ? colorDarkTokens.m2048getPrimaryFixedDim0d7_KjU() : j34, (i2 & 64) != 0 ? colorDarkTokens.m2031getOnPrimaryFixed0d7_KjU() : j35, (i2 & 128) != 0 ? colorDarkTokens.m2032getOnPrimaryFixedVariant0d7_KjU() : j36, (i2 & 256) != 0 ? colorDarkTokens.m2052getSecondaryFixed0d7_KjU() : j37, (i2 & 512) != 0 ? colorDarkTokens.m2053getSecondaryFixedDim0d7_KjU() : j38, (i2 & 1024) != 0 ? colorDarkTokens.m2035getOnSecondaryFixed0d7_KjU() : j39, (i2 & 2048) != 0 ? colorDarkTokens.m2036getOnSecondaryFixedVariant0d7_KjU() : j40, (i2 & 4096) != 0 ? colorDarkTokens.m2066getTertiaryFixed0d7_KjU() : j41, (i2 & 8192) != 0 ? colorDarkTokens.m2067getTertiaryFixedDim0d7_KjU() : j42, (i2 & FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR) != 0 ? colorDarkTokens.m2041getOnTertiaryFixed0d7_KjU() : j43, (i2 & 32768) != 0 ? colorDarkTokens.m2042getOnTertiaryFixedVariant0d7_KjU() : j44);
    }

    public static final ColorScheme expressiveLightColorScheme() {
        PaletteTokens paletteTokens = PaletteTokens.INSTANCE;
        return m1209lightColorScheme_VG5OTI$default(0L, 0L, 0L, paletteTokens.m2352getPrimary300d7_KjU(), 0L, 0L, 0L, 0L, paletteTokens.m2365getSecondary300d7_KjU(), 0L, 0L, 0L, paletteTokens.m2378getTertiary300d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, paletteTokens.m2302getError300d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, -33558793, 65535);
    }

    public static final long fromToken(ColorScheme colorScheme, ColorSchemeKeyTokens colorSchemeKeyTokens) {
        switch (colorSchemeKeyTokens.ordinal()) {
            case 0:
                return colorScheme.m1155getBackground0d7_KjU();
            case 1:
                return colorScheme.m1156getError0d7_KjU();
            case 2:
                return colorScheme.m1157getErrorContainer0d7_KjU();
            case 3:
                return colorScheme.m1158getInverseOnSurface0d7_KjU();
            case 4:
                return colorScheme.m1159getInversePrimary0d7_KjU();
            case 5:
                return colorScheme.m1160getInverseSurface0d7_KjU();
            case 6:
                return colorScheme.m1161getOnBackground0d7_KjU();
            case 7:
                return colorScheme.m1162getOnError0d7_KjU();
            case 8:
                return colorScheme.m1163getOnErrorContainer0d7_KjU();
            case 9:
                return colorScheme.m1164getOnPrimary0d7_KjU();
            case 10:
                return colorScheme.m1165getOnPrimaryContainer0d7_KjU();
            case 11:
                return colorScheme.m1166getOnPrimaryFixed0d7_KjU();
            case 12:
                return colorScheme.m1167getOnPrimaryFixedVariant0d7_KjU();
            case 13:
                return colorScheme.m1168getOnSecondary0d7_KjU();
            case 14:
                return colorScheme.m1169getOnSecondaryContainer0d7_KjU();
            case 15:
                return colorScheme.m1170getOnSecondaryFixed0d7_KjU();
            case 16:
                return colorScheme.m1171getOnSecondaryFixedVariant0d7_KjU();
            case 17:
                return colorScheme.m1172getOnSurface0d7_KjU();
            case 18:
                return colorScheme.m1173getOnSurfaceVariant0d7_KjU();
            case 19:
                return colorScheme.m1174getOnTertiary0d7_KjU();
            case 20:
                return colorScheme.m1175getOnTertiaryContainer0d7_KjU();
            case 21:
                return colorScheme.m1176getOnTertiaryFixed0d7_KjU();
            case 22:
                return colorScheme.m1177getOnTertiaryFixedVariant0d7_KjU();
            case 23:
                return colorScheme.m1178getOutline0d7_KjU();
            case 24:
                return colorScheme.m1179getOutlineVariant0d7_KjU();
            case 25:
                return colorScheme.m1180getPrimary0d7_KjU();
            case 26:
                return colorScheme.m1181getPrimaryContainer0d7_KjU();
            case 27:
                return colorScheme.m1182getPrimaryFixed0d7_KjU();
            case 28:
                return colorScheme.m1183getPrimaryFixedDim0d7_KjU();
            case Maneuver.TYPE_MERGE_SIDE_UNSPECIFIED /* 29 */:
                return colorScheme.m1184getScrim0d7_KjU();
            case 30:
                return colorScheme.m1185getSecondary0d7_KjU();
            case 31:
                return colorScheme.m1186getSecondaryContainer0d7_KjU();
            case 32:
                return colorScheme.m1187getSecondaryFixed0d7_KjU();
            case 33:
                return colorScheme.m1188getSecondaryFixedDim0d7_KjU();
            case 34:
                return colorScheme.m1189getSurface0d7_KjU();
            case 35:
                return colorScheme.m1190getSurfaceBright0d7_KjU();
            case 36:
                return colorScheme.m1191getSurfaceContainer0d7_KjU();
            case 37:
                return colorScheme.m1192getSurfaceContainerHigh0d7_KjU();
            case 38:
                return colorScheme.m1193getSurfaceContainerHighest0d7_KjU();
            case 39:
                return colorScheme.m1194getSurfaceContainerLow0d7_KjU();
            case 40:
                return colorScheme.m1195getSurfaceContainerLowest0d7_KjU();
            case 41:
                return colorScheme.m1196getSurfaceDim0d7_KjU();
            case Maneuver.TYPE_DESTINATION_RIGHT /* 42 */:
                return colorScheme.m1197getSurfaceTint0d7_KjU();
            case Maneuver.TYPE_ROUNDABOUT_ENTER_CW /* 43 */:
                return colorScheme.m1198getSurfaceVariant0d7_KjU();
            case 44:
                return colorScheme.m1199getTertiary0d7_KjU();
            case 45:
                return colorScheme.m1200getTertiaryContainer0d7_KjU();
            case Maneuver.TYPE_ROUNDABOUT_EXIT_CCW /* 46 */:
                return colorScheme.m1201getTertiaryFixed0d7_KjU();
            case Maneuver.TYPE_FERRY_BOAT_LEFT /* 47 */:
                return colorScheme.m1202getTertiaryFixedDim0d7_KjU();
            default:
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return 0L;
        }
    }

    public static final ProvidableCompositionLocal<Boolean> getLocalTonalElevationEnabled() {
        return LocalTonalElevationEnabled;
    }

    public static final long getValue(ColorSchemeKeyTokens colorSchemeKeyTokens, Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-810780884, i, -1, "androidx.compose.material3.<get-value> (ColorScheme.kt:1532)");
        }
        long jFromToken = fromToken(MaterialTheme.INSTANCE.getColorScheme(composer, 6), colorSchemeKeyTokens);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return jFromToken;
    }

    /* renamed from: lightColorScheme-_VG5OTI, reason: not valid java name */
    public static final ColorScheme m1208lightColorScheme_VG5OTI(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, long j32, long j33, long j34, long j35, long j36, long j37, long j38, long j39, long j40, long j41, long j42, long j43, long j44, long j45, long j46, long j47, long j48) {
        return new ColorScheme(j, j2, j3, j4, j5, j6, j7, j8, j9, j10, j11, j12, j13, j14, j15, j16, j17, j18, j19, j20, j21, j22, j23, j24, j25, j26, j27, j28, j29, j30, j36, j31, j32, j33, j34, j35, j37, j38, j39, j40, j41, j42, j43, j44, j45, j46, j47, j48);
    }

    /* renamed from: lightColorScheme-_VG5OTI$default, reason: not valid java name */
    public static /* synthetic */ ColorScheme m1209lightColorScheme_VG5OTI$default(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, long j32, long j33, long j34, long j35, long j36, long j37, long j38, long j39, long j40, long j41, long j42, long j43, long j44, long j45, int i, int i2) {
        long jM2093getPrimary0d7_KjU = (i & 1) != 0 ? ColorLightTokens.INSTANCE.m2093getPrimary0d7_KjU() : j;
        long jM2077getOnPrimary0d7_KjU = (i & 2) != 0 ? ColorLightTokens.INSTANCE.m2077getOnPrimary0d7_KjU() : j2;
        long jM2094getPrimaryContainer0d7_KjU = (i & 4) != 0 ? ColorLightTokens.INSTANCE.m2094getPrimaryContainer0d7_KjU() : j3;
        long jM2078getOnPrimaryContainer0d7_KjU = (i & 8) != 0 ? ColorLightTokens.INSTANCE.m2078getOnPrimaryContainer0d7_KjU() : j4;
        long jM2072getInversePrimary0d7_KjU = (i & 16) != 0 ? ColorLightTokens.INSTANCE.m2072getInversePrimary0d7_KjU() : j5;
        long jM2098getSecondary0d7_KjU = (i & 32) != 0 ? ColorLightTokens.INSTANCE.m2098getSecondary0d7_KjU() : j6;
        long jM2081getOnSecondary0d7_KjU = (i & 64) != 0 ? ColorLightTokens.INSTANCE.m2081getOnSecondary0d7_KjU() : j7;
        long jM2099getSecondaryContainer0d7_KjU = (i & 128) != 0 ? ColorLightTokens.INSTANCE.m2099getSecondaryContainer0d7_KjU() : j8;
        long jM2082getOnSecondaryContainer0d7_KjU = (i & 256) != 0 ? ColorLightTokens.INSTANCE.m2082getOnSecondaryContainer0d7_KjU() : j9;
        long jM2112getTertiary0d7_KjU = (i & 512) != 0 ? ColorLightTokens.INSTANCE.m2112getTertiary0d7_KjU() : j10;
        long jM2087getOnTertiary0d7_KjU = (i & 1024) != 0 ? ColorLightTokens.INSTANCE.m2087getOnTertiary0d7_KjU() : j11;
        long jM2113getTertiaryContainer0d7_KjU = (i & 2048) != 0 ? ColorLightTokens.INSTANCE.m2113getTertiaryContainer0d7_KjU() : j12;
        long jM2088getOnTertiaryContainer0d7_KjU = (i & 4096) != 0 ? ColorLightTokens.INSTANCE.m2088getOnTertiaryContainer0d7_KjU() : j13;
        long jM2068getBackground0d7_KjU = (i & 8192) != 0 ? ColorLightTokens.INSTANCE.m2068getBackground0d7_KjU() : j14;
        long jM2074getOnBackground0d7_KjU = (i & FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR) != 0 ? ColorLightTokens.INSTANCE.m2074getOnBackground0d7_KjU() : j15;
        long jM2102getSurface0d7_KjU = (i & 32768) != 0 ? ColorLightTokens.INSTANCE.m2102getSurface0d7_KjU() : j16;
        long jM2085getOnSurface0d7_KjU = (65536 & i) != 0 ? ColorLightTokens.INSTANCE.m2085getOnSurface0d7_KjU() : j17;
        long jM2111getSurfaceVariant0d7_KjU = (131072 & i) != 0 ? ColorLightTokens.INSTANCE.m2111getSurfaceVariant0d7_KjU() : j18;
        long jM2086getOnSurfaceVariant0d7_KjU = (262144 & i) != 0 ? ColorLightTokens.INSTANCE.m2086getOnSurfaceVariant0d7_KjU() : j19;
        long j46 = (524288 & i) != 0 ? jM2093getPrimary0d7_KjU : j20;
        long jM2073getInverseSurface0d7_KjU = (1048576 & i) != 0 ? ColorLightTokens.INSTANCE.m2073getInverseSurface0d7_KjU() : j21;
        long jM2071getInverseOnSurface0d7_KjU = (2097152 & i) != 0 ? ColorLightTokens.INSTANCE.m2071getInverseOnSurface0d7_KjU() : j22;
        ColorLightTokens colorLightTokens = ColorLightTokens.INSTANCE;
        return m1208lightColorScheme_VG5OTI(jM2093getPrimary0d7_KjU, jM2077getOnPrimary0d7_KjU, jM2094getPrimaryContainer0d7_KjU, jM2078getOnPrimaryContainer0d7_KjU, jM2072getInversePrimary0d7_KjU, jM2098getSecondary0d7_KjU, jM2081getOnSecondary0d7_KjU, jM2099getSecondaryContainer0d7_KjU, jM2082getOnSecondaryContainer0d7_KjU, jM2112getTertiary0d7_KjU, jM2087getOnTertiary0d7_KjU, jM2113getTertiaryContainer0d7_KjU, jM2088getOnTertiaryContainer0d7_KjU, jM2068getBackground0d7_KjU, jM2074getOnBackground0d7_KjU, jM2102getSurface0d7_KjU, jM2085getOnSurface0d7_KjU, jM2111getSurfaceVariant0d7_KjU, jM2086getOnSurfaceVariant0d7_KjU, j46, jM2073getInverseSurface0d7_KjU, jM2071getInverseOnSurface0d7_KjU, colorLightTokens.m2069getError0d7_KjU(), colorLightTokens.m2075getOnError0d7_KjU(), colorLightTokens.m2070getErrorContainer0d7_KjU(), (i & 33554432) != 0 ? colorLightTokens.m2076getOnErrorContainer0d7_KjU() : j23, (i & 67108864) != 0 ? colorLightTokens.m2091getOutline0d7_KjU() : j24, (i & 134217728) != 0 ? colorLightTokens.m2092getOutlineVariant0d7_KjU() : j25, (i & 268435456) != 0 ? colorLightTokens.m2097getScrim0d7_KjU() : j26, (i & 536870912) != 0 ? colorLightTokens.m2103getSurfaceBright0d7_KjU() : j27, (i & 1073741824) != 0 ? colorLightTokens.m2104getSurfaceContainer0d7_KjU() : j28, (i & Integer.MIN_VALUE) != 0 ? colorLightTokens.m2105getSurfaceContainerHigh0d7_KjU() : j29, (i2 & 1) != 0 ? colorLightTokens.m2106getSurfaceContainerHighest0d7_KjU() : j30, (i2 & 2) != 0 ? colorLightTokens.m2107getSurfaceContainerLow0d7_KjU() : j31, (i2 & 4) != 0 ? colorLightTokens.m2108getSurfaceContainerLowest0d7_KjU() : j32, (i2 & 8) != 0 ? colorLightTokens.m2109getSurfaceDim0d7_KjU() : j33, (i2 & 16) != 0 ? colorLightTokens.m2095getPrimaryFixed0d7_KjU() : j34, (i2 & 32) != 0 ? colorLightTokens.m2096getPrimaryFixedDim0d7_KjU() : j35, (i2 & 64) != 0 ? colorLightTokens.m2079getOnPrimaryFixed0d7_KjU() : j36, (i2 & 128) != 0 ? colorLightTokens.m2080getOnPrimaryFixedVariant0d7_KjU() : j37, (i2 & 256) != 0 ? colorLightTokens.m2100getSecondaryFixed0d7_KjU() : j38, (i2 & 512) != 0 ? colorLightTokens.m2101getSecondaryFixedDim0d7_KjU() : j39, (i2 & 1024) != 0 ? colorLightTokens.m2083getOnSecondaryFixed0d7_KjU() : j40, (i2 & 2048) != 0 ? colorLightTokens.m2084getOnSecondaryFixedVariant0d7_KjU() : j41, (i2 & 4096) != 0 ? colorLightTokens.m2114getTertiaryFixed0d7_KjU() : j42, (i2 & 8192) != 0 ? colorLightTokens.m2115getTertiaryFixedDim0d7_KjU() : j43, (i2 & FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR) != 0 ? colorLightTokens.m2089getOnTertiaryFixed0d7_KjU() : j44, (i2 & 32768) != 0 ? colorLightTokens.m2090getOnTertiaryFixedVariant0d7_KjU() : j45);
    }

    /* renamed from: surfaceColorAtElevation-3ABfNKs, reason: not valid java name */
    public static final long m1210surfaceColorAtElevation3ABfNKs(ColorScheme colorScheme, float f) {
        if (Dp.m4515equalsimpl0(f, Dp.m4514constructorimpl(0.0f))) {
            return colorScheme.m1189getSurface0d7_KjU();
        }
        float fLog = ((((float) Math.log(f + 1.0f)) * 4.5f) + 2.0f) / 100.0f;
        long jM1197getSurfaceTint0d7_KjU = colorScheme.m1197getSurfaceTint0d7_KjU();
        return ColorKt.m3037compositeOverOWjLjI(ColorKt.Color(Color.m3002getRedimpl(jM1197getSurfaceTint0d7_KjU), Color.m3001getGreenimpl(jM1197getSurfaceTint0d7_KjU), Color.m2999getBlueimpl(jM1197getSurfaceTint0d7_KjU), fLog, Color.m3000getColorSpaceimpl(jM1197getSurfaceTint0d7_KjU)), colorScheme.m1189getSurface0d7_KjU());
    }
}
