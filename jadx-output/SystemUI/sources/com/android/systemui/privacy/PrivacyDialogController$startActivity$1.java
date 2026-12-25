package com.android.systemui.privacy;

import android.app.ActivityManager;
import android.app.Dialog;
import com.android.systemui.plugins.ActivityStarter;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class PrivacyDialogController$startActivity$1 implements ActivityStarter.Callback {
    public /* synthetic */ PrivacyDialogController this$0;

    @Override // com.android.systemui.plugins.ActivityStarter.Callback
    public final void onActivityStarted(int i) {
        boolean zIsStartResultSuccessful = ActivityManager.isStartResultSuccessful(i);
        PrivacyDialogController privacyDialogController = this.this$0;
        if (zIsStartResultSuccessful) {
            privacyDialogController.dismissDialog();
            return;
        }
        Dialog dialog = privacyDialogController.dialog;
        if (dialog != null) {
            dialog.show();
        }
    }
}
