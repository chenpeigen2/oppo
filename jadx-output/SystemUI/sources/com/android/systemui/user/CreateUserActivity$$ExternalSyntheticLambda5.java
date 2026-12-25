package com.android.systemui.user;

import android.content.pm.UserInfo;
import android.os.RemoteException;
import android.util.Log;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class CreateUserActivity$$ExternalSyntheticLambda5 implements Consumer {
    public /* synthetic */ CreateUserActivity f$0;
    public /* synthetic */ Boolean f$1;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        CreateUserActivity createUserActivity = this.f$0;
        Boolean bool = this.f$1;
        UserInfo userInfo = (UserInfo) obj;
        int i = CreateUserActivity.$r8$clinit;
        if (bool.booleanValue()) {
            createUserActivity.mUserCreator.setUserAdmin(userInfo.id);
        }
        try {
            createUserActivity.mActivityManager.switchUser(userInfo.id);
        } catch (RemoteException e) {
            Log.e("CreateUserActivity", "Couldn't switch user.", e);
        }
        if (createUserActivity.isFinishing() || createUserActivity.isDestroyed()) {
            return;
        }
        createUserActivity.finish();
    }
}
