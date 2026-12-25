package com.oplus.systemui.biometrics.finger;

import com.oplus.systemui.biometrics.finger.FingerSwitchHelper;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class KeyguardFpUnlockHelper$fingerSwitchChangeCallback$1 implements FingerSwitchHelper.FingerSwitchChangeCallback {
    public /* synthetic */ KeyguardFpUnlockHelper this$0;

    @Override // com.oplus.systemui.biometrics.finger.FingerSwitchHelper.FingerSwitchChangeCallback
    public final void onFingerprintSwitchChange(boolean z) {
        KeyguardFpUnlockHelper keyguardFpUnlockHelper = this.this$0;
        if (!z) {
            synchronized (keyguardFpUnlockHelper) {
            }
        } else {
            keyguardFpUnlockHelper.registerLifecycle();
            this.this$0.updateFingerprintListeningState();
        }
    }
}
