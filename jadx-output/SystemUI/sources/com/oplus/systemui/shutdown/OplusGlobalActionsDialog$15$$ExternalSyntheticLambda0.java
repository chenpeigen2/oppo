package com.oplus.systemui.shutdown;

import android.view.WindowManager;
import com.oplus.systemui.shutdown.OplusGlobalActionsDialog;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusGlobalActionsDialog$15$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusGlobalActionsDialog.AnonymousClass15 f$0;

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        OplusGlobalActionsDialog.AnonymousClass15 anonymousClass15 = this.f$0;
        switch (i) {
            case 0:
                OplusGlobalActionsDialog oplusGlobalActionsDialog = anonymousClass15.this$0;
                OplusGlobalActionsDialog.ActionsDialog actionsDialog = oplusGlobalActionsDialog.mDialog;
                if (actionsDialog != null && actionsDialog.getWindow() != null) {
                    WindowManager.LayoutParams attributes = oplusGlobalActionsDialog.mDialog.getWindow().getAttributes();
                    attributes.screenOrientation = 3;
                    oplusGlobalActionsDialog.mDialog.getWindow().setAttributes(attributes);
                    break;
                }
                break;
            default:
                OplusGlobalActionsDialog oplusGlobalActionsDialog2 = anonymousClass15.this$0;
                OplusGlobalActionsDialog.ActionsDialog actionsDialog2 = oplusGlobalActionsDialog2.mDialog;
                if (actionsDialog2 != null && actionsDialog2.getWindow() != null) {
                    WindowManager.LayoutParams attributes2 = oplusGlobalActionsDialog2.mDialog.getWindow().getAttributes();
                    attributes2.screenOrientation = 1;
                    oplusGlobalActionsDialog2.mDialog.getWindow().setAttributes(attributes2);
                    break;
                }
                break;
        }
    }
}
