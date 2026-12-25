package com.android.systemui.biometrics;

import com.android.systemui.biometrics.AuthController;
import com.android.systemui.util.concurrency.ExecutionImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class AuthController$$ExternalSyntheticLambda2 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ AuthController f$0;

    public /* synthetic */ AuthController$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        AuthController authController = this.f$0;
        switch (i) {
            case 0:
                authController.updateUdfpsLocation();
                break;
            default:
                int i2 = AuthController.AnonymousClass1.$r8$clinit;
                ((ExecutionImpl) authController.mExecution).assertIsMainThread();
                authController.closeDialog(3, "owner not in foreground");
                break;
        }
    }
}
