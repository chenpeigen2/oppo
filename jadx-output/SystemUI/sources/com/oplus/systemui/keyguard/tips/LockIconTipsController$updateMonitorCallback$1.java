package com.oplus.systemui.keyguard.tips;

import android.hardware.biometrics.BiometricSourceType;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.systemui.DependencyEx;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.oplus.systemui.biometrics.OplusBiometricAuthController;
import com.oplus.systemui.biometrics.face.FaceSwitchHelper;
import com.oplus.systemui.biometrics.finger.FingerSwitchHelper;
import com.oplus.systemui.keyguard.underagemode.UnderageModeHelper;
import com.oplus.systemui.subdisplay.OplusSubDisplayUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class LockIconTipsController$updateMonitorCallback$1 extends KeyguardUpdateMonitorCallback {
    public /* synthetic */ LockIconTipsController this$0;

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onBiometricAcquired(BiometricSourceType biometricSourceType, int i) {
        boolean z;
        int i2;
        LockIconTipsController lockIconTipsController = this.this$0;
        if (biometricSourceType == BiometricSourceType.FINGERPRINT) {
            boolean z2 = true;
            if (i == 1) {
                i2 = 7;
                z = true;
            } else {
                z = false;
                i2 = 0;
            }
            if (i == 23) {
                i2 = 22;
                z = true;
            }
            if (i == 5) {
                i2 = lockIconTipsController.keyguardUpdateMonitor.isFaceAuthOrDetectionRunning() ? 20 : 6;
            } else {
                z2 = z;
            }
            if (z2) {
                lockIconTipsController.addToQueue(i2, lockIconTipsController.getInitialTipsMessage(i2), "");
                lockIconTipsController.displayKeyguardTips(i2);
            }
        }
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onBiometricAuthFailed(BiometricSourceType biometricSourceType) {
        LockIconTipsController lockIconTipsController = this.this$0;
        if (lockIconTipsController.lockPatternUtils.getLockoutEndTime(KeyguardUpdateMonitor.getCurrentUser()).isPositive()) {
            return;
        }
        if (biometricSourceType == BiometricSourceType.FINGERPRINT && lockIconTipsController.getTipsState() != 1) {
            int i = (!((UnderageModeHelper) DependencyEx.sDependency.getDependency(UnderageModeHelper.class)).getShowUnderageTip() || OplusSubDisplayUtils.Companion.getInstance(lockIconTipsController.context).getSubDisplayShow() || ((KeyguardStateControllerImpl) lockIconTipsController.keyguardStateController).mPrimaryBouncerShowing) ? lockIconTipsController.keyguardUpdateMonitor.isFaceAuthOrDetectionRunning() ? 21 : 18 : 16;
            lockIconTipsController.addToQueue(i, lockIconTipsController.getInitialTipsMessage(i), "");
            lockIconTipsController.displayKeyguardTips(i);
        }
        if (biometricSourceType == BiometricSourceType.FACE) {
            lockIconTipsController.addToQueue(19, lockIconTipsController.getInitialTipsMessage(19), "");
            lockIconTipsController.displayKeyguardTips(19);
        }
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onBiometricAuthenticated(int i, BiometricSourceType biometricSourceType, boolean z) {
        LockIconTipsController lockIconTipsController = this.this$0;
        if (FaceSwitchHelper.getInstance(lockIconTipsController.context).mFaceUnlockStayOn && biometricSourceType == BiometricSourceType.FACE) {
            lockIconTipsController.displayKeyguardTips(0);
        } else {
            if (FingerSwitchHelper.Companion.getInstance(lockIconTipsController.context).isFingerprintUnlockEnterDesktop() || biometricSourceType != BiometricSourceType.FINGERPRINT) {
                return;
            }
            lockIconTipsController.displayKeyguardTips(0);
        }
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onBiometricError(int i, String str, BiometricSourceType biometricSourceType) {
        LockIconTipsController lockIconTipsController = this.this$0;
        BiometricSourceType biometricSourceType2 = BiometricSourceType.FACE;
        if (biometricSourceType != biometricSourceType2) {
            return;
        }
        boolean zIsCancelFaceByTimeout = ((OplusBiometricAuthController) lockIconTipsController.oplusBiometricAuthControllerLazy.get()).isCancelFaceByTimeout();
        if (biometricSourceType == biometricSourceType2) {
            if ((i == 5 && zIsCancelFaceByTimeout) || i == 3 || i == 2) {
                lockIconTipsController.addToQueue(19, lockIconTipsController.getInitialTipsMessage(19), "");
                lockIconTipsController.displayKeyguardTips(19);
            }
        }
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onBiometricRunningStateChanged(BiometricSourceType biometricSourceType, boolean z) {
        if (z && biometricSourceType == BiometricSourceType.FACE) {
            this.this$0.displayKeyguardTips(0);
        }
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onKeyguardBouncerStateChanged(boolean z) {
        LockIconTipsController lockIconTipsController = this.this$0;
        if (z) {
            lockIconTipsController.displayKeyguardTips(0);
            return;
        }
        lockIconTipsController.forceHideTips();
        lockIconTipsController.tipsQueue.clear();
        lockIconTipsController.lastShowTime = 0L;
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onKeyguardVisibilityChanged(boolean z) {
        LockIconTipsController lockIconTipsController = this.this$0;
        lockIconTipsController.updateSlideLockTipsIfNeeded("onKeyguardVisibilityChanged");
        LockIconTipsController.access$updateTipsWidthIfNeed(lockIconTipsController);
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onSuperPowerSaveChanged(boolean z) {
        LockIconTipsController lockIconTipsController = this.this$0;
        lockIconTipsController.updateSlideLockTipsIfNeeded("onSuperPowerSaveChanged");
        LockIconTipsController.access$updateTipsWidthIfNeed(lockIconTipsController);
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onTrustChanged(int i) {
        LockIconTipsController lockIconTipsController = this.this$0;
        lockIconTipsController.updateSlideLockTipsIfNeeded("onTrustChanged");
        lockIconTipsController.lastTrustState.put(KeyguardUpdateMonitor.getCurrentUser(), lockIconTipsController.keyguardUpdateMonitor.getUserHasTrust(KeyguardUpdateMonitor.getCurrentUser()));
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onUserSwitchComplete(int i) {
        this.this$0.displayKeyguardTips(0);
    }
}
