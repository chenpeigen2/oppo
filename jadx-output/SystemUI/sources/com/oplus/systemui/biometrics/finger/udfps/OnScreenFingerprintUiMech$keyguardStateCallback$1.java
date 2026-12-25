package com.oplus.systemui.biometrics.finger.udfps;

import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.oplus.charge.viewmodel.OplusChargeAnimController$$ExternalSyntheticOutline0;
import com.oplus.systemui.biometrics.finger.FingerSwitchHelper;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OnScreenFingerprintUiMech$keyguardStateCallback$1 implements KeyguardStateController.Callback {
    public /* synthetic */ OnScreenFingerprintUiMech this$0;

    @Override // com.android.systemui.statusbar.policy.KeyguardStateController.Callback
    public final void onKeyguardShowingChanged() {
        boolean z = ((KeyguardStateControllerImpl) this.this$0.keyguardStateController).mOccluded;
        boolean z2 = ((KeyguardStateControllerImpl) this.this$0.keyguardStateController).mShowing;
        OplusChargeAnimController$$ExternalSyntheticOutline0.m("OnScreenFingerprintUiMech", TextFieldImplKt$$ExternalSyntheticOutline0.m("onKeyguardShowingChanged occluded = ", ",keyguard show:", ",keyguard visible:", z, z2), this.this$0.keyguardStateController.isVisible());
        if (this.this$0.keyguardStateController.isVisible() && FingerSwitchHelper.Companion.getInstance(this.this$0.context).isFingerprintUnlockEnable()) {
            OnScreenFingerprintUiMech.access$addNotificationDisplayRectCallback(this.this$0);
        } else {
            OnScreenFingerprintUiMech.access$removeNotificationDisplayRectCallback(this.this$0);
        }
        if (((KeyguardStateControllerImpl) this.this$0.keyguardStateController).mShowing || !((KeyguardStateControllerImpl) this.this$0.keyguardStateController).mOccluded || this.this$0.fpShowReason == 5 || this.this$0.fpIcon == null || this.this$0.pressedIcon == null) {
            return;
        }
        OnScreenFingerprintUiMech onScreenFingerprintUiMech = this.this$0;
        onScreenFingerprintUiMech.highlightControl(onScreenFingerprintUiMech.context, false, "keyguard show false");
    }
}
