package com.android.systemui.volume.panel.component.bottombar.ui;

import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.res.StringResources_androidKt;
import com.android.systemui.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class ComposableSingletons$BottomBarComponentKt {
    public static final ComposableSingletons$BottomBarComponentKt INSTANCE = new ComposableSingletons$BottomBarComponentKt();
    private static Function3 lambda$3420420;
    private static Function3 lambda$714543523;

    static {
        final int i = 0;
        lambda$714543523 = ComposableLambdaKt.composableLambdaInstance(714543523, false, new Function3() { // from class: com.android.systemui.volume.panel.component.bottombar.ui.ComposableSingletons$BottomBarComponentKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                switch (i) {
                    case 0:
                        Composer composer = (Composer) obj2;
                        int iIntValue = ((Integer) obj3).intValue();
                        if (composer.shouldExecute((iIntValue & 17) != 16, iIntValue & 1)) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(714543523, iIntValue, -1, "com.android.systemui.volume.panel.component.bottombar.ui.ComposableSingletons$BottomBarComponentKt.lambda$714543523.<anonymous> (BottomBarComponent.kt:53)");
                            }
                            TextKt.m1734TextNvy7gAk(StringResources_androidKt.stringResource(R.string.volume_panel_dialog_settings_button, composer, 0), null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 262142);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        } else {
                            composer.skipToGroupEnd();
                        }
                        break;
                    default:
                        Composer composer2 = (Composer) obj2;
                        int iIntValue2 = ((Integer) obj3).intValue();
                        if (composer2.shouldExecute((iIntValue2 & 17) != 16, iIntValue2 & 1)) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(3420420, iIntValue2, -1, "com.android.systemui.volume.panel.component.bottombar.ui.ComposableSingletons$BottomBarComponentKt.lambda$3420420.<anonymous> (BottomBarComponent.kt:56)");
                            }
                            TextKt.m1734TextNvy7gAk(StringResources_androidKt.stringResource(R.string.inline_done_button, composer2, 0), null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer2, 0, 0, 262142);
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
        lambda$3420420 = ComposableLambdaKt.composableLambdaInstance(3420420, false, new Function3() { // from class: com.android.systemui.volume.panel.component.bottombar.ui.ComposableSingletons$BottomBarComponentKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                switch (i2) {
                    case 0:
                        Composer composer = (Composer) obj2;
                        int iIntValue = ((Integer) obj3).intValue();
                        if (composer.shouldExecute((iIntValue & 17) != 16, iIntValue & 1)) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(714543523, iIntValue, -1, "com.android.systemui.volume.panel.component.bottombar.ui.ComposableSingletons$BottomBarComponentKt.lambda$714543523.<anonymous> (BottomBarComponent.kt:53)");
                            }
                            TextKt.m1734TextNvy7gAk(StringResources_androidKt.stringResource(R.string.volume_panel_dialog_settings_button, composer, 0), null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 262142);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        } else {
                            composer.skipToGroupEnd();
                        }
                        break;
                    default:
                        Composer composer2 = (Composer) obj2;
                        int iIntValue2 = ((Integer) obj3).intValue();
                        if (composer2.shouldExecute((iIntValue2 & 17) != 16, iIntValue2 & 1)) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(3420420, iIntValue2, -1, "com.android.systemui.volume.panel.component.bottombar.ui.ComposableSingletons$BottomBarComponentKt.lambda$3420420.<anonymous> (BottomBarComponent.kt:56)");
                            }
                            TextKt.m1734TextNvy7gAk(StringResources_androidKt.stringResource(R.string.inline_done_button, composer2, 0), null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer2, 0, 0, 262142);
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

    public final Function3 getLambda$3420420$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() {
        return lambda$3420420;
    }

    public final Function3 getLambda$714543523$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() {
        return lambda$714543523;
    }
}
