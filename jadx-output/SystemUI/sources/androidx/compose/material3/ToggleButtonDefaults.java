package androidx.compose.material3;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.tokens.ButtonLargeTokens;
import androidx.compose.material3.tokens.ButtonMediumTokens;
import androidx.compose.material3.tokens.ButtonSmallTokens;
import androidx.compose.material3.tokens.ButtonXLargeTokens;
import androidx.compose.material3.tokens.ButtonXSmallTokens;
import androidx.compose.material3.tokens.ElevatedButtonTokens;
import androidx.compose.material3.tokens.FilledButtonTokens;
import androidx.compose.material3.tokens.OutlinedButtonTokens;
import androidx.compose.material3.tokens.TonalButtonTokens;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.unit.Dp;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ToggleButtonDefaults {
    private static final PaddingValues ContentPadding;
    public static final ToggleButtonDefaults INSTANCE = new ToggleButtonDefaults();
    public static final float IconSize;
    public static final float IconSpacing;
    public static final float MinHeight;

    static {
        ButtonSmallTokens buttonSmallTokens = ButtonSmallTokens.INSTANCE;
        MinHeight = buttonSmallTokens.m1982getContainerHeightD9Ej5fM();
        float fM1985getLeadingSpaceD9Ej5fM = buttonSmallTokens.m1985getLeadingSpaceD9Ej5fM();
        float fM1987getTrailingSpaceD9Ej5fM = buttonSmallTokens.m1987getTrailingSpaceD9Ej5fM();
        float fM4514constructorimpl = Dp.m4514constructorimpl(8.0f);
        IconSpacing = buttonSmallTokens.m1983getIconLabelSpaceD9Ej5fM();
        IconSize = buttonSmallTokens.m1984getIconSizeD9Ej5fM();
        ContentPadding = PaddingKt.m461PaddingValuesa9UjIt4(fM1985getLeadingSpaceD9Ej5fM, fM4514constructorimpl, fM1987getTrailingSpaceD9Ej5fM, fM4514constructorimpl);
    }

    public final ToggleButtonColors elevatedToggleButtonColors(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1388157941, i, -1, "androidx.compose.material3.ToggleButtonDefaults.elevatedToggleButtonColors (ToggleButton.kt:576)");
        }
        ToggleButtonColors defaultElevatedToggleButtonColors$material3 = getDefaultElevatedToggleButtonColors$material3(MaterialTheme.INSTANCE.getColorScheme(composer, 6));
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return defaultElevatedToggleButtonColors$material3;
    }

    /* renamed from: elevatedToggleButtonColors-5tl4gsc, reason: not valid java name */
    public final ToggleButtonColors m1744elevatedToggleButtonColors5tl4gsc(long j, long j2, long j3, long j4, long j5, long j6, Composer composer, int i, int i2) {
        long jM3028getUnspecified0d7_KjU = (i2 & 1) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j;
        long jM3028getUnspecified0d7_KjU2 = (i2 & 2) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j2;
        long jM3028getUnspecified0d7_KjU3 = (i2 & 4) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j3;
        long jM3028getUnspecified0d7_KjU4 = (i2 & 8) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j4;
        long jM3028getUnspecified0d7_KjU5 = (i2 & 16) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j5;
        long jM3028getUnspecified0d7_KjU6 = (i2 & 32) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j6;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1621927923, i, -1, "androidx.compose.material3.ToggleButtonDefaults.elevatedToggleButtonColors (ToggleButton.kt:600)");
        }
        ToggleButtonColors toggleButtonColorsM1737copytNS2XkQ = getDefaultElevatedToggleButtonColors$material3(MaterialTheme.INSTANCE.getColorScheme(composer, 6)).m1737copytNS2XkQ(jM3028getUnspecified0d7_KjU, jM3028getUnspecified0d7_KjU2, jM3028getUnspecified0d7_KjU3, jM3028getUnspecified0d7_KjU4, jM3028getUnspecified0d7_KjU5, jM3028getUnspecified0d7_KjU6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return toggleButtonColorsM1737copytNS2XkQ;
    }

    public final Shape getCheckedShape(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1560635515, i, -1, "androidx.compose.material3.ToggleButtonDefaults.<get-checkedShape> (ToggleButton.kt:465)");
        }
        Shape value = ShapesKt.getValue(ButtonSmallTokens.INSTANCE.getSelectedContainerShapeSquare(), composer, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return value;
    }

    public final PaddingValues getContentPadding() {
        return ContentPadding;
    }

    public final ToggleButtonColors getDefaultElevatedToggleButtonColors$material3(ColorScheme colorScheme) {
        ToggleButtonColors defaultElevatedToggleButtonColorsCached$material3 = colorScheme.getDefaultElevatedToggleButtonColorsCached$material3();
        if (defaultElevatedToggleButtonColorsCached$material3 != null) {
            return defaultElevatedToggleButtonColorsCached$material3;
        }
        ElevatedButtonTokens elevatedButtonTokens = ElevatedButtonTokens.INSTANCE;
        long jFromToken = ColorSchemeKt.fromToken(colorScheme, elevatedButtonTokens.getUnselectedContainerColor());
        long jFromToken2 = ColorSchemeKt.fromToken(colorScheme, elevatedButtonTokens.getUnselectedPressedLabelTextColor());
        long jFromToken3 = ColorSchemeKt.fromToken(colorScheme, elevatedButtonTokens.getDisabledContainerColor());
        long jColor = ColorKt.Color(Color.m3002getRedimpl(jFromToken3), Color.m3001getGreenimpl(jFromToken3), Color.m2999getBlueimpl(jFromToken3), elevatedButtonTokens.getDisabledContainerOpacity(), Color.m3000getColorSpaceimpl(jFromToken3));
        long jFromToken4 = ColorSchemeKt.fromToken(colorScheme, elevatedButtonTokens.getDisabledLabelTextColor());
        ToggleButtonColors toggleButtonColors = new ToggleButtonColors(jFromToken, jFromToken2, jColor, ColorKt.Color(Color.m3002getRedimpl(jFromToken4), Color.m3001getGreenimpl(jFromToken4), Color.m2999getBlueimpl(jFromToken4), elevatedButtonTokens.getDisabledLabelTextOpacity(), Color.m3000getColorSpaceimpl(jFromToken4)), ColorSchemeKt.fromToken(colorScheme, elevatedButtonTokens.getSelectedContainerColor()), ColorSchemeKt.fromToken(colorScheme, elevatedButtonTokens.getSelectedPressedLabelTextColor()));
        colorScheme.setDefaultElevatedToggleButtonColorsCached$material3(toggleButtonColors);
        return toggleButtonColors;
    }

    public final ToggleButtonColors getDefaultOutlinedToggleButtonColors$material3(ColorScheme colorScheme) {
        ToggleButtonColors defaultOutlinedToggleButtonColorsCached$material3 = colorScheme.getDefaultOutlinedToggleButtonColorsCached$material3();
        if (defaultOutlinedToggleButtonColorsCached$material3 != null) {
            return defaultOutlinedToggleButtonColorsCached$material3;
        }
        long jM3027getTransparent0d7_KjU = Color.Companion.m3027getTransparent0d7_KjU();
        OutlinedButtonTokens outlinedButtonTokens = OutlinedButtonTokens.INSTANCE;
        long jFromToken = ColorSchemeKt.fromToken(colorScheme, outlinedButtonTokens.getUnselectedLabelTextColor());
        long jFromToken2 = ColorSchemeKt.fromToken(colorScheme, outlinedButtonTokens.getDisabledOutlineColor());
        long jColor = ColorKt.Color(Color.m3002getRedimpl(jFromToken2), Color.m3001getGreenimpl(jFromToken2), Color.m2999getBlueimpl(jFromToken2), outlinedButtonTokens.getDisabledContainerOpacity(), Color.m3000getColorSpaceimpl(jFromToken2));
        long jFromToken3 = ColorSchemeKt.fromToken(colorScheme, outlinedButtonTokens.getDisabledLabelTextColor());
        ToggleButtonColors toggleButtonColors = new ToggleButtonColors(jM3027getTransparent0d7_KjU, jFromToken, jColor, ColorKt.Color(Color.m3002getRedimpl(jFromToken3), Color.m3001getGreenimpl(jFromToken3), Color.m2999getBlueimpl(jFromToken3), outlinedButtonTokens.getDisabledLabelTextOpacity(), Color.m3000getColorSpaceimpl(jFromToken3)), ColorSchemeKt.fromToken(colorScheme, outlinedButtonTokens.getSelectedContainerColor()), ColorSchemeKt.fromToken(colorScheme, outlinedButtonTokens.getSelectedLabelTextColor()));
        colorScheme.setDefaultOutlinedToggleButtonColorsCached$material3(toggleButtonColors);
        return toggleButtonColors;
    }

    public final ToggleButtonColors getDefaultToggleButtonColors$material3(ColorScheme colorScheme) {
        ToggleButtonColors defaultToggleButtonColorsCached$material3 = colorScheme.getDefaultToggleButtonColorsCached$material3();
        if (defaultToggleButtonColorsCached$material3 != null) {
            return defaultToggleButtonColorsCached$material3;
        }
        FilledButtonTokens filledButtonTokens = FilledButtonTokens.INSTANCE;
        long jFromToken = ColorSchemeKt.fromToken(colorScheme, filledButtonTokens.getUnselectedContainerColor());
        long jFromToken2 = ColorSchemeKt.fromToken(colorScheme, filledButtonTokens.getUnselectedPressedLabelTextColor());
        long jFromToken3 = ColorSchemeKt.fromToken(colorScheme, filledButtonTokens.getDisabledContainerColor());
        long jColor = ColorKt.Color(Color.m3002getRedimpl(jFromToken3), Color.m3001getGreenimpl(jFromToken3), Color.m2999getBlueimpl(jFromToken3), filledButtonTokens.getDisabledContainerOpacity(), Color.m3000getColorSpaceimpl(jFromToken3));
        long jFromToken4 = ColorSchemeKt.fromToken(colorScheme, filledButtonTokens.getDisabledLabelTextColor());
        ToggleButtonColors toggleButtonColors = new ToggleButtonColors(jFromToken, jFromToken2, jColor, ColorKt.Color(Color.m3002getRedimpl(jFromToken4), Color.m3001getGreenimpl(jFromToken4), Color.m2999getBlueimpl(jFromToken4), filledButtonTokens.getDisabledLabelTextOpacity(), Color.m3000getColorSpaceimpl(jFromToken4)), ColorSchemeKt.fromToken(colorScheme, filledButtonTokens.getSelectedContainerColor()), ColorSchemeKt.fromToken(colorScheme, filledButtonTokens.getSelectedPressedLabelTextColor()));
        colorScheme.setDefaultToggleButtonColorsCached$material3(toggleButtonColors);
        return toggleButtonColors;
    }

    public final ToggleButtonShapes getDefaultToggleButtonShapes$material3(Shapes shapes) {
        ToggleButtonShapes defaultToggleButtonShapesCached$material3 = shapes.getDefaultToggleButtonShapesCached$material3();
        if (defaultToggleButtonShapesCached$material3 != null) {
            return defaultToggleButtonShapesCached$material3;
        }
        ButtonSmallTokens buttonSmallTokens = ButtonSmallTokens.INSTANCE;
        ToggleButtonShapes toggleButtonShapes = new ToggleButtonShapes(ShapesKt.fromToken(shapes, buttonSmallTokens.getContainerShapeRound()), RoundedCornerShapeKt.m637RoundedCornerShape0680j_4(Dp.m4514constructorimpl(6.0f)), ShapesKt.fromToken(shapes, buttonSmallTokens.getSelectedContainerShapeSquare()));
        shapes.setDefaultToggleButtonShapesCached$material3(toggleButtonShapes);
        return toggleButtonShapes;
    }

    public final ToggleButtonColors getDefaultTonalToggleButtonColors$material3(ColorScheme colorScheme) {
        ToggleButtonColors defaultTonalToggleButtonColorsCached$material3 = colorScheme.getDefaultTonalToggleButtonColorsCached$material3();
        if (defaultTonalToggleButtonColorsCached$material3 != null) {
            return defaultTonalToggleButtonColorsCached$material3;
        }
        TonalButtonTokens tonalButtonTokens = TonalButtonTokens.INSTANCE;
        long jFromToken = ColorSchemeKt.fromToken(colorScheme, tonalButtonTokens.getUnselectedContainerColor());
        long jFromToken2 = ColorSchemeKt.fromToken(colorScheme, tonalButtonTokens.getUnselectedLabelTextColor());
        long jFromToken3 = ColorSchemeKt.fromToken(colorScheme, tonalButtonTokens.getDisabledContainerColor());
        long jColor = ColorKt.Color(Color.m3002getRedimpl(jFromToken3), Color.m3001getGreenimpl(jFromToken3), Color.m2999getBlueimpl(jFromToken3), tonalButtonTokens.getDisabledContainerOpacity(), Color.m3000getColorSpaceimpl(jFromToken3));
        long jFromToken4 = ColorSchemeKt.fromToken(colorScheme, tonalButtonTokens.getDisabledLabelTextColor());
        ToggleButtonColors toggleButtonColors = new ToggleButtonColors(jFromToken, jFromToken2, jColor, ColorKt.Color(Color.m3002getRedimpl(jFromToken4), Color.m3001getGreenimpl(jFromToken4), Color.m2999getBlueimpl(jFromToken4), tonalButtonTokens.getDisabledLabelTextOpacity(), Color.m3000getColorSpaceimpl(jFromToken4)), ColorSchemeKt.fromToken(colorScheme, tonalButtonTokens.getSelectedContainerColor()), ColorSchemeKt.fromToken(colorScheme, tonalButtonTokens.getSelectedLabelTextColor()));
        colorScheme.setDefaultTonalToggleButtonColorsCached$material3(toggleButtonColors);
        return toggleButtonColors;
    }

    public final Shape getExtraLargeCheckedSquareShape(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-812664635, i, -1, "androidx.compose.material3.ToggleButtonDefaults.<get-extraLargeCheckedSquareShape> (ToggleButton.kt:513)");
        }
        Shape value = ShapesKt.getValue(ButtonXLargeTokens.INSTANCE.getContainerShapeSquare(), composer, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return value;
    }

    public final Shape getExtraLargePressedShape(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1887476091, i, -1, "androidx.compose.material3.ToggleButtonDefaults.<get-extraLargePressedShape> (ToggleButton.kt:497)");
        }
        Shape value = ShapesKt.getValue(ButtonXLargeTokens.INSTANCE.getPressedContainerShape(), composer, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return value;
    }

    public final Shape getExtraLargeSquareShape(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1619300349, i, -1, "androidx.compose.material3.ToggleButtonDefaults.<get-extraLargeSquareShape> (ToggleButton.kt:481)");
        }
        Shape value = ShapesKt.getValue(ButtonXLargeTokens.INSTANCE.getContainerShapeSquare(), composer, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return value;
    }

    public final Shape getExtraSmallCheckedSquareShape(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1161276741, i, -1, "androidx.compose.material3.ToggleButtonDefaults.<get-extraSmallCheckedSquareShape> (ToggleButton.kt:501)");
        }
        Shape value = ShapesKt.getValue(ButtonXSmallTokens.INSTANCE.getContainerShapeSquare(), composer, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return value;
    }

    public final Shape getExtraSmallPressedShape(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1550187515, i, -1, "androidx.compose.material3.ToggleButtonDefaults.<get-extraSmallPressedShape> (ToggleButton.kt:485)");
        }
        Shape value = ShapesKt.getValue(ButtonXSmallTokens.INSTANCE.getPressedContainerShape(), composer, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return value;
    }

    public final Shape getExtraSmallSquareShape(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-2098062181, i, -1, "androidx.compose.material3.ToggleButtonDefaults.<get-extraSmallSquareShape> (ToggleButton.kt:469)");
        }
        Shape value = ShapesKt.getValue(ButtonXSmallTokens.INSTANCE.getContainerShapeSquare(), composer, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return value;
    }

    /* renamed from: getIconSize-D9Ej5fM, reason: not valid java name */
    public final float m1745getIconSizeD9Ej5fM() {
        return IconSize;
    }

    /* renamed from: getIconSpacing-D9Ej5fM, reason: not valid java name */
    public final float m1746getIconSpacingD9Ej5fM() {
        return IconSpacing;
    }

    public final Shape getLargeCheckedSquareShape(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(2008029189, i, -1, "androidx.compose.material3.ToggleButtonDefaults.<get-largeCheckedSquareShape> (ToggleButton.kt:509)");
        }
        Shape value = ShapesKt.getValue(ButtonLargeTokens.INSTANCE.getContainerShapeSquare(), composer, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return value;
    }

    public final Shape getLargePressedShape(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(811908737, i, -1, "androidx.compose.material3.ToggleButtonDefaults.<get-largePressedShape> (ToggleButton.kt:493)");
        }
        Shape value = ShapesKt.getValue(ButtonLargeTokens.INSTANCE.getPressedContainerShape(), composer, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return value;
    }

    public final Shape getLargeSquareShape(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-872190043, i, -1, "androidx.compose.material3.ToggleButtonDefaults.<get-largeSquareShape> (ToggleButton.kt:477)");
        }
        Shape value = ShapesKt.getValue(ButtonLargeTokens.INSTANCE.getContainerShapeSquare(), composer, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return value;
    }

    public final Shape getMediumCheckedSquareShape(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-163559803, i, -1, "androidx.compose.material3.ToggleButtonDefaults.<get-mediumCheckedSquareShape> (ToggleButton.kt:505)");
        }
        Shape value = ShapesKt.getValue(ButtonMediumTokens.INSTANCE.getContainerShapeSquare(), composer, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return value;
    }

    public final Shape getMediumPressedShape(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(186887365, i, -1, "androidx.compose.material3.ToggleButtonDefaults.<get-mediumPressedShape> (ToggleButton.kt:489)");
        }
        Shape value = ShapesKt.getValue(ButtonMediumTokens.INSTANCE.getPressedContainerShape(), composer, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return value;
    }

    public final Shape getMediumSquareShape(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(904721879, i, -1, "androidx.compose.material3.ToggleButtonDefaults.<get-mediumSquareShape> (ToggleButton.kt:473)");
        }
        Shape value = ShapesKt.getValue(ButtonMediumTokens.INSTANCE.getContainerShapeSquare(), composer, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return value;
    }

    /* renamed from: getMinHeight-D9Ej5fM, reason: not valid java name */
    public final float m1747getMinHeightD9Ej5fM() {
        return MinHeight;
    }

    public final Shape getPressedShape(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1385815397, i, -1, "androidx.compose.material3.ToggleButtonDefaults.<get-pressedShape> (ToggleButton.kt:461)");
        }
        RoundedCornerShape roundedCornerShapeM637RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m637RoundedCornerShape0680j_4(Dp.m4514constructorimpl(6.0f));
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return roundedCornerShapeM637RoundedCornerShape0680j_4;
    }

    public final Shape getRoundShape(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1185355301, i, -1, "androidx.compose.material3.ToggleButtonDefaults.<get-roundShape> (ToggleButton.kt:449)");
        }
        Shape value = ShapesKt.getValue(ButtonSmallTokens.INSTANCE.getContainerShapeRound(), composer, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return value;
    }

    public final Shape getShape(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(613821363, i, -1, "androidx.compose.material3.ToggleButtonDefaults.<get-shape> (ToggleButton.kt:457)");
        }
        Shape value = ShapesKt.getValue(ButtonSmallTokens.INSTANCE.getContainerShapeRound(), composer, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return value;
    }

    public final Shape getSquareShape(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(72021741, i, -1, "androidx.compose.material3.ToggleButtonDefaults.<get-squareShape> (ToggleButton.kt:453)");
        }
        Shape value = ShapesKt.getValue(ButtonSmallTokens.INSTANCE.getContainerShapeSquare(), composer, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return value;
    }

    public final ToggleButtonColors outlinedToggleButtonColors(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-188416429, i, -1, "androidx.compose.material3.ToggleButtonDefaults.outlinedToggleButtonColors (ToggleButton.kt:690)");
        }
        ToggleButtonColors defaultOutlinedToggleButtonColors$material3 = getDefaultOutlinedToggleButtonColors$material3(MaterialTheme.INSTANCE.getColorScheme(composer, 6));
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return defaultOutlinedToggleButtonColors$material3;
    }

    /* renamed from: outlinedToggleButtonColors-5tl4gsc, reason: not valid java name */
    public final ToggleButtonColors m1748outlinedToggleButtonColors5tl4gsc(long j, long j2, long j3, long j4, long j5, long j6, Composer composer, int i, int i2) {
        long jM3028getUnspecified0d7_KjU = (i2 & 1) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j;
        long jM3028getUnspecified0d7_KjU2 = (i2 & 2) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j2;
        long jM3028getUnspecified0d7_KjU3 = (i2 & 4) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j3;
        long jM3028getUnspecified0d7_KjU4 = (i2 & 8) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j4;
        long jM3028getUnspecified0d7_KjU5 = (i2 & 16) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j5;
        long jM3028getUnspecified0d7_KjU6 = (i2 & 32) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j6;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1380079813, i, -1, "androidx.compose.material3.ToggleButtonDefaults.outlinedToggleButtonColors (ToggleButton.kt:714)");
        }
        ToggleButtonColors toggleButtonColorsM1737copytNS2XkQ = getDefaultOutlinedToggleButtonColors$material3(MaterialTheme.INSTANCE.getColorScheme(composer, 6)).m1737copytNS2XkQ(jM3028getUnspecified0d7_KjU, jM3028getUnspecified0d7_KjU2, jM3028getUnspecified0d7_KjU3, jM3028getUnspecified0d7_KjU4, jM3028getUnspecified0d7_KjU5, jM3028getUnspecified0d7_KjU6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return toggleButtonColorsM1737copytNS2XkQ;
    }

    public final ToggleButtonShapes shapes(Shape shape, Shape shape2, Shape shape3, Composer composer, int i, int i2) {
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
            ComposerKt.traceEventStart(708154610, i, -1, "androidx.compose.material3.ToggleButtonDefaults.shapes (ToggleButton.kt:430)");
        }
        ToggleButtonShapes toggleButtonShapesCopy = getDefaultToggleButtonShapes$material3(MaterialTheme.INSTANCE.getShapes(composer, 6)).copy(shape, shape2, shape3);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return toggleButtonShapesCopy;
    }

    /* renamed from: shapesFor-8Feqmps, reason: not valid java name */
    public final ToggleButtonShapes m1749shapesFor8Feqmps(float f, Composer composer, int i) {
        ToggleButtonShapes toggleButtonShapesShapes;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(176948154, i, -1, "androidx.compose.material3.ToggleButtonDefaults.shapesFor (ToggleButton.kt:748)");
        }
        ButtonDefaults buttonDefaults = ButtonDefaults.INSTANCE;
        float fM1102getExtraSmallContainerHeightD9Ej5fM = buttonDefaults.m1102getExtraSmallContainerHeightD9Ej5fM();
        float fM1113getMinHeightD9Ej5fM = buttonDefaults.m1113getMinHeightD9Ej5fM();
        float fM1110getMediumContainerHeightD9Ej5fM = buttonDefaults.m1110getMediumContainerHeightD9Ej5fM();
        float fM1107getLargeContainerHeightD9Ej5fM = buttonDefaults.m1107getLargeContainerHeightD9Ej5fM();
        float fM1099getExtraLargeContainerHeightD9Ej5fM = buttonDefaults.m1099getExtraLargeContainerHeightD9Ej5fM();
        if (Dp.m4513compareTo0680j_4(f, Dp.m4514constructorimpl(Dp.m4514constructorimpl(fM1102getExtraSmallContainerHeightD9Ej5fM + fM1113getMinHeightD9Ej5fM) / 2.0f)) <= 0) {
            composer.startReplaceGroup(-1751500654);
            int i2 = (i >> 3) & 14;
            toggleButtonShapesShapes = shapes(getShape(composer, i2), getExtraSmallPressedShape(composer, i2), getExtraSmallCheckedSquareShape(composer, i2), composer, (i << 6) & 7168, 0);
            composer.endReplaceGroup();
        } else if (Dp.m4513compareTo0680j_4(f, Dp.m4514constructorimpl(Dp.m4514constructorimpl(fM1113getMinHeightD9Ej5fM + fM1110getMediumContainerHeightD9Ej5fM) / 2.0f)) <= 0) {
            composer.startReplaceGroup(-1751492862);
            toggleButtonShapesShapes = shapes(composer, (i >> 3) & 14);
            composer.endReplaceGroup();
        } else if (Dp.m4513compareTo0680j_4(f, Dp.m4514constructorimpl(Dp.m4514constructorimpl(fM1110getMediumContainerHeightD9Ej5fM + fM1107getLargeContainerHeightD9Ej5fM) / 2.0f)) <= 0) {
            composer.startReplaceGroup(-1751489846);
            int i3 = (i >> 3) & 14;
            toggleButtonShapesShapes = shapes(getShape(composer, i3), getMediumPressedShape(composer, i3), getMediumCheckedSquareShape(composer, i3), composer, (i << 6) & 7168, 0);
            composer.endReplaceGroup();
        } else if (Dp.m4513compareTo0680j_4(f, Dp.m4514constructorimpl(Dp.m4514constructorimpl(fM1107getLargeContainerHeightD9Ej5fM + fM1099getExtraLargeContainerHeightD9Ej5fM) / 2.0f)) <= 0) {
            composer.startReplaceGroup(-1751481624);
            int i4 = (i >> 3) & 14;
            toggleButtonShapesShapes = shapes(getShape(composer, i4), getLargePressedShape(composer, i4), getLargeCheckedSquareShape(composer, i4), composer, (i << 6) & 7168, 0);
            composer.endReplaceGroup();
        } else {
            composer.startReplaceGroup(-1751474862);
            int i5 = (i >> 3) & 14;
            toggleButtonShapesShapes = shapes(getShape(composer, i5), getExtraLargePressedShape(composer, i5), getExtraLargeCheckedSquareShape(composer, i5), composer, (i << 6) & 7168, 0);
            composer.endReplaceGroup();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return toggleButtonShapesShapes;
    }

    public final ToggleButtonColors toggleButtonColors(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1477900181, i, -1, "androidx.compose.material3.ToggleButtonDefaults.toggleButtonColors (ToggleButton.kt:519)");
        }
        ToggleButtonColors defaultToggleButtonColors$material3 = getDefaultToggleButtonColors$material3(MaterialTheme.INSTANCE.getColorScheme(composer, 6));
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return defaultToggleButtonColors$material3;
    }

    /* renamed from: toggleButtonColors-5tl4gsc, reason: not valid java name */
    public final ToggleButtonColors m1750toggleButtonColors5tl4gsc(long j, long j2, long j3, long j4, long j5, long j6, Composer composer, int i, int i2) {
        long jM3028getUnspecified0d7_KjU = (i2 & 1) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j;
        long jM3028getUnspecified0d7_KjU2 = (i2 & 2) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j2;
        long jM3028getUnspecified0d7_KjU3 = (i2 & 4) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j3;
        long jM3028getUnspecified0d7_KjU4 = (i2 & 8) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j4;
        long jM3028getUnspecified0d7_KjU5 = (i2 & 16) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j5;
        long jM3028getUnspecified0d7_KjU6 = (i2 & 32) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j6;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1534216259, i, -1, "androidx.compose.material3.ToggleButtonDefaults.toggleButtonColors (ToggleButton.kt:541)");
        }
        ToggleButtonColors toggleButtonColorsM1737copytNS2XkQ = getDefaultToggleButtonColors$material3(MaterialTheme.INSTANCE.getColorScheme(composer, 6)).m1737copytNS2XkQ(jM3028getUnspecified0d7_KjU, jM3028getUnspecified0d7_KjU2, jM3028getUnspecified0d7_KjU3, jM3028getUnspecified0d7_KjU4, jM3028getUnspecified0d7_KjU5, jM3028getUnspecified0d7_KjU6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return toggleButtonColorsM1737copytNS2XkQ;
    }

    public final ToggleButtonColors tonalToggleButtonColors(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-793286573, i, -1, "androidx.compose.material3.ToggleButtonDefaults.tonalToggleButtonColors (ToggleButton.kt:635)");
        }
        ToggleButtonColors defaultTonalToggleButtonColors$material3 = getDefaultTonalToggleButtonColors$material3(MaterialTheme.INSTANCE.getColorScheme(composer, 6));
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return defaultTonalToggleButtonColors$material3;
    }

    /* renamed from: tonalToggleButtonColors-5tl4gsc, reason: not valid java name */
    public final ToggleButtonColors m1751tonalToggleButtonColors5tl4gsc(long j, long j2, long j3, long j4, long j5, long j6, Composer composer, int i, int i2) {
        long jM3028getUnspecified0d7_KjU = (i2 & 1) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j;
        long jM3028getUnspecified0d7_KjU2 = (i2 & 2) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j2;
        long jM3028getUnspecified0d7_KjU3 = (i2 & 4) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j3;
        long jM3028getUnspecified0d7_KjU4 = (i2 & 8) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j4;
        long jM3028getUnspecified0d7_KjU5 = (i2 & 16) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j5;
        long jM3028getUnspecified0d7_KjU6 = (i2 & 32) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j6;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(241675973, i, -1, "androidx.compose.material3.ToggleButtonDefaults.tonalToggleButtonColors (ToggleButton.kt:658)");
        }
        ToggleButtonColors toggleButtonColorsM1737copytNS2XkQ = getDefaultTonalToggleButtonColors$material3(MaterialTheme.INSTANCE.getColorScheme(composer, 6)).m1737copytNS2XkQ(jM3028getUnspecified0d7_KjU, jM3028getUnspecified0d7_KjU2, jM3028getUnspecified0d7_KjU3, jM3028getUnspecified0d7_KjU4, jM3028getUnspecified0d7_KjU5, jM3028getUnspecified0d7_KjU6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return toggleButtonColorsM1737copytNS2XkQ;
    }

    public final ToggleButtonShapes shapes(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-908956393, i, -1, "androidx.compose.material3.ToggleButtonDefaults.shapes (ToggleButton.kt:414)");
        }
        ToggleButtonShapes defaultToggleButtonShapes$material3 = getDefaultToggleButtonShapes$material3(MaterialTheme.INSTANCE.getShapes(composer, 6));
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return defaultToggleButtonShapes$material3;
    }
}
