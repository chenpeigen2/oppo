package com.oplus.systemui.keyguard;

import com.android.systemui.biometrics.OplusBiometricAuthControllerEx;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusKeyguardBottomAreaController$mFpVisibilityListener$1 implements OplusBiometricAuthControllerEx.OnFingerprintVisibilityListener {
    public /* synthetic */ OplusKeyguardBottomAreaController this$0;

    @Override // com.android.systemui.biometrics.OplusBiometricAuthControllerEx.OnFingerprintVisibilityListener
    public final void onFingerprintVisibilityChange(boolean z) {
        OplusKeyguardBottomAreaController.access$notifyBottomAreaHeightListener(this.this$0);
    }
}
