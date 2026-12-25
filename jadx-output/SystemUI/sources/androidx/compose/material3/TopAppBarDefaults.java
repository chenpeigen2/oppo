package androidx.compose.material3;

import androidx.compose.animation.SplineBasedFloatDecayAnimationSpec_androidKt;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.DecayAnimationSpec;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsetsKt;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.material3.internal.SystemBarsDefaultInsets_androidKt;
import androidx.compose.material3.tokens.AppBarLargeFlexibleTokens;
import androidx.compose.material3.tokens.AppBarLargeTokens;
import androidx.compose.material3.tokens.AppBarMediumFlexibleTokens;
import androidx.compose.material3.tokens.AppBarMediumTokens;
import androidx.compose.material3.tokens.AppBarSmallTokens;
import androidx.compose.material3.tokens.AppBarTokens;
import androidx.compose.material3.tokens.MotionSchemeKeyTokens;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.unit.Dp;
import com.heytap.accessory.constant.AFConstants;
import kotlin.Deprecated;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class TopAppBarDefaults {
    public static final float LargeAppBarCollapsedHeight;
    public static final float LargeAppBarExpandedHeight;
    public static final float LargeFlexibleAppBarWithSubtitleExpandedHeight;
    public static final float LargeFlexibleAppBarWithoutSubtitleExpandedHeight;
    public static final float MediumAppBarCollapsedHeight;
    public static final float MediumAppBarExpandedHeight;
    public static final float MediumFlexibleAppBarWithSubtitleExpandedHeight;
    public static final float MediumFlexibleAppBarWithoutSubtitleExpandedHeight;
    public static final float TopAppBarExpandedHeight;
    public static final TopAppBarDefaults INSTANCE = new TopAppBarDefaults();
    private static final PaddingValues ContentPadding = PaddingKt.m458PaddingValues0680j_4(Dp.m4514constructorimpl(0.0f));

    static {
        AppBarSmallTokens appBarSmallTokens = AppBarSmallTokens.INSTANCE;
        TopAppBarExpandedHeight = appBarSmallTokens.m1948getContainerHeightD9Ej5fM();
        MediumAppBarCollapsedHeight = appBarSmallTokens.m1948getContainerHeightD9Ej5fM();
        MediumAppBarExpandedHeight = AppBarMediumTokens.INSTANCE.m1947getContainerHeightD9Ej5fM();
        AppBarMediumFlexibleTokens appBarMediumFlexibleTokens = AppBarMediumFlexibleTokens.INSTANCE;
        MediumFlexibleAppBarWithoutSubtitleExpandedHeight = appBarMediumFlexibleTokens.m1945getContainerHeightD9Ej5fM();
        MediumFlexibleAppBarWithSubtitleExpandedHeight = appBarMediumFlexibleTokens.m1946getLargeContainerHeightD9Ej5fM();
        LargeAppBarCollapsedHeight = appBarSmallTokens.m1948getContainerHeightD9Ej5fM();
        LargeAppBarExpandedHeight = AppBarLargeTokens.INSTANCE.m1944getContainerHeightD9Ej5fM();
        AppBarLargeFlexibleTokens appBarLargeFlexibleTokens = AppBarLargeFlexibleTokens.INSTANCE;
        LargeFlexibleAppBarWithoutSubtitleExpandedHeight = appBarLargeFlexibleTokens.m1942getContainerHeightD9Ej5fM();
        LargeFlexibleAppBarWithSubtitleExpandedHeight = appBarLargeFlexibleTokens.m1943getLargeContainerHeightD9Ej5fM();
    }

    @Deprecated
    public final TopAppBarColors centerAlignedTopAppBarColors(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(513940029, i, -1, "androidx.compose.material3.TopAppBarDefaults.centerAlignedTopAppBarColors (AppBar.kt:1504)");
        }
        TopAppBarColors defaultTopAppBarColors$material3 = getDefaultTopAppBarColors$material3(MaterialTheme.INSTANCE.getColorScheme(composer, 6));
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return defaultTopAppBarColors$material3;
    }

    @Deprecated
    /* renamed from: centerAlignedTopAppBarColors-zjMxDiM, reason: not valid java name */
    public final TopAppBarColors m1873centerAlignedTopAppBarColorszjMxDiM(long j, long j2, long j3, long j4, long j5, Composer composer, int i, int i2) {
        long jM3028getUnspecified0d7_KjU = (i2 & 1) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j;
        long jM3028getUnspecified0d7_KjU2 = (i2 & 2) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j2;
        long jM3028getUnspecified0d7_KjU3 = (i2 & 4) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j3;
        long jM3028getUnspecified0d7_KjU4 = (i2 & 8) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j4;
        long jM3028getUnspecified0d7_KjU5 = (i2 & 16) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j5;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1896017784, i, -1, "androidx.compose.material3.TopAppBarDefaults.centerAlignedTopAppBarColors (AppBar.kt:1534)");
        }
        TopAppBarColors defaultTopAppBarColors$material3 = getDefaultTopAppBarColors$material3(MaterialTheme.INSTANCE.getColorScheme(composer, 6));
        TopAppBarColors topAppBarColorsM1866copytNS2XkQ = defaultTopAppBarColors$material3.m1866copytNS2XkQ(jM3028getUnspecified0d7_KjU, jM3028getUnspecified0d7_KjU2, jM3028getUnspecified0d7_KjU3, jM3028getUnspecified0d7_KjU4, jM3028getUnspecified0d7_KjU5, defaultTopAppBarColors$material3.subtitleContentColor);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return topAppBarColorsM1866copytNS2XkQ;
    }

    @Deprecated
    public final TopAppBarScrollBehavior enterAlwaysScrollBehavior(TopAppBarState topAppBarState, Function0 function0, AnimationSpec animationSpec, DecayAnimationSpec decayAnimationSpec, boolean z, Composer composer, int i, int i2) {
        Composer composer2;
        if ((i2 & 1) != 0) {
            composer2 = composer;
            topAppBarState = AppBarKt.rememberTopAppBarState(0.0f, 0.0f, 0.0f, composer2, 0, 7);
        } else {
            composer2 = composer;
        }
        if ((i2 & 2) != 0) {
            Object objRememberedValue = composer2.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = new TopAppBarDefaults$$ExternalSyntheticLambda0();
                composer2.updateRememberedValue(objRememberedValue);
            }
            function0 = (Function0) objRememberedValue;
        }
        Function0 function02 = function0;
        if ((i2 & 4) != 0) {
            animationSpec = MotionSchemeKt.value(MotionSchemeKeyTokens.DefaultEffects, composer2, 6);
        }
        if ((i2 & 8) != 0) {
            decayAnimationSpec = SplineBasedFloatDecayAnimationSpec_androidKt.rememberSplineBasedDecay(composer2, 0);
        }
        if ((i2 & 16) != 0) {
            z = false;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(53729710, i, -1, "androidx.compose.material3.TopAppBarDefaults.enterAlwaysScrollBehavior (AppBar.kt:1850)");
        }
        boolean zChanged = ((((i & 14) ^ 6) > 4 && composer2.changed(topAppBarState)) || (i & 6) == 4) | ((((i & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) ^ 48) > 32 && composer2.changed(function02)) || (i & 48) == 32) | composer2.changed(animationSpec) | composer2.changed(decayAnimationSpec) | ((((57344 & i) ^ 24576) > 16384 && composer2.changed(z)) || (i & 24576) == 16384);
        Object objRememberedValue2 = composer2.rememberedValue();
        if (zChanged || objRememberedValue2 == Composer.Companion.getEmpty()) {
            objRememberedValue2 = new LegacyEnterAlwaysScrollBehavior(topAppBarState, animationSpec, decayAnimationSpec, function02, z);
            composer2.updateRememberedValue(objRememberedValue2);
        }
        LegacyEnterAlwaysScrollBehavior legacyEnterAlwaysScrollBehavior = (LegacyEnterAlwaysScrollBehavior) objRememberedValue2;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return legacyEnterAlwaysScrollBehavior;
    }

    public final TopAppBarScrollBehavior exitUntilCollapsedScrollBehavior(TopAppBarState topAppBarState, Function0 function0, AnimationSpec animationSpec, DecayAnimationSpec decayAnimationSpec, Composer composer, int i, int i2) {
        Composer composer2;
        if ((i2 & 1) != 0) {
            composer2 = composer;
            topAppBarState = AppBarKt.rememberTopAppBarState(0.0f, 0.0f, 0.0f, composer2, 0, 7);
        } else {
            composer2 = composer;
        }
        if ((i2 & 2) != 0) {
            Object objRememberedValue = composer2.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = new TopAppBarDefaults$$ExternalSyntheticLambda0();
                composer2.updateRememberedValue(objRememberedValue);
            }
            function0 = (Function0) objRememberedValue;
        }
        if ((i2 & 4) != 0) {
            animationSpec = MotionSchemeKt.value(MotionSchemeKeyTokens.DefaultEffects, composer2, 6);
        }
        if ((i2 & 8) != 0) {
            decayAnimationSpec = SplineBasedFloatDecayAnimationSpec_androidKt.rememberSplineBasedDecay(composer2, 0);
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1757023234, i, -1, "androidx.compose.material3.TopAppBarDefaults.exitUntilCollapsedScrollBehavior (AppBar.kt:2028)");
        }
        boolean zChanged = ((((i & 14) ^ 6) > 4 && composer2.changed(topAppBarState)) || (i & 6) == 4) | ((((i & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) ^ 48) > 32 && composer2.changed(function0)) || (i & 48) == 32) | composer2.changed(animationSpec) | composer2.changed(decayAnimationSpec);
        Object objRememberedValue2 = composer2.rememberedValue();
        if (zChanged || objRememberedValue2 == Composer.Companion.getEmpty()) {
            objRememberedValue2 = new ExitUntilCollapsedScrollBehavior(topAppBarState, animationSpec, decayAnimationSpec, function0);
            composer2.updateRememberedValue(objRememberedValue2);
        }
        ExitUntilCollapsedScrollBehavior exitUntilCollapsedScrollBehavior = (ExitUntilCollapsedScrollBehavior) objRememberedValue2;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return exitUntilCollapsedScrollBehavior;
    }

    public final PaddingValues getContentPadding() {
        return ContentPadding;
    }

    public final TopAppBarColors getDefaultTopAppBarColors$material3(ColorScheme colorScheme) {
        TopAppBarColors defaultTopAppBarColorsCached$material3 = colorScheme.getDefaultTopAppBarColorsCached$material3();
        if (defaultTopAppBarColorsCached$material3 != null) {
            return defaultTopAppBarColorsCached$material3;
        }
        AppBarTokens appBarTokens = AppBarTokens.INSTANCE;
        TopAppBarColors topAppBarColors = new TopAppBarColors(ColorSchemeKt.fromToken(colorScheme, appBarTokens.getContainerColor()), ColorSchemeKt.fromToken(colorScheme, appBarTokens.getOnScrollContainerColor()), ColorSchemeKt.fromToken(colorScheme, appBarTokens.getLeadingIconColor()), ColorSchemeKt.fromToken(colorScheme, appBarTokens.getTitleColor()), ColorSchemeKt.fromToken(colorScheme, appBarTokens.getTrailingIconColor()), ColorSchemeKt.fromToken(colorScheme, appBarTokens.getSubtitleColor()));
        colorScheme.setDefaultTopAppBarColorsCached$material3(topAppBarColors);
        return topAppBarColors;
    }

    /* renamed from: getLargeAppBarCollapsedHeight-D9Ej5fM, reason: not valid java name */
    public final float m1874getLargeAppBarCollapsedHeightD9Ej5fM() {
        return LargeAppBarCollapsedHeight;
    }

    /* renamed from: getLargeAppBarExpandedHeight-D9Ej5fM, reason: not valid java name */
    public final float m1875getLargeAppBarExpandedHeightD9Ej5fM() {
        return LargeAppBarExpandedHeight;
    }

    /* renamed from: getLargeFlexibleAppBarWithSubtitleExpandedHeight-D9Ej5fM, reason: not valid java name */
    public final float m1876getLargeFlexibleAppBarWithSubtitleExpandedHeightD9Ej5fM() {
        return LargeFlexibleAppBarWithSubtitleExpandedHeight;
    }

    /* renamed from: getLargeFlexibleAppBarWithoutSubtitleExpandedHeight-D9Ej5fM, reason: not valid java name */
    public final float m1877getLargeFlexibleAppBarWithoutSubtitleExpandedHeightD9Ej5fM() {
        return LargeFlexibleAppBarWithoutSubtitleExpandedHeight;
    }

    /* renamed from: getMediumAppBarCollapsedHeight-D9Ej5fM, reason: not valid java name */
    public final float m1878getMediumAppBarCollapsedHeightD9Ej5fM() {
        return MediumAppBarCollapsedHeight;
    }

    /* renamed from: getMediumAppBarExpandedHeight-D9Ej5fM, reason: not valid java name */
    public final float m1879getMediumAppBarExpandedHeightD9Ej5fM() {
        return MediumAppBarExpandedHeight;
    }

    /* renamed from: getMediumFlexibleAppBarWithSubtitleExpandedHeight-D9Ej5fM, reason: not valid java name */
    public final float m1880getMediumFlexibleAppBarWithSubtitleExpandedHeightD9Ej5fM() {
        return MediumFlexibleAppBarWithSubtitleExpandedHeight;
    }

    /* renamed from: getMediumFlexibleAppBarWithoutSubtitleExpandedHeight-D9Ej5fM, reason: not valid java name */
    public final float m1881getMediumFlexibleAppBarWithoutSubtitleExpandedHeightD9Ej5fM() {
        return MediumFlexibleAppBarWithoutSubtitleExpandedHeight;
    }

    /* renamed from: getTopAppBarExpandedHeight-D9Ej5fM, reason: not valid java name */
    public final float m1882getTopAppBarExpandedHeightD9Ej5fM() {
        return TopAppBarExpandedHeight;
    }

    public final WindowInsets getWindowInsets(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(2143182847, i, -1, "androidx.compose.material3.TopAppBarDefaults.<get-windowInsets> (AppBar.kt:1490)");
        }
        WindowInsets systemBarsForVisualComponents = SystemBarsDefaultInsets_androidKt.getSystemBarsForVisualComponents(WindowInsets.Companion, composer, 6);
        WindowInsetsSides.Companion companion = WindowInsetsSides.Companion;
        WindowInsets windowInsetsM529onlybOOhFvg = WindowInsetsKt.m529onlybOOhFvg(systemBarsForVisualComponents, companion.m541getTopJoeWqyM() | companion.m537getHorizontalJoeWqyM());
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return windowInsetsM529onlybOOhFvg;
    }

    @Deprecated
    public final TopAppBarColors largeTopAppBarColors(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1744932393, i, -1, "androidx.compose.material3.TopAppBarDefaults.largeTopAppBarColors (AppBar.kt:1603)");
        }
        TopAppBarColors defaultTopAppBarColors$material3 = getDefaultTopAppBarColors$material3(MaterialTheme.INSTANCE.getColorScheme(composer, 6));
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return defaultTopAppBarColors$material3;
    }

    @Deprecated
    /* renamed from: largeTopAppBarColors-zjMxDiM, reason: not valid java name */
    public final TopAppBarColors m1883largeTopAppBarColorszjMxDiM(long j, long j2, long j3, long j4, long j5, Composer composer, int i, int i2) {
        long jM3028getUnspecified0d7_KjU = (i2 & 1) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j;
        long jM3028getUnspecified0d7_KjU2 = (i2 & 2) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j2;
        long jM3028getUnspecified0d7_KjU3 = (i2 & 4) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j3;
        long jM3028getUnspecified0d7_KjU4 = (i2 & 8) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j4;
        long jM3028getUnspecified0d7_KjU5 = (i2 & 16) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j5;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1471507700, i, -1, "androidx.compose.material3.TopAppBarDefaults.largeTopAppBarColors (AppBar.kt:1634)");
        }
        TopAppBarColors defaultTopAppBarColors$material3 = getDefaultTopAppBarColors$material3(MaterialTheme.INSTANCE.getColorScheme(composer, 6));
        TopAppBarColors topAppBarColorsM1866copytNS2XkQ = defaultTopAppBarColors$material3.m1866copytNS2XkQ(jM3028getUnspecified0d7_KjU, jM3028getUnspecified0d7_KjU2, jM3028getUnspecified0d7_KjU3, jM3028getUnspecified0d7_KjU4, jM3028getUnspecified0d7_KjU5, defaultTopAppBarColors$material3.subtitleContentColor);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return topAppBarColorsM1866copytNS2XkQ;
    }

    @Deprecated
    public final TopAppBarColors mediumTopAppBarColors(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1268886463, i, -1, "androidx.compose.material3.TopAppBarDefaults.mediumTopAppBarColors (AppBar.kt:1553)");
        }
        TopAppBarColors defaultTopAppBarColors$material3 = getDefaultTopAppBarColors$material3(MaterialTheme.INSTANCE.getColorScheme(composer, 6));
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return defaultTopAppBarColors$material3;
    }

    @Deprecated
    /* renamed from: mediumTopAppBarColors-zjMxDiM, reason: not valid java name */
    public final TopAppBarColors m1884mediumTopAppBarColorszjMxDiM(long j, long j2, long j3, long j4, long j5, Composer composer, int i, int i2) {
        long jM3028getUnspecified0d7_KjU = (i2 & 1) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j;
        long jM3028getUnspecified0d7_KjU2 = (i2 & 2) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j2;
        long jM3028getUnspecified0d7_KjU3 = (i2 & 4) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j3;
        long jM3028getUnspecified0d7_KjU4 = (i2 & 8) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j4;
        long jM3028getUnspecified0d7_KjU5 = (i2 & 16) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j5;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-582474442, i, -1, "androidx.compose.material3.TopAppBarDefaults.mediumTopAppBarColors (AppBar.kt:1584)");
        }
        TopAppBarColors defaultTopAppBarColors$material3 = getDefaultTopAppBarColors$material3(MaterialTheme.INSTANCE.getColorScheme(composer, 6));
        TopAppBarColors topAppBarColorsM1866copytNS2XkQ = defaultTopAppBarColors$material3.m1866copytNS2XkQ(jM3028getUnspecified0d7_KjU, jM3028getUnspecified0d7_KjU2, jM3028getUnspecified0d7_KjU3, jM3028getUnspecified0d7_KjU4, jM3028getUnspecified0d7_KjU5, defaultTopAppBarColors$material3.subtitleContentColor);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return topAppBarColorsM1866copytNS2XkQ;
    }

    public final TopAppBarScrollBehavior pinnedScrollBehavior(TopAppBarState topAppBarState, Function0 function0, Function0 function02, Composer composer, int i, int i2) {
        Composer composer2;
        if ((i2 & 1) != 0) {
            composer2 = composer;
            topAppBarState = AppBarKt.rememberTopAppBarState(0.0f, 0.0f, 0.0f, composer2, 0, 7);
        } else {
            composer2 = composer;
        }
        if ((i2 & 2) != 0) {
            Object objRememberedValue = composer2.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = new TopAppBarDefaults$$ExternalSyntheticLambda0();
                composer2.updateRememberedValue(objRememberedValue);
            }
            function0 = (Function0) objRememberedValue;
        }
        if ((i2 & 4) != 0) {
            Object objRememberedValue2 = composer2.rememberedValue();
            if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                objRememberedValue2 = new TopAppBarDefaults$$ExternalSyntheticLambda0();
                composer2.updateRememberedValue(objRememberedValue2);
            }
            function02 = (Function0) objRememberedValue2;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-231982721, i, -1, "androidx.compose.material3.TopAppBarDefaults.pinnedScrollBehavior (AppBar.kt:1765)");
        }
        boolean z = ((((i & 14) ^ 6) > 4 && composer2.changed(topAppBarState)) || (i & 6) == 4) | ((((i & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) ^ 48) > 32 && composer2.changed(function0)) || (i & 48) == 32) | ((((i & 896) ^ 384) > 256 && composer2.changed(function02)) || (i & 384) == 256);
        Object objRememberedValue3 = composer2.rememberedValue();
        if (z || objRememberedValue3 == Composer.Companion.getEmpty()) {
            objRememberedValue3 = new PinnedScrollBehavior(topAppBarState, function0, function02);
            composer2.updateRememberedValue(objRememberedValue3);
        }
        PinnedScrollBehavior pinnedScrollBehavior = (PinnedScrollBehavior) objRememberedValue3;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return pinnedScrollBehavior;
    }

    public final TopAppBarColors topAppBarColors(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1388520854, i, -1, "androidx.compose.material3.TopAppBarDefaults.topAppBarColors (AppBar.kt:1405)");
        }
        TopAppBarColors defaultTopAppBarColors$material3 = getDefaultTopAppBarColors$material3(MaterialTheme.INSTANCE.getColorScheme(composer, 6));
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return defaultTopAppBarColors$material3;
    }

    /* renamed from: topAppBarColors-5tl4gsc, reason: not valid java name */
    public final TopAppBarColors m1885topAppBarColors5tl4gsc(long j, long j2, long j3, long j4, long j5, long j6, Composer composer, int i, int i2) {
        long jM3028getUnspecified0d7_KjU = (i2 & 1) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j;
        long jM3028getUnspecified0d7_KjU2 = (i2 & 2) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j2;
        long jM3028getUnspecified0d7_KjU3 = (i2 & 4) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j3;
        long jM3028getUnspecified0d7_KjU4 = (i2 & 8) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j4;
        long jM3028getUnspecified0d7_KjU5 = (i2 & 16) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j5;
        long jM3028getUnspecified0d7_KjU6 = (i2 & 32) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j6;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1325733438, i, -1, "androidx.compose.material3.TopAppBarDefaults.topAppBarColors (AppBar.kt:1428)");
        }
        TopAppBarColors topAppBarColorsM1866copytNS2XkQ = getDefaultTopAppBarColors$material3(MaterialTheme.INSTANCE.getColorScheme(composer, 6)).m1866copytNS2XkQ(jM3028getUnspecified0d7_KjU, jM3028getUnspecified0d7_KjU2, jM3028getUnspecified0d7_KjU3, jM3028getUnspecified0d7_KjU4, jM3028getUnspecified0d7_KjU5, jM3028getUnspecified0d7_KjU6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return topAppBarColorsM1866copytNS2XkQ;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final androidx.compose.material3.TopAppBarScrollBehavior pinnedScrollBehavior(androidx.compose.foundation.lazy.LazyListState r8, androidx.compose.material3.TopAppBarState r9, kotlin.jvm.functions.Function0 r10, androidx.compose.runtime.Composer r11, int r12, int r13) {
        /*
            r7 = this;
            r0 = r13 & 2
            if (r0 == 0) goto L10
            r5 = 0
            r6 = 7
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = r11
            androidx.compose.material3.TopAppBarState r9 = androidx.compose.material3.AppBarKt.rememberTopAppBarState(r1, r2, r3, r4, r5, r6)
        Le:
            r1 = r9
            goto L12
        L10:
            r4 = r11
            goto Le
        L12:
            r9 = r13 & 4
            if (r9 == 0) goto L2d
            java.lang.Object r9 = r4.rememberedValue()
            androidx.compose.runtime.Composer$Companion r10 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r10 = r10.getEmpty()
            if (r9 != r10) goto L2a
            androidx.compose.material3.TopAppBarDefaults$$ExternalSyntheticLambda0 r9 = new androidx.compose.material3.TopAppBarDefaults$$ExternalSyntheticLambda0
            r9.<init>()
            r4.updateRememberedValue(r9)
        L2a:
            r10 = r9
            kotlin.jvm.functions.Function0 r10 = (kotlin.jvm.functions.Function0) r10
        L2d:
            r2 = r10
            boolean r9 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r9 == 0) goto L3d
            r9 = -1
            java.lang.String r10 = "androidx.compose.material3.TopAppBarDefaults.pinnedScrollBehavior (AppBar.kt:1689)"
            r11 = -608587040(0xffffffffdbb9b2e0, float:-1.0453909E17)
            androidx.compose.runtime.ComposerKt.traceEventStart(r11, r12, r9, r10)
        L3d:
            r9 = r12 & 14
            androidx.compose.runtime.State r8 = androidx.compose.material3.AppBarKt.access$rememberIsScrollingContentAtStart(r8, r4, r9)
            boolean r9 = r4.changed(r8)
            java.lang.Object r10 = r4.rememberedValue()
            if (r9 != 0) goto L55
            androidx.compose.runtime.Composer$Companion r9 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r9 = r9.getEmpty()
            if (r10 != r9) goto L63
        L55:
            androidx.compose.material3.TopAppBarDefaults$$ExternalSyntheticLambda1 r10 = new androidx.compose.material3.TopAppBarDefaults$$ExternalSyntheticLambda1
            r9 = 3
            r10.<init>(r9)
            r10.f$0 = r8
            java.lang.invoke.VarHandle.storeStoreFence()
            r4.updateRememberedValue(r10)
        L63:
            r3 = r10
            kotlin.jvm.functions.Function0 r3 = (kotlin.jvm.functions.Function0) r3
            int r8 = r12 >> 3
            r8 = r8 & 126(0x7e, float:1.77E-43)
            r9 = r12 & 7168(0x1c00, float:1.0045E-41)
            r5 = r8 | r9
            r6 = 0
            r0 = r7
            androidx.compose.material3.TopAppBarScrollBehavior r7 = r0.pinnedScrollBehavior(r1, r2, r3, r4, r5, r6)
            boolean r8 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r8 == 0) goto L7d
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L7d:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.TopAppBarDefaults.pinnedScrollBehavior(androidx.compose.foundation.lazy.LazyListState, androidx.compose.material3.TopAppBarState, kotlin.jvm.functions.Function0, androidx.compose.runtime.Composer, int, int):androidx.compose.material3.TopAppBarScrollBehavior");
    }

    public final TopAppBarScrollBehavior enterAlwaysScrollBehavior(TopAppBarState topAppBarState, Function0 function0, AnimationSpec animationSpec, DecayAnimationSpec decayAnimationSpec, Composer composer, int i, int i2) {
        Composer composer2;
        if ((i2 & 1) != 0) {
            composer2 = composer;
            topAppBarState = AppBarKt.rememberTopAppBarState(0.0f, 0.0f, 0.0f, composer2, 0, 7);
        } else {
            composer2 = composer;
        }
        if ((i2 & 2) != 0) {
            Object objRememberedValue = composer2.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = new TopAppBarDefaults$$ExternalSyntheticLambda0();
                composer2.updateRememberedValue(objRememberedValue);
            }
            function0 = (Function0) objRememberedValue;
        }
        if ((i2 & 4) != 0) {
            animationSpec = MotionSchemeKt.value(MotionSchemeKeyTokens.DefaultEffects, composer2, 6);
        }
        if ((i2 & 8) != 0) {
            decayAnimationSpec = SplineBasedFloatDecayAnimationSpec_androidKt.rememberSplineBasedDecay(composer2, 0);
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(959086674, i, -1, "androidx.compose.material3.TopAppBarDefaults.enterAlwaysScrollBehavior (AppBar.kt:1803)");
        }
        boolean zChanged = ((((i & 14) ^ 6) > 4 && composer2.changed(topAppBarState)) || (i & 6) == 4) | ((((i & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) ^ 48) > 32 && composer2.changed(function0)) || (i & 48) == 32) | composer2.changed(animationSpec) | composer2.changed(decayAnimationSpec);
        Object objRememberedValue2 = composer2.rememberedValue();
        if (zChanged || objRememberedValue2 == Composer.Companion.getEmpty()) {
            DecayAnimationSpec decayAnimationSpec2 = decayAnimationSpec;
            EnterAlwaysScrollBehavior enterAlwaysScrollBehavior = new EnterAlwaysScrollBehavior(topAppBarState, animationSpec, decayAnimationSpec2, function0, new EnterAlwaysScrollBehavior$$ExternalSyntheticLambda0());
            composer2.updateRememberedValue(enterAlwaysScrollBehavior);
            objRememberedValue2 = enterAlwaysScrollBehavior;
        }
        EnterAlwaysScrollBehavior enterAlwaysScrollBehavior2 = (EnterAlwaysScrollBehavior) objRememberedValue2;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return enterAlwaysScrollBehavior2;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x005a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final androidx.compose.material3.TopAppBarScrollBehavior pinnedScrollBehavior(androidx.compose.foundation.ScrollState r8, boolean r9, androidx.compose.material3.TopAppBarState r10, kotlin.jvm.functions.Function0 r11, androidx.compose.runtime.Composer r12, int r13, int r14) {
        /*
            r7 = this;
            r0 = r14 & 2
            if (r0 == 0) goto L5
            r9 = 0
        L5:
            r0 = r14 & 4
            if (r0 == 0) goto L15
            r5 = 0
            r6 = 7
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = r12
            androidx.compose.material3.TopAppBarState r10 = androidx.compose.material3.AppBarKt.rememberTopAppBarState(r1, r2, r3, r4, r5, r6)
        L13:
            r1 = r10
            goto L17
        L15:
            r4 = r12
            goto L13
        L17:
            r10 = r14 & 8
            if (r10 == 0) goto L32
            java.lang.Object r10 = r4.rememberedValue()
            androidx.compose.runtime.Composer$Companion r11 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r11 = r11.getEmpty()
            if (r10 != r11) goto L2f
            androidx.compose.material3.TopAppBarDefaults$$ExternalSyntheticLambda0 r10 = new androidx.compose.material3.TopAppBarDefaults$$ExternalSyntheticLambda0
            r10.<init>()
            r4.updateRememberedValue(r10)
        L2f:
            r11 = r10
            kotlin.jvm.functions.Function0 r11 = (kotlin.jvm.functions.Function0) r11
        L32:
            r2 = r11
            boolean r10 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r10 == 0) goto L42
            r10 = -1
            java.lang.String r11 = "androidx.compose.material3.TopAppBarDefaults.pinnedScrollBehavior (AppBar.kt:1725)"
            r12 = -209339169(0xfffffffff385bcdf, float:-2.1191597E31)
            androidx.compose.runtime.ComposerKt.traceEventStart(r12, r13, r10, r11)
        L42:
            r10 = r13 & 126(0x7e, float:1.77E-43)
            androidx.compose.runtime.State r8 = androidx.compose.material3.AppBarKt.access$rememberIsScrollingContentAtStart(r8, r9, r4, r10)
            boolean r9 = r4.changed(r8)
            java.lang.Object r10 = r4.rememberedValue()
            if (r9 != 0) goto L5a
            androidx.compose.runtime.Composer$Companion r9 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r9 = r9.getEmpty()
            if (r10 != r9) goto L68
        L5a:
            androidx.compose.material3.TopAppBarDefaults$$ExternalSyntheticLambda1 r10 = new androidx.compose.material3.TopAppBarDefaults$$ExternalSyntheticLambda1
            r9 = 2
            r10.<init>(r9)
            r10.f$0 = r8
            java.lang.invoke.VarHandle.storeStoreFence()
            r4.updateRememberedValue(r10)
        L68:
            r3 = r10
            kotlin.jvm.functions.Function0 r3 = (kotlin.jvm.functions.Function0) r3
            int r8 = r13 >> 6
            r8 = r8 & 126(0x7e, float:1.77E-43)
            int r9 = r13 >> 3
            r9 = r9 & 7168(0x1c00, float:1.0045E-41)
            r5 = r8 | r9
            r6 = 0
            r0 = r7
            androidx.compose.material3.TopAppBarScrollBehavior r7 = r0.pinnedScrollBehavior(r1, r2, r3, r4, r5, r6)
            boolean r8 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r8 == 0) goto L84
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L84:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.TopAppBarDefaults.pinnedScrollBehavior(androidx.compose.foundation.ScrollState, boolean, androidx.compose.material3.TopAppBarState, kotlin.jvm.functions.Function0, androidx.compose.runtime.Composer, int, int):androidx.compose.material3.TopAppBarScrollBehavior");
    }

    public final TopAppBarScrollBehavior pinnedScrollBehavior(TopAppBarState topAppBarState, Function0 function0, Composer composer, int i, int i2) {
        Composer composer2;
        if ((i2 & 1) != 0) {
            composer2 = composer;
            topAppBarState = AppBarKt.rememberTopAppBarState(0.0f, 0.0f, 0.0f, composer2, 0, 7);
        } else {
            composer2 = composer;
        }
        if ((i2 & 2) != 0) {
            Object objRememberedValue = composer2.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = new TopAppBarDefaults$$ExternalSyntheticLambda0();
                composer2.updateRememberedValue(objRememberedValue);
            }
            function0 = (Function0) objRememberedValue;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(286497075, i, -1, "androidx.compose.material3.TopAppBarDefaults.pinnedScrollBehavior (AppBar.kt:1661)");
        }
        boolean z = ((((i & 14) ^ 6) > 4 && composer2.changed(topAppBarState)) || (i & 6) == 4) | ((((i & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) ^ 48) > 32 && composer2.changed(function0)) || (i & 48) == 32);
        Object objRememberedValue2 = composer2.rememberedValue();
        if (z || objRememberedValue2 == Composer.Companion.getEmpty()) {
            objRememberedValue2 = new PinnedScrollBehavior(topAppBarState, function0, new EnterAlwaysScrollBehavior$$ExternalSyntheticLambda0());
            composer2.updateRememberedValue(objRememberedValue2);
        }
        PinnedScrollBehavior pinnedScrollBehavior = (PinnedScrollBehavior) objRememberedValue2;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return pinnedScrollBehavior;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final androidx.compose.material3.TopAppBarScrollBehavior enterAlwaysScrollBehavior(androidx.compose.foundation.lazy.LazyListState r10, androidx.compose.material3.TopAppBarState r11, kotlin.jvm.functions.Function0 r12, androidx.compose.animation.core.AnimationSpec r13, androidx.compose.animation.core.DecayAnimationSpec r14, androidx.compose.runtime.Composer r15, int r16, int r17) {
        /*
            r9 = this;
            r0 = r16
            r1 = r17 & 2
            if (r1 == 0) goto L10
            r6 = 0
            r7 = 7
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = r15
            androidx.compose.material3.TopAppBarState r11 = androidx.compose.material3.AppBarKt.rememberTopAppBarState(r2, r3, r4, r5, r6, r7)
        L10:
            r1 = r11
            r11 = r17 & 4
            if (r11 == 0) goto L2c
            java.lang.Object r11 = r15.rememberedValue()
            androidx.compose.runtime.Composer$Companion r12 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r12 = r12.getEmpty()
            if (r11 != r12) goto L29
            androidx.compose.material3.TopAppBarDefaults$$ExternalSyntheticLambda0 r11 = new androidx.compose.material3.TopAppBarDefaults$$ExternalSyntheticLambda0
            r11.<init>()
            r15.updateRememberedValue(r11)
        L29:
            r12 = r11
            kotlin.jvm.functions.Function0 r12 = (kotlin.jvm.functions.Function0) r12
        L2c:
            r2 = r12
            r11 = r17 & 8
            if (r11 == 0) goto L38
            androidx.compose.material3.tokens.MotionSchemeKeyTokens r11 = androidx.compose.material3.tokens.MotionSchemeKeyTokens.DefaultEffects
            r12 = 6
            androidx.compose.animation.core.FiniteAnimationSpec r13 = androidx.compose.material3.MotionSchemeKt.value(r11, r15, r12)
        L38:
            r3 = r13
            r11 = r17 & 16
            if (r11 == 0) goto L42
            r11 = 0
            androidx.compose.animation.core.DecayAnimationSpec r14 = androidx.compose.animation.SplineBasedFloatDecayAnimationSpec_androidKt.rememberSplineBasedDecay(r15, r11)
        L42:
            r4 = r14
            boolean r11 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r11 == 0) goto L52
            r11 = -1
            java.lang.String r12 = "androidx.compose.material3.TopAppBarDefaults.enterAlwaysScrollBehavior (AppBar.kt:1892)"
            r13 = -1173138683(0xffffffffba135305, float:-5.619976E-4)
            androidx.compose.runtime.ComposerKt.traceEventStart(r13, r0, r11, r12)
        L52:
            r11 = r0 & 14
            androidx.compose.runtime.State r10 = androidx.compose.material3.AppBarKt.access$rememberIsScrollingContentAtStart(r10, r15, r11)
            boolean r11 = r15.changed(r10)
            java.lang.Object r12 = r15.rememberedValue()
            if (r11 != 0) goto L6a
            androidx.compose.runtime.Composer$Companion r11 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r11 = r11.getEmpty()
            if (r12 != r11) goto L78
        L6a:
            androidx.compose.material3.TopAppBarDefaults$$ExternalSyntheticLambda1 r12 = new androidx.compose.material3.TopAppBarDefaults$$ExternalSyntheticLambda1
            r11 = 1
            r12.<init>(r11)
            r12.f$0 = r10
            java.lang.invoke.VarHandle.storeStoreFence()
            r15.updateRememberedValue(r12)
        L78:
            kotlin.jvm.functions.Function0 r12 = (kotlin.jvm.functions.Function0) r12
            int r10 = r0 >> 3
            r10 = r10 & 8190(0x1ffe, float:1.1477E-41)
            r11 = 458752(0x70000, float:6.42848E-40)
            r11 = r11 & r0
            r7 = r10 | r11
            r8 = 0
            r0 = r9
            r5 = r12
            r6 = r15
            androidx.compose.material3.TopAppBarScrollBehavior r9 = r0.enterAlwaysScrollBehavior(r1, r2, r3, r4, r5, r6, r7, r8)
            boolean r10 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r10 == 0) goto L94
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L94:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.TopAppBarDefaults.enterAlwaysScrollBehavior(androidx.compose.foundation.lazy.LazyListState, androidx.compose.material3.TopAppBarState, kotlin.jvm.functions.Function0, androidx.compose.animation.core.AnimationSpec, androidx.compose.animation.core.DecayAnimationSpec, androidx.compose.runtime.Composer, int, int):androidx.compose.material3.TopAppBarScrollBehavior");
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0077  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final androidx.compose.material3.TopAppBarScrollBehavior enterAlwaysScrollBehavior(androidx.compose.foundation.ScrollState r10, boolean r11, androidx.compose.material3.TopAppBarState r12, kotlin.jvm.functions.Function0 r13, androidx.compose.animation.core.AnimationSpec r14, androidx.compose.animation.core.DecayAnimationSpec r15, androidx.compose.runtime.Composer r16, int r17, int r18) {
        /*
            r9 = this;
            r6 = r17
            r0 = r18 & 2
            r7 = 0
            if (r0 == 0) goto L8
            r11 = r7
        L8:
            r0 = r18 & 4
            if (r0 == 0) goto L19
            r4 = 0
            r5 = 7
            r0 = 0
            r1 = 0
            r2 = 0
            r3 = r16
            androidx.compose.material3.TopAppBarState r12 = androidx.compose.material3.AppBarKt.rememberTopAppBarState(r0, r1, r2, r3, r4, r5)
        L17:
            r1 = r12
            goto L1c
        L19:
            r3 = r16
            goto L17
        L1c:
            r12 = r18 & 8
            if (r12 == 0) goto L37
            java.lang.Object r12 = r3.rememberedValue()
            androidx.compose.runtime.Composer$Companion r13 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r13 = r13.getEmpty()
            if (r12 != r13) goto L34
            androidx.compose.material3.TopAppBarDefaults$$ExternalSyntheticLambda0 r12 = new androidx.compose.material3.TopAppBarDefaults$$ExternalSyntheticLambda0
            r12.<init>()
            r3.updateRememberedValue(r12)
        L34:
            r13 = r12
            kotlin.jvm.functions.Function0 r13 = (kotlin.jvm.functions.Function0) r13
        L37:
            r2 = r13
            r12 = r18 & 16
            if (r12 == 0) goto L44
            androidx.compose.material3.tokens.MotionSchemeKeyTokens r12 = androidx.compose.material3.tokens.MotionSchemeKeyTokens.DefaultEffects
            r13 = 6
            androidx.compose.animation.core.FiniteAnimationSpec r12 = androidx.compose.material3.MotionSchemeKt.value(r12, r3, r13)
            goto L45
        L44:
            r12 = r14
        L45:
            r13 = r18 & 32
            if (r13 == 0) goto L4f
            androidx.compose.animation.core.DecayAnimationSpec r13 = androidx.compose.animation.SplineBasedFloatDecayAnimationSpec_androidKt.rememberSplineBasedDecay(r3, r7)
            r4 = r13
            goto L50
        L4f:
            r4 = r15
        L50:
            boolean r13 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r13 == 0) goto L5f
            r13 = -1
            java.lang.String r0 = "androidx.compose.material3.TopAppBarDefaults.enterAlwaysScrollBehavior (AppBar.kt:1943)"
            r5 = -1264911706(0xffffffffb49afaa6, float:-2.8867106E-7)
            androidx.compose.runtime.ComposerKt.traceEventStart(r5, r6, r13, r0)
        L5f:
            r13 = r6 & 126(0x7e, float:1.77E-43)
            androidx.compose.runtime.State r10 = androidx.compose.material3.AppBarKt.access$rememberIsScrollingContentAtStart(r10, r11, r3, r13)
            boolean r11 = r3.changed(r10)
            java.lang.Object r13 = r3.rememberedValue()
            if (r11 != 0) goto L77
            androidx.compose.runtime.Composer$Companion r11 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r11 = r11.getEmpty()
            if (r13 != r11) goto L84
        L77:
            androidx.compose.material3.TopAppBarDefaults$$ExternalSyntheticLambda1 r13 = new androidx.compose.material3.TopAppBarDefaults$$ExternalSyntheticLambda1
            r13.<init>(r7)
            r13.f$0 = r10
            java.lang.invoke.VarHandle.storeStoreFence()
            r3.updateRememberedValue(r13)
        L84:
            r5 = r13
            kotlin.jvm.functions.Function0 r5 = (kotlin.jvm.functions.Function0) r5
            int r10 = r6 >> 6
            r10 = r10 & 8190(0x1ffe, float:1.1477E-41)
            int r11 = r6 >> 3
            r13 = 458752(0x70000, float:6.42848E-40)
            r11 = r11 & r13
            r7 = r10 | r11
            r8 = 0
            r0 = r9
            r6 = r3
            r3 = r12
            androidx.compose.material3.TopAppBarScrollBehavior r9 = r0.enterAlwaysScrollBehavior(r1, r2, r3, r4, r5, r6, r7, r8)
            boolean r10 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r10 == 0) goto La3
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        La3:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.TopAppBarDefaults.enterAlwaysScrollBehavior(androidx.compose.foundation.ScrollState, boolean, androidx.compose.material3.TopAppBarState, kotlin.jvm.functions.Function0, androidx.compose.animation.core.AnimationSpec, androidx.compose.animation.core.DecayAnimationSpec, androidx.compose.runtime.Composer, int, int):androidx.compose.material3.TopAppBarScrollBehavior");
    }

    public final TopAppBarScrollBehavior enterAlwaysScrollBehavior(TopAppBarState topAppBarState, Function0 function0, AnimationSpec animationSpec, DecayAnimationSpec decayAnimationSpec, Function0 function02, Composer composer, int i, int i2) {
        Composer composer2;
        if ((i2 & 1) != 0) {
            composer2 = composer;
            topAppBarState = AppBarKt.rememberTopAppBarState(0.0f, 0.0f, 0.0f, composer2, 0, 7);
        } else {
            composer2 = composer;
        }
        if ((i2 & 2) != 0) {
            Object objRememberedValue = composer2.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = new TopAppBarDefaults$$ExternalSyntheticLambda0();
                composer2.updateRememberedValue(objRememberedValue);
            }
            function0 = (Function0) objRememberedValue;
        }
        Function0 function03 = function0;
        if ((i2 & 4) != 0) {
            animationSpec = MotionSchemeKt.value(MotionSchemeKeyTokens.DefaultEffects, composer2, 6);
        }
        if ((i2 & 8) != 0) {
            decayAnimationSpec = SplineBasedFloatDecayAnimationSpec_androidKt.rememberSplineBasedDecay(composer2, 0);
        }
        if ((i2 & 16) != 0) {
            Object objRememberedValue2 = composer2.rememberedValue();
            if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                objRememberedValue2 = new TopAppBarDefaults$$ExternalSyntheticLambda0();
                composer2.updateRememberedValue(objRememberedValue2);
            }
            function02 = (Function0) objRememberedValue2;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-608172578, i, -1, "androidx.compose.material3.TopAppBarDefaults.enterAlwaysScrollBehavior (AppBar.kt:1989)");
        }
        boolean zChanged = ((((i & 14) ^ 6) > 4 && composer2.changed(topAppBarState)) || (i & 6) == 4) | ((((i & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) ^ 48) > 32 && composer2.changed(function03)) || (i & 48) == 32) | composer2.changed(animationSpec) | composer2.changed(decayAnimationSpec);
        Object objRememberedValue3 = composer2.rememberedValue();
        if (zChanged || objRememberedValue3 == Composer.Companion.getEmpty()) {
            Function0 function04 = function02;
            objRememberedValue3 = new EnterAlwaysScrollBehavior(topAppBarState, animationSpec, decayAnimationSpec, function03, function04);
            composer2.updateRememberedValue(objRememberedValue3);
        }
        EnterAlwaysScrollBehavior enterAlwaysScrollBehavior = (EnterAlwaysScrollBehavior) objRememberedValue3;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return enterAlwaysScrollBehavior;
    }
}
