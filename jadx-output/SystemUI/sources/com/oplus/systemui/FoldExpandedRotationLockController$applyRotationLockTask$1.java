package com.oplus.systemui;

import android.os.RemoteException;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.oplusos.keyguard.utils.KgdLogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class FoldExpandedRotationLockController$applyRotationLockTask$1 implements Runnable {
    public /* synthetic */ FoldExpandedRotationLockController this$0;

    @Override // java.lang.Runnable
    public final void run() {
        OplusLockIconView$$ExternalSyntheticOutline0.m5137m("lockRotationForRequested lock=", "FoldExpandedRotationLock", this.this$0.rotationLocked);
        try {
            this.this$0.oplusWindowManager.lockRotationForRequested(this.this$0.rotationLocked, "fold_expanded", 0);
        } catch (RemoteException e) {
            KgdLogUtil.e("FoldExpandedRotationLock", "lockRotationForRequested failed: " + e);
        }
    }
}
