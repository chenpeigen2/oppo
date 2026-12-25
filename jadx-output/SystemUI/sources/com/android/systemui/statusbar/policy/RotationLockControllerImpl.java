package com.android.systemui.statusbar.policy;

import com.android.internal.view.RotationPolicy;
import com.android.systemui.rotation.RotationPolicyWrapper;
import com.android.systemui.statusbar.policy.RotationLockController;
import com.android.systemui.util.wrapper.CameraRotationSettingProvider;
import java.lang.invoke.VarHandle;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class RotationLockControllerImpl implements RotationLockController {
    public final Executor mBgExecutor;
    public final CameraRotationSettingProvider mCameraRotationSettingProvider;
    public final Executor mMainExecutor;
    public final RotationPolicyWrapper mRotationPolicy;
    public final CopyOnWriteArrayList mCallbacks = new CopyOnWriteArrayList();
    public final AnonymousClass1 mRotationPolicyListener = new RotationPolicy.RotationPolicyListener() { // from class: com.android.systemui.statusbar.policy.RotationLockControllerImpl.1
        public final void onChange() {
            RotationLockControllerImpl rotationLockControllerImpl = RotationLockControllerImpl.this;
            Executor executor = rotationLockControllerImpl.mBgExecutor;
            RotationLockControllerImpl$$ExternalSyntheticLambda0 rotationLockControllerImpl$$ExternalSyntheticLambda0 = new RotationLockControllerImpl$$ExternalSyntheticLambda0(2);
            rotationLockControllerImpl$$ExternalSyntheticLambda0.f$0 = rotationLockControllerImpl;
            VarHandle.storeStoreFence();
            executor.execute(rotationLockControllerImpl$$ExternalSyntheticLambda0);
        }
    };

    /* JADX WARN: Type inference failed for: r0v1, types: [com.android.systemui.statusbar.policy.RotationLockControllerImpl$1] */
    public RotationLockControllerImpl(RotationPolicyWrapper rotationPolicyWrapper, CameraRotationSettingProvider cameraRotationSettingProvider, Executor executor, Executor executor2) {
        this.mRotationPolicy = rotationPolicyWrapper;
        this.mCameraRotationSettingProvider = cameraRotationSettingProvider;
        this.mBgExecutor = executor;
        this.mMainExecutor = executor2;
        setListening(true);
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public final void addCallback(Object obj) {
        RotationLockController.RotationLockControllerCallback rotationLockControllerCallback = (RotationLockController.RotationLockControllerCallback) obj;
        this.mCallbacks.add(rotationLockControllerCallback);
        Executor executor = this.mBgExecutor;
        RotationLockControllerImpl$$ExternalSyntheticLambda3 rotationLockControllerImpl$$ExternalSyntheticLambda3 = new RotationLockControllerImpl$$ExternalSyntheticLambda3();
        rotationLockControllerImpl$$ExternalSyntheticLambda3.f$0 = this;
        rotationLockControllerImpl$$ExternalSyntheticLambda3.f$1 = rotationLockControllerCallback;
        VarHandle.storeStoreFence();
        executor.execute(rotationLockControllerImpl$$ExternalSyntheticLambda3);
    }

    @Override // com.android.systemui.statusbar.policy.RotationLockController
    public int getRotationLockOrientation() {
        return this.mRotationPolicy.getRotationLockOrientation();
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public final void removeCallback(Object obj) {
        this.mCallbacks.remove((RotationLockController.RotationLockControllerCallback) obj);
    }

    @Override // com.android.systemui.statusbar.policy.RotationLockController, com.android.systemui.statusbar.policy.Listenable
    public void setListening(boolean z) {
        Executor executor = this.mBgExecutor;
        if (z) {
            RotationLockControllerImpl$$ExternalSyntheticLambda0 rotationLockControllerImpl$$ExternalSyntheticLambda0 = new RotationLockControllerImpl$$ExternalSyntheticLambda0(0);
            rotationLockControllerImpl$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            executor.execute(rotationLockControllerImpl$$ExternalSyntheticLambda0);
            return;
        }
        RotationLockControllerImpl$$ExternalSyntheticLambda0 rotationLockControllerImpl$$ExternalSyntheticLambda02 = new RotationLockControllerImpl$$ExternalSyntheticLambda0(1);
        rotationLockControllerImpl$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        executor.execute(rotationLockControllerImpl$$ExternalSyntheticLambda02);
    }
}
