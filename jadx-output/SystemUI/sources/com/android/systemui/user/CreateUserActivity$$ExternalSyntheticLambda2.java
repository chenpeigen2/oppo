package com.android.systemui.user;

import android.util.Log;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class CreateUserActivity$$ExternalSyntheticLambda2 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ CreateUserActivity f$0;

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        CreateUserActivity createUserActivity = this.f$0;
        switch (i) {
            case 0:
                createUserActivity.finish();
                break;
            default:
                int i2 = CreateUserActivity.$r8$clinit;
                Log.e("CreateUserActivity", "Unable to create user");
                if (!createUserActivity.isFinishing() && !createUserActivity.isDestroyed()) {
                    createUserActivity.finish();
                    break;
                }
                break;
        }
    }
}
