package com.android.systemui.user.utils;

import android.content.Context;
import android.os.UserHandle;
import kotlin.jvm.internal.Intrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class UserScopedServiceImpl implements UserScopedService {
    private final Context context;
    private final Class<Object> serviceType;

    public UserScopedServiceImpl(Context context, Class<Object> cls) {
        this.context = context;
        this.serviceType = cls;
    }

    @Override // com.android.systemui.user.utils.UserScopedService
    public Object forUser(UserHandle userHandle) {
        boolean zAreEqual = Intrinsics.areEqual(this.context.getUser(), userHandle);
        Context contextCreateContextAsUser = this.context;
        if (!zAreEqual) {
            contextCreateContextAsUser = contextCreateContextAsUser.createContextAsUser(userHandle, 0);
            contextCreateContextAsUser.getClass();
        }
        Object systemService = contextCreateContextAsUser.getSystemService(this.serviceType);
        if (systemService != null) {
            return systemService;
        }
        Path$$ExternalSyntheticBUOutline0.m("Required value was null.");
        return null;
    }
}
