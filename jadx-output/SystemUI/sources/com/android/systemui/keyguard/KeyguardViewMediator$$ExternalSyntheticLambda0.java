package com.android.systemui.keyguard;

import android.os.RemoteException;
import android.util.Log;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class KeyguardViewMediator$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ KeyguardViewMediator f$0;

    public /* synthetic */ KeyguardViewMediator$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                this.f$0.dismiss(null, null);
                return;
            case 1:
                KeyguardViewMediator keyguardViewMediator = this.f$0;
                synchronized (keyguardViewMediator) {
                    keyguardViewMediator.setDozing(false);
                }
                return;
            case 2:
                this.f$0.adjustStatusBarLocked(false, true);
                return;
            default:
                KeyguardViewMediator keyguardViewMediator2 = this.f$0;
                keyguardViewMediator2.getClass();
                try {
                    if (keyguardViewMediator2.mActivityTaskManagerService.getLockTaskModeState() == 2) {
                        keyguardViewMediator2.mActivityTaskManagerService.rebuildSystemLockTaskPinnedMode();
                        return;
                    }
                    return;
                } catch (RemoteException e) {
                    Log.e("KeyguardViewMediator", "Failed to rebuild lock task pinned mode", e);
                    return;
                }
        }
    }
}
