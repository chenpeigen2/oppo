package com.oplus.systemui.biometrics.finger;

import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class KeyguardFpUnlockHelper$stateListener$1 implements StatusBarStateController.StateListener {
    public /* synthetic */ KeyguardFpUnlockHelper this$0;

    @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
    public final void onStateChanged(int i) {
        KeyguardFpUnlockHelper keyguardFpUnlockHelper = this.this$0;
        if (keyguardFpUnlockHelper.statusBarState != i) {
            keyguardFpUnlockHelper.statusBarState = i;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                KeyguardService$$ExternalSyntheticOutline0.m(keyguardFpUnlockHelper.statusBarState, "onStateChanged: mStatusBarState = ", "FpUnlockHelper-->", "SystemUi--Keyguard");
            }
            keyguardFpUnlockHelper.updateFingerprintListeningState();
        }
    }
}
