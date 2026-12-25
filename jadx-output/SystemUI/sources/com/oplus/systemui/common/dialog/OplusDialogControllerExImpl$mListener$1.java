package com.oplus.systemui.common.dialog;

import android.app.Dialog;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusDialogControllerExImpl$mListener$1 extends KeyguardUpdateMonitorCallback {
    public /* synthetic */ OplusDialogControllerExImpl this$0;

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onOplusDeviceCaseStateChanged(int i) {
        OplusDialogControllerExImpl oplusDialogControllerExImpl = this.this$0;
        Dialog dialog = oplusDialogControllerExImpl.mDialog;
        LogUtil.i$default(LogUtil.TAG_QS, "OplusDialogControllerExImpl", "[onOplusDeviceCaseStateChanged] :state= " + i + ", isShowing=" + (dialog != null ? Boolean.valueOf(dialog.isShowing()) : null), null, 8);
        if (i == 1) {
            oplusDialogControllerExImpl.dismissDialog();
        }
    }
}
