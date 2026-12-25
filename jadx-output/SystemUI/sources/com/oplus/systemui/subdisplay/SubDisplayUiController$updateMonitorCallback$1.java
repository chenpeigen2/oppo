package com.oplus.systemui.subdisplay;

import android.hardware.biometrics.BiometricSourceType;
import android.os.Bundle;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.oplusos.keyguard.utils.KgdLogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SubDisplayUiController$updateMonitorCallback$1 extends KeyguardUpdateMonitorCallback {
    public /* synthetic */ SubDisplayUiController this$0;

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onBiometricAcquired(BiometricSourceType biometricSourceType, int i) {
        SubDisplayUiController subDisplayUiController = this.this$0;
        if (subDisplayUiController.getState() == 1) {
            return;
        }
        int state = subDisplayUiController.getState();
        if (biometricSourceType == BiometricSourceType.FINGERPRINT) {
            if (i == 0) {
                state = 7;
            } else if (i == 1) {
                state = 9;
            } else if (i == 5) {
                state = 8;
            }
        }
        subDisplayUiController.updateLockState(state, 0, false);
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onBiometricError(int i, String str, BiometricSourceType biometricSourceType) {
        SubDisplayUiController subDisplayUiController = this.this$0;
        if (subDisplayUiController.getState() == 1) {
            return;
        }
        int state = subDisplayUiController.getState();
        if (biometricSourceType == BiometricSourceType.FINGERPRINT) {
            if (i == 7 || i == 9) {
                state = 11;
            }
        } else if (biometricSourceType == BiometricSourceType.FACE) {
            if (i == 5) {
                state = 17;
            } else if (i == 7 || i == 9) {
                state = 6;
            }
        }
        subDisplayUiController.updateLockState(state, 0, false);
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onBiometricHelp(int i, String str, BiometricSourceType biometricSourceType) {
        SubDisplayUiController subDisplayUiController = this.this$0;
        if (subDisplayUiController.getState() == 1) {
            return;
        }
        int state = subDisplayUiController.getState();
        if (biometricSourceType == BiometricSourceType.FINGERPRINT) {
            if (i == -1) {
                state = 10;
            }
        } else if (biometricSourceType == BiometricSourceType.FACE && i == -2) {
            state = 5;
        }
        subDisplayUiController.updateLockState(state, 0, false);
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onKeyguardVisibilityChanged(boolean z) {
        SubDisplayUiController subDisplayUiController = this.this$0;
        if (subDisplayUiController.showing == ((KeyguardStateControllerImpl) ((KeyguardStateController) subDisplayUiController.keyguardStateControllerLazy.get())).mShowing) {
            return;
        }
        subDisplayUiController.showing = ((KeyguardStateControllerImpl) ((KeyguardStateController) subDisplayUiController.keyguardStateControllerLazy.get())).mShowing;
        if (subDisplayUiController.secure) {
            subDisplayUiController.updateLockState(!subDisplayUiController.showing ? 1 : 0, 0, false);
        }
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onSimStateChanged(int i, int i2, int i3) {
        SubDisplayUiController subDisplayUiController = this.this$0;
        boolean zIsSimPinSecure = ((KeyguardUpdateMonitor) subDisplayUiController.keyguardUpdateMonitorLazy.get()).isSimPinSecure();
        int i4 = subDisplayUiController.simState;
        subDisplayUiController.refreshSimState(zIsSimPinSecure);
        if (zIsSimPinSecure == subDisplayUiController.simSecure && i4 == i3) {
            return;
        }
        int i5 = subDisplayUiController.simState;
        Bundle bundle = new Bundle();
        bundle.putBoolean("sim_secure_state", zIsSimPinSecure);
        bundle.putInt("sim_state", i5);
        subDisplayUiController.sendMessage(11, bundle, false);
        subDisplayUiController.simSecure = zIsSimPinSecure;
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onStrongAuthStateChanged(int i) {
        SubDisplayUiController subDisplayUiController = this.this$0;
        int strongAuthForUser = ((KeyguardUpdateMonitor) subDisplayUiController.keyguardUpdateMonitorLazy.get()).getStrongAuthTracker().getStrongAuthForUser(KeyguardUpdateMonitor.getCurrentUser());
        KgdLogUtil.i("SubDisplayUiControl", "strongAuth:" + strongAuthForUser + " userId:" + i);
        Bundle bundle = new Bundle();
        bundle.putInt("strong_auth_state", strongAuthForUser);
        bundle.putBoolean("force_update", false);
        subDisplayUiController.sendMessage(3, bundle, true);
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onTrustChanged(int i) {
        SubDisplayUiController subDisplayUiController = this.this$0;
        boolean userHasTrust = ((KeyguardUpdateMonitor) subDisplayUiController.keyguardUpdateMonitorLazy.get()).getUserHasTrust(i);
        if (subDisplayUiController.trustEnable == userHasTrust) {
            return;
        }
        subDisplayUiController.trustEnable = userHasTrust;
        if (subDisplayUiController.secure) {
            OplusLockIconView$$ExternalSyntheticOutline0.m5137m("onTrustChanged mTrustEnable", "SubDisplayUiControl", userHasTrust);
            subDisplayUiController.updateLockState(subDisplayUiController.trustEnable ? 1 : ((KeyguardStateControllerImpl) ((KeyguardStateController) subDisplayUiController.keyguardStateControllerLazy.get())).mShowing ? 0 : subDisplayUiController.getState(), 0, false);
        }
    }
}
