package com.oplus.systemui.biometrics;

import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.oplus.systemui.biometrics.finger.udfps.OnScreenFingerprintUiMech;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusBiometricAuthController$hidePressAnimImmediately$1 implements Runnable {
    public /* synthetic */ boolean $immediately;
    public /* synthetic */ OplusBiometricAuthController this$0;

    @Override // java.lang.Runnable
    public final void run() {
        OnScreenFingerprintUiMech onScreenFingerprintUiMech = this.this$0.onScreenFingerprintUiMech;
        if (onScreenFingerprintUiMech != null) {
            boolean z = this.$immediately;
            OplusLockIconView$$ExternalSyntheticOutline0.m5137m("hidePressAnimImmediately ", "OnScreenFingerprintUiMech", z);
            onScreenFingerprintUiMech.hideImmediately = z;
        }
    }
}
