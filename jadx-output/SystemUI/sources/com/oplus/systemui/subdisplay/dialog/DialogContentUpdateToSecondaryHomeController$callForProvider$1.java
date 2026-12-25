package com.oplus.systemui.subdisplay.dialog;

import android.os.Bundle;
import android.os.RemoteException;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class DialogContentUpdateToSecondaryHomeController$callForProvider$1 implements Runnable {
    public /* synthetic */ String $name;
    public /* synthetic */ boolean $show;
    public /* synthetic */ DialogContentUpdateToSecondaryHomeController this$0;

    @Override // java.lang.Runnable
    public final void run() {
        Bundle bundle = new Bundle();
        LogUtil.i$default(LogUtil.TAG_STATUSBAR, "DialogContentUpdateToSecondaryHomeController", KeyguardLogger$$ExternalSyntheticOutline0.m("updateDialogContent  name :  ", this.$name, "show: ", this.$show), null, 8);
        bundle.putString("sysui_state_dialog_name", this.$name);
        bundle.putBoolean("dialog_showing", this.$show);
        try {
            this.this$0.userContext.getContentResolver().call(DialogContentUpdateToSecondaryHomeController.DIALOG_PROVIDER_URI, "dialog_update", (String) null, bundle);
        } catch (RemoteException e) {
            LogUtil.e$default(LogUtil.TAG_STATUSBAR, "DialogContentUpdateToSecondaryHomeController", FileProvider$$ExternalSyntheticOutline0.m("call RemoteException: ", e.getMessage()), null, 8);
        } catch (IllegalArgumentException e2) {
            LogUtil.e$default(LogUtil.TAG_STATUSBAR, "DialogContentUpdateToSecondaryHomeController", FileProvider$$ExternalSyntheticOutline0.m("call IllegalArgumentException: ", e2.getMessage()), null, 8);
        }
    }
}
