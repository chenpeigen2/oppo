package com.android.systemui.user;

import android.content.Intent;
import android.graphics.drawable.Drawable;
import com.android.settingslib.users.ActivityStarter;
import com.android.settingslib.users.NewUserData;
import com.android.systemui.R;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class CreateUserActivity$$ExternalSyntheticLambda0 implements ActivityStarter, NewUserData {
    public /* synthetic */ CreateUserActivity f$0;

    @Override // com.android.settingslib.users.NewUserData
    public void onSuccess(String str, Drawable drawable, String str2, Boolean bool) {
        CreateUserActivity createUserActivity = this.f$0;
        createUserActivity.mSetupUserDialog.dismiss();
        if (str == null || str.trim().isEmpty()) {
            str = createUserActivity.getString(R.string.user_new_user_name);
        }
        UserCreator userCreator = createUserActivity.mUserCreator;
        CreateUserActivity$$ExternalSyntheticLambda5 createUserActivity$$ExternalSyntheticLambda5 = new CreateUserActivity$$ExternalSyntheticLambda5();
        createUserActivity$$ExternalSyntheticLambda5.f$0 = createUserActivity;
        createUserActivity$$ExternalSyntheticLambda5.f$1 = bool;
        VarHandle.storeStoreFence();
        CreateUserActivity$$ExternalSyntheticLambda2 createUserActivity$$ExternalSyntheticLambda2 = new CreateUserActivity$$ExternalSyntheticLambda2(1);
        createUserActivity$$ExternalSyntheticLambda2.f$0 = createUserActivity;
        VarHandle.storeStoreFence();
        userCreator.createUser(str, drawable, createUserActivity$$ExternalSyntheticLambda5, createUserActivity$$ExternalSyntheticLambda2);
    }

    @Override // com.android.settingslib.users.ActivityStarter
    public void startActivityForResult(Intent intent) {
        CreateUserActivity createUserActivity = this.f$0;
        com.android.systemui.plugins.ActivityStarter activityStarter = createUserActivity.mActivityStarter;
        CreateUserActivity$$ExternalSyntheticLambda4 createUserActivity$$ExternalSyntheticLambda4 = new CreateUserActivity$$ExternalSyntheticLambda4();
        createUserActivity$$ExternalSyntheticLambda4.f$0 = createUserActivity;
        createUserActivity$$ExternalSyntheticLambda4.f$1 = intent;
        VarHandle.storeStoreFence();
        activityStarter.dismissKeyguardThenExecute(createUserActivity$$ExternalSyntheticLambda4, null, true);
    }
}
