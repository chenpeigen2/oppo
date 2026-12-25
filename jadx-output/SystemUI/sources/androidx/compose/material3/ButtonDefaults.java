package androidx.compose.material3;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.material3.tokens.BaselineButtonTokens;
import androidx.compose.material3.tokens.ButtonLargeTokens;
import androidx.compose.material3.tokens.ButtonMediumTokens;
import androidx.compose.material3.tokens.ButtonSmallTokens;
import androidx.compose.material3.tokens.ButtonXLargeTokens;
import androidx.compose.material3.tokens.ButtonXSmallTokens;
import androidx.compose.material3.tokens.ColorSchemeKeyTokens;
import androidx.compose.material3.tokens.ElevatedButtonTokens;
import androidx.compose.material3.tokens.FilledButtonTokens;
import androidx.compose.material3.tokens.FilledTonalButtonTokens;
import androidx.compose.material3.tokens.OutlinedButtonTokens;
import androidx.compose.material3.tokens.TextButtonTokens;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.oplus.transition.OplusAnimationController;
import com.oplus.transition.ShellContinuousTransitionController;
import kotlin.Deprecated;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ButtonDefaults {
    public static final float ButtonVerticalPadding;
    private static final PaddingValues ButtonWithIconContentPadding;
    private static final PaddingValues ContentPadding;
    public static final float ExtraLargeContainerHeight;
    public static final float ExtraLargeIconSize;
    public static final float ExtraLargeIconSpacing;
    public static final float ExtraSmallContainerHeight;
    public static final float ExtraSmallIconSize;
    public static final float ExtraSmallIconSpacing;
    public static final ButtonDefaults INSTANCE = new ButtonDefaults();
    public static final float IconLargeLeadingPadding;
    public static final float IconLargeTrailingPadding;
    public static final float IconMediumLeadingPadding;
    public static final float IconMediumTrailingPadding;
    public static final float IconSize;
    public static final float IconSmallHorizontalPadding;
    public static final float IconSpacing;
    public static final float LargeContainerHeight;
    public static final float LargeIconSize;
    public static final float LargeIconSpacing;
    public static final float LargeLeadingPadding;
    public static final float LargeTrailingPadding;
    public static final float LargeVerticalPadding;
    public static final float MediumContainerHeight;
    public static final float MediumIconSize;
    public static final float MediumIconSpacing;
    public static final float MediumLeadingPadding;
    public static final float MediumTrailingPadding;
    public static final float MediumVerticalPadding;
    public static final float MinHeight;
    public static final float MinWidth;
    public static final float SmallEndPadding;
    public static final float SmallIconSize;
    public static final float SmallStartPadding;
    public static final float SmallVerticalPadding;
    private static final PaddingValues TextButtonContentPadding;
    private static final PaddingValues TextButtonWithIconContentPadding;

    static {
        BaselineButtonTokens baselineButtonTokens = BaselineButtonTokens.INSTANCE;
        float fM1963getLeadingSpaceD9Ej5fM = baselineButtonTokens.m1963getLeadingSpaceD9Ej5fM();
        float fM1965getTrailingSpaceD9Ej5fM = baselineButtonTokens.m1965getTrailingSpaceD9Ej5fM();
        float fM4514constructorimpl = Dp.m4514constructorimpl(16.0f);
        ButtonSmallTokens buttonSmallTokens = ButtonSmallTokens.INSTANCE;
        float fM1985getLeadingSpaceD9Ej5fM = buttonSmallTokens.m1985getLeadingSpaceD9Ej5fM();
        SmallStartPadding = fM1985getLeadingSpaceD9Ej5fM;
        SmallEndPadding = buttonSmallTokens.m1987getTrailingSpaceD9Ej5fM();
        float fM4514constructorimpl2 = Dp.m4514constructorimpl(8.0f);
        ButtonVerticalPadding = fM4514constructorimpl2;
        PaddingValues paddingValuesM461PaddingValuesa9UjIt4 = PaddingKt.m461PaddingValuesa9UjIt4(fM1963getLeadingSpaceD9Ej5fM, fM4514constructorimpl2, fM1965getTrailingSpaceD9Ej5fM, fM4514constructorimpl2);
        ContentPadding = paddingValuesM461PaddingValuesa9UjIt4;
        ButtonWithIconContentPadding = PaddingKt.m461PaddingValuesa9UjIt4(fM4514constructorimpl, fM4514constructorimpl2, fM1965getTrailingSpaceD9Ej5fM, fM4514constructorimpl2);
        float fM4514constructorimpl3 = Dp.m4514constructorimpl(12.0f);
        TextButtonContentPadding = PaddingKt.m461PaddingValuesa9UjIt4(fM4514constructorimpl3, paddingValuesM461PaddingValuesa9UjIt4.mo431calculateTopPaddingD9Ej5fM(), fM4514constructorimpl3, paddingValuesM461PaddingValuesa9UjIt4.mo428calculateBottomPaddingD9Ej5fM());
        TextButtonWithIconContentPadding = PaddingKt.m461PaddingValuesa9UjIt4(fM4514constructorimpl3, paddingValuesM461PaddingValuesa9UjIt4.mo431calculateTopPaddingD9Ej5fM(), Dp.m4514constructorimpl(16.0f), paddingValuesM461PaddingValuesa9UjIt4.mo428calculateBottomPaddingD9Ej5fM());
        MinWidth = Dp.m4514constructorimpl(58.0f);
        MinHeight = ((Boolean) PrecisionPointer.getShouldUsePrecisionPointerComponentSizing().getValue()).booleanValue() ? Dp.m4514constructorimpl(36.0f) : buttonSmallTokens.m1982getContainerHeightD9Ej5fM();
        ButtonXSmallTokens buttonXSmallTokens = ButtonXSmallTokens.INSTANCE;
        ExtraSmallContainerHeight = buttonXSmallTokens.m1994getContainerHeightD9Ej5fM();
        MediumContainerHeight = ((Boolean) PrecisionPointer.getShouldUsePrecisionPointerComponentSizing().getValue()).booleanValue() ? Dp.m4514constructorimpl(46.0f) : ButtonMediumTokens.INSTANCE.m1976getContainerHeightD9Ej5fM();
        LargeContainerHeight = ((Boolean) PrecisionPointer.getShouldUsePrecisionPointerComponentSizing().getValue()).booleanValue() ? Dp.m4514constructorimpl(54.0f) : ButtonLargeTokens.INSTANCE.m1970getContainerHeightD9Ej5fM();
        ButtonXLargeTokens buttonXLargeTokens = ButtonXLargeTokens.INSTANCE;
        ExtraLargeContainerHeight = buttonXLargeTokens.m1988getContainerHeightD9Ej5fM();
        IconSize = Dp.m4514constructorimpl(18.0f);
        ExtraSmallIconSize = buttonXSmallTokens.m1996getIconSizeD9Ej5fM();
        SmallIconSize = buttonSmallTokens.m1984getIconSizeD9Ej5fM();
        ButtonMediumTokens buttonMediumTokens = ButtonMediumTokens.INSTANCE;
        MediumIconSize = buttonMediumTokens.m1978getIconSizeD9Ej5fM();
        LargeIconSize = ((Boolean) PrecisionPointer.getShouldUsePrecisionPointerComponentSizing().getValue()).booleanValue() ? Dp.m4514constructorimpl(24.0f) : ButtonLargeTokens.INSTANCE.m1972getIconSizeD9Ej5fM();
        ExtraLargeIconSize = buttonXLargeTokens.m1990getIconSizeD9Ej5fM();
        IconSpacing = buttonSmallTokens.m1983getIconLabelSpaceD9Ej5fM();
        ExtraSmallIconSpacing = Dp.m4514constructorimpl(4.0f);
        MediumIconSpacing = buttonMediumTokens.m1977getIconLabelSpaceD9Ej5fM();
        LargeIconSpacing = ((Boolean) PrecisionPointer.getShouldUsePrecisionPointerComponentSizing().getValue()).booleanValue() ? Dp.m4514constructorimpl(8.0f) : ButtonLargeTokens.INSTANCE.m1971getIconLabelSpaceD9Ej5fM();
        ExtraLargeIconSpacing = buttonXLargeTokens.m1989getIconLabelSpaceD9Ej5fM();
        SmallVerticalPadding = ((Boolean) PrecisionPointer.getShouldUsePrecisionPointerComponentSizing().getValue()).booleanValue() ? Dp.m4514constructorimpl(8.0f) : Dp.m4514constructorimpl(10.0f);
        if (((Boolean) PrecisionPointer.getShouldUsePrecisionPointerComponentSizing().getValue()).booleanValue()) {
            fM1985getLeadingSpaceD9Ej5fM = Dp.m4514constructorimpl(12.0f);
        }
        IconSmallHorizontalPadding = fM1985getLeadingSpaceD9Ej5fM;
        MediumLeadingPadding = buttonMediumTokens.m1979getLeadingSpaceD9Ej5fM();
        MediumTrailingPadding = buttonMediumTokens.m1981getTrailingSpaceD9Ej5fM();
        MediumVerticalPadding = ((Boolean) PrecisionPointer.getShouldUsePrecisionPointerComponentSizing().getValue()).booleanValue() ? Dp.m4514constructorimpl(12.0f) : Dp.m4514constructorimpl(16.0f);
        IconMediumLeadingPadding = ((Boolean) PrecisionPointer.getShouldUsePrecisionPointerComponentSizing().getValue()).booleanValue() ? Dp.m4514constructorimpl(20.0f) : buttonMediumTokens.m1979getLeadingSpaceD9Ej5fM();
        IconMediumTrailingPadding = ((Boolean) PrecisionPointer.getShouldUsePrecisionPointerComponentSizing().getValue()).booleanValue() ? Dp.m4514constructorimpl(20.0f) : buttonMediumTokens.m1981getTrailingSpaceD9Ej5fM();
        LargeVerticalPadding = ((Boolean) PrecisionPointer.getShouldUsePrecisionPointerComponentSizing().getValue()).booleanValue() ? Dp.m4514constructorimpl(14.0f) : Dp.m4514constructorimpl(32.0f);
        LargeLeadingPadding = ((Boolean) PrecisionPointer.getShouldUsePrecisionPointerComponentSizing().getValue()).booleanValue() ? Dp.m4514constructorimpl(32.0f) : ButtonLargeTokens.INSTANCE.m1973getLeadingSpaceD9Ej5fM();
        LargeTrailingPadding = ((Boolean) PrecisionPointer.getShouldUsePrecisionPointerComponentSizing().getValue()).booleanValue() ? Dp.m4514constructorimpl(32.0f) : ButtonLargeTokens.INSTANCE.m1975getTrailingSpaceD9Ej5fM();
        IconLargeLeadingPadding = ((Boolean) PrecisionPointer.getShouldUsePrecisionPointerComponentSizing().getValue()).booleanValue() ? Dp.m4514constructorimpl(28.0f) : ButtonLargeTokens.INSTANCE.m1973getLeadingSpaceD9Ej5fM();
        IconLargeTrailingPadding = ((Boolean) PrecisionPointer.getShouldUsePrecisionPointerComponentSizing().getValue()).booleanValue() ? Dp.m4514constructorimpl(28.0f) : ButtonLargeTokens.INSTANCE.m1975getTrailingSpaceD9Ej5fM();
    }

    /* renamed from: getExtraLargeContainerHeight-D9Ej5fM$annotations, reason: not valid java name */
    public static /* synthetic */ void m1079getExtraLargeContainerHeightD9Ej5fM$annotations() {
    }

    public static /* synthetic */ void getExtraLargeContentPadding$annotations() {
    }

    /* renamed from: getExtraLargeIconSize-D9Ej5fM$annotations, reason: not valid java name */
    public static /* synthetic */ void m1080getExtraLargeIconSizeD9Ej5fM$annotations() {
    }

    /* renamed from: getExtraLargeIconSpacing-D9Ej5fM$annotations, reason: not valid java name */
    public static /* synthetic */ void m1081getExtraLargeIconSpacingD9Ej5fM$annotations() {
    }

    /* renamed from: getExtraSmallContainerHeight-D9Ej5fM$annotations, reason: not valid java name */
    public static /* synthetic */ void m1082getExtraSmallContainerHeightD9Ej5fM$annotations() {
    }

    public static /* synthetic */ void getExtraSmallContentPadding$annotations() {
    }

    /* renamed from: getExtraSmallIconSize-D9Ej5fM$annotations, reason: not valid java name */
    public static /* synthetic */ void m1083getExtraSmallIconSizeD9Ej5fM$annotations() {
    }

    /* renamed from: getExtraSmallIconSpacing-D9Ej5fM$annotations, reason: not valid java name */
    public static /* synthetic */ void m1084getExtraSmallIconSpacingD9Ej5fM$annotations() {
    }

    /* renamed from: getLargeContainerHeight-D9Ej5fM$annotations, reason: not valid java name */
    public static /* synthetic */ void m1085getLargeContainerHeightD9Ej5fM$annotations() {
    }

    public static /* synthetic */ void getLargeContentPadding$annotations() {
    }

    /* renamed from: getLargeIconSize-D9Ej5fM$annotations, reason: not valid java name */
    public static /* synthetic */ void m1086getLargeIconSizeD9Ej5fM$annotations() {
    }

    /* renamed from: getLargeIconSpacing-D9Ej5fM$annotations, reason: not valid java name */
    public static /* synthetic */ void m1087getLargeIconSpacingD9Ej5fM$annotations() {
    }

    /* renamed from: getMediumContainerHeight-D9Ej5fM$annotations, reason: not valid java name */
    public static /* synthetic */ void m1088getMediumContainerHeightD9Ej5fM$annotations() {
    }

    public static /* synthetic */ void getMediumContentPadding$annotations() {
    }

    /* renamed from: getMediumIconSize-D9Ej5fM$annotations, reason: not valid java name */
    public static /* synthetic */ void m1089getMediumIconSizeD9Ej5fM$annotations() {
    }

    /* renamed from: getMediumIconSpacing-D9Ej5fM$annotations, reason: not valid java name */
    public static /* synthetic */ void m1090getMediumIconSpacingD9Ej5fM$annotations() {
    }

    @Deprecated
    public static /* synthetic */ void getSmallButtonContentPadding$annotations() {
    }

    public static /* synthetic */ void getSmallContentPadding$annotations() {
    }

    /* renamed from: getSmallIconSize-D9Ej5fM$annotations, reason: not valid java name */
    public static /* synthetic */ void m1091getSmallIconSizeD9Ej5fM$annotations() {
    }

    public final ButtonColors buttonColors(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1449248637, i, -1, "androidx.compose.material3.ButtonDefaults.buttonColors (Button.kt:1249)");
        }
        ButtonColors defaultButtonColors$material3 = getDefaultButtonColors$material3(MaterialTheme.INSTANCE.getColorScheme(composer, 6));
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return defaultButtonColors$material3;
    }

    /* renamed from: buttonColors-ro_MJ88, reason: not valid java name */
    public final ButtonColors m1092buttonColorsro_MJ88(long j, long j2, long j3, long j4, Composer composer, int i, int i2) {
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
            ComposerKt.traceEventStart(-339300779, i, -1, "androidx.compose.material3.ButtonDefaults.buttonColors (Button.kt:1267)");
        }
        long j5 = j2;
        long j6 = j;
        ButtonColors buttonColorsM1074copyjRlVdoo = getDefaultButtonColors$material3(MaterialTheme.INSTANCE.getColorScheme(composer, 6)).m1074copyjRlVdoo(j6, j5, j3, j4);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return buttonColorsM1074copyjRlVdoo;
    }

    /* renamed from: buttonElevation-R_JCAzs, reason: not valid java name */
    public final ButtonElevation m1093buttonElevationR_JCAzs(float f, float f2, float f3, float f4, float f5, Composer composer, int i, int i2) {
        if ((i2 & 1) != 0) {
            f = FilledButtonTokens.INSTANCE.m2187getContainerElevationD9Ej5fM();
        }
        if ((i2 & 2) != 0) {
            f2 = FilledButtonTokens.INSTANCE.m2191getPressedContainerElevationD9Ej5fM();
        }
        if ((i2 & 4) != 0) {
            f3 = FilledButtonTokens.INSTANCE.m2189getFocusedContainerElevationD9Ej5fM();
        }
        if ((i2 & 8) != 0) {
            f4 = FilledButtonTokens.INSTANCE.m2190getHoveredContainerElevationD9Ej5fM();
        }
        float f6 = f4;
        if ((i2 & 16) != 0) {
            f5 = FilledButtonTokens.INSTANCE.m2188getDisabledContainerElevationD9Ej5fM();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1827791191, i, -1, "androidx.compose.material3.ButtonDefaults.buttonElevation (Button.kt:1488)");
        }
        float f7 = f5;
        float f8 = f3;
        ButtonElevation buttonElevation = new ButtonElevation(f, f2, f8, f6, f7);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return buttonElevation;
    }

    /* renamed from: contentPaddingFor-8Feqmps, reason: not valid java name */
    public final PaddingValues m1094contentPaddingFor8Feqmps(float f, boolean z, boolean z2) {
        if (Dp.m4513compareTo0680j_4(f, MinHeight) < 0) {
            return getExtraSmallContentPadding();
        }
        if (Dp.m4513compareTo0680j_4(f, MediumContainerHeight) < 0) {
            float f2 = IconSmallHorizontalPadding;
            float f3 = z ? f2 : SmallStartPadding;
            if (!z2) {
                f2 = SmallEndPadding;
            }
            float f4 = SmallVerticalPadding;
            return PaddingKt.m461PaddingValuesa9UjIt4(f3, f4, f2, f4);
        }
        if (Dp.m4513compareTo0680j_4(f, LargeContainerHeight) < 0) {
            float f5 = z ? IconMediumLeadingPadding : MediumLeadingPadding;
            float f6 = z2 ? IconMediumTrailingPadding : MediumTrailingPadding;
            float f7 = MediumVerticalPadding;
            return PaddingKt.m461PaddingValuesa9UjIt4(f5, f7, f6, f7);
        }
        if (Dp.m4513compareTo0680j_4(f, ExtraLargeContainerHeight) >= 0) {
            return getExtraLargeContentPadding();
        }
        float f8 = z ? IconLargeLeadingPadding : LargeLeadingPadding;
        float f9 = z2 ? IconLargeTrailingPadding : LargeTrailingPadding;
        float f10 = LargeVerticalPadding;
        return PaddingKt.m461PaddingValuesa9UjIt4(f8, f10, f9, f10);
    }

    public final ButtonColors elevatedButtonColors(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(2025043443, i, -1, "androidx.compose.material3.ButtonDefaults.elevatedButtonColors (Button.kt:1294)");
        }
        ButtonColors defaultElevatedButtonColors$material3 = getDefaultElevatedButtonColors$material3(MaterialTheme.INSTANCE.getColorScheme(composer, 6));
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return defaultElevatedButtonColors$material3;
    }

    /* renamed from: elevatedButtonColors-ro_MJ88, reason: not valid java name */
    public final ButtonColors m1095elevatedButtonColorsro_MJ88(long j, long j2, long j3, long j4, Composer composer, int i, int i2) {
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
            ComposerKt.traceEventStart(1507908383, i, -1, "androidx.compose.material3.ButtonDefaults.elevatedButtonColors (Button.kt:1312)");
        }
        long j5 = j2;
        long j6 = j;
        ButtonColors buttonColorsM1074copyjRlVdoo = getDefaultElevatedButtonColors$material3(MaterialTheme.INSTANCE.getColorScheme(composer, 6)).m1074copyjRlVdoo(j6, j5, j3, j4);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return buttonColorsM1074copyjRlVdoo;
    }

    /* renamed from: elevatedButtonElevation-R_JCAzs, reason: not valid java name */
    public final ButtonElevation m1096elevatedButtonElevationR_JCAzs(float f, float f2, float f3, float f4, float f5, Composer composer, int i, int i2) {
        if ((i2 & 1) != 0) {
            f = ElevatedButtonTokens.INSTANCE.m2124getContainerElevationD9Ej5fM();
        }
        if ((i2 & 2) != 0) {
            f2 = ElevatedButtonTokens.INSTANCE.m2128getPressedContainerElevationD9Ej5fM();
        }
        if ((i2 & 4) != 0) {
            f3 = ElevatedButtonTokens.INSTANCE.m2126getFocusedContainerElevationD9Ej5fM();
        }
        if ((i2 & 8) != 0) {
            f4 = ElevatedButtonTokens.INSTANCE.m2127getHoveredContainerElevationD9Ej5fM();
        }
        float f6 = f4;
        if ((i2 & 16) != 0) {
            f5 = ElevatedButtonTokens.INSTANCE.m2125getDisabledContainerElevationD9Ej5fM();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1065482445, i, -1, "androidx.compose.material3.ButtonDefaults.elevatedButtonElevation (Button.kt:1515)");
        }
        float f7 = f5;
        float f8 = f3;
        ButtonElevation buttonElevation = new ButtonElevation(f, f2, f8, f6, f7);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return buttonElevation;
    }

    public final ButtonColors filledTonalButtonColors(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(824987837, i, -1, "androidx.compose.material3.ButtonDefaults.filledTonalButtonColors (Button.kt:1340)");
        }
        ButtonColors defaultFilledTonalButtonColors$material3 = getDefaultFilledTonalButtonColors$material3(MaterialTheme.INSTANCE.getColorScheme(composer, 6));
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return defaultFilledTonalButtonColors$material3;
    }

    /* renamed from: filledTonalButtonColors-ro_MJ88, reason: not valid java name */
    public final ButtonColors m1097filledTonalButtonColorsro_MJ88(long j, long j2, long j3, long j4, Composer composer, int i, int i2) {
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
            ComposerKt.traceEventStart(1670757653, i, -1, "androidx.compose.material3.ButtonDefaults.filledTonalButtonColors (Button.kt:1359)");
        }
        long j5 = j2;
        long j6 = j;
        ButtonColors buttonColorsM1074copyjRlVdoo = getDefaultFilledTonalButtonColors$material3(MaterialTheme.INSTANCE.getColorScheme(composer, 6)).m1074copyjRlVdoo(j6, j5, j3, j4);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return buttonColorsM1074copyjRlVdoo;
    }

    /* renamed from: filledTonalButtonElevation-R_JCAzs, reason: not valid java name */
    public final ButtonElevation m1098filledTonalButtonElevationR_JCAzs(float f, float f2, float f3, float f4, float f5, Composer composer, int i, int i2) {
        if ((i2 & 1) != 0) {
            f = FilledTonalButtonTokens.INSTANCE.m2205getContainerElevationD9Ej5fM();
        }
        if ((i2 & 2) != 0) {
            f2 = FilledTonalButtonTokens.INSTANCE.m2211getPressedContainerElevationD9Ej5fM();
        }
        if ((i2 & 4) != 0) {
            f3 = FilledTonalButtonTokens.INSTANCE.m2208getFocusContainerElevationD9Ej5fM();
        }
        if ((i2 & 8) != 0) {
            f4 = FilledTonalButtonTokens.INSTANCE.m2209getHoverContainerElevationD9Ej5fM();
        }
        float f6 = f4;
        if ((i2 & 16) != 0) {
            f5 = Dp.m4514constructorimpl(0.0f);
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(5982871, i, -1, "androidx.compose.material3.ButtonDefaults.filledTonalButtonElevation (Button.kt:1545)");
        }
        float f7 = f5;
        float f8 = f3;
        ButtonElevation buttonElevation = new ButtonElevation(f, f2, f8, f6, f7);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return buttonElevation;
    }

    public final PaddingValues getButtonWithIconContentPadding() {
        return ButtonWithIconContentPadding;
    }

    public final PaddingValues getContentPadding() {
        return ContentPadding;
    }

    public final ButtonColors getDefaultButtonColors$material3(ColorScheme colorScheme) {
        ButtonColors defaultButtonColorsCached$material3 = colorScheme.getDefaultButtonColorsCached$material3();
        if (defaultButtonColorsCached$material3 != null) {
            return defaultButtonColorsCached$material3;
        }
        FilledButtonTokens filledButtonTokens = FilledButtonTokens.INSTANCE;
        long jFromToken = ColorSchemeKt.fromToken(colorScheme, filledButtonTokens.getContainerColor());
        long jFromToken2 = ColorSchemeKt.fromToken(colorScheme, filledButtonTokens.getLabelTextColor());
        long jFromToken3 = ColorSchemeKt.fromToken(colorScheme, filledButtonTokens.getDisabledContainerColor());
        long jColor = ColorKt.Color(Color.m3002getRedimpl(jFromToken3), Color.m3001getGreenimpl(jFromToken3), Color.m2999getBlueimpl(jFromToken3), filledButtonTokens.getDisabledContainerOpacity(), Color.m3000getColorSpaceimpl(jFromToken3));
        long jFromToken4 = ColorSchemeKt.fromToken(colorScheme, filledButtonTokens.getDisabledLabelTextColor());
        ButtonColors buttonColors = new ButtonColors(jFromToken, jFromToken2, jColor, ColorKt.Color(Color.m3002getRedimpl(jFromToken4), Color.m3001getGreenimpl(jFromToken4), Color.m2999getBlueimpl(jFromToken4), filledButtonTokens.getDisabledLabelTextOpacity(), Color.m3000getColorSpaceimpl(jFromToken4)));
        colorScheme.setDefaultButtonColorsCached$material3(buttonColors);
        return buttonColors;
    }

    public final ButtonShapes getDefaultButtonShapes$material3(Shapes shapes) {
        ButtonShapes defaultButtonShapesCached$material3 = shapes.getDefaultButtonShapesCached$material3();
        if (defaultButtonShapesCached$material3 != null) {
            return defaultButtonShapesCached$material3;
        }
        ButtonSmallTokens buttonSmallTokens = ButtonSmallTokens.INSTANCE;
        ButtonShapes buttonShapes = new ButtonShapes(ShapesKt.fromToken(shapes, buttonSmallTokens.getContainerShapeRound()), ShapesKt.fromToken(shapes, buttonSmallTokens.getPressedContainerShape()));
        shapes.setDefaultButtonShapesCached$material3(buttonShapes);
        return buttonShapes;
    }

    public final ButtonColors getDefaultElevatedButtonColors$material3(ColorScheme colorScheme) {
        ButtonColors defaultElevatedButtonColorsCached$material3 = colorScheme.getDefaultElevatedButtonColorsCached$material3();
        if (defaultElevatedButtonColorsCached$material3 != null) {
            return defaultElevatedButtonColorsCached$material3;
        }
        ElevatedButtonTokens elevatedButtonTokens = ElevatedButtonTokens.INSTANCE;
        long jFromToken = ColorSchemeKt.fromToken(colorScheme, elevatedButtonTokens.getContainerColor());
        long jFromToken2 = ColorSchemeKt.fromToken(colorScheme, elevatedButtonTokens.getLabelTextColor());
        long jFromToken3 = ColorSchemeKt.fromToken(colorScheme, elevatedButtonTokens.getDisabledContainerColor());
        long jColor = ColorKt.Color(Color.m3002getRedimpl(jFromToken3), Color.m3001getGreenimpl(jFromToken3), Color.m2999getBlueimpl(jFromToken3), elevatedButtonTokens.getDisabledContainerOpacity(), Color.m3000getColorSpaceimpl(jFromToken3));
        long jFromToken4 = ColorSchemeKt.fromToken(colorScheme, elevatedButtonTokens.getDisabledLabelTextColor());
        ButtonColors buttonColors = new ButtonColors(jFromToken, jFromToken2, jColor, ColorKt.Color(Color.m3002getRedimpl(jFromToken4), Color.m3001getGreenimpl(jFromToken4), Color.m2999getBlueimpl(jFromToken4), elevatedButtonTokens.getDisabledLabelTextOpacity(), Color.m3000getColorSpaceimpl(jFromToken4)));
        colorScheme.setDefaultElevatedButtonColorsCached$material3(buttonColors);
        return buttonColors;
    }

    public final ButtonColors getDefaultFilledTonalButtonColors$material3(ColorScheme colorScheme) {
        ButtonColors defaultFilledTonalButtonColorsCached$material3 = colorScheme.getDefaultFilledTonalButtonColorsCached$material3();
        if (defaultFilledTonalButtonColorsCached$material3 != null) {
            return defaultFilledTonalButtonColorsCached$material3;
        }
        FilledTonalButtonTokens filledTonalButtonTokens = FilledTonalButtonTokens.INSTANCE;
        long jFromToken = ColorSchemeKt.fromToken(colorScheme, filledTonalButtonTokens.getContainerColor());
        long jFromToken2 = ColorSchemeKt.fromToken(colorScheme, filledTonalButtonTokens.getLabelTextColor());
        long jFromToken3 = ColorSchemeKt.fromToken(colorScheme, filledTonalButtonTokens.getDisabledContainerColor());
        long jColor = ColorKt.Color(Color.m3002getRedimpl(jFromToken3), Color.m3001getGreenimpl(jFromToken3), Color.m2999getBlueimpl(jFromToken3), 0.12f, Color.m3000getColorSpaceimpl(jFromToken3));
        long jFromToken4 = ColorSchemeKt.fromToken(colorScheme, filledTonalButtonTokens.getDisabledLabelTextColor());
        ButtonColors buttonColors = new ButtonColors(jFromToken, jFromToken2, jColor, ColorKt.Color(Color.m3002getRedimpl(jFromToken4), Color.m3001getGreenimpl(jFromToken4), Color.m2999getBlueimpl(jFromToken4), 0.38f, Color.m3000getColorSpaceimpl(jFromToken4)));
        colorScheme.setDefaultFilledTonalButtonColorsCached$material3(buttonColors);
        return buttonColors;
    }

    public final ButtonColors getDefaultOutlinedButtonColors$material3(ColorScheme colorScheme) {
        ButtonColors defaultOutlinedButtonColorsCached$material3 = colorScheme.getDefaultOutlinedButtonColorsCached$material3();
        if (defaultOutlinedButtonColorsCached$material3 != null) {
            return defaultOutlinedButtonColorsCached$material3;
        }
        Color.Companion companion = Color.Companion;
        long jM3027getTransparent0d7_KjU = companion.m3027getTransparent0d7_KjU();
        OutlinedButtonTokens outlinedButtonTokens = OutlinedButtonTokens.INSTANCE;
        long jFromToken = ColorSchemeKt.fromToken(colorScheme, outlinedButtonTokens.getLabelTextColor());
        long jM3027getTransparent0d7_KjU2 = companion.m3027getTransparent0d7_KjU();
        long jFromToken2 = ColorSchemeKt.fromToken(colorScheme, outlinedButtonTokens.getDisabledLabelTextColor());
        ButtonColors buttonColors = new ButtonColors(jM3027getTransparent0d7_KjU, jFromToken, jM3027getTransparent0d7_KjU2, ColorKt.Color(Color.m3002getRedimpl(jFromToken2), Color.m3001getGreenimpl(jFromToken2), Color.m2999getBlueimpl(jFromToken2), outlinedButtonTokens.getDisabledLabelTextOpacity(), Color.m3000getColorSpaceimpl(jFromToken2)));
        colorScheme.setDefaultOutlinedButtonColorsCached$material3(buttonColors);
        return buttonColors;
    }

    public final ButtonColors getDefaultTextButtonColors$material3(ColorScheme colorScheme) {
        ButtonColors defaultTextButtonColorsCached$material3 = colorScheme.getDefaultTextButtonColorsCached$material3();
        if (defaultTextButtonColorsCached$material3 != null) {
            return defaultTextButtonColorsCached$material3;
        }
        Color.Companion companion = Color.Companion;
        long jM3027getTransparent0d7_KjU = companion.m3027getTransparent0d7_KjU();
        long jFromToken = ColorSchemeKt.fromToken(colorScheme, ColorSchemeKeyTokens.Primary);
        long jM3027getTransparent0d7_KjU2 = companion.m3027getTransparent0d7_KjU();
        TextButtonTokens textButtonTokens = TextButtonTokens.INSTANCE;
        long jFromToken2 = ColorSchemeKt.fromToken(colorScheme, textButtonTokens.getDisabledLabelColor());
        ButtonColors buttonColors = new ButtonColors(jM3027getTransparent0d7_KjU, jFromToken, jM3027getTransparent0d7_KjU2, ColorKt.Color(Color.m3002getRedimpl(jFromToken2), Color.m3001getGreenimpl(jFromToken2), Color.m2999getBlueimpl(jFromToken2), textButtonTokens.getDisabledLabelOpacity(), Color.m3000getColorSpaceimpl(jFromToken2)));
        colorScheme.setDefaultTextButtonColorsCached$material3(buttonColors);
        return buttonColors;
    }

    public final Shape getElevatedShape(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(2143958791, i, -1, "androidx.compose.material3.ButtonDefaults.<get-elevatedShape> (Button.kt:1200)");
        }
        Shape value = ShapesKt.getValue(ButtonSmallTokens.INSTANCE.getContainerShapeRound(), composer, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return value;
    }

    /* renamed from: getExtraLargeContainerHeight-D9Ej5fM, reason: not valid java name */
    public final float m1099getExtraLargeContainerHeightD9Ej5fM() {
        return ExtraLargeContainerHeight;
    }

    public final PaddingValues getExtraLargeContentPadding() {
        ButtonXLargeTokens buttonXLargeTokens = ButtonXLargeTokens.INSTANCE;
        return PaddingKt.m461PaddingValuesa9UjIt4(buttonXLargeTokens.m1991getLeadingSpaceD9Ej5fM(), Dp.m4514constructorimpl(48.0f), buttonXLargeTokens.m1993getTrailingSpaceD9Ej5fM(), Dp.m4514constructorimpl(48.0f));
    }

    /* renamed from: getExtraLargeIconSize-D9Ej5fM, reason: not valid java name */
    public final float m1100getExtraLargeIconSizeD9Ej5fM() {
        return ExtraLargeIconSize;
    }

    /* renamed from: getExtraLargeIconSpacing-D9Ej5fM, reason: not valid java name */
    public final float m1101getExtraLargeIconSpacingD9Ej5fM() {
        return ExtraLargeIconSpacing;
    }

    public final Shape getExtraLargePressedShape(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-339609659, i, -1, "androidx.compose.material3.ButtonDefaults.<get-extraLargePressedShape> (Button.kt:1192)");
        }
        Shape value = ShapesKt.getValue(ButtonXLargeTokens.INSTANCE.getPressedContainerShape(), composer, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return value;
    }

    /* renamed from: getExtraSmallContainerHeight-D9Ej5fM, reason: not valid java name */
    public final float m1102getExtraSmallContainerHeightD9Ej5fM() {
        return ExtraSmallContainerHeight;
    }

    public final PaddingValues getExtraSmallContentPadding() {
        return PaddingKt.m461PaddingValuesa9UjIt4(Dp.m4514constructorimpl(12.0f), Dp.m4514constructorimpl(6.0f), Dp.m4514constructorimpl(12.0f), Dp.m4514constructorimpl(6.0f));
    }

    /* renamed from: getExtraSmallIconSize-D9Ej5fM, reason: not valid java name */
    public final float m1103getExtraSmallIconSizeD9Ej5fM() {
        return ExtraSmallIconSize;
    }

    /* renamed from: getExtraSmallIconSpacing-D9Ej5fM, reason: not valid java name */
    public final float m1104getExtraSmallIconSpacingD9Ej5fM() {
        return ExtraSmallIconSpacing;
    }

    public final Shape getExtraSmallPressedShape(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1220334917, i, -1, "androidx.compose.material3.ButtonDefaults.<get-extraSmallPressedShape> (Button.kt:1177)");
        }
        Shape value = ShapesKt.getValue(ButtonXSmallTokens.INSTANCE.getPressedContainerShape(), composer, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return value;
    }

    public final Shape getFilledTonalShape(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-886584987, i, -1, "androidx.compose.material3.ButtonDefaults.<get-filledTonalShape> (Button.kt:1204)");
        }
        Shape value = ShapesKt.getValue(ButtonSmallTokens.INSTANCE.getContainerShapeRound(), composer, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return value;
    }

    /* renamed from: getIconSize-D9Ej5fM, reason: not valid java name */
    public final float m1105getIconSizeD9Ej5fM() {
        return IconSize;
    }

    /* renamed from: getIconSpacing-D9Ej5fM, reason: not valid java name */
    public final float m1106getIconSpacingD9Ej5fM() {
        return IconSpacing;
    }

    /* renamed from: getLargeContainerHeight-D9Ej5fM, reason: not valid java name */
    public final float m1107getLargeContainerHeightD9Ej5fM() {
        return LargeContainerHeight;
    }

    public final PaddingValues getLargeContentPadding() {
        float f = LargeVerticalPadding;
        return PaddingKt.m461PaddingValuesa9UjIt4(LargeLeadingPadding, f, LargeTrailingPadding, f);
    }

    /* renamed from: getLargeIconSize-D9Ej5fM, reason: not valid java name */
    public final float m1108getLargeIconSizeD9Ej5fM() {
        return LargeIconSize;
    }

    /* renamed from: getLargeIconSpacing-D9Ej5fM, reason: not valid java name */
    public final float m1109getLargeIconSpacingD9Ej5fM() {
        return LargeIconSpacing;
    }

    public final Shape getLargePressedShape(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1613862463, i, -1, "androidx.compose.material3.ButtonDefaults.<get-largePressedShape> (Button.kt:1187)");
        }
        Shape value = ShapesKt.getValue(ButtonLargeTokens.INSTANCE.getPressedContainerShape(), composer, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return value;
    }

    /* renamed from: getMediumContainerHeight-D9Ej5fM, reason: not valid java name */
    public final float m1110getMediumContainerHeightD9Ej5fM() {
        return MediumContainerHeight;
    }

    public final PaddingValues getMediumContentPadding() {
        float f = MediumVerticalPadding;
        return PaddingKt.m461PaddingValuesa9UjIt4(MediumLeadingPadding, f, MediumTrailingPadding, f);
    }

    /* renamed from: getMediumIconSize-D9Ej5fM, reason: not valid java name */
    public final float m1111getMediumIconSizeD9Ej5fM() {
        return MediumIconSize;
    }

    /* renamed from: getMediumIconSpacing-D9Ej5fM, reason: not valid java name */
    public final float m1112getMediumIconSpacingD9Ej5fM() {
        return MediumIconSpacing;
    }

    public final Shape getMediumPressedShape(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(955096581, i, -1, "androidx.compose.material3.ButtonDefaults.<get-mediumPressedShape> (Button.kt:1182)");
        }
        Shape value = ShapesKt.getValue(ButtonMediumTokens.INSTANCE.getPressedContainerShape(), composer, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return value;
    }

    /* renamed from: getMinHeight-D9Ej5fM, reason: not valid java name */
    public final float m1113getMinHeightD9Ej5fM() {
        return MinHeight;
    }

    /* renamed from: getMinWidth-D9Ej5fM, reason: not valid java name */
    public final float m1114getMinWidthD9Ej5fM() {
        return MinWidth;
    }

    @Deprecated
    public final BorderStroke getOutlinedButtonBorder(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-563957672, i, -1, "androidx.compose.material3.ButtonDefaults.<get-outlinedButtonBorder> (Button.kt:1563)");
        }
        BorderStroke borderStrokeM156BorderStrokecXLIe8U = BorderStrokeKt.m156BorderStrokecXLIe8U(ButtonSmallTokens.INSTANCE.m1986getOutlinedOutlineWidthD9Ej5fM(), ColorSchemeKt.getValue(OutlinedButtonTokens.INSTANCE.getOutlineColor(), composer, 6));
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return borderStrokeM156BorderStrokecXLIe8U;
    }

    public final Shape getOutlinedShape(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-2045213065, i, -1, "androidx.compose.material3.ButtonDefaults.<get-outlinedShape> (Button.kt:1208)");
        }
        Shape value = ShapesKt.getValue(ButtonSmallTokens.INSTANCE.getContainerShapeRound(), composer, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return value;
    }

    public final Shape getPressedShape(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1599095131, i, -1, "androidx.compose.material3.ButtonDefaults.<get-pressedShape> (Button.kt:1172)");
        }
        Shape value = ShapesKt.getValue(ButtonSmallTokens.INSTANCE.getPressedContainerShape(), composer, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return value;
    }

    public final Shape getShape(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1234923021, i, -1, "androidx.compose.material3.ButtonDefaults.<get-shape> (Button.kt:1196)");
        }
        Shape value = ShapesKt.getValue(ButtonSmallTokens.INSTANCE.getContainerShapeRound(), composer, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return value;
    }

    public final /* synthetic */ PaddingValues getSmallButtonContentPadding() {
        float f = ButtonVerticalPadding;
        return PaddingKt.m461PaddingValuesa9UjIt4(SmallStartPadding, f, SmallEndPadding, f);
    }

    public final PaddingValues getSmallContentPadding() {
        float f = SmallVerticalPadding;
        return PaddingKt.m461PaddingValuesa9UjIt4(SmallStartPadding, f, SmallEndPadding, f);
    }

    /* renamed from: getSmallIconSize-D9Ej5fM, reason: not valid java name */
    public final float m1115getSmallIconSizeD9Ej5fM() {
        return SmallIconSize;
    }

    public final Shape getSquareShape(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-61545427, i, -1, "androidx.compose.material3.ButtonDefaults.<get-squareShape> (Button.kt:1167)");
        }
        Shape value = ShapesKt.getValue(ButtonSmallTokens.INSTANCE.getContainerShapeSquare(), composer, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return value;
    }

    public final PaddingValues getTextButtonContentPadding() {
        return TextButtonContentPadding;
    }

    public final PaddingValues getTextButtonWithIconContentPadding() {
        return TextButtonWithIconContentPadding;
    }

    public final Shape getTextShape(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-349121587, i, -1, "androidx.compose.material3.ButtonDefaults.<get-textShape> (Button.kt:1212)");
        }
        Shape value = ShapesKt.getValue(ButtonSmallTokens.INSTANCE.getContainerShapeRound(), composer, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return value;
    }

    public final BorderStroke outlinedButtonBorder(boolean z, Composer composer, int i, int i2) {
        long jColor;
        if ((i2 & 1) != 0) {
            z = true;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-626854767, i, -1, "androidx.compose.material3.ButtonDefaults.outlinedButtonBorder (Button.kt:1575)");
        }
        float fM1986getOutlinedOutlineWidthD9Ej5fM = ButtonSmallTokens.INSTANCE.m1986getOutlinedOutlineWidthD9Ej5fM();
        if (z) {
            composer.startReplaceGroup(-112362814);
            jColor = ColorSchemeKt.getValue(OutlinedButtonTokens.INSTANCE.getOutlineColor(), composer, 6);
            composer.endReplaceGroup();
        } else {
            composer.startReplaceGroup(-112275208);
            OutlinedButtonTokens outlinedButtonTokens = OutlinedButtonTokens.INSTANCE;
            long value = ColorSchemeKt.getValue(outlinedButtonTokens.getOutlineColor(), composer, 6);
            jColor = ColorKt.Color(Color.m3002getRedimpl(value), Color.m3001getGreenimpl(value), Color.m2999getBlueimpl(value), outlinedButtonTokens.getDisabledContainerOpacity(), Color.m3000getColorSpaceimpl(value));
            composer.endReplaceGroup();
        }
        BorderStroke borderStrokeM156BorderStrokecXLIe8U = BorderStrokeKt.m156BorderStrokecXLIe8U(fM1986getOutlinedOutlineWidthD9Ej5fM, jColor);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return borderStrokeM156BorderStrokecXLIe8U;
    }

    public final ButtonColors outlinedButtonColors(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1344886725, i, -1, "androidx.compose.material3.ButtonDefaults.outlinedButtonColors (Button.kt:1386)");
        }
        ButtonColors defaultOutlinedButtonColors$material3 = getDefaultOutlinedButtonColors$material3(MaterialTheme.INSTANCE.getColorScheme(composer, 6));
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return defaultOutlinedButtonColors$material3;
    }

    /* renamed from: outlinedButtonColors-ro_MJ88, reason: not valid java name */
    public final ButtonColors m1116outlinedButtonColorsro_MJ88(long j, long j2, long j3, long j4, Composer composer, int i, int i2) {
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
            ComposerKt.traceEventStart(-1778526249, i, -1, "androidx.compose.material3.ButtonDefaults.outlinedButtonColors (Button.kt:1404)");
        }
        long j5 = j2;
        long j6 = j;
        ButtonColors buttonColorsM1074copyjRlVdoo = getDefaultOutlinedButtonColors$material3(MaterialTheme.INSTANCE.getColorScheme(composer, 6)).m1074copyjRlVdoo(j6, j5, j3, j4);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return buttonColorsM1074copyjRlVdoo;
    }

    public final ButtonShapes shapes(Shape shape, Shape shape2, Composer composer, int i, int i2) {
        if ((i2 & 1) != 0) {
            shape = null;
        }
        if ((i2 & 2) != 0) {
            shape2 = null;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1854268625, i, -1, "androidx.compose.material3.ButtonDefaults.shapes (Button.kt:1232)");
        }
        ButtonShapes buttonShapesCopy = getDefaultButtonShapes$material3(MaterialTheme.INSTANCE.getShapes(composer, 6)).copy(shape, shape2);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return buttonShapesCopy;
    }

    /* renamed from: shapesFor-8Feqmps, reason: not valid java name */
    public final ButtonShapes m1117shapesFor8Feqmps(float f, Composer composer, int i) {
        ButtonShapes buttonShapesShapes;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1262605294, i, -1, "androidx.compose.material3.ButtonDefaults.shapesFor (Button.kt:1594)");
        }
        float f2 = ExtraSmallContainerHeight;
        float f3 = MinHeight;
        if (Dp.m4513compareTo0680j_4(f, Dp.m4514constructorimpl(Dp.m4514constructorimpl(f2 + f3) / 2.0f)) <= 0) {
            composer.startReplaceGroup(-2112044758);
            int i2 = (i >> 3) & 14;
            buttonShapesShapes = shapes(getShape(composer, i2), getExtraSmallPressedShape(composer, i2), composer, (i << 3) & 896, 0);
            composer.endReplaceGroup();
        } else {
            float f4 = MediumContainerHeight;
            if (Dp.m4513compareTo0680j_4(f, Dp.m4514constructorimpl(Dp.m4514constructorimpl(f3 + f4) / 2.0f)) <= 0) {
                composer.startReplaceGroup(-2112040810);
                buttonShapesShapes = shapes(composer, (i >> 3) & 14);
                composer.endReplaceGroup();
            } else {
                float f5 = LargeContainerHeight;
                if (Dp.m4513compareTo0680j_4(f, Dp.m4514constructorimpl(Dp.m4514constructorimpl(f4 + f5) / 2.0f)) <= 0) {
                    composer.startReplaceGroup(-2112037914);
                    int i3 = (i >> 3) & 14;
                    buttonShapesShapes = shapes(getShape(composer, i3), getMediumPressedShape(composer, i3), composer, (i << 3) & 896, 0);
                    composer.endReplaceGroup();
                } else if (Dp.m4513compareTo0680j_4(f, Dp.m4514constructorimpl(Dp.m4514constructorimpl(f5 + ExtraLargeContainerHeight) / 2.0f)) <= 0) {
                    composer.startReplaceGroup(-2112033531);
                    int i4 = (i >> 3) & 14;
                    buttonShapesShapes = shapes(getShape(composer, i4), getLargePressedShape(composer, i4), composer, (i << 3) & 896, 0);
                    composer.endReplaceGroup();
                } else {
                    composer.startReplaceGroup(-2112031094);
                    int i5 = (i >> 3) & 14;
                    buttonShapesShapes = shapes(getShape(composer, i5), getExtraLargePressedShape(composer, i5), composer, (i << 3) & 896, 0);
                    composer.endReplaceGroup();
                }
            }
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return buttonShapesShapes;
    }

    public final ButtonColors textButtonColors(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1880341584, i, -1, "androidx.compose.material3.ButtonDefaults.textButtonColors (Button.kt:1429)");
        }
        ButtonColors defaultTextButtonColors$material3 = getDefaultTextButtonColors$material3(MaterialTheme.INSTANCE.getColorScheme(composer, 6));
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return defaultTextButtonColors$material3;
    }

    /* renamed from: textButtonColors-ro_MJ88, reason: not valid java name */
    public final ButtonColors m1118textButtonColorsro_MJ88(long j, long j2, long j3, long j4, Composer composer, int i, int i2) {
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
            ComposerKt.traceEventStart(-1402274782, i, -1, "androidx.compose.material3.ButtonDefaults.textButtonColors (Button.kt:1447)");
        }
        long j5 = j2;
        long j6 = j;
        ButtonColors buttonColorsM1074copyjRlVdoo = getDefaultTextButtonColors$material3(MaterialTheme.INSTANCE.getColorScheme(composer, 6)).m1074copyjRlVdoo(j6, j5, j3, j4);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return buttonColorsM1074copyjRlVdoo;
    }

    /* renamed from: textStyleFor-8Feqmps, reason: not valid java name */
    public final TextStyle m1119textStyleFor8Feqmps(float f, Composer composer, int i) {
        TextStyle headlineLarge;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-2034166092, i, -1, "androidx.compose.material3.ButtonDefaults.textStyleFor (Button.kt:1709)");
        }
        if (Dp.m4513compareTo0680j_4(f, MediumContainerHeight) < 0) {
            composer.startReplaceGroup(-623485538);
            headlineLarge = MaterialTheme.INSTANCE.getTypography(composer, 6).getLabelLarge();
            composer.endReplaceGroup();
        } else if (Dp.m4513compareTo0680j_4(f, LargeContainerHeight) < 0) {
            composer.startReplaceGroup(-623483087);
            if (((Boolean) PrecisionPointer.getShouldUsePrecisionPointerComponentSizing().getValue()).booleanValue()) {
                composer.startReplaceGroup(2146908215);
                TextStyle titleMedium = MaterialTheme.INSTANCE.getTypography(composer, 6).getTitleMedium();
                headlineLarge = titleMedium.m4232copyp1EtxEg((16645977 & 1) != 0 ? titleMedium.spanStyle.m4189getColor0d7_KjU() : 0L, (16645977 & 2) != 0 ? titleMedium.spanStyle.m4190getFontSizeXSAIIZE() : TextUnitKt.getSp(15), (16645977 & 4) != 0 ? titleMedium.spanStyle.getFontWeight() : null, titleMedium.spanStyle.m4191getFontStyle4Lr2A7w(), titleMedium.spanStyle.m4192getFontSynthesisZQGJjVo(), (16645977 & 32) != 0 ? titleMedium.spanStyle.getFontFamily() : null, titleMedium.spanStyle.getFontFeatureSettings(), (16645977 & 128) != 0 ? titleMedium.spanStyle.m4193getLetterSpacingXSAIIZE() : 0L, titleMedium.spanStyle.m4188getBaselineShift5SSeXJ0(), titleMedium.spanStyle.getTextGeometricTransform(), titleMedium.spanStyle.getLocaleList(), titleMedium.spanStyle.m4187getBackground0d7_KjU(), titleMedium.spanStyle.getTextDecoration(), titleMedium.spanStyle.getShadow(), titleMedium.spanStyle.getDrawStyle(), (16645977 & 32768) != 0 ? titleMedium.paragraphStyle.m4161getTextAligne0LSkKk() : 0, (16645977 & OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS) != 0 ? titleMedium.paragraphStyle.m4163getTextDirections_7Xco() : 0, (16645977 & 131072) != 0 ? titleMedium.paragraphStyle.m4159getLineHeightXSAIIZE() : TextUnitKt.getSp(22), titleMedium.paragraphStyle.getTextIndent(), (16645977 & OplusAnimationController.FLAG_ROOT_LEASH_PARENT_HAS_SCALE) != 0 ? titleMedium.platformStyle : null, (16645977 & ShellContinuousTransitionController.TRANSIT_FLAG_VIEW_SEAMLESS_REMOTE) != 0 ? titleMedium.paragraphStyle.getLineHeightStyle() : null, (16645977 & 2097152) != 0 ? titleMedium.paragraphStyle.m4158getLineBreakrAG3T2k() : 0, (16645977 & 4194304) != 0 ? titleMedium.paragraphStyle.m4156getHyphensvmbZdU8() : 0, titleMedium.paragraphStyle.getTextMotion());
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(2147030882);
                headlineLarge = MaterialTheme.INSTANCE.getTypography(composer, 6).getTitleMedium();
                composer.endReplaceGroup();
            }
            composer.endReplaceGroup();
        } else if (Dp.m4513compareTo0680j_4(f, ExtraLargeContainerHeight) < 0) {
            composer.startReplaceGroup(-623472996);
            if (((Boolean) PrecisionPointer.getShouldUsePrecisionPointerComponentSizing().getValue()).booleanValue()) {
                composer.startReplaceGroup(2147220974);
                TextStyle headlineSmall = MaterialTheme.INSTANCE.getTypography(composer, 6).getHeadlineSmall();
                headlineLarge = headlineSmall.m4232copyp1EtxEg((16645977 & 1) != 0 ? headlineSmall.spanStyle.m4189getColor0d7_KjU() : 0L, (16645977 & 2) != 0 ? headlineSmall.spanStyle.m4190getFontSizeXSAIIZE() : TextUnitKt.getSp(18), (16645977 & 4) != 0 ? headlineSmall.spanStyle.getFontWeight() : null, headlineSmall.spanStyle.m4191getFontStyle4Lr2A7w(), headlineSmall.spanStyle.m4192getFontSynthesisZQGJjVo(), (16645977 & 32) != 0 ? headlineSmall.spanStyle.getFontFamily() : null, headlineSmall.spanStyle.getFontFeatureSettings(), (16645977 & 128) != 0 ? headlineSmall.spanStyle.m4193getLetterSpacingXSAIIZE() : 0L, headlineSmall.spanStyle.m4188getBaselineShift5SSeXJ0(), headlineSmall.spanStyle.getTextGeometricTransform(), headlineSmall.spanStyle.getLocaleList(), headlineSmall.spanStyle.m4187getBackground0d7_KjU(), headlineSmall.spanStyle.getTextDecoration(), headlineSmall.spanStyle.getShadow(), headlineSmall.spanStyle.getDrawStyle(), (16645977 & 32768) != 0 ? headlineSmall.paragraphStyle.m4161getTextAligne0LSkKk() : 0, (16645977 & OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS) != 0 ? headlineSmall.paragraphStyle.m4163getTextDirections_7Xco() : 0, (16645977 & 131072) != 0 ? headlineSmall.paragraphStyle.m4159getLineHeightXSAIIZE() : TextUnitKt.getSp(26), headlineSmall.paragraphStyle.getTextIndent(), (16645977 & OplusAnimationController.FLAG_ROOT_LEASH_PARENT_HAS_SCALE) != 0 ? headlineSmall.platformStyle : null, (16645977 & ShellContinuousTransitionController.TRANSIT_FLAG_VIEW_SEAMLESS_REMOTE) != 0 ? headlineSmall.paragraphStyle.getLineHeightStyle() : null, (16645977 & 2097152) != 0 ? headlineSmall.paragraphStyle.m4158getLineBreakrAG3T2k() : 0, (16645977 & 4194304) != 0 ? headlineSmall.paragraphStyle.m4156getHyphensvmbZdU8() : 0, headlineSmall.paragraphStyle.getTextMotion());
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(2147413856);
                headlineLarge = MaterialTheme.INSTANCE.getTypography(composer, 6).getHeadlineSmall();
                composer.endReplaceGroup();
            }
            composer.endReplaceGroup();
        } else {
            composer.startReplaceGroup(-623461343);
            headlineLarge = MaterialTheme.INSTANCE.getTypography(composer, 6).getHeadlineLarge();
            composer.endReplaceGroup();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return headlineLarge;
    }

    public final ButtonShapes shapes(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1554265461, i, -1, "androidx.compose.material3.ButtonDefaults.shapes (Button.kt:1220)");
        }
        ButtonShapes defaultButtonShapes$material3 = getDefaultButtonShapes$material3(MaterialTheme.INSTANCE.getShapes(composer, 6));
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return defaultButtonShapes$material3;
    }
}
