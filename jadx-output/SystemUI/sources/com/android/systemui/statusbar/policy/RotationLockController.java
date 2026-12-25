package com.android.systemui.statusbar.policy;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface RotationLockController extends Listenable, CallbackController {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface RotationLockControllerCallback {
        void onRotationLockStateChanged(boolean z);
    }

    int getRotationLockOrientation();

    @Override // com.android.systemui.statusbar.policy.Listenable
    /* synthetic */ void setListening(boolean z);
}
