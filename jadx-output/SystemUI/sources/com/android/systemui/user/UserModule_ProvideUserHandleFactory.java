package com.android.systemui.user;

import android.os.UserHandle;
import dagger.internal.Factory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class UserModule_ProvideUserHandleFactory implements Factory {
    public static UserHandle provideUserHandle() {
        UserHandle userHandleProvideUserHandle = UserModule.provideUserHandle();
        userHandleProvideUserHandle.getClass();
        return userHandleProvideUserHandle;
    }
}
