package com.android.systemui.qs.panels.ui.compose.selection;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ComposableSingletons$SelectionKt {
    public static final ComposableSingletons$SelectionKt INSTANCE = new ComposableSingletons$SelectionKt();

    /* renamed from: lambda$-428287846, reason: not valid java name */
    private static Function3 f99lambda$428287846;
    private static Function3 lambda$604741127;

    static {
        final int i = 0;
        f99lambda$428287846 = ComposableLambdaKt.composableLambdaInstance(-428287846, false, new Function3() { // from class: com.android.systemui.qs.panels.ui.compose.selection.ComposableSingletons$SelectionKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                Composer composer = (Composer) obj2;
                Integer num = (Integer) obj3;
                switch (i) {
                    case 0:
                        int iIntValue = num.intValue();
                        if (composer.shouldExecute((iIntValue & 17) != 16, iIntValue & 1)) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-428287846, iIntValue, -1, "com.android.systemui.qs.panels.ui.compose.selection.ComposableSingletons$SelectionKt.lambda$-428287846.<anonymous> (Selection.kt:122)");
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        } else {
                            composer.skipToGroupEnd();
                        }
                        break;
                    default:
                        int iIntValue2 = num.intValue();
                        if (composer.shouldExecute((iIntValue2 & 17) != 16, iIntValue2 & 1)) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(604741127, iIntValue2, -1, "com.android.systemui.qs.panels.ui.compose.selection.ComposableSingletons$SelectionKt.lambda$604741127.<anonymous> (Selection.kt:292)");
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        } else {
                            composer.skipToGroupEnd();
                        }
                        break;
                }
                return Unit.INSTANCE;
            }
        });
        final int i2 = 1;
        lambda$604741127 = ComposableLambdaKt.composableLambdaInstance(604741127, false, new Function3() { // from class: com.android.systemui.qs.panels.ui.compose.selection.ComposableSingletons$SelectionKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                Composer composer = (Composer) obj2;
                Integer num = (Integer) obj3;
                switch (i2) {
                    case 0:
                        int iIntValue = num.intValue();
                        if (composer.shouldExecute((iIntValue & 17) != 16, iIntValue & 1)) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-428287846, iIntValue, -1, "com.android.systemui.qs.panels.ui.compose.selection.ComposableSingletons$SelectionKt.lambda$-428287846.<anonymous> (Selection.kt:122)");
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        } else {
                            composer.skipToGroupEnd();
                        }
                        break;
                    default:
                        int iIntValue2 = num.intValue();
                        if (composer.shouldExecute((iIntValue2 & 17) != 16, iIntValue2 & 1)) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(604741127, iIntValue2, -1, "com.android.systemui.qs.panels.ui.compose.selection.ComposableSingletons$SelectionKt.lambda$604741127.<anonymous> (Selection.kt:292)");
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        } else {
                            composer.skipToGroupEnd();
                        }
                        break;
                }
                return Unit.INSTANCE;
            }
        });
    }

    /* renamed from: getLambda$-428287846$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core, reason: not valid java name */
    public final Function3 m6467x11cc4ac4() {
        return f99lambda$428287846;
    }

    public final Function3 getLambda$604741127$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() {
        return lambda$604741127;
    }
}
