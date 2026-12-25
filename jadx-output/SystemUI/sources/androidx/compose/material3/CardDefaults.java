package androidx.compose.material3;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.material3.tokens.ElevatedCardTokens;
import androidx.compose.material3.tokens.FilledCardTokens;
import androidx.compose.material3.tokens.OutlinedCardTokens;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shape;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class CardDefaults {
    public static final CardDefaults INSTANCE = new CardDefaults();

    public final CardColors cardColors(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1876034303, i, -1, "androidx.compose.material3.CardDefaults.cardColors (Card.kt:472)");
        }
        CardColors defaultCardColors$material3 = getDefaultCardColors$material3(MaterialTheme.INSTANCE.getColorScheme(composer, 6));
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return defaultCardColors$material3;
    }

    /* renamed from: cardColors-ro_MJ88, reason: not valid java name */
    public final CardColors m1128cardColorsro_MJ88(long j, long j2, long j3, long j4, Composer composer, int i, int i2) {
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
            j4 = ColorKt.Color(Color.m3002getRedimpl(j2), Color.m3001getGreenimpl(j2), Color.m2999getBlueimpl(j2), 0.38f, Color.m3000getColorSpaceimpl(j2));
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1589582123, i, -1, "androidx.compose.material3.CardDefaults.cardColors (Card.kt:490)");
        }
        long j5 = j2;
        long j6 = j;
        CardColors cardColorsM1123copyjRlVdoo = getDefaultCardColors$material3(MaterialTheme.INSTANCE.getColorScheme(composer, 6)).m1123copyjRlVdoo(j6, j5, j3, j4);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return cardColorsM1123copyjRlVdoo;
    }

    /* renamed from: cardElevation-aqJV_2Y, reason: not valid java name */
    public final CardElevation m1129cardElevationaqJV_2Y(float f, float f2, float f3, float f4, float f5, float f6, Composer composer, int i, int i2) {
        if ((i2 & 1) != 0) {
            f = FilledCardTokens.INSTANCE.m2192getContainerElevationD9Ej5fM();
        }
        if ((i2 & 2) != 0) {
            f2 = FilledCardTokens.INSTANCE.m2198getPressedContainerElevationD9Ej5fM();
        }
        if ((i2 & 4) != 0) {
            f3 = FilledCardTokens.INSTANCE.m2195getFocusContainerElevationD9Ej5fM();
        }
        if ((i2 & 8) != 0) {
            f4 = FilledCardTokens.INSTANCE.m2196getHoverContainerElevationD9Ej5fM();
        }
        if ((i2 & 16) != 0) {
            f5 = FilledCardTokens.INSTANCE.m2194getDraggedContainerElevationD9Ej5fM();
        }
        float f7 = f5;
        if ((i2 & 32) != 0) {
            f6 = FilledCardTokens.INSTANCE.m2193getDisabledContainerElevationD9Ej5fM();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-574898487, i, -1, "androidx.compose.material3.CardDefaults.cardElevation (Card.kt:400)");
        }
        float f8 = f6;
        float f9 = f3;
        float f10 = f;
        CardElevation cardElevation = new CardElevation(f10, f2, f9, f4, f7, f8);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return cardElevation;
    }

    public final CardColors elevatedCardColors(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1610137975, i, -1, "androidx.compose.material3.CardDefaults.elevatedCardColors (Card.kt:518)");
        }
        CardColors defaultElevatedCardColors$material3 = getDefaultElevatedCardColors$material3(MaterialTheme.INSTANCE.getColorScheme(composer, 6));
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return defaultElevatedCardColors$material3;
    }

    /* renamed from: elevatedCardColors-ro_MJ88, reason: not valid java name */
    public final CardColors m1130elevatedCardColorsro_MJ88(long j, long j2, long j3, long j4, Composer composer, int i, int i2) {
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
            j4 = ColorKt.Color(Color.m3002getRedimpl(j2), Color.m3001getGreenimpl(j2), Color.m2999getBlueimpl(j2), 0.38f, Color.m3000getColorSpaceimpl(j2));
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(139558303, i, -1, "androidx.compose.material3.CardDefaults.elevatedCardColors (Card.kt:536)");
        }
        long j5 = j2;
        long j6 = j;
        CardColors cardColorsM1123copyjRlVdoo = getDefaultElevatedCardColors$material3(MaterialTheme.INSTANCE.getColorScheme(composer, 6)).m1123copyjRlVdoo(j6, j5, j3, j4);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return cardColorsM1123copyjRlVdoo;
    }

    /* renamed from: elevatedCardElevation-aqJV_2Y, reason: not valid java name */
    public final CardElevation m1131elevatedCardElevationaqJV_2Y(float f, float f2, float f3, float f4, float f5, float f6, Composer composer, int i, int i2) {
        if ((i2 & 1) != 0) {
            f = ElevatedCardTokens.INSTANCE.m2129getContainerElevationD9Ej5fM();
        }
        if ((i2 & 2) != 0) {
            f2 = ElevatedCardTokens.INSTANCE.m2135getPressedContainerElevationD9Ej5fM();
        }
        if ((i2 & 4) != 0) {
            f3 = ElevatedCardTokens.INSTANCE.m2132getFocusContainerElevationD9Ej5fM();
        }
        if ((i2 & 8) != 0) {
            f4 = ElevatedCardTokens.INSTANCE.m2133getHoverContainerElevationD9Ej5fM();
        }
        if ((i2 & 16) != 0) {
            f5 = ElevatedCardTokens.INSTANCE.m2131getDraggedContainerElevationD9Ej5fM();
        }
        float f7 = f5;
        if ((i2 & 32) != 0) {
            f6 = ElevatedCardTokens.INSTANCE.m2130getDisabledContainerElevationD9Ej5fM();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1154241939, i, -1, "androidx.compose.material3.CardDefaults.elevatedCardElevation (Card.kt:430)");
        }
        float f8 = f6;
        float f9 = f3;
        float f10 = f;
        CardElevation cardElevation = new CardElevation(f10, f2, f9, f4, f7, f8);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return cardElevation;
    }

    public final CardColors getDefaultCardColors$material3(ColorScheme colorScheme) {
        CardColors defaultCardColorsCached$material3 = colorScheme.getDefaultCardColorsCached$material3();
        if (defaultCardColorsCached$material3 != null) {
            return defaultCardColorsCached$material3;
        }
        FilledCardTokens filledCardTokens = FilledCardTokens.INSTANCE;
        long jFromToken = ColorSchemeKt.fromToken(colorScheme, filledCardTokens.getContainerColor());
        long jM1204contentColorFor4WTKRHQ = ColorSchemeKt.m1204contentColorFor4WTKRHQ(colorScheme, ColorSchemeKt.fromToken(colorScheme, filledCardTokens.getContainerColor()));
        long jFromToken2 = ColorSchemeKt.fromToken(colorScheme, filledCardTokens.getDisabledContainerColor());
        long jM3037compositeOverOWjLjI = ColorKt.m3037compositeOverOWjLjI(ColorKt.Color(Color.m3002getRedimpl(jFromToken2), Color.m3001getGreenimpl(jFromToken2), Color.m2999getBlueimpl(jFromToken2), filledCardTokens.getDisabledContainerOpacity(), Color.m3000getColorSpaceimpl(jFromToken2)), ColorSchemeKt.fromToken(colorScheme, filledCardTokens.getContainerColor()));
        long jM1204contentColorFor4WTKRHQ2 = ColorSchemeKt.m1204contentColorFor4WTKRHQ(colorScheme, ColorSchemeKt.fromToken(colorScheme, filledCardTokens.getContainerColor()));
        CardColors cardColors = new CardColors(jFromToken, jM1204contentColorFor4WTKRHQ, jM3037compositeOverOWjLjI, ColorKt.Color(Color.m3002getRedimpl(jM1204contentColorFor4WTKRHQ2), Color.m3001getGreenimpl(jM1204contentColorFor4WTKRHQ2), Color.m2999getBlueimpl(jM1204contentColorFor4WTKRHQ2), 0.38f, Color.m3000getColorSpaceimpl(jM1204contentColorFor4WTKRHQ2)));
        colorScheme.setDefaultCardColorsCached$material3(cardColors);
        return cardColors;
    }

    public final CardColors getDefaultElevatedCardColors$material3(ColorScheme colorScheme) {
        CardColors defaultElevatedCardColorsCached$material3 = colorScheme.getDefaultElevatedCardColorsCached$material3();
        if (defaultElevatedCardColorsCached$material3 != null) {
            return defaultElevatedCardColorsCached$material3;
        }
        ElevatedCardTokens elevatedCardTokens = ElevatedCardTokens.INSTANCE;
        long jFromToken = ColorSchemeKt.fromToken(colorScheme, elevatedCardTokens.getContainerColor());
        long jM1204contentColorFor4WTKRHQ = ColorSchemeKt.m1204contentColorFor4WTKRHQ(colorScheme, ColorSchemeKt.fromToken(colorScheme, elevatedCardTokens.getContainerColor()));
        long jFromToken2 = ColorSchemeKt.fromToken(colorScheme, elevatedCardTokens.getDisabledContainerColor());
        long jM3037compositeOverOWjLjI = ColorKt.m3037compositeOverOWjLjI(ColorKt.Color(Color.m3002getRedimpl(jFromToken2), Color.m3001getGreenimpl(jFromToken2), Color.m2999getBlueimpl(jFromToken2), elevatedCardTokens.getDisabledContainerOpacity(), Color.m3000getColorSpaceimpl(jFromToken2)), ColorSchemeKt.fromToken(colorScheme, elevatedCardTokens.getDisabledContainerColor()));
        long jM1204contentColorFor4WTKRHQ2 = ColorSchemeKt.m1204contentColorFor4WTKRHQ(colorScheme, ColorSchemeKt.fromToken(colorScheme, elevatedCardTokens.getContainerColor()));
        CardColors cardColors = new CardColors(jFromToken, jM1204contentColorFor4WTKRHQ, jM3037compositeOverOWjLjI, ColorKt.Color(Color.m3002getRedimpl(jM1204contentColorFor4WTKRHQ2), Color.m3001getGreenimpl(jM1204contentColorFor4WTKRHQ2), Color.m2999getBlueimpl(jM1204contentColorFor4WTKRHQ2), 0.38f, Color.m3000getColorSpaceimpl(jM1204contentColorFor4WTKRHQ2)));
        colorScheme.setDefaultElevatedCardColorsCached$material3(cardColors);
        return cardColors;
    }

    public final CardColors getDefaultOutlinedCardColors$material3(ColorScheme colorScheme) {
        CardColors defaultOutlinedCardColorsCached$material3 = colorScheme.getDefaultOutlinedCardColorsCached$material3();
        if (defaultOutlinedCardColorsCached$material3 != null) {
            return defaultOutlinedCardColorsCached$material3;
        }
        OutlinedCardTokens outlinedCardTokens = OutlinedCardTokens.INSTANCE;
        long jFromToken = ColorSchemeKt.fromToken(colorScheme, outlinedCardTokens.getContainerColor());
        long jM1204contentColorFor4WTKRHQ = ColorSchemeKt.m1204contentColorFor4WTKRHQ(colorScheme, ColorSchemeKt.fromToken(colorScheme, outlinedCardTokens.getContainerColor()));
        long jFromToken2 = ColorSchemeKt.fromToken(colorScheme, outlinedCardTokens.getContainerColor());
        long jM1204contentColorFor4WTKRHQ2 = ColorSchemeKt.m1204contentColorFor4WTKRHQ(colorScheme, ColorSchemeKt.fromToken(colorScheme, outlinedCardTokens.getContainerColor()));
        CardColors cardColors = new CardColors(jFromToken, jM1204contentColorFor4WTKRHQ, jFromToken2, ColorKt.Color(Color.m3002getRedimpl(jM1204contentColorFor4WTKRHQ2), Color.m3001getGreenimpl(jM1204contentColorFor4WTKRHQ2), Color.m2999getBlueimpl(jM1204contentColorFor4WTKRHQ2), 0.38f, Color.m3000getColorSpaceimpl(jM1204contentColorFor4WTKRHQ2)));
        colorScheme.setDefaultOutlinedCardColorsCached$material3(cardColors);
        return cardColors;
    }

    public final Shape getElevatedShape(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-133496185, i, -1, "androidx.compose.material3.CardDefaults.<get-elevatedShape> (Card.kt:374)");
        }
        Shape value = ShapesKt.getValue(ElevatedCardTokens.INSTANCE.getContainerShape(), composer, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return value;
    }

    public final Shape getOutlinedShape(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1095404023, i, -1, "androidx.compose.material3.CardDefaults.<get-outlinedShape> (Card.kt:378)");
        }
        Shape value = ShapesKt.getValue(OutlinedCardTokens.INSTANCE.getContainerShape(), composer, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return value;
    }

    public final Shape getShape(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1266660211, i, -1, "androidx.compose.material3.CardDefaults.<get-shape> (Card.kt:370)");
        }
        Shape value = ShapesKt.getValue(FilledCardTokens.INSTANCE.getContainerShape(), composer, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return value;
    }

    public final BorderStroke outlinedCardBorder(boolean z, Composer composer, int i, int i2) {
        long jM3037compositeOverOWjLjI;
        if ((i2 & 1) != 0) {
            z = true;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-392936593, i, -1, "androidx.compose.material3.CardDefaults.outlinedCardBorder (Card.kt:613)");
        }
        if (z) {
            composer.startReplaceGroup(2106917102);
            jM3037compositeOverOWjLjI = ColorSchemeKt.getValue(OutlinedCardTokens.INSTANCE.getOutlineColor(), composer, 6);
            composer.endReplaceGroup();
        } else {
            composer.startReplaceGroup(2106996493);
            long value = ColorSchemeKt.getValue(OutlinedCardTokens.INSTANCE.getDisabledOutlineColor(), composer, 6);
            jM3037compositeOverOWjLjI = ColorKt.m3037compositeOverOWjLjI(ColorKt.Color(Color.m3002getRedimpl(value), Color.m3001getGreenimpl(value), Color.m2999getBlueimpl(value), 0.12f, Color.m3000getColorSpaceimpl(value)), ColorSchemeKt.getValue(ElevatedCardTokens.INSTANCE.getContainerColor(), composer, 6));
            composer.endReplaceGroup();
        }
        boolean zChanged = composer.changed(jM3037compositeOverOWjLjI);
        Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
            objRememberedValue = BorderStrokeKt.m156BorderStrokecXLIe8U(OutlinedCardTokens.INSTANCE.m2288getOutlineWidthD9Ej5fM(), jM3037compositeOverOWjLjI);
            composer.updateRememberedValue(objRememberedValue);
        }
        BorderStroke borderStroke = (BorderStroke) objRememberedValue;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return borderStroke;
    }

    public final CardColors outlinedCardColors(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1204388929, i, -1, "androidx.compose.material3.CardDefaults.outlinedCardColors (Card.kt:567)");
        }
        CardColors defaultOutlinedCardColors$material3 = getDefaultOutlinedCardColors$material3(MaterialTheme.INSTANCE.getColorScheme(composer, 6));
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return defaultOutlinedCardColors$material3;
    }

    /* renamed from: outlinedCardColors-ro_MJ88, reason: not valid java name */
    public final CardColors m1132outlinedCardColorsro_MJ88(long j, long j2, long j3, long j4, Composer composer, int i, int i2) {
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
            long jM1205contentColorForek8zF_U = ColorSchemeKt.m1205contentColorForek8zF_U(j, composer, i & 14);
            j4 = ColorKt.Color(Color.m3002getRedimpl(jM1205contentColorForek8zF_U), Color.m3001getGreenimpl(jM1205contentColorForek8zF_U), Color.m2999getBlueimpl(jM1205contentColorForek8zF_U), 0.38f, Color.m3000getColorSpaceimpl(jM1205contentColorForek8zF_U));
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1112362409, i, -1, "androidx.compose.material3.CardDefaults.outlinedCardColors (Card.kt:585)");
        }
        long j5 = j2;
        long j6 = j;
        CardColors cardColorsM1123copyjRlVdoo = getDefaultOutlinedCardColors$material3(MaterialTheme.INSTANCE.getColorScheme(composer, 6)).m1123copyjRlVdoo(j6, j5, j3, j4);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return cardColorsM1123copyjRlVdoo;
    }

    /* renamed from: outlinedCardElevation-aqJV_2Y, reason: not valid java name */
    public final CardElevation m1133outlinedCardElevationaqJV_2Y(float f, float f2, float f3, float f4, float f5, float f6, Composer composer, int i, int i2) {
        if ((i2 & 1) != 0) {
            f = OutlinedCardTokens.INSTANCE.m2282getContainerElevationD9Ej5fM();
        }
        if ((i2 & 2) != 0) {
            f2 = f;
        }
        if ((i2 & 4) != 0) {
            f3 = f;
        }
        if ((i2 & 8) != 0) {
            f4 = f;
        }
        if ((i2 & 16) != 0) {
            f5 = OutlinedCardTokens.INSTANCE.m2284getDraggedContainerElevationD9Ej5fM();
        }
        float f7 = f5;
        if ((i2 & 32) != 0) {
            f6 = OutlinedCardTokens.INSTANCE.m2283getDisabledContainerElevationD9Ej5fM();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-97678773, i, -1, "androidx.compose.material3.CardDefaults.outlinedCardElevation (Card.kt:459)");
        }
        float f8 = f6;
        float f9 = f3;
        float f10 = f;
        CardElevation cardElevation = new CardElevation(f10, f2, f9, f4, f7, f8);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return cardElevation;
    }
}
