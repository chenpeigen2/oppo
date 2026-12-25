package com.android.settingslib.users;

import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class CreateUserDialogController$$ExternalSyntheticLambda1 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ CreateUserDialogController f$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.$r8$classId;
        CreateUserDialogController createUserDialogController = this.f$0;
        switch (i) {
            case 0:
                int i2 = createUserDialogController.mCurrentState;
                int i3 = i2 + 1;
                createUserDialogController.mCurrentState = i3;
                if (i3 == 1 && !createUserDialogController.mCanCreateAdminUser) {
                    createUserDialogController.mCurrentState = i2 + 2;
                }
                int i4 = createUserDialogController.mCurrentState;
                if (i4 == 2 && !createUserDialogController.mCanEditUserInfo) {
                    createUserDialogController.mCurrentState = i4 + 1;
                }
                createUserDialogController.updateLayout();
                break;
            default:
                int i5 = createUserDialogController.mCurrentState;
                int i6 = i5 - 1;
                createUserDialogController.mCurrentState = i6;
                if (i6 == 2 && !createUserDialogController.mCanEditUserInfo) {
                    createUserDialogController.mCurrentState = i5 - 2;
                }
                int i7 = createUserDialogController.mCurrentState;
                if (i7 == 1 && !createUserDialogController.mCanCreateAdminUser) {
                    createUserDialogController.mCurrentState = i7 - 1;
                }
                createUserDialogController.updateLayout();
                break;
        }
    }
}
