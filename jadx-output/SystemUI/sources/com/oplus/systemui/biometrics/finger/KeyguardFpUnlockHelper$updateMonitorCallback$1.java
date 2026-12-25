package com.oplus.systemui.biometrics.finger;

import android.hardware.biometrics.BiometricSourceType;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.systemui.DependencyEx;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.oplusos.keyguard.utils.KgdLogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class KeyguardFpUnlockHelper$updateMonitorCallback$1 extends KeyguardUpdateMonitorCallback {
    public /* synthetic */ KeyguardFpUnlockHelper this$0;

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onBiometricAuthFailed(BiometricSourceType biometricSourceType) {
        if (biometricSourceType == BiometricSourceType.FINGERPRINT) {
            this.this$0.onFpTouch(false);
        }
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onBiometricAuthenticated(int i, BiometricSourceType biometricSourceType, boolean z) {
        if (biometricSourceType == BiometricSourceType.FINGERPRINT) {
            this.this$0.onFpTouch(false);
        }
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onBiometricRunningStateChanged(BiometricSourceType biometricSourceType, boolean z) {
        KeyguardFpUnlockHelper keyguardFpUnlockHelper = this.this$0;
        if (biometricSourceType == BiometricSourceType.FINGERPRINT) {
            if (z) {
                BaseFpControl baseFpControl = keyguardFpUnlockHelper.fpControl;
                if (baseFpControl != null) {
                    baseFpControl.notifyFpAuthStarted();
                }
                ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusSwitchUserUtil().setFingerprintLists();
                return;
            }
            BaseFpControl baseFpControl2 = keyguardFpUnlockHelper.fpControl;
            KgdLogUtil.i("FpUnlockHelper", "notifyFingerprintAuthHasStopped reason: " + (baseFpControl2 != null ? baseFpControl2.getStopReason() : null));
            BaseFpControl baseFpControl3 = keyguardFpUnlockHelper.fpControl;
            if (baseFpControl3 != null) {
                baseFpControl3.setStopReason("");
            }
            BaseFpControl baseFpControl4 = keyguardFpUnlockHelper.fpControl;
            if (baseFpControl4 != null) {
                baseFpControl4.notifyFpAuthStopped();
            }
        }
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onDreamingStateChanged(boolean z) {
        KeyguardFpUnlockHelper keyguardFpUnlockHelper = this.this$0;
        if (z) {
            BaseFpControl baseFpControl = keyguardFpUnlockHelper.fpControl;
            if (baseFpControl != null) {
                baseFpControl.notifyOnDreamingStarted();
                return;
            }
            return;
        }
        BaseFpControl baseFpControl2 = keyguardFpUnlockHelper.fpControl;
        if (baseFpControl2 != null) {
            baseFpControl2.notifyOnDreamingStopped();
        }
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onKeyguardVisibilityChanged(boolean z) {
        BaseFpControl baseFpControl;
        KeyguardFpUnlockHelper keyguardFpUnlockHelper = this.this$0;
        if (keyguardFpUnlockHelper.isHasResetPwd && !((KeyguardStateControllerImpl) ((KeyguardStateController) keyguardFpUnlockHelper.keyguardStateControllerLazy.get())).mShowing) {
            keyguardFpUnlockHelper.isHasResetPwd = false;
        }
        if (keyguardFpUnlockHelper.fpControl != null && z && keyguardFpUnlockHelper.statusBarStateController.isDozing() && (baseFpControl = keyguardFpUnlockHelper.fpControl) != null) {
            baseFpControl.registerSensorForAod(true);
        }
        FingerprintStateHelper.Companion.getInstance(keyguardFpUnlockHelper.context).setKeyguardOccluded(((KeyguardStateControllerImpl) ((KeyguardStateController) keyguardFpUnlockHelper.keyguardStateControllerLazy.get())).mOccluded);
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onLockedOutStateChanged(BiometricSourceType biometricSourceType) {
        BaseFpControl baseFpControl;
        KeyguardFpUnlockHelper keyguardFpUnlockHelper = this.this$0;
        if (biometricSourceType != BiometricSourceType.FINGERPRINT || keyguardFpUnlockHelper.fpControl == null || (baseFpControl = keyguardFpUnlockHelper.fpControl) == null) {
            return;
        }
        baseFpControl.onFpLockoutReset();
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onPhoneStateChanged(int i) {
        BaseFpControl baseFpControl;
        KeyguardFpUnlockHelper keyguardFpUnlockHelper = this.this$0;
        if (keyguardFpUnlockHelper.fpControl == null || (baseFpControl = keyguardFpUnlockHelper.fpControl) == null) {
            return;
        }
        baseFpControl.phoneState = i;
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onSellModeClearedPassword() {
        this.this$0.isHasResetPwd = true;
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onUdfpsPointerDownOrUp(boolean z) {
        this.this$0.onFpTouch(z);
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onUserSwitchComplete(int i) {
        KeyguardFpUnlockHelper keyguardFpUnlockHelper = this.this$0;
        synchronized (keyguardFpUnlockHelper) {
            try {
                FingerSwitchHelper fingerSwitchHelper = keyguardFpUnlockHelper.fingerSwitchHelper;
                if (fingerSwitchHelper == null || !fingerSwitchHelper.isFingerprintUnlockEnable()) {
                    synchronized (keyguardFpUnlockHelper) {
                    }
                } else {
                    keyguardFpUnlockHelper.registerLifecycle();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
