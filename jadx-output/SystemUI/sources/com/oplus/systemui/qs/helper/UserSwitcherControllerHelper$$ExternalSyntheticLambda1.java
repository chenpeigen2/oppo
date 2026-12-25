package com.oplus.systemui.qs.helper;

import android.content.DialogInterface;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class UserSwitcherControllerHelper$$ExternalSyntheticLambda1 implements DialogInterface.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ UserSwitcherControllerHelper f$0;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        int i2 = this.$r8$classId;
        UserSwitcherControllerHelper userSwitcherControllerHelper = this.f$0;
        switch (i2) {
            case 0:
                userSwitcherControllerHelper.mConfirmSwitchToNewUserDialog.cancel();
                break;
            case 1:
                userSwitcherControllerHelper.mExitGuestDialog.cancel();
                break;
            case 2:
                userSwitcherControllerHelper.mNewSessionDialog.cancel();
                break;
            case 3:
                userSwitcherControllerHelper.mSetUpUserDialog.cancel();
                break;
            case 4:
                userSwitcherControllerHelper.mUserOperationExceptionDialog.dismiss();
                break;
            case 5:
                userSwitcherControllerHelper.mUserOperationExceptionDialog.cancel();
                break;
            case 6:
                userSwitcherControllerHelper.mConfirmSwitchToGuestDialog.cancel();
                break;
            default:
                userSwitcherControllerHelper.mAddUserDialog.cancel();
                break;
        }
    }
}
