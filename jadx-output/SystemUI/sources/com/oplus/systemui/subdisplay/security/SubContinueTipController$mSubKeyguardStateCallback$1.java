package com.oplus.systemui.subdisplay.security;

import com.oplus.systemui.subdisplay.keyguard.SubKeyguardStateCallback;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SubContinueTipController$mSubKeyguardStateCallback$1 extends SubKeyguardStateCallback {
    public /* synthetic */ SubContinueTipController this$0;

    @Override // com.oplus.systemui.subdisplay.keyguard.SubKeyguardStateCallback
    public final void onCountDownStateChanged(int i, int i2) {
        SubContinueTipController subContinueTipController = this.this$0;
        subContinueTipController.mCountDownState = i;
        subContinueTipController.mCurrentMillis = i2;
        SubContinueTipController.access$notifyTipsUpdateCallbacks(subContinueTipController, 0, false);
        if (subContinueTipController.mCountDownState == 13) {
            subContinueTipController.mCallbacks.stream().map(SubContinueTipController$hideExpandLottieView$1.INSTANCE).forEach(SubContinueTipController$hideExpandLottieView$2.INSTANCE);
        } else {
            subContinueTipController.mCallbacks.stream().map(SubContinueTipController$showExpandLottieView$1.INSTANCE).forEach(SubContinueTipController$showExpandLottieView$2.INSTANCE);
        }
    }

    @Override // com.oplus.systemui.subdisplay.keyguard.SubKeyguardStateCallback
    public final void onLockIconStateChanged(int i) {
        SubContinueTipController subContinueTipController = this.this$0;
        subContinueTipController.mLockIconState = i;
        if (i == 1) {
            subContinueTipController.mCountDownState = 12;
            subContinueTipController.mCurrentMillis = 0;
        }
        SubContinueTipController.access$notifyTipsUpdateCallbacks(subContinueTipController, i, true);
    }

    @Override // com.oplus.systemui.subdisplay.keyguard.SubKeyguardStateCallback
    public final void onSimSecureStateChanged() {
        SubContinueTipController.access$notifyTipsUpdateCallbacks(this.this$0, 0, false);
    }

    @Override // com.oplus.systemui.subdisplay.keyguard.SubKeyguardStateCallback
    public final void onStrongAuthStateChanged(int i) {
        SubContinueTipController subContinueTipController = this.this$0;
        subContinueTipController.mStrongAuthState = i;
        SubContinueTipController.access$notifyTipsUpdateCallbacks(subContinueTipController, 0, false);
    }
}
