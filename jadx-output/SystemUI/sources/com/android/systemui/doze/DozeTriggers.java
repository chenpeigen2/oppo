package com.android.systemui.doze;

import android.R;
import android.annotation.Nullable;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.database.ContentObserver;
import android.hardware.Sensor;
import android.hardware.display.AmbientDisplayConfiguration;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Log;
import androidx.window.area.WindowAreaControllerImpl$RearDisplayPresentationSessionConsumer$$ExternalSyntheticOutline0;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.logging.InstanceId;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.biometrics.AuthController;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.dock.DockManager;
import com.android.systemui.doze.DozeHost;
import com.android.systemui.doze.DozeMachine;
import com.android.systemui.doze.DozeSensors;
import com.android.systemui.doze.DozeSensors.PluginSensor;
import com.android.systemui.doze.DozeSensors.TriggerSensor;
import com.android.systemui.keyguard.shared.model.HelpFingerprintAuthenticationStatus;
import com.android.systemui.log.SessionTracker;
import com.android.systemui.plugins.SensorManagerPlugin;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.statusbar.phone.DozeParameters;
import com.android.systemui.statusbar.phone.DozeServiceHost;
import com.android.systemui.statusbar.phone.DozeServiceHost$$ExternalSyntheticLambda2;
import com.android.systemui.statusbar.policy.DevicePostureController;
import com.android.systemui.statusbar.policy.DevicePostureControllerImpl;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import com.android.systemui.util.Assert;
import com.android.systemui.util.sensors.AsyncSensorManager;
import com.android.systemui.util.sensors.ProximityCheck;
import com.android.systemui.util.sensors.ProximitySensor;
import com.android.systemui.util.sensors.ProximitySensorImpl;
import com.android.systemui.util.settings.SecureSettings;
import com.android.systemui.util.wakelock.WakeLock;
import com.android.wm.shell.putt.OnePuttTransitionHandler;
import java.lang.invoke.VarHandle;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class DozeTriggers implements DozeMachine.Part {
    public static boolean sWakeDisplaySensorState;
    public final boolean mAllowPulseTriggers;
    public final AuthController mAuthController;
    public final BroadcastDispatcher mBroadcastDispatcher;
    public final TriggerReceiver mBroadcastReceiver = new TriggerReceiver();
    public final AmbientDisplayConfiguration mConfig;
    public final Context mContext;
    public final DockManager mDockManager;
    public final DozeHost mDozeHost;
    public final DozeLog mDozeLog;
    public final DozeParameters mDozeParameters;
    public final DozeSensors mDozeSensors;
    public final AnonymousClass2 mHostCallback;
    public boolean mInAod;
    public final KeyguardStateController mKeyguardStateController;
    public DozeMachine mMachine;
    public long mNotificationPulseTime;
    public final ProximityCheck mProxCheck;
    public final SelectedUserInteractor mSelectedUserInteractor;
    public final SessionTracker mSessionTracker;
    public final UiEventLogger mUiEventLogger;
    public final UserTracker.Callback mUserChangedCallback;
    public final UserTracker mUserTracker;
    public final WakeLock mWakeLock;
    public boolean mWantSensors;
    public boolean mWantTouchScreenSensors;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.doze.DozeTriggers$2, reason: invalid class name */
    public final class AnonymousClass2 implements DozeHost.Callback {
        public int mUdfpsHelpMessagesThisAodSession;
        public /* synthetic */ DozeTriggers this$0;

        @Override // com.android.systemui.doze.DozeHost.Callback
        public final void onFingerprintPulseWhileScreenOff(HelpFingerprintAuthenticationStatus helpFingerprintAuthenticationStatus) {
            int i = this.mUdfpsHelpMessagesThisAodSession + 1;
            this.mUdfpsHelpMessagesThisAodSession = i;
            DozeTriggers dozeTriggers = this.this$0;
            DozeLog dozeLog = dozeTriggers.mDozeLog;
            if (helpFingerprintAuthenticationStatus == null) {
                dozeLog.getClass();
            } else {
                dozeLog.mLogger.logFingerprintScreenOffPulseEvent(helpFingerprintAuthenticationStatus, i);
            }
            if (this.mUdfpsHelpMessagesThisAodSession >= 3) {
                dozeTriggers.requestPulse(14, true, null);
            } else {
                dozeTriggers.requestPulse(13, true, null);
            }
        }

        @Override // com.android.systemui.doze.DozeHost.Callback
        public final void onNotificationAlerted(DozeServiceHost$$ExternalSyntheticLambda2 dozeServiceHost$$ExternalSyntheticLambda2) {
            DozeTriggers dozeTriggers = this.this$0;
            DozeLog dozeLog = dozeTriggers.mDozeLog;
            if (DozeMachine.DEBUG) {
                Log.d("DozeTriggers", "requestNotificationPulse");
            }
            if (!DozeTriggers.sWakeDisplaySensorState) {
                Log.d("DozeTriggers", "Wake display false. Pulse denied.");
                dozeServiceHost$$ExternalSyntheticLambda2.run();
                dozeLog.tracePulseDropped("wakeDisplaySensor");
                return;
            }
            dozeTriggers.mNotificationPulseTime = SystemClock.elapsedRealtime();
            if (!dozeTriggers.mConfig.pulseOnNotificationEnabled(dozeTriggers.mSelectedUserInteractor.getSelectedUserId())) {
                dozeServiceHost$$ExternalSyntheticLambda2.run();
                dozeLog.tracePulseDropped("pulseOnNotificationsDisabled");
            } else if (((DozeServiceHost) dozeTriggers.mDozeHost).mAlwaysOnSuppressed) {
                dozeServiceHost$$ExternalSyntheticLambda2.run();
                dozeLog.tracePulseDropped("dozeSuppressed");
            } else {
                dozeTriggers.requestPulse(1, false, dozeServiceHost$$ExternalSyntheticLambda2);
                dozeLog.mLogger.logNotificationPulse();
                dozeLog.mNotificationPulseStats.mCount++;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @VisibleForTesting
    public enum DozingUpdateUiEvent implements UiEventLogger.UiEventEnum {
        DOZING_UPDATE_NOTIFICATION(OnePuttTransitionHandler.ANIM_SECOND_DURATION),
        DOZING_UPDATE_SIGMOTION(434),
        DOZING_UPDATE_SENSOR_PICKUP(435),
        DOZING_UPDATE_SENSOR_DOUBLE_TAP(436),
        DOZING_UPDATE_SENSOR_LONG_SQUEEZE(437),
        DOZING_UPDATE_DOCKING(438),
        DOZING_UPDATE_SENSOR_WAKEUP(439),
        DOZING_UPDATE_SENSOR_WAKE_LOCKSCREEN(440),
        DOZING_UPDATE_SENSOR_TAP(441),
        DOZING_UPDATE_AUTH_TRIGGERED(657),
        DOZING_UPDATE_QUICK_PICKUP(708),
        DOZING_UPDATE_WAKE_TIMEOUT(794),
        DOZING_UPDATE_MINMODE(2221);

        private final int mId;

        DozingUpdateUiEvent(int i) {
            this.mId = i;
        }

        public static DozingUpdateUiEvent fromReason(int i) {
            switch (i) {
                case 1:
                    return DOZING_UPDATE_NOTIFICATION;
                case 2:
                    return DOZING_UPDATE_SIGMOTION;
                case 3:
                    return DOZING_UPDATE_SENSOR_PICKUP;
                case 4:
                    return DOZING_UPDATE_SENSOR_DOUBLE_TAP;
                case 5:
                    return DOZING_UPDATE_SENSOR_LONG_SQUEEZE;
                case 6:
                    return DOZING_UPDATE_DOCKING;
                case 7:
                    return DOZING_UPDATE_SENSOR_WAKEUP;
                case 8:
                    return DOZING_UPDATE_SENSOR_WAKE_LOCKSCREEN;
                case 9:
                    return DOZING_UPDATE_SENSOR_TAP;
                case 10:
                case 13:
                    return DOZING_UPDATE_AUTH_TRIGGERED;
                case 11:
                    return DOZING_UPDATE_QUICK_PICKUP;
                case 12:
                default:
                    return null;
                case 14:
                    return DOZING_UPDATE_MINMODE;
            }
        }

        public int getId() {
            return this.mId;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class TriggerReceiver extends BroadcastReceiver {
        public boolean mRegistered;

        public TriggerReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            if ("com.android.systemui.doze.pulse".equals(intent.getAction())) {
                if (DozeMachine.DEBUG) {
                    Log.d("DozeTriggers", "Received pulse intent");
                }
                DozeTriggers dozeTriggers = DozeTriggers.this;
                boolean z = DozeTriggers.sWakeDisplaySensorState;
                dozeTriggers.requestPulse(0, false, null);
            }
        }
    }

    static {
        boolean z = DozeService.DEBUG;
        sWakeDisplaySensorState = true;
    }

    /* JADX WARN: Type inference failed for: r10v1, types: [com.android.systemui.doze.DozeSensors$1] */
    public DozeTriggers(Context context, DozeHost dozeHost, AmbientDisplayConfiguration ambientDisplayConfiguration, DozeParameters dozeParameters, AsyncSensorManager asyncSensorManager, WakeLock wakeLock, DockManager dockManager, ProximitySensor proximitySensor, ProximityCheck proximityCheck, DozeLog dozeLog, BroadcastDispatcher broadcastDispatcher, SecureSettings secureSettings, AuthController authController, UiEventLogger uiEventLogger, SessionTracker sessionTracker, KeyguardStateController keyguardStateController, DevicePostureController devicePostureController, UserTracker userTracker, SelectedUserInteractor selectedUserInteractor) throws Resources.NotFoundException {
        boolean z;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mUserChangedCallback = anonymousClass1;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        anonymousClass2.mUdfpsHelpMessagesThisAodSession = 0;
        VarHandle.storeStoreFence();
        this.mHostCallback = anonymousClass2;
        this.mContext = context;
        this.mDozeHost = dozeHost;
        this.mConfig = ambientDisplayConfiguration;
        this.mDozeParameters = dozeParameters;
        this.mWakeLock = wakeLock;
        this.mAllowPulseTriggers = true;
        this.mSessionTracker = sessionTracker;
        Resources resources = context.getResources();
        DozeTriggers$$ExternalSyntheticLambda1 dozeTriggers$$ExternalSyntheticLambda1 = new DozeTriggers$$ExternalSyntheticLambda1();
        dozeTriggers$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        DozeTriggers$$ExternalSyntheticLambda2 dozeTriggers$$ExternalSyntheticLambda2 = new DozeTriggers$$ExternalSyntheticLambda2(0);
        dozeTriggers$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        final DozeSensors dozeSensors = new DozeSensors();
        final Handler handler = new Handler();
        dozeSensors.mHandler = handler;
        dozeSensors.mSettingsObserver = new ContentObserver(handler) { // from class: com.android.systemui.doze.DozeSensors.1
            public AnonymousClass1(final Handler handler2) {
                super(handler2);
            }

            public final void onChange(boolean z2, Collection collection, int i, int i2) {
                if (i2 != DozeSensors.this.mSelectedUserInteractor.getSelectedUserId()) {
                    return;
                }
                for (TriggerSensor triggerSensor : DozeSensors.this.mTriggerSensors) {
                    triggerSensor.updateListening();
                }
            }
        };
        DozeSensors$$ExternalSyntheticLambda0 dozeSensors$$ExternalSyntheticLambda0 = new DozeSensors$$ExternalSyntheticLambda0();
        dozeSensors$$ExternalSyntheticLambda0.f$0 = dozeSensors;
        VarHandle.storeStoreFence();
        dozeSensors.mDevicePostureCallback = dozeSensors$$ExternalSyntheticLambda0;
        DozeSensors.AnonymousClass2 anonymousClass22 = new DozeSensors.AnonymousClass2();
        anonymousClass22.this$0 = dozeSensors;
        VarHandle.storeStoreFence();
        dozeSensors.mSensorManager = asyncSensorManager;
        dozeSensors.mConfig = ambientDisplayConfiguration;
        dozeSensors.mWakeLock = wakeLock;
        dozeSensors.mProxCallback = dozeTriggers$$ExternalSyntheticLambda2;
        dozeSensors.mSecureSettings = secureSettings;
        dozeSensors.mSensorCallback = dozeTriggers$$ExternalSyntheticLambda1;
        dozeSensors.mDozeLog = dozeLog;
        dozeSensors.mProximitySensor = proximitySensor;
        proximitySensor.setTag("DozeSensors");
        dozeSensors.mListeningProxSensors = !dozeParameters.getSelectivelyRegisterSensorsUsingProx();
        dozeSensors.mSelectedUserInteractor = selectedUserInteractor;
        dozeSensors.mScreenOffUdfpsEnabled = ambientDisplayConfiguration.screenOffUdfpsEnabled(selectedUserInteractor.getSelectedUserId());
        dozeSensors.mDevicePostureController = devicePostureController;
        dozeSensors.mDevicePosture = devicePostureController.getDevicePosture();
        dozeSensors.mAuthController = authController;
        dozeSensors.mUdfpsEnrolled = authController.isUdfpsEnrolled(selectedUserInteractor.getSelectedUserId());
        dozeSensors.mOpticalUdfpsEnrolled = authController.isOpticalUdfpsEnrolled(selectedUserInteractor.getSelectedUserId());
        authController.addCallback(anonymousClass22);
        DozeSensors.TriggerSensor triggerSensor = new DozeSensors.TriggerSensor(dozeSensors, asyncSensorManager.getDefaultSensor(17), null, dozeParameters.getPulseOnSigMotion(), 2, false, false);
        DozeSensors.TriggerSensor triggerSensor2 = new DozeSensors.TriggerSensor(dozeSensors, asyncSensorManager.getDefaultSensor(25), "doze_pulse_on_pick_up", resources.getBoolean(R.bool.config_enableContextSyncInCall), ambientDisplayConfiguration.dozePickupSensorAvailable(), 3, false, false, false, true);
        DozeSensors.TriggerSensor triggerSensor3 = new DozeSensors.TriggerSensor(dozeSensors, DozeSensors.findSensor(asyncSensorManager, ambientDisplayConfiguration.doubleTapSensorType(), null), "doze_pulse_on_double_tap", true, 4, dozeParameters.mResources.getBoolean(com.android.systemui.R.bool.doze_double_tap_reports_touch_coordinates), true);
        String[] strArrTapSensorTypeMapping = ambientDisplayConfiguration.tapSensorTypeMapping();
        Sensor[] sensorArr = new Sensor[5];
        HashMap map = new HashMap();
        for (int i = 0; i < strArrTapSensorTypeMapping.length; i++) {
            String str = strArrTapSensorTypeMapping[i];
            if (!map.containsKey(str)) {
                map.put(str, DozeSensors.findSensor(dozeSensors.mSensorManager, str, null));
            }
            sensorArr[i] = (Sensor) map.get(str);
        }
        int i2 = dozeSensors.mDevicePosture;
        int[] intArray = dozeParameters.mResources.getIntArray(com.android.systemui.R.array.doze_single_tap_uses_prox_posture_mapping);
        boolean z2 = dozeParameters.mResources.getBoolean(com.android.systemui.R.bool.doze_single_tap_uses_prox);
        if (i2 < intArray.length) {
            z = intArray[i2] != 0;
        } else {
            WindowAreaControllerImpl$RearDisplayPresentationSessionConsumer$$ExternalSyntheticOutline0.m(i2, "Unsupported doze posture ", "DozeParameters");
            z = z2;
        }
        dozeSensors.mTriggerSensors = new DozeSensors.TriggerSensor[]{triggerSensor, triggerSensor2, triggerSensor3, dozeSensors.new TriggerSensor(sensorArr, "doze_tap_gesture", true, true, 9, true, true, z, false, dozeSensors.mDevicePosture), new DozeSensors.TriggerSensor(dozeSensors, DozeSensors.findSensor(dozeSensors.mSensorManager, ambientDisplayConfiguration.longPressSensorType(), null), "doze_pulse_on_long_press", false, true, 5, true, true, dozeParameters.mResources.getBoolean(com.android.systemui.R.bool.doze_long_press_uses_prox), true), new DozeSensors.TriggerSensor(dozeSensors, DozeSensors.findSensor(dozeSensors.mSensorManager, ambientDisplayConfiguration.udfpsLongPressSensorType(), null), "doze_pulse_on_auth", true, dozeSensors.mUdfpsEnrolled && (dozeSensors.mConfig.alwaysOnEnabled(dozeSensors.mSelectedUserInteractor.getSelectedUserId()) || dozeSensors.mScreenOffUdfpsEnabled), 10, true, true, dozeParameters.mResources.getBoolean(com.android.systemui.R.bool.doze_long_press_uses_prox), false), dozeSensors.new PluginSensor(new SensorManagerPlugin.Sensor(2), "doze_wake_display_gesture", dozeSensors.mConfig.wakeScreenGestureAvailable() && dozeSensors.mConfig.alwaysOnEnabled(dozeSensors.mSelectedUserInteractor.getSelectedUserId()), 7, 0L), dozeSensors.new PluginSensor(new SensorManagerPlugin.Sensor(1), "doze_wake_screen_gesture", dozeSensors.mConfig.wakeScreenGestureAvailable(), 8, dozeSensors.mConfig.getWakeLockScreenDebounce()), new DozeSensors.TriggerSensor(dozeSensors, DozeSensors.findSensor(dozeSensors.mSensorManager, ambientDisplayConfiguration.quickPickupSensorType(), null), "doze_quick_pickup_gesture", true, dozeSensors.mOpticalUdfpsEnrolled && dozeSensors.mConfig.quickPickupSensorEnabled(dozeSensors.mSelectedUserInteractor.getSelectedUserId()), 11, false, false, false, true)};
        dozeSensors.setProxListening(false);
        ProximitySensor proximitySensor2 = dozeSensors.mProximitySensor;
        DozeSensors$$ExternalSyntheticLambda1 dozeSensors$$ExternalSyntheticLambda1 = new DozeSensors$$ExternalSyntheticLambda1();
        dozeSensors$$ExternalSyntheticLambda1.f$0 = dozeSensors;
        VarHandle.storeStoreFence();
        proximitySensor2.register(dozeSensors$$ExternalSyntheticLambda1);
        ((DevicePostureControllerImpl) dozeSensors.mDevicePostureController).addCallback(dozeSensors.mDevicePostureCallback);
        VarHandle.storeStoreFence();
        this.mDozeSensors = dozeSensors;
        this.mDockManager = dockManager;
        this.mProxCheck = proximityCheck;
        this.mDozeLog = dozeLog;
        this.mBroadcastDispatcher = broadcastDispatcher;
        this.mUiEventLogger = uiEventLogger;
        this.mKeyguardStateController = keyguardStateController;
        this.mUserTracker = userTracker;
        this.mSelectedUserInteractor = selectedUserInteractor;
    }

    public static boolean canPulse(boolean z, DozeMachine.State state) {
        return state == DozeMachine.State.DOZE || state == DozeMachine.State.DOZE_AOD || state == DozeMachine.State.DOZE_AOD_DOCKED || state == DozeMachine.State.DOZE_AOD_MINMODE || ((state == DozeMachine.State.DOZE_AOD_PAUSED || state == DozeMachine.State.DOZE_AOD_PAUSING) && z);
    }

    @Nullable
    private InstanceId getKeyguardSessionId() {
        return this.mSessionTracker.getSessionId(1);
    }

    public static void runIfNotNull(Runnable runnable) {
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void gentleWakeUp(int i) {
        Optional optionalOfNullable = Optional.ofNullable(DozingUpdateUiEvent.fromReason(i));
        DozeTriggers$$ExternalSyntheticLambda2 dozeTriggers$$ExternalSyntheticLambda2 = new DozeTriggers$$ExternalSyntheticLambda2(2);
        dozeTriggers$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        optionalOfNullable.ifPresent(dozeTriggers$$ExternalSyntheticLambda2);
        if (this.mDozeParameters.getDisplayNeedsBlanking()) {
            this.mDozeHost.setAodDimmingScrim(1.0f);
        }
        this.mMachine.mDozeService.requestWakeUp(i);
    }

    @VisibleForTesting
    public void onSensor(int i, float f, float f2, float[] fArr) {
        boolean z = i == 4;
        boolean z2 = i == 9;
        boolean z3 = i == 3;
        boolean z4 = i == 5;
        boolean z5 = i == 7;
        boolean z6 = i == 8;
        boolean z7 = i == 10;
        boolean z8 = i == 11;
        boolean z9 = z8 || ((z5 || z6) && fArr != null && fArr.length > 0 && fArr[0] != 0.0f);
        if (z5) {
            onWakeScreen(z9, this.mMachine.getState(), i);
        } else if (z4) {
            requestPulse(i, true, null);
        } else if (!z6 && !z8) {
            DozeTriggers$$ExternalSyntheticLambda0 dozeTriggers$$ExternalSyntheticLambda0 = new DozeTriggers$$ExternalSyntheticLambda0();
            dozeTriggers$$ExternalSyntheticLambda0.f$0 = this;
            dozeTriggers$$ExternalSyntheticLambda0.f$1 = i;
            dozeTriggers$$ExternalSyntheticLambda0.f$2 = z;
            dozeTriggers$$ExternalSyntheticLambda0.f$3 = z2;
            dozeTriggers$$ExternalSyntheticLambda0.f$4 = f;
            dozeTriggers$$ExternalSyntheticLambda0.f$5 = f2;
            dozeTriggers$$ExternalSyntheticLambda0.f$6 = z3;
            dozeTriggers$$ExternalSyntheticLambda0.f$7 = z7;
            VarHandle.storeStoreFence();
            proximityCheckThenCall(dozeTriggers$$ExternalSyntheticLambda0, true, i);
        } else if (z9) {
            requestPulse(i, true, null);
        }
        if (!z3 || ((KeyguardStateControllerImpl) this.mKeyguardStateController).mOccluded) {
            return;
        }
        boolean z10 = SystemClock.elapsedRealtime() - this.mNotificationPulseTime < ((long) this.mDozeParameters.getPickupVibrationThreshold());
        DozeLog dozeLog = this.mDozeLog;
        dozeLog.mLogger.logPickupWakeup(z10);
        (z10 ? dozeLog.mPickupPulseNearVibrationStats : dozeLog.mPickupPulseNotNearVibrationStats).mCount++;
    }

    public final void onWakeScreen(boolean z, DozeMachine.State state, int i) {
        this.mDozeLog.mLogger.logWakeDisplay(i, z);
        sWakeDisplaySensorState = z;
        if (z) {
            DozeTriggers$$ExternalSyntheticLambda5 dozeTriggers$$ExternalSyntheticLambda5 = new DozeTriggers$$ExternalSyntheticLambda5();
            dozeTriggers$$ExternalSyntheticLambda5.f$0 = this;
            dozeTriggers$$ExternalSyntheticLambda5.f$1 = state;
            dozeTriggers$$ExternalSyntheticLambda5.f$2 = i;
            VarHandle.storeStoreFence();
            proximityCheckThenCall(dozeTriggers$$ExternalSyntheticLambda5, false, i);
            return;
        }
        boolean z2 = state == DozeMachine.State.DOZE_AOD_PAUSED;
        if (state == DozeMachine.State.DOZE_AOD_PAUSING || z2) {
            return;
        }
        this.mMachine.requestState(DozeMachine.State.DOZE);
        this.mUiEventLogger.log(DozingUpdateUiEvent.DOZING_UPDATE_WAKE_TIMEOUT);
    }

    public final void proximityCheckThenCall(Consumer consumer, boolean z, int i) {
        Boolean boolIsNear = ((ProximitySensorImpl) this.mDozeSensors.mProximitySensor).isNear();
        if (z) {
            consumer.accept(null);
            return;
        }
        if (boolIsNear != null) {
            consumer.accept(boolIsNear);
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        DozeTriggers$$ExternalSyntheticLambda6 dozeTriggers$$ExternalSyntheticLambda6 = new DozeTriggers$$ExternalSyntheticLambda6();
        dozeTriggers$$ExternalSyntheticLambda6.f$0 = this;
        dozeTriggers$$ExternalSyntheticLambda6.f$1 = jUptimeMillis;
        dozeTriggers$$ExternalSyntheticLambda6.f$2 = i;
        dozeTriggers$$ExternalSyntheticLambda6.f$3 = consumer;
        VarHandle.storeStoreFence();
        ProximityCheck proximityCheck = this.mProxCheck;
        if (((ProximitySensorImpl) proximityCheck.mSensor).mPrimaryThresholdSensor.isLoaded()) {
            proximityCheck.mCallbacks.add(dozeTriggers$$ExternalSyntheticLambda6);
            if (!proximityCheck.mRegistered.getAndSet(true)) {
                proximityCheck.mSensor.register(proximityCheck.mListener);
                proximityCheck.mDelayableExecutor.executeDelayed(proximityCheck, 500L);
            }
        } else {
            dozeTriggers$$ExternalSyntheticLambda6.accept(null);
        }
        this.mWakeLock.acquire("DozeTriggers");
    }

    public final void registerCallbacks$3() {
        TriggerReceiver triggerReceiver = this.mBroadcastReceiver;
        if (!triggerReceiver.mRegistered) {
            this.mBroadcastDispatcher.registerReceiver(triggerReceiver, new IntentFilter("com.android.systemui.doze.pulse"));
            triggerReceiver.mRegistered = true;
        }
        this.mDockManager.getClass();
        DozeServiceHost dozeServiceHost = (DozeServiceHost) this.mDozeHost;
        dozeServiceHost.getClass();
        Assert.isMainThread();
        dozeServiceHost.mCallbacks.addIfAbsent(this.mHostCallback);
        this.mUserTracker.addCallback(this.mUserChangedCallback, this.mContext.getMainExecutor());
    }

    public final void requestPulse(int i, boolean z, DozeServiceHost$$ExternalSyntheticLambda2 dozeServiceHost$$ExternalSyntheticLambda2) {
        Assert.isMainThread();
        DozeHost dozeHost = this.mDozeHost;
        DozeServiceHost dozeServiceHost = (DozeServiceHost) dozeHost;
        dozeServiceHost.extendPulse(i);
        DozeMachine.State state = this.mMachine.getState();
        DozeMachine.State state2 = DozeMachine.State.DOZE_PULSING_WITHOUT_UI;
        DozeMachine.State state3 = DozeMachine.State.DOZE_PULSING_AUTH_UI;
        int i2 = 1;
        boolean z2 = state == state2 || state == state3;
        DozeMachine.State state4 = DozeMachine.State.DOZE_PULSING;
        boolean z3 = state == state4 || z2;
        if (z3 && i == 8) {
            this.mMachine.requestState(DozeMachine.State.DOZE_PULSING_BRIGHT);
            return;
        }
        if (state == state4 && i == 1) {
            return;
        }
        if (z3 && (i == 11 || i == 10)) {
            return;
        }
        if ((state == state3 || state == state4) && i == 13) {
            return;
        }
        if (state == state4 && i == 14) {
            return;
        }
        if (z2) {
            DozeMachine dozeMachine = this.mMachine;
            if (i == 13) {
                dozeMachine.requestState(state3);
                return;
            } else {
                dozeMachine.requestState(state4);
                return;
            }
        }
        boolean z4 = this.mAllowPulseTriggers;
        if (!z4 || dozeServiceHost.mPulsePending || !canPulse(z, state)) {
            DozeLog dozeLog = this.mDozeLog;
            if (!z4) {
                dozeLog.tracePulseDropped("requestPulse - !mAllowPulseTriggers");
            } else if (dozeServiceHost.mPulsePending) {
                dozeLog.tracePulseDropped("requestPulse - pulsePending");
            } else if (!canPulse(z, state)) {
                dozeLog.mLogger.logPulseDropped("requestPulse - dozeState cannot pulse", state);
            }
            runIfNotNull(dozeServiceHost$$ExternalSyntheticLambda2);
            return;
        }
        dozeHost.setPulsePending(true);
        DozeTriggers$$ExternalSyntheticLambda3 dozeTriggers$$ExternalSyntheticLambda3 = new DozeTriggers$$ExternalSyntheticLambda3();
        dozeTriggers$$ExternalSyntheticLambda3.f$0 = this;
        dozeTriggers$$ExternalSyntheticLambda3.f$1 = dozeServiceHost$$ExternalSyntheticLambda2;
        dozeTriggers$$ExternalSyntheticLambda3.f$2 = state;
        dozeTriggers$$ExternalSyntheticLambda3.f$3 = z;
        dozeTriggers$$ExternalSyntheticLambda3.f$4 = i;
        VarHandle.storeStoreFence();
        proximityCheckThenCall(dozeTriggers$$ExternalSyntheticLambda3, !this.mDozeParameters.getProxCheckBeforePulse() || z, i);
        Optional optionalOfNullable = Optional.ofNullable(DozingUpdateUiEvent.fromReason(i));
        DozeTriggers$$ExternalSyntheticLambda2 dozeTriggers$$ExternalSyntheticLambda2 = new DozeTriggers$$ExternalSyntheticLambda2(i2);
        dozeTriggers$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        optionalOfNullable.ifPresent(dozeTriggers$$ExternalSyntheticLambda2);
    }

    @Override // com.android.systemui.doze.DozeMachine.Part
    public void setDozeMachine(DozeMachine dozeMachine) {
        this.mMachine = dozeMachine;
    }

    @Override // com.android.systemui.doze.DozeMachine.Part
    public final void transitionTo(DozeMachine.State state, DozeMachine.State state2) {
        if (state == DozeMachine.State.DOZE_SUSPEND_TRIGGERS && state2 != DozeMachine.State.FINISH && state2 != DozeMachine.State.UNINITIALIZED) {
            registerCallbacks$3();
        }
        int iOrdinal = state2.ordinal();
        DozeSensors dozeSensors = this.mDozeSensors;
        switch (iOrdinal) {
            case 1:
                sWakeDisplaySensorState = true;
                registerCallbacks$3();
                dozeSensors.getClass();
                dozeSensors.mDebounceFrom = SystemClock.uptimeMillis();
                break;
            case 2:
                this.mWantSensors = true;
                this.mWantTouchScreenSensors = true;
                this.mInAod = false;
                break;
            case 3:
            case 11:
                TriggerReceiver triggerReceiver = this.mBroadcastReceiver;
                if (triggerReceiver.mRegistered) {
                    this.mBroadcastDispatcher.unregisterReceiver(triggerReceiver);
                    triggerReceiver.mRegistered = false;
                }
                DozeServiceHost dozeServiceHost = (DozeServiceHost) this.mDozeHost;
                dozeServiceHost.getClass();
                Assert.isMainThread();
                dozeServiceHost.mCallbacks.remove(this.mHostCallback);
                this.mDockManager.getClass();
                this.mUserTracker.removeCallback(this.mUserChangedCallback);
                dozeSensors.setListening(false, false, false);
                dozeSensors.setProxListening(false);
                this.mWantSensors = false;
                this.mWantTouchScreenSensors = false;
                this.mInAod = false;
                break;
            case 4:
                this.mWantSensors = true;
                this.mWantTouchScreenSensors = true;
                this.mInAod = true;
                if (!sWakeDisplaySensorState) {
                    onWakeScreen(false, state2, 7);
                    break;
                }
                break;
            case 6:
            case 7:
            case 8:
            case 9:
                this.mWantTouchScreenSensors = false;
                break;
            case 10:
                dozeSensors.getClass();
                dozeSensors.mDebounceFrom = SystemClock.uptimeMillis();
                break;
            case 14:
                this.mWantTouchScreenSensors = false;
                break;
            case 15:
                this.mWantTouchScreenSensors = false;
                break;
        }
        dozeSensors.setListening(this.mWantSensors, this.mWantTouchScreenSensors, this.mInAod);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.doze.DozeTriggers$1, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass1 implements UserTracker.Callback {
        public /* synthetic */ DozeTriggers this$0;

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
            for (DozeSensors.TriggerSensor triggerSensor : this.this$0.mDozeSensors.mTriggerSensors) {
                triggerSensor.updateListening();
            }
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public /* bridge */ /* synthetic */ void onUserChanging(int i, Context context) {
            super.onUserChanging(i, context);
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public /* bridge */ /* synthetic */ void onUserChanging(int i, Context context, Runnable runnable) {
            super.onUserChanging(i, context, runnable);
        }
    }
}
