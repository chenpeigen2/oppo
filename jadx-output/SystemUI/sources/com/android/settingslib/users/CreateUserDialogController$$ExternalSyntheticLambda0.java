package com.android.settingslib.users;

import android.content.DialogInterface;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class CreateUserDialogController$$ExternalSyntheticLambda0 implements DialogInterface.OnDismissListener {
    public /* synthetic */ CreateUserDialogController f$0;

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        CreateUserDialogController createUserDialogController = this.f$0;
        if (createUserDialogController.mCurrentState != 3) {
            Runnable runnable = createUserDialogController.mCancelCallback;
            if (runnable != null) {
                runnable.run();
            }
        } else if (createUserDialogController.mSuccessCallback != null) {
            EditUserPhotoController editUserPhotoController = createUserDialogController.mEditUserPhotoController;
            if (editUserPhotoController != null && createUserDialogController.mCachedDrawablePath == null) {
                createUserDialogController.mCachedDrawablePath = editUserPhotoController.getCachedDrawablePath();
            }
            createUserDialogController.mSuccessCallback.onSuccess(createUserDialogController.mUserName, createUserDialogController.mNewUserIcon, createUserDialogController.mCachedDrawablePath, Boolean.valueOf(Boolean.TRUE.equals(createUserDialogController.mIsAdmin)));
        }
        createUserDialogController.mUserCreationDialog = null;
        createUserDialogController.mCustomDialogHelper = null;
        createUserDialogController.mEditUserPhotoController = null;
        createUserDialogController.mSavedPhoto = null;
        createUserDialogController.mSavedName = null;
        createUserDialogController.mSavedDrawable = null;
        createUserDialogController.mIsAdmin = null;
        createUserDialogController.mActivity = null;
        createUserDialogController.mActivityStarter = null;
        createUserDialogController.mGrantAdminView = null;
        createUserDialogController.mEditUserInfoView = null;
        createUserDialogController.mUserNameView = null;
        createUserDialogController.mSuccessCallback = null;
        createUserDialogController.mCancelCallback = null;
        createUserDialogController.mCachedDrawablePath = null;
        createUserDialogController.mCurrentState = 0;
        createUserDialogController.mCanCreateAdminUser = false;
        createUserDialogController.mCanEditUserInfo = true;
    }
}
