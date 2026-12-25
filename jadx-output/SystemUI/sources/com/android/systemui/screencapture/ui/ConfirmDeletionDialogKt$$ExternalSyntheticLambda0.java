package com.android.systemui.screencapture.ui;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import com.android.compose.PlatformButtonsKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ConfirmDeletionDialogKt$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Function0 f$0;

    public /* synthetic */ ConfirmDeletionDialogKt$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                Function0 function0 = this.f$0;
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(690374241, iIntValue, -1, "com.android.systemui.screencapture.ui.ConfirmDeletionDialogContent.<anonymous> (ConfirmDeletionDialog.kt:91)");
                    }
                    PlatformButtonsKt.PlatformButton(function0, null, false, null, null, null, ComposableSingletons$ConfirmDeletionDialogKt.INSTANCE.getLambda$2041274145$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(), composer, 1572864, 62);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer.skipToGroupEnd();
                }
                break;
            default:
                Function0 function02 = this.f$0;
                Composer composer2 = (Composer) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (composer2.shouldExecute((iIntValue2 & 3) != 2, iIntValue2 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(700144802, iIntValue2, -1, "com.android.systemui.screencapture.ui.ConfirmDeletionDialogContent.<anonymous> (ConfirmDeletionDialog.kt:96)");
                    }
                    PlatformButtonsKt.PlatformTextButton(function02, null, false, null, ComposableSingletons$ConfirmDeletionDialogKt.INSTANCE.getLambda$1355876013$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(), composer2, 24576, 14);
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
}
