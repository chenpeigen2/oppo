package com.oplus.systemui.qs.helper;

import android.content.DialogInterface;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class UserSwitcherControllerHelper$$ExternalSyntheticLambda2 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ UserSwitcherControllerHelper f$0;

    public /* synthetic */ UserSwitcherControllerHelper$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        int i = this.$r8$classId;
        UserSwitcherControllerHelper userSwitcherControllerHelper = this.f$0;
        switch (i) {
            case 0:
                userSwitcherControllerHelper.mUserInteractor.refreshUsers();
                break;
            case 1:
                userSwitcherControllerHelper.mUserInteractor.refreshUsers();
                break;
            default:
                userSwitcherControllerHelper.mUserInteractor.refreshUsers();
                break;
        }
    }
}
