package com.android.systemui.statusbar.policy;

import com.android.systemui.rotation.impl.RotationPolicyWrapperImpl;
import com.android.systemui.statusbar.policy.RotationLockController;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class RotationLockControllerImpl$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ RotationLockControllerImpl f$0;

    public /* synthetic */ RotationLockControllerImpl$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        RotationLockControllerImpl rotationLockControllerImpl = this.f$0;
        switch (i) {
            case 0:
                rotationLockControllerImpl.mRotationPolicy.registerRotationPolicyListener(rotationLockControllerImpl.mRotationPolicyListener, -1);
                break;
            case 1:
                rotationLockControllerImpl.mRotationPolicy.unregisterRotationPolicyListener(rotationLockControllerImpl.mRotationPolicyListener);
                break;
            default:
                RotationPolicyWrapperImpl rotationPolicyWrapperImpl = (RotationPolicyWrapperImpl) rotationLockControllerImpl.mRotationPolicy;
                boolean zIsRotationLocked = rotationPolicyWrapperImpl.isRotationLocked();
                rotationPolicyWrapperImpl.isRotationLockToggleVisible();
                Iterator it = rotationLockControllerImpl.mCallbacks.iterator();
                while (it.hasNext()) {
                    RotationLockController.RotationLockControllerCallback rotationLockControllerCallback = (RotationLockController.RotationLockControllerCallback) it.next();
                    Executor executor = rotationLockControllerImpl.mMainExecutor;
                    RotationLockControllerImpl$$ExternalSyntheticLambda4 rotationLockControllerImpl$$ExternalSyntheticLambda4 = new RotationLockControllerImpl$$ExternalSyntheticLambda4(1);
                    rotationLockControllerImpl$$ExternalSyntheticLambda4.f$1 = rotationLockControllerCallback;
                    rotationLockControllerImpl$$ExternalSyntheticLambda4.f$2 = zIsRotationLocked;
                    VarHandle.storeStoreFence();
                    executor.execute(rotationLockControllerImpl$$ExternalSyntheticLambda4);
                }
                break;
        }
    }
}
