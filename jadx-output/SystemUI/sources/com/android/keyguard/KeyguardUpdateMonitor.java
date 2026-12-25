package com.android.keyguard;

import android.R;
import android.app.ActivityTaskManager;
import android.app.IActivityTaskManager;
import android.app.admin.DevicePolicyManager;
import android.app.trust.TrustManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.UserInfo;
import android.database.ContentObserver;
import android.hardware.SensorPrivacyManager;
import android.hardware.biometrics.BiometricManager;
import android.hardware.biometrics.BiometricSourceType;
import android.hardware.biometrics.IBiometricEnabledOnKeyguardCallback;
import android.hardware.biometrics.SensorPropertiesInternal;
import android.hardware.face.FaceManager;
import android.hardware.fingerprint.FingerprintAuthenticateOptions;
import android.hardware.fingerprint.FingerprintManager;
import android.hardware.fingerprint.FingerprintSensorPropertiesInternal;
import android.hardware.fingerprint.IFingerprintAuthenticatorsRegisteredCallback;
import android.os.CancellationSignal;
import android.os.Debug;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.ParcelUuid;
import android.os.RemoteException;
import android.os.Trace;
import android.os.UserHandle;
import android.os.UserManager;
import android.provider.Settings;
import android.service.dreams.IDreamManager;
import android.telephony.CarrierConfigManager;
import android.telephony.ServiceState;
import android.telephony.SubscriptionInfo;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyCallback;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.core.view.DisplayShapeCompat$$ExternalSyntheticOutline0;
import com.android.compose.animation.scene.ObservableTransitionState;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.internal.logging.InstanceId;
import com.android.internal.logging.UiEventLogger;
import com.android.internal.util.LatencyTracker;
import com.android.internal.widget.LockPatternUtils;
import com.android.keyguard.ActiveUnlockConfig;
import com.android.keyguard.KeyguardActiveUnlockModel;
import com.android.keyguard.KeyguardFingerprintListenModel;
import com.android.keyguard.logging.KeyguardUpdateMonitorLogger;
import com.android.keyguard.logging.SimLogger;
import com.android.settingslib.fuelgauge.BatteryStatus;
import com.android.systemui.CoreStartable;
import com.android.systemui.DependencyEx;
import com.android.systemui.biometrics.AuthController;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.communal.domain.interactor.CommunalSceneInteractor;
import com.android.systemui.deviceentry.data.repository.FaceWakeUpTriggersConfig;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthInteractor;
import com.android.systemui.deviceentry.domain.interactor.FaceAuthenticationListener;
import com.android.systemui.deviceentry.shared.FaceAuthReasonKt;
import com.android.systemui.deviceentry.shared.FaceAuthUiEvent;
import com.android.systemui.deviceentry.shared.model.AcquiredFaceAuthenticationStatus;
import com.android.systemui.deviceentry.shared.model.ErrorFaceAuthenticationStatus;
import com.android.systemui.deviceentry.shared.model.FaceAuthenticationStatus;
import com.android.systemui.deviceentry.shared.model.FaceDetectionStatus;
import com.android.systemui.deviceentry.shared.model.FailedFaceAuthenticationStatus;
import com.android.systemui.deviceentry.shared.model.HelpFaceAuthenticationStatus;
import com.android.systemui.deviceentry.shared.model.SuccessFaceAuthenticationStatus;
import com.android.systemui.dreams.DreamOverlayCallbackController;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.dump.DumpsysTableLogger;
import com.android.systemui.keyguard.shared.constants.TrustAgentUiEvent;
import com.android.systemui.log.SessionTracker;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.securelockdevice.domain.interactor.SecureLockDeviceInteractor;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.settings.UserTrackerImpl;
import com.android.systemui.shared.system.TaskStackChangeListener;
import com.android.systemui.shared.system.TaskStackChangeListeners;
import com.android.systemui.shutdown.ShutDownDependencyEx;
import com.android.systemui.statusbar.OlockStateUtil;
import com.android.systemui.statusbar.StatusBarState;
import com.android.systemui.statusbar.phone.KeyguardBypassController;
import com.android.systemui.statusbar.policy.DevicePostureController;
import com.android.systemui.statusbar.policy.DevicePostureControllerImpl;
import com.android.systemui.telephony.TelephonyListenerManager;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import com.android.systemui.util.Assert;
import com.android.systemui.util.JankUtils;
import com.android.systemui.util.kotlin.JavaAdapter;
import com.android.wm.shell.common.DisplayImeController;
import com.google.android.collect.Lists;
import com.oplus.compatui.FantasyWindowDBConstants;
import com.oplus.keyguard.OplusKeyguardUpdateMonitorExImpl;
import com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.feature.FlavorOneFeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.qs.util.QsSettingsValueProxy;
import io.grpc.Status$$ExternalSyntheticBUOutline0;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.TimeZone;
import java.util.concurrent.Executor;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import javax.inject.Provider;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class KeyguardUpdateMonitor implements TrustManager.TrustListener, CoreStartable {

    @VisibleForTesting
    public static final int BIOMETRIC_HELP_FINGERPRINT_NOT_RECOGNIZED = -1;

    @VisibleForTesting
    protected static final int BIOMETRIC_STATE_CANCELLING = 2;

    @VisibleForTesting
    protected static final int BIOMETRIC_STATE_CANCELLING_RESTARTING = 3;

    @VisibleForTesting
    public static final int BIOMETRIC_STATE_STOPPED = 0;

    @VisibleForTesting
    protected static final int HAL_POWER_PRESS_TIMEOUT = 50;
    public int mActiveMobileDataSubscription;
    public final ActiveUnlockConfig mActiveUnlockConfig;
    public final KeyguardActiveUnlockModel.Buffer mActiveUnlockTriggerBuffer;
    public final IActivityTaskManager mActivityTaskManager;
    public boolean mAllowFingerprintOnCurrentOccludingActivity;
    public final Set mAllowFingerprintOnOccludingActivitiesFromPackage;
    public boolean mAlternateBouncerShowing;
    public boolean mAssistantVisible;
    public final AuthController mAuthController;
    public boolean mAuthInterruptActive;
    public final Executor mBackgroundExecutor;

    @VisibleForTesting
    BatteryStatus mBatteryStatus;
    public final IBiometricEnabledOnKeyguardCallback mBiometricEnabledCallback;
    public final SparseBooleanArray mBiometricEnabledForUser;
    public final BiometricManager mBiometricManager;
    public boolean mBiometricPromptShowing;

    @VisibleForTesting
    protected final BroadcastReceiver mBroadcastAllReceiver;
    public final BroadcastDispatcher mBroadcastDispatcher;

    @VisibleForTesting
    protected final BroadcastReceiver mBroadcastReceiver;
    public final ArrayList mCallbacks;
    public final Provider mCommunalSceneInteractor;
    public boolean mCommunalShowing;

    @VisibleForTesting
    protected int mConfigFaceAuthSupportedPosture;
    public final Context mContext;
    public boolean mCredentialAttempted;
    public volatile long mCurrentFingerprintSessionId;
    public final int mDefaultCancelSignalTimeout;
    public boolean mDeviceInteractive;
    public final DevicePolicyManager mDevicePolicyManager;
    public final DevicePostureController mDevicePostureController;
    public boolean mDeviceProvisioned;
    public AnonymousClass14 mDeviceProvisionedObserver;
    public final IDreamManager mDreamManager;
    public final AnonymousClass15 mDreamOverlayCallback;
    public DeviceEntryFaceAuthInteractor mFaceAuthInteractor;
    public final AnonymousClass6 mFaceAuthenticationListener;
    public final FaceWakeUpTriggersConfig mFaceWakeUpTriggersConfig;

    @VisibleForTesting
    final FingerprintManager.AuthenticationCallback mFingerprintAuthenticationCallback;

    @VisibleForTesting
    volatile CancellationSignal mFingerprintCancelSignal;
    public boolean mFingerprintDetectRunning;
    public final AnonymousClass11 mFingerprintDetectionCallback;
    public final KeyguardFingerprintListenModel.Buffer mFingerprintListenBuffer;
    public boolean mFingerprintLockedOut;
    public boolean mFingerprintLockedOutPermanent;
    public final AnonymousClass9 mFingerprintLockoutResetCallback;

    @VisibleForTesting
    protected int mFingerprintRunningState;
    public List mFingerprintSensorProperties;
    public boolean mForceIsDismissible;

    @VisibleForTesting
    protected final Runnable mFpCancelNotReceived;
    public final FingerprintManager mFpm;
    public volatile boolean mGoingToSleep;
    public final AnonymousClass13 mHandler;
    public int mHardwareFingerprintUnavailableRetryCount;

    @VisibleForTesting
    boolean mIncompatibleCharger;
    public final InteractionJankMonitor mInteractionJankMonitor;
    public volatile boolean mIsBouncerRetractShown;
    public boolean mIsDreaming;
    public boolean mIsSecureLockDeviceEnabled;
    public volatile boolean mIsSystemRebooting;
    public final boolean mIsSystemUser;
    public final Provider mJavaAdapter;
    public KeyguardBypassController mKeyguardBypassController;
    public boolean mKeyguardGoingAway;
    public boolean mKeyguardOccluded;
    public boolean mKeyguardShowing;
    public final LatencyTracker mLatencyTracker;
    public final LockPatternUtils mLockPatternUtils;
    public final KeyguardUpdateMonitorLogger mLogger;
    public final Executor mMainExecutor;
    public boolean mNeedsSlowUnlockTransition;
    public boolean mOccludingAppRequestingFp;
    public final OplusKeyguardUpdateMonitorEx mOplusKeyguardUpdateMonitor;
    public final PackageManager mPackageManager;
    public int mPhoneState;

    @VisibleForTesting
    public TelephonyCallback.ActiveDataSubscriptionIdListener mPhoneStateListener;

    @VisibleForTesting
    final DevicePostureController.Callback mPostureCallback;
    public boolean mPrimaryBouncerFullyShown;
    public boolean mPrimaryBouncerIsOrWillBeShowing;
    public final AnonymousClass5 mRetryFingerprintAuthenticationAfterHwUnavailable;
    public boolean mScreenPinningActive;
    public final Map mSecondaryLockscreenRequirement;
    public boolean mSecureCameraLaunched;
    public final Provider mSecureLockDeviceInteractor;
    public boolean mSecureLockDeviceListeningForBiometrics;
    public final SensorPrivacyManager mSensorPrivacyManager;
    public final HashMap mServiceStates;
    public final Provider mSessionTrackerProvider;
    public final Object mSimDataLockObject;
    public final HashMap mSimDatasBySlotId;
    public final SimLogger mSimLogger;
    public int mStatusBarState;
    public final StatusBarStateController mStatusBarStateController;
    public final AnonymousClass1 mStatusBarStateControllerListener;
    public StrongAuthTracker mStrongAuthTracker;
    public List mSubscriptionInfo;

    @VisibleForTesting
    final SubscriptionManager.OnSubscriptionsChangedListener mSubscriptionListener;
    public final SubscriptionManager mSubscriptionManager;
    public boolean mSwitchingUser;
    public boolean mSystemReady;
    public final TaskStackChangeListeners mTaskStackChangeListeners;
    public final AnonymousClass20 mTaskStackListener;

    @VisibleForTesting
    protected boolean mTelephonyCapable;
    public final TelephonyListenerManager mTelephonyListenerManager;
    public final TelephonyManager mTelephonyManager;
    public final AnonymousClass14 mTimeFormatChangeObserver;
    public final TrustManager mTrustManager;
    public final UiEventLogger mUiEventLogger;
    public final UserTracker.Callback mUserChangedCallback;

    @VisibleForTesting
    SparseArray<BiometricAuthenticated> mUserFingerprintAuthenticated;
    public final SparseBooleanArray mUserHasTrust;
    public final UserManager mUserManager;
    public final List mUserSwitchLogStrList;
    public final UserTracker mUserTracker;
    public final SparseBooleanArray mUserTrustIsManaged;
    public final SparseBooleanArray mUserTrustIsUsuallyManaged;
    public static final ComponentName FALLBACK_HOME_COMPONENT = new ComponentName(FantasyWindowDBConstants.PACKAGE_NAME_SETTINGS, "com.android.settings.FallbackHome");
    public static final List ABSENT_SIM_STATE_LIST = Arrays.asList(1, 0, 6);
    public static SelectedUserInteractor mSelectedUserInteractor = null;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.keyguard.KeyguardUpdateMonitor$1, reason: invalid class name */
    public final class AnonymousClass1 implements StatusBarStateController.StateListener {
        public /* synthetic */ KeyguardUpdateMonitor this$0;

        @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
        public final void onExpandedChanged(boolean z) {
            KeyguardUpdateMonitor keyguardUpdateMonitor = this.this$0;
            for (int i = 0; i < keyguardUpdateMonitor.mCallbacks.size(); i++) {
                KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback = (KeyguardUpdateMonitorCallback) ((WeakReference) keyguardUpdateMonitor.mCallbacks.get(i)).get();
                if (keyguardUpdateMonitorCallback != null) {
                    keyguardUpdateMonitorCallback.onShadeExpandedChanged(z);
                }
            }
        }

        @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
        public final void onStateChanged(int i) {
            this.this$0.mStatusBarState = i;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.keyguard.KeyguardUpdateMonitor$11, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass11 implements FingerprintManager.FingerprintDetectionCallback {
        public /* synthetic */ KeyguardUpdateMonitor this$0;

        public final void onDetectionError(int i) {
            this.this$0.handleFingerprintError(i, "");
        }

        public final void onFingerprintDetected(int i, int i2, boolean z) {
            KeyguardUpdateMonitor keyguardUpdateMonitor = this.this$0;
            if (keyguardUpdateMonitor.mHandler.hasCallbacks(keyguardUpdateMonitor.mFpCancelNotReceived)) {
                this.this$0.mLogger.d("onFingerprintDetected() triggered while waiting for cancellation, removing watchdog");
                KeyguardUpdateMonitor keyguardUpdateMonitor2 = this.this$0;
                keyguardUpdateMonitor2.mHandler.removeCallbacks(keyguardUpdateMonitor2.mFpCancelNotReceived);
            }
            KeyguardUpdateMonitor.m5131$$Nest$mhandleBiometricDetected(this.this$0, i2, BiometricSourceType.FINGERPRINT, z);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.keyguard.KeyguardUpdateMonitor$12, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass12 implements DevicePostureController.Callback {
        public /* synthetic */ KeyguardUpdateMonitor this$0;

        @Override // com.android.systemui.statusbar.policy.DevicePostureController.Callback
        public final void onPostureChanged(int i) {
            KeyguardUpdateMonitor keyguardUpdateMonitor = this.this$0;
            if (i == 3) {
                keyguardUpdateMonitor.mLogger.d("Posture changed to open - attempting to request active unlock and run face auth");
                if (keyguardUpdateMonitor.getFaceAuthInteractor() != null) {
                    keyguardUpdateMonitor.getFaceAuthInteractor().getClass();
                }
                keyguardUpdateMonitor.mFaceWakeUpTriggersConfig.getClass();
                keyguardUpdateMonitor.mLogger.logActiveUnlockRequestSkippedForWakeReasonDueToFaceConfig(12);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.keyguard.KeyguardUpdateMonitor$14, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass14 extends ContentObserver {
        public final /* synthetic */ int $r8$classId;
        public final /* synthetic */ KeyguardUpdateMonitor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AnonymousClass14(KeyguardUpdateMonitor keyguardUpdateMonitor, AnonymousClass13 anonymousClass13, int i) {
            super(anonymousClass13);
            this.$r8$classId = i;
            this.this$0 = keyguardUpdateMonitor;
        }

        @Override // android.database.ContentObserver
        public final void onChange(boolean z) {
            switch (this.$r8$classId) {
                case 0:
                    KeyguardUpdateMonitor keyguardUpdateMonitor = this.this$0;
                    AnonymousClass13 anonymousClass13 = keyguardUpdateMonitor.mHandler;
                    anonymousClass13.sendMessage(anonymousClass13.obtainMessage(344, Settings.System.getString(keyguardUpdateMonitor.mContext.getContentResolver(), "time_12_24")));
                    break;
                default:
                    super.onChange(z);
                    KeyguardUpdateMonitor keyguardUpdateMonitor2 = this.this$0;
                    int i = KeyguardUpdateMonitor.BIOMETRIC_STATE_STOPPED;
                    keyguardUpdateMonitor2.mDeviceProvisioned = Settings.Global.getInt(keyguardUpdateMonitor2.mContext.getContentResolver(), "device_provisioned", 0) != 0;
                    KeyguardUpdateMonitor keyguardUpdateMonitor3 = this.this$0;
                    if (keyguardUpdateMonitor3.mDeviceProvisioned) {
                        keyguardUpdateMonitor3.mHandler.sendEmptyMessage(308);
                    }
                    KeyguardUpdateMonitor keyguardUpdateMonitor4 = this.this$0;
                    keyguardUpdateMonitor4.mLogger.logDeviceProvisionedState(keyguardUpdateMonitor4.mDeviceProvisioned);
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.keyguard.KeyguardUpdateMonitor$15, reason: invalid class name */
    /* loaded from: classes5.dex */
    public final class AnonymousClass15 implements DreamOverlayCallbackController.Callback {
        public /* synthetic */ KeyguardUpdateMonitor this$0;

        @Override // com.android.systemui.dreams.DreamOverlayCallbackController.Callback
        public final void onStartDream() {
            int i = KeyguardUpdateMonitor.BIOMETRIC_STATE_STOPPED;
        }

        @Override // com.android.systemui.dreams.DreamOverlayCallbackController.Callback
        public final void onWakeUp() {
            int i = KeyguardUpdateMonitor.BIOMETRIC_STATE_STOPPED;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.keyguard.KeyguardUpdateMonitor$17, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass17 implements AuthController.Callback {
        public /* synthetic */ KeyguardUpdateMonitor this$0;

        @Override // com.android.systemui.biometrics.AuthController.Callback
        public final void onAllAuthenticatorsRegistered(int i) {
            Executor executor = this.this$0.mMainExecutor;
            KeyguardUpdateMonitor$17$$ExternalSyntheticLambda0 keyguardUpdateMonitor$17$$ExternalSyntheticLambda0 = new KeyguardUpdateMonitor$17$$ExternalSyntheticLambda0(0);
            keyguardUpdateMonitor$17$$ExternalSyntheticLambda0.f$0 = this;
            keyguardUpdateMonitor$17$$ExternalSyntheticLambda0.f$1 = i;
            VarHandle.storeStoreFence();
            executor.execute(keyguardUpdateMonitor$17$$ExternalSyntheticLambda0);
        }

        @Override // com.android.systemui.biometrics.AuthController.Callback
        public final void onBiometricPromptDismissed() {
            KeyguardUpdateMonitor keyguardUpdateMonitor = this.this$0;
            keyguardUpdateMonitor.mBiometricPromptShowing = false;
            keyguardUpdateMonitor.updateFingerprintListeningState(0);
        }

        @Override // com.android.systemui.biometrics.AuthController.Callback
        public final void onBiometricPromptShown() {
            this.this$0.mBiometricPromptShowing = true;
        }

        @Override // com.android.systemui.biometrics.AuthController.Callback
        public final void onEnrollmentsChanged(int i) {
            KeyguardUpdateMonitor keyguardUpdateMonitor = this.this$0;
            keyguardUpdateMonitor.mHandler.obtainMessage(348, i, 0).sendToTarget();
            Executor executor = keyguardUpdateMonitor.mMainExecutor;
            KeyguardUpdateMonitor$17$$ExternalSyntheticLambda1 keyguardUpdateMonitor$17$$ExternalSyntheticLambda1 = new KeyguardUpdateMonitor$17$$ExternalSyntheticLambda1(0);
            keyguardUpdateMonitor$17$$ExternalSyntheticLambda1.f$0 = this;
            VarHandle.storeStoreFence();
            executor.execute(keyguardUpdateMonitor$17$$ExternalSyntheticLambda1);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.keyguard.KeyguardUpdateMonitor$2, reason: invalid class name */
    /* loaded from: classes3.dex */
    class AnonymousClass2 extends IBiometricEnabledOnKeyguardCallback.Stub {
        public AnonymousClass2() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onChanged$0(int i, int i2, boolean z) {
            if (i != 2) {
                return;
            }
            KeyguardUpdateMonitor.this.mBiometricEnabledForUser.put(i2, z);
            KeyguardUpdateMonitor.this.updateFingerprintListeningState(2);
        }

        public void onChanged(boolean z, int i, int i2) {
            AnonymousClass13 anonymousClass13 = KeyguardUpdateMonitor.this.mHandler;
            KeyguardUpdateMonitor$2$$ExternalSyntheticLambda0 keyguardUpdateMonitor$2$$ExternalSyntheticLambda0 = new KeyguardUpdateMonitor$2$$ExternalSyntheticLambda0(0);
            keyguardUpdateMonitor$2$$ExternalSyntheticLambda0.f$0 = this;
            keyguardUpdateMonitor$2$$ExternalSyntheticLambda0.f$1 = i2;
            keyguardUpdateMonitor$2$$ExternalSyntheticLambda0.f$2 = i;
            keyguardUpdateMonitor$2$$ExternalSyntheticLambda0.f$3 = z;
            VarHandle.storeStoreFence();
            anonymousClass13.post(keyguardUpdateMonitor$2$$ExternalSyntheticLambda0);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.keyguard.KeyguardUpdateMonitor$20, reason: invalid class name */
    public final class AnonymousClass20 implements TaskStackChangeListener {
        public /* synthetic */ KeyguardUpdateMonitor this$0;

        @Override // com.android.systemui.shared.system.TaskStackChangeListener
        public final void onLockTaskModeChanged(int i) {
            OplusLockIconView$$ExternalSyntheticOutline0.m(i, "onLockTaskModeChanged mode = ", "KeyguardUpdateMonitor");
            this.this$0.mScreenPinningActive = i == 2;
        }

        @Override // com.android.systemui.shared.system.TaskStackChangeListener
        public final void onTaskStackChangedBackground() {
            ComponentName componentName;
            KeyguardUpdateMonitor keyguardUpdateMonitor = this.this$0;
            try {
                boolean z = keyguardUpdateMonitor.mAllowFingerprintOnCurrentOccludingActivity;
                if (keyguardUpdateMonitor.mAllowFingerprintOnOccludingActivitiesFromPackage.isEmpty()) {
                    keyguardUpdateMonitor.mAllowFingerprintOnCurrentOccludingActivity = false;
                } else {
                    boolean z2 = true;
                    ActivityTaskManager.RootTaskInfo rootTaskInfo = keyguardUpdateMonitor.mActivityTaskManager.getRootTaskInfo(1, 1);
                    if (rootTaskInfo == null || (componentName = rootTaskInfo.topActivity) == null || TextUtils.isEmpty(componentName.getPackageName()) || !keyguardUpdateMonitor.mAllowFingerprintOnOccludingActivitiesFromPackage.contains(rootTaskInfo.topActivity.getPackageName()) || !rootTaskInfo.visible) {
                        z2 = false;
                    }
                    keyguardUpdateMonitor.mAllowFingerprintOnCurrentOccludingActivity = z2;
                }
                boolean z3 = keyguardUpdateMonitor.mAllowFingerprintOnCurrentOccludingActivity;
                if (z3 != z) {
                    keyguardUpdateMonitor.mLogger.allowFingerprintOnCurrentOccludingActivityChanged(z3);
                    keyguardUpdateMonitor.updateFingerprintListeningState(2);
                }
                ActivityTaskManager.RootTaskInfo rootTaskInfo2 = keyguardUpdateMonitor.mActivityTaskManager.getRootTaskInfo(0, 4);
                if (rootTaskInfo2 == null) {
                    return;
                }
                KgdLogUtil.i("KeyguardUpdateMonitor", "onTaskStackChangedBackground ACTIVITY_TYPE_ASSISTANT visible:" + rootTaskInfo2.visible);
                keyguardUpdateMonitor.mLogger.logTaskStackChangedForAssistant(rootTaskInfo2.visible);
                AnonymousClass13 anonymousClass13 = keyguardUpdateMonitor.mHandler;
                anonymousClass13.sendMessage(anonymousClass13.obtainMessage(335, Boolean.valueOf(rootTaskInfo2.visible)));
            } catch (RemoteException e) {
                keyguardUpdateMonitor.mLogger.logException(e, "unable to check task stack ");
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.keyguard.KeyguardUpdateMonitor$21, reason: invalid class name */
    /* loaded from: classes5.dex */
    public final class AnonymousClass21 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ KeyguardUpdateMonitor this$0;
        public /* synthetic */ boolean val$superPowerSave;

        public /* synthetic */ AnonymousClass21(int i) {
            this.$r8$classId = i;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        @Override // java.lang.Runnable
        public final void run() {
            int i = 0;
            switch (this.$r8$classId) {
                case 0:
                    while (i < this.this$0.mCallbacks.size()) {
                        KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback = (KeyguardUpdateMonitorCallback) ((WeakReference) this.this$0.mCallbacks.get(i)).get();
                        if (keyguardUpdateMonitorCallback != null) {
                            keyguardUpdateMonitorCallback.onSuperPowerSaveChanged(this.val$superPowerSave);
                        }
                        i++;
                    }
                    break;
                default:
                    while (i < this.this$0.mCallbacks.size()) {
                        KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback2 = (KeyguardUpdateMonitorCallback) ((WeakReference) this.this$0.mCallbacks.get(i)).get();
                        if (keyguardUpdateMonitorCallback2 != null) {
                            keyguardUpdateMonitorCallback2.onSideFpTouch(this.val$superPowerSave);
                        }
                        i++;
                    }
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.keyguard.KeyguardUpdateMonitor$23, reason: invalid class name */
    public abstract /* synthetic */ class AnonymousClass23 {
        public static final /* synthetic */ int[] $SwitchMap$android$hardware$biometrics$BiometricSourceType;

        static {
            int[] iArr = new int[BiometricSourceType.values().length];
            $SwitchMap$android$hardware$biometrics$BiometricSourceType = iArr;
            try {
                iArr[BiometricSourceType.FINGERPRINT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$android$hardware$biometrics$BiometricSourceType[BiometricSourceType.FACE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.keyguard.KeyguardUpdateMonitor$3, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass3 implements TelephonyCallback.ActiveDataSubscriptionIdListener {
        public /* synthetic */ KeyguardUpdateMonitor this$0;

        @Override // android.telephony.TelephonyCallback.ActiveDataSubscriptionIdListener
        public final void onActiveDataSubscriptionIdChanged(int i) {
            KeyguardUpdateMonitor keyguardUpdateMonitor = this.this$0;
            keyguardUpdateMonitor.mActiveMobileDataSubscription = i;
            keyguardUpdateMonitor.mHandler.sendEmptyMessage(328);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.keyguard.KeyguardUpdateMonitor$5, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass5 implements Runnable {
        public /* synthetic */ KeyguardUpdateMonitor this$0;

        @Override // java.lang.Runnable
        public final void run() {
            KeyguardUpdateMonitor keyguardUpdateMonitor = this.this$0;
            keyguardUpdateMonitor.mLogger.logRetryAfterFpHwUnavailable(keyguardUpdateMonitor.mHardwareFingerprintUnavailableRetryCount);
            boolean zIsEmpty = this.this$0.mFingerprintSensorProperties.isEmpty();
            KeyguardUpdateMonitor keyguardUpdateMonitor2 = this.this$0;
            if (!zIsEmpty) {
                keyguardUpdateMonitor2.updateFingerprintListeningState(2);
                return;
            }
            int i = keyguardUpdateMonitor2.mHardwareFingerprintUnavailableRetryCount;
            if (i < 20) {
                keyguardUpdateMonitor2.mHardwareFingerprintUnavailableRetryCount = i + 1;
                keyguardUpdateMonitor2.mHandler.postDelayed(keyguardUpdateMonitor2.mRetryFingerprintAuthenticationAfterHwUnavailable, 500L);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.keyguard.KeyguardUpdateMonitor$6, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass6 implements FaceAuthenticationListener {
        public /* synthetic */ KeyguardUpdateMonitor this$0;

        @Override // com.android.systemui.deviceentry.domain.interactor.FaceAuthenticationListener
        public final void onAuthEnrollmentStateChanged() {
            KeyguardUpdateMonitor.m5133$$Nest$mnotifyAboutEnrollmentChange(this.this$0, 8);
        }

        @Override // com.android.systemui.deviceentry.domain.interactor.FaceAuthenticationListener
        public final void onAuthenticatedChanged(boolean z) {
            KeyguardUpdateMonitor keyguardUpdateMonitor = this.this$0;
            if (z) {
                return;
            }
            for (int i = 0; i < keyguardUpdateMonitor.mCallbacks.size(); i++) {
                KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback = (KeyguardUpdateMonitorCallback) ((WeakReference) keyguardUpdateMonitor.mCallbacks.get(i)).get();
                if (keyguardUpdateMonitorCallback != null) {
                    keyguardUpdateMonitorCallback.onFacesCleared();
                }
            }
        }

        @Override // com.android.systemui.deviceentry.domain.interactor.FaceAuthenticationListener
        public final void onAuthenticationStatusChanged(FaceAuthenticationStatus faceAuthenticationStatus) {
            KeyguardUpdateMonitor keyguardUpdateMonitor = this.this$0;
            if (faceAuthenticationStatus instanceof AcquiredFaceAuthenticationStatus) {
                int acquiredInfo = ((AcquiredFaceAuthenticationStatus) faceAuthenticationStatus).getAcquiredInfo();
                int i = KeyguardUpdateMonitor.BIOMETRIC_STATE_STOPPED;
                Assert.isMainThread();
                for (int i2 = 0; i2 < keyguardUpdateMonitor.mCallbacks.size(); i2++) {
                    KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback = (KeyguardUpdateMonitorCallback) ((WeakReference) keyguardUpdateMonitor.mCallbacks.get(i2)).get();
                    if (keyguardUpdateMonitorCallback != null) {
                        keyguardUpdateMonitorCallback.onBiometricAcquired(BiometricSourceType.FACE, acquiredInfo);
                    }
                }
                if (keyguardUpdateMonitor.mActiveUnlockConfig.shouldRequestActiveUnlockOnFaceAcquireInfo(acquiredInfo)) {
                    keyguardUpdateMonitor.requestActiveUnlock(ActiveUnlockConfig.ActiveUnlockRequestOrigin.BIOMETRIC_FAIL, "faceAcquireInfo-" + acquiredInfo);
                    return;
                }
                return;
            }
            if (faceAuthenticationStatus instanceof ErrorFaceAuthenticationStatus) {
                ErrorFaceAuthenticationStatus errorFaceAuthenticationStatus = (ErrorFaceAuthenticationStatus) faceAuthenticationStatus;
                keyguardUpdateMonitor.handleFaceError(errorFaceAuthenticationStatus.getMsgId(), errorFaceAuthenticationStatus.getMsg());
                return;
            }
            if (faceAuthenticationStatus instanceof FailedFaceAuthenticationStatus) {
                int i3 = KeyguardUpdateMonitor.BIOMETRIC_STATE_STOPPED;
                keyguardUpdateMonitor.handleFaceAuthFailed();
                return;
            }
            if (faceAuthenticationStatus instanceof HelpFaceAuthenticationStatus) {
                HelpFaceAuthenticationStatus helpFaceAuthenticationStatus = (HelpFaceAuthenticationStatus) faceAuthenticationStatus;
                int msgId = helpFaceAuthenticationStatus.getMsgId();
                String msg = helpFaceAuthenticationStatus.getMsg();
                int i4 = KeyguardUpdateMonitor.BIOMETRIC_STATE_STOPPED;
                keyguardUpdateMonitor.handleFaceHelp(msgId, msg);
                return;
            }
            if (faceAuthenticationStatus instanceof SuccessFaceAuthenticationStatus) {
                FaceManager.AuthenticationResult successResult = ((SuccessFaceAuthenticationStatus) faceAuthenticationStatus).getSuccessResult();
                Trace.traceBegin(8L, "face_unlock");
                JankUtils.latencySceneBegin(keyguardUpdateMonitor.mContext, 11, JankUtils.FACE_UNLOCK_DESC, 1000L);
                if (!keyguardUpdateMonitor.mOplusKeyguardUpdateMonitor.onFaceAuthenticationSucceeded(successResult, keyguardUpdateMonitor.mKeyguardShowing)) {
                    keyguardUpdateMonitor.handleFaceAuthenticated(successResult.getUserId(), successResult.isStrongBiometric());
                }
                JankUtils.latencySceneEnd(keyguardUpdateMonitor.mContext, 11);
                Trace.traceEnd(8L);
            }
        }

        @Override // com.android.systemui.deviceentry.domain.interactor.FaceAuthenticationListener
        public final void onDetectionStatusChanged(FaceDetectionStatus faceDetectionStatus) {
            KeyguardUpdateMonitor.m5131$$Nest$mhandleBiometricDetected(this.this$0, faceDetectionStatus.getUserId(), BiometricSourceType.FACE, faceDetectionStatus.isStrongBiometric);
        }

        @Override // com.android.systemui.deviceentry.domain.interactor.FaceAuthenticationListener
        public final void onLockoutStateChanged() {
            KeyguardUpdateMonitor keyguardUpdateMonitor = this.this$0;
            BiometricSourceType biometricSourceType = BiometricSourceType.FACE;
            int i = KeyguardUpdateMonitor.BIOMETRIC_STATE_STOPPED;
            keyguardUpdateMonitor.notifyLockedOutStateChanged(biometricSourceType);
        }

        @Override // com.android.systemui.deviceentry.domain.interactor.FaceAuthenticationListener
        public final void onRunningStateChanged() {
            KeyguardUpdateMonitor keyguardUpdateMonitor = this.this$0;
            int i = KeyguardUpdateMonitor.BIOMETRIC_STATE_STOPPED;
            Assert.isMainThread();
            for (int i2 = 0; i2 < keyguardUpdateMonitor.mCallbacks.size(); i2++) {
                KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback = (KeyguardUpdateMonitorCallback) ((WeakReference) keyguardUpdateMonitor.mCallbacks.get(i2)).get();
                if (keyguardUpdateMonitorCallback != null) {
                    keyguardUpdateMonitorCallback.onBiometricRunningStateChanged(BiometricSourceType.FACE, keyguardUpdateMonitor.isFaceAuthOrDetectionRunning());
                }
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @VisibleForTesting
    /* loaded from: classes3.dex */
    class BiometricAuthenticated {
        public boolean mAuthenticated;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public final class SafeFingerprintAuthCallback extends FingerprintManager.AuthenticationCallback {
        public long mBoundSessionId;
        public FingerprintManager.AuthenticationCallback mDelegate;
        public WeakReference mMonitorRef;

        public final void onAuthenticationAcquired(int i) {
            KeyguardUpdateMonitor$17$$ExternalSyntheticLambda0 keyguardUpdateMonitor$17$$ExternalSyntheticLambda0 = new KeyguardUpdateMonitor$17$$ExternalSyntheticLambda0(1);
            keyguardUpdateMonitor$17$$ExternalSyntheticLambda0.f$0 = this;
            keyguardUpdateMonitor$17$$ExternalSyntheticLambda0.f$1 = i;
            VarHandle.storeStoreFence();
            validateAndDelegate("onAuthenticationAcquired", keyguardUpdateMonitor$17$$ExternalSyntheticLambda0);
        }

        @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
        public final void onAuthenticationError(int i, CharSequence charSequence) {
            KeyguardUpdateMonitor$SafeFingerprintAuthCallback$$ExternalSyntheticLambda3 keyguardUpdateMonitor$SafeFingerprintAuthCallback$$ExternalSyntheticLambda3 = new KeyguardUpdateMonitor$SafeFingerprintAuthCallback$$ExternalSyntheticLambda3(1);
            keyguardUpdateMonitor$SafeFingerprintAuthCallback$$ExternalSyntheticLambda3.f$0 = this;
            keyguardUpdateMonitor$SafeFingerprintAuthCallback$$ExternalSyntheticLambda3.f$1 = i;
            keyguardUpdateMonitor$SafeFingerprintAuthCallback$$ExternalSyntheticLambda3.f$2 = charSequence;
            VarHandle.storeStoreFence();
            validateAndDelegate("onAuthenticationError", keyguardUpdateMonitor$SafeFingerprintAuthCallback$$ExternalSyntheticLambda3);
        }

        @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
        public final void onAuthenticationFailed() {
            KeyguardUpdateMonitor$17$$ExternalSyntheticLambda1 keyguardUpdateMonitor$17$$ExternalSyntheticLambda1 = new KeyguardUpdateMonitor$17$$ExternalSyntheticLambda1(1);
            keyguardUpdateMonitor$17$$ExternalSyntheticLambda1.f$0 = this;
            VarHandle.storeStoreFence();
            validateAndDelegate("onAuthenticationFailed", keyguardUpdateMonitor$17$$ExternalSyntheticLambda1);
        }

        @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
        public final void onAuthenticationHelp(int i, CharSequence charSequence) {
            KeyguardUpdateMonitor$SafeFingerprintAuthCallback$$ExternalSyntheticLambda3 keyguardUpdateMonitor$SafeFingerprintAuthCallback$$ExternalSyntheticLambda3 = new KeyguardUpdateMonitor$SafeFingerprintAuthCallback$$ExternalSyntheticLambda3(0);
            keyguardUpdateMonitor$SafeFingerprintAuthCallback$$ExternalSyntheticLambda3.f$0 = this;
            keyguardUpdateMonitor$SafeFingerprintAuthCallback$$ExternalSyntheticLambda3.f$1 = i;
            keyguardUpdateMonitor$SafeFingerprintAuthCallback$$ExternalSyntheticLambda3.f$2 = charSequence;
            VarHandle.storeStoreFence();
            validateAndDelegate("onAuthenticationHelp", keyguardUpdateMonitor$SafeFingerprintAuthCallback$$ExternalSyntheticLambda3);
        }

        @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
        public final void onAuthenticationSucceeded(FingerprintManager.AuthenticationResult authenticationResult) {
            KeyguardUpdateMonitor$$ExternalSyntheticLambda32 keyguardUpdateMonitor$$ExternalSyntheticLambda32 = new KeyguardUpdateMonitor$$ExternalSyntheticLambda32(3);
            keyguardUpdateMonitor$$ExternalSyntheticLambda32.f$0 = this;
            keyguardUpdateMonitor$$ExternalSyntheticLambda32.f$1 = authenticationResult;
            VarHandle.storeStoreFence();
            validateAndDelegate("onAuthenticationSucceeded", keyguardUpdateMonitor$$ExternalSyntheticLambda32);
        }

        public final void onUdfpsPointerDown(int i) {
            if (this.mMonitorRef.get() != null) {
                this.mDelegate.onUdfpsPointerDown(i);
            }
        }

        public final void onUdfpsPointerUp(int i) {
            if (this.mMonitorRef.get() != null) {
                this.mDelegate.onUdfpsPointerUp(i);
            }
        }

        public final void validateAndDelegate(String str, Runnable runnable) {
            KeyguardUpdateMonitor keyguardUpdateMonitor = (KeyguardUpdateMonitor) this.mMonitorRef.get();
            if (keyguardUpdateMonitor == null) {
                if (LogUtil.getNormalDebug()) {
                    KgdLogUtil.d("KeyguardUpdateMonitor", str.concat(" ignored: monitor recycled"));
                }
            } else {
                if (this.mBoundSessionId == keyguardUpdateMonitor.mCurrentFingerprintSessionId) {
                    runnable.run();
                    return;
                }
                StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m(str, " ignored: stale session, bound=");
                sbM16m.append(this.mBoundSessionId);
                sbM16m.append(", current=");
                sbM16m.append(keyguardUpdateMonitor.mCurrentFingerprintSessionId);
                KgdLogUtil.w("KeyguardUpdateMonitor", sbM16m.toString());
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public final class SafeFingerprintDetectCallback implements FingerprintManager.FingerprintDetectionCallback {
        public final long mBoundSessionId;
        public final AnonymousClass11 mDelegate;
        public final WeakReference mMonitorRef;

        public SafeFingerprintDetectCallback(KeyguardUpdateMonitor keyguardUpdateMonitor, long j) {
            this.mMonitorRef = new WeakReference(keyguardUpdateMonitor);
            this.mBoundSessionId = j;
            this.mDelegate = keyguardUpdateMonitor.mFingerprintDetectionCallback;
        }

        public final void onDetectionError(int i) {
            KeyguardUpdateMonitor$17$$ExternalSyntheticLambda0 keyguardUpdateMonitor$17$$ExternalSyntheticLambda0 = new KeyguardUpdateMonitor$17$$ExternalSyntheticLambda0(2);
            keyguardUpdateMonitor$17$$ExternalSyntheticLambda0.f$0 = this;
            keyguardUpdateMonitor$17$$ExternalSyntheticLambda0.f$1 = i;
            VarHandle.storeStoreFence();
            validateAndDelegate("onDetectionError", keyguardUpdateMonitor$17$$ExternalSyntheticLambda0);
        }

        public final void onFingerprintDetected(int i, int i2, boolean z) {
            KeyguardUpdateMonitor$2$$ExternalSyntheticLambda0 keyguardUpdateMonitor$2$$ExternalSyntheticLambda0 = new KeyguardUpdateMonitor$2$$ExternalSyntheticLambda0(1);
            keyguardUpdateMonitor$2$$ExternalSyntheticLambda0.f$0 = this;
            keyguardUpdateMonitor$2$$ExternalSyntheticLambda0.f$1 = i;
            keyguardUpdateMonitor$2$$ExternalSyntheticLambda0.f$2 = i2;
            keyguardUpdateMonitor$2$$ExternalSyntheticLambda0.f$3 = z;
            VarHandle.storeStoreFence();
            validateAndDelegate("onFingerprintDetected", keyguardUpdateMonitor$2$$ExternalSyntheticLambda0);
        }

        public final void validateAndDelegate(String str, Runnable runnable) {
            KeyguardUpdateMonitor keyguardUpdateMonitor = (KeyguardUpdateMonitor) this.mMonitorRef.get();
            if (keyguardUpdateMonitor == null) {
                if (LogUtil.getNormalDebug()) {
                    KgdLogUtil.d("KeyguardUpdateMonitor", str.concat(" ignored: monitor recycled"));
                }
            } else {
                if (this.mBoundSessionId == keyguardUpdateMonitor.mCurrentFingerprintSessionId) {
                    runnable.run();
                    return;
                }
                StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m(str, " ignored: stale session, bound=");
                sbM16m.append(this.mBoundSessionId);
                sbM16m.append(", current=");
                sbM16m.append(keyguardUpdateMonitor.mCurrentFingerprintSessionId);
                KgdLogUtil.w("KeyguardUpdateMonitor", sbM16m.toString());
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class SimData {
        public int simState;
        public int slotId;
        public int subId;

        public SimData(int i, int i2, int i3) {
            this.simState = i;
            this.slotId = i2;
            this.subId = i3;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("SimData{state=");
            sb.append(this.simState);
            sb.append(",slotId=");
            sb.append(this.slotId);
            sb.append(",subId=");
            return SurfaceContainer$$ExternalSyntheticOutline0.m(this.subId, "}", sb);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class StrongAuthTracker extends LockPatternUtils.StrongAuthTracker {
        public StrongAuthTracker(Context context, Looper looper) {
            super(context, looper);
        }

        public final boolean hasUserAuthenticatedSinceBoot() {
            return (getStrongAuthForUser(KeyguardUpdateMonitor.mSelectedUserInteractor.getSelectedUserId()) & 1) == 0;
        }

        public final void onIsNonStrongBiometricAllowedChanged(int i) {
            KeyguardUpdateMonitor.this.notifyNonStrongBiometricAllowedChanged(i);
        }

        public final void onStrongAuthRequiredChanged(int i) {
            KeyguardUpdateMonitor.this.notifyStrongAuthAllowedChanged(i);
        }
    }

    /* renamed from: -$$Nest$mhandleBiometricDetected, reason: not valid java name */
    public static void m5131$$Nest$mhandleBiometricDetected(KeyguardUpdateMonitor keyguardUpdateMonitor, int i, BiometricSourceType biometricSourceType, boolean z) {
        Trace.beginSection("KeyGuardUpdateMonitor#handlerBiometricDetected");
        KgdLogUtil.i("KeyguardUpdateMonitor", "handleBiometricDetected authUserId = " + i + " biometricSourceType = " + biometricSourceType + " isStrongBiometric = " + z);
        Assert.isMainThread();
        Trace.beginSection("KeyGuardUpdateMonitor#onBiometricDetected");
        for (int i2 = 0; i2 < keyguardUpdateMonitor.mCallbacks.size(); i2++) {
            KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback = (KeyguardUpdateMonitorCallback) ((WeakReference) keyguardUpdateMonitor.mCallbacks.get(i2)).get();
            if (keyguardUpdateMonitorCallback != null) {
                keyguardUpdateMonitorCallback.onBiometricDetected(biometricSourceType);
            }
        }
        Trace.endSection();
        if (biometricSourceType == BiometricSourceType.FINGERPRINT) {
            keyguardUpdateMonitor.mLogger.logFingerprintDetected(i, z);
            if (((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusBiometricAuthController().isFpClientStop()) {
                keyguardUpdateMonitor.setFingerprintRunningState(0);
                ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusBiometricAuthController().hideUdfpsOverlay();
            }
        } else if (biometricSourceType == BiometricSourceType.FACE) {
            keyguardUpdateMonitor.mLogger.logFaceDetected(i, z);
        }
        Trace.endSection();
    }

    /* renamed from: -$$Nest$mhandleDreamingStateChanged, reason: not valid java name */
    public static void m5132$$Nest$mhandleDreamingStateChanged(KeyguardUpdateMonitor keyguardUpdateMonitor, int i) {
        Assert.isMainThread();
        keyguardUpdateMonitor.mIsDreaming = i == 1;
        keyguardUpdateMonitor.mOplusKeyguardUpdateMonitor.handleDreamingStateChanged(i);
        if (keyguardUpdateMonitor.mIsDreaming) {
            keyguardUpdateMonitor.setForceIsDismissibleKeyguard(false);
        }
        for (int i2 = 0; i2 < keyguardUpdateMonitor.mCallbacks.size(); i2++) {
            KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback = (KeyguardUpdateMonitorCallback) ((WeakReference) keyguardUpdateMonitor.mCallbacks.get(i2)).get();
            if (keyguardUpdateMonitorCallback != null) {
                keyguardUpdateMonitorCallback.onDreamingStateChanged(keyguardUpdateMonitor.mIsDreaming);
            }
        }
        keyguardUpdateMonitor.updateFingerprintListeningState(2);
    }

    /* renamed from: -$$Nest$mnotifyAboutEnrollmentChange, reason: not valid java name */
    public static void m5133$$Nest$mnotifyAboutEnrollmentChange(KeyguardUpdateMonitor keyguardUpdateMonitor, int i) {
        BiometricSourceType biometricSourceType;
        if (i == 2) {
            biometricSourceType = BiometricSourceType.FINGERPRINT;
        } else if (i != 8) {
            return;
        } else {
            biometricSourceType = BiometricSourceType.FACE;
        }
        keyguardUpdateMonitor.mLogger.notifyAboutEnrollmentsChanged(biometricSourceType);
        Assert.isMainThread();
        for (int i2 = 0; i2 < keyguardUpdateMonitor.mCallbacks.size(); i2++) {
            KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback = (KeyguardUpdateMonitorCallback) ((WeakReference) keyguardUpdateMonitor.mCallbacks.get(i2)).get();
            if (keyguardUpdateMonitorCallback != null) {
                keyguardUpdateMonitorCallback.onBiometricEnrollmentStateChanged(biometricSourceType);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v19, types: [com.android.keyguard.KeyguardUpdateMonitor$9] */
    /* JADX WARN: Type inference failed for: r7v15, types: [android.os.Handler, com.android.keyguard.KeyguardUpdateMonitor$13] */
    @VisibleForTesting
    public KeyguardUpdateMonitor(Context context, UserTracker userTracker, Looper looper, BroadcastDispatcher broadcastDispatcher, DumpManager dumpManager, Executor executor, Executor executor2, StatusBarStateController statusBarStateController, LockPatternUtils lockPatternUtils, AuthController authController, TelephonyListenerManager telephonyListenerManager, InteractionJankMonitor interactionJankMonitor, LatencyTracker latencyTracker, ActiveUnlockConfig activeUnlockConfig, KeyguardUpdateMonitorLogger keyguardUpdateMonitorLogger, SimLogger simLogger, UiEventLogger uiEventLogger, Provider provider, TrustManager trustManager, SubscriptionManager subscriptionManager, UserManager userManager, IDreamManager iDreamManager, DreamOverlayCallbackController dreamOverlayCallbackController, DevicePolicyManager devicePolicyManager, SensorPrivacyManager sensorPrivacyManager, TelephonyManager telephonyManager, PackageManager packageManager, FingerprintManager fingerprintManager, BiometricManager biometricManager, FaceWakeUpTriggersConfig faceWakeUpTriggersConfig, DevicePostureController devicePostureController, Optional<Object> optional, TaskStackChangeListeners taskStackChangeListeners, SelectedUserInteractor selectedUserInteractor, IActivityTaskManager iActivityTaskManager, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, OplusKeyguardUpdateMonitorEx oplusKeyguardUpdateMonitorEx, Provider provider8) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mSimDataLockObject = new Object();
        this.mSimDatasBySlotId = new HashMap();
        this.mServiceStates = new HashMap();
        this.mBatteryStatus = null;
        this.mCallbacks = Lists.newArrayList();
        final int i = 0;
        this.mFingerprintRunningState = 0;
        this.mCurrentFingerprintSessionId = 0L;
        this.mActiveMobileDataSubscription = -1;
        this.mHardwareFingerprintUnavailableRetryCount = 0;
        KeyguardUpdateMonitor$$ExternalSyntheticLambda5 keyguardUpdateMonitor$$ExternalSyntheticLambda5 = new KeyguardUpdateMonitor$$ExternalSyntheticLambda5(1 == true ? 1 : 0);
        keyguardUpdateMonitor$$ExternalSyntheticLambda5.f$0 = this;
        VarHandle.storeStoreFence();
        this.mFpCancelNotReceived = keyguardUpdateMonitor$$ExternalSyntheticLambda5;
        this.mBiometricEnabledCallback = new AnonymousClass2();
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.this$0 = this;
        VarHandle.storeStoreFence();
        this.mPhoneStateListener = anonymousClass3;
        this.mSubscriptionListener = new SubscriptionManager.OnSubscriptionsChangedListener() { // from class: com.android.keyguard.KeyguardUpdateMonitor.4
            @Override // android.telephony.SubscriptionManager.OnSubscriptionsChangedListener
            public final void onSubscriptionsChanged() {
                sendEmptyMessage(328);
            }
        };
        this.mUserHasTrust = new SparseBooleanArray();
        this.mUserTrustIsManaged = new SparseBooleanArray();
        this.mUserTrustIsUsuallyManaged = new SparseBooleanArray();
        this.mBiometricEnabledForUser = new SparseBooleanArray();
        this.mSecondaryLockscreenRequirement = new HashMap();
        this.mFingerprintListenBuffer = new KeyguardFingerprintListenModel.Buffer();
        this.mActiveUnlockTriggerBuffer = new KeyguardActiveUnlockModel.Buffer();
        this.mUserFingerprintAuthenticated = new SparseArray<>();
        this.mUserSwitchLogStrList = new ArrayList();
        AnonymousClass5 anonymousClass5 = new AnonymousClass5();
        anonymousClass5.this$0 = this;
        VarHandle.storeStoreFence();
        this.mRetryFingerprintAuthenticationAfterHwUnavailable = anonymousClass5;
        AnonymousClass6 anonymousClass6 = new AnonymousClass6();
        anonymousClass6.this$0 = this;
        VarHandle.storeStoreFence();
        this.mFaceAuthenticationListener = anonymousClass6;
        this.mBroadcastReceiver = new BroadcastReceiver(this) { // from class: com.android.keyguard.KeyguardUpdateMonitor.7
            public final /* synthetic */ KeyguardUpdateMonitor this$0;

            {
                this.this$0 = this;
            }

            /* JADX WARN: Removed duplicated region for block: B:82:0x01f4  */
            @Override // android.content.BroadcastReceiver
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onReceive(android.content.Context r9, android.content.Intent r10) {
                /*
                    Method dump skipped, instructions count: 772
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.android.keyguard.KeyguardUpdateMonitor.AnonymousClass7.onReceive(android.content.Context, android.content.Intent):void");
            }
        };
        final char c = 1 == true ? 1 : 0;
        this.mBroadcastAllReceiver = new BroadcastReceiver(this) { // from class: com.android.keyguard.KeyguardUpdateMonitor.7
            public final /* synthetic */ KeyguardUpdateMonitor this$0;

            {
                this.this$0 = this;
            }

            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context v, Intent v2) {
                /*
                    Method dump skipped, instructions count: 772
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.android.keyguard.KeyguardUpdateMonitor.AnonymousClass7.onReceive(android.content.Context, android.content.Intent):void");
            }
        };
        this.mFingerprintLockoutResetCallback = new FingerprintManager.LockoutResetCallback() { // from class: com.android.keyguard.KeyguardUpdateMonitor.9
            public final void onLockoutReset(int i2) {
                KeyguardUpdateMonitor keyguardUpdateMonitor = KeyguardUpdateMonitor.this;
                int i3 = KeyguardUpdateMonitor.BIOMETRIC_STATE_STOPPED;
                keyguardUpdateMonitor.handleFingerprintLockoutReset(0);
            }
        };
        this.mFingerprintAuthenticationCallback = new FingerprintManager.AuthenticationCallback() { // from class: com.android.keyguard.KeyguardUpdateMonitor.10
            public final void onAuthenticationAcquired(int i2) {
                KeyguardUpdateMonitor.this.mOplusKeyguardUpdateMonitor.onFingerprintAuthenticationAcquired();
                KgdLogUtil.i("KeyguardUpdateMonitor", "FingerprintManager, onAuthenticationAcquired, acquireInfo=" + i2);
                Trace.beginSection("KeyguardUpdateMonitor#onAuthenticationAcquired");
                KeyguardUpdateMonitor.this.mLogger.logFingerprintAcquired(i2);
                KeyguardUpdateMonitor keyguardUpdateMonitor = KeyguardUpdateMonitor.this;
                Assert.isMainThread();
                for (int i3 = 0; i3 < keyguardUpdateMonitor.mCallbacks.size(); i3++) {
                    KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback = (KeyguardUpdateMonitorCallback) ((WeakReference) keyguardUpdateMonitor.mCallbacks.get(i3)).get();
                    if (keyguardUpdateMonitorCallback != null) {
                        keyguardUpdateMonitorCallback.onBiometricAcquired(BiometricSourceType.FINGERPRINT, i2);
                    }
                }
                Trace.endSection();
            }

            @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
            public final void onAuthenticationError(int i2, CharSequence charSequence) {
                Trace.beginSection("KeyguardUpdateMonitor#onAuthenticationError");
                KeyguardUpdateMonitor.this.mOplusKeyguardUpdateMonitor.onFingerprintAuthenticationError();
                Log.i("KeyguardUpdateMonitor", "FingerprintManager, onAuthenticationError, errMsgId=" + i2 + ", errString=" + ((Object) charSequence));
                KeyguardUpdateMonitor.this.handleFingerprintError(i2, charSequence.toString());
                Trace.endSection();
            }

            @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
            public final void onAuthenticationFailed() {
                KeyguardUpdateMonitor.this.requestActiveUnlock(ActiveUnlockConfig.ActiveUnlockRequestOrigin.BIOMETRIC_FAIL, "fingerprintFailure-dismissKeyguard", true);
                KeyguardUpdateMonitor.this.mOplusKeyguardUpdateMonitor.onFingerprintFingerAuthenticationFailed();
                Log.i("KeyguardUpdateMonitor", "FingerprintManager, onAuthenticationFailed");
                KeyguardUpdateMonitor keyguardUpdateMonitor = KeyguardUpdateMonitor.this;
                Assert.isMainThread();
                if (keyguardUpdateMonitor.mHandler.hasCallbacks(keyguardUpdateMonitor.mFpCancelNotReceived)) {
                    keyguardUpdateMonitor.mLogger.d("handleFingerprintAuthFailed() triggered while waiting for cancellation, removing watchdog");
                    keyguardUpdateMonitor.mHandler.removeCallbacks(keyguardUpdateMonitor.mFpCancelNotReceived);
                }
                keyguardUpdateMonitor.mLogger.d("handleFingerprintAuthFailed");
                for (int i2 = 0; i2 < keyguardUpdateMonitor.mCallbacks.size(); i2++) {
                    KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback = (KeyguardUpdateMonitorCallback) ((WeakReference) keyguardUpdateMonitor.mCallbacks.get(i2)).get();
                    if (keyguardUpdateMonitorCallback != null) {
                        keyguardUpdateMonitorCallback.onBiometricAuthFailed(BiometricSourceType.FINGERPRINT);
                    }
                }
                boolean zIsUdfpsSupported = keyguardUpdateMonitor.mAuthController.isUdfpsSupported();
                Context context2 = keyguardUpdateMonitor.mContext;
                if (zIsUdfpsSupported) {
                    keyguardUpdateMonitor.handleFingerprintHelp(-1, context2.getString(R.string.invalidPin));
                } else {
                    keyguardUpdateMonitor.handleFingerprintHelp(-1, context2.getString(R.string.indeterminate_progress_54));
                }
            }

            @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
            public final void onAuthenticationHelp(int i2, CharSequence charSequence) {
                Trace.beginSection("KeyguardUpdateMonitor#onAuthenticationHelp");
                Log.i("KeyguardUpdateMonitor", "FingerprintManager, onAuthenticationHelp, helpMsgId=" + i2 + ", helpString=" + ((Object) charSequence));
                KeyguardUpdateMonitor keyguardUpdateMonitor = KeyguardUpdateMonitor.this;
                String string = charSequence.toString();
                int i3 = KeyguardUpdateMonitor.BIOMETRIC_STATE_STOPPED;
                keyguardUpdateMonitor.handleFingerprintHelp(i2, string);
                Trace.endSection();
            }

            @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
            public final void onAuthenticationSucceeded(FingerprintManager.AuthenticationResult authenticationResult) {
                Trace.beginSection("KeyguardUpdateMonitor#onAuthenticationSucceeded");
                ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusBiometricAuthController().setFingerprintAuthenticated(true);
                KeyguardUpdateMonitor keyguardUpdateMonitor = KeyguardUpdateMonitor.this;
                if (keyguardUpdateMonitor.mIsSecureLockDeviceEnabled) {
                    ((SecureLockDeviceInteractor) keyguardUpdateMonitor.mSecureLockDeviceInteractor.get()).onReadyToDismissBiometricAuth();
                }
                KeyguardUpdateMonitor keyguardUpdateMonitor2 = KeyguardUpdateMonitor.this;
                if (keyguardUpdateMonitor2.mOplusKeyguardUpdateMonitor.onFpAuthenticationSucceeded(authenticationResult, keyguardUpdateMonitor2.mKeyguardShowing, this)) {
                    Trace.endSection();
                } else {
                    KeyguardUpdateMonitor.this.handleFingerprintAuthenticated(authenticationResult.getUserId(), authenticationResult.isStrongBiometric());
                    Trace.endSection();
                }
            }

            public final void onUdfpsPointerDown(int i2) {
                KeyguardUpdateMonitor.this.mLogger.logUdfpsPointerDown(i2);
                KeyguardUpdateMonitor keyguardUpdateMonitor = KeyguardUpdateMonitor.this;
                if (keyguardUpdateMonitor.mOplusKeyguardUpdateMonitor.onUdfpsPointerDownOrUp(true, keyguardUpdateMonitor.mCallbacks)) {
                    return;
                }
                KeyguardUpdateMonitor.this.requestFaceAuth("Face auth triggered due to finger down on UDFPS");
            }

            public final void onUdfpsPointerUp(int i2) {
                KeyguardUpdateMonitor.this.mLogger.logUdfpsPointerUp(i2);
                KeyguardUpdateMonitor keyguardUpdateMonitor = KeyguardUpdateMonitor.this;
                keyguardUpdateMonitor.mOplusKeyguardUpdateMonitor.onUdfpsPointerDownOrUp(false, keyguardUpdateMonitor.mCallbacks);
            }
        };
        AnonymousClass11 anonymousClass11 = new AnonymousClass11();
        anonymousClass11.this$0 = this;
        VarHandle.storeStoreFence();
        this.mFingerprintDetectionCallback = anonymousClass11;
        AnonymousClass12 anonymousClass12 = new AnonymousClass12();
        anonymousClass12.this$0 = this;
        VarHandle.storeStoreFence();
        this.mPostureCallback = anonymousClass12;
        this.mFingerprintSensorProperties = Collections.EMPTY_LIST;
        VarHandle.storeStoreFence();
        AnonymousClass18 anonymousClass18 = new AnonymousClass18();
        anonymousClass18.this$0 = this;
        VarHandle.storeStoreFence();
        this.mUserChangedCallback = anonymousClass18;
        AnonymousClass20 anonymousClass20 = new AnonymousClass20();
        anonymousClass20.this$0 = this;
        VarHandle.storeStoreFence();
        this.mTaskStackListener = anonymousClass20;
        this.mContext = context;
        this.mSubscriptionManager = subscriptionManager;
        this.mUserTracker = userTracker;
        this.mTelephonyListenerManager = telephonyListenerManager;
        this.mDeviceProvisioned = Settings.Global.getInt(context.getContentResolver(), "device_provisioned", 0) != 0;
        this.mStrongAuthTracker = new StrongAuthTracker(context, looper);
        this.mBackgroundExecutor = executor;
        this.mMainExecutor = executor2;
        this.mBroadcastDispatcher = broadcastDispatcher;
        this.mInteractionJankMonitor = interactionJankMonitor;
        this.mLatencyTracker = latencyTracker;
        this.mStatusBarStateController = statusBarStateController;
        statusBarStateController.addCallback(anonymousClass1);
        this.mStatusBarState = statusBarStateController.getState();
        this.mLockPatternUtils = lockPatternUtils;
        this.mAuthController = authController;
        dumpManager.registerDumpable(this);
        this.mSensorPrivacyManager = sensorPrivacyManager;
        this.mActiveUnlockConfig = activeUnlockConfig;
        this.mLogger = keyguardUpdateMonitorLogger;
        this.mSimLogger = simLogger;
        this.mUiEventLogger = uiEventLogger;
        this.mSessionTrackerProvider = provider;
        this.mTrustManager = trustManager;
        this.mUserManager = userManager;
        this.mDreamManager = iDreamManager;
        this.mTelephonyManager = telephonyManager;
        this.mDevicePolicyManager = devicePolicyManager;
        this.mPackageManager = packageManager;
        this.mFpm = fingerprintManager;
        this.mBiometricManager = biometricManager;
        this.mConfigFaceAuthSupportedPosture = context.getResources().getInteger(com.android.systemui.R.integer.config_face_auth_supported_posture);
        this.mDefaultCancelSignalTimeout = 5000;
        this.mFaceWakeUpTriggersConfig = faceWakeUpTriggersConfig;
        this.mAllowFingerprintOnOccludingActivitiesFromPackage = (Set) Arrays.stream(context.getResources().getStringArray(com.android.systemui.R.array.config_fingerprint_listen_on_occluding_activity_packages)).collect(Collectors.toSet());
        this.mDevicePostureController = devicePostureController;
        this.mTaskStackChangeListeners = taskStackChangeListeners;
        this.mActivityTaskManager = iActivityTaskManager;
        mSelectedUserInteractor = selectedUserInteractor;
        if (optional.orElse(null) != null) {
            Status$$ExternalSyntheticBUOutline0.m();
            throw null;
        }
        this.mIsSystemUser = userManager.isSystemUser();
        this.mSecureLockDeviceInteractor = provider2;
        this.mJavaAdapter = provider4;
        this.mCommunalSceneInteractor = provider6;
        ?? r7 = new Handler(looper) { // from class: com.android.keyguard.KeyguardUpdateMonitor.13
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                int i2 = message.what;
                int i3 = 0;
                if (i2 == 301) {
                    KeyguardUpdateMonitor keyguardUpdateMonitor = KeyguardUpdateMonitor.this;
                    int i4 = KeyguardUpdateMonitor.BIOMETRIC_STATE_STOPPED;
                    Assert.isMainThread();
                    while (i3 < keyguardUpdateMonitor.mCallbacks.size()) {
                        KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback = (KeyguardUpdateMonitorCallback) ((WeakReference) keyguardUpdateMonitor.mCallbacks.get(i3)).get();
                        if (keyguardUpdateMonitorCallback != null) {
                            keyguardUpdateMonitorCallback.onTimeChanged();
                        }
                        i3++;
                    }
                    keyguardUpdateMonitor.mOplusKeyguardUpdateMonitor.handleTimeUpdate();
                    return;
                }
                if (i2 == 302) {
                    KeyguardUpdateMonitor keyguardUpdateMonitor2 = KeyguardUpdateMonitor.this;
                    BatteryStatus batteryStatus = (BatteryStatus) message.obj;
                    int i5 = KeyguardUpdateMonitor.BIOMETRIC_STATE_STOPPED;
                    keyguardUpdateMonitor2.handleBatteryUpdate(batteryStatus);
                    return;
                }
                if (i2 == 304) {
                    KeyguardUpdateMonitor.this.handleSimStateChange(message.arg1, message.arg2, ((Integer) message.obj).intValue());
                    return;
                }
                if (i2 == 306) {
                    KeyguardUpdateMonitor keyguardUpdateMonitor3 = KeyguardUpdateMonitor.this;
                    String str = (String) message.obj;
                    int i6 = KeyguardUpdateMonitor.BIOMETRIC_STATE_STOPPED;
                    Assert.isMainThread();
                    keyguardUpdateMonitor3.mLogger.logPhoneStateChanged(str);
                    if (TelephonyManager.EXTRA_STATE_IDLE.equals(str)) {
                        keyguardUpdateMonitor3.mPhoneState = 0;
                    } else if (TelephonyManager.EXTRA_STATE_OFFHOOK.equals(str)) {
                        keyguardUpdateMonitor3.mPhoneState = 2;
                    } else if (TelephonyManager.EXTRA_STATE_RINGING.equals(str)) {
                        keyguardUpdateMonitor3.mPhoneState = 1;
                    }
                    while (i3 < keyguardUpdateMonitor3.mCallbacks.size()) {
                        KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback2 = (KeyguardUpdateMonitorCallback) ((WeakReference) keyguardUpdateMonitor3.mCallbacks.get(i3)).get();
                        if (keyguardUpdateMonitorCallback2 != null) {
                            keyguardUpdateMonitorCallback2.onPhoneStateChanged(keyguardUpdateMonitor3.mPhoneState);
                        }
                        i3++;
                    }
                    return;
                }
                if (i2 == 312) {
                    KeyguardUpdateMonitor.this.handleKeyguardReset();
                    return;
                }
                if (i2 == 314) {
                    KeyguardUpdateMonitor.this.handleUserSwitchComplete(message.arg1);
                    return;
                }
                if (i2 == 600) {
                    KeyguardUpdateMonitor keyguardUpdateMonitor4 = KeyguardUpdateMonitor.this;
                    keyguardUpdateMonitor4.mOplusKeyguardUpdateMonitor.updateGlobalThemeFeature();
                    while (i3 < keyguardUpdateMonitor4.mCallbacks.size()) {
                        KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback3 = (KeyguardUpdateMonitorCallback) ((WeakReference) keyguardUpdateMonitor4.mCallbacks.get(i3)).get();
                        if (keyguardUpdateMonitorCallback3 != null) {
                            keyguardUpdateMonitorCallback3.onOSThemeChanged();
                        }
                        i3++;
                    }
                    return;
                }
                if (i2 == 601) {
                    KeyguardUpdateMonitor keyguardUpdateMonitor5 = KeyguardUpdateMonitor.this;
                    keyguardUpdateMonitor5.updateFingerprintListeningState(1);
                    while (i3 < keyguardUpdateMonitor5.mCallbacks.size()) {
                        KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback4 = (KeyguardUpdateMonitorCallback) ((WeakReference) keyguardUpdateMonitor5.mCallbacks.get(i3)).get();
                        if (keyguardUpdateMonitorCallback4 != null) {
                            keyguardUpdateMonitorCallback4.onSellModeClearedPassword();
                        }
                        i3++;
                    }
                    return;
                }
                switch (i2) {
                    case 308:
                        KeyguardUpdateMonitor keyguardUpdateMonitor6 = KeyguardUpdateMonitor.this;
                        int i7 = KeyguardUpdateMonitor.BIOMETRIC_STATE_STOPPED;
                        Assert.isMainThread();
                        while (i3 < keyguardUpdateMonitor6.mCallbacks.size()) {
                            KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback5 = (KeyguardUpdateMonitorCallback) ((WeakReference) keyguardUpdateMonitor6.mCallbacks.get(i3)).get();
                            if (keyguardUpdateMonitorCallback5 != null) {
                                keyguardUpdateMonitorCallback5.onDeviceProvisioned();
                            }
                            i3++;
                        }
                        if (keyguardUpdateMonitor6.mDeviceProvisionedObserver != null) {
                            keyguardUpdateMonitor6.mContext.getContentResolver().unregisterContentObserver(keyguardUpdateMonitor6.mDeviceProvisionedObserver);
                            keyguardUpdateMonitor6.mDeviceProvisionedObserver = null;
                            break;
                        }
                        break;
                    case 309:
                        KeyguardUpdateMonitor keyguardUpdateMonitor7 = KeyguardUpdateMonitor.this;
                        int i8 = message.arg1;
                        int i9 = KeyguardUpdateMonitor.BIOMETRIC_STATE_STOPPED;
                        Assert.isMainThread();
                        keyguardUpdateMonitor7.updateFingerprintListeningState(2);
                        keyguardUpdateMonitor7.updateSecondaryLockscreenRequirement(i8);
                        while (i3 < keyguardUpdateMonitor7.mCallbacks.size()) {
                            KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback6 = (KeyguardUpdateMonitorCallback) ((WeakReference) keyguardUpdateMonitor7.mCallbacks.get(i3)).get();
                            if (keyguardUpdateMonitorCallback6 != null) {
                                keyguardUpdateMonitorCallback6.onDevicePolicyManagerStateChanged();
                            }
                            i3++;
                        }
                        break;
                    case 310:
                        KeyguardUpdateMonitor.this.handleUserSwitching(message.arg1, (Runnable) message.obj);
                        break;
                    default:
                        switch (i2) {
                            case 318:
                                KeyguardUpdateMonitor keyguardUpdateMonitor8 = KeyguardUpdateMonitor.this;
                                int i10 = KeyguardUpdateMonitor.BIOMETRIC_STATE_STOPPED;
                                keyguardUpdateMonitor8.handleReportEmergencyCallAction();
                                break;
                            case 319:
                                Trace.beginSection("KeyguardUpdateMonitor#handler MSG_STARTED_WAKING_UP");
                                KeyguardUpdateMonitor keyguardUpdateMonitor9 = KeyguardUpdateMonitor.this;
                                int i11 = message.arg1;
                                Trace.beginSection("KeyguardUpdateMonitor#handleStartedWakingUp");
                                Assert.isMainThread();
                                keyguardUpdateMonitor9.mOplusKeyguardUpdateMonitor.getKeyguardStateController().getEx().clearKeyguardFpSuppressionFlags(2);
                                keyguardUpdateMonitor9.updateFingerprintListeningState(2);
                                keyguardUpdateMonitor9.mFaceWakeUpTriggersConfig.getClass();
                                keyguardUpdateMonitor9.mLogger.logActiveUnlockRequestSkippedForWakeReasonDueToFaceConfig(i11);
                                while (i3 < keyguardUpdateMonitor9.mCallbacks.size()) {
                                    KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback7 = (KeyguardUpdateMonitorCallback) ((WeakReference) keyguardUpdateMonitor9.mCallbacks.get(i3)).get();
                                    if (keyguardUpdateMonitorCallback7 != null) {
                                        keyguardUpdateMonitorCallback7.onStartedWakingUp();
                                    }
                                    i3++;
                                }
                                Trace.endSection();
                                Trace.endSection();
                                break;
                            case 320:
                                KeyguardUpdateMonitor keyguardUpdateMonitor10 = KeyguardUpdateMonitor.this;
                                int i12 = message.arg1;
                                Assert.isMainThread();
                                keyguardUpdateMonitor10.mGoingToSleep = false;
                                keyguardUpdateMonitor10.mOplusKeyguardUpdateMonitor.getKeyguardStateController().getEx().clearKeyguardFpSuppressionFlags(2);
                                keyguardUpdateMonitor10.mOplusKeyguardUpdateMonitor.setLockedOutStateChanging(false);
                                while (i3 < keyguardUpdateMonitor10.mCallbacks.size()) {
                                    KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback8 = (KeyguardUpdateMonitorCallback) ((WeakReference) keyguardUpdateMonitor10.mCallbacks.get(i3)).get();
                                    if (keyguardUpdateMonitorCallback8 != null) {
                                        keyguardUpdateMonitorCallback8.onFinishedGoingToSleep(i12);
                                    }
                                    i3++;
                                }
                                keyguardUpdateMonitor10.updateFingerprintListeningState(2);
                                break;
                            case 321:
                                KeyguardUpdateMonitor.this.handleStartedGoingToSleep(message.arg1);
                                break;
                            case 322:
                                KeyguardUpdateMonitor keyguardUpdateMonitor11 = KeyguardUpdateMonitor.this;
                                int i13 = message.arg1;
                                int i14 = message.arg2;
                                int i15 = KeyguardUpdateMonitor.BIOMETRIC_STATE_STOPPED;
                                Assert.isMainThread();
                                boolean z = keyguardUpdateMonitor11.mPrimaryBouncerIsOrWillBeShowing;
                                boolean z2 = keyguardUpdateMonitor11.mPrimaryBouncerFullyShown;
                                boolean z3 = i13 == 1;
                                keyguardUpdateMonitor11.mPrimaryBouncerIsOrWillBeShowing = z3;
                                boolean z4 = i14 == 1;
                                keyguardUpdateMonitor11.mPrimaryBouncerFullyShown = z4;
                                keyguardUpdateMonitor11.mLogger.logPrimaryKeyguardBouncerChanged(z3, z4);
                                if (keyguardUpdateMonitor11.mPrimaryBouncerFullyShown) {
                                    keyguardUpdateMonitor11.mSecureCameraLaunched = false;
                                } else {
                                    keyguardUpdateMonitor11.mCredentialAttempted = false;
                                }
                                if (z != keyguardUpdateMonitor11.mPrimaryBouncerIsOrWillBeShowing) {
                                    for (int i16 = 0; i16 < keyguardUpdateMonitor11.mCallbacks.size(); i16++) {
                                        KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback9 = (KeyguardUpdateMonitorCallback) ((WeakReference) keyguardUpdateMonitor11.mCallbacks.get(i16)).get();
                                        if (keyguardUpdateMonitorCallback9 != null) {
                                            keyguardUpdateMonitorCallback9.onKeyguardBouncerStateChanged(keyguardUpdateMonitor11.mPrimaryBouncerIsOrWillBeShowing);
                                        }
                                    }
                                    if (z2 == keyguardUpdateMonitor11.mPrimaryBouncerFullyShown) {
                                        keyguardUpdateMonitor11.updateFingerprintListeningState(2);
                                    }
                                }
                                if (z2 != keyguardUpdateMonitor11.mPrimaryBouncerFullyShown) {
                                    keyguardUpdateMonitor11.updateFingerprintListeningState(2);
                                    if (keyguardUpdateMonitor11.mPrimaryBouncerFullyShown) {
                                        keyguardUpdateMonitor11.requestActiveUnlock(ActiveUnlockConfig.ActiveUnlockRequestOrigin.UNLOCK_INTENT, "bouncerFullyShown");
                                    }
                                    while (i3 < keyguardUpdateMonitor11.mCallbacks.size()) {
                                        KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback10 = (KeyguardUpdateMonitorCallback) ((WeakReference) keyguardUpdateMonitor11.mCallbacks.get(i3)).get();
                                        if (keyguardUpdateMonitorCallback10 != null) {
                                            keyguardUpdateMonitorCallback10.onKeyguardBouncerFullyShowingChanged(keyguardUpdateMonitor11.mPrimaryBouncerFullyShown);
                                        }
                                        i3++;
                                    }
                                    break;
                                }
                                break;
                            default:
                                switch (i2) {
                                    case 328:
                                        KeyguardUpdateMonitor keyguardUpdateMonitor12 = KeyguardUpdateMonitor.this;
                                        keyguardUpdateMonitor12.mSimLogger.v("onSubscriptionInfoChanged()");
                                        Executor executor3 = keyguardUpdateMonitor12.mBackgroundExecutor;
                                        KeyguardUpdateMonitor$$ExternalSyntheticLambda5 keyguardUpdateMonitor$$ExternalSyntheticLambda52 = new KeyguardUpdateMonitor$$ExternalSyntheticLambda5(8);
                                        keyguardUpdateMonitor$$ExternalSyntheticLambda52.f$0 = keyguardUpdateMonitor12;
                                        VarHandle.storeStoreFence();
                                        executor3.execute(keyguardUpdateMonitor$$ExternalSyntheticLambda52);
                                        break;
                                    case 329:
                                        KeyguardUpdateMonitor keyguardUpdateMonitor13 = KeyguardUpdateMonitor.this;
                                        int i17 = KeyguardUpdateMonitor.BIOMETRIC_STATE_STOPPED;
                                        keyguardUpdateMonitor13.callbacksRefreshCarrierInfo();
                                        break;
                                    case 330:
                                        KeyguardUpdateMonitor.this.handleServiceStateChange(message.arg1, (ServiceState) message.obj);
                                        break;
                                    default:
                                        switch (i2) {
                                            case 332:
                                                Trace.beginSection("KeyguardUpdateMonitor#handler MSG_SCREEN_TURNED_OFF");
                                                KeyguardUpdateMonitor keyguardUpdateMonitor14 = KeyguardUpdateMonitor.this;
                                                int i18 = KeyguardUpdateMonitor.BIOMETRIC_STATE_STOPPED;
                                                Assert.isMainThread();
                                                keyguardUpdateMonitor14.mHardwareFingerprintUnavailableRetryCount = 0;
                                                keyguardUpdateMonitor14.mOplusKeyguardUpdateMonitor.setFaceCameraOccupiedRetryCount(0);
                                                keyguardUpdateMonitor14.mOplusKeyguardUpdateMonitor.handleScreenTurnedOff();
                                                OlockStateUtil olockStateUtil = OlockStateUtil.INSTANCE;
                                                if (olockStateUtil.getSafeModeEnable()) {
                                                    KgdLogUtil.i("KeyguardUpdateMonitor", "handleScreenTurnedOffForOlock");
                                                    olockStateUtil.setInOlockHomePage(true);
                                                    keyguardUpdateMonitor14.mLockPatternUtils.requireStrongAuth(1, KeyguardUpdateMonitor.mSelectedUserInteractor.getSelectedUserId());
                                                }
                                                Trace.endSection();
                                                break;
                                            case 333:
                                                KeyguardUpdateMonitor.m5132$$Nest$mhandleDreamingStateChanged(KeyguardUpdateMonitor.this, message.arg1);
                                                break;
                                            case 334:
                                                KeyguardUpdateMonitor keyguardUpdateMonitor15 = KeyguardUpdateMonitor.this;
                                                int i19 = message.arg1;
                                                int i20 = KeyguardUpdateMonitor.BIOMETRIC_STATE_STOPPED;
                                                keyguardUpdateMonitor15.handleUserUnlocked(i19);
                                                break;
                                            case 335:
                                                KeyguardUpdateMonitor.this.setAssistantVisible(((Boolean) message.obj).booleanValue());
                                                break;
                                            case 336:
                                                KeyguardUpdateMonitor.this.updateFingerprintListeningState(2);
                                                break;
                                            default:
                                                switch (i2) {
                                                    case 338:
                                                        KeyguardUpdateMonitor.this.updateTelephonyCapable(((Boolean) message.obj).booleanValue());
                                                        break;
                                                    case 339:
                                                        KeyguardUpdateMonitor keyguardUpdateMonitor16 = KeyguardUpdateMonitor.this;
                                                        String str2 = (String) message.obj;
                                                        int i21 = KeyguardUpdateMonitor.BIOMETRIC_STATE_STOPPED;
                                                        if (str2 != null) {
                                                            Assert.isMainThread();
                                                            keyguardUpdateMonitor16.mLogger.d("handleTimeZoneUpdate");
                                                            while (i3 < keyguardUpdateMonitor16.mCallbacks.size()) {
                                                                KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback11 = (KeyguardUpdateMonitorCallback) ((WeakReference) keyguardUpdateMonitor16.mCallbacks.get(i3)).get();
                                                                if (keyguardUpdateMonitorCallback11 != null) {
                                                                    keyguardUpdateMonitorCallback11.onTimeZoneChanged(TimeZone.getTimeZone(str2));
                                                                    keyguardUpdateMonitorCallback11.onTimeChanged();
                                                                }
                                                                i3++;
                                                            }
                                                            keyguardUpdateMonitor16.mOplusKeyguardUpdateMonitor.handleTimeZoneUpdate();
                                                            break;
                                                        }
                                                        break;
                                                    case DisplayImeController.ANIMATION_DURATION_HIDE_MS /* 340 */:
                                                        KeyguardUpdateMonitor keyguardUpdateMonitor17 = KeyguardUpdateMonitor.this;
                                                        int i22 = message.arg1;
                                                        int i23 = KeyguardUpdateMonitor.BIOMETRIC_STATE_STOPPED;
                                                        Assert.isMainThread();
                                                        keyguardUpdateMonitor17.mLogger.logUserStopped(i22, keyguardUpdateMonitor17.mUserManager.isUserUnlocked(i22));
                                                        break;
                                                    case 341:
                                                        KeyguardUpdateMonitor.this.handleUserRemoved(message.arg1);
                                                        break;
                                                    case 342:
                                                        KeyguardUpdateMonitor keyguardUpdateMonitor18 = KeyguardUpdateMonitor.this;
                                                        boolean zBooleanValue = ((Boolean) message.obj).booleanValue();
                                                        int i24 = KeyguardUpdateMonitor.BIOMETRIC_STATE_STOPPED;
                                                        Assert.isMainThread();
                                                        keyguardUpdateMonitor18.setKeyguardGoingAway(zBooleanValue);
                                                        break;
                                                    default:
                                                        switch (i2) {
                                                            case 344:
                                                                KeyguardUpdateMonitor keyguardUpdateMonitor19 = KeyguardUpdateMonitor.this;
                                                                String str3 = (String) message.obj;
                                                                int i25 = KeyguardUpdateMonitor.BIOMETRIC_STATE_STOPPED;
                                                                Assert.isMainThread();
                                                                keyguardUpdateMonitor19.mLogger.logTimeFormatChanged(str3);
                                                                while (i3 < keyguardUpdateMonitor19.mCallbacks.size()) {
                                                                    KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback12 = (KeyguardUpdateMonitorCallback) ((WeakReference) keyguardUpdateMonitor19.mCallbacks.get(i3)).get();
                                                                    if (keyguardUpdateMonitorCallback12 != null) {
                                                                        keyguardUpdateMonitorCallback12.onTimeFormatChanged();
                                                                    }
                                                                    i3++;
                                                                }
                                                                break;
                                                            case 345:
                                                                KeyguardUpdateMonitor keyguardUpdateMonitor20 = KeyguardUpdateMonitor.this;
                                                                int i26 = KeyguardUpdateMonitor.BIOMETRIC_STATE_STOPPED;
                                                                Assert.isMainThread();
                                                                while (i3 < keyguardUpdateMonitor20.mCallbacks.size()) {
                                                                    KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback13 = (KeyguardUpdateMonitorCallback) ((WeakReference) keyguardUpdateMonitor20.mCallbacks.get(i3)).get();
                                                                    if (keyguardUpdateMonitorCallback13 != null) {
                                                                        keyguardUpdateMonitorCallback13.onRequireUnlockForNfc();
                                                                    }
                                                                    i3++;
                                                                }
                                                                break;
                                                            case 346:
                                                                KeyguardUpdateMonitor keyguardUpdateMonitor21 = KeyguardUpdateMonitor.this;
                                                                int i27 = KeyguardUpdateMonitor.BIOMETRIC_STATE_STOPPED;
                                                                Assert.isMainThread();
                                                                while (i3 < keyguardUpdateMonitor21.mCallbacks.size()) {
                                                                    KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback14 = (KeyguardUpdateMonitorCallback) ((WeakReference) keyguardUpdateMonitor21.mCallbacks.get(i3)).get();
                                                                    if (keyguardUpdateMonitorCallback14 != null) {
                                                                        keyguardUpdateMonitorCallback14.onKeyguardDismissAnimationFinished();
                                                                    }
                                                                    i3++;
                                                                }
                                                                break;
                                                            case 347:
                                                                KeyguardUpdateMonitor keyguardUpdateMonitor22 = KeyguardUpdateMonitor.this;
                                                                keyguardUpdateMonitor22.mLogger.logServiceProvidersUpdated((Intent) message.obj);
                                                                keyguardUpdateMonitor22.callbacksRefreshCarrierInfo();
                                                                break;
                                                            case 348:
                                                                KeyguardUpdateMonitor.m5133$$Nest$mnotifyAboutEnrollmentChange(KeyguardUpdateMonitor.this, message.arg1);
                                                                break;
                                                            case 349:
                                                                KeyguardUpdateMonitor keyguardUpdateMonitor23 = KeyguardUpdateMonitor.this;
                                                                int i28 = KeyguardUpdateMonitor.BIOMETRIC_STATE_STOPPED;
                                                                keyguardUpdateMonitor23.callbacksRefreshCarrierInfo();
                                                                break;
                                                            case 350:
                                                                KeyguardUpdateMonitor keyguardUpdateMonitor24 = KeyguardUpdateMonitor.this;
                                                                while (i3 < keyguardUpdateMonitor24.mCallbacks.size()) {
                                                                    KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback15 = (KeyguardUpdateMonitorCallback) ((WeakReference) keyguardUpdateMonitor24.mCallbacks.get(i3)).get();
                                                                    if (keyguardUpdateMonitorCallback15 != null) {
                                                                        keyguardUpdateMonitorCallback15.onUserPresent();
                                                                    }
                                                                    i3++;
                                                                }
                                                                break;
                                                            default:
                                                                super.handleMessage(message);
                                                                break;
                                                        }
                                                }
                                        }
                                }
                        }
                }
            }
        };
        this.mHandler = r7;
        this.mTimeFormatChangeObserver = new AnonymousClass14(this, r7, i);
        this.mOplusKeyguardUpdateMonitor = oplusKeyguardUpdateMonitorEx;
        oplusKeyguardUpdateMonitorEx.initialize(this, r7);
    }

    public static boolean containsFlag(int i, int i2) {
        return (i & i2) != 0;
    }

    public static synchronized int getCurrentUser() {
        return mSelectedUserInteractor.getSelectedUserId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public DeviceEntryFaceAuthInteractor getFaceAuthInteractor() {
        return this.mFaceAuthInteractor;
    }

    private InstanceId getKeyguardSessionId() {
        return ((SessionTracker) this.mSessionTrackerProvider.get()).getSessionId(1);
    }

    private void setForceIsDismissibleKeyguard(boolean z) {
        Assert.isMainThread();
        boolean z2 = this.mKeyguardShowing;
        if (z && z2) {
            this.mLogger.d("Skip setting forceIsDismissibleKeyguard to true. Device was already locked.");
            return;
        }
        if (this.mForceIsDismissible != z) {
            this.mForceIsDismissible = z;
            this.mLogger.logForceIsDismissibleKeyguard(z);
            for (int i = 0; i < this.mCallbacks.size(); i++) {
                KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback = (KeyguardUpdateMonitorCallback) ((WeakReference) this.mCallbacks.get(i)).get();
                if (keyguardUpdateMonitorCallback != null) {
                    keyguardUpdateMonitorCallback.onForceIsDismissibleChanged(forceIsDismissibleIsKeepingDeviceUnlocked());
                }
            }
        }
    }

    public final void callbacksRefreshCarrierInfo() {
        Assert.isMainThread();
        for (int i = 0; i < this.mCallbacks.size(); i++) {
            KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback = (KeyguardUpdateMonitorCallback) ((WeakReference) this.mCallbacks.get(i)).get();
            if (keyguardUpdateMonitorCallback != null) {
                keyguardUpdateMonitorCallback.onRefreshCarrierInfo();
            }
        }
    }

    public final boolean canSkipBouncer(int i) {
        return getUserHasTrust(i) || getUserUnlockedWithBiometric(i) || !this.mLockPatternUtils.isSecure(i) || getEx().getPasswordMatchSucceed();
    }

    public final void cancelFaceAuth() {
        DeviceEntryFaceAuthInteractor deviceEntryFaceAuthInteractor = this.mFaceAuthInteractor;
        if (deviceEntryFaceAuthInteractor != null) {
            deviceEntryFaceAuthInteractor.cancelFaceAuth();
        }
    }

    public final void clearFaceRecognized() {
        if (getFaceAuthInteractor() != null) {
            getFaceAuthInteractor().setFaceAuthenticatedValue(false);
        }
    }

    public final void clearFingerprintRecognized(int i) {
        Assert.isMainThread();
        this.mUserFingerprintAuthenticated.clear();
        ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusBiometricAuthController().setFingerprintAuthenticated(false);
        this.mTrustManager.clearAllBiometricRecognized(BiometricSourceType.FINGERPRINT, i);
        this.mLogger.d("clearFingerprintRecognized");
        for (int i2 = 0; i2 < this.mCallbacks.size(); i2++) {
            KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback = (KeyguardUpdateMonitorCallback) ((WeakReference) this.mCallbacks.get(i2)).get();
            if (keyguardUpdateMonitorCallback != null) {
                keyguardUpdateMonitorCallback.onFingerprintsCleared();
            }
        }
    }

    @Override // com.android.systemui.CoreStartable, com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        StringBuilder sbM = OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m("KeyguardUpdateMonitor state:", "  mDefaultCancelSignalTimeout=", printWriter), this.mDefaultCancelSignalTimeout, printWriter, "  forceIsDismissible="), this.mForceIsDismissible, printWriter, "  forceIsDismissibleIsKeepingDeviceUnlocked=");
        sbM.append(forceIsDismissibleIsKeepingDeviceUnlocked());
        printWriter.println(sbM.toString());
        printWriter.println("  getUserHasTrust()=" + getUserHasTrust(mSelectedUserInteractor.getSelectedUserId()));
        printWriter.println("  getUserUnlockedWithBiometric()=" + getUserUnlockedWithBiometric(mSelectedUserInteractor.getSelectedUserId()));
        printWriter.println("  SIM States:");
        Iterator it = this.mSimDatasBySlotId.values().iterator();
        while (it.hasNext()) {
            printWriter.println("    ".concat(((SimData) it.next()).toString()));
        }
        printWriter.println("  Current active data subId=" + this.mActiveMobileDataSubscription);
        if (isFingerprintSupported()) {
            int selectedUserId = mSelectedUserInteractor.getSelectedUserId();
            int strongAuthForUser = this.mStrongAuthTracker.getStrongAuthForUser(selectedUserId);
            BiometricAuthenticated biometricAuthenticated = this.mUserFingerprintAuthenticated.get(selectedUserId);
            printWriter.println("  Fingerprint state (user=" + selectedUserId + ")");
            StringBuilder sb = new StringBuilder("    isFingerprintClass3=");
            sb.append(isFingerprintClass3());
            printWriter.println(sb.toString());
            StringBuilder sbM2 = OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(new StringBuilder("    areAllFpAuthenticatorsRegistered="), this.mAuthController.mAllFingerprintAuthenticatorsRegistered, printWriter, "    allowed="), biometricAuthenticated != null && isUnlockingWithBiometricAllowed(), printWriter, "    auth'd="), biometricAuthenticated != null && biometricAuthenticated.mAuthenticated, printWriter, "    authSinceBoot=");
            sbM2.append(getStrongAuthTracker().hasUserAuthenticatedSinceBoot());
            printWriter.println(sbM2.toString());
            printWriter.println("    disabled(DPM)=" + isFingerprintDisabled(selectedUserId));
            printWriter.println("    possible=" + isUnlockWithFingerprintPossible(selectedUserId));
            printWriter.println("    listening: actual=" + this.mFingerprintRunningState + " expected=" + (shouldListenForFingerprint(isUdfpsEnrolled()) ? 1 : 0));
            StringBuilder sb2 = new StringBuilder("    strongAuthFlags=");
            sb2.append(Integer.toHexString(strongAuthForUser));
            printWriter.println(sb2.toString());
            printWriter.println("    trustManaged=" + getUserTrustIsManaged(selectedUserId));
            StringBuilder sbM3 = OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(new StringBuilder("    mFingerprintLockedOut="), this.mFingerprintLockedOut, printWriter, "    mFingerprintLockedOutPermanent="), this.mFingerprintLockedOutPermanent, printWriter, "    enabledByUser=");
            sbM3.append(this.mBiometricEnabledForUser.get(selectedUserId));
            printWriter.println(sbM3.toString());
            StringBuilder sbM4 = OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(new StringBuilder("    mKeyguardOccluded="), this.mKeyguardOccluded, printWriter, "    mIsDreaming="), this.mIsDreaming, printWriter, "    mFingerprintListenOnOccludingActivitiesFromPackage=");
            sbM4.append(this.mAllowFingerprintOnOccludingActivitiesFromPackage);
            printWriter.println(sbM4.toString());
            if (this.mAuthController.isUdfpsSupported()) {
                printWriter.println("        udfpsEnrolled=" + isUdfpsEnrolled());
                printWriter.println("        shouldListenForUdfps=" + shouldListenForFingerprint(true));
                OplusLockIconView$$ExternalSyntheticOutline0.m(new StringBuilder("        isPrimaryBouncerShowingOrWillBeShowing="), this.mPrimaryBouncerIsOrWillBeShowing, printWriter);
                printWriter.println("        mStatusBarState=".concat(StatusBarState.toString(this.mStatusBarState)));
                OplusLockIconView$$ExternalSyntheticOutline0.m(new StringBuilder("        isAlternateBouncerShowing="), this.mAlternateBouncerShowing, printWriter);
            } else if (this.mAuthController.isSfpsSupported()) {
                StringBuilder sb3 = new StringBuilder("        sfpsEnrolled=");
                AuthController authController = this.mAuthController;
                StringBuilder sbM5 = OplusLockIconView$$ExternalSyntheticOutline0.m(sb3, authController.mSidefpsProps == null ? false : authController.mSfpsEnrolledForUser.get(mSelectedUserInteractor.getSelectedUserId()), printWriter, "        shouldListenForSfps=");
                sbM5.append(shouldListenForFingerprint(false));
                printWriter.println(sbM5.toString());
            }
            new DumpsysTableLogger("KeyguardFingerprintListen", KeyguardFingerprintListenModel.TABLE_HEADERS, this.mFingerprintListenBuffer.toList()).printTableData(printWriter);
        } else if (this.mFpm != null && this.mFingerprintSensorProperties.isEmpty()) {
            printWriter.println("  Fingerprint state (user=" + mSelectedUserInteractor.getSelectedUserId() + ")");
            StringBuilder sb4 = new StringBuilder("    mFingerprintSensorProperties.isEmpty=");
            sb4.append(this.mFingerprintSensorProperties.isEmpty());
            printWriter.println(sb4.toString());
            printWriter.println("    mFpm.isHardwareDetected=" + this.mFpm.isHardwareDetected());
            new DumpsysTableLogger("KeyguardFingerprintListen", KeyguardFingerprintListenModel.TABLE_HEADERS, this.mFingerprintListenBuffer.toList()).printTableData(printWriter);
        }
        int selectedUserId2 = mSelectedUserInteractor.getSelectedUserId();
        int strongAuthForUser2 = this.mStrongAuthTracker.getStrongAuthForUser(selectedUserId2);
        printWriter.println("    authSinceBoot=" + getStrongAuthTracker().hasUserAuthenticatedSinceBoot());
        printWriter.println("    strongAuthFlags=" + Integer.toHexString(strongAuthForUser2));
        printWriter.println("ActiveUnlockRunning=" + this.mTrustManager.isActiveUnlockRunning(mSelectedUserInteractor.getSelectedUserId()));
        printWriter.println("userUnlockedCache[userid=" + selectedUserId2 + "]=" + this.mUserManager.isUserUnlocked(selectedUserId2));
        printWriter.println("actualUserUnlocked[userid=" + selectedUserId2 + "]=" + this.mUserManager.isUserUnlocked(selectedUserId2));
        new DumpsysTableLogger("KeyguardActiveUnlockTriggers", KeyguardActiveUnlockModel.TABLE_HEADERS, this.mActiveUnlockTriggerBuffer.toList()).printTableData(printWriter);
        printWriter.println("  Legacy user switch info");
        printWriter.println("    " + this.mUserSwitchLogStrList);
    }

    @VisibleForTesting
    public void filterGroupedOpportunisticSubscriptions(List<SubscriptionInfo> list) {
        if (list.size() < 2) {
            return;
        }
        boolean z = CarrierConfigManager.getDefaultConfig().getBoolean("always_show_primary_signal_bar_in_opportunistic_network_boolean");
        int i = 0;
        for (List list2 : ((Map) list.stream().filter(new KeyguardUpdateMonitor$$ExternalSyntheticLambda6(0)).collect(Collectors.groupingBy(new KeyguardUpdateMonitor$$ExternalSyntheticLambda7()))).values()) {
            if (list2.size() >= 2 && !list2.stream().noneMatch(new KeyguardUpdateMonitor$$ExternalSyntheticLambda6(3))) {
                ParcelUuid groupUuid = ((SubscriptionInfo) list2.getFirst()).getGroupUuid();
                if (z) {
                    KeyguardUpdateMonitor$$ExternalSyntheticLambda9 keyguardUpdateMonitor$$ExternalSyntheticLambda9 = new KeyguardUpdateMonitor$$ExternalSyntheticLambda9(i);
                    keyguardUpdateMonitor$$ExternalSyntheticLambda9.f$0 = groupUuid;
                    VarHandle.storeStoreFence();
                    list.removeIf(keyguardUpdateMonitor$$ExternalSyntheticLambda9);
                } else {
                    int i2 = this.mActiveMobileDataSubscription;
                    Stream stream = list2.stream();
                    KeyguardUpdateMonitor$$ExternalSyntheticLambda15 keyguardUpdateMonitor$$ExternalSyntheticLambda15 = new KeyguardUpdateMonitor$$ExternalSyntheticLambda15();
                    keyguardUpdateMonitor$$ExternalSyntheticLambda15.f$0 = i2;
                    VarHandle.storeStoreFence();
                    if (stream.anyMatch(keyguardUpdateMonitor$$ExternalSyntheticLambda15)) {
                        KeyguardUpdateMonitor$$ExternalSyntheticLambda16 keyguardUpdateMonitor$$ExternalSyntheticLambda16 = new KeyguardUpdateMonitor$$ExternalSyntheticLambda16(i);
                        keyguardUpdateMonitor$$ExternalSyntheticLambda16.f$0 = groupUuid;
                        keyguardUpdateMonitor$$ExternalSyntheticLambda16.f$1 = i2;
                        VarHandle.storeStoreFence();
                        list.removeIf(keyguardUpdateMonitor$$ExternalSyntheticLambda16);
                    } else {
                        int i3 = 1;
                        if (list2.stream().anyMatch(new KeyguardUpdateMonitor$$ExternalSyntheticLambda6(2))) {
                            KeyguardUpdateMonitor$$ExternalSyntheticLambda9 keyguardUpdateMonitor$$ExternalSyntheticLambda92 = new KeyguardUpdateMonitor$$ExternalSyntheticLambda9(i3);
                            keyguardUpdateMonitor$$ExternalSyntheticLambda92.f$0 = groupUuid;
                            VarHandle.storeStoreFence();
                            list.removeIf(keyguardUpdateMonitor$$ExternalSyntheticLambda92);
                        } else {
                            int subscriptionId = ((SubscriptionInfo) list2.getFirst()).getSubscriptionId();
                            KeyguardUpdateMonitor$$ExternalSyntheticLambda16 keyguardUpdateMonitor$$ExternalSyntheticLambda162 = new KeyguardUpdateMonitor$$ExternalSyntheticLambda16(i3);
                            keyguardUpdateMonitor$$ExternalSyntheticLambda162.f$0 = groupUuid;
                            keyguardUpdateMonitor$$ExternalSyntheticLambda162.f$1 = subscriptionId;
                            VarHandle.storeStoreFence();
                            list.removeIf(keyguardUpdateMonitor$$ExternalSyntheticLambda162);
                        }
                    }
                }
            }
        }
    }

    public final boolean forceIsDismissibleIsKeepingDeviceUnlocked() {
        return this.mForceIsDismissible && isUnlockingWithBiometricAllowed();
    }

    public int getBiometricLockoutDelay() {
        return 600;
    }

    public OplusKeyguardUpdateMonitorEx getEx() {
        return this.mOplusKeyguardUpdateMonitor;
    }

    public List<SubscriptionInfo> getFilteredSubscriptionInfo() {
        ArrayList arrayList = new ArrayList(getSubscriptionInfo(false));
        filterGroupedOpportunisticSubscriptions(arrayList);
        return arrayList;
    }

    public FingerprintManager getFingerprintManager() {
        return this.mFpm;
    }

    @VisibleForTesting
    public Handler getHandler() {
        return this.mHandler;
    }

    @Deprecated
    public boolean getIsFaceAuthenticated() {
        return getFaceAuthInteractor() != null && ((Boolean) getFaceAuthInteractor().isAuthenticated().getValue()).booleanValue();
    }

    public boolean getIsSecureLockDeviceEnabled() {
        return this.mIsSecureLockDeviceEnabled;
    }

    public final int getNextSubIdForState(int i) {
        int i2;
        synchronized (this.mSimDataLockObject) {
            try {
                i2 = -1;
                int i3 = Integer.MAX_VALUE;
                for (Map.Entry entry : this.mSimDatasBySlotId.entrySet()) {
                    int i4 = ((SimData) entry.getValue()).subId;
                    int iIntValue = ((Integer) entry.getKey()).intValue();
                    if (i == this.mOplusKeyguardUpdateMonitor.getSimStateForSlotId(iIntValue) && i3 > iIntValue) {
                        i3 = iIntValue;
                        i2 = i4;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return i2;
    }

    public boolean getOplusPasswordVerifying() {
        return this.mOplusKeyguardUpdateMonitor.getPasswordVerifying();
    }

    public Long getOplusPasswordVerifyingStartTime() {
        return Long.valueOf(this.mOplusKeyguardUpdateMonitor.getPasswordVerifyingStartTime());
    }

    public boolean getScreenPinningActive() {
        return this.mScreenPinningActive;
    }

    public Provider getSecureLockDeviceInteractor() {
        return this.mSecureLockDeviceInteractor;
    }

    public boolean getSecureLockDeviceListeningForBiometrics() {
        return this.mSecureLockDeviceListeningForBiometrics;
    }

    public final int getSimStateForSlotId(int i) {
        synchronized (this.mSimDataLockObject) {
            try {
                if (!this.mSimDatasBySlotId.containsKey(Integer.valueOf(i))) {
                    return 0;
                }
                return ((SimData) this.mSimDatasBySlotId.get(Integer.valueOf(i))).simState;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public StrongAuthTracker getStrongAuthTracker() {
        return this.mStrongAuthTracker;
    }

    @VisibleForTesting
    public List<SubscriptionInfo> getSubscriptionInfo(boolean z) {
        if (this.mSubscriptionInfo == null || z) {
            this.mSubscriptionInfo = this.mSubscriptionManager.getCompleteActiveSubscriptionInfoList().stream().filter(new KeyguardUpdateMonitor$$ExternalSyntheticLambda6(1)).toList();
        }
        return new ArrayList(this.mSubscriptionInfo);
    }

    public final SubscriptionInfo getSubscriptionInfoForSubId(int i) {
        List<SubscriptionInfo> subscriptionInfo = getSubscriptionInfo(false);
        for (int i2 = 0; i2 < subscriptionInfo.size(); i2++) {
            SubscriptionInfo subscriptionInfo2 = subscriptionInfo.get(i2);
            if (i == subscriptionInfo2.getSubscriptionId()) {
                return subscriptionInfo2;
            }
        }
        return null;
    }

    public final boolean getUserCanSkipBouncer(int i) {
        return getUserHasTrust(i) || getUserUnlockedWithBiometric(i) || forceIsDismissibleIsKeepingDeviceUnlocked() || getEx().getPasswordMatchSucceed();
    }

    public final boolean getUserHasTrust(int i) {
        return !isSimPinSecure() && this.mUserHasTrust.get(i) && isUnlockingWithBiometricAllowed();
    }

    public int getUserId() {
        return mSelectedUserInteractor.getSelectedUserId();
    }

    public final boolean getUserTrustIsManaged(int i) {
        return this.mUserTrustIsManaged.get(i) && !isSimPinSecure();
    }

    public final boolean getUserUnlockedWithBiometric(int i) {
        BiometricAuthenticated biometricAuthenticated = this.mUserFingerprintAuthenticated.get(i);
        return (biometricAuthenticated != null && biometricAuthenticated.mAuthenticated && isUnlockingWithBiometricAllowed()) || (isCurrentUserUnlockedWithFace() && isUnlockingWithBiometricAllowed(BiometricSourceType.FACE));
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean getUserUnlockedWithBiometricAndIsBypassing(int r5) {
        /*
            r4 = this;
            android.util.SparseArray<com.android.keyguard.KeyguardUpdateMonitor$BiometricAuthenticated> r0 = r4.mUserFingerprintAuthenticated
            java.lang.Object r5 = r0.get(r5)
            com.android.keyguard.KeyguardUpdateMonitor$BiometricAuthenticated r5 = (com.android.keyguard.KeyguardUpdateMonitor.BiometricAuthenticated) r5
            r0 = 0
            r1 = 1
            if (r5 == 0) goto L18
            boolean r5 = r5.mAuthenticated
            if (r5 == 0) goto L18
            boolean r5 = r4.isUnlockingWithBiometricAllowed()
            if (r5 == 0) goto L18
            r5 = r1
            goto L19
        L18:
            r5 = r0
        L19:
            com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthInteractor r2 = r4.mFaceAuthInteractor
            if (r2 == 0) goto L3a
            kotlinx.coroutines.flow.StateFlow r2 = r2.isAuthenticated()
            java.lang.Object r2 = r2.getValue()
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto L3a
            com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthInteractor r2 = r4.mFaceAuthInteractor
            r2.isFaceAuthStrong()
            boolean r2 = r4.isUnlockingWithBiometricAllowed()
            if (r2 == 0) goto L3a
            r2 = r1
            goto L3b
        L3a:
            r2 = r0
        L3b:
            com.android.keyguard.OplusKeyguardUpdateMonitorEx r3 = r4.mOplusKeyguardUpdateMonitor
            r3.getClass()
            boolean r3 = r3 instanceof com.oplus.keyguard.OplusKeyguardUpdateMonitorExImpl
            if (r3 == 0) goto L4b
            com.android.keyguard.OplusKeyguardUpdateMonitorEx r4 = r4.mOplusKeyguardUpdateMonitor
            boolean r4 = r4.getUserUnlockedWithBiometricAndIsBypassing(r5, r2)
            return r4
        L4b:
            if (r5 != 0) goto L5d
            boolean r5 = r4.isCurrentUserUnlockedWithFace()
            if (r5 == 0) goto L5c
            com.android.systemui.statusbar.phone.KeyguardBypassController r4 = r4.mKeyguardBypassController
            boolean r4 = r4.canBypass()
            if (r4 == 0) goto L5c
            goto L5d
        L5c:
            return r0
        L5d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.keyguard.KeyguardUpdateMonitor.getUserUnlockedWithBiometricAndIsBypassing(int):boolean");
    }

    public final void handleBatteryUpdate(BatteryStatus batteryStatus) {
        Assert.isMainThread();
        BatteryStatus batteryStatus2 = this.mBatteryStatus;
        boolean z = true;
        if (batteryStatus2 != null) {
            boolean zIsPluggedIn = batteryStatus.isPluggedIn();
            boolean zIsPluggedIn2 = batteryStatus2.isPluggedIn();
            boolean z2 = zIsPluggedIn2 && zIsPluggedIn && batteryStatus2.status != batteryStatus.status;
            if (zIsPluggedIn2 == zIsPluggedIn && !z2 && batteryStatus2.level == batteryStatus.level && ((!zIsPluggedIn || batteryStatus.maxChargingWattage == batteryStatus2.maxChargingWattage) && batteryStatus2.present == batteryStatus.present && batteryStatus2.incompatibleCharger.equals(batteryStatus.incompatibleCharger) && batteryStatus.chargingStatus == batteryStatus2.chargingStatus)) {
                z = false;
            }
        }
        this.mBatteryStatus = batteryStatus;
        if (z) {
            this.mLogger.logHandleBatteryUpdate(batteryStatus);
            for (int i = 0; i < this.mCallbacks.size(); i++) {
                KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback = (KeyguardUpdateMonitorCallback) ((WeakReference) this.mCallbacks.get(i)).get();
                if (keyguardUpdateMonitorCallback != null) {
                    keyguardUpdateMonitorCallback.onRefreshBatteryInfo(batteryStatus);
                }
            }
        }
    }

    public final void handleFaceAuthFailed() {
        Assert.isMainThread();
        requestActiveUnlock(ActiveUnlockConfig.ActiveUnlockRequestOrigin.BIOMETRIC_FAIL, "faceFailure-".concat(this.mKeyguardBypassController.canBypass() ? "bypass" : this.mAlternateBouncerShowing ? "alternateBouncer" : this.mPrimaryBouncerFullyShown ? "bouncer" : "udfpsFpDown"));
        this.mLogger.d("onFaceAuthFailed");
        for (int i = 0; i < this.mCallbacks.size(); i++) {
            KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback = (KeyguardUpdateMonitorCallback) ((WeakReference) this.mCallbacks.get(i)).get();
            if (keyguardUpdateMonitorCallback != null) {
                keyguardUpdateMonitorCallback.onBiometricAuthFailed(BiometricSourceType.FACE);
            }
        }
        handleFaceHelp(-2, this.mContext.getString(com.android.systemui.R.string.kg_face_not_recognized));
    }

    public final void handleFaceAuthenticated(int i, boolean z) {
        Trace.beginSection("KeyGuardUpdateMonitor#handlerFaceAuthenticated");
        if (this.mOplusKeyguardUpdateMonitor.isFaceGoingToSleep()) {
            this.mLogger.d("Aborted successful auth because device is going to sleep.");
            KgdLogUtil.i("KeyguardUpdateMonitor", "Aborted successful auth because device is going to sleep.");
            handleFaceAuthFailed();
            clearFaceRecognized();
            return;
        }
        int selectedUserId = mSelectedUserInteractor.getSelectedUserId();
        if (selectedUserId != i) {
            this.mLogger.logFaceAuthForWrongUser(i);
        } else {
            if (this.mOplusKeyguardUpdateMonitor.shouldStopKeyguardDone(this.mContext)) {
                OplusLockIconView$$ExternalSyntheticOutline0.m(selectedUserId, "Face authentication stop by user switch for userId: ", "KeyguardUpdateMonitor");
                return;
            }
            this.mLogger.logFaceAuthSuccess(selectedUserId);
            onFaceAuthenticated(selectedUserId, z);
            Trace.endSection();
        }
    }

    public final void handleFaceError(int i, String str) {
        Assert.isMainThread();
        Log.i("KeyguardUpdateMonitor", "handleFaceError msgId: " + i + ", originalErrMsg: " + str);
        this.mLogger.logFaceAuthError(i, str);
        if (this.mOplusKeyguardUpdateMonitor.handleFaceError(i)) {
            return;
        }
        boolean zIsSensorPrivacyEnabled = this.mSensorPrivacyManager.isSensorPrivacyEnabled(1, 2);
        boolean z = i == 1;
        if (i == 9 && getFaceAuthInteractor() != null && getFaceAuthInteractor().isFaceAuthStrong()) {
            updateFingerprintListeningState(1);
        }
        if (z && zIsSensorPrivacyEnabled) {
            str = this.mContext.getString(com.android.systemui.R.string.kg_face_sensor_privacy_enabled);
        }
        for (int i2 = 0; i2 < this.mCallbacks.size(); i2++) {
            KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback = (KeyguardUpdateMonitorCallback) ((WeakReference) this.mCallbacks.get(i2)).get();
            if (keyguardUpdateMonitorCallback != null) {
                keyguardUpdateMonitorCallback.onBiometricError(i, str, BiometricSourceType.FACE);
            }
        }
        if (this.mActiveUnlockConfig.shouldRequestActiveUnlockOnFaceError(i)) {
            requestActiveUnlock(ActiveUnlockConfig.ActiveUnlockRequestOrigin.BIOMETRIC_FAIL, "faceError-" + i);
        }
    }

    public final void handleFaceHelp(int i, String str) {
        Assert.isMainThread();
        Log.i("KeyguardUpdateMonitor", "handleFaceHelp msgId: " + i + ", helpString: " + str);
        for (int i2 = 0; i2 < this.mCallbacks.size(); i2++) {
            KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback = (KeyguardUpdateMonitorCallback) ((WeakReference) this.mCallbacks.get(i2)).get();
            if (keyguardUpdateMonitorCallback != null) {
                keyguardUpdateMonitorCallback.onBiometricHelp(i, str, BiometricSourceType.FACE);
            }
        }
    }

    public final void handleFingerprintAuthenticated(int i, boolean z) {
        Trace.beginSection("KeyGuardUpdateMonitor#handlerFingerPrintAuthenticated");
        if (hasCallbacks(this.mFpCancelNotReceived)) {
            this.mLogger.d("handleFingerprintAuthenticated() triggered while waiting for cancellation, removing watchdog");
            removeCallbacks(this.mFpCancelNotReceived);
        }
        try {
            int selectedUserId = mSelectedUserInteractor.getSelectedUserId();
            if (selectedUserId != i && !this.mOplusKeyguardUpdateMonitor.onUserSwitchingByFp()) {
                this.mLogger.logFingerprintAuthForWrongUser(i);
            } else {
                if (isFingerprintDisabled(selectedUserId)) {
                    this.mLogger.logFingerprintDisabledForUser(selectedUserId);
                    return;
                }
                onFingerprintAuthenticated(selectedUserId, z);
                setFingerprintRunningState(0);
                Trace.endSection();
            }
        } finally {
            setFingerprintRunningState(0);
        }
    }

    public final void handleFingerprintError(int i, String str) {
        boolean z;
        Assert.isMainThread();
        if (hasCallbacks(this.mFpCancelNotReceived)) {
            removeCallbacks(this.mFpCancelNotReceived);
        }
        boolean zIsHandleFingerprintSideFpError = ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusBiometricAuthController().isHandleFingerprintSideFpError(i);
        if (!zIsHandleFingerprintSideFpError) {
            this.mFingerprintCancelSignal = null;
        }
        int i2 = 3;
        if (zIsHandleFingerprintSideFpError) {
            OplusLockIconView$$ExternalSyntheticOutline0.m5137m("isHandleFingerprintSideFpError = ", "KeyguardUpdateMonitor", zIsHandleFingerprintSideFpError);
            ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusBiometricAuthController().handleFingerprintSideFpError();
        } else if (i == 5 && this.mFingerprintRunningState == 3) {
            setFingerprintRunningState(0);
            updateFingerprintListeningState(2);
        } else {
            setFingerprintRunningState(0);
        }
        if (i == 1) {
            this.mLogger.logRetryAfterFpErrorWithDelay(i, str, 500);
            postDelayed(this.mRetryFingerprintAuthenticationAfterHwUnavailable, 500L);
        }
        if (i == 19) {
            this.mLogger.logRetryAfterFpErrorWithDelay(i, str, 50);
            AnonymousClass13 anonymousClass13 = this.mHandler;
            KeyguardUpdateMonitor$$ExternalSyntheticLambda5 keyguardUpdateMonitor$$ExternalSyntheticLambda5 = new KeyguardUpdateMonitor$$ExternalSyntheticLambda5(i2);
            keyguardUpdateMonitor$$ExternalSyntheticLambda5.f$0 = this;
            VarHandle.storeStoreFence();
            anonymousClass13.postDelayed(keyguardUpdateMonitor$$ExternalSyntheticLambda5, 50L);
        }
        if (i == 9) {
            z = !this.mFingerprintLockedOutPermanent;
            this.mFingerprintLockedOutPermanent = true;
            this.mOplusKeyguardUpdateMonitor.setLockedOutStateChanging(true);
            this.mLogger.d("Fingerprint permanently locked out - requiring stronger auth");
            this.mLockPatternUtils.requireStrongAuth(8, mSelectedUserInteractor.getSelectedUserId());
        } else {
            z = false;
        }
        if (i == 7 || i == 9) {
            z |= !this.mFingerprintLockedOut;
            this.mFingerprintLockedOut = true;
            this.mOplusKeyguardUpdateMonitor.setLockedOutStateChanging(true);
            this.mLogger.d("Fingerprint temporarily locked out - requiring stronger auth");
            if (isUdfpsEnrolled()) {
                updateFingerprintListeningState(2);
            }
        }
        this.mLogger.logFingerprintError(i, str);
        for (int i3 = 0; i3 < this.mCallbacks.size(); i3++) {
            KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback = (KeyguardUpdateMonitorCallback) ((WeakReference) this.mCallbacks.get(i3)).get();
            if (keyguardUpdateMonitorCallback != null) {
                keyguardUpdateMonitorCallback.onBiometricError(i, str, BiometricSourceType.FINGERPRINT);
            }
        }
        if (z) {
            notifyLockedOutStateChanged(BiometricSourceType.FINGERPRINT);
        }
        this.mOplusKeyguardUpdateMonitor.setLockedOutStateChanging(false);
    }

    public final void handleFingerprintHelp(int i, String str) {
        Assert.isMainThread();
        for (int i2 = 0; i2 < this.mCallbacks.size(); i2++) {
            KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback = (KeyguardUpdateMonitorCallback) ((WeakReference) this.mCallbacks.get(i2)).get();
            if (keyguardUpdateMonitorCallback != null) {
                keyguardUpdateMonitorCallback.onBiometricHelp(i, str, BiometricSourceType.FINGERPRINT);
            }
        }
    }

    public final void handleFingerprintLockoutReset(int i) {
        this.mLogger.logFingerprintLockoutReset(i);
        boolean z = this.mFingerprintLockedOut;
        boolean z2 = this.mFingerprintLockedOutPermanent;
        int i2 = 2;
        boolean z3 = true;
        boolean z4 = i == 1 || i == 2;
        this.mFingerprintLockedOut = z4;
        boolean z5 = i == 2;
        this.mFingerprintLockedOutPermanent = z5;
        if (z4 == z && z5 == z2) {
            z3 = false;
        }
        this.mOplusKeyguardUpdateMonitor.setLockedOutStateChanging(z3);
        KgdLogUtil.i("KeyguardUpdateMonitor", "handleFingerprintLockoutReset" + i);
        OlockStateUtil.INSTANCE.setNeedResetLockOut(false);
        if (isUdfpsEnrolled()) {
            if (z && !this.mFingerprintLockedOut && this.mFingerprintDetectRunning) {
                KgdLogUtil.i("KeyguardUpdateMonitor", "handleFingerprintLockoutReset: Stop fingerprint with detect running");
                stopListeningForFingerprint();
            }
            AnonymousClass13 anonymousClass13 = this.mHandler;
            KeyguardUpdateMonitor$$ExternalSyntheticLambda5 keyguardUpdateMonitor$$ExternalSyntheticLambda5 = new KeyguardUpdateMonitor$$ExternalSyntheticLambda5(i2);
            keyguardUpdateMonitor$$ExternalSyntheticLambda5.f$0 = this;
            VarHandle.storeStoreFence();
            anonymousClass13.postDelayed(keyguardUpdateMonitor$$ExternalSyntheticLambda5, getBiometricLockoutDelay());
        } else {
            if (z && !this.mFingerprintLockedOut) {
                this.mLogger.d("temporaryLockoutReset - stopListeningForFingerprint() to stop detectFingerprint");
                stopListeningForFingerprint();
            }
            updateFingerprintListeningState(2);
        }
        if (z3) {
            notifyLockedOutStateChanged(BiometricSourceType.FINGERPRINT);
            this.mOplusKeyguardUpdateMonitor.setLockedOutStateChanging(false);
        }
    }

    @VisibleForTesting
    public void handleKeyguardReset() {
        this.mLogger.d("handleKeyguardReset");
        updateFingerprintListeningState(2);
        this.mNeedsSlowUnlockTransition = resolveNeedsSlowUnlockTransition();
    }

    public final void handleReportEmergencyCallAction() {
        Assert.isMainThread();
        for (int i = 0; i < this.mCallbacks.size(); i++) {
            KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback = (KeyguardUpdateMonitorCallback) ((WeakReference) this.mCallbacks.get(i)).get();
            if (keyguardUpdateMonitorCallback != null) {
                keyguardUpdateMonitorCallback.onEmergencyCallAction();
            }
        }
    }

    public final void handleResolutionChanged() {
        for (int i = 0; i < this.mCallbacks.size(); i++) {
            KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback = (KeyguardUpdateMonitorCallback) ((WeakReference) this.mCallbacks.get(i)).get();
            if (keyguardUpdateMonitorCallback != null) {
                keyguardUpdateMonitorCallback.onResolutionChanged();
            }
        }
    }

    @VisibleForTesting
    public void handleServiceStateChange(int i, ServiceState serviceState) {
        this.mSimLogger.logServiceStateChange(i, serviceState);
        if (!SubscriptionManager.isValidSubscriptionId(i)) {
            this.mSimLogger.w("invalid subId in handleServiceStateChange()");
            callbacksRefreshCarrierInfo();
        } else {
            updateTelephonyCapable(true);
            this.mServiceStates.put(Integer.valueOf(i), serviceState);
            callbacksRefreshCarrierInfo();
        }
    }

    @VisibleForTesting
    public void handleSimStateChange(int i, int i2, int i3) {
        int i4;
        boolean z;
        Assert.isMainThread();
        this.mSimLogger.logSimState(i, i2, TelephonyManager.simStateToString(i3));
        boolean zContains = ABSENT_SIM_STATE_LIST.contains(Integer.valueOf(i3));
        if (!SubscriptionManager.isValidSubscriptionId(i)) {
            this.mSimLogger.w("invalid subId in handleSimStateChange()");
            if (i3 == 1 || i3 == 8) {
                updateTelephonyCapable(true);
            }
        }
        if (this.mOplusKeyguardUpdateMonitor.isRequiredSimPinAlreadyUnlocked(i3, i2)) {
            return;
        }
        synchronized (this.mSimDataLockObject) {
            try {
                SimData simData = (SimData) this.mSimDatasBySlotId.get(Integer.valueOf(i2));
                if (simData == null) {
                    this.mSimDatasBySlotId.put(Integer.valueOf(i2), new SimData(i3, i2, i));
                    z = true;
                } else {
                    z = (simData.simState == i3 && simData.subId == i && simData.slotId == i2) ? false : true;
                    simData.simState = i3;
                    simData.subId = i;
                    simData.slotId = i2;
                }
                this.mOplusKeyguardUpdateMonitor.handleSimStateChanged(i, i2, i3);
                this.mOplusKeyguardUpdateMonitor.setFinishedSimStateChanged(false);
                Log.i("KeyguardUpdateMonitor", "handleSimStateChange, subId:" + i + ",slotId:" + i2 + ",state:" + i3);
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z || zContains) {
            for (i4 = 0; i4 < this.mCallbacks.size(); i4++) {
                KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback = (KeyguardUpdateMonitorCallback) ((WeakReference) this.mCallbacks.get(i4)).get();
                if (keyguardUpdateMonitorCallback != null) {
                    keyguardUpdateMonitorCallback.onSimStateChanged(i, i2, i3);
                }
            }
        }
        this.mOplusKeyguardUpdateMonitor.setFinishedSimStateChanged(true);
    }

    public final void handleStartedGoingToSleep(int i) {
        Assert.isMainThread();
        setForceIsDismissibleKeyguard(false);
        getEx().setPasswordMatchSucceed(false);
        if (i != 4) {
            clearFingerprintRecognized();
            clearFaceRecognized();
        }
        for (int i2 = 0; i2 < this.mCallbacks.size(); i2++) {
            KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback = (KeyguardUpdateMonitorCallback) ((WeakReference) this.mCallbacks.get(i2)).get();
            if (keyguardUpdateMonitorCallback != null) {
                keyguardUpdateMonitorCallback.onStartedGoingToSleep(i);
            }
        }
        this.mGoingToSleep = true;
        this.mIsBouncerRetractShown = false;
        this.mAssistantVisible = false;
        boolean z = this.mFingerprintLockedOut;
        boolean zIsFingerprintLockedOut = isFingerprintLockedOut();
        this.mFingerprintLockedOut = zIsFingerprintLockedOut;
        if (zIsFingerprintLockedOut != z) {
            this.mOplusKeyguardUpdateMonitor.setLockedOutStateChanging(true);
            if (z && !this.mFingerprintLockedOut && this.mFingerprintDetectRunning) {
                KgdLogUtil.i("KeyguardUpdateMonitor", "handleStartedGoingToSleep: Stop fingerprint with detect running");
                stopListeningForFingerprint();
            }
        }
        this.mLogger.d("Started going to sleep, mGoingToSleep=true, mAssistantVisible=false");
        updateFingerprintListeningState(2);
    }

    @VisibleForTesting
    public void handleUserRemoved(int i) {
        Assert.isMainThread();
        this.mLogger.logUserRemoved(i);
        this.mUserTrustIsUsuallyManaged.delete(i);
    }

    @VisibleForTesting
    public void handleUserSwitchComplete(int i) {
        this.mLogger.logUserSwitchComplete(i, "from UserTracker");
        Assert.isMainThread();
        for (int i2 = 0; i2 < this.mCallbacks.size(); i2++) {
            KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback = (KeyguardUpdateMonitorCallback) ((WeakReference) this.mCallbacks.get(i2)).get();
            if (keyguardUpdateMonitorCallback != null) {
                keyguardUpdateMonitorCallback.onUserSwitchComplete(i);
            }
        }
        if (isFingerprintSupported()) {
            stopListeningForFingerprint();
            handleFingerprintLockoutReset(this.mFpm.getLockoutModeForUser(((FingerprintSensorPropertiesInternal) this.mFingerprintSensorProperties.get(0)).sensorId, i));
        }
        this.mInteractionJankMonitor.end(37);
        this.mLatencyTracker.onActionEnd(12);
    }

    @VisibleForTesting
    public void handleUserSwitching(int i, Runnable runnable) {
        this.mLogger.logUserSwitching(i, "from UserTracker");
        Assert.isMainThread();
        setForceIsDismissibleKeyguard(false);
        getEx().setPasswordMatchSucceed(false);
        clearFingerprintRecognized();
        this.mOplusKeyguardUpdateMonitor.updateGlobalThemeFeature();
        boolean zIsTrustUsuallyManaged = this.mTrustManager.isTrustUsuallyManaged(i);
        this.mLogger.logTrustUsuallyManagedUpdated(i, this.mUserTrustIsUsuallyManaged.get(i), zIsTrustUsuallyManaged, "userSwitching");
        this.mUserTrustIsUsuallyManaged.put(i, zIsTrustUsuallyManaged);
        for (int i2 = 0; i2 < this.mCallbacks.size(); i2++) {
            KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback = (KeyguardUpdateMonitorCallback) ((WeakReference) this.mCallbacks.get(i2)).get();
            if (keyguardUpdateMonitorCallback != null) {
                keyguardUpdateMonitorCallback.onUserSwitching(i);
            }
        }
        runnable.run();
    }

    public final void handleUserUnlocked(int i) {
        Assert.isMainThread();
        this.mLogger.logUserUnlocked(i);
        this.mNeedsSlowUnlockTransition = resolveNeedsSlowUnlockTransition();
        for (int i2 = 0; i2 < this.mCallbacks.size(); i2++) {
            KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback = (KeyguardUpdateMonitorCallback) ((WeakReference) this.mCallbacks.get(i2)).get();
            if (keyguardUpdateMonitorCallback != null) {
                keyguardUpdateMonitorCallback.onUserUnlocked();
            }
        }
    }

    public final boolean hasFingerprintCancelSignal() {
        return this.mFingerprintCancelSignal != null;
    }

    public final boolean isBouncerShowing() {
        return this.mPrimaryBouncerIsOrWillBeShowing || this.mAlternateBouncerShowing;
    }

    public final boolean isCurrentUserUnlockedWithFace() {
        return getFaceAuthInteractor() != null && ((Boolean) getFaceAuthInteractor().isAuthenticated().getValue()).booleanValue();
    }

    public final boolean isEncryptedOrLockdown(int i) {
        int strongAuthForUser = this.mStrongAuthTracker.getStrongAuthForUser(i);
        return containsFlag(strongAuthForUser, 1) || (containsFlag(strongAuthForUser, 2) || containsFlag(strongAuthForUser, 32));
    }

    public final boolean isFaceAuthOrDetectionRunning() {
        if (getFaceAuthInteractor() != null) {
            return getFaceAuthInteractor().isAuthRunning() || getFaceAuthInteractor().isDetectRunning();
        }
        return false;
    }

    public final boolean isFaceAuthRunning() {
        if (getFaceAuthInteractor() != null) {
            return getFaceAuthInteractor().isFaceAuthRunning();
        }
        return false;
    }

    public final boolean isFaceClass3() {
        return getFaceAuthInteractor() != null && getFaceAuthInteractor().isFaceClass3();
    }

    public final boolean isFaceEnabledAndEnrolled() {
        return getFaceAuthInteractor() != null && getFaceAuthInteractor().isFaceAuthEnabledAndEnrolled();
    }

    public final boolean isFaceEnrolled() {
        return this.mAuthController.isFaceAuthEnrolled(getCurrentUser());
    }

    public final boolean isFaceLockedOut() {
        return getFaceAuthInteractor() != null && ((Boolean) getFaceAuthInteractor().isLockedOut().getValue()).booleanValue();
    }

    public final boolean isFingerprintAuthenticated() {
        BiometricAuthenticated biometricAuthenticated = this.mUserFingerprintAuthenticated.get(getCurrentUser());
        return biometricAuthenticated != null && biometricAuthenticated.mAuthenticated;
    }

    @VisibleForTesting
    public boolean isFingerprintClass3() {
        return isFingerprintSupported() && ((SensorPropertiesInternal) this.mFingerprintSensorProperties.get(0)).sensorStrength == 2;
    }

    public final boolean isFingerprintDetectionRunning() {
        return this.mFingerprintRunningState == 1;
    }

    public final boolean isFingerprintDisabled(int i) {
        return (this.mDevicePolicyManager.getKeyguardDisabledFeatures(null, i) & 32) != 0 || isSimPinSecure();
    }

    public final boolean isFingerprintLockedOut() {
        return useOplusBiometricUnlock() ? ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusBiometricAuthController().getFpLockoutAttemptDeadline() > 0 : this.mFingerprintLockedOut || this.mFingerprintLockedOutPermanent;
    }

    public final boolean isFingerprintSupported() {
        return (this.mFpm == null || this.mFingerprintSensorProperties.isEmpty()) ? false : true;
    }

    public final boolean isKeyguardVisible$1() {
        return this.mKeyguardShowing && !this.mKeyguardOccluded;
    }

    public final boolean isOplusFaceLockedOutPermanent() {
        return getFaceAuthInteractor() != null && getFaceAuthInteractor().isOplusFaceLockedOutPermanent();
    }

    public final boolean isSimPinSecure() {
        boolean z;
        synchronized (this.mSimDataLockObject) {
            try {
                Iterator it = this.mSimDatasBySlotId.values().iterator();
                do {
                    z = false;
                    if (!it.hasNext()) {
                        return false;
                    }
                    int i = ((SimData) it.next()).simState;
                    if (i == 2 || i == 3 || i == 7) {
                        z = true;
                    }
                } while (!z);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean isUdfpsEnrolled() {
        return this.mAuthController.isUdfpsEnrolled(mSelectedUserInteractor.getSelectedUserId());
    }

    @VisibleForTesting
    @Deprecated
    public boolean isUnlockWithFacePossible() {
        return getFaceAuthInteractor() != null && getFaceAuthInteractor().isFaceAuthEnabledAndEnrolled();
    }

    public final boolean isUnlockWithFingerprintPossible(int i) {
        return isFingerprintSupported() && !isFingerprintDisabled(i) && this.mAuthController.isFingerprintEnrolled(i);
    }

    public final boolean isUnlockWithFingerprintPossibleExceptSimSecure(int i) {
        return isFingerprintSupported() && !((this.mDevicePolicyManager.getKeyguardDisabledFeatures(null, i) & 32) != 0) && this.mFpm.hasEnrolledTemplates(i);
    }

    public final boolean isUnlockingWithBiometricAllowed() {
        int strongAuthForUser = this.mStrongAuthTracker.getStrongAuthForUser(getUserId());
        StrongAuthTracker strongAuthTracker = this.mStrongAuthTracker;
        strongAuthTracker.getClass();
        if (strongAuthTracker.isBiometricAllowedForUser(true, mSelectedUserInteractor.getSelectedUserId()) && !containsFlag(strongAuthForUser, 1) && !containsFlag(strongAuthForUser, 2048)) {
            boolean z = getFaceAuthInteractor() != null && ((Boolean) getFaceAuthInteractor().isLockedOut().getValue()).booleanValue();
            boolean z2 = getFaceAuthInteractor() != null && getFaceAuthInteractor().isFaceAuthStrong();
            boolean zIsFingerprintLockedOut = isFingerprintLockedOut();
            if (!zIsFingerprintLockedOut && ((!z2 || !z) && !((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusPreventMode().isPreventModeTrigger() && (!z || !zIsFingerprintLockedOut))) {
                return true;
            }
        }
        return false;
    }

    public final boolean isUnlockingWithNonStrongBiometricsPossible(int i) {
        if (getFaceAuthInteractor() == null || getFaceAuthInteractor().isFaceAuthStrong() || !isUnlockWithFacePossible()) {
            return isFingerprintClass3() && isUnlockWithFingerprintPossible(i);
        }
        return true;
    }

    public final boolean isUserInLockdown(int i) {
        return containsFlag(this.mStrongAuthTracker.getStrongAuthForUser(i), 32);
    }

    public final void logListenerModelData(KeyguardListenModel keyguardListenModel) {
        this.mLogger.logKeyguardListenerModel(keyguardListenModel);
        if (keyguardListenModel instanceof KeyguardFingerprintListenModel) {
            this.mFingerprintListenBuffer.insert((KeyguardFingerprintListenModel) keyguardListenModel);
        } else if (keyguardListenModel instanceof KeyguardActiveUnlockModel) {
            this.mActiveUnlockTriggerBuffer.insert((KeyguardActiveUnlockModel) keyguardListenModel);
        }
    }

    public final void notifyCoverViewAttachedStateChange(int i) {
        for (int i2 = 0; i2 < this.mCallbacks.size(); i2++) {
            KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback = (KeyguardUpdateMonitorCallback) ((WeakReference) this.mCallbacks.get(i2)).get();
            if (keyguardUpdateMonitorCallback != null) {
                keyguardUpdateMonitorCallback.onCoverViewAttachedStateChange(i);
            }
        }
    }

    public final void notifyLockedOutStateChanged(BiometricSourceType biometricSourceType) {
        Assert.isMainThread();
        for (int i = 0; i < this.mCallbacks.size(); i++) {
            KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback = (KeyguardUpdateMonitorCallback) ((WeakReference) this.mCallbacks.get(i)).get();
            if (keyguardUpdateMonitorCallback != null) {
                keyguardUpdateMonitorCallback.onLockedOutStateChanged(biometricSourceType);
            }
        }
    }

    @VisibleForTesting
    public void notifyNonStrongBiometricAllowedChanged(int i) {
        Assert.isMainThread();
        if (useOplusBiometricUnlock()) {
            return;
        }
        for (int i2 = 0; i2 < this.mCallbacks.size(); i2++) {
        }
        if (i == mSelectedUserInteractor.getSelectedUserId()) {
            updateFingerprintListeningState(1);
        }
    }

    @VisibleForTesting
    public void notifyStrongAuthAllowedChanged(int i) {
        Assert.isMainThread();
        for (int i2 = 0; i2 < this.mCallbacks.size(); i2++) {
            KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback = (KeyguardUpdateMonitorCallback) ((WeakReference) this.mCallbacks.get(i2)).get();
            if (keyguardUpdateMonitorCallback != null) {
                keyguardUpdateMonitorCallback.onStrongAuthStateChanged(i);
            }
        }
        if (i == mSelectedUserInteractor.getSelectedUserId()) {
            if (this.mLockPatternUtils.getStrongAuthForUser(i) == 0) {
                updateFingerprintListeningState(2);
            } else {
                updateFingerprintListeningState(1);
            }
        }
    }

    @VisibleForTesting
    public void onAlternateBouncerVisibilityChange(boolean z) {
        setAlternateBouncerShowing(z);
    }

    @VisibleForTesting
    public void onBiometricAuthListeningStateForSecureLockDeviceUpdated(boolean z) {
        ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusBiometricAuthController().updateIsShowFpWhenBouncer(z);
        boolean z2 = z && !this.mSecureLockDeviceListeningForBiometrics;
        this.mSecureLockDeviceListeningForBiometrics = z;
        if (z2) {
            ((SecureLockDeviceInteractor) this.mSecureLockDeviceInteractor.get()).onBiometricAuthRequested();
        }
        updateFingerprintListeningState(2);
    }

    @VisibleForTesting
    public void onCommunalShowingChanged(boolean z) {
        this.mCommunalShowing = z;
        updateFingerprintListeningState(2);
    }

    public final void onEnabledTrustAgentsChanged(int i) {
        Assert.isMainThread();
        for (int i2 = 0; i2 < this.mCallbacks.size(); i2++) {
            KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback = (KeyguardUpdateMonitorCallback) ((WeakReference) this.mCallbacks.get(i2)).get();
            if (keyguardUpdateMonitorCallback != null) {
                keyguardUpdateMonitorCallback.onEnabledTrustAgentsChanged(i);
            }
        }
    }

    @VisibleForTesting
    public void onFaceAuthenticated(int i, boolean z) {
        Trace.beginSection("KeyGuardUpdateMonitor#onFaceAuthenticated");
        Assert.isMainThread();
        if (getUserCanSkipBouncer(i)) {
            this.mTrustManager.unlockedByBiometricForUser(i, BiometricSourceType.FACE);
        }
        updateFingerprintListeningState(2);
        this.mLogger.d("onFaceAuthenticated");
        for (int i2 = 0; i2 < this.mCallbacks.size(); i2++) {
            KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback = (KeyguardUpdateMonitorCallback) ((WeakReference) this.mCallbacks.get(i2)).get();
            if (keyguardUpdateMonitorCallback != null) {
                keyguardUpdateMonitorCallback.onBiometricAuthenticated(i, BiometricSourceType.FACE, z);
            }
        }
        this.mAssistantVisible = false;
        if (containsFlag(this.mStrongAuthTracker.getStrongAuthForUser(i), 4096)) {
            Log.d("KeyguardUpdateMonitor", "onFaceAuthenticated(): secure lock device is enabled - skipping unlock because face success requires user confirmation and is handled by SecureLockDeviceService.");
        } else {
            Executor executor = this.mBackgroundExecutor;
            KeyguardUpdateMonitor$$ExternalSyntheticLambda12 keyguardUpdateMonitor$$ExternalSyntheticLambda12 = new KeyguardUpdateMonitor$$ExternalSyntheticLambda12();
            keyguardUpdateMonitor$$ExternalSyntheticLambda12.f$0 = this;
            keyguardUpdateMonitor$$ExternalSyntheticLambda12.f$1 = true;
            keyguardUpdateMonitor$$ExternalSyntheticLambda12.f$2 = i;
            VarHandle.storeStoreFence();
            executor.execute(keyguardUpdateMonitor$$ExternalSyntheticLambda12);
        }
        Trace.endSection();
    }

    @VisibleForTesting
    public void onFingerprintAuthenticated(int i, boolean z) {
        try {
            Assert.isMainThread();
            Trace.beginSection("KeyguardUpdateMonitor#onFingerprintAuthenticated");
            SparseArray<BiometricAuthenticated> sparseArray = this.mUserFingerprintAuthenticated;
            BiometricAuthenticated biometricAuthenticated = new BiometricAuthenticated();
            biometricAuthenticated.mAuthenticated = true;
            VarHandle.storeStoreFence();
            sparseArray.put(i, biometricAuthenticated);
            if (getUserCanSkipBouncer(i)) {
                this.mTrustManager.unlockedByBiometricForUser(i, BiometricSourceType.FINGERPRINT);
            }
            this.mFingerprintCancelSignal = null;
            this.mLogger.logFingerprintSuccess(i, z);
            updateFingerprintListeningState(2);
            for (int i2 = 0; i2 < this.mCallbacks.size(); i2++) {
                KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback = (KeyguardUpdateMonitorCallback) ((WeakReference) this.mCallbacks.get(i2)).get();
                if (keyguardUpdateMonitorCallback != null) {
                    keyguardUpdateMonitorCallback.onBiometricAuthenticated(i, BiometricSourceType.FINGERPRINT, z);
                }
            }
            AnonymousClass13 anonymousClass13 = this.mHandler;
            anonymousClass13.sendMessageDelayed(anonymousClass13.obtainMessage(336), 500L);
            this.mAssistantVisible = false;
            if (containsFlag(this.mStrongAuthTracker.getStrongAuthForUser(i), 4096)) {
                Log.d("KeyguardUpdateMonitor", "onFingerprintAuthenticated(): secure lock device is enabled - unlock is handled by SecureLockDeviceService.");
                return;
            }
            Executor executor = this.mBackgroundExecutor;
            KeyguardUpdateMonitor$$ExternalSyntheticLambda12 keyguardUpdateMonitor$$ExternalSyntheticLambda12 = new KeyguardUpdateMonitor$$ExternalSyntheticLambda12();
            keyguardUpdateMonitor$$ExternalSyntheticLambda12.f$0 = this;
            keyguardUpdateMonitor$$ExternalSyntheticLambda12.f$1 = z;
            keyguardUpdateMonitor$$ExternalSyntheticLambda12.f$2 = i;
            VarHandle.storeStoreFence();
            executor.execute(keyguardUpdateMonitor$$ExternalSyntheticLambda12);
        } finally {
            Trace.endSection();
        }
    }

    public final void onIsActiveUnlockRunningChanged(boolean z, int i) {
    }

    @VisibleForTesting
    public void onSecureLockDeviceEnabledUpdated(boolean z) {
        this.mIsSecureLockDeviceEnabled = z;
        updateFingerprintListeningState(2);
        for (int i = 0; i < this.mCallbacks.size(); i++) {
            KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback = (KeyguardUpdateMonitorCallback) ((WeakReference) this.mCallbacks.get(i)).get();
            if (keyguardUpdateMonitorCallback != null) {
                keyguardUpdateMonitorCallback.onSecureLockDeviceEnabledUpdated(z);
            }
        }
    }

    @VisibleForTesting
    public void onTransitionStateChanged(ObservableTransitionState observableTransitionState) {
        throw new IllegalStateException("New code path not supported when SceneContainerFlag is disabled.");
    }

    public final void onTrustChanged(boolean z, boolean z2, int i, int i2, List list) {
        Assert.isMainThread();
        boolean z3 = this.mUserHasTrust.get(i, false);
        this.mUserHasTrust.put(i, z);
        StringBuilder sb = new StringBuilder("onTrustChanged enabled = ");
        sb.append(z);
        DisplayShapeCompat$$ExternalSyntheticOutline0.m(i, i2, " userId = ", " flags = ", sb);
        sb.append(",newlyUnlocked = ");
        sb.append(z2);
        sb.append(" wasTrusted = ");
        sb.append(z3);
        Log.i("KeyguardUpdateMonitor", sb.toString());
        if (z3 != z && !z) {
            updateFingerprintListeningState(0);
        } else if (!useOplusBiometricUnlock() || z) {
            updateFingerprintListeningState(1);
        }
        this.mLogger.logTrustChanged(i, z3, z);
        for (int i3 = 0; i3 < this.mCallbacks.size(); i3++) {
            KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback = (KeyguardUpdateMonitorCallback) ((WeakReference) this.mCallbacks.get(i3)).get();
            if (keyguardUpdateMonitorCallback != null) {
                keyguardUpdateMonitorCallback.onTrustChanged(i);
            }
        }
        if (z) {
            String str = null;
            if (mSelectedUserInteractor.getSelectedUserId() == i && list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    str = (String) it.next();
                    if (!TextUtils.isEmpty(str)) {
                        break;
                    }
                }
            }
            this.mLogger.logTrustGrantedWithFlags(i2, z2, i, str);
            if (i == mSelectedUserInteractor.getSelectedUserId()) {
                if (z2) {
                    this.mUiEventLogger.log(TrustAgentUiEvent.TRUST_AGENT_NEWLY_UNLOCKED, getKeyguardSessionId());
                }
                TrustGrantFlags trustGrantFlags = new TrustGrantFlags(i2);
                for (int i4 = 0; i4 < this.mCallbacks.size(); i4++) {
                    KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback2 = (KeyguardUpdateMonitorCallback) ((WeakReference) this.mCallbacks.get(i4)).get();
                    if (keyguardUpdateMonitorCallback2 != null) {
                        boolean z4 = this.mPrimaryBouncerIsOrWillBeShowing || this.mAlternateBouncerShowing;
                        int i5 = trustGrantFlags.mFlags;
                        keyguardUpdateMonitorCallback2.onTrustGrantedForCurrentUser(((i5 & 1) != 0 || trustGrantFlags.dismissKeyguardRequested()) && (this.mDeviceInteractive || (i5 & 4) != 0) && (z4 || trustGrantFlags.dismissKeyguardRequested()), trustGrantFlags, str);
                    }
                }
            }
        }
    }

    public final void onTrustError(CharSequence charSequence) {
        Assert.isMainThread();
        for (int i = 0; i < this.mCallbacks.size(); i++) {
            KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback = (KeyguardUpdateMonitorCallback) ((WeakReference) this.mCallbacks.get(i)).get();
            if (keyguardUpdateMonitorCallback != null) {
                keyguardUpdateMonitorCallback.onTrustAgentErrorMessage(charSequence);
            }
        }
    }

    public final void onTrustManagedChanged(boolean z, int i) {
        Assert.isMainThread();
        Log.i("KeyguardUpdateMonitor", "onTrustManagedChanged managed = " + z + " userId = " + i);
        this.mUserTrustIsManaged.put(i, z);
        boolean zIsTrustUsuallyManaged = this.mTrustManager.isTrustUsuallyManaged(i);
        this.mLogger.logTrustUsuallyManagedUpdated(i, this.mUserTrustIsUsuallyManaged.get(i), zIsTrustUsuallyManaged, "onTrustManagedChanged");
        this.mUserTrustIsUsuallyManaged.put(i, zIsTrustUsuallyManaged);
        for (int i2 = 0; i2 < this.mCallbacks.size(); i2++) {
            KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback = (KeyguardUpdateMonitorCallback) ((WeakReference) this.mCallbacks.get(i2)).get();
            if (keyguardUpdateMonitorCallback != null) {
                keyguardUpdateMonitorCallback.onTrustManagedChanged();
            }
        }
    }

    public final boolean refreshSimState(int i, int i2) {
        boolean z;
        int simState = this.mTelephonyManager.getSimState(i2);
        if (this.mOplusKeyguardUpdateMonitor.isRequiredSimPinAlreadyUnlocked(simState, i2)) {
            return false;
        }
        synchronized (this.mSimDataLockObject) {
            try {
                SimData simData = (SimData) this.mSimDatasBySlotId.get(Integer.valueOf(i2));
                z = true;
                if (simData == null) {
                    this.mSimDatasBySlotId.put(Integer.valueOf(i2), new SimData(simState, i2, i));
                } else {
                    boolean z2 = simData.simState != simState;
                    simData.simState = simState;
                    simData.subId = i;
                    simData.slotId = i2;
                    z = z2;
                }
                Log.i("KeyguardUpdateMonitor", "refreshSimState, changed:" + z + ",subId:" + i + ",slotId:" + i2 + ",state:" + simState);
                this.mOplusKeyguardUpdateMonitor.onRefreshSimState(i, i2, simState, z);
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    public final void registerCallback(KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback) {
        Assert.isMainThread();
        this.mLogger.logRegisterCallback(keyguardUpdateMonitorCallback);
        int i = 0;
        int i2 = 0;
        while (true) {
            int size = this.mCallbacks.size();
            ArrayList arrayList = this.mCallbacks;
            if (i2 >= size) {
                arrayList.add(new WeakReference(keyguardUpdateMonitorCallback));
                removeCallback(null);
                BatteryStatus batteryStatus = this.mBatteryStatus;
                if (batteryStatus != null) {
                    keyguardUpdateMonitorCallback.onRefreshBatteryInfo(batteryStatus);
                }
                keyguardUpdateMonitorCallback.onTimeChanged();
                keyguardUpdateMonitorCallback.onPhoneStateChanged(this.mPhoneState);
                keyguardUpdateMonitorCallback.onRefreshCarrierInfo();
                keyguardUpdateMonitorCallback.onKeyguardVisibilityChanged(isKeyguardVisible$1());
                keyguardUpdateMonitorCallback.onTelephonyCapable(this.mTelephonyCapable);
                ArrayList arrayList2 = new ArrayList();
                synchronized (this.mSimDataLockObject) {
                    try {
                        Iterator it = this.mSimDatasBySlotId.entrySet().iterator();
                        while (it.hasNext()) {
                            SimData simData = (SimData) ((Map.Entry) it.next()).getValue();
                            arrayList2.add(new SimData(simData.simState, simData.slotId, simData.subId));
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                int size2 = arrayList2.size();
                while (i < size2) {
                    Object obj = arrayList2.get(i);
                    i++;
                    SimData simData2 = (SimData) obj;
                    keyguardUpdateMonitorCallback.onSimStateChanged(simData2.subId, simData2.slotId, simData2.simState);
                }
                return;
            }
            if (((WeakReference) arrayList.get(i2)).get() == keyguardUpdateMonitorCallback) {
                this.mLogger.logException(new Exception("Called by"), "Object tried to add another callback");
                return;
            }
            i2++;
        }
    }

    public final void removeCallback(KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback) {
        Assert.isMainThread();
        this.mLogger.logUnregisterCallback(keyguardUpdateMonitorCallback);
        ArrayList arrayList = this.mCallbacks;
        KeyguardUpdateMonitor$$ExternalSyntheticLambda9 keyguardUpdateMonitor$$ExternalSyntheticLambda9 = new KeyguardUpdateMonitor$$ExternalSyntheticLambda9(2);
        keyguardUpdateMonitor$$ExternalSyntheticLambda9.f$0 = keyguardUpdateMonitorCallback;
        VarHandle.storeStoreFence();
        arrayList.removeIf(keyguardUpdateMonitor$$ExternalSyntheticLambda9);
    }

    public final void reportSimUnlocked(int i) {
        int i2;
        this.mSimLogger.logSimUnlocked(i);
        synchronized (this.mSimDataLockObject) {
            try {
                int slotIndex = SubscriptionManager.getSlotIndex(i);
                if (!this.mSimDatasBySlotId.containsKey(Integer.valueOf(slotIndex))) {
                    refreshSimState(i, slotIndex);
                }
                SimData simData = (SimData) this.mSimDatasBySlotId.get(Integer.valueOf(slotIndex));
                i2 = simData != null ? simData.slotId : -1;
            } catch (Throwable th) {
                throw th;
            }
        }
        handleSimStateChange(i, i2, 5);
    }

    public final void requestActiveUnlock(ActiveUnlockConfig.ActiveUnlockRequestOrigin activeUnlockRequestOrigin, String str, boolean z) {
        if (hasMessages(336)) {
            return;
        }
        boolean zShouldAllowActiveUnlockFromOrigin = this.mActiveUnlockConfig.shouldAllowActiveUnlockFromOrigin(activeUnlockRequestOrigin);
        if (activeUnlockRequestOrigin == ActiveUnlockConfig.ActiveUnlockRequestOrigin.WAKE && !zShouldAllowActiveUnlockFromOrigin) {
            ActiveUnlockConfig activeUnlockConfig = this.mActiveUnlockConfig;
            if (activeUnlockConfig.requestActiveUnlockOnWakeup || activeUnlockConfig.requestActiveUnlockOnUnlockIntent || activeUnlockConfig.requestActiveUnlockOnBioFail || activeUnlockConfig.requestActiveUnlockOnUnlockIntentLegacy) {
                if (!hasMessages(336) && shouldTriggerActiveUnlock(true)) {
                    this.mLogger.logActiveUnlockTriggered(str);
                    this.mTrustManager.reportUserMayRequestUnlock(mSelectedUserInteractor.getSelectedUserId());
                    return;
                }
                return;
            }
        }
        if (zShouldAllowActiveUnlockFromOrigin && shouldTriggerActiveUnlock(true)) {
            this.mLogger.logUserRequestedUnlock(activeUnlockRequestOrigin, str, z);
            this.mTrustManager.reportUserRequestedUnlock(mSelectedUserInteractor.getSelectedUserId(), z);
        }
    }

    public final boolean requestFaceAuth(String str) {
        DeviceEntryFaceAuthInteractor deviceEntryFaceAuthInteractor = this.mFaceAuthInteractor;
        if (deviceEntryFaceAuthInteractor == null) {
            Log.i("KeyguardUpdateMonitor", "requestFaceAuth mFaceAuthInteractor is null");
            return false;
        }
        deviceEntryFaceAuthInteractor.requestFaceAuth(FaceAuthReasonKt.apiRequestReasonToUiEvent(str));
        return this.mFaceAuthInteractor.isAuthRunning();
    }

    @VisibleForTesting
    public void resetBiometricListeningState() {
        this.mFingerprintRunningState = 0;
        this.mFingerprintDetectRunning = false;
    }

    public final boolean resolveNeedsSlowUnlockTransition() {
        if (this.mUserManager.isUserUnlocked(mSelectedUserInteractor.getSelectedUserId())) {
            return false;
        }
        ResolveInfo resolveInfoResolveActivityAsUser = this.mPackageManager.resolveActivityAsUser(new Intent("android.intent.action.MAIN").addCategory("android.intent.category.HOME"), 0, mSelectedUserInteractor.getSelectedUserId());
        if (resolveInfoResolveActivityAsUser != null) {
            return FALLBACK_HOME_COMPONENT.equals(resolveInfoResolveActivityAsUser.getComponentInfo().getComponentName());
        }
        this.mLogger.w("resolveNeedsSlowUnlockTransition: returning false since activity could not be resolved.");
        return false;
    }

    public void setAlternateBouncerShowing(boolean z) {
        this.mAlternateBouncerShowing = z;
        if (z) {
            requestActiveUnlock(ActiveUnlockConfig.ActiveUnlockRequestOrigin.UNLOCK_INTENT, "alternateBouncer");
        }
        updateFingerprintListeningState(2);
    }

    @VisibleForTesting
    public void setAssistantVisible(boolean z) {
        this.mAssistantVisible = z;
        this.mLogger.logAssistantVisible(z);
        updateFingerprintListeningState(2);
        if (this.mAssistantVisible) {
            if (getFaceAuthInteractor() != null) {
                getFaceAuthInteractor().onAssistantTriggeredOnLockScreen();
            }
            requestActiveUnlock(ActiveUnlockConfig.ActiveUnlockRequestOrigin.ASSISTANT, "assistant", true);
        }
    }

    public void setBouncerRetractShown(boolean z) {
        this.mIsBouncerRetractShown = z;
        if (this.mIsBouncerRetractShown) {
            updateFingerprintListeningState(2);
        }
    }

    public void setFaceAuthInteractor(DeviceEntryFaceAuthInteractor deviceEntryFaceAuthInteractor) {
        DeviceEntryFaceAuthInteractor deviceEntryFaceAuthInteractor2 = this.mFaceAuthInteractor;
        if (deviceEntryFaceAuthInteractor2 != null) {
            deviceEntryFaceAuthInteractor2.unregisterListener(this.mFaceAuthenticationListener);
        }
        this.mFaceAuthInteractor = deviceEntryFaceAuthInteractor;
        deviceEntryFaceAuthInteractor.registerListener(this.mFaceAuthenticationListener);
    }

    public void setFaceStartType(FaceAuthUiEvent faceAuthUiEvent) {
        ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusBiometricAuthController().setFaceStartType(faceAuthUiEvent);
    }

    public void setFingerprintRunningState(int i) {
        boolean z = this.mFingerprintRunningState == 1;
        boolean z2 = i == 1;
        this.mFingerprintRunningState = i;
        if (i == 0) {
            this.mFingerprintDetectRunning = false;
        }
        this.mLogger.logFingerprintRunningState(i);
        if (z != z2) {
            if (LogUtil.getNormalDebug()) {
                KgdLogUtil.i("KeyguardUpdateMonitor", "setFingerprintRunningState wasRunning:" + z + ",isRunning:" + z2 + Debug.getCallers(5));
            }
            Assert.isMainThread();
            for (int i2 = 0; i2 < this.mCallbacks.size(); i2++) {
                KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback = (KeyguardUpdateMonitorCallback) ((WeakReference) this.mCallbacks.get(i2)).get();
                if (keyguardUpdateMonitorCallback != null) {
                    keyguardUpdateMonitorCallback.onBiometricRunningStateChanged(BiometricSourceType.FINGERPRINT, isFingerprintDetectionRunning());
                }
            }
        }
    }

    public void setKeyguardBypassController(KeyguardBypassController keyguardBypassController) {
        this.mKeyguardBypassController = keyguardBypassController;
    }

    public void setKeyguardGoingAway(boolean z) {
        this.mKeyguardGoingAway = z;
        if (z) {
            for (int i = 0; i < this.mCallbacks.size(); i++) {
                KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback = (KeyguardUpdateMonitorCallback) ((WeakReference) this.mCallbacks.get(i)).get();
                if (keyguardUpdateMonitorCallback != null) {
                    keyguardUpdateMonitorCallback.onKeyguardGoingAway();
                }
            }
        }
        FlavorOneFeatureOption.INSTANCE.getClass();
        if (FlavorOneFeatureOption.isFlavorOneDevice() && z && ((ShutDownDependencyEx) DependencyEx.sDependency.getDependency(ShutDownDependencyEx.class)).getOplusManuallyLockEx().isManuallyLockedOn()) {
            ((ShutDownDependencyEx) DependencyEx.sDependency.getDependency(ShutDownDependencyEx.class)).getOplusManuallyLockEx().setManuallyLockedOn(false);
        }
        updateFingerprintListeningState(2);
    }

    @VisibleForTesting
    public void setStrongAuthTracker(StrongAuthTracker strongAuthTracker) {
        StrongAuthTracker strongAuthTracker2 = this.mStrongAuthTracker;
        if (strongAuthTracker2 != null) {
            this.mLockPatternUtils.unregisterStrongAuthTracker(strongAuthTracker2);
        }
        this.mStrongAuthTracker = strongAuthTracker;
        this.mLockPatternUtils.registerStrongAuthTracker(strongAuthTracker);
    }

    public void setSwitchingUser(boolean z) {
        KeyguardUpdateMonitorLogger keyguardUpdateMonitorLogger = this.mLogger;
        if (z) {
            keyguardUpdateMonitorLogger.logUserSwitching(mSelectedUserInteractor.getSelectedUserId(), "from setSwitchingUser");
        } else {
            keyguardUpdateMonitorLogger.logUserSwitchComplete(mSelectedUserInteractor.getSelectedUserId(), "from setSwitchingUser");
        }
        this.mSwitchingUser = z;
        AnonymousClass13 anonymousClass13 = this.mHandler;
        KeyguardUpdateMonitor$$ExternalSyntheticLambda5 keyguardUpdateMonitor$$ExternalSyntheticLambda5 = new KeyguardUpdateMonitor$$ExternalSyntheticLambda5(0);
        keyguardUpdateMonitor$$ExternalSyntheticLambda5.f$0 = this;
        VarHandle.storeStoreFence();
        anonymousClass13.post(keyguardUpdateMonitor$$ExternalSyntheticLambda5);
    }

    public void setSystemRebooting(boolean z) {
        this.mIsSystemRebooting = z;
    }

    public void setWakeupReason(String str) {
        this.mOplusKeyguardUpdateMonitor.setWakeupReason(str);
    }

    public final boolean shouldListenForFace() {
        return getFaceAuthInteractor() != null && getFaceAuthInteractor().canFaceAuthRun();
    }

    @VisibleForTesting
    public boolean shouldListenForFingerprint(boolean z) {
        boolean z2;
        int selectedUserId = mSelectedUserInteractor.getSelectedUserId();
        boolean userHasTrust = getUserHasTrust(selectedUserId);
        boolean z3 = !userHasTrust;
        boolean zShouldListenForFingerprintAssistant = shouldListenForFingerprintAssistant();
        boolean z4 = isKeyguardVisible$1() || !this.mDeviceInteractive || (this.mPrimaryBouncerIsOrWillBeShowing && !this.mKeyguardGoingAway) || this.mGoingToSleep || zShouldListenForFingerprintAssistant || (((z2 = this.mKeyguardOccluded) && this.mIsDreaming) || (z2 && !userHasTrust && this.mKeyguardShowing && (this.mOccludingAppRequestingFp || z || this.mAlternateBouncerShowing || this.mAllowFingerprintOnCurrentOccludingActivity)));
        boolean z5 = this.mBiometricEnabledForUser.get(selectedUserId);
        boolean userCanSkipBouncer = getUserCanSkipBouncer(selectedUserId);
        boolean zIsFingerprintDisabled = isFingerprintDisabled(selectedUserId);
        boolean z6 = (this.mSwitchingUser || zIsFingerprintDisabled || (this.mKeyguardGoingAway && this.mDeviceInteractive) || !this.mIsSystemUser || !z5 || isUserInLockdown(selectedUserId)) ? false : true;
        boolean zIsUnlockingWithBiometricAllowed = isUnlockingWithBiometricAllowed(BiometricSourceType.FINGERPRINT);
        boolean z7 = !zIsUnlockingWithBiometricAllowed;
        boolean z8 = z4 && z6 && (zIsUnlockingWithBiometricAllowed || !this.mPrimaryBouncerIsOrWillBeShowing) && (!z || (!userCanSkipBouncer && zIsUnlockingWithBiometricAllowed && !userHasTrust && (!this.mCommunalShowing || this.mAlternateBouncerShowing))) && !this.mBiometricPromptShowing && (!this.mIsSecureLockDeviceEnabled || this.mSecureLockDeviceListeningForBiometrics);
        logListenerModelData(new KeyguardFingerprintListenModel(System.currentTimeMillis(), selectedUserId, z8, this.mAllowFingerprintOnCurrentOccludingActivity, this.mAlternateBouncerShowing, z5, this.mBiometricPromptShowing, this.mPrimaryBouncerIsOrWillBeShowing, userCanSkipBouncer, this.mCredentialAttempted, this.mDeviceInteractive, this.mIsDreaming, zIsFingerprintDisabled, this.mFingerprintLockedOut, this.mGoingToSleep, this.mKeyguardGoingAway, isKeyguardVisible$1(), this.mKeyguardOccluded, this.mOccludingAppRequestingFp, zShouldListenForFingerprintAssistant, z7, this.mSwitchingUser, this.mIsSystemUser, z, z3, this.mCommunalShowing));
        return z8;
    }

    public final boolean shouldListenForFingerprintAssistant() {
        BiometricAuthenticated biometricAuthenticated = this.mUserFingerprintAuthenticated.get(mSelectedUserInteractor.getSelectedUserId());
        return this.mAssistantVisible && this.mKeyguardOccluded && (biometricAuthenticated == null || !biometricAuthenticated.mAuthenticated) && !this.mUserHasTrust.get(mSelectedUserInteractor.getSelectedUserId(), false);
    }

    public final boolean shouldTriggerActiveUnlock(boolean z) {
        boolean z2 = this.mAssistantVisible && this.mKeyguardOccluded && !this.mUserHasTrust.get(mSelectedUserInteractor.getSelectedUserId(), false);
        boolean z3 = this.mPrimaryBouncerFullyShown || this.mAlternateBouncerShowing || !(!isKeyguardVisible$1() || this.mGoingToSleep || this.mStatusBarState == 2);
        int selectedUserId = mSelectedUserInteractor.getSelectedUserId();
        boolean z4 = getUserCanSkipBouncer(selectedUserId) || !this.mLockPatternUtils.isSecure(selectedUserId);
        boolean zIsFingerprintLockedOut = isFingerprintLockedOut();
        boolean zIsUnlockingWithBiometricAllowed = isUnlockingWithBiometricAllowed();
        boolean z5 = !zIsUnlockingWithBiometricAllowed;
        boolean z6 = ((!this.mAuthInterruptActive && !z2 && !z3) || this.mSwitchingUser || z4 || zIsFingerprintLockedOut || !zIsUnlockingWithBiometricAllowed || this.mKeyguardGoingAway || this.mSecureCameraLaunched) ? false : true;
        if (z) {
            logListenerModelData(new KeyguardActiveUnlockModel(System.currentTimeMillis(), selectedUserId, z6, z3, this.mAuthInterruptActive, zIsFingerprintLockedOut, z5, this.mSwitchingUser, z2, z4));
        }
        return z6;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        int i = 1;
        int i2 = 0;
        if (!this.mDeviceProvisioned) {
            this.mDeviceProvisionedObserver = new AnonymousClass14(this, this.mHandler, i);
            this.mContext.getContentResolver().registerContentObserver(Settings.Global.getUriFor("device_provisioned"), false, this.mDeviceProvisionedObserver);
            boolean z = Settings.Global.getInt(this.mContext.getContentResolver(), "device_provisioned", 0) != 0;
            if (z != this.mDeviceProvisioned) {
                this.mDeviceProvisioned = z;
                if (z) {
                    sendEmptyMessage(308);
                }
            }
        }
        Executor executor = this.mBackgroundExecutor;
        KeyguardUpdateMonitor$$ExternalSyntheticLambda5 keyguardUpdateMonitor$$ExternalSyntheticLambda5 = new KeyguardUpdateMonitor$$ExternalSyntheticLambda5(4);
        keyguardUpdateMonitor$$ExternalSyntheticLambda5.f$0 = this;
        VarHandle.storeStoreFence();
        executor.execute(keyguardUpdateMonitor$$ExternalSyntheticLambda5);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.TIME_TICK");
        intentFilter.addAction("android.intent.action.TIME_SET");
        intentFilter.addAction("android.intent.action.BATTERY_CHANGED");
        intentFilter.addAction("android.intent.action.TIMEZONE_CHANGED");
        intentFilter.addAction("android.intent.action.AIRPLANE_MODE");
        intentFilter.addAction("android.intent.action.SIM_STATE_CHANGED");
        intentFilter.addAction("android.intent.action.SERVICE_STATE");
        intentFilter.addAction("android.intent.action.ACTION_DEFAULT_DATA_SUBSCRIPTION_CHANGED");
        intentFilter.addAction("android.intent.action.PHONE_STATE");
        intentFilter.addAction("android.telephony.action.SERVICE_PROVIDERS_UPDATED");
        intentFilter.addAction("android.app.action.DEVICE_POLICY_MANAGER_STATE_CHANGED");
        intentFilter.addAction("android.hardware.usb.action.USB_PORT_COMPLIANCE_CHANGED");
        this.mBroadcastDispatcher.registerReceiverWithHandler(this.mBroadcastReceiver, intentFilter, this.mHandler);
        Executor executor2 = this.mBackgroundExecutor;
        KeyguardUpdateMonitor$$ExternalSyntheticLambda5 keyguardUpdateMonitor$$ExternalSyntheticLambda52 = new KeyguardUpdateMonitor$$ExternalSyntheticLambda5(5);
        keyguardUpdateMonitor$$ExternalSyntheticLambda52.f$0 = this;
        VarHandle.storeStoreFence();
        executor2.execute(keyguardUpdateMonitor$$ExternalSyntheticLambda52);
        IntentFilter intentFilter2 = new IntentFilter();
        intentFilter2.addAction("android.app.action.NEXT_ALARM_CLOCK_CHANGED");
        intentFilter2.addAction("android.app.action.DEVICE_POLICY_MANAGER_STATE_CHANGED");
        intentFilter2.addAction("android.intent.action.USER_UNLOCKED");
        intentFilter2.addAction("android.intent.action.USER_STOPPED");
        intentFilter2.addAction("android.intent.action.USER_REMOVED");
        intentFilter2.addAction("android.intent.action.USER_PRESENT");
        intentFilter2.addAction("android.nfc.action.REQUIRE_UNLOCK_FOR_NFC");
        this.mBroadcastDispatcher.registerReceiverWithHandler(this.mBroadcastAllReceiver, intentFilter2, this.mHandler, UserHandle.ALL);
        this.mSubscriptionManager.addOnSubscriptionsChangedListener(this.mMainExecutor, this.mSubscriptionListener);
        this.mUserTracker.addCallback(this.mUserChangedCallback, this.mMainExecutor);
        this.mTrustManager.registerTrustListener(this);
        setStrongAuthTracker(this.mStrongAuthTracker);
        FingerprintManager fingerprintManager = this.mFpm;
        if (fingerprintManager != null) {
            fingerprintManager.addAuthenticatorsRegisteredCallback(new IFingerprintAuthenticatorsRegisteredCallback.Stub() { // from class: com.android.keyguard.KeyguardUpdateMonitor.16
                public void onAllAuthenticatorsRegistered(List<FingerprintSensorPropertiesInternal> list) {
                    KeyguardUpdateMonitor keyguardUpdateMonitor = KeyguardUpdateMonitor.this;
                    keyguardUpdateMonitor.mFingerprintSensorProperties = list;
                    keyguardUpdateMonitor.updateFingerprintListeningState(2);
                    KeyguardUpdateMonitor.this.mLogger.d("FingerprintManager onAllAuthenticatorsRegistered");
                }
            });
            this.mFpm.addLockoutResetCallback(this.mFingerprintLockoutResetCallback);
        }
        BiometricManager biometricManager = this.mBiometricManager;
        if (biometricManager != null) {
            biometricManager.registerEnabledOnKeyguardCallback(this.mBiometricEnabledCallback);
        }
        AuthController authController = this.mAuthController;
        AnonymousClass17 anonymousClass17 = new AnonymousClass17();
        anonymousClass17.this$0 = this;
        VarHandle.storeStoreFence();
        authController.addCallback(anonymousClass17);
        ((DevicePostureControllerImpl) this.mDevicePostureController).addCallback(this.mPostureCallback);
        int i3 = 2;
        updateFingerprintListeningState(2);
        this.mTaskStackChangeListeners.registerTaskStackListener(this.mTaskStackListener);
        updateSecondaryLockscreenRequirement(mSelectedUserInteractor.getSelectedUserId());
        for (UserInfo userInfo : this.mUserManager.getUsers()) {
            boolean zIsTrustUsuallyManaged = this.mTrustManager.isTrustUsuallyManaged(userInfo.id);
            KeyguardUpdateMonitorLogger keyguardUpdateMonitorLogger = this.mLogger;
            int i4 = userInfo.id;
            keyguardUpdateMonitorLogger.logTrustUsuallyManagedUpdated(i4, this.mUserTrustIsUsuallyManaged.get(i4), zIsTrustUsuallyManaged, "init from constructor");
            this.mUserTrustIsUsuallyManaged.put(userInfo.id, zIsTrustUsuallyManaged);
        }
        if (Settings.Global.getInt(this.mContext.getContentResolver(), QsSettingsValueProxy.AIRPLANE_MODE_ON, 0) != 0 && !hasMessages(329)) {
            sendEmptyMessage(329);
        }
        TelephonyListenerManager telephonyListenerManager = this.mTelephonyListenerManager;
        telephonyListenerManager.mTelephonyCallback.mActiveDataSubscriptionIdListeners.add(this.mPhoneStateListener);
        telephonyListenerManager.updateListening();
        for (int i5 = 0; i5 < this.mTelephonyManager.getActiveModemCount(); i5++) {
            int simState = this.mTelephonyManager.getSimState(i5);
            int[] subscriptionIds = this.mSubscriptionManager.getSubscriptionIds(i5);
            if (subscriptionIds != null) {
                for (int i6 : subscriptionIds) {
                    obtainMessage(304, i6, i5, Integer.valueOf(simState)).sendToTarget();
                }
            }
        }
        this.mContext.getContentResolver().registerContentObserver(Settings.System.getUriFor("time_12_24"), false, this.mTimeFormatChangeObserver, -1);
        JavaAdapter javaAdapter = (JavaAdapter) this.mJavaAdapter.get();
        Flow shouldListenForBiometricAuth = ((SecureLockDeviceInteractor) this.mSecureLockDeviceInteractor.get()).getShouldListenForBiometricAuth();
        KeyguardUpdateMonitor$$ExternalSyntheticLambda24 keyguardUpdateMonitor$$ExternalSyntheticLambda24 = new KeyguardUpdateMonitor$$ExternalSyntheticLambda24(i2);
        keyguardUpdateMonitor$$ExternalSyntheticLambda24.f$0 = this;
        VarHandle.storeStoreFence();
        javaAdapter.alwaysCollectFlow(shouldListenForBiometricAuth, keyguardUpdateMonitor$$ExternalSyntheticLambda24);
        JavaAdapter javaAdapter2 = (JavaAdapter) this.mJavaAdapter.get();
        StateFlow stateFlowIsSecureLockDeviceEnabled = ((SecureLockDeviceInteractor) this.mSecureLockDeviceInteractor.get()).isSecureLockDeviceEnabled();
        KeyguardUpdateMonitor$$ExternalSyntheticLambda24 keyguardUpdateMonitor$$ExternalSyntheticLambda242 = new KeyguardUpdateMonitor$$ExternalSyntheticLambda24(i);
        keyguardUpdateMonitor$$ExternalSyntheticLambda242.f$0 = this;
        VarHandle.storeStoreFence();
        javaAdapter2.alwaysCollectFlow(stateFlowIsSecureLockDeviceEnabled, keyguardUpdateMonitor$$ExternalSyntheticLambda242);
        JavaAdapter javaAdapter3 = (JavaAdapter) this.mJavaAdapter.get();
        StateFlow stateFlowIsCommunalVisible = ((CommunalSceneInteractor) this.mCommunalSceneInteractor.get()).isCommunalVisible();
        KeyguardUpdateMonitor$$ExternalSyntheticLambda24 keyguardUpdateMonitor$$ExternalSyntheticLambda243 = new KeyguardUpdateMonitor$$ExternalSyntheticLambda24(i3);
        keyguardUpdateMonitor$$ExternalSyntheticLambda243.f$0 = this;
        VarHandle.storeStoreFence();
        javaAdapter3.alwaysCollectFlow(stateFlowIsCommunalVisible, keyguardUpdateMonitor$$ExternalSyntheticLambda243);
        UserTracker userTracker = this.mUserTracker;
        if (((UserTrackerImpl) userTracker).isUserSwitching) {
            handleUserSwitching(userTracker.getUserId(), new KeyguardUpdateMonitor$$ExternalSyntheticLambda27());
        }
        Executor executor3 = this.mBackgroundExecutor;
        KeyguardUpdateMonitor$$ExternalSyntheticLambda5 keyguardUpdateMonitor$$ExternalSyntheticLambda53 = new KeyguardUpdateMonitor$$ExternalSyntheticLambda5(6);
        keyguardUpdateMonitor$$ExternalSyntheticLambda53.f$0 = this;
        VarHandle.storeStoreFence();
        executor3.execute(keyguardUpdateMonitor$$ExternalSyntheticLambda53);
        FlavorOneFeatureOption.INSTANCE.getClass();
        if (FlavorOneFeatureOption.isFlavorOneDevice()) {
            ((ShutDownDependencyEx) DependencyEx.sDependency.getDependency(ShutDownDependencyEx.class)).getOplusManuallyLockEx().onCreate(this.mContext, this.mHandler);
        }
    }

    public final void startListeningForFingerprint(boolean z) {
        int selectedUserId = mSelectedUserInteractor.getSelectedUserId();
        boolean zIsFingerprintUnlockPossible = this.mOplusKeyguardUpdateMonitor.isFingerprintUnlockPossible(selectedUserId);
        if (this.mFingerprintCancelSignal != null) {
            this.mLogger.logUnexpectedFpCancellationSignalState(this.mFingerprintRunningState, zIsFingerprintUnlockPossible);
        }
        int i = this.mFingerprintRunningState;
        if (i == 2) {
            setFingerprintRunningState(3);
            return;
        }
        if (i == 3) {
            return;
        }
        this.mFingerprintCancelSignal = new CancellationSignal();
        this.mCurrentFingerprintSessionId = System.currentTimeMillis();
        KgdLogUtil.i("KeyguardUpdateMonitor", "startListeningForFingerprint, sessionId=" + this.mCurrentFingerprintSessionId);
        if (zIsFingerprintUnlockPossible) {
            FingerprintAuthenticateOptions fingerprintAuthenticateOptionsBuild = new FingerprintAuthenticateOptions.Builder().setUserId(selectedUserId).build();
            KeyguardUpdateMonitorLogger keyguardUpdateMonitorLogger = this.mLogger;
            if (z) {
                keyguardUpdateMonitorLogger.v("startListeningForFingerprint - detect");
                KgdLogUtil.i("KeyguardUpdateMonitor", "startListeningForFingerprint - detect");
                this.mFpm.detectFingerprint(this.mFingerprintCancelSignal, new SafeFingerprintDetectCallback(this, this.mCurrentFingerprintSessionId), fingerprintAuthenticateOptionsBuild);
                this.mFingerprintDetectRunning = true;
            } else {
                keyguardUpdateMonitorLogger.v("startListeningForFingerprint");
                KgdLogUtil.i("KeyguardUpdateMonitor", "startListeningForFingerprint - authenticate");
                FingerprintManager fingerprintManager = this.mFpm;
                CancellationSignal cancellationSignal = this.mFingerprintCancelSignal;
                long j = this.mCurrentFingerprintSessionId;
                SafeFingerprintAuthCallback safeFingerprintAuthCallback = new SafeFingerprintAuthCallback();
                safeFingerprintAuthCallback.mMonitorRef = new WeakReference(this);
                safeFingerprintAuthCallback.mBoundSessionId = j;
                safeFingerprintAuthCallback.mDelegate = this.mFingerprintAuthenticationCallback;
                VarHandle.storeStoreFence();
                fingerprintManager.authenticate((FingerprintManager.CryptoObject) null, cancellationSignal, safeFingerprintAuthCallback, (Handler) null, fingerprintAuthenticateOptionsBuild);
                this.mFingerprintDetectRunning = false;
            }
            setFingerprintRunningState(1);
        } else if (isSimPinSecure() && isUnlockWithFingerprintPossibleExceptSimSecure(selectedUserId)) {
            this.mLogger.v("startListeningForFingerprint - detect for sim secure");
            KgdLogUtil.i("KeyguardUpdateMonitor", "startListeningForFingerprint - detect for sim secure");
            this.mFpm.detectFingerprint(this.mFingerprintCancelSignal, new SafeFingerprintDetectCallback(this, this.mCurrentFingerprintSessionId), new FingerprintAuthenticateOptions.Builder().setUserId(selectedUserId).build());
            this.mFingerprintDetectRunning = true;
            setFingerprintRunningState(1);
        }
        this.mOplusKeyguardUpdateMonitor.clearBiometricsWatchDog();
    }

    public final void stopListeningForFingerprint() {
        this.mLogger.v("stopListeningForFingerprint()");
        if (this.mFingerprintRunningState == 1) {
            KgdLogUtil.i("KeyguardUpdateMonitor", "stopListeningForFingerprint cancel signal, mFingerprintCancelSignal:" + this.mFingerprintCancelSignal);
            if (this.mFingerprintCancelSignal != null) {
                this.mFingerprintCancelSignal.cancel();
                this.mFingerprintCancelSignal = null;
                removeCallbacks(this.mFpCancelNotReceived);
                postDelayed(this.mFpCancelNotReceived, this.mDefaultCancelSignalTimeout);
            }
            setFingerprintRunningState(2);
        }
        if (this.mFingerprintRunningState == 3) {
            setFingerprintRunningState(2);
        }
    }

    public final void tryForceIsDismissibleKeyguard() {
        setForceIsDismissibleKeyguard(true);
    }

    public final void updateFingerprintListeningState(int i) {
        if (hasMessages(336)) {
            this.mLogger.logHandlerHasAuthContinueMsgs(i);
            return;
        }
        if (!this.mAuthController.mAllFingerprintAuthenticatorsRegistered) {
            this.mLogger.d("All FP authenticators not registered, skipping FP listening state update");
            return;
        }
        boolean zShouldListenForFingerprint = useOplusBiometricUnlock() ? ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusBiometricAuthController().shouldListenForFingerprint(i) : shouldListenForFingerprint(this.mAuthController.isUdfpsSupported());
        int i2 = this.mFingerprintRunningState;
        boolean z = false;
        boolean z2 = i2 == 1;
        boolean z3 = z2 || i2 == 3;
        if (z3 && !zShouldListenForFingerprint) {
            if (i == 0) {
                this.mLogger.v("Ignoring stopListeningForFingerprint()");
                return;
            } else {
                stopListeningForFingerprint();
                return;
            }
        }
        if (!z3 && zShouldListenForFingerprint) {
            if (i == 1) {
                this.mLogger.v("Ignoring startListeningForFingerprint()");
                return;
            }
            if (!((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusBiometricAuthController().isFpClientStop()) {
                KgdLogUtil.i("KeyguardUpdateMonitor", "stopListeningForFingerprint first");
                stopListeningForFingerprint();
            }
            int selectedUserId = mSelectedUserInteractor.getSelectedUserId();
            if (!isUnlockingWithBiometricAllowed(BiometricSourceType.FINGERPRINT) || (isSimPinSecure() && isUnlockWithFingerprintPossibleExceptSimSecure(selectedUserId))) {
                z = true;
            }
            startListeningForFingerprint(z);
            return;
        }
        if (z2) {
            int selectedUserId2 = mSelectedUserInteractor.getSelectedUserId();
            if (!isUnlockingWithBiometricAllowed(BiometricSourceType.FINGERPRINT) || (isSimPinSecure() && isUnlockWithFingerprintPossibleExceptSimSecure(selectedUserId2))) {
                z = true;
            }
            if (z == this.mFingerprintDetectRunning) {
                return;
            }
            if (i == 1) {
                KeyguardUpdateMonitorLogger keyguardUpdateMonitorLogger = this.mLogger;
                if (!z) {
                    keyguardUpdateMonitorLogger.v("Ignoring startListeningForFingerprint() switch detect -> auth");
                    return;
                }
                keyguardUpdateMonitorLogger.v("Allowing startListeningForFingerprint(detect) despite BIOMETRIC_ACTION_STOP since auth was running before.");
            }
            if (z && !this.mFingerprintDetectRunning && isFingerprintLockedOut()) {
                KgdLogUtil.i("KeyguardUpdateMonitor", "Skip auth->detect while lockout; keep authenticate until Error");
            } else {
                startListeningForFingerprint(z);
            }
        }
    }

    public final void updateSecondaryLockscreenRequirement(int i) {
        Intent intent = (Intent) this.mSecondaryLockscreenRequirement.get(Integer.valueOf(i));
        boolean zIsSecondaryLockscreenEnabled = this.mDevicePolicyManager.isSecondaryLockscreenEnabled(UserHandle.of(i));
        if (zIsSecondaryLockscreenEnabled && intent == null) {
            ComponentName profileOwnerOrDeviceOwnerSupervisionComponent = this.mDevicePolicyManager.getProfileOwnerOrDeviceOwnerSupervisionComponent(UserHandle.of(i));
            if (profileOwnerOrDeviceOwnerSupervisionComponent == null) {
                this.mLogger.logMissingSupervisorAppError(i);
                return;
            }
            ResolveInfo resolveInfoResolveService = this.mPackageManager.resolveService(new Intent("android.app.action.BIND_SECONDARY_LOCKSCREEN_SERVICE").setPackage(profileOwnerOrDeviceOwnerSupervisionComponent.getPackageName()), 0);
            if (resolveInfoResolveService == null || resolveInfoResolveService.serviceInfo == null) {
                return;
            }
            this.mSecondaryLockscreenRequirement.put(Integer.valueOf(i), new Intent().setComponent(resolveInfoResolveService.serviceInfo.getComponentName()));
        } else if (zIsSecondaryLockscreenEnabled || intent == null) {
            return;
        } else {
            this.mSecondaryLockscreenRequirement.put(Integer.valueOf(i), null);
        }
        for (int i2 = 0; i2 < this.mCallbacks.size(); i2++) {
            KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback = (KeyguardUpdateMonitorCallback) ((WeakReference) this.mCallbacks.get(i2)).get();
            if (keyguardUpdateMonitorCallback != null) {
                keyguardUpdateMonitorCallback.onSecondaryLockscreenRequirementChanged(i);
            }
        }
    }

    @VisibleForTesting
    public void updateTelephonyCapable(boolean z) {
        Assert.isMainThread();
        if (z == this.mTelephonyCapable) {
            return;
        }
        this.mTelephonyCapable = z;
        for (int i = 0; i < this.mCallbacks.size(); i++) {
            KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback = (KeyguardUpdateMonitorCallback) ((WeakReference) this.mCallbacks.get(i)).get();
            if (keyguardUpdateMonitorCallback != null) {
                keyguardUpdateMonitorCallback.onTelephonyCapable(this.mTelephonyCapable);
            }
        }
    }

    public final void updateUserUnLockState() {
        boolean zIsUserUnlocked = this.mUserManager.isUserUnlocked(getCurrentUser());
        this.mOplusKeyguardUpdateMonitor.updateUserUnLockState(zIsUserUnlocked);
        KgdLogUtil.i("KeyguardUpdateMonitor", "updateUserUnLockState - userId=" + getCurrentUser() + ",userIsUnlocked=" + zIsUserUnlocked);
        if (zIsUserUnlocked) {
            return;
        }
        boolean zIsUserUnlocked2 = this.mUserManager.isUserUnlocked(getCurrentUser());
        OplusLockIconView$$ExternalSyntheticOutline0.m5137m("updateUserUnLockState mIsUserUnlocked=", "KeyguardUpdateMonitor", zIsUserUnlocked2);
        if (zIsUserUnlocked2) {
            handleUserUnlocked(getCurrentUser());
        }
    }

    public final boolean useOplusBiometricUnlock() {
        OplusKeyguardUpdateMonitorEx oplusKeyguardUpdateMonitorEx = this.mOplusKeyguardUpdateMonitor;
        oplusKeyguardUpdateMonitorEx.getClass();
        return oplusKeyguardUpdateMonitorEx instanceof OplusKeyguardUpdateMonitorExImpl;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.keyguard.KeyguardUpdateMonitor$18, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass18 implements UserTracker.Callback {
        public /* synthetic */ KeyguardUpdateMonitor this$0;

        @Override // com.android.systemui.settings.UserTracker.Callback
        public /* bridge */ /* synthetic */ void onBeforeUserSwitching(int i, Runnable runnable) {
            super.onBeforeUserSwitching(i, runnable);
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public /* bridge */ /* synthetic */ void onProfilesChanged(List list) {
            super.onProfilesChanged(list);
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public final void onUserChanged(int i, Context context) {
            KeyguardUpdateMonitor keyguardUpdateMonitor = this.this$0;
            AnonymousClass13 anonymousClass13 = keyguardUpdateMonitor.mHandler;
            anonymousClass13.sendMessage(anonymousClass13.obtainMessage(314, i, 0));
            keyguardUpdateMonitor.mOplusKeyguardUpdateMonitor.setMultiUserBeginSwitch(false);
            if (((ArrayList) keyguardUpdateMonitor.mUserSwitchLogStrList).size() > 10) {
                keyguardUpdateMonitor.mUserSwitchLogStrList.remove(0);
            }
            String str = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(Long.valueOf(System.currentTimeMillis()));
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("switch to ");
            stringBuffer.append(i);
            stringBuffer.append(" in ");
            stringBuffer.append(str);
            stringBuffer.append(OplusKeyguardSimInputViewController.LINE_BREAKS);
            keyguardUpdateMonitor.mUserSwitchLogStrList.add(stringBuffer);
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public final void onUserChanging(int i, Context context, Runnable runnable) {
            KeyguardUpdateMonitor keyguardUpdateMonitor = this.this$0;
            AnonymousClass13 anonymousClass13 = keyguardUpdateMonitor.mHandler;
            anonymousClass13.sendMessage(anonymousClass13.obtainMessage(310, i, 0, runnable));
            keyguardUpdateMonitor.mOplusKeyguardUpdateMonitor.setMultiUserBeginSwitch(true);
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public /* bridge */ /* synthetic */ void onUserChanging(int i, Context context) {
            super.onUserChanging(i, context);
        }
    }

    public final void clearFingerprintRecognized() {
        clearFingerprintRecognized(-10000);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void requestActiveUnlock(com.android.keyguard.ActiveUnlockConfig.ActiveUnlockRequestOrigin r3, java.lang.String r4) {
        /*
            r2 = this;
            boolean r0 = r2.isFaceEnabledAndEnrolled()
            if (r0 == 0) goto L11
            com.android.systemui.statusbar.phone.KeyguardBypassController r0 = r2.mKeyguardBypassController
            if (r0 == 0) goto L11
            boolean r0 = r0.canBypass()
            if (r0 == 0) goto L11
            goto L26
        L11:
            boolean r0 = r2.mAlternateBouncerShowing
            if (r0 != 0) goto L26
            boolean r0 = r2.mPrimaryBouncerFullyShown
            if (r0 != 0) goto L26
            com.android.systemui.biometrics.AuthController r0 = r2.mAuthController
            com.android.systemui.biometrics.UdfpsController r0 = r0.mUdfpsController
            r1 = 0
            if (r0 != 0) goto L22
            r0 = r1
            goto L24
        L22:
            boolean r0 = r0.mOnFingerDown
        L24:
            if (r0 == 0) goto L27
        L26:
            r1 = 1
        L27:
            r2.requestActiveUnlock(r3, r4, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.keyguard.KeyguardUpdateMonitor.requestActiveUnlock(com.android.keyguard.ActiveUnlockConfig$ActiveUnlockRequestOrigin, java.lang.String):void");
    }

    public final boolean isUnlockingWithBiometricAllowed(BiometricSourceType biometricSourceType) {
        int i = AnonymousClass23.$SwitchMap$android$hardware$biometrics$BiometricSourceType[biometricSourceType.ordinal()];
        if (i != 1) {
            if (i != 2 || getFaceAuthInteractor() == null) {
                return false;
            }
            getFaceAuthInteractor().isFaceAuthStrong();
            return isUnlockingWithBiometricAllowed();
        }
        isFingerprintClass3();
        return isUnlockingWithBiometricAllowed();
    }
}
