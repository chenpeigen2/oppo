package com.android.systemui.accessibility.keygesture.ui;

import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import com.android.systemui.accessibility.keygesture.shared.model.KeyGestureConfirmInfo;
import com.android.systemui.accessibility.keygesture.ui.KeyGestureDialogStartable;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class KeyGestureDialogStartable$$ExternalSyntheticLambda2 implements Function2 {
    public /* synthetic */ KeyGestureConfirmInfo f$0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        KeyGestureConfirmInfo keyGestureConfirmInfo = this.f$0;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        KeyGestureDialogStartable.Companion companion = KeyGestureDialogStartable.Companion;
        if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1731008138, iIntValue, -1, "com.android.systemui.accessibility.keygesture.ui.KeyGestureDialogStartable.createDialog.<anonymous>.<anonymous>.<anonymous> (KeyGestureDialogStartable.kt:274)");
            }
            TextKt.m1734TextNvy7gAk(keyGestureConfirmInfo.getTitle(), null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
