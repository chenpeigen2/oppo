package com.android.systemui.keyguard.ui.composable.elements;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElementKeys;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ComposableSingletons$LockscreenUpperRegionElementProviderKt {
    public static final ComposableSingletons$LockscreenUpperRegionElementProviderKt INSTANCE = new ComposableSingletons$LockscreenUpperRegionElementProviderKt();

    /* renamed from: lambda$-2028923578, reason: not valid java name */
    private static Function3 f78lambda$2028923578;

    /* renamed from: lambda$-505912595, reason: not valid java name */
    private static Function3 f79lambda$505912595;
    private static Function3 lambda$1884474320;
    private static Function3 lambda$862111813;

    static {
        final int i = 0;
        lambda$862111813 = ComposableLambdaKt.composableLambdaInstance(862111813, false, new Function3() { // from class: com.android.systemui.keyguard.ui.composable.elements.ComposableSingletons$LockscreenUpperRegionElementProviderKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                switch (i) {
                    case 0:
                        LockscreenScope<?> lockscreenScope = (LockscreenScope) obj;
                        Composer composer = (Composer) obj2;
                        int iIntValue = ((Integer) obj3).intValue();
                        if ((iIntValue & 6) == 0) {
                            iIntValue |= composer.changed(lockscreenScope) ? 4 : 2;
                        }
                        if (composer.shouldExecute((iIntValue & 19) != 18, iIntValue & 1)) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(862111813, iIntValue, -1, "com.android.systemui.keyguard.ui.composable.elements.ComposableSingletons$LockscreenUpperRegionElementProviderKt.lambda$862111813.<anonymous> (LockscreenUpperRegionElementProvider.kt:251)");
                            }
                            LockscreenScope.Companion.LockscreenElement(lockscreenScope, LockscreenElementKeys.Region.Clock.INSTANCE.getLarge(), composer, (iIntValue & 14) | 384);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        } else {
                            composer.skipToGroupEnd();
                        }
                        break;
                    case 1:
                        Composer composer2 = (Composer) obj2;
                        int iIntValue2 = ((Integer) obj3).intValue();
                        if (composer2.shouldExecute((iIntValue2 & 17) != 16, iIntValue2 & 1)) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-2028923578, iIntValue2, -1, "com.android.systemui.keyguard.ui.composable.elements.ComposableSingletons$LockscreenUpperRegionElementProviderKt.lambda$-2028923578.<anonymous> (LockscreenUpperRegionElementProvider.kt:497)");
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        } else {
                            composer2.skipToGroupEnd();
                        }
                        break;
                    case 2:
                        Composer composer3 = (Composer) obj2;
                        int iIntValue3 = ((Integer) obj3).intValue();
                        if (composer3.shouldExecute((iIntValue3 & 17) != 16, iIntValue3 & 1)) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-505912595, iIntValue3, -1, "com.android.systemui.keyguard.ui.composable.elements.ComposableSingletons$LockscreenUpperRegionElementProviderKt.lambda$-505912595.<anonymous> (LockscreenUpperRegionElementProvider.kt:517)");
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        } else {
                            composer3.skipToGroupEnd();
                        }
                        break;
                    default:
                        Composer composer4 = (Composer) obj2;
                        int iIntValue4 = ((Integer) obj3).intValue();
                        if (composer4.shouldExecute((iIntValue4 & 17) != 16, iIntValue4 & 1)) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1884474320, iIntValue4, -1, "com.android.systemui.keyguard.ui.composable.elements.ComposableSingletons$LockscreenUpperRegionElementProviderKt.lambda$1884474320.<anonymous> (LockscreenUpperRegionElementProvider.kt:537)");
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        } else {
                            composer4.skipToGroupEnd();
                        }
                        break;
                }
                return Unit.INSTANCE;
            }
        });
        final int i2 = 1;
        f78lambda$2028923578 = ComposableLambdaKt.composableLambdaInstance(-2028923578, false, new Function3() { // from class: com.android.systemui.keyguard.ui.composable.elements.ComposableSingletons$LockscreenUpperRegionElementProviderKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                switch (i2) {
                    case 0:
                        LockscreenScope<?> lockscreenScope = (LockscreenScope) obj;
                        Composer composer = (Composer) obj2;
                        int iIntValue = ((Integer) obj3).intValue();
                        if ((iIntValue & 6) == 0) {
                            iIntValue |= composer.changed(lockscreenScope) ? 4 : 2;
                        }
                        if (composer.shouldExecute((iIntValue & 19) != 18, iIntValue & 1)) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(862111813, iIntValue, -1, "com.android.systemui.keyguard.ui.composable.elements.ComposableSingletons$LockscreenUpperRegionElementProviderKt.lambda$862111813.<anonymous> (LockscreenUpperRegionElementProvider.kt:251)");
                            }
                            LockscreenScope.Companion.LockscreenElement(lockscreenScope, LockscreenElementKeys.Region.Clock.INSTANCE.getLarge(), composer, (iIntValue & 14) | 384);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        } else {
                            composer.skipToGroupEnd();
                        }
                        break;
                    case 1:
                        Composer composer2 = (Composer) obj2;
                        int iIntValue2 = ((Integer) obj3).intValue();
                        if (composer2.shouldExecute((iIntValue2 & 17) != 16, iIntValue2 & 1)) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-2028923578, iIntValue2, -1, "com.android.systemui.keyguard.ui.composable.elements.ComposableSingletons$LockscreenUpperRegionElementProviderKt.lambda$-2028923578.<anonymous> (LockscreenUpperRegionElementProvider.kt:497)");
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        } else {
                            composer2.skipToGroupEnd();
                        }
                        break;
                    case 2:
                        Composer composer3 = (Composer) obj2;
                        int iIntValue3 = ((Integer) obj3).intValue();
                        if (composer3.shouldExecute((iIntValue3 & 17) != 16, iIntValue3 & 1)) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-505912595, iIntValue3, -1, "com.android.systemui.keyguard.ui.composable.elements.ComposableSingletons$LockscreenUpperRegionElementProviderKt.lambda$-505912595.<anonymous> (LockscreenUpperRegionElementProvider.kt:517)");
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        } else {
                            composer3.skipToGroupEnd();
                        }
                        break;
                    default:
                        Composer composer4 = (Composer) obj2;
                        int iIntValue4 = ((Integer) obj3).intValue();
                        if (composer4.shouldExecute((iIntValue4 & 17) != 16, iIntValue4 & 1)) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1884474320, iIntValue4, -1, "com.android.systemui.keyguard.ui.composable.elements.ComposableSingletons$LockscreenUpperRegionElementProviderKt.lambda$1884474320.<anonymous> (LockscreenUpperRegionElementProvider.kt:537)");
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        } else {
                            composer4.skipToGroupEnd();
                        }
                        break;
                }
                return Unit.INSTANCE;
            }
        });
        final int i3 = 2;
        f79lambda$505912595 = ComposableLambdaKt.composableLambdaInstance(-505912595, false, new Function3() { // from class: com.android.systemui.keyguard.ui.composable.elements.ComposableSingletons$LockscreenUpperRegionElementProviderKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                switch (i3) {
                    case 0:
                        LockscreenScope<?> lockscreenScope = (LockscreenScope) obj;
                        Composer composer = (Composer) obj2;
                        int iIntValue = ((Integer) obj3).intValue();
                        if ((iIntValue & 6) == 0) {
                            iIntValue |= composer.changed(lockscreenScope) ? 4 : 2;
                        }
                        if (composer.shouldExecute((iIntValue & 19) != 18, iIntValue & 1)) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(862111813, iIntValue, -1, "com.android.systemui.keyguard.ui.composable.elements.ComposableSingletons$LockscreenUpperRegionElementProviderKt.lambda$862111813.<anonymous> (LockscreenUpperRegionElementProvider.kt:251)");
                            }
                            LockscreenScope.Companion.LockscreenElement(lockscreenScope, LockscreenElementKeys.Region.Clock.INSTANCE.getLarge(), composer, (iIntValue & 14) | 384);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        } else {
                            composer.skipToGroupEnd();
                        }
                        break;
                    case 1:
                        Composer composer2 = (Composer) obj2;
                        int iIntValue2 = ((Integer) obj3).intValue();
                        if (composer2.shouldExecute((iIntValue2 & 17) != 16, iIntValue2 & 1)) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-2028923578, iIntValue2, -1, "com.android.systemui.keyguard.ui.composable.elements.ComposableSingletons$LockscreenUpperRegionElementProviderKt.lambda$-2028923578.<anonymous> (LockscreenUpperRegionElementProvider.kt:497)");
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        } else {
                            composer2.skipToGroupEnd();
                        }
                        break;
                    case 2:
                        Composer composer3 = (Composer) obj2;
                        int iIntValue3 = ((Integer) obj3).intValue();
                        if (composer3.shouldExecute((iIntValue3 & 17) != 16, iIntValue3 & 1)) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-505912595, iIntValue3, -1, "com.android.systemui.keyguard.ui.composable.elements.ComposableSingletons$LockscreenUpperRegionElementProviderKt.lambda$-505912595.<anonymous> (LockscreenUpperRegionElementProvider.kt:517)");
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        } else {
                            composer3.skipToGroupEnd();
                        }
                        break;
                    default:
                        Composer composer4 = (Composer) obj2;
                        int iIntValue4 = ((Integer) obj3).intValue();
                        if (composer4.shouldExecute((iIntValue4 & 17) != 16, iIntValue4 & 1)) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1884474320, iIntValue4, -1, "com.android.systemui.keyguard.ui.composable.elements.ComposableSingletons$LockscreenUpperRegionElementProviderKt.lambda$1884474320.<anonymous> (LockscreenUpperRegionElementProvider.kt:537)");
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        } else {
                            composer4.skipToGroupEnd();
                        }
                        break;
                }
                return Unit.INSTANCE;
            }
        });
        final int i4 = 3;
        lambda$1884474320 = ComposableLambdaKt.composableLambdaInstance(1884474320, false, new Function3() { // from class: com.android.systemui.keyguard.ui.composable.elements.ComposableSingletons$LockscreenUpperRegionElementProviderKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                switch (i4) {
                    case 0:
                        LockscreenScope<?> lockscreenScope = (LockscreenScope) obj;
                        Composer composer = (Composer) obj2;
                        int iIntValue = ((Integer) obj3).intValue();
                        if ((iIntValue & 6) == 0) {
                            iIntValue |= composer.changed(lockscreenScope) ? 4 : 2;
                        }
                        if (composer.shouldExecute((iIntValue & 19) != 18, iIntValue & 1)) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(862111813, iIntValue, -1, "com.android.systemui.keyguard.ui.composable.elements.ComposableSingletons$LockscreenUpperRegionElementProviderKt.lambda$862111813.<anonymous> (LockscreenUpperRegionElementProvider.kt:251)");
                            }
                            LockscreenScope.Companion.LockscreenElement(lockscreenScope, LockscreenElementKeys.Region.Clock.INSTANCE.getLarge(), composer, (iIntValue & 14) | 384);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        } else {
                            composer.skipToGroupEnd();
                        }
                        break;
                    case 1:
                        Composer composer2 = (Composer) obj2;
                        int iIntValue2 = ((Integer) obj3).intValue();
                        if (composer2.shouldExecute((iIntValue2 & 17) != 16, iIntValue2 & 1)) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-2028923578, iIntValue2, -1, "com.android.systemui.keyguard.ui.composable.elements.ComposableSingletons$LockscreenUpperRegionElementProviderKt.lambda$-2028923578.<anonymous> (LockscreenUpperRegionElementProvider.kt:497)");
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        } else {
                            composer2.skipToGroupEnd();
                        }
                        break;
                    case 2:
                        Composer composer3 = (Composer) obj2;
                        int iIntValue3 = ((Integer) obj3).intValue();
                        if (composer3.shouldExecute((iIntValue3 & 17) != 16, iIntValue3 & 1)) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-505912595, iIntValue3, -1, "com.android.systemui.keyguard.ui.composable.elements.ComposableSingletons$LockscreenUpperRegionElementProviderKt.lambda$-505912595.<anonymous> (LockscreenUpperRegionElementProvider.kt:517)");
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        } else {
                            composer3.skipToGroupEnd();
                        }
                        break;
                    default:
                        Composer composer4 = (Composer) obj2;
                        int iIntValue4 = ((Integer) obj3).intValue();
                        if (composer4.shouldExecute((iIntValue4 & 17) != 16, iIntValue4 & 1)) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1884474320, iIntValue4, -1, "com.android.systemui.keyguard.ui.composable.elements.ComposableSingletons$LockscreenUpperRegionElementProviderKt.lambda$1884474320.<anonymous> (LockscreenUpperRegionElementProvider.kt:537)");
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        } else {
                            composer4.skipToGroupEnd();
                        }
                        break;
                }
                return Unit.INSTANCE;
            }
        });
    }

    /* renamed from: getLambda$-2028923578$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core, reason: not valid java name */
    public final Function3 m6031x40ae65db() {
        return f78lambda$2028923578;
    }

    /* renamed from: getLambda$-505912595$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core, reason: not valid java name */
    public final Function3 m6032xdca43c36() {
        return f79lambda$505912595;
    }

    public final Function3 getLambda$1884474320$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() {
        return lambda$1884474320;
    }

    public final Function3 getLambda$862111813$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() {
        return lambda$862111813;
    }
}
