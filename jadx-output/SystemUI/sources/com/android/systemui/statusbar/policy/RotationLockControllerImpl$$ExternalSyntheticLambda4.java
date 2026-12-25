package com.android.systemui.statusbar.policy;

import com.android.systemui.statusbar.policy.RotationLockController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class RotationLockControllerImpl$$ExternalSyntheticLambda4 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ RotationLockControllerImpl f$0;
    public /* synthetic */ RotationLockController.RotationLockControllerCallback f$1;
    public /* synthetic */ boolean f$2;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                this.f$1.onRotationLockStateChanged(this.f$2);
                break;
            default:
                this.f$1.onRotationLockStateChanged(this.f$2);
                break;
        }
    }
}
