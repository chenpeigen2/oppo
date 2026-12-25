package com.android.systemui.screencapture.common.ui.compose;

import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.unit.Dp;
import com.android.systemui.common.ui.compose.IconKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class PostCaptureToastBarKt$$ExternalSyntheticLambda2 implements Function2 {
    public /* synthetic */ ActionButtonGroupItem f$0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ActionButtonGroupItem actionButtonGroupItem = this.f$0;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-374517552, iIntValue, -1, "com.android.systemui.screencapture.common.ui.compose.PostCaptureToastBar.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PostCaptureToastBar.kt:58)");
            }
            if (actionButtonGroupItem.getIcon() != null) {
                composer.startReplaceGroup(1072691211);
                IconKt.m5562IconFNF3uiM(actionButtonGroupItem.getIcon(), SizeKt.m504size3ABfNKs(Modifier.Companion, Dp.m4514constructorimpl(24.0f)), 0L, composer, 48, 4);
            } else {
                composer.startReplaceGroup(1070105842);
            }
            composer.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
