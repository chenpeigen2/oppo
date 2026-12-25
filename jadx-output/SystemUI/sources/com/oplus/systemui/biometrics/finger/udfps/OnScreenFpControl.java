package com.oplus.systemui.biometrics.finger.udfps;

import android.content.Context;
import android.hardware.fingerprint.FingerprintManager;
import android.os.Handler;
import android.util.Log;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.systemui.DependencyEx;
import com.android.systemui.keyguard.security.verify.OplusKeyguardVerifyManagerEx;
import com.android.systemui.statusbar.OlockStateUtil;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.oplus.charge.viewmodel.OplusChargeAnimController$$ExternalSyntheticOutline0;
import com.oplus.systemui.aod.common.AodManager;
import com.oplus.systemui.biometrics.OplusBiometricAuthController;
import com.oplus.systemui.biometrics.finger.BaseFpControl;
import com.oplus.systemui.biometrics.finger.FingerprintStateHelper;
import com.oplus.systemui.biometrics.finger.KeyguardFingerprintUtils;
import com.oplus.systemui.biometrics.finger.KeyguardFpUnlockHelper;
import com.oplus.systemui.biometrics.finger.udfps.OnScreenFpAntiMissTouchMach;
import com.oplus.systemui.scene.OplusSceneModeObserver;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OnScreenFpControl extends BaseFpControl {
    private final Context context;
    private final FingerprintManager fingerprintManager;
    private final KeyguardFpUnlockHelper fpUnlockHelper;
    private final KeyguardStateController keyguardStateController;
    private final KeyguardUpdateMonitor keyguardUpdateMonitor;
    private final OnScreenFpAntiMissTouchMach mistouchMech;
    private final OplusBiometricAuthController oplusBiometricAuthController;
    private final OnScreenFpSwitchHelper switchHelper;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.biometrics.finger.udfps.OnScreenFpControl$notifyOnDreamingStarted$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ OnScreenFpControl this$0;

        @Override // java.lang.Runnable
        public final void run() {
            this.this$0.notifyUpdateFingerprintListeningState();
        }
    }

    public OnScreenFpControl(Context context, FingerprintManager fingerprintManager, KeyguardFpUnlockHelper keyguardFpUnlockHelper, KeyguardUpdateMonitor keyguardUpdateMonitor, KeyguardStateController keyguardStateController, OplusBiometricAuthController oplusBiometricAuthController) {
        super(context, fingerprintManager, keyguardFpUnlockHelper, keyguardUpdateMonitor, keyguardStateController, oplusBiometricAuthController);
        this.context = context;
        this.fingerprintManager = fingerprintManager;
        this.fpUnlockHelper = keyguardFpUnlockHelper;
        this.keyguardUpdateMonitor = keyguardUpdateMonitor;
        this.keyguardStateController = keyguardStateController;
        this.oplusBiometricAuthController = oplusBiometricAuthController;
        OnScreenFpAntiMissTouchMach onScreenFpAntiMissTouchMach = new OnScreenFpAntiMissTouchMach();
        OnScreenFpAntiMissTouchMach.AnonymousClass1 anonymousClass1 = new OnScreenFpAntiMissTouchMach.AnonymousClass1();
        anonymousClass1.this$0 = onScreenFpAntiMissTouchMach;
        VarHandle.storeStoreFence();
        onScreenFpAntiMissTouchMach.mWakeUpCallback = anonymousClass1;
        OnScreenFpAntiMissTouchMach.AnonymousClass2 anonymousClass2 = new OnScreenFpAntiMissTouchMach.AnonymousClass2(0);
        anonymousClass2.this$0 = onScreenFpAntiMissTouchMach;
        VarHandle.storeStoreFence();
        onScreenFpAntiMissTouchMach.mStartTask = anonymousClass2;
        OnScreenFpAntiMissTouchMach.AnonymousClass2 anonymousClass22 = new OnScreenFpAntiMissTouchMach.AnonymousClass2(1);
        anonymousClass22.this$0 = onScreenFpAntiMissTouchMach;
        VarHandle.storeStoreFence();
        onScreenFpAntiMissTouchMach.mStopTask = anonymousClass22;
        OnScreenFpAntiMissTouchMach$$ExternalSyntheticLambda0 onScreenFpAntiMissTouchMach$$ExternalSyntheticLambda0 = new OnScreenFpAntiMissTouchMach$$ExternalSyntheticLambda0(0);
        onScreenFpAntiMissTouchMach$$ExternalSyntheticLambda0.f$0 = onScreenFpAntiMissTouchMach;
        VarHandle.storeStoreFence();
        onScreenFpAntiMissTouchMach.mLockoutRunnable = onScreenFpAntiMissTouchMach$$ExternalSyntheticLambda0;
        onScreenFpAntiMissTouchMach.mContext = context;
        onScreenFpAntiMissTouchMach.mHandler = new Handler(KeyguardFingerprintUtils.getWorkerThread().getLooper());
        onScreenFpAntiMissTouchMach.mFpControl = this;
        this.mistouchMech = onScreenFpAntiMissTouchMach;
        this.switchHelper = OnScreenFpSwitchHelper.Companion.getInstance(context);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x014c  */
    @Override // com.oplus.systemui.biometrics.finger.BaseFpControl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int fpModeForCustom() {
        /*
            Method dump skipped, instructions count: 511
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.biometrics.finger.udfps.OnScreenFpControl.fpModeForCustom():int");
    }

    @Override // com.oplus.systemui.biometrics.finger.BaseFpControl
    public final int fpModeForDetect() {
        boolean zIsBouncerShowing = this.keyguardUpdateMonitor.isBouncerShowing();
        boolean zIsKeyguardVisible$1 = this.keyguardUpdateMonitor.isKeyguardVisible$1();
        OplusChargeAnimController$$ExternalSyntheticOutline0.m(BaseFpControl.TAG, TextFieldImplKt$$ExternalSyntheticOutline0.m("fpModeForDetect: isBouncerShowing=", ", isKeyguardVisible=", ", isLockedOutStateChanging=", zIsBouncerShowing, zIsKeyguardVisible$1), this.keyguardUpdateMonitor.mOplusKeyguardUpdateMonitor.isLockedOutStateChanging);
        if (OlockStateUtil.INSTANCE.getSafeModeEnable() && (!OlockStateUtil.isNeedShowFingerprint || OlockStateUtil.isInOlockHomePage)) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "BaseFpControl-->safemode, stop fp touch mode");
            }
            return 1;
        }
        if (((this.keyguardUpdateMonitor.isBouncerShowing() || (!(this.keyguardUpdateMonitor.isKeyguardVisible$1() || OplusSceneModeObserver.Companion.getInstance(this.context).isInDeepBrickMode) || this.keyguardUpdateMonitor.mOplusKeyguardUpdateMonitor.isLockedOutStateChanging)) && this.oplusBiometricAuthController.getFpLockoutAttemptDeadline() > 0) || (this.oplusBiometricAuthController.getFaceLockoutAttemptDeadline() > 0 && this.keyguardUpdateMonitor.isFaceClass3())) {
            setStopReason("fp or strong face lock out");
            return 1;
        }
        OplusKeyguardVerifyManagerEx oplusKeyguardVerifyManager = ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusKeyguardVerifyManager();
        if (!oplusKeyguardVerifyManager.isSystemReboot() || !oplusKeyguardVerifyManager.needVerifyPwdWhenSysRebooted() || this.keyguardUpdateMonitor.getIsSecureLockDeviceEnabled()) {
            return -1;
        }
        setStopReason("need verify Pwd when SystemRebooted");
        return 1;
    }

    @Override // com.oplus.systemui.biometrics.finger.BaseFpControl
    public final boolean isInMistouch() {
        return false;
    }

    @Override // com.oplus.systemui.biometrics.finger.BaseFpControl
    public final void notifyOnDreamingStarted() {
        Handler workHandler;
        this.isDreamingStart = true;
        if (!this.keyguardUpdateMonitor.isFingerprintDetectionRunning() && (workHandler = KeyguardFingerprintUtils.INSTANCE.getWorkHandler()) != null) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = this;
            VarHandle.storeStoreFence();
            workHandler.postDelayed(anonymousClass1, KeyguardFingerprintUtils.getDreamingDelay(this.context));
        }
        registerSensorForAod(false);
    }

    @Override // com.oplus.systemui.biometrics.finger.BaseFpControl
    public final void notifyOnDreamingStopped() {
        this.isDreamingStart = false;
        this.mistouchMech.unregisterSensorForAod();
    }

    @Override // com.oplus.systemui.biometrics.finger.BaseFpControl
    public final void notifyOnScreenTurnedOff() {
        this.screenTurnedOff = true;
        if (this.isDreamingStart) {
            registerSensorForAod(false);
        }
    }

    @Override // com.oplus.systemui.biometrics.finger.BaseFpControl
    public final void notifyOnScreenTurnedOn() {
        this.screenTurnedOff = false;
        this.fpUnlockHelper.updateFingerprintListeningState();
        this.mistouchMech.unregisterSensorForAod();
    }

    @Override // com.oplus.systemui.biometrics.finger.BaseFpControl
    public final void notifyOnScreenTurningOn() {
        this.mistouchMech.unregisterSensorForAod();
    }

    @Override // com.oplus.systemui.biometrics.finger.BaseFpControl
    public final void onFpLockoutReset() {
        OnScreenFpSwitchHelper onScreenFpSwitchHelper = this.switchHelper;
        onScreenFpSwitchHelper.getClass();
        if (onScreenFpSwitchHelper.showInScreenOff) {
            OnScreenFpAntiMissTouchMach onScreenFpAntiMissTouchMach = this.mistouchMech;
            Handler handler = onScreenFpAntiMissTouchMach.mHandler;
            OnScreenFpAntiMissTouchMach$$ExternalSyntheticLambda0 onScreenFpAntiMissTouchMach$$ExternalSyntheticLambda0 = onScreenFpAntiMissTouchMach.mLockoutRunnable;
            if (onScreenFpAntiMissTouchMach.mContinueUsingFp) {
                handler.removeCallbacks(onScreenFpAntiMissTouchMach$$ExternalSyntheticLambda0);
                handler.post(onScreenFpAntiMissTouchMach$$ExternalSyntheticLambda0);
            }
        }
    }

    @Override // com.oplus.systemui.biometrics.finger.BaseFpControl
    public final void registerSensorForAod(boolean z) {
        OnScreenFpSwitchHelper companion;
        LogUtil.i$default(LogUtil.TAG_AOD, BaseFpControl.TAG, "registerSensorForAod", null, 8);
        if (getScreenTurnedOff() && AodManager.getInstance(this.context).isPortrait()) {
            OnScreenFpSwitchHelper onScreenFpSwitchHelper = this.switchHelper;
            boolean z2 = false;
            boolean z3 = (onScreenFpSwitchHelper != null && onScreenFpSwitchHelper.showInScreenOff) || ((companion = OnScreenFpSwitchHelper.Companion.getInstance(this.context)) != null && companion.needEnterDozeForBlindUnlock(this.context));
            OnScreenFpSwitchHelper onScreenFpSwitchHelper2 = this.switchHelper;
            if (onScreenFpSwitchHelper2 != null && onScreenFpSwitchHelper2.showInScreenOff && FingerprintStateHelper.Companion.getInstance(this.context).isLockLater && !z && !this.keyguardUpdateMonitor.isFingerprintDetectionRunning()) {
                z2 = true;
            }
            if (!z3 || z2) {
                return;
            }
            OnScreenFpAntiMissTouchMach onScreenFpAntiMissTouchMach = this.mistouchMech;
            OnScreenFpSwitchHelper onScreenFpSwitchHelper3 = this.switchHelper;
            onScreenFpSwitchHelper3.getClass();
            onScreenFpAntiMissTouchMach.mContinueUsingFp = onScreenFpSwitchHelper3.continueUsingFp;
            OnScreenFpAntiMissTouchMach.AnonymousClass2 anonymousClass2 = onScreenFpAntiMissTouchMach.mStartTask;
            Handler handler = onScreenFpAntiMissTouchMach.mHandler;
            if (!handler.hasCallbacks(anonymousClass2)) {
                handler.post(anonymousClass2);
            }
            handler.removeCallbacks(onScreenFpAntiMissTouchMach.mStopTask);
        }
    }
}
