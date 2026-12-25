package com.android.systemui.user;

import android.app.Dialog;
import android.window.OnBackInvokedCallback;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class CreateUserActivity$$ExternalSyntheticLambda3 implements OnBackInvokedCallback {
    public /* synthetic */ CreateUserActivity f$0;

    @Override // android.window.OnBackInvokedCallback
    public final void onBackInvoked() {
        CreateUserActivity createUserActivity = this.f$0;
        int i = CreateUserActivity.$r8$clinit;
        Dialog dialog = createUserActivity.mSetupUserDialog;
        if (dialog != null) {
            dialog.dismiss();
        }
        createUserActivity.finish();
    }
}
