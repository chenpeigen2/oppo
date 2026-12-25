package com.oplus.systemui.subdisplay.security;

import com.android.systemui.R;
import com.oplus.systemui.subdisplay.keyguard.SubKeyguardStateCallback;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SubKeyguardForbidTipController$mSubKeyguardStateCallback$1 extends SubKeyguardStateCallback {
    public /* synthetic */ SubKeyguardForbidTipController this$0;

    @Override // com.oplus.systemui.subdisplay.keyguard.SubKeyguardStateCallback
    public final void onCountDownStateChanged(int i, int i2) {
        SubKeyguardForbidTipController subKeyguardForbidTipController = this.this$0;
        subKeyguardForbidTipController.mCountDownState = i;
        subKeyguardForbidTipController.mCurrentMillis = i2;
        SubKeyguardForbidTipController.access$notifyTipsUpdateCallbacks(subKeyguardForbidTipController);
        if (subKeyguardForbidTipController.mCountDownState == 13 || Intrinsics.areEqual(subKeyguardForbidTipController.mTipsTitle, subKeyguardForbidTipController.getContext().getString(R.string.keyguard_password_lockout))) {
            subKeyguardForbidTipController.notifyButtonDisableInner();
        }
    }

    @Override // com.oplus.systemui.subdisplay.keyguard.SubKeyguardStateCallback
    public final void onLockIconStateChanged(int i) {
        SubKeyguardForbidTipController subKeyguardForbidTipController = this.this$0;
        if (i == 1) {
            subKeyguardForbidTipController.mCountDownState = 12;
            subKeyguardForbidTipController.mCurrentMillis = 0;
        }
        SubKeyguardForbidTipController.access$notifyTipsUpdateCallbacks(subKeyguardForbidTipController);
    }

    @Override // com.oplus.systemui.subdisplay.keyguard.SubKeyguardStateCallback
    public final void onStrongAuthStateChanged(int i) {
        SubKeyguardForbidTipController subKeyguardForbidTipController = this.this$0;
        subKeyguardForbidTipController.mStrongAuthState = i;
        SubKeyguardForbidTipController.access$notifyTipsUpdateCallbacks(subKeyguardForbidTipController);
    }
}
