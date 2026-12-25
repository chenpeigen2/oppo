package com.android.systemui.statusbar.policy;

import com.android.systemui.rotation.impl.RotationPolicyWrapperImpl;
import com.android.systemui.statusbar.policy.RotationLockController;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class RotationLockControllerImpl$$ExternalSyntheticLambda3 implements Runnable {
    public /* synthetic */ RotationLockControllerImpl f$0;
    public /* synthetic */ RotationLockController.RotationLockControllerCallback f$1;

    @Override // java.lang.Runnable
    public final void run() {
        RotationLockControllerImpl rotationLockControllerImpl = this.f$0;
        RotationLockController.RotationLockControllerCallback rotationLockControllerCallback = this.f$1;
        RotationPolicyWrapperImpl rotationPolicyWrapperImpl = (RotationPolicyWrapperImpl) rotationLockControllerImpl.mRotationPolicy;
        boolean zIsRotationLocked = rotationPolicyWrapperImpl.isRotationLocked();
        rotationPolicyWrapperImpl.isRotationLockToggleVisible();
        Executor executor = rotationLockControllerImpl.mMainExecutor;
        RotationLockControllerImpl$$ExternalSyntheticLambda4 rotationLockControllerImpl$$ExternalSyntheticLambda4 = new RotationLockControllerImpl$$ExternalSyntheticLambda4(0);
        rotationLockControllerImpl$$ExternalSyntheticLambda4.f$0 = rotationLockControllerImpl;
        rotationLockControllerImpl$$ExternalSyntheticLambda4.f$1 = rotationLockControllerCallback;
        rotationLockControllerImpl$$ExternalSyntheticLambda4.f$2 = zIsRotationLocked;
        VarHandle.storeStoreFence();
        executor.execute(rotationLockControllerImpl$$ExternalSyntheticLambda4);
    }
}
