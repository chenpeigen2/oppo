package com.oplus.systemui.biometrics.finger;

import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class KeyguardFpUnlockHelper$viewManagerCallback$1 implements StatusBarKeyguardViewManager.KeyguardViewManagerCallback {
    public /* synthetic */ KeyguardFpUnlockHelper this$0;

    @Override // com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager.KeyguardViewManagerCallback
    public final void onQSExpansionChanged(float f) {
        boolean z = f > 0.0f;
        KeyguardFpUnlockHelper keyguardFpUnlockHelper = this.this$0;
        boolean z2 = keyguardFpUnlockHelper.isQsExpanded != z;
        keyguardFpUnlockHelper.isQsExpanded = z;
        if (z2 && keyguardFpUnlockHelper.screenLifecycle.getScreenState() == 2 && !((KeyguardUpdateMonitor) this.this$0.keyguardUpdateMonitorLazy.get()).mGoingToSleep) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                OplusLockIconView$$ExternalSyntheticOutline0.m("onQsExpansionChanged: expand = ", "FpUnlockHelper-->", "SystemUi--Keyguard", z);
            }
            this.this$0.updateFingerprintListeningState();
        }
    }
}
