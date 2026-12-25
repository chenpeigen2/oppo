package androidx.compose.foundation.text.contextmenu.internal;

import androidx.compose.foundation.text.contextmenu.data.TextContextMenuSession;
import androidx.compose.foundation.text.contextmenu.provider.TextContextMenuDataProvider;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.android.wm.shell.transition.Transitions;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function5;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ComposableSingletons$DefaultTextContextMenuDropdownProvider_androidKt {
    public static final ComposableSingletons$DefaultTextContextMenuDropdownProvider_androidKt INSTANCE = new ComposableSingletons$DefaultTextContextMenuDropdownProvider_androidKt();

    /* renamed from: lambda$-1357803046, reason: not valid java name */
    private static Function5 f4lambda$1357803046;
    private static Function5 lambda$129995601;
    private static Function5 lambda$636288403;

    static {
        final int i = 0;
        lambda$129995601 = ComposableLambdaKt.composableLambdaInstance(129995601, false, new Function5() { // from class: androidx.compose.foundation.text.contextmenu.internal.ComposableSingletons$DefaultTextContextMenuDropdownProvider_androidKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function5
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
                int i2;
                int i3;
                int i4;
                TextContextMenuSession textContextMenuSession = (TextContextMenuSession) obj;
                TextContextMenuDataProvider textContextMenuDataProvider = (TextContextMenuDataProvider) obj2;
                Function0 function0 = (Function0) obj3;
                Composer composer = (Composer) obj4;
                Integer num = (Integer) obj5;
                switch (i) {
                    case 0:
                        int iIntValue = num.intValue();
                        if ((iIntValue & 6) == 0) {
                            i2 = iIntValue | ((iIntValue & 8) == 0 ? composer.changed(textContextMenuSession) : composer.changedInstance(textContextMenuSession) ? 4 : 2);
                        } else {
                            i2 = iIntValue;
                        }
                        if ((iIntValue & 48) == 0) {
                            i2 |= (iIntValue & 64) == 0 ? composer.changed(textContextMenuDataProvider) : composer.changedInstance(textContextMenuDataProvider) ? 32 : 16;
                        }
                        if ((iIntValue & 384) == 0) {
                            i2 |= composer.changedInstance(function0) ? 256 : 128;
                        }
                        if (composer.shouldExecute((i2 & 1171) != 1170, i2 & 1)) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(129995601, i2, -1, "androidx.compose.foundation.text.contextmenu.internal.ComposableSingletons$DefaultTextContextMenuDropdownProvider_androidKt.lambda$129995601.<anonymous> (DefaultTextContextMenuDropdownProvider.android.kt:75)");
                            }
                            DefaultTextContextMenuDropdownProvider_androidKt.OpenContextMenu(textContextMenuSession, textContextMenuDataProvider, function0, composer, i2 & Transitions.TRANSIT_END_RECENTS_TRANSITION);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        } else {
                            composer.skipToGroupEnd();
                        }
                        break;
                    case 1:
                        int iIntValue2 = num.intValue();
                        if ((iIntValue2 & 6) == 0) {
                            i3 = iIntValue2 | ((iIntValue2 & 8) == 0 ? composer.changed(textContextMenuSession) : composer.changedInstance(textContextMenuSession) ? 4 : 2);
                        } else {
                            i3 = iIntValue2;
                        }
                        if ((iIntValue2 & 48) == 0) {
                            i3 |= (iIntValue2 & 64) == 0 ? composer.changed(textContextMenuDataProvider) : composer.changedInstance(textContextMenuDataProvider) ? 32 : 16;
                        }
                        if ((iIntValue2 & 384) == 0) {
                            i3 |= composer.changedInstance(function0) ? 256 : 128;
                        }
                        if (composer.shouldExecute((i3 & 1171) != 1170, i3 & 1)) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(636288403, i3, -1, "androidx.compose.foundation.text.contextmenu.internal.ComposableSingletons$DefaultTextContextMenuDropdownProvider_androidKt.lambda$636288403.<anonymous> (DefaultTextContextMenuDropdownProvider.android.kt:90)");
                            }
                            DefaultTextContextMenuDropdownProvider_androidKt.OpenContextMenu(textContextMenuSession, textContextMenuDataProvider, function0, composer, i3 & Transitions.TRANSIT_END_RECENTS_TRANSITION);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        } else {
                            composer.skipToGroupEnd();
                        }
                        break;
                    default:
                        int iIntValue3 = num.intValue();
                        if ((iIntValue3 & 6) == 0) {
                            i4 = iIntValue3 | ((iIntValue3 & 8) == 0 ? composer.changed(textContextMenuSession) : composer.changedInstance(textContextMenuSession) ? 4 : 2);
                        } else {
                            i4 = iIntValue3;
                        }
                        if ((iIntValue3 & 48) == 0) {
                            i4 |= (iIntValue3 & 64) == 0 ? composer.changed(textContextMenuDataProvider) : composer.changedInstance(textContextMenuDataProvider) ? 32 : 16;
                        }
                        if ((iIntValue3 & 384) == 0) {
                            i4 |= composer.changedInstance(function0) ? 256 : 128;
                        }
                        if (composer.shouldExecute((i4 & 1171) != 1170, i4 & 1)) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1357803046, i4, -1, "androidx.compose.foundation.text.contextmenu.internal.ComposableSingletons$DefaultTextContextMenuDropdownProvider_androidKt.lambda$-1357803046.<anonymous> (DefaultTextContextMenuDropdownProvider.android.kt:99)");
                            }
                            DefaultTextContextMenuDropdownProvider_androidKt.OpenContextMenu(textContextMenuSession, textContextMenuDataProvider, function0, composer, i4 & Transitions.TRANSIT_END_RECENTS_TRANSITION);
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
        lambda$636288403 = ComposableLambdaKt.composableLambdaInstance(636288403, false, new Function5() { // from class: androidx.compose.foundation.text.contextmenu.internal.ComposableSingletons$DefaultTextContextMenuDropdownProvider_androidKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function5
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
                int i22;
                int i3;
                int i4;
                TextContextMenuSession textContextMenuSession = (TextContextMenuSession) obj;
                TextContextMenuDataProvider textContextMenuDataProvider = (TextContextMenuDataProvider) obj2;
                Function0 function0 = (Function0) obj3;
                Composer composer = (Composer) obj4;
                Integer num = (Integer) obj5;
                switch (i2) {
                    case 0:
                        int iIntValue = num.intValue();
                        if ((iIntValue & 6) == 0) {
                            i22 = iIntValue | ((iIntValue & 8) == 0 ? composer.changed(textContextMenuSession) : composer.changedInstance(textContextMenuSession) ? 4 : 2);
                        } else {
                            i22 = iIntValue;
                        }
                        if ((iIntValue & 48) == 0) {
                            i22 |= (iIntValue & 64) == 0 ? composer.changed(textContextMenuDataProvider) : composer.changedInstance(textContextMenuDataProvider) ? 32 : 16;
                        }
                        if ((iIntValue & 384) == 0) {
                            i22 |= composer.changedInstance(function0) ? 256 : 128;
                        }
                        if (composer.shouldExecute((i22 & 1171) != 1170, i22 & 1)) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(129995601, i22, -1, "androidx.compose.foundation.text.contextmenu.internal.ComposableSingletons$DefaultTextContextMenuDropdownProvider_androidKt.lambda$129995601.<anonymous> (DefaultTextContextMenuDropdownProvider.android.kt:75)");
                            }
                            DefaultTextContextMenuDropdownProvider_androidKt.OpenContextMenu(textContextMenuSession, textContextMenuDataProvider, function0, composer, i22 & Transitions.TRANSIT_END_RECENTS_TRANSITION);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        } else {
                            composer.skipToGroupEnd();
                        }
                        break;
                    case 1:
                        int iIntValue2 = num.intValue();
                        if ((iIntValue2 & 6) == 0) {
                            i3 = iIntValue2 | ((iIntValue2 & 8) == 0 ? composer.changed(textContextMenuSession) : composer.changedInstance(textContextMenuSession) ? 4 : 2);
                        } else {
                            i3 = iIntValue2;
                        }
                        if ((iIntValue2 & 48) == 0) {
                            i3 |= (iIntValue2 & 64) == 0 ? composer.changed(textContextMenuDataProvider) : composer.changedInstance(textContextMenuDataProvider) ? 32 : 16;
                        }
                        if ((iIntValue2 & 384) == 0) {
                            i3 |= composer.changedInstance(function0) ? 256 : 128;
                        }
                        if (composer.shouldExecute((i3 & 1171) != 1170, i3 & 1)) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(636288403, i3, -1, "androidx.compose.foundation.text.contextmenu.internal.ComposableSingletons$DefaultTextContextMenuDropdownProvider_androidKt.lambda$636288403.<anonymous> (DefaultTextContextMenuDropdownProvider.android.kt:90)");
                            }
                            DefaultTextContextMenuDropdownProvider_androidKt.OpenContextMenu(textContextMenuSession, textContextMenuDataProvider, function0, composer, i3 & Transitions.TRANSIT_END_RECENTS_TRANSITION);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        } else {
                            composer.skipToGroupEnd();
                        }
                        break;
                    default:
                        int iIntValue3 = num.intValue();
                        if ((iIntValue3 & 6) == 0) {
                            i4 = iIntValue3 | ((iIntValue3 & 8) == 0 ? composer.changed(textContextMenuSession) : composer.changedInstance(textContextMenuSession) ? 4 : 2);
                        } else {
                            i4 = iIntValue3;
                        }
                        if ((iIntValue3 & 48) == 0) {
                            i4 |= (iIntValue3 & 64) == 0 ? composer.changed(textContextMenuDataProvider) : composer.changedInstance(textContextMenuDataProvider) ? 32 : 16;
                        }
                        if ((iIntValue3 & 384) == 0) {
                            i4 |= composer.changedInstance(function0) ? 256 : 128;
                        }
                        if (composer.shouldExecute((i4 & 1171) != 1170, i4 & 1)) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1357803046, i4, -1, "androidx.compose.foundation.text.contextmenu.internal.ComposableSingletons$DefaultTextContextMenuDropdownProvider_androidKt.lambda$-1357803046.<anonymous> (DefaultTextContextMenuDropdownProvider.android.kt:99)");
                            }
                            DefaultTextContextMenuDropdownProvider_androidKt.OpenContextMenu(textContextMenuSession, textContextMenuDataProvider, function0, composer, i4 & Transitions.TRANSIT_END_RECENTS_TRANSITION);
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
        final int i3 = 2;
        f4lambda$1357803046 = ComposableLambdaKt.composableLambdaInstance(-1357803046, false, new Function5() { // from class: androidx.compose.foundation.text.contextmenu.internal.ComposableSingletons$DefaultTextContextMenuDropdownProvider_androidKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function5
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
                int i22;
                int i32;
                int i4;
                TextContextMenuSession textContextMenuSession = (TextContextMenuSession) obj;
                TextContextMenuDataProvider textContextMenuDataProvider = (TextContextMenuDataProvider) obj2;
                Function0 function0 = (Function0) obj3;
                Composer composer = (Composer) obj4;
                Integer num = (Integer) obj5;
                switch (i3) {
                    case 0:
                        int iIntValue = num.intValue();
                        if ((iIntValue & 6) == 0) {
                            i22 = iIntValue | ((iIntValue & 8) == 0 ? composer.changed(textContextMenuSession) : composer.changedInstance(textContextMenuSession) ? 4 : 2);
                        } else {
                            i22 = iIntValue;
                        }
                        if ((iIntValue & 48) == 0) {
                            i22 |= (iIntValue & 64) == 0 ? composer.changed(textContextMenuDataProvider) : composer.changedInstance(textContextMenuDataProvider) ? 32 : 16;
                        }
                        if ((iIntValue & 384) == 0) {
                            i22 |= composer.changedInstance(function0) ? 256 : 128;
                        }
                        if (composer.shouldExecute((i22 & 1171) != 1170, i22 & 1)) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(129995601, i22, -1, "androidx.compose.foundation.text.contextmenu.internal.ComposableSingletons$DefaultTextContextMenuDropdownProvider_androidKt.lambda$129995601.<anonymous> (DefaultTextContextMenuDropdownProvider.android.kt:75)");
                            }
                            DefaultTextContextMenuDropdownProvider_androidKt.OpenContextMenu(textContextMenuSession, textContextMenuDataProvider, function0, composer, i22 & Transitions.TRANSIT_END_RECENTS_TRANSITION);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        } else {
                            composer.skipToGroupEnd();
                        }
                        break;
                    case 1:
                        int iIntValue2 = num.intValue();
                        if ((iIntValue2 & 6) == 0) {
                            i32 = iIntValue2 | ((iIntValue2 & 8) == 0 ? composer.changed(textContextMenuSession) : composer.changedInstance(textContextMenuSession) ? 4 : 2);
                        } else {
                            i32 = iIntValue2;
                        }
                        if ((iIntValue2 & 48) == 0) {
                            i32 |= (iIntValue2 & 64) == 0 ? composer.changed(textContextMenuDataProvider) : composer.changedInstance(textContextMenuDataProvider) ? 32 : 16;
                        }
                        if ((iIntValue2 & 384) == 0) {
                            i32 |= composer.changedInstance(function0) ? 256 : 128;
                        }
                        if (composer.shouldExecute((i32 & 1171) != 1170, i32 & 1)) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(636288403, i32, -1, "androidx.compose.foundation.text.contextmenu.internal.ComposableSingletons$DefaultTextContextMenuDropdownProvider_androidKt.lambda$636288403.<anonymous> (DefaultTextContextMenuDropdownProvider.android.kt:90)");
                            }
                            DefaultTextContextMenuDropdownProvider_androidKt.OpenContextMenu(textContextMenuSession, textContextMenuDataProvider, function0, composer, i32 & Transitions.TRANSIT_END_RECENTS_TRANSITION);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        } else {
                            composer.skipToGroupEnd();
                        }
                        break;
                    default:
                        int iIntValue3 = num.intValue();
                        if ((iIntValue3 & 6) == 0) {
                            i4 = iIntValue3 | ((iIntValue3 & 8) == 0 ? composer.changed(textContextMenuSession) : composer.changedInstance(textContextMenuSession) ? 4 : 2);
                        } else {
                            i4 = iIntValue3;
                        }
                        if ((iIntValue3 & 48) == 0) {
                            i4 |= (iIntValue3 & 64) == 0 ? composer.changed(textContextMenuDataProvider) : composer.changedInstance(textContextMenuDataProvider) ? 32 : 16;
                        }
                        if ((iIntValue3 & 384) == 0) {
                            i4 |= composer.changedInstance(function0) ? 256 : 128;
                        }
                        if (composer.shouldExecute((i4 & 1171) != 1170, i4 & 1)) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1357803046, i4, -1, "androidx.compose.foundation.text.contextmenu.internal.ComposableSingletons$DefaultTextContextMenuDropdownProvider_androidKt.lambda$-1357803046.<anonymous> (DefaultTextContextMenuDropdownProvider.android.kt:99)");
                            }
                            DefaultTextContextMenuDropdownProvider_androidKt.OpenContextMenu(textContextMenuSession, textContextMenuDataProvider, function0, composer, i4 & Transitions.TRANSIT_END_RECENTS_TRANSITION);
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

    /* renamed from: getLambda$-1357803046$foundation, reason: not valid java name */
    public final Function5 m792getLambda$1357803046$foundation() {
        return f4lambda$1357803046;
    }

    public final Function5 getLambda$129995601$foundation() {
        return lambda$129995601;
    }

    public final Function5 getLambda$636288403$foundation() {
        return lambda$636288403;
    }
}
