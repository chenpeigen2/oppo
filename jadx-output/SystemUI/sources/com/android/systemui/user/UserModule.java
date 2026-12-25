package com.android.systemui.user;

import android.os.UserHandle;
import com.android.settingslib.users.CreateUserDialogController;
import com.android.settingslib.users.EditUserInfoController;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class UserModule {
    public static CreateUserDialogController provideCreateUserDialogController() {
        return new CreateUserDialogController("com.android.systemui.fileprovider");
    }

    public static EditUserInfoController provideEditUserInfoController() {
        EditUserInfoController editUserInfoController = new EditUserInfoController();
        VarHandle.storeStoreFence();
        return editUserInfoController;
    }

    public static UserHandle provideUserHandle() {
        return new UserHandle(UserHandle.myUserId());
    }
}
