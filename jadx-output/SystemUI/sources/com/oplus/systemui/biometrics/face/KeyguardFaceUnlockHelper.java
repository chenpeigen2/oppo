package com.oplus.systemui.biometrics.face;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.hardware.SensorPrivacyManager;
import android.hardware.biometrics.BiometricSourceType;
import android.hardware.face.OplusFaceManager;
import android.os.Handler;
import android.os.Looper;
import android.view.WindowManager;
import android.widget.Toast;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.Dependency;
import com.android.systemui.R;
import com.android.systemui.bouncer.domain.interactor.PrimaryBouncerInteractor;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.deviceentry.shared.FaceAuthUiEvent;
import com.android.systemui.keyguard.KeyguardViewMediator;
import com.android.systemui.keyguard.ScreenLifecycle;
import com.android.systemui.keyguard.WakefulnessLifecycle;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.statusbar.OlockStateUtil$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.StatusBarStateControllerImpl;
import com.android.systemui.statusbar.SysuiStatusBarStateController;
import com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.heytap.accessory.constant.AFConstants;
import com.oplus.charge.viewmodel.OplusChargeAnimController$$ExternalSyntheticOutline0;
import com.oplus.keyguard.OplusKeyguardVibratorHelper;
import com.oplus.keyguard.utils.OplusSwitchUserUtil;
import com.oplus.systemui.aod.display.AODDisplayUtil;
import com.oplus.systemui.biometrics.OplusBiometricAuthController;
import com.oplus.systemui.biometrics.face.filllight.KeyguardFaceUnlockFillLightCtrl;
import com.oplus.systemui.biometrics.finger.FingerSwitchHelper;
import com.oplus.systemui.common.flavor.OplusFlavorManager;
import com.oplus.systemui.subdisplay.OplusSubDisplayUtils;
import com.oplusos.keyguard.utils.KeyguardThreadUtil;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.feature.KeyguardFeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import com.oplusos.systemui.navigationbar.devicestate.DeviceStateController;
import com.oplusos.systemui.util.OpUtils;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class KeyguardFaceUnlockHelper {
    public boolean mAlarmExitOnKeyguard;
    public boolean mBouncerPartiallyVisible;
    public BroadcastDispatcher mBroadcastDispatcher;
    public boolean mCancelByTimeout;
    public ConfigurationController mConfigurationController;
    public Context mContext;
    public boolean mExternallyEnabled;
    public int mFaceFailCode;
    public KeyguardFaceMotorControl mFaceMotorControl;
    public FaceAuthUiEvent mFaceStartType;
    public FaceSwitchHelper mFaceSwitchHelper;
    public AnonymousClass1 mFaceTimeoutDetectRunnable;
    public KeyguardFaceUnlockFillLightCtrl mFillLightCtrl;
    public Handler mHandler;
    public boolean mHasInit;
    public boolean mIsDebugLog;
    public boolean mIsNoFace;
    public boolean mIsOccluded;
    public boolean mIsRegisterSensor;
    public AnonymousClass4 mKeyguardStateCallback;
    public KeyguardStateController mKeyguardStateController;
    public Lazy mKeyguardViewMediatorLazy;
    public int mLastFoldState;
    public AtomicBoolean mNeedRetryFaceAuth;
    public OplusBiometricAuthController mOplusBiometricAuthController;
    public OplusFaceManager mOplusFaceManager;
    public Lazy mOplusFlavorManagerLazy;
    public Lazy mOplusKeyguardVibratorHelperLazy;
    public Lazy mOplusSwitchUserUtilLazy;
    public boolean mPowerOff;
    public boolean mPowerOn;
    public AnonymousClass6 mScreenLifeObserver;
    public ScreenLifecycle mScreenLifecycle;
    public AnonymousClass7 mSensorListener;
    public SensorManager mSensorManager;
    public SensorPrivacyManager mSensorPrivacyManager;
    public AnonymousClass2 mStateChangedListener;
    public StatusBarKeyguardViewManager mStatusBarKeyguardViewManager;
    public AnonymousClass1 mStopFillLightControlDelayRunnable;
    public KeyguardUpdateMonitor mUpdateMonitor;
    public KeyguardUpdateMonitorCallback mUpdateMonitorCallback;
    public AnonymousClass5 mWakefulnessLifeObserver;
    public WakefulnessLifecycle mWakefulnessLifecycle;
    public WindowManager mWindowManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.biometrics.face.KeyguardFaceUnlockHelper$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public final class AnonymousClass1 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ KeyguardFaceUnlockHelper this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    if (LogUtil.getNormalDebug()) {
                        KgdLogUtil.d("KeyguardFaceUnlockHelper", "Face detect timeout");
                    }
                    int i = this.this$0.mFaceFailCode;
                    Map map = KeyguardFaceUnlockStatistic.sFaceUnlockFailReasonCntMap;
                    KeyguardFaceUnlockStatistic$$ExternalSyntheticLambda0 keyguardFaceUnlockStatistic$$ExternalSyntheticLambda0 = new KeyguardFaceUnlockStatistic$$ExternalSyntheticLambda0();
                    keyguardFaceUnlockStatistic$$ExternalSyntheticLambda0.f$0 = i;
                    VarHandle.storeStoreFence();
                    KeyguardThreadUtil.runOnWorkThread(keyguardFaceUnlockStatistic$$ExternalSyntheticLambda0);
                    KeyguardFaceUnlockHelper keyguardFaceUnlockHelper = this.this$0;
                    KeyguardFaceUnlockStatistic.collectDataOfFaceUnlockFailEventWhileFillLight(keyguardFaceUnlockHelper.mContext, keyguardFaceUnlockHelper.mFaceFailCode, false);
                    KeyguardFaceUnlockHelper keyguardFaceUnlockHelper2 = this.this$0;
                    keyguardFaceUnlockHelper2.mIsNoFace = true;
                    keyguardFaceUnlockHelper2.mCancelByTimeout = true;
                    if (!OpUtils.isUseOpFacelock()) {
                        if (this.this$0.mUpdateMonitor.isFaceAuthOrDetectionRunning() && !((OplusFlavorManager) this.this$0.mOplusFlavorManagerLazy.get()).getPalmUnlockController().shouldFilterOutAuthVibrate()) {
                            ((OplusKeyguardVibratorHelper) this.this$0.mOplusKeyguardVibratorHelperLazy.get()).vibrateShortWhenVerify();
                        }
                        this.this$0.mUpdateMonitor.cancelFaceAuth();
                        break;
                    } else if (LogUtil.getNormalDebug()) {
                        KgdLogUtil.d("KeyguardFaceUnlockHelper", "face timeout when isUseOpFacelock");
                        break;
                    }
                    break;
                default:
                    if (LogUtil.getNormalDebug()) {
                        KgdLogUtil.d("KeyguardFaceUnlockHelper", "stopFillLightControl in delay");
                    }
                    this.this$0.stopFillLightControl(false);
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.biometrics.face.KeyguardFaceUnlockHelper$2, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass2 implements DeviceStateController.StateChangedListener {
        public /* synthetic */ KeyguardFaceUnlockHelper this$0;

        @Override // com.oplusos.systemui.navigationbar.devicestate.DeviceStateController.StateChangedListener
        public final void onStateChanged(int i) {
            if (i == 0 || i == 3) {
                KeyguardFaceUnlockHelper$2$$ExternalSyntheticLambda0 keyguardFaceUnlockHelper$2$$ExternalSyntheticLambda0 = new KeyguardFaceUnlockHelper$2$$ExternalSyntheticLambda0();
                keyguardFaceUnlockHelper$2$$ExternalSyntheticLambda0.f$0 = this;
                keyguardFaceUnlockHelper$2$$ExternalSyntheticLambda0.f$1 = i;
                VarHandle.storeStoreFence();
                SystemUIThreadUtil.runOnUiThread(keyguardFaceUnlockHelper$2$$ExternalSyntheticLambda0);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.biometrics.face.KeyguardFaceUnlockHelper$3, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass3 extends KeyguardUpdateMonitorCallback {
        public /* synthetic */ KeyguardFaceUnlockHelper this$0;

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onBiometricAuthFailed(BiometricSourceType biometricSourceType) {
            KeyguardFaceUnlockHelper keyguardFaceUnlockHelper = this.this$0;
            OplusBiometricAuthController oplusBiometricAuthController = keyguardFaceUnlockHelper.mOplusBiometricAuthController;
            if (biometricSourceType != BiometricSourceType.FACE) {
                return;
            }
            int i = keyguardFaceUnlockHelper.mFaceFailCode;
            if (i == 0 || i == 1 || i == 2 || i == 3 || i == 7 || i == 9 || i == -1 || i == 15) {
                keyguardFaceUnlockHelper.mFaceFailCode = 0;
            }
            int i2 = keyguardFaceUnlockHelper.mFaceFailCode;
            Map map = KeyguardFaceUnlockStatistic.sFaceUnlockFailReasonCntMap;
            KeyguardFaceUnlockStatistic$$ExternalSyntheticLambda0 keyguardFaceUnlockStatistic$$ExternalSyntheticLambda0 = new KeyguardFaceUnlockStatistic$$ExternalSyntheticLambda0();
            keyguardFaceUnlockStatistic$$ExternalSyntheticLambda0.f$0 = i2;
            VarHandle.storeStoreFence();
            KeyguardThreadUtil.runOnWorkThread(keyguardFaceUnlockStatistic$$ExternalSyntheticLambda0);
            KeyguardFaceUnlockStatistic.collectDataOfFaceUnlockFailEventWhileFillLight(keyguardFaceUnlockHelper.mContext, keyguardFaceUnlockHelper.mFaceFailCode, false);
            keyguardFaceUnlockHelper.stopFillLightControl(false);
            if (oplusBiometricAuthController.getScreenOffFaceUnlock()) {
                if (keyguardFaceUnlockHelper.mIsRegisterSensor) {
                    keyguardFaceUnlockHelper.mSensorManager.unregisterListener(keyguardFaceUnlockHelper.mSensorListener);
                    keyguardFaceUnlockHelper.mIsRegisterSensor = false;
                }
                oplusBiometricAuthController.setScreenOffFaceUnlock(false);
            }
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onBiometricAuthenticated(int i, BiometricSourceType biometricSourceType, boolean z) {
            KeyguardFaceUnlockHelper keyguardFaceUnlockHelper = this.this$0;
            OplusBiometricAuthController oplusBiometricAuthController = keyguardFaceUnlockHelper.mOplusBiometricAuthController;
            if (biometricSourceType != BiometricSourceType.FACE) {
                return;
            }
            Map map = KeyguardFaceUnlockStatistic.sFaceUnlockFailReasonCntMap;
            KeyguardThreadUtil.runOnWorkThread(new KeyguardFaceUnlockStatistic$$ExternalSyntheticLambda3());
            KeyguardFaceUnlockStatistic.collectDataOfFaceUnlockFailEventWhileFillLight(keyguardFaceUnlockHelper.mContext, -1, true);
            if (keyguardFaceUnlockHelper.isFaceAuthStayOnKeyguard(true)) {
                keyguardFaceUnlockHelper.stopFillLightControl(false);
            }
            if (oplusBiometricAuthController.getScreenOffFaceUnlock()) {
                if (!keyguardFaceUnlockHelper.mFaceSwitchHelper.mFaceUnlockStayOn) {
                    if (LogUtil.getNormalDebug()) {
                        KgdLogUtil.d("KeyguardFaceUnlockHelper", "Face-off screen unlock successful, show toast.");
                    }
                    Context context = keyguardFaceUnlockHelper.mContext;
                    Toast.makeText(context, context.getString(R.string.keyguard_facial_successfully_unlocked), 0).show();
                }
                if (keyguardFaceUnlockHelper.mIsRegisterSensor) {
                    keyguardFaceUnlockHelper.mSensorManager.unregisterListener(keyguardFaceUnlockHelper.mSensorListener);
                    keyguardFaceUnlockHelper.mIsRegisterSensor = false;
                }
                oplusBiometricAuthController.setScreenOffFaceUnlock(false);
            }
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onBiometricError(int i, String str, BiometricSourceType biometricSourceType) {
            KeyguardFaceUnlockHelper keyguardFaceUnlockHelper = this.this$0;
            KeyguardStateController keyguardStateController = keyguardFaceUnlockHelper.mKeyguardStateController;
            Lazy lazy = keyguardFaceUnlockHelper.mKeyguardViewMediatorLazy;
            KeyguardUpdateMonitor keyguardUpdateMonitor = keyguardFaceUnlockHelper.mUpdateMonitor;
            OplusBiometricAuthController oplusBiometricAuthController = keyguardFaceUnlockHelper.mOplusBiometricAuthController;
            if (biometricSourceType != BiometricSourceType.FACE) {
                return;
            }
            boolean z = true;
            if (i == 0) {
                keyguardUpdateMonitor.getClass();
                keyguardFaceUnlockHelper.mFaceFailCode = 9;
            } else if (i == 1) {
                keyguardFaceUnlockHelper.mFaceFailCode = 1;
            } else if (i == 9) {
                keyguardFaceUnlockHelper.mFaceFailCode = 15;
            }
            if (i != 5) {
                int i2 = keyguardFaceUnlockHelper.mFaceFailCode;
                Map map = KeyguardFaceUnlockStatistic.sFaceUnlockFailReasonCntMap;
                KeyguardFaceUnlockStatistic$$ExternalSyntheticLambda0 keyguardFaceUnlockStatistic$$ExternalSyntheticLambda0 = new KeyguardFaceUnlockStatistic$$ExternalSyntheticLambda0();
                keyguardFaceUnlockStatistic$$ExternalSyntheticLambda0.f$0 = i2;
                VarHandle.storeStoreFence();
                KeyguardThreadUtil.runOnWorkThread(keyguardFaceUnlockStatistic$$ExternalSyntheticLambda0);
                KeyguardFaceUnlockStatistic.collectDataOfFaceUnlockFailEventWhileFillLight(keyguardFaceUnlockHelper.mContext, keyguardFaceUnlockHelper.mFaceFailCode, false);
            }
            if (keyguardFaceUnlockHelper.getPowerOff()) {
                boolean zIsWorkshopProcessType = AODDisplayUtil.getInstance(keyguardFaceUnlockHelper.mContext).isWorkshopProcessType();
                boolean zIsPanoramicProcessType = AODDisplayUtil.getInstance(keyguardFaceUnlockHelper.mContext).isPanoramicProcessType();
                OlockStateUtil$$ExternalSyntheticOutline0.m("stopFillLightControl workshopAod:", " panoramicAod:", "KeyguardFaceUnlockHelper", zIsWorkshopProcessType, zIsPanoramicProcessType);
                if (zIsWorkshopProcessType || zIsPanoramicProcessType) {
                    keyguardFaceUnlockHelper.stopFillLightControl(false);
                }
            } else if (i != 5 || (((!keyguardUpdateMonitor.isFingerprintAuthenticated() && !oplusBiometricAuthController.fingerprintAuthenticated) || !FingerSwitchHelper.Companion.getInstance(keyguardFaceUnlockHelper.mContext).isFingerprintUnlockEnterDesktop()) && !((KeyguardViewMediator) lazy.get()).mHiding && !((KeyguardStateControllerImpl) keyguardStateController).mKeyguardGoingAway)) {
                keyguardFaceUnlockHelper.stopFillLightControl(false);
            } else if (LogUtil.getNormalDebug()) {
                StringBuilder sb = new StringBuilder("cancel with fingerprint or hiding, dont stop fillight here.isFingerprintAuthenticated = ");
                if (!keyguardUpdateMonitor.isFingerprintAuthenticated() && !oplusBiometricAuthController.fingerprintAuthenticated) {
                    z = false;
                }
                sb.append(z);
                sb.append(", isHiding = ");
                sb.append(((KeyguardViewMediator) lazy.get()).mHiding);
                sb.append(", isKeyguardGoingAway = ");
                sb.append(((KeyguardStateControllerImpl) keyguardStateController).mKeyguardGoingAway);
                KgdLogUtil.d("KeyguardFaceUnlockHelper", sb.toString());
            }
            if (oplusBiometricAuthController.getScreenOffFaceUnlock()) {
                if (keyguardFaceUnlockHelper.mIsRegisterSensor) {
                    keyguardFaceUnlockHelper.mSensorManager.unregisterListener(keyguardFaceUnlockHelper.mSensorListener);
                    keyguardFaceUnlockHelper.mIsRegisterSensor = false;
                }
                oplusBiometricAuthController.setScreenOffFaceUnlock(false);
            }
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onBiometricHelp(int i, String str, BiometricSourceType biometricSourceType) {
            KeyguardFaceUnlockHelper keyguardFaceUnlockHelper = this.this$0;
            if (biometricSourceType != BiometricSourceType.FACE) {
            }
            if (i == 1 || i == 2) {
                keyguardFaceUnlockHelper.mFaceFailCode = 3;
                return;
            }
            if (i == 6) {
                keyguardFaceUnlockHelper.mFaceFailCode = 14;
                return;
            }
            if (i == 106) {
                keyguardFaceUnlockHelper.mFaceFailCode = 8;
                return;
            }
            if (i == 115) {
                keyguardFaceUnlockHelper.mFaceFailCode = 13;
                return;
            }
            switch (i) {
                case 101:
                    keyguardFaceUnlockHelper.mFaceFailCode = 6;
                    break;
                case 102:
                    keyguardFaceUnlockHelper.mFaceFailCode = 4;
                    break;
                case 103:
                    keyguardFaceUnlockHelper.mFaceFailCode = 5;
                    break;
                default:
                    switch (i) {
                        case AFConstants.ACTION_DEVICE_ERROR /* 111 */:
                            keyguardFaceUnlockHelper.mFaceFailCode = 10;
                            break;
                        case AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT /* 112 */:
                            keyguardFaceUnlockHelper.mFaceFailCode = 11;
                            break;
                        case AFConstants.ACTION_DEVICE_CONNECTION_FAILED /* 113 */:
                            keyguardFaceUnlockHelper.mFaceFailCode = 12;
                            break;
                        default:
                            keyguardFaceUnlockHelper.mFaceFailCode = 7;
                            break;
                    }
            }
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onBiometricRunningStateChanged(BiometricSourceType biometricSourceType, boolean z) {
            if (biometricSourceType == BiometricSourceType.FACE) {
                KeyguardFaceUnlockHelper keyguardFaceUnlockHelper = this.this$0;
                if (!z) {
                    keyguardFaceUnlockHelper.mHandler.removeCallbacks(keyguardFaceUnlockHelper.mFaceTimeoutDetectRunnable);
                } else {
                    keyguardFaceUnlockHelper.mCancelByTimeout = false;
                    keyguardFaceUnlockHelper.startFaceAuth();
                }
            }
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onUserSwitchComplete(int i) {
            KeyguardFaceUnlockHelper keyguardFaceUnlockHelper = this.this$0;
            FaceSwitchHelper faceSwitchHelper = keyguardFaceUnlockHelper.mFaceSwitchHelper;
            faceSwitchHelper.handleFaceUnlockSwitchChange();
            faceSwitchHelper.handleFaceUnlockStayOnSwitchChange();
            faceSwitchHelper.handleFaceUnlockCustomizeDisableSwitchChange();
            keyguardFaceUnlockHelper.mHandler.postDelayed(new Runnable() { // from class: com.oplus.systemui.biometrics.face.KeyguardFaceUnlockHelper.3.1
                @Override // java.lang.Runnable
                public final void run() {
                    KeyguardFaceUnlockHelper keyguardFaceUnlockHelper2 = AnonymousClass3.this.this$0;
                    if (keyguardFaceUnlockHelper2.mFaceSwitchHelper.mFaceUnlockSlideToDetect || keyguardFaceUnlockHelper2.mScreenLifecycle.getScreenState() != 2) {
                        return;
                    }
                    OplusSwitchUserUtil oplusSwitchUserUtil = (OplusSwitchUserUtil) AnonymousClass3.this.this$0.mOplusSwitchUserUtilLazy.get();
                    KgdLogUtil.i("SwitchUserUtil", "shouldStopUnlockWithFace mMultiUserBeginSwitch = " + oplusSwitchUserUtil.mMultiUserBeginSwitch);
                    if (oplusSwitchUserUtil.hasMultiSystemUser() && oplusSwitchUserUtil.mMultiUserBeginSwitch) {
                        return;
                    }
                    AnonymousClass3.this.this$0.mUpdateMonitor.requestFaceAuth("Face auth start because user switched");
                }
            }, 500L);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.biometrics.face.KeyguardFaceUnlockHelper$4, reason: invalid class name */
    public final class AnonymousClass4 implements KeyguardStateController.Callback {
        public /* synthetic */ KeyguardFaceUnlockHelper this$0;

        @Override // com.android.systemui.statusbar.policy.KeyguardStateController.Callback
        public final void onKeyguardShowingChanged() {
            KeyguardFaceUnlockHelper keyguardFaceUnlockHelper = this.this$0;
            boolean z = ((KeyguardStateControllerImpl) keyguardFaceUnlockHelper.mKeyguardStateController).mOccluded;
            boolean z2 = keyguardFaceUnlockHelper.mIsOccluded != z;
            keyguardFaceUnlockHelper.mIsOccluded = z;
            if (z2 && !z) {
                keyguardFaceUnlockHelper.startFaceAuthUnoccludedChangeToFalse();
            } else if (z2 && z) {
                keyguardFaceUnlockHelper.mUpdateMonitor.cancelFaceAuth();
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.biometrics.face.KeyguardFaceUnlockHelper$5, reason: invalid class name */
    public final class AnonymousClass5 implements WakefulnessLifecycle.Observer {
        public /* synthetic */ KeyguardFaceUnlockHelper this$0;

        @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
        public final void onStartedGoingToSleep() {
            KeyguardFaceUnlockHelper keyguardFaceUnlockHelper = this.this$0;
            keyguardFaceUnlockHelper.setPowerOn(false);
            keyguardFaceUnlockHelper.setPowerOff(true);
            keyguardFaceUnlockHelper.mCancelByTimeout = false;
            if (keyguardFaceUnlockHelper.mUpdateMonitor.isFaceAuthRunning()) {
                KeyguardFaceUnlockHelper$5$$ExternalSyntheticLambda0 keyguardFaceUnlockHelper$5$$ExternalSyntheticLambda0 = new KeyguardFaceUnlockHelper$5$$ExternalSyntheticLambda0();
                keyguardFaceUnlockHelper$5$$ExternalSyntheticLambda0.f$0 = this;
                VarHandle.storeStoreFence();
                SystemUIThreadUtil.runOnUiThreadAtFront(keyguardFaceUnlockHelper$5$$ExternalSyntheticLambda0);
            } else if (LogUtil.getNormalDebug()) {
                KgdLogUtil.d("KeyguardFaceUnlockHelper", "no face auth running,dont need cancel face auth");
            }
            KeyguardFeatureOption.INSTANCE.getClass();
            if (KeyguardFeatureOption.isFingerprintFaceCombineUnlock()) {
                if (keyguardFaceUnlockHelper.mIsRegisterSensor) {
                    keyguardFaceUnlockHelper.mSensorManager.unregisterListener(keyguardFaceUnlockHelper.mSensorListener);
                    keyguardFaceUnlockHelper.mIsRegisterSensor = false;
                }
                keyguardFaceUnlockHelper.mOplusBiometricAuthController.setScreenOffFaceUnlock(false);
            }
        }

        @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
        public final void onStartedWakingUp() {
            this.this$0.setPowerOff(false);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.biometrics.face.KeyguardFaceUnlockHelper$6, reason: invalid class name */
    public final class AnonymousClass6 implements ScreenLifecycle.Observer {
        public /* synthetic */ KeyguardFaceUnlockHelper this$0;

        @Override // com.android.systemui.keyguard.ScreenLifecycle.Observer
        public final void onScreenTurnedOff() {
            KeyguardFaceUnlockFillLightCtrl keyguardFaceUnlockFillLightCtrl;
            KeyguardFaceUnlockHelper keyguardFaceUnlockHelper = this.this$0;
            if ((keyguardFaceUnlockHelper.mFaceSwitchHelper.mFaceUnlockFillLightEnable || ((OplusFlavorManager) keyguardFaceUnlockHelper.mOplusFlavorManagerLazy.get()).getPalmUnlockController().isPalmUnlockFillLightValid()) && (keyguardFaceUnlockFillLightCtrl = keyguardFaceUnlockHelper.mFillLightCtrl) != null) {
                keyguardFaceUnlockFillLightCtrl.onScreenTurnedOff();
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.biometrics.face.KeyguardFaceUnlockHelper$7, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass7 implements SensorEventListener {
        public /* synthetic */ KeyguardFaceUnlockHelper this$0;

        @Override // android.hardware.SensorEventListener
        public final void onAccuracyChanged(Sensor sensor, int i) {
        }

        @Override // android.hardware.SensorEventListener
        public final void onSensorChanged(SensorEvent sensorEvent) {
            if (sensorEvent.sensor.getType() == 5) {
                boolean z = sensorEvent.values[0] <= 2.0f;
                if (LogUtil.getNormalDebug()) {
                    KgdLogUtil.d("KeyguardFaceUnlockHelper", "onSensorChanged, isDark = " + z);
                }
                KeyguardFaceUnlockHelper$7$$ExternalSyntheticLambda0 keyguardFaceUnlockHelper$7$$ExternalSyntheticLambda0 = new KeyguardFaceUnlockHelper$7$$ExternalSyntheticLambda0();
                keyguardFaceUnlockHelper$7$$ExternalSyntheticLambda0.f$0 = this;
                keyguardFaceUnlockHelper$7$$ExternalSyntheticLambda0.f$1 = z;
                VarHandle.storeStoreFence();
                SystemUIThreadUtil.runOnUiThread(keyguardFaceUnlockHelper$7$$ExternalSyntheticLambda0);
            }
        }
    }

    public final boolean checkFeatureAndInit() {
        KeyguardUpdateMonitor keyguardUpdateMonitor = this.mUpdateMonitor;
        KeyguardFeatureOption.INSTANCE.getClass();
        if (!KeyguardFeatureOption.isSupportFaceUnlock() && !OpUtils.isUseOpFacelock()) {
            if (!LogUtil.getNormalDebug()) {
                return false;
            }
            KgdLogUtil.d("KeyguardFaceUnlockHelper", "KeyguardFaceUnlockHelper, not support face unlock!");
            return false;
        }
        if (!this.mHasInit) {
            if (LogUtil.getNormalDebug()) {
                KgdLogUtil.d("KeyguardFaceUnlockHelper", "KeyguardFaceUnlockHelper, init");
            }
            FeatureOption.INSTANCE.getClass();
            if (FeatureOption.isSupportMotorHardware()) {
                BroadcastDispatcher broadcastDispatcher = this.mBroadcastDispatcher;
                final KeyguardFaceMotorControl keyguardFaceMotorControl = new KeyguardFaceMotorControl();
                VarHandle.storeStoreFence();
                BroadcastReceiver broadcastReceiver = new BroadcastReceiver() { // from class: com.oplus.systemui.biometrics.face.KeyguardFaceMotorControl.2
                    @Override // android.content.BroadcastReceiver
                    public final void onReceive(Context context, Intent intent) {
                        String action = intent.getAction();
                        String strValueOf = String.valueOf(intent.getExtra("down_type", "push"));
                        if (LogUtil.getNormalDebug()) {
                            KgdLogUtil.d("KeyguardFaceUnlockMotorControl", "received broadcast,action = " + action + "  downType = " + strValueOf);
                        }
                        if ("oplus.intent.action.MOTOR_DOWNING".equals(action) && KeyguardFaceMotorControl.this.mKeyguardUpdateMonitor.isFaceAuthOrDetectionRunning() && "push".equals(strValueOf)) {
                            KeyguardFaceMotorControl.this.mKeyguardUpdateMonitor.cancelFaceAuth();
                        }
                    }
                };
                keyguardFaceMotorControl.mKeyguardUpdateMonitor = keyguardUpdateMonitor;
                new Handler(Looper.getMainLooper());
                broadcastDispatcher.registerReceiver(broadcastReceiver, new IntentFilter("oplus.intent.action.MOTOR_DOWNING"));
            }
            this.mFillLightCtrl = new KeyguardFaceUnlockFillLightCtrl(this.mContext, this.mSensorManager, this.mWindowManager, this.mUpdateMonitor, this.mKeyguardStateController, this.mConfigurationController, this, (OplusFlavorManager) this.mOplusFlavorManagerLazy.get());
            if (FeatureOption.isFoldDevice()) {
                DeviceStateController.getInstance().addCallback(this.mStateChangedListener);
            }
            keyguardUpdateMonitor.registerCallback(this.mUpdateMonitorCallback);
            this.mWakefulnessLifecycle.addObserver(this.mWakefulnessLifeObserver);
            this.mScreenLifecycle.addObserver(this.mScreenLifeObserver);
            KeyguardStateController keyguardStateController = this.mKeyguardStateController;
            AnonymousClass4 anonymousClass4 = this.mKeyguardStateCallback;
            KeyguardStateControllerImpl keyguardStateControllerImpl = (KeyguardStateControllerImpl) keyguardStateController;
            keyguardStateControllerImpl.getClass();
            keyguardStateControllerImpl.addCallback((KeyguardStateController.Callback) anonymousClass4);
            this.mHasInit = true;
        }
        return true;
    }

    public int getFaceFailedAttempts() {
        try {
            return this.mOplusFaceManager.getFailedAttempts();
        } catch (Exception e) {
            if (!LogUtil.getNormalDebug()) {
                return 0;
            }
            KgdLogUtil.d("KeyguardFaceUnlockHelper", "getFaceFailedAttempts fails, e=" + e.toString());
            return 0;
        }
    }

    public long getFaceLockoutAttemptDeadline() {
        try {
            return this.mOplusFaceManager.getLockoutAttemptDeadline(KeyguardUpdateMonitor.getCurrentUser());
        } catch (Exception e) {
            if (!LogUtil.getNormalDebug()) {
                return 0L;
            }
            KgdLogUtil.d("KeyguardFaceUnlockHelper", "getFaceLockoutAttemptDeadline fails, e=" + e.toString());
            return 0L;
        }
    }

    public FaceAuthUiEvent getFaceStartType() {
        return this.mFaceStartType;
    }

    public boolean getNeedRetryFaceAuth() {
        return this.mNeedRetryFaceAuth.getAndSet(false);
    }

    public OplusBiometricAuthController getOplusBiometricAuthController() {
        return this.mOplusBiometricAuthController;
    }

    public boolean getPowerOff() {
        return this.mPowerOff;
    }

    public boolean getPowerOn() {
        return this.mPowerOn;
    }

    public int getWakefulness() {
        return this.mWakefulnessLifecycle.getWakefulness();
    }

    public final boolean isFaceAuthStayOnKeyguard(boolean z) {
        Lazy lazy = this.mOplusFlavorManagerLazy;
        StatusBarKeyguardViewManager statusBarKeyguardViewManager = this.mStatusBarKeyguardViewManager;
        boolean z2 = false;
        if (!this.mHasInit || OplusSubDisplayUtils.Companion.getInstance(this.mContext).getSubDisplayShow()) {
            return false;
        }
        if (z) {
            this.mBouncerPartiallyVisible = statusBarKeyguardViewManager.primaryBouncerIsOrWillBeShowing();
        }
        boolean zIsPalmUnlockStayOnValid = ((OplusFlavorManager) lazy.get()).getPalmUnlockController().isPalmUnlocked() ? ((OplusFlavorManager) lazy.get()).getPalmUnlockController().isPalmUnlockStayOnValid() : this.mFaceSwitchHelper.mFaceUnlockStayOn;
        KeyguardStateControllerImpl keyguardStateControllerImpl = (KeyguardStateControllerImpl) this.mKeyguardStateController;
        boolean z3 = keyguardStateControllerImpl.mShowing;
        boolean z4 = keyguardStateControllerImpl.mPrimaryBouncerShowing;
        boolean z5 = ((StatusBarStateControllerImpl) ((SysuiStatusBarStateController) Dependency.sDependency.getDependencyInner(StatusBarStateController.class))).mKeepStayOnKeyguard;
        if (zIsPalmUnlockStayOnValid && z3 && ((!this.mBouncerPartiallyVisible && !z4) || z5)) {
            z2 = true;
        }
        if (this.mIsDebugLog) {
            boolean zIsBouncerShowing = statusBarKeyguardViewManager.isBouncerShowing();
            PrimaryBouncerInteractor primaryBouncerInteractor = statusBarKeyguardViewManager.mPrimaryBouncerInteractor;
            boolean zIsFullyShowing = primaryBouncerInteractor.isFullyShowing();
            boolean zIsInTransit = primaryBouncerInteractor.isInTransit();
            StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("stayOn=", ", keyguardShowing=", ", mBouncerPartiallyVisible=", zIsPalmUnlockStayOnValid, z3);
            KeyguardLogger$$ExternalSyntheticOutline0.m(", primaryBouncerShowing=", ", keepStayOnKeyguard=", sbM, this.mBouncerPartiallyVisible, z4);
            KeyguardLogger$$ExternalSyntheticOutline0.m(", isBouncerShowing=", ", primaryBouncerIsShowing=", sbM, z5, zIsBouncerShowing);
            KeyguardLogger$$ExternalSyntheticOutline0.m(", isPrimaryBouncerInTransit=", ", result=", sbM, zIsFullyShowing, zIsInTransit);
            OplusChargeAnimController$$ExternalSyntheticOutline0.m("KeyguardFaceUnlockHelper", sbM, z2);
        }
        return z2;
    }

    public void setAlarmExitOnKeyguard(boolean z) {
        this.mAlarmExitOnKeyguard = z;
    }

    public void setFaceStartType(FaceAuthUiEvent faceAuthUiEvent) {
        this.mFaceStartType = faceAuthUiEvent;
    }

    public void setKeyguardEnabled(boolean z) {
        this.mExternallyEnabled = z;
    }

    public void setNeedRetryFaceAuth(boolean z) {
        this.mNeedRetryFaceAuth.set(z);
    }

    public void setPowerOff(boolean z) {
        this.mPowerOff = z;
        if (z) {
            this.mPowerOn = false;
        }
    }

    public void setPowerOn(boolean z) {
        this.mPowerOn = z;
        if (z) {
            this.mPowerOff = false;
        }
    }

    public final void startFaceAuth() {
        AnonymousClass1 anonymousClass1 = this.mFaceTimeoutDetectRunnable;
        this.mFaceFailCode = -1;
        KeyguardFaceUnlockFillLightCtrl keyguardFaceUnlockFillLightCtrl = this.mFillLightCtrl;
        if (keyguardFaceUnlockFillLightCtrl != null) {
            keyguardFaceUnlockFillLightCtrl.startListeningFillLight();
        }
        this.mIsNoFace = false;
        Handler handler = this.mHandler;
        handler.removeCallbacks(anonymousClass1);
        handler.postDelayed(anonymousClass1, 5000L);
    }

    public final void startFaceAuthUnoccludedChangeToFalse() {
        KeyguardUpdateMonitor keyguardUpdateMonitor = this.mUpdateMonitor;
        if (this.mScreenLifecycle.getScreenState() != 2) {
            if (!this.mFaceSwitchHelper.mFaceUnlockSlideToDetect && this.mPowerOn && keyguardUpdateMonitor.mDeviceInteractive) {
                if (LogUtil.getNormalDebug()) {
                    KgdLogUtil.d("KeyguardFaceUnlockHelper", "StartListeningForFace due to occluded change to false when PowerOff-To-PowerOn quickly");
                }
                keyguardUpdateMonitor.requestFaceAuth("Face auth start because occluded change to false");
                return;
            }
            return;
        }
        FeatureOption.INSTANCE.getClass();
        if (!FeatureOption.isSupportMotorHardware() && ((KeyguardStateControllerImpl) this.mKeyguardStateController).mShowing && !this.mAlarmExitOnKeyguard) {
            if (LogUtil.getNormalDebug()) {
                KgdLogUtil.d("KeyguardFaceUnlockHelper", "StartListeningForFace due to occluded change to false for not support motor hardware");
            }
            keyguardUpdateMonitor.requestFaceAuth("Face auth start because occluded change to false");
        }
        setAlarmExitOnKeyguard(false);
    }

    public final void stopFillLightControl(boolean z) {
        AnonymousClass1 anonymousClass1 = this.mStopFillLightControlDelayRunnable;
        Handler handler = this.mHandler;
        if (z) {
            KeyguardFeatureOption.INSTANCE.getClass();
            if (!KeyguardFeatureOption.isDisableBiometricUnlockAnim && !isFaceAuthStayOnKeyguard(false)) {
                if (LogUtil.getNormalDebug()) {
                    KgdLogUtil.d("KeyguardFaceUnlockHelper", "stopFillLightControlDelay");
                }
                handler.removeCallbacks(anonymousClass1);
                handler.postDelayed(anonymousClass1, 32L);
                return;
            }
        }
        KeyguardFaceUnlockFillLightCtrl keyguardFaceUnlockFillLightCtrl = this.mFillLightCtrl;
        if (keyguardFaceUnlockFillLightCtrl != null) {
            keyguardFaceUnlockFillLightCtrl.stopFillLightControl();
        }
    }
}
