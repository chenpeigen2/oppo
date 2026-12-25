package com.oplus.systemui.biometrics.finger.udfps;

import android.content.res.Resources;
import android.hardware.biometrics.BiometricSourceType;
import android.os.Handler;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.systemui.statusbar.OlockStateUtil$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.oplus.systemui.aod.display.AODDisplayUtil;
import com.oplus.systemui.biometrics.finger.KeyguardFingerprintUtils;
import com.oplus.systemui.biometrics.finger.udfps.OnScreenFingerprintUiMech;
import com.oplusos.keyguard.utils.KgdLogUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OnScreenFingerprintUiMech$updateMonitorCallback$1 extends KeyguardUpdateMonitorCallback {
    public /* synthetic */ OnScreenFingerprintUiMech this$0;

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onBiometricAcquired(BiometricSourceType biometricSourceType, int i) {
        if (biometricSourceType == BiometricSourceType.FINGERPRINT) {
            OnScreenFingerprintUiMech onScreenFingerprintUiMech = this.this$0;
            if (i != 5) {
                OnScreenFingerprintUiMech.Companion companion = OnScreenFingerprintUiMech.Companion;
            } else if (onScreenFingerprintUiMech.isTouchDownNow) {
                KgdLogUtil.i("OnScreenFingerprintUiMech", "Fingerprint is touch down now , need notify fingerprint acquired too fast");
                onScreenFingerprintUiMech.onFpTouch(false);
            }
        }
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onBiometricAuthFailed(BiometricSourceType biometricSourceType) {
        OnScreenFingerprintUiMech onScreenFingerprintUiMech = this.this$0;
        if (biometricSourceType == BiometricSourceType.FINGERPRINT) {
            onScreenFingerprintUiMech.mFingerprintFailCode = 0;
            OnScreenFingerprintUiMech.Companion companion = OnScreenFingerprintUiMech.Companion;
            if (!companion.getFINGERPRINT_BLOCK_POLICY_ENABLED()) {
                companion.resetDisplayPowerOnAuthFailureIfNeeded(onScreenFingerprintUiMech.context);
                synchronized (onScreenFingerprintUiMech) {
                    onScreenFingerprintUiMech.showInAOD = -1;
                }
            }
            OnScreenFingerprintUiMech$touchEvent$2 onScreenFingerprintUiMech$touchEvent$2 = new OnScreenFingerprintUiMech$touchEvent$2(8);
            onScreenFingerprintUiMech$touchEvent$2.this$0 = onScreenFingerprintUiMech;
            VarHandle.storeStoreFence();
            KeyguardFingerprintUtils.runOnWorkThread(onScreenFingerprintUiMech$touchEvent$2);
        }
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onBiometricAuthenticated(int i, BiometricSourceType biometricSourceType, boolean z) {
        OnScreenFingerprintUiMech onScreenFingerprintUiMech = this.this$0;
        if (biometricSourceType == BiometricSourceType.FINGERPRINT) {
            if (!OnScreenFingerprintUiMech.Companion.getFINGERPRINT_BLOCK_POLICY_ENABLED()) {
                OnScreenFingerprintUiMech.shouldResetDisplayPowerOnAuthFailure.set(false);
                AODDisplayUtil.getInstance(onScreenFingerprintUiMech.context).setFpBlockRequestState(false);
            }
            OnScreenFingerprintUiMech$touchEvent$2 onScreenFingerprintUiMech$touchEvent$2 = new OnScreenFingerprintUiMech$touchEvent$2(9);
            onScreenFingerprintUiMech$touchEvent$2.this$0 = onScreenFingerprintUiMech;
            VarHandle.storeStoreFence();
            KeyguardFingerprintUtils.runOnWorkThread(onScreenFingerprintUiMech$touchEvent$2);
        }
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onBiometricError(int i, String str, BiometricSourceType biometricSourceType) {
        if (biometricSourceType == BiometricSourceType.FINGERPRINT) {
            OnScreenFingerprintUiMech onScreenFingerprintUiMech = this.this$0;
            onScreenFingerprintUiMech.mFingerprintFailCode = i;
            OnScreenFingerprintUiMech$touchEvent$2 onScreenFingerprintUiMech$touchEvent$2 = new OnScreenFingerprintUiMech$touchEvent$2(10);
            onScreenFingerprintUiMech$touchEvent$2.this$0 = onScreenFingerprintUiMech;
            VarHandle.storeStoreFence();
            KeyguardFingerprintUtils.runOnWorkThread(onScreenFingerprintUiMech$touchEvent$2);
        }
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onBiometricRunningStateChanged(BiometricSourceType biometricSourceType, boolean z) {
        OnScreenFingerprintIcon onScreenFingerprintIcon;
        OnScreenFingerprintUiMech onScreenFingerprintUiMech = this.this$0;
        if (biometricSourceType != BiometricSourceType.FINGERPRINT || !z || onScreenFingerprintUiMech.fpIcon == null || (onScreenFingerprintIcon = onScreenFingerprintUiMech.fpIcon) == null) {
            return;
        }
        onScreenFingerprintIcon.sendFpCmdIfNeed();
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onDreamingStateChanged(boolean z) {
        OnScreenFingerprintUiMech onScreenFingerprintUiMech = this.this$0;
        OnScreenFingerprintUiMech$updateFpIconAlpha$1 onScreenFingerprintUiMech$updateFpIconAlpha$1 = new OnScreenFingerprintUiMech$updateFpIconAlpha$1(3);
        onScreenFingerprintUiMech$updateFpIconAlpha$1.$focus = z;
        onScreenFingerprintUiMech$updateFpIconAlpha$1.this$0 = onScreenFingerprintUiMech;
        VarHandle.storeStoreFence();
        OnScreenFingerprintUiMech.Companion companion = OnScreenFingerprintUiMech.Companion;
        KeyguardFingerprintUtils.updateOpticalUI(onScreenFingerprintUiMech$updateFpIconAlpha$1);
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onKeyguardBouncerStateChanged(boolean z) {
        OnScreenFingerprintUiMech onScreenFingerprintUiMech = this.this$0;
        onScreenFingerprintUiMech.bouncerShowing = z;
        onScreenFingerprintUiMech.updateFpIconColor();
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onKeyguardVisibilityChanged(boolean z) {
        OnScreenFingerprintUiMech onScreenFingerprintUiMech = this.this$0;
        boolean z2 = ((KeyguardStateControllerImpl) onScreenFingerprintUiMech.keyguardStateController).mOccluded;
        if (onScreenFingerprintUiMech.fpIcon == null || onScreenFingerprintUiMech.pressedIcon == null) {
            return;
        }
        OlockStateUtil$$ExternalSyntheticOutline0.m("onKeyguardVisibilityChanged occluded = ", ",visible:", "OnScreenFingerprintUiMech", z2, z);
        Handler handler = onScreenFingerprintUiMech.workerHandler;
        if (handler != null) {
            OnScreenFingerprintUiMech$touchEvent$2 onScreenFingerprintUiMech$touchEvent$2 = new OnScreenFingerprintUiMech$touchEvent$2(11);
            onScreenFingerprintUiMech$touchEvent$2.this$0 = onScreenFingerprintUiMech;
            VarHandle.storeStoreFence();
            handler.post(onScreenFingerprintUiMech$touchEvent$2);
        }
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onOSThemeChanged() throws Resources.NotFoundException {
        this.this$0.loadAnimDrawables();
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onPhoneStateChanged(int i) {
        OnScreenFingerprintUiMech.Companion companion = OnScreenFingerprintUiMech.Companion;
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onResolutionChanged() {
        this.this$0.handleResolutionChanged();
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onUserSwitchComplete(int i) {
        this.this$0.needDoFadeInAnimation = false;
        OnScreenBrightnessUtils.Companion.getInstance(this.this$0.context).registerObserver(i);
    }
}
