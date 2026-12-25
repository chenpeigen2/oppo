package com.oplus.systemui.ext;

import com.android.systemui.biometrics.OplusBiometricAuthControllerEx;
import com.oplus.systemui.aod.common.DreamHelper;
import com.oplus.systemui.aod.common.IDreamPolicy;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class BaseAodClockLayoutExt$mFpVisibilityListener$1 implements OplusBiometricAuthControllerEx.OnFingerprintVisibilityListener {
    @Override // com.android.systemui.biometrics.OplusBiometricAuthControllerEx.OnFingerprintVisibilityListener
    public final void onFingerprintVisibilityChange(boolean z) {
        IDreamPolicy iDreamPolicy;
        if (!z || (iDreamPolicy = DreamHelper.getInstance().mDreamPolicy) == null) {
            return;
        }
        iDreamPolicy.resetBurninPosition();
    }
}
