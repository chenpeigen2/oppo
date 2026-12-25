package com.oplus.systemui.keyguard.smartlock;

import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.Dependency;
import com.android.systemui.keyguard.ScreenLifecycle;
import com.oplusos.keyguard.utils.KeyguardThreadUtil;
import com.oplusos.keyguard.utils.KgdLogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusSmartlockController$mCallback$1 extends KeyguardUpdateMonitorCallback {
    public /* synthetic */ OplusSmartlockController this$0;

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onSystemReady() {
        OplusSmartlockController oplusSmartlockController = this.this$0;
        OplusSmartlockController.access$enableTrustAgent(oplusSmartlockController, true);
        OplusSmartlockController.access$bindService(oplusSmartlockController);
        ((ScreenLifecycle) Dependency.sDependency.getDependencyInner(ScreenLifecycle.class)).addObserver(oplusSmartlockController.mScreenLifecycle);
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onUserSwitchComplete(int i) {
        OplusLockIconView$$ExternalSyntheticOutline0.m(i, "onUserSwitchComplete,userId = ", "OplusSmartlockController");
        OplusSmartlockController.access$bindService(this.this$0);
        this.this$0.checkSmartLockActiveState();
        if (this.this$0.mSmartlockService == null) {
            boolean z = this.this$0.isSmartLockEnable;
            OplusSmartlockController oplusSmartlockController = this.this$0;
            if (z) {
                oplusSmartlockController.requestTrustAgent(OplusSmartlockController.CMD_REVOKE_TRUST);
            } else {
                oplusSmartlockController.requestTrustAgentDelay(OplusSmartlockController.CMD_REVOKE_TRUST, oplusSmartlockController.mDelayRevokeTrustRunnable, 60000L);
            }
        }
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onUserSwitching(int i) {
        OplusLockIconView$$ExternalSyntheticOutline0.m(i, "onUserSwitching,userId = ", "OplusSmartlockController");
        OplusSmartlockController oplusSmartlockController = this.this$0;
        OplusSmartlockController.access$unbindService(oplusSmartlockController);
        KeyguardThreadUtil.Companion companion = KeyguardThreadUtil.Companion;
        if (companion.getWorkHandler().hasCallbacks(oplusSmartlockController.mDelayRevokeTrustRunnable)) {
            companion.getWorkHandler().removeCallbacks(oplusSmartlockController.mDelayRevokeTrustRunnable);
        }
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onUserUnlocked() {
        KgdLogUtil.i("OplusSmartlockController", "onUserUnlocked");
        this.this$0.openConnection();
    }
}
