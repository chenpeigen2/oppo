package com.oplus.systemui.biometrics.finger.sidefps;

import android.content.Context;
import android.hardware.biometrics.BiometricSourceType;
import android.hardware.biometrics.SensorProperties;
import android.hardware.fingerprint.FingerprintManager;
import android.hardware.fingerprint.OplusFingerprintManager;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.DependencyEx;
import com.android.systemui.keyguard.security.verify.OplusKeyguardVerifyManagerEx;
import com.android.systemui.statusbar.OlockStateUtil;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.oplus.systemui.biometrics.OplusBiometricAuthController;
import com.oplus.systemui.biometrics.finger.BaseFpControl;
import com.oplus.systemui.biometrics.finger.FingerSwitchHelper;
import com.oplus.systemui.biometrics.finger.KeyguardFpUnlockHelper;
import com.oplus.systemui.biometrics.finger.sidefps.TouchFpAntiMistouchMech;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.feature.KeyguardFeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import java.lang.invoke.VarHandle;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OtherFpControl extends BaseFpControl {
    private final Context context;
    private final FingerprintManager fingerprintManager;
    private final OplusFingerprintManager.FingerprintInputCallback fpInputCallback;
    private CancellationSignal fpTouchCancelSignal;
    private final KeyguardFpUnlockHelper fpUnlockHelper;
    private final KeyguardStateController keyguardStateController;
    private final KeyguardUpdateMonitor keyguardUpdateMonitor;
    private final TouchFpAntiMistouchMech mistouchMech;
    private final OplusBiometricAuthController oplusBiometricAuthController;

    /* JADX WARN: Type inference failed for: r1v1, types: [com.oplus.systemui.biometrics.finger.sidefps.TouchFpAntiMistouchMech$2] */
    public OtherFpControl(Context context, FingerprintManager fingerprintManager, KeyguardFpUnlockHelper keyguardFpUnlockHelper, KeyguardUpdateMonitor keyguardUpdateMonitor, KeyguardStateController keyguardStateController, OplusBiometricAuthController oplusBiometricAuthController) {
        super(context, fingerprintManager, keyguardFpUnlockHelper, keyguardUpdateMonitor, keyguardStateController, oplusBiometricAuthController);
        this.context = context;
        this.fingerprintManager = fingerprintManager;
        this.fpUnlockHelper = keyguardFpUnlockHelper;
        this.keyguardUpdateMonitor = keyguardUpdateMonitor;
        this.keyguardStateController = keyguardStateController;
        this.oplusBiometricAuthController = oplusBiometricAuthController;
        OtherFpControl$fpInputCallback$1 otherFpControl$fpInputCallback$1 = new OtherFpControl$fpInputCallback$1();
        otherFpControl$fpInputCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.fpInputCallback = otherFpControl$fpInputCallback$1;
        final TouchFpAntiMistouchMech touchFpAntiMistouchMech = new TouchFpAntiMistouchMech();
        TouchFpAntiMistouchMech.AnonymousClass1 anonymousClass1 = new TouchFpAntiMistouchMech.AnonymousClass1();
        anonymousClass1.this$0 = touchFpAntiMistouchMech;
        VarHandle.storeStoreFence();
        touchFpAntiMistouchMech.mTouchFpPSensorListener = anonymousClass1;
        touchFpAntiMistouchMech.mContext = context;
        touchFpAntiMistouchMech.mFpControl = this;
        touchFpAntiMistouchMech.mHandler = new Handler(SystemUIThreadUtil.getMainLooper()) { // from class: com.oplus.systemui.biometrics.finger.sidefps.TouchFpAntiMistouchMech.2
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                if (message.what == 1000) {
                    TouchFpAntiMistouchMech.m10163$$Nest$mnotifyUpdateFingerprintListeningState(TouchFpAntiMistouchMech.this, ((Boolean) message.obj).booleanValue());
                }
            }
        };
        VarHandle.storeStoreFence();
        this.mistouchMech = touchFpAntiMistouchMech;
    }

    @Override // com.oplus.systemui.biometrics.finger.BaseFpControl
    public final int fpModeForBiometricAuthenticationSucceeded() {
        boolean zIsFaceAuthStayOnKeyguard = this.oplusBiometricAuthController.isFaceAuthStayOnKeyguard(false);
        boolean zIsFingerprintUnlockEnterDesktop = FingerSwitchHelper.Companion.getInstance(this.context).isFingerprintUnlockEnterDesktop();
        boolean isFaceAuthenticated = this.keyguardUpdateMonitor.getIsFaceAuthenticated();
        boolean zIsFingerprintAuthenticated = this.keyguardUpdateMonitor.isFingerprintAuthenticated();
        if (!zIsFaceAuthStayOnKeyguard && isFaceAuthenticated) {
            setStopReason("BiometricAuthSuccess by Face");
            return 1;
        }
        if (zIsFingerprintUnlockEnterDesktop && zIsFingerprintAuthenticated) {
            setStopReason("BiometricAuthSuccess by Fingerprint");
            return 1;
        }
        if (isFaceAuthenticated) {
            if (getFpTouch()) {
                KgdLogUtil.i(BaseFpControl.TAG, "checkFpMode, BiometricAuthSuccess but Fp touch-down");
                return 0;
            }
            KgdLogUtil.i(BaseFpControl.TAG, "checkFpMode, BiometricAuthSuccess, Face-StayOn keyguard");
            return 2;
        }
        if (zIsFingerprintAuthenticated) {
            KgdLogUtil.i(BaseFpControl.TAG, "checkFpMode, BiometricAuthSuccess, Fingerprint-StayOn keyguard");
            return 2;
        }
        KgdLogUtil.i(BaseFpControl.TAG, "checkFpMode, mBiometricAuthSuccess");
        return 1;
    }

    @Override // com.oplus.systemui.biometrics.finger.BaseFpControl
    public final int fpModeForDetect() {
        if (OlockStateUtil.INSTANCE.getSafeModeEnable() && (!OlockStateUtil.isNeedShowFingerprint || OlockStateUtil.isInOlockHomePage)) {
            if (!LogUtil.getNormalDebug() || !LogUtil.isTagValid("Keyguard")) {
                return 1;
            }
            Log.d("SystemUi--Keyguard", "BaseFpControl-->safemode, stop fp touch mode");
            return 1;
        }
        OplusKeyguardVerifyManagerEx oplusKeyguardVerifyManager = ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusKeyguardVerifyManager();
        if (!oplusKeyguardVerifyManager.needVerify() || this.keyguardUpdateMonitor.getSecureLockDeviceListeningForBiometrics()) {
            if (this.oplusBiometricAuthController.getShouldStrongBiometricLockoutAttemptDeadline()) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    Log.d("SystemUi--Keyguard", "BaseFpControl-->fpModeForDetect, lock out, return");
                    return 2;
                }
            } else if (this.keyguardUpdateMonitor.isUnlockingWithBiometricAllowed(BiometricSourceType.FINGERPRINT)) {
                if (!oplusKeyguardVerifyManager.isSystemReboot() || !oplusKeyguardVerifyManager.needVerifyPwdWhenSysRebooted() || this.keyguardUpdateMonitor.getIsSecureLockDeviceEnabled()) {
                    return -1;
                }
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    Log.d("SystemUi--Keyguard", "BaseFpControl-->fpModeForDetect, need verify Pwd when SystemRebooted");
                }
            } else if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "BaseFpControl-->fpModeForDetect, isUnlockingWithBiometricAllowed is false");
                return 2;
            }
        } else if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "BaseFpControl-->fpModeForDetect, need verify password");
            return 2;
        }
        return 2;
    }

    @Override // com.oplus.systemui.biometrics.finger.BaseFpControl
    public final int fpModeForKeyguardNotShowing() {
        if (!getFingerprintStateHelper().isLockLater && !getFingerprintStateHelper().isPendingLock) {
            return 1;
        }
        KgdLogUtil.i(BaseFpControl.TAG, "checkFpMode, keyguard will lock later");
        return -1;
    }

    public final boolean isInFpTouchMode() {
        CancellationSignal cancellationSignal = this.fpTouchCancelSignal;
        if (cancellationSignal == null) {
            return false;
        }
        cancellationSignal.getClass();
        return !cancellationSignal.isCanceled();
    }

    @Override // com.oplus.systemui.biometrics.finger.BaseFpControl
    public final boolean isInMistouch() {
        boolean z;
        TouchFpAntiMistouchMech touchFpAntiMistouchMech = this.mistouchMech;
        synchronized (touchFpAntiMistouchMech.mTouchFpPSensorListener) {
            try {
                z = touchFpAntiMistouchMech.mFpControl.isDeviceOff() && touchFpAntiMistouchMech.mDeviceApproached;
            } finally {
            }
        }
        return z;
    }

    @Override // com.oplus.systemui.biometrics.finger.BaseFpControl
    public final void notifyFpAuthStarted() {
        this.mistouchMech.updateTouchFpPSensorListenerState(true);
    }

    @Override // com.oplus.systemui.biometrics.finger.BaseFpControl
    public final void notifyFpAuthStopped() {
        this.mistouchMech.updateTouchFpPSensorListenerState(false);
        onFpTouch(false);
    }

    @Override // com.oplus.systemui.biometrics.finger.BaseFpControl
    public final void notifyFpTouchMode(boolean z) {
        SensorProperties sensorProperties;
        Integer numValueOf = null;
        if (!z) {
            if (isInFpTouchMode()) {
                CancellationSignal cancellationSignal = this.fpTouchCancelSignal;
                cancellationSignal.getClass();
                cancellationSignal.cancel();
                this.fpTouchCancelSignal = null;
                onFpTouch(false);
                KgdLogUtil.i(BaseFpControl.TAG, "stopFpTouchMode");
                this.mistouchMech.updateTouchFpPSensorListenerState(false);
                return;
            }
            return;
        }
        KeyguardFeatureOption.INSTANCE.getClass();
        if (KeyguardFeatureOption.isSupportSidefps() && this.fingerprintManager != null && this.fpTouchCancelSignal == null) {
            this.fpTouchCancelSignal = new CancellationSignal();
            FingerprintManager fingerprintManager = this.fingerprintManager;
            List sensorProperties2 = fingerprintManager != null ? fingerprintManager.getSensorProperties() : null;
            if (sensorProperties2 != null && sensorProperties2.isEmpty()) {
                KgdLogUtil.w(BaseFpControl.TAG, "startFpTouchMode , sensorProperties empty");
                return;
            }
            if (sensorProperties2 != null && (sensorProperties = (SensorProperties) sensorProperties2.get(0)) != null) {
                numValueOf = Integer.valueOf(sensorProperties.getSensorId());
            }
            if (numValueOf != null) {
                getOplusFingerprintManager().setTouchEventListener(this.fpInputCallback, this.fpTouchCancelSignal, numValueOf.intValue());
            }
            this.mistouchMech.updateTouchFpPSensorListenerState(true);
        }
    }

    @Override // com.oplus.systemui.biometrics.finger.BaseFpControl
    public final void onFpTouch(boolean z) {
        if (getFpTouch() == z) {
            return;
        }
        setFpTouch(z);
        if (this.fpTouchCancelSignal != null || this.keyguardUpdateMonitor.hasFingerprintCancelSignal()) {
            if (this.fpTouchCancelSignal != null) {
                this.fpUnlockHelper.notifyTouchForSideFp(getFpTouch());
            }
            if (!z) {
                KeyguardUpdateMonitor keyguardUpdateMonitor = this.keyguardUpdateMonitor;
                if (keyguardUpdateMonitor.mDeviceInteractive && !keyguardUpdateMonitor.mKeyguardShowing && getFingerprintStateHelper().isLockLater) {
                    getFingerprintStateHelper().setLockLater(false);
                }
            }
            OplusLockIconView$$ExternalSyntheticOutline0.m5137m("onFpTouch ", BaseFpControl.TAG, z);
        }
    }
}
