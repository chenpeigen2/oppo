package com.oplus.systemui.shutdown;

import com.android.systemui.MultiListLayout;
import com.oplus.systemui.shutdown.OplusGlobalActionsDialog;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusGlobalActionsDialog$ActionsDialog$$ExternalSyntheticLambda3 implements MultiListLayout.RotationListener {
    public /* synthetic */ OplusGlobalActionsDialog.ActionsDialog f$0;

    @Override // com.android.systemui.MultiListLayout.RotationListener
    public final void onRotate() {
        OplusGlobalActionsDialog.ActionsDialog actionsDialog = this.f$0;
        if (actionsDialog.mShowing) {
            actionsDialog.mOnRotateCallback.run();
            actionsDialog.refreshDialog();
        }
    }
}
