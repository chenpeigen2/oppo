package com.oplus.systemui.biometrics.finger.udfps;

import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.biometrics.OplusBiometricAuthControllerEx;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusBlindUnlockController$observer$1 implements OplusBiometricAuthControllerEx.OnFingerprintVisibilityListener {
    public /* synthetic */ OplusBlindUnlockController this$0;

    @Override // com.android.systemui.biometrics.OplusBiometricAuthControllerEx.OnFingerprintVisibilityListener
    public final void onFingerprintVisibilityChange(boolean z) {
        LogUtil.i$default(LogUtil.TAG_AOD, "OplusBlindUnlockController", KeyguardLogger$$ExternalSyntheticOutline0.m("onFingerprintVisibilityChange visible:", z), null, 8);
        this.this$0.setFpVisible(z);
    }
}
