package androidx.compose.material3;

import androidx.compose.material3.internal.AccessibilityServiceStateProvider_androidKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.semantics.CustomAccessibilityAction;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class FloatingToolbarKt {
    private static final ProvidableCompositionLocal<HorizontalFloatingToolbarOverride> LocalHorizontalFloatingToolbarOverride;
    private static final ProvidableCompositionLocal<HorizontalFloatingToolbarWithFabOverride> LocalHorizontalFloatingToolbarWithFabOverride;
    private static final ProvidableCompositionLocal<VerticalFloatingToolbarOverride> LocalVerticalToolbarOverride;
    private static final ProvidableCompositionLocal<VerticalFloatingToolbarWithFabOverride> LocalVerticalToolbarWithFabOverride;

    static {
        final int i = 0;
        LocalHorizontalFloatingToolbarOverride = CompositionLocalKt.compositionLocalOf(SnapshotStateKt.structuralEqualityPolicy(), new Function0() { // from class: androidx.compose.material3.FloatingToolbarKt$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i) {
                    case 0:
                        return DefaultHorizontalFloatingToolbarOverride.INSTANCE;
                    case 1:
                        return DefaultHorizontalFloatingToolbarWithFabOverride.INSTANCE;
                    case 2:
                        return DefaultVerticalFloatingToolbarOverride.INSTANCE;
                    default:
                        return DefaultVerticalFloatingToolbarWithFabOverride.INSTANCE;
                }
            }
        });
        final int i2 = 1;
        LocalHorizontalFloatingToolbarWithFabOverride = CompositionLocalKt.compositionLocalOf(SnapshotStateKt.structuralEqualityPolicy(), new Function0() { // from class: androidx.compose.material3.FloatingToolbarKt$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i2) {
                    case 0:
                        return DefaultHorizontalFloatingToolbarOverride.INSTANCE;
                    case 1:
                        return DefaultHorizontalFloatingToolbarWithFabOverride.INSTANCE;
                    case 2:
                        return DefaultVerticalFloatingToolbarOverride.INSTANCE;
                    default:
                        return DefaultVerticalFloatingToolbarWithFabOverride.INSTANCE;
                }
            }
        });
        final int i3 = 2;
        LocalVerticalToolbarOverride = CompositionLocalKt.compositionLocalOf(SnapshotStateKt.structuralEqualityPolicy(), new Function0() { // from class: androidx.compose.material3.FloatingToolbarKt$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i3) {
                    case 0:
                        return DefaultHorizontalFloatingToolbarOverride.INSTANCE;
                    case 1:
                        return DefaultHorizontalFloatingToolbarWithFabOverride.INSTANCE;
                    case 2:
                        return DefaultVerticalFloatingToolbarOverride.INSTANCE;
                    default:
                        return DefaultVerticalFloatingToolbarWithFabOverride.INSTANCE;
                }
            }
        });
        final int i4 = 3;
        LocalVerticalToolbarWithFabOverride = CompositionLocalKt.compositionLocalOf(SnapshotStateKt.structuralEqualityPolicy(), new Function0() { // from class: androidx.compose.material3.FloatingToolbarKt$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i4) {
                    case 0:
                        return DefaultHorizontalFloatingToolbarOverride.INSTANCE;
                    case 1:
                        return DefaultHorizontalFloatingToolbarWithFabOverride.INSTANCE;
                    case 2:
                        return DefaultVerticalFloatingToolbarOverride.INSTANCE;
                    default:
                        return DefaultVerticalFloatingToolbarWithFabOverride.INSTANCE;
                }
            }
        });
    }

    public static final FloatingToolbarState FloatingToolbarState(float f, float f2, float f3) {
        return new FloatingToolbarStateImpl(f, f2, f3);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:178:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0114  */
    /* renamed from: HorizontalFloatingToolbar-LJWHXA8, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m1318HorizontalFloatingToolbarLJWHXA8(boolean r24, androidx.compose.ui.Modifier r25, androidx.compose.material3.FloatingToolbarColors r26, androidx.compose.foundation.layout.PaddingValues r27, androidx.compose.material3.FloatingToolbarScrollBehavior r28, androidx.compose.ui.graphics.Shape r29, kotlin.jvm.functions.Function3 r30, kotlin.jvm.functions.Function3 r31, float r32, float r33, kotlin.jvm.functions.Function3 r34, androidx.compose.runtime.Composer r35, int r36, int r37, int r38) {
        /*
            Method dump skipped, instructions count: 627
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.FloatingToolbarKt.m1318HorizontalFloatingToolbarLJWHXA8(boolean, androidx.compose.ui.Modifier, androidx.compose.material3.FloatingToolbarColors, androidx.compose.foundation.layout.PaddingValues, androidx.compose.material3.FloatingToolbarScrollBehavior, androidx.compose.ui.graphics.Shape, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function3, float, float, kotlin.jvm.functions.Function3, androidx.compose.runtime.Composer, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:185:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0109  */
    /* renamed from: HorizontalFloatingToolbar-ekznXB8, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m1319HorizontalFloatingToolbarekznXB8(boolean r26, kotlin.jvm.functions.Function2 r27, androidx.compose.ui.Modifier r28, androidx.compose.material3.FloatingToolbarColors r29, androidx.compose.foundation.layout.PaddingValues r30, androidx.compose.material3.FloatingToolbarScrollBehavior r31, androidx.compose.ui.graphics.Shape r32, int r33, androidx.compose.animation.core.FiniteAnimationSpec r34, float r35, float r36, kotlin.jvm.functions.Function3 r37, androidx.compose.runtime.Composer r38, int r39, int r40, int r41) {
        /*
            Method dump skipped, instructions count: 671
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.FloatingToolbarKt.m1319HorizontalFloatingToolbarekznXB8(boolean, kotlin.jvm.functions.Function2, androidx.compose.ui.Modifier, androidx.compose.material3.FloatingToolbarColors, androidx.compose.foundation.layout.PaddingValues, androidx.compose.material3.FloatingToolbarScrollBehavior, androidx.compose.ui.graphics.Shape, int, androidx.compose.animation.core.FiniteAnimationSpec, float, float, kotlin.jvm.functions.Function3, androidx.compose.runtime.Composer, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x015d  */
    /* renamed from: HorizontalFloatingToolbarLayout-yndP2WQ, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m1320HorizontalFloatingToolbarLayoutyndP2WQ(androidx.compose.ui.Modifier r24, boolean r25, kotlin.jvm.functions.Function1 r26, androidx.compose.material3.FloatingToolbarColors r27, androidx.compose.foundation.layout.PaddingValues r28, androidx.compose.material3.FloatingToolbarScrollBehavior r29, androidx.compose.ui.graphics.Shape r30, kotlin.jvm.functions.Function3 r31, kotlin.jvm.functions.Function3 r32, float r33, float r34, kotlin.jvm.functions.Function3 r35, androidx.compose.runtime.Composer r36, int r37) {
        /*
            Method dump skipped, instructions count: 616
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.FloatingToolbarKt.m1320HorizontalFloatingToolbarLayoutyndP2WQ(androidx.compose.ui.Modifier, boolean, kotlin.jvm.functions.Function1, androidx.compose.material3.FloatingToolbarColors, androidx.compose.foundation.layout.PaddingValues, androidx.compose.material3.FloatingToolbarScrollBehavior, androidx.compose.ui.graphics.Shape, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function3, float, float, kotlin.jvm.functions.Function3, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x02ba  */
    /* renamed from: HorizontalFloatingToolbarWithFabLayout-z3vpotQ, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m1321HorizontalFloatingToolbarWithFabLayoutz3vpotQ(androidx.compose.ui.Modifier r24, boolean r25, kotlin.jvm.functions.Function1 r26, androidx.compose.material3.FloatingToolbarColors r27, float r28, androidx.compose.foundation.layout.PaddingValues r29, androidx.compose.material3.FloatingToolbarScrollBehavior r30, androidx.compose.ui.graphics.Shape r31, androidx.compose.animation.core.FiniteAnimationSpec r32, kotlin.jvm.functions.Function2 r33, int r34, float r35, float r36, kotlin.jvm.functions.Function3 r37, androidx.compose.runtime.Composer r38, int r39) {
        /*
            Method dump skipped, instructions count: 1195
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.FloatingToolbarKt.m1321HorizontalFloatingToolbarWithFabLayoutz3vpotQ(androidx.compose.ui.Modifier, boolean, kotlin.jvm.functions.Function1, androidx.compose.material3.FloatingToolbarColors, float, androidx.compose.foundation.layout.PaddingValues, androidx.compose.material3.FloatingToolbarScrollBehavior, androidx.compose.ui.graphics.Shape, androidx.compose.animation.core.FiniteAnimationSpec, kotlin.jvm.functions.Function2, int, float, float, kotlin.jvm.functions.Function3, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:178:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0114  */
    /* renamed from: VerticalFloatingToolbar-LJWHXA8, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m1322VerticalFloatingToolbarLJWHXA8(boolean r24, androidx.compose.ui.Modifier r25, androidx.compose.material3.FloatingToolbarColors r26, androidx.compose.foundation.layout.PaddingValues r27, androidx.compose.material3.FloatingToolbarScrollBehavior r28, androidx.compose.ui.graphics.Shape r29, kotlin.jvm.functions.Function3 r30, kotlin.jvm.functions.Function3 r31, float r32, float r33, kotlin.jvm.functions.Function3 r34, androidx.compose.runtime.Composer r35, int r36, int r37, int r38) {
        /*
            Method dump skipped, instructions count: 627
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.FloatingToolbarKt.m1322VerticalFloatingToolbarLJWHXA8(boolean, androidx.compose.ui.Modifier, androidx.compose.material3.FloatingToolbarColors, androidx.compose.foundation.layout.PaddingValues, androidx.compose.material3.FloatingToolbarScrollBehavior, androidx.compose.ui.graphics.Shape, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function3, float, float, kotlin.jvm.functions.Function3, androidx.compose.runtime.Composer, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:185:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0109  */
    /* renamed from: VerticalFloatingToolbar-NTTHHFE, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m1323VerticalFloatingToolbarNTTHHFE(boolean r26, kotlin.jvm.functions.Function2 r27, androidx.compose.ui.Modifier r28, androidx.compose.material3.FloatingToolbarColors r29, androidx.compose.foundation.layout.PaddingValues r30, androidx.compose.material3.FloatingToolbarScrollBehavior r31, androidx.compose.ui.graphics.Shape r32, int r33, androidx.compose.animation.core.FiniteAnimationSpec r34, float r35, float r36, kotlin.jvm.functions.Function3 r37, androidx.compose.runtime.Composer r38, int r39, int r40, int r41) {
        /*
            Method dump skipped, instructions count: 671
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.FloatingToolbarKt.m1323VerticalFloatingToolbarNTTHHFE(boolean, kotlin.jvm.functions.Function2, androidx.compose.ui.Modifier, androidx.compose.material3.FloatingToolbarColors, androidx.compose.foundation.layout.PaddingValues, androidx.compose.material3.FloatingToolbarScrollBehavior, androidx.compose.ui.graphics.Shape, int, androidx.compose.animation.core.FiniteAnimationSpec, float, float, kotlin.jvm.functions.Function3, androidx.compose.runtime.Composer, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x015d  */
    /* renamed from: VerticalFloatingToolbarLayout-yndP2WQ, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m1324VerticalFloatingToolbarLayoutyndP2WQ(androidx.compose.ui.Modifier r24, boolean r25, kotlin.jvm.functions.Function1 r26, androidx.compose.material3.FloatingToolbarColors r27, androidx.compose.foundation.layout.PaddingValues r28, androidx.compose.material3.FloatingToolbarScrollBehavior r29, androidx.compose.ui.graphics.Shape r30, kotlin.jvm.functions.Function3 r31, kotlin.jvm.functions.Function3 r32, float r33, float r34, kotlin.jvm.functions.Function3 r35, androidx.compose.runtime.Composer r36, int r37) {
        /*
            Method dump skipped, instructions count: 612
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.FloatingToolbarKt.m1324VerticalFloatingToolbarLayoutyndP2WQ(androidx.compose.ui.Modifier, boolean, kotlin.jvm.functions.Function1, androidx.compose.material3.FloatingToolbarColors, androidx.compose.foundation.layout.PaddingValues, androidx.compose.material3.FloatingToolbarScrollBehavior, androidx.compose.ui.graphics.Shape, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function3, float, float, kotlin.jvm.functions.Function3, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x0273  */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v21, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v24 */
    /* renamed from: VerticalFloatingToolbarWithFabLayout-Nur2B3k, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m1325VerticalFloatingToolbarWithFabLayoutNur2B3k(androidx.compose.ui.Modifier r25, boolean r26, kotlin.jvm.functions.Function1 r27, androidx.compose.material3.FloatingToolbarColors r28, float r29, androidx.compose.foundation.layout.PaddingValues r30, androidx.compose.material3.FloatingToolbarScrollBehavior r31, androidx.compose.ui.graphics.Shape r32, androidx.compose.animation.core.FiniteAnimationSpec r33, kotlin.jvm.functions.Function2 r34, int r35, float r36, float r37, kotlin.jvm.functions.Function3 r38, androidx.compose.runtime.Composer r39, int r40) {
        /*
            Method dump skipped, instructions count: 1201
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.FloatingToolbarKt.m1325VerticalFloatingToolbarWithFabLayoutNur2B3k(androidx.compose.ui.Modifier, boolean, kotlin.jvm.functions.Function1, androidx.compose.material3.FloatingToolbarColors, float, androidx.compose.foundation.layout.PaddingValues, androidx.compose.material3.FloatingToolbarScrollBehavior, androidx.compose.ui.graphics.Shape, androidx.compose.animation.core.FiniteAnimationSpec, kotlin.jvm.functions.Function2, int, float, float, kotlin.jvm.functions.Function3, androidx.compose.runtime.Composer, int):void");
    }

    public static final State access$rememberTouchExplorationService(Composer composer) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1073697211, 0, -1, "androidx.compose.material3.rememberTouchExplorationService (FloatingToolbar.kt:2184)");
        }
        State stateRememberAccessibilityServiceState = AccessibilityServiceStateProvider_androidKt.rememberAccessibilityServiceState(true, false, false, composer, 438, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return stateRememberAccessibilityServiceState;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$settleFloatingToolbar(androidx.compose.material3.FloatingToolbarState r9, float r10, androidx.compose.animation.core.AnimationSpec r11, androidx.compose.animation.core.DecayAnimationSpec r12, kotlin.coroutines.jvm.internal.ContinuationImpl r13) {
        /*
            Method dump skipped, instructions count: 295
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.FloatingToolbarKt.access$settleFloatingToolbar(androidx.compose.material3.FloatingToolbarState, float, androidx.compose.animation.core.AnimationSpec, androidx.compose.animation.core.DecayAnimationSpec, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public static final List customToolbarActions(boolean z, Function0 function0, Function0 function02, String str, String str2) {
        return CollectionsKt__CollectionsJVMKt.listOf(z ? new CustomAccessibilityAction(str2, function02) : new CustomAccessibilityAction(str, function0));
    }

    public static final ProvidableCompositionLocal<HorizontalFloatingToolbarOverride> getLocalHorizontalFloatingToolbarOverride() {
        return LocalHorizontalFloatingToolbarOverride;
    }

    public static /* synthetic */ void getLocalHorizontalFloatingToolbarOverride$annotations() {
    }

    public static final ProvidableCompositionLocal<HorizontalFloatingToolbarWithFabOverride> getLocalHorizontalFloatingToolbarWithFabOverride() {
        return LocalHorizontalFloatingToolbarWithFabOverride;
    }

    public static /* synthetic */ void getLocalHorizontalFloatingToolbarWithFabOverride$annotations() {
    }

    public static final ProvidableCompositionLocal<VerticalFloatingToolbarOverride> getLocalVerticalToolbarOverride() {
        return LocalVerticalToolbarOverride;
    }

    public static /* synthetic */ void getLocalVerticalToolbarOverride$annotations() {
    }

    public static final ProvidableCompositionLocal<VerticalFloatingToolbarWithFabOverride> getLocalVerticalToolbarWithFabOverride() {
        return LocalVerticalToolbarWithFabOverride;
    }

    public static /* synthetic */ void getLocalVerticalToolbarWithFabOverride$annotations() {
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0078  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final androidx.compose.material3.FloatingToolbarState rememberFloatingToolbarState(float r6, float r7, float r8, androidx.compose.runtime.Composer r9, int r10, int r11) {
        /*
            r0 = r11 & 1
            if (r0 == 0) goto L7
            r6 = -8388609(0xffffffffff7fffff, float:-3.4028235E38)
        L7:
            r0 = r11 & 2
            r1 = 0
            if (r0 == 0) goto Ld
            r7 = r1
        Ld:
            r0 = 4
            r11 = r11 & r0
            if (r11 == 0) goto L12
            r8 = r1
        L12:
            boolean r11 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r11 == 0) goto L21
            r11 = -1
            java.lang.String r1 = "androidx.compose.material3.rememberFloatingToolbarState (FloatingToolbar.kt:1388)"
            r2 = 1765068805(0x6934d005, float:1.3661812E25)
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r10, r11, r1)
        L21:
            r11 = 0
            java.lang.Object[] r1 = new java.lang.Object[r11]
            androidx.compose.material3.FloatingToolbarState$Companion r2 = androidx.compose.material3.FloatingToolbarState.Companion
            androidx.compose.runtime.saveable.Saver r2 = r2.getSaver$material3()
            r3 = r10 & 14
            r3 = r3 ^ 6
            r4 = 1
            if (r3 <= r0) goto L37
            boolean r3 = r9.changed(r6)
            if (r3 != 0) goto L3b
        L37:
            r3 = r10 & 6
            if (r3 != r0) goto L3d
        L3b:
            r0 = r4
            goto L3e
        L3d:
            r0 = r11
        L3e:
            r3 = r10 & 112(0x70, float:1.57E-43)
            r3 = r3 ^ 48
            r5 = 32
            if (r3 <= r5) goto L4c
            boolean r3 = r9.changed(r7)
            if (r3 != 0) goto L50
        L4c:
            r3 = r10 & 48
            if (r3 != r5) goto L52
        L50:
            r3 = r4
            goto L53
        L52:
            r3 = r11
        L53:
            r0 = r0 | r3
            r3 = r10 & 896(0x380, float:1.256E-42)
            r3 = r3 ^ 384(0x180, float:5.38E-43)
            r5 = 256(0x100, float:3.59E-43)
            if (r3 <= r5) goto L62
            boolean r3 = r9.changed(r8)
            if (r3 != 0) goto L68
        L62:
            r10 = r10 & 384(0x180, float:5.38E-43)
            if (r10 != r5) goto L67
            goto L68
        L67:
            r4 = r11
        L68:
            r10 = r0 | r4
            java.lang.Object r0 = r9.rememberedValue()
            if (r10 != 0) goto L78
            androidx.compose.runtime.Composer$Companion r10 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r10 = r10.getEmpty()
            if (r0 != r10) goto L89
        L78:
            androidx.compose.material3.FloatingToolbarKt$$ExternalSyntheticLambda8 r0 = new androidx.compose.material3.FloatingToolbarKt$$ExternalSyntheticLambda8
            r0.<init>()
            r0.f$0 = r6
            r0.f$1 = r7
            r0.f$2 = r8
            java.lang.invoke.VarHandle.storeStoreFence()
            r9.updateRememberedValue(r0)
        L89:
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            java.lang.Object r6 = androidx.compose.runtime.saveable.RememberSaveableKt.m2701rememberSaveable(r1, r2, r0, r9, r11)
            androidx.compose.material3.FloatingToolbarState r6 = (androidx.compose.material3.FloatingToolbarState) r6
            boolean r7 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r7 == 0) goto L9a
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L9a:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.FloatingToolbarKt.rememberFloatingToolbarState(float, float, float, androidx.compose.runtime.Composer, int, int):androidx.compose.material3.FloatingToolbarState");
    }
}
