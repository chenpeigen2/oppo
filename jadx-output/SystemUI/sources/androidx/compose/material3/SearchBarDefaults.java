package androidx.compose.material3;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsetsKt;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.foundation.layout.WindowInsets_androidKt;
import androidx.compose.foundation.shape.CornerSizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.selection.TextSelectionColors;
import androidx.compose.foundation.text.selection.TextSelectionColorsKt;
import androidx.compose.material3.internal.SystemBarsDefaultInsets_androidKt;
import androidx.compose.material3.tokens.AppBarTokens;
import androidx.compose.material3.tokens.ColorSchemeKeyTokens;
import androidx.compose.material3.tokens.ElevationTokens;
import androidx.compose.material3.tokens.FilledTextFieldTokens;
import androidx.compose.material3.tokens.ScrimTokens;
import androidx.compose.material3.tokens.SearchBarTokens;
import androidx.compose.material3.tokens.SearchViewTokens;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.unit.Dp;
import com.android.wm.shell.transition.Transitions;
import com.heytap.accessory.constant.AFConstants;
import com.heytap.accessory.constant.FastPairConstants;
import kotlin.Deprecated;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SearchBarDefaults {
    private static final PaddingValues AppBarContentPadding;
    public static final float Elevation;
    public static final SearchBarDefaults INSTANCE = new SearchBarDefaults();
    public static final float InputFieldHeight;
    public static final float ShadowElevation;
    public static final float TonalElevation;
    public static final float dockedDropdownGapSize;

    static {
        ElevationTokens elevationTokens = ElevationTokens.INSTANCE;
        float fM2136getLevel0D9Ej5fM = elevationTokens.m2136getLevel0D9Ej5fM();
        TonalElevation = fM2136getLevel0D9Ej5fM;
        ShadowElevation = elevationTokens.m2136getLevel0D9Ej5fM();
        Elevation = fM2136getLevel0D9Ej5fM;
        InputFieldHeight = SearchBarTokens.INSTANCE.m2393getContainerHeightD9Ej5fM();
        dockedDropdownGapSize = Dp.m4514constructorimpl(2.0f);
        AppBarContentPadding = PaddingKt.m458PaddingValues0680j_4(Dp.m4514constructorimpl(0.0f));
    }

    @Deprecated
    /* renamed from: getElevation-D9Ej5fM$annotations, reason: not valid java name */
    public static /* synthetic */ void m1565getElevationD9Ej5fM$annotations() {
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:341:0x05e7  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x05ea  */
    /* JADX WARN: Removed duplicated region for block: B:345:0x05fa  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x0600  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:415:0x08b5  */
    /* JADX WARN: Removed duplicated region for block: B:418:0x08d9  */
    /* JADX WARN: Removed duplicated region for block: B:420:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0137  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void InputField(androidx.compose.foundation.text.input.TextFieldState r86, androidx.compose.material3.SearchBarState r87, kotlin.jvm.functions.Function1 r88, androidx.compose.ui.Modifier r89, boolean r90, boolean r91, androidx.compose.ui.text.TextStyle r92, kotlin.jvm.functions.Function2 r93, kotlin.jvm.functions.Function2 r94, kotlin.jvm.functions.Function2 r95, kotlin.jvm.functions.Function2 r96, kotlin.jvm.functions.Function2 r97, androidx.compose.foundation.text.input.InputTransformation r98, androidx.compose.foundation.text.input.OutputTransformation r99, androidx.compose.foundation.ScrollState r100, androidx.compose.ui.graphics.Shape r101, androidx.compose.material3.TextFieldColors r102, androidx.compose.foundation.interaction.MutableInteractionSource r103, androidx.compose.foundation.text.KeyboardOptions r104, androidx.compose.foundation.text.input.TextFieldLineLimits r105, androidx.compose.runtime.Composer r106, int r107, int r108, int r109, int r110) {
        /*
            Method dump skipped, instructions count: 2351
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.SearchBarDefaults.InputField(androidx.compose.foundation.text.input.TextFieldState, androidx.compose.material3.SearchBarState, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, boolean, boolean, androidx.compose.ui.text.TextStyle, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, androidx.compose.foundation.text.input.InputTransformation, androidx.compose.foundation.text.input.OutputTransformation, androidx.compose.foundation.ScrollState, androidx.compose.ui.graphics.Shape, androidx.compose.material3.TextFieldColors, androidx.compose.foundation.interaction.MutableInteractionSource, androidx.compose.foundation.text.KeyboardOptions, androidx.compose.foundation.text.input.TextFieldLineLimits, androidx.compose.runtime.Composer, int, int, int, int):void");
    }

    /* renamed from: appBarWithSearchColors-Hformbs, reason: not valid java name */
    public final AppBarWithSearchColors m1566appBarWithSearchColorsHformbs(SearchBarColors searchBarColors, long j, long j2, long j3, long j4, long j5, Composer composer, int i, int i2) {
        Composer composer2;
        SearchBarColors searchBarColorsM1567colorsKlgxPg;
        if ((i2 & 1) != 0) {
            composer2 = composer;
            searchBarColorsM1567colorsKlgxPg = m1567colorsKlgxPg(0L, 0L, null, composer2, (i >> 9) & 7168, 7);
        } else {
            composer2 = composer;
            searchBarColorsM1567colorsKlgxPg = searchBarColors;
        }
        long value = (i2 & 2) != 0 ? ColorSchemeKt.getValue(ColorSchemeKeyTokens.SurfaceContainerHighest, composer2, 6) : j;
        long value2 = (i2 & 4) != 0 ? ColorSchemeKt.getValue(AppBarTokens.INSTANCE.getContainerColor(), composer2, 6) : j2;
        long value3 = (i2 & 8) != 0 ? ColorSchemeKt.getValue(AppBarTokens.INSTANCE.getOnScrollContainerColor(), composer2, 6) : j3;
        long value4 = (i2 & 16) != 0 ? ColorSchemeKt.getValue(AppBarTokens.INSTANCE.getLeadingIconColor(), composer2, 6) : j4;
        long value5 = (i2 & 32) != 0 ? ColorSchemeKt.getValue(AppBarTokens.INSTANCE.getTrailingIconColor(), composer2, 6) : j5;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(362658395, i, -1, "androidx.compose.material3.SearchBarDefaults.appBarWithSearchColors (SearchBar.kt:1872)");
        }
        AppBarWithSearchColors appBarWithSearchColors = new AppBarWithSearchColors(searchBarColorsM1567colorsKlgxPg, value, value2, value3, value4, value5);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return appBarWithSearchColors;
    }

    /* renamed from: colors-Klgx-Pg, reason: not valid java name */
    public final SearchBarColors m1567colorsKlgxPg(long j, long j2, TextFieldColors textFieldColors, Composer composer, int i, int i2) {
        int i3;
        TextFieldColors textFieldColorsM1573inputFieldColorsJVEmHcM;
        long value = (i2 & 1) != 0 ? ColorSchemeKt.getValue(SearchBarTokens.INSTANCE.getContainerColor(), composer, 6) : j;
        long value2 = (i2 & 2) != 0 ? ColorSchemeKt.getValue(SearchViewTokens.INSTANCE.getDividerColor(), composer, 6) : j2;
        if ((i2 & 4) != 0) {
            i3 = i;
            textFieldColorsM1573inputFieldColorsJVEmHcM = m1573inputFieldColorsJVEmHcM(0L, 0L, 0L, 0L, null, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer, 0, 0, i & 7168, 8388607);
        } else {
            i3 = i;
            textFieldColorsM1573inputFieldColorsJVEmHcM = textFieldColors;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(701925149, i3, -1, "androidx.compose.material3.SearchBarDefaults.colors (SearchBar.kt:1816)");
        }
        SearchBarColors searchBarColors = new SearchBarColors(value, value2, textFieldColorsM1573inputFieldColorsJVEmHcM);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return searchBarColors;
    }

    public final SearchBarColors containedColors(SearchBarState searchBarState, Composer composer, int i) {
        long collapsedContainedSearchBarColor;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1238720859, i, -1, "androidx.compose.material3.SearchBarDefaults.containedColors (SearchBar.kt:1832)");
        }
        if (SearchBarKt.isExpanded(searchBarState)) {
            composer.startReplaceGroup(-373977220);
            collapsedContainedSearchBarColor = getFullScreenContainedSearchBarColor(composer, (i >> 3) & 14);
            composer.endReplaceGroup();
        } else {
            composer.startReplaceGroup(-373906819);
            collapsedContainedSearchBarColor = getCollapsedContainedSearchBarColor(composer, (i >> 3) & 14);
            composer.endReplaceGroup();
        }
        long j = collapsedContainedSearchBarColor;
        int i2 = (i >> 3) & 14;
        int i3 = (i << 6) & 7168;
        SearchBarColors searchBarColorsM1567colorsKlgxPg = m1567colorsKlgxPg(j, 0L, m1573inputFieldColorsJVEmHcM(0L, 0L, 0L, 0L, null, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, getCollapsedContainedSearchBarColor(composer, i2), getCollapsedContainedSearchBarColor(composer, i2), getCollapsedContainedSearchBarColor(composer, i2), composer, 0, 0, i3, 1048575), composer, i3, 2);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return searchBarColorsM1567colorsKlgxPg;
    }

    /* JADX WARN: Removed duplicated region for block: B:80:0x00ff  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final androidx.compose.material3.SearchBarScrollBehavior enterAlwaysSearchBarScrollBehavior(float r17, float r18, float r19, kotlin.jvm.functions.Function0 r20, androidx.compose.animation.core.AnimationSpec r21, androidx.compose.animation.core.DecayAnimationSpec r22, boolean r23, androidx.compose.runtime.Composer r24, int r25, int r26) {
        /*
            Method dump skipped, instructions count: 298
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.SearchBarDefaults.enterAlwaysSearchBarScrollBehavior(float, float, float, kotlin.jvm.functions.Function0, androidx.compose.animation.core.AnimationSpec, androidx.compose.animation.core.DecayAnimationSpec, boolean, androidx.compose.runtime.Composer, int, int):androidx.compose.material3.SearchBarScrollBehavior");
    }

    public final PaddingValues getAppBarContentPadding() {
        return AppBarContentPadding;
    }

    public final long getCollapsedContainedSearchBarColor(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(157047463, i, -1, "androidx.compose.material3.SearchBarDefaults.<get-collapsedContainedSearchBarColor> (SearchBar.kt:1680)");
        }
        long value = ColorSchemeKt.getValue(SearchBarTokens.INSTANCE.getContainerColor(), composer, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return value;
    }

    /* renamed from: getDockedDropdownGapSize-D9Ej5fM, reason: not valid java name */
    public final float m1568getDockedDropdownGapSizeD9Ej5fM() {
        return dockedDropdownGapSize;
    }

    public final long getDockedDropdownScrimColor(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1757750567, i, -1, "androidx.compose.material3.SearchBarDefaults.<get-dockedDropdownScrimColor> (SearchBar.kt:1703)");
        }
        long value = ColorSchemeKt.getValue(ScrimTokens.INSTANCE.getContainerColor(), composer, 6);
        long jColor = ColorKt.Color(Color.m3002getRedimpl(value), Color.m3001getGreenimpl(value), Color.m2999getBlueimpl(value), 0.32f, Color.m3000getColorSpaceimpl(value));
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return jColor;
    }

    public final Shape getDockedDropdownShape() {
        return RoundedCornerShapeKt.RoundedCornerShape(CornerSizeKt.m634CornerSize0680j_4(Dp.m4514constructorimpl(12.0f)));
    }

    public final Shape getDockedShape(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1447354121, i, -1, "androidx.compose.material3.SearchBarDefaults.<get-dockedShape> (SearchBar.kt:1691)");
        }
        Shape value = ShapesKt.getValue(SearchViewTokens.INSTANCE.getDockedContainerShape(), composer, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return value;
    }

    /* renamed from: getElevation-D9Ej5fM, reason: not valid java name */
    public final float m1569getElevationD9Ej5fM() {
        return Elevation;
    }

    public final long getFullScreenContainedSearchBarColor(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(152622067, i, -1, "androidx.compose.material3.SearchBarDefaults.<get-fullScreenContainedSearchBarColor> (SearchBar.kt:1687)");
        }
        long value = ColorSchemeKt.getValue(ColorSchemeKeyTokens.SurfaceContainerLow, composer, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return value;
    }

    public final Shape getFullScreenShape(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-2009956471, i, -1, "androidx.compose.material3.SearchBarDefaults.<get-fullScreenShape> (SearchBar.kt:1674)");
        }
        Shape value = ShapesKt.getValue(SearchViewTokens.INSTANCE.getFullScreenContainerShape(), composer, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return value;
    }

    public final WindowInsets getFullScreenWindowInsets(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1745169224, i, -1, "androidx.compose.material3.SearchBarDefaults.<get-fullScreenWindowInsets> (SearchBar.kt:1718)");
        }
        WindowInsets safeDrawing = WindowInsets_androidKt.getSafeDrawing(WindowInsets.Companion, composer, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return safeDrawing;
    }

    /* renamed from: getInputFieldHeight-D9Ej5fM, reason: not valid java name */
    public final float m1570getInputFieldHeightD9Ej5fM() {
        return InputFieldHeight;
    }

    public final Shape getInputFieldShape(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1770571533, i, -1, "androidx.compose.material3.SearchBarDefaults.<get-inputFieldShape> (SearchBar.kt:1670)");
        }
        Shape value = ShapesKt.getValue(SearchBarTokens.INSTANCE.getContainerShape(), composer, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return value;
    }

    /* renamed from: getShadowElevation-D9Ej5fM, reason: not valid java name */
    public final float m1571getShadowElevationD9Ej5fM() {
        return ShadowElevation;
    }

    /* renamed from: getTonalElevation-D9Ej5fM, reason: not valid java name */
    public final float m1572getTonalElevationD9Ej5fM() {
        return TonalElevation;
    }

    public final WindowInsets getWindowInsets(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1795925906, i, -1, "androidx.compose.material3.SearchBarDefaults.<get-windowInsets> (SearchBar.kt:1712)");
        }
        WindowInsets systemBarsForVisualComponents = SystemBarsDefaultInsets_androidKt.getSystemBarsForVisualComponents(WindowInsets.Companion, composer, 6);
        WindowInsetsSides.Companion companion = WindowInsetsSides.Companion;
        WindowInsets windowInsetsM529onlybOOhFvg = WindowInsetsKt.m529onlybOOhFvg(systemBarsForVisualComponents, companion.m541getTopJoeWqyM() | companion.m537getHorizontalJoeWqyM());
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return windowInsetsM529onlybOOhFvg;
    }

    /* renamed from: inputFieldColors-JVEmHcM, reason: not valid java name */
    public final TextFieldColors m1573inputFieldColorsJVEmHcM(long j, long j2, long j3, long j4, TextSelectionColors textSelectionColors, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, Composer composer, int i, int i2, int i3, int i4) {
        long jColor;
        long jColor2;
        long jColor3;
        long jColor4;
        long jColor5;
        long jColor6;
        long value = (i4 & 1) != 0 ? ColorSchemeKt.getValue(SearchBarTokens.INSTANCE.getInputTextColor(), composer, 6) : j;
        long value2 = (i4 & 2) != 0 ? ColorSchemeKt.getValue(SearchBarTokens.INSTANCE.getInputTextColor(), composer, 6) : j2;
        if ((i4 & 4) != 0) {
            FilledTextFieldTokens filledTextFieldTokens = FilledTextFieldTokens.INSTANCE;
            long value3 = ColorSchemeKt.getValue(filledTextFieldTokens.getDisabledInputColor(), composer, 6);
            jColor = ColorKt.Color(Color.m3002getRedimpl(value3), Color.m3001getGreenimpl(value3), Color.m2999getBlueimpl(value3), filledTextFieldTokens.getDisabledInputOpacity(), Color.m3000getColorSpaceimpl(value3));
        } else {
            jColor = j3;
        }
        long value4 = (i4 & 8) != 0 ? ColorSchemeKt.getValue(FilledTextFieldTokens.INSTANCE.getCaretColor(), composer, 6) : j4;
        TextSelectionColors textSelectionColors2 = (i4 & 16) != 0 ? (TextSelectionColors) composer.consume(TextSelectionColorsKt.getLocalTextSelectionColors()) : textSelectionColors;
        long value5 = (i4 & 32) != 0 ? ColorSchemeKt.getValue(SearchBarTokens.INSTANCE.getLeadingIconColor(), composer, 6) : j5;
        long value6 = (i4 & 64) != 0 ? ColorSchemeKt.getValue(SearchBarTokens.INSTANCE.getLeadingIconColor(), composer, 6) : j6;
        if ((i4 & 128) != 0) {
            FilledTextFieldTokens filledTextFieldTokens2 = FilledTextFieldTokens.INSTANCE;
            long value7 = ColorSchemeKt.getValue(filledTextFieldTokens2.getDisabledLeadingIconColor(), composer, 6);
            jColor2 = ColorKt.Color(Color.m3002getRedimpl(value7), Color.m3001getGreenimpl(value7), Color.m2999getBlueimpl(value7), filledTextFieldTokens2.getDisabledLeadingIconOpacity(), Color.m3000getColorSpaceimpl(value7));
        } else {
            jColor2 = j7;
        }
        long value8 = (i4 & 256) != 0 ? ColorSchemeKt.getValue(SearchBarTokens.INSTANCE.getTrailingIconColor(), composer, 6) : j8;
        long value9 = (i4 & 512) != 0 ? ColorSchemeKt.getValue(SearchBarTokens.INSTANCE.getTrailingIconColor(), composer, 6) : j9;
        if ((i4 & 1024) != 0) {
            FilledTextFieldTokens filledTextFieldTokens3 = FilledTextFieldTokens.INSTANCE;
            long value10 = ColorSchemeKt.getValue(filledTextFieldTokens3.getDisabledTrailingIconColor(), composer, 6);
            jColor3 = ColorKt.Color(Color.m3002getRedimpl(value10), Color.m3001getGreenimpl(value10), Color.m2999getBlueimpl(value10), filledTextFieldTokens3.getDisabledTrailingIconOpacity(), Color.m3000getColorSpaceimpl(value10));
        } else {
            jColor3 = j10;
        }
        long value11 = (i4 & 2048) != 0 ? ColorSchemeKt.getValue(SearchBarTokens.INSTANCE.getSupportingTextColor(), composer, 6) : j11;
        long value12 = (i4 & 4096) != 0 ? ColorSchemeKt.getValue(SearchBarTokens.INSTANCE.getSupportingTextColor(), composer, 6) : j12;
        if ((i4 & 8192) != 0) {
            FilledTextFieldTokens filledTextFieldTokens4 = FilledTextFieldTokens.INSTANCE;
            long value13 = ColorSchemeKt.getValue(filledTextFieldTokens4.getDisabledInputColor(), composer, 6);
            jColor4 = ColorKt.Color(Color.m3002getRedimpl(value13), Color.m3001getGreenimpl(value13), Color.m2999getBlueimpl(value13), filledTextFieldTokens4.getDisabledInputOpacity(), Color.m3000getColorSpaceimpl(value13));
        } else {
            jColor4 = j13;
        }
        long value14 = (i4 & FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR) != 0 ? ColorSchemeKt.getValue(FilledTextFieldTokens.INSTANCE.getInputPrefixColor(), composer, 6) : j14;
        long value15 = (32768 & i4) != 0 ? ColorSchemeKt.getValue(FilledTextFieldTokens.INSTANCE.getInputPrefixColor(), composer, 6) : j15;
        if ((65536 & i4) != 0) {
            FilledTextFieldTokens filledTextFieldTokens5 = FilledTextFieldTokens.INSTANCE;
            long value16 = ColorSchemeKt.getValue(filledTextFieldTokens5.getInputPrefixColor(), composer, 6);
            jColor5 = ColorKt.Color(Color.m3002getRedimpl(value16), Color.m3001getGreenimpl(value16), Color.m2999getBlueimpl(value16), filledTextFieldTokens5.getDisabledInputOpacity(), Color.m3000getColorSpaceimpl(value16));
        } else {
            jColor5 = j16;
        }
        long value17 = (131072 & i4) != 0 ? ColorSchemeKt.getValue(FilledTextFieldTokens.INSTANCE.getInputSuffixColor(), composer, 6) : j17;
        long value18 = (262144 & i4) != 0 ? ColorSchemeKt.getValue(FilledTextFieldTokens.INSTANCE.getInputSuffixColor(), composer, 6) : j18;
        if ((524288 & i4) != 0) {
            FilledTextFieldTokens filledTextFieldTokens6 = FilledTextFieldTokens.INSTANCE;
            long value19 = ColorSchemeKt.getValue(filledTextFieldTokens6.getInputSuffixColor(), composer, 6);
            jColor6 = ColorKt.Color(Color.m3002getRedimpl(value19), Color.m3001getGreenimpl(value19), Color.m2999getBlueimpl(value19), filledTextFieldTokens6.getDisabledInputOpacity(), Color.m3000getColorSpaceimpl(value19));
        } else {
            jColor6 = j19;
        }
        long jM3027getTransparent0d7_KjU = (1048576 & i4) != 0 ? Color.Companion.m3027getTransparent0d7_KjU() : j20;
        long jM3027getTransparent0d7_KjU2 = (2097152 & i4) != 0 ? Color.Companion.m3027getTransparent0d7_KjU() : j21;
        long jM3027getTransparent0d7_KjU3 = (i4 & 4194304) != 0 ? Color.Companion.m3027getTransparent0d7_KjU() : j22;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-2000124979, i, i2, "androidx.compose.material3.SearchBarDefaults.inputFieldColors (SearchBar.kt:1958)");
        }
        int i5 = i3 << 12;
        int i6 = i2 << 3;
        int i7 = i2 << 18;
        int i8 = i2 >> 24;
        TextFieldColors textFieldColorsM1718colors0hiis_0 = TextFieldDefaults.INSTANCE.m1718colors0hiis_0(value, value2, jColor, 0L, jM3027getTransparent0d7_KjU, jM3027getTransparent0d7_KjU2, jM3027getTransparent0d7_KjU3, 0L, value4, 0L, textSelectionColors2, 0L, 0L, 0L, 0L, value5, value6, jColor2, 0L, value8, value9, jColor3, 0L, 0L, 0L, 0L, 0L, value11, value12, jColor4, 0L, 0L, 0L, 0L, 0L, value14, value15, jColor5, 0L, value17, value18, jColor6, 0L, composer, (i & Transitions.TRANSIT_END_RECENTS_TRANSITION) | (i5 & 57344) | (i5 & 458752) | (i5 & 3670016) | ((i << 15) & 234881024), ((i >> 12) & 14) | (i & 458752) | (i & 3670016) | (i & 29360128) | ((i << 3) & 1879048192), ((i >> 27) & 14) | (i6 & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) | (i7 & 29360128) | (i7 & 234881024) | (i7 & 1879048192), (33488896 & i6) | ((i2 << 6) & 1879048192), (i8 & 14) | 3072 | (i8 & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT), 1204058760, 2191);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return textFieldColorsM1718colors0hiis_0;
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:345:0x074c  */
    /* JADX WARN: Removed duplicated region for block: B:348:0x076c  */
    /* JADX WARN: Removed duplicated region for block: B:350:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0138  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void InputField(androidx.compose.foundation.text.input.TextFieldState r79, kotlin.jvm.functions.Function1 r80, boolean r81, kotlin.jvm.functions.Function1 r82, androidx.compose.ui.Modifier r83, boolean r84, boolean r85, androidx.compose.ui.text.TextStyle r86, kotlin.jvm.functions.Function2 r87, kotlin.jvm.functions.Function2 r88, kotlin.jvm.functions.Function2 r89, kotlin.jvm.functions.Function2 r90, kotlin.jvm.functions.Function2 r91, androidx.compose.foundation.text.input.InputTransformation r92, androidx.compose.foundation.text.input.OutputTransformation r93, androidx.compose.foundation.ScrollState r94, androidx.compose.ui.graphics.Shape r95, androidx.compose.material3.TextFieldColors r96, androidx.compose.foundation.interaction.MutableInteractionSource r97, androidx.compose.runtime.Composer r98, int r99, int r100, int r101) {
        /*
            Method dump skipped, instructions count: 1978
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.SearchBarDefaults.InputField(androidx.compose.foundation.text.input.TextFieldState, kotlin.jvm.functions.Function1, boolean, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, boolean, boolean, androidx.compose.ui.text.TextStyle, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, androidx.compose.foundation.text.input.InputTransformation, androidx.compose.foundation.text.input.OutputTransformation, androidx.compose.foundation.ScrollState, androidx.compose.ui.graphics.Shape, androidx.compose.material3.TextFieldColors, androidx.compose.foundation.interaction.MutableInteractionSource, androidx.compose.runtime.Composer, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x04de  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x04f6  */
    /* JADX WARN: Removed duplicated region for block: B:230:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0123  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void InputField(java.lang.String r68, kotlin.jvm.functions.Function1 r69, kotlin.jvm.functions.Function1 r70, boolean r71, kotlin.jvm.functions.Function1 r72, androidx.compose.ui.Modifier r73, boolean r74, kotlin.jvm.functions.Function2 r75, kotlin.jvm.functions.Function2 r76, kotlin.jvm.functions.Function2 r77, androidx.compose.material3.TextFieldColors r78, androidx.compose.foundation.interaction.MutableInteractionSource r79, androidx.compose.runtime.Composer r80, int r81, int r82, int r83) {
        /*
            Method dump skipped, instructions count: 1326
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.SearchBarDefaults.InputField(java.lang.String, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, boolean, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, boolean, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, androidx.compose.material3.TextFieldColors, androidx.compose.foundation.interaction.MutableInteractionSource, androidx.compose.runtime.Composer, int, int, int):void");
    }
}
