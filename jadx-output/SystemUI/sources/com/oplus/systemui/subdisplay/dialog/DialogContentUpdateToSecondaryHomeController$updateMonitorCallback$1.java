package com.oplus.systemui.subdisplay.dialog;

import android.os.UserHandle;
import com.android.keyguard.KeyguardUpdateMonitorCallback;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class DialogContentUpdateToSecondaryHomeController$updateMonitorCallback$1 extends KeyguardUpdateMonitorCallback {
    public /* synthetic */ DialogContentUpdateToSecondaryHomeController this$0;

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onUserSwitchComplete(int i) {
        DialogContentUpdateToSecondaryHomeController dialogContentUpdateToSecondaryHomeController = this.this$0;
        dialogContentUpdateToSecondaryHomeController.userContext = dialogContentUpdateToSecondaryHomeController.context.createContextAsUser(new UserHandle(i), 0);
    }
}
