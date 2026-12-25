package com.oplus.keyguard;

import android.hardware.biometrics.BiometricSourceType;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.oplus.keyguard.utils.KeyguardRapidUnlockUtils;
import com.oplus.systemui.biometrics.finger.FingerSwitchHelper;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.feature.KeyguardFeatureOption;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusPowerBlockController$mUpdateMonitorCallback$1 extends KeyguardUpdateMonitorCallback {
    public /* synthetic */ OplusPowerBlockController this$0;

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onBiometricAcquired(BiometricSourceType biometricSourceType, int i) {
        if (biometricSourceType == BiometricSourceType.FINGERPRINT) {
            if ((i == 1 || i == 5 || i == 2 || i == 3) && this.this$0.mFpAuthInScreenOff) {
                this.this$0.resetBiometricPowerBlock("BiometricAcquired");
            }
        }
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onBiometricAuthFailed(BiometricSourceType biometricSourceType) {
        if (biometricSourceType == BiometricSourceType.FINGERPRINT && this.this$0.mFpAuthInScreenOff) {
            this.this$0.resetBiometricPowerBlock("BiometricAuthFailed");
        }
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onBiometricAuthenticated(int i, BiometricSourceType biometricSourceType, boolean z) {
        if (biometricSourceType == BiometricSourceType.FACE && this.this$0.mFpAuthInScreenOff) {
            this.this$0.resetBiometricPowerBlock("FaceAuthenticated");
        }
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onBiometricError(int i, String str, BiometricSourceType biometricSourceType) {
        if (biometricSourceType == BiometricSourceType.FINGERPRINT && this.this$0.mFpAuthInScreenOff) {
            this.this$0.resetBiometricPowerBlock("BiometricError");
        }
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onDreamingStateChanged(boolean z) {
        if (z) {
            return;
        }
        boolean z2 = this.this$0.fpUnlockingInScreenOff || (this.this$0.mFpAuthInScreenOff && KeyguardRapidUnlockUtils.Companion.getInstance().hasResume && ((KeyguardUpdateMonitor) this.this$0.keyguardUpdateMonitor.get()).mKeyguardGoingAway);
        if (!this.this$0.mScreenTurnedOff && this.this$0.mFpAuthInScreenOff && !z2) {
            FeatureOption.INSTANCE.getClass();
            if (FeatureOption.isLargeScreenFolding()) {
                this.this$0.mFpAuthInScreenOff = false;
                this.this$0.updatePowerBlock("OnDreamingStop");
            }
        }
        this.this$0.updateTemporaryCovering();
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onKeyguardVisibilityChanged(boolean z) {
        OplusPowerBlockController oplusPowerBlockController = this.this$0;
        oplusPowerBlockController.mInOccluding = ((KeyguardStateControllerImpl) ((KeyguardStateController) oplusPowerBlockController.keyguardStateController.get())).mOccluded && this.this$0.mScreenTurnedOff;
        if (z || ((KeyguardStateControllerImpl) ((KeyguardStateController) this.this$0.keyguardStateController.get())).mOccluded) {
            return;
        }
        this.this$0.resetBiometricPowerBlock("VisibilityChanged");
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onUdfpsPointerDownOrUp(boolean z) {
        if (FingerSwitchHelper.Companion.getInstance(this.this$0.context).isFingerprintUnlockEnterDesktop()) {
            if (!z) {
                KeyguardFeatureOption.INSTANCE.getClass();
                if (KeyguardFeatureOption.isSupportSidefps()) {
                    this.this$0.resetBiometricPowerBlock("PointerUp");
                }
            }
            if (z) {
                if (this.this$0.mScreenTurnedOff || ((KeyguardUpdateMonitor) this.this$0.keyguardUpdateMonitor.get()).mIsDreaming) {
                    this.this$0.mFpAuthInScreenOff = true;
                    KeyguardRapidUnlockUtils.Companion.getInstance().markPanoramicAodFpUnlockOnScreenOffAuth(this.this$0.context);
                    this.this$0.updatePowerBlock("PointerDown");
                    this.this$0.updateTemporaryCovering();
                }
            }
        }
    }
}
