package com.oplus.systemui.qs.helper;

import androidx.appcompat.app.AlertDialog;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class UserSwitcherControllerHelper$$ExternalSyntheticLambda22 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ UserSwitcherControllerHelper f$0;

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        UserSwitcherControllerHelper userSwitcherControllerHelper = this.f$0;
        switch (i) {
            case 0:
                Runnable runnable = userSwitcherControllerHelper.mEndClosingListener;
                if (runnable != null) {
                    runnable.run();
                    userSwitcherControllerHelper.mEndClosingListener = null;
                    break;
                }
                break;
            default:
                AlertDialog alertDialog = userSwitcherControllerHelper.mUserCreatingDialog;
                if (alertDialog != null && alertDialog.isShowing()) {
                    userSwitcherControllerHelper.mUserCreatingDialog.dismiss();
                    userSwitcherControllerHelper.mUserCreatingDialog = null;
                    break;
                }
                break;
        }
    }
}
