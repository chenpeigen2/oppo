package com.oplus.systemui.keyguard.smartlock;

import com.android.systemui.keyguard.ScreenLifecycle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusSmartlockController$mScreenLifecycle$1 implements ScreenLifecycle.Observer {
    public /* synthetic */ OplusSmartlockController this$0;

    @Override // com.android.systemui.keyguard.ScreenLifecycle.Observer
    public final void onScreenTurningOn() {
        OplusSmartlockController oplusSmartlockController = this.this$0;
        OplusSmartlockController.access$enableTrustAgent(oplusSmartlockController, false);
        oplusSmartlockController.openConnection();
        oplusSmartlockController.checkSmartLockActiveState();
    }
}
