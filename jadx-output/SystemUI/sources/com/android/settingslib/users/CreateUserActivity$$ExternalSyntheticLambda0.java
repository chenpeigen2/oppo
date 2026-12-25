package com.android.settingslib.users;

import android.content.Intent;
import android.graphics.drawable.Drawable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class CreateUserActivity$$ExternalSyntheticLambda0 implements ActivityStarter, NewUserData {
    public /* synthetic */ CreateUserActivity f$0;

    @Override // com.android.settingslib.users.NewUserData
    public void onSuccess(String str, Drawable drawable, String str2, Boolean bool) {
        this.f$0.setSuccessResult(str, drawable, str2, bool);
    }

    @Override // com.android.settingslib.users.ActivityStarter
    public void startActivityForResult(Intent intent) {
        CreateUserActivity createUserActivity = this.f$0;
        int i = CreateUserActivity.$r8$clinit;
        createUserActivity.startActivityForResult(intent, 1004);
        createUserActivity.mCreateUserDialogController.mWaitingForActivityResult = true;
    }
}
