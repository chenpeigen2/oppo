package com.android.systemui.notifications.ui.composable.row;

import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.CheckKt;
import androidx.compose.material.icons.filled.CloseKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.SwitchDefaults;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ComposableSingletons$BundleHeaderGutsKt {
    public static final ComposableSingletons$BundleHeaderGutsKt INSTANCE = new ComposableSingletons$BundleHeaderGutsKt();

    /* renamed from: lambda$-1338213656, reason: not valid java name */
    private static Function2 f89lambda$1338213656;

    /* renamed from: lambda$-693099887, reason: not valid java name */
    private static Function2 f90lambda$693099887;

    static {
        final int i = 0;
        f90lambda$693099887 = ComposableLambdaKt.composableLambdaInstance(-693099887, false, new Function2() { // from class: com.android.systemui.notifications.ui.composable.row.ComposableSingletons$BundleHeaderGutsKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                switch (i) {
                    case 0:
                        Composer composer = (Composer) obj;
                        int iIntValue = ((Integer) obj2).intValue();
                        if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-693099887, iIntValue, -1, "com.android.systemui.notifications.ui.composable.row.ComposableSingletons$BundleHeaderGutsKt.lambda$-693099887.<anonymous> (BundleHeaderGuts.kt:157)");
                            }
                            IconKt.m1372Iconww6aTOc(CheckKt.getCheck(Icons.INSTANCE.getDefault()), (String) null, SizeKt.m504size3ABfNKs(Modifier.Companion, SwitchDefaults.INSTANCE.m1663getIconSizeD9Ej5fM()), 0L, composer, 48, 8);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        } else {
                            composer.skipToGroupEnd();
                        }
                        break;
                    default:
                        Composer composer2 = (Composer) obj;
                        int iIntValue2 = ((Integer) obj2).intValue();
                        if (composer2.shouldExecute((iIntValue2 & 3) != 2, iIntValue2 & 1)) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1338213656, iIntValue2, -1, "com.android.systemui.notifications.ui.composable.row.ComposableSingletons$BundleHeaderGutsKt.lambda$-1338213656.<anonymous> (BundleHeaderGuts.kt:165)");
                            }
                            IconKt.m1372Iconww6aTOc(CloseKt.getClose(Icons.INSTANCE.getDefault()), (String) null, SizeKt.m504size3ABfNKs(Modifier.Companion, SwitchDefaults.INSTANCE.m1663getIconSizeD9Ej5fM()), 0L, composer2, 48, 8);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        } else {
                            composer2.skipToGroupEnd();
                        }
                        break;
                }
                return Unit.INSTANCE;
            }
        });
        final int i2 = 1;
        f89lambda$1338213656 = ComposableLambdaKt.composableLambdaInstance(-1338213656, false, new Function2() { // from class: com.android.systemui.notifications.ui.composable.row.ComposableSingletons$BundleHeaderGutsKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                switch (i2) {
                    case 0:
                        Composer composer = (Composer) obj;
                        int iIntValue = ((Integer) obj2).intValue();
                        if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-693099887, iIntValue, -1, "com.android.systemui.notifications.ui.composable.row.ComposableSingletons$BundleHeaderGutsKt.lambda$-693099887.<anonymous> (BundleHeaderGuts.kt:157)");
                            }
                            IconKt.m1372Iconww6aTOc(CheckKt.getCheck(Icons.INSTANCE.getDefault()), (String) null, SizeKt.m504size3ABfNKs(Modifier.Companion, SwitchDefaults.INSTANCE.m1663getIconSizeD9Ej5fM()), 0L, composer, 48, 8);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        } else {
                            composer.skipToGroupEnd();
                        }
                        break;
                    default:
                        Composer composer2 = (Composer) obj;
                        int iIntValue2 = ((Integer) obj2).intValue();
                        if (composer2.shouldExecute((iIntValue2 & 3) != 2, iIntValue2 & 1)) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1338213656, iIntValue2, -1, "com.android.systemui.notifications.ui.composable.row.ComposableSingletons$BundleHeaderGutsKt.lambda$-1338213656.<anonymous> (BundleHeaderGuts.kt:165)");
                            }
                            IconKt.m1372Iconww6aTOc(CloseKt.getClose(Icons.INSTANCE.getDefault()), (String) null, SizeKt.m504size3ABfNKs(Modifier.Companion, SwitchDefaults.INSTANCE.m1663getIconSizeD9Ej5fM()), 0L, composer2, 48, 8);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        } else {
                            composer2.skipToGroupEnd();
                        }
                        break;
                }
                return Unit.INSTANCE;
            }
        });
    }

    /* renamed from: getLambda$-1338213656$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core, reason: not valid java name */
    public final Function2 m6162x413f4231() {
        return f89lambda$1338213656;
    }

    /* renamed from: getLambda$-693099887$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core, reason: not valid java name */
    public final Function2 m6163xc91b84f0() {
        return f90lambda$693099887;
    }
}
