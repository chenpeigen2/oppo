package com.android.systemui.notifications.ui.composable;

import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.FilterListKt;
import androidx.compose.material3.IconKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.unit.Dp;
import com.android.systemui.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ComposableSingletons$NotificationsKt {
    public static final ComposableSingletons$NotificationsKt INSTANCE = new ComposableSingletons$NotificationsKt();

    /* renamed from: lambda$-1399970507, reason: not valid java name */
    private static Function3 f88lambda$1399970507;
    private static Function3 lambda$1131428998;
    private static Function3 lambda$454603682;

    static {
        final int i = 0;
        lambda$1131428998 = ComposableLambdaKt.composableLambdaInstance(1131428998, false, new Function3() { // from class: com.android.systemui.notifications.ui.composable.ComposableSingletons$NotificationsKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                switch (i) {
                    case 0:
                        Composer composer = (Composer) obj2;
                        int iIntValue = ((Integer) obj3).intValue();
                        if (composer.shouldExecute((iIntValue & 17) != 16, iIntValue & 1)) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1131428998, iIntValue, -1, "com.android.systemui.notifications.ui.composable.ComposableSingletons$NotificationsKt.lambda$1131428998.<anonymous> (Notifications.kt:221)");
                            }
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
                                ComposerKt.traceEventStart(454603682, iIntValue2, -1, "com.android.systemui.notifications.ui.composable.ComposableSingletons$NotificationsKt.lambda$454603682.<anonymous> (Notifications.kt:312)");
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        } else {
                            composer2.skipToGroupEnd();
                        }
                        break;
                    default:
                        Composer composer3 = (Composer) obj2;
                        int iIntValue3 = ((Integer) obj3).intValue();
                        if (composer3.shouldExecute((iIntValue3 & 17) != 16, iIntValue3 & 1)) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1399970507, iIntValue3, -1, "com.android.systemui.notifications.ui.composable.ComposableSingletons$NotificationsKt.lambda$-1399970507.<anonymous> (Notifications.kt:694)");
                            }
                            IconKt.m1372Iconww6aTOc(FilterListKt.getFilterList(Icons.Filled.INSTANCE), StringResources_androidKt.stringResource(R.string.notification_rules_activity_title, composer3, 0), SizeKt.m504size3ABfNKs(Modifier.Companion, Dp.m4514constructorimpl(18.0f)), 0L, composer3, 384, 8);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        } else {
                            composer3.skipToGroupEnd();
                        }
                        break;
                }
                return Unit.INSTANCE;
            }
        });
        final int i2 = 1;
        lambda$454603682 = ComposableLambdaKt.composableLambdaInstance(454603682, false, new Function3() { // from class: com.android.systemui.notifications.ui.composable.ComposableSingletons$NotificationsKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                switch (i2) {
                    case 0:
                        Composer composer = (Composer) obj2;
                        int iIntValue = ((Integer) obj3).intValue();
                        if (composer.shouldExecute((iIntValue & 17) != 16, iIntValue & 1)) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1131428998, iIntValue, -1, "com.android.systemui.notifications.ui.composable.ComposableSingletons$NotificationsKt.lambda$1131428998.<anonymous> (Notifications.kt:221)");
                            }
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
                                ComposerKt.traceEventStart(454603682, iIntValue2, -1, "com.android.systemui.notifications.ui.composable.ComposableSingletons$NotificationsKt.lambda$454603682.<anonymous> (Notifications.kt:312)");
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        } else {
                            composer2.skipToGroupEnd();
                        }
                        break;
                    default:
                        Composer composer3 = (Composer) obj2;
                        int iIntValue3 = ((Integer) obj3).intValue();
                        if (composer3.shouldExecute((iIntValue3 & 17) != 16, iIntValue3 & 1)) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1399970507, iIntValue3, -1, "com.android.systemui.notifications.ui.composable.ComposableSingletons$NotificationsKt.lambda$-1399970507.<anonymous> (Notifications.kt:694)");
                            }
                            IconKt.m1372Iconww6aTOc(FilterListKt.getFilterList(Icons.Filled.INSTANCE), StringResources_androidKt.stringResource(R.string.notification_rules_activity_title, composer3, 0), SizeKt.m504size3ABfNKs(Modifier.Companion, Dp.m4514constructorimpl(18.0f)), 0L, composer3, 384, 8);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        } else {
                            composer3.skipToGroupEnd();
                        }
                        break;
                }
                return Unit.INSTANCE;
            }
        });
        final int i3 = 2;
        f88lambda$1399970507 = ComposableLambdaKt.composableLambdaInstance(-1399970507, false, new Function3() { // from class: com.android.systemui.notifications.ui.composable.ComposableSingletons$NotificationsKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                switch (i3) {
                    case 0:
                        Composer composer = (Composer) obj2;
                        int iIntValue = ((Integer) obj3).intValue();
                        if (composer.shouldExecute((iIntValue & 17) != 16, iIntValue & 1)) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1131428998, iIntValue, -1, "com.android.systemui.notifications.ui.composable.ComposableSingletons$NotificationsKt.lambda$1131428998.<anonymous> (Notifications.kt:221)");
                            }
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
                                ComposerKt.traceEventStart(454603682, iIntValue2, -1, "com.android.systemui.notifications.ui.composable.ComposableSingletons$NotificationsKt.lambda$454603682.<anonymous> (Notifications.kt:312)");
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        } else {
                            composer2.skipToGroupEnd();
                        }
                        break;
                    default:
                        Composer composer3 = (Composer) obj2;
                        int iIntValue3 = ((Integer) obj3).intValue();
                        if (composer3.shouldExecute((iIntValue3 & 17) != 16, iIntValue3 & 1)) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1399970507, iIntValue3, -1, "com.android.systemui.notifications.ui.composable.ComposableSingletons$NotificationsKt.lambda$-1399970507.<anonymous> (Notifications.kt:694)");
                            }
                            IconKt.m1372Iconww6aTOc(FilterListKt.getFilterList(Icons.Filled.INSTANCE), StringResources_androidKt.stringResource(R.string.notification_rules_activity_title, composer3, 0), SizeKt.m504size3ABfNKs(Modifier.Companion, Dp.m4514constructorimpl(18.0f)), 0L, composer3, 384, 8);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        } else {
                            composer3.skipToGroupEnd();
                        }
                        break;
                }
                return Unit.INSTANCE;
            }
        });
    }

    /* renamed from: getLambda$-1399970507$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core, reason: not valid java name */
    public final Function3 m6150xfa1f8f() {
        return f88lambda$1399970507;
    }

    public final Function3 getLambda$1131428998$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() {
        return lambda$1131428998;
    }

    public final Function3 getLambda$454603682$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() {
        return lambda$454603682;
    }
}
