package com.android.systemui.doze;

import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.hardware.TriggerEvent;
import android.hardware.TriggerEventListener;
import android.hardware.display.AmbientDisplayConfiguration;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import com.android.internal.logging.UiEventLogger;
import com.android.internal.logging.UiEventLoggerImpl;
import com.android.systemui.biometrics.AuthController;
import com.android.systemui.plugins.SensorManagerPlugin;
import com.android.systemui.statusbar.policy.DevicePostureController;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import com.android.systemui.util.sensors.AsyncSensorManager;
import com.android.systemui.util.sensors.AsyncSensorManager$$ExternalSyntheticLambda7;
import com.android.systemui.util.sensors.ProximitySensor;
import com.android.systemui.util.sensors.ProximitySensorImpl;
import com.android.systemui.util.settings.SecureSettings;
import com.android.systemui.util.wakelock.WakeLock;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import java.util.Objects;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DozeSensors {
    public static final UiEventLogger UI_EVENT_LOGGER = new UiEventLoggerImpl();
    public AuthController mAuthController;
    public AnonymousClass2 mAuthControllerCallback;
    public AmbientDisplayConfiguration mConfig;
    public long mDebounceFrom;
    public int mDevicePosture;
    public DozeSensors$$ExternalSyntheticLambda0 mDevicePostureCallback;
    public DevicePostureController mDevicePostureController;
    public DozeLog mDozeLog;
    public Handler mHandler;
    public boolean mListening;
    public boolean mListeningAodOnlySensors;
    public boolean mListeningProxSensors;
    public boolean mListeningTouchScreenSensors;
    public boolean mOpticalUdfpsEnrolled;
    public DozeTriggers$$ExternalSyntheticLambda2 mProxCallback;
    public ProximitySensor mProximitySensor;
    public boolean mScreenOffUdfpsEnabled;
    public SecureSettings mSecureSettings;
    public SelectedUserInteractor mSelectedUserInteractor;
    public DozeTriggers$$ExternalSyntheticLambda1 mSensorCallback;
    public AsyncSensorManager mSensorManager;
    public boolean mSettingRegistered;
    public AnonymousClass1 mSettingsObserver;
    protected TriggerSensor[] mTriggerSensors;
    public boolean mUdfpsEnrolled;
    public WakeLock mWakeLock;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.doze.DozeSensors$2, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass2 implements AuthController.Callback {
        public /* synthetic */ DozeSensors this$0;

        @Override // com.android.systemui.biometrics.AuthController.Callback
        public final void onAllAuthenticatorsRegistered(int i) {
            if (i == 2) {
                updateUdfpsEnrolled();
            }
        }

        @Override // com.android.systemui.biometrics.AuthController.Callback
        public final void onEnrollmentsChanged(int i) {
            if (i == 2) {
                updateUdfpsEnrolled();
            }
        }

        public final void updateUdfpsEnrolled() {
            DozeSensors dozeSensors = this.this$0;
            SelectedUserInteractor selectedUserInteractor = dozeSensors.mSelectedUserInteractor;
            int selectedUserId = selectedUserInteractor.getSelectedUserId();
            AuthController authController = dozeSensors.mAuthController;
            dozeSensors.mUdfpsEnrolled = authController.isUdfpsEnrolled(selectedUserId);
            dozeSensors.mOpticalUdfpsEnrolled = authController.isOpticalUdfpsEnrolled(selectedUserId);
            for (TriggerSensor triggerSensor : dozeSensors.mTriggerSensors) {
                int i = triggerSensor.mPulseReason;
                if (11 == i) {
                    triggerSensor.setConfigured(dozeSensors.mOpticalUdfpsEnrolled && dozeSensors.mConfig.quickPickupSensorEnabled(selectedUserInteractor.getSelectedUserId()));
                } else if (10 == i) {
                    if (!dozeSensors.mUdfpsEnrolled || (!dozeSensors.mConfig.alwaysOnEnabled(selectedUserInteractor.getSelectedUserId()) && !dozeSensors.mScreenOffUdfpsEnabled)) {
                        z = false;
                    }
                    triggerSensor.setConfigured(z);
                }
            }
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class DozeSensorsUiEvent implements UiEventLogger.UiEventEnum {
        public static final /* synthetic */ DozeSensorsUiEvent[] $VALUES;
        public static final DozeSensorsUiEvent ACTION_AMBIENT_GESTURE_PICKUP;
        private final int mId = 459;

        static {
            DozeSensorsUiEvent dozeSensorsUiEvent = new DozeSensorsUiEvent();
            ACTION_AMBIENT_GESTURE_PICKUP = dozeSensorsUiEvent;
            $VALUES = new DozeSensorsUiEvent[]{dozeSensorsUiEvent};
        }

        public static DozeSensorsUiEvent valueOf(String str) {
            return (DozeSensorsUiEvent) Enum.valueOf(DozeSensorsUiEvent.class, str);
        }

        public static DozeSensorsUiEvent[] values() {
            return (DozeSensorsUiEvent[]) $VALUES.clone();
        }

        public int getId() {
            return this.mId;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    class PluginSensor extends TriggerSensor implements SensorManagerPlugin.SensorEventListener {
        public static final /* synthetic */ int $r8$clinit = 0;
        public final long mDebounce;
        public final SensorManagerPlugin.Sensor mPluginSensor;

        public PluginSensor(SensorManagerPlugin.Sensor sensor, String str, boolean z, int i, long j) {
            super(DozeSensors.this, null, str, z, i, false, false);
            this.mPluginSensor = sensor;
            this.mDebounce = j;
        }

        @Override // com.android.systemui.plugins.SensorManagerPlugin.SensorEventListener
        public final void onSensorChanged(SensorManagerPlugin.SensorEvent sensorEvent) {
            DozeLog dozeLog = DozeSensors.this.mDozeLog;
            dozeLog.mLogger.logSensorTriggered(this.mPulseReason);
            DozeSensors dozeSensors = DozeSensors.this;
            Handler handler = dozeSensors.mHandler;
            WakeLock wakeLock = dozeSensors.mWakeLock;
            DozeSensors$PluginSensor$$ExternalSyntheticLambda0 dozeSensors$PluginSensor$$ExternalSyntheticLambda0 = new DozeSensors$PluginSensor$$ExternalSyntheticLambda0();
            dozeSensors$PluginSensor$$ExternalSyntheticLambda0.f$0 = this;
            dozeSensors$PluginSensor$$ExternalSyntheticLambda0.f$1 = sensorEvent;
            VarHandle.storeStoreFence();
            handler.post(wakeLock.wrap(dozeSensors$PluginSensor$$ExternalSyntheticLambda0));
        }

        @Override // com.android.systemui.doze.DozeSensors.TriggerSensor
        public final String toString() {
            return "{mRegistered=" + this.mRegistered + ", mRequested=" + this.mRequested + ", mDisabled=" + this.mDisabled + ", mConfigured=" + this.mConfigured + ", mIgnoresSetting=false, mSensor=" + this.mPluginSensor + "}";
        }

        @Override // com.android.systemui.doze.DozeSensors.TriggerSensor
        public final void updateListening() {
            if (this.mConfigured) {
                AsyncSensorManager asyncSensorManager = DozeSensors.this.mSensorManager;
                if (!this.mRequested || this.mDisabled || !enabledBySetting() || this.mRegistered) {
                    if (this.mRegistered) {
                        SensorManagerPlugin.Sensor sensor = this.mPluginSensor;
                        ExecutorImpl executorImpl = asyncSensorManager.mExecutor;
                        AsyncSensorManager$$ExternalSyntheticLambda7 asyncSensorManager$$ExternalSyntheticLambda7 = new AsyncSensorManager$$ExternalSyntheticLambda7(0);
                        asyncSensorManager$$ExternalSyntheticLambda7.f$0 = asyncSensorManager;
                        asyncSensorManager$$ExternalSyntheticLambda7.f$1 = sensor;
                        asyncSensorManager$$ExternalSyntheticLambda7.f$2 = this;
                        VarHandle.storeStoreFence();
                        executorImpl.execute(asyncSensorManager$$ExternalSyntheticLambda7);
                        this.mRegistered = false;
                        DozeSensors.this.mDozeLog.mLogger.log("unregister plugin sensor");
                        return;
                    }
                    return;
                }
                SensorManagerPlugin.Sensor sensor2 = this.mPluginSensor;
                if (asyncSensorManager.mPlugins.isEmpty()) {
                    Log.w("AsyncSensorManager", "No plugins registered");
                } else {
                    ExecutorImpl executorImpl2 = asyncSensorManager.mExecutor;
                    AsyncSensorManager$$ExternalSyntheticLambda7 asyncSensorManager$$ExternalSyntheticLambda72 = new AsyncSensorManager$$ExternalSyntheticLambda7(1);
                    asyncSensorManager$$ExternalSyntheticLambda72.f$0 = asyncSensorManager;
                    asyncSensorManager$$ExternalSyntheticLambda72.f$1 = sensor2;
                    asyncSensorManager$$ExternalSyntheticLambda72.f$2 = this;
                    VarHandle.storeStoreFence();
                    executorImpl2.execute(asyncSensorManager$$ExternalSyntheticLambda72);
                }
                this.mRegistered = true;
                DozeSensors.this.mDozeLog.mLogger.log("register plugin sensor");
            }
        }
    }

    public static Sensor findSensor(SensorManager sensorManager, String str, String str2) {
        boolean zIsEmpty = TextUtils.isEmpty(str2);
        boolean zIsEmpty2 = TextUtils.isEmpty(str);
        if (zIsEmpty && zIsEmpty2) {
            return null;
        }
        for (Sensor sensor : sensorManager.getSensorList(-1)) {
            if (zIsEmpty || str2.equals(sensor.getName())) {
                if (zIsEmpty2 || str.equals(sensor.getStringType())) {
                    return sensor;
                }
            }
        }
        return null;
    }

    public final void setListening(boolean z, boolean z2, boolean z3) {
        if (this.mListening == z && this.mListeningTouchScreenSensors == z2 && this.mListeningAodOnlySensors == z3) {
            return;
        }
        this.mListening = z;
        this.mListeningTouchScreenSensors = z2;
        this.mListeningAodOnlySensors = z3;
        SelectedUserInteractor selectedUserInteractor = this.mSelectedUserInteractor;
        boolean z4 = false;
        for (TriggerSensor triggerSensor : this.mTriggerSensors) {
            boolean z5 = this.mListening && (!triggerSensor.mRequiresTouchscreen || this.mListeningTouchScreenSensors) && (!triggerSensor.mRequiresProx || this.mListeningProxSensors);
            if (!this.mListeningAodOnlySensors && "doze_pulse_on_auth".equals(triggerSensor.mSetting) && this.mConfig.alwaysOnEnabled(selectedUserInteractor.getSelectedUserId()) && !this.mConfig.screenOffUdfpsEnabled(selectedUserInteractor.getSelectedUserId())) {
                z5 = false;
            }
            triggerSensor.setListening(z5);
            if (z5) {
                z4 = true;
            }
        }
        if (!z4) {
            this.mSecureSettings.unregisterContentObserverAsync(this.mSettingsObserver);
        } else if (!this.mSettingRegistered) {
            for (TriggerSensor triggerSensor2 : this.mTriggerSensors) {
                if (triggerSensor2.mConfigured && !TextUtils.isEmpty(triggerSensor2.mSetting)) {
                    DozeSensors dozeSensors = DozeSensors.this;
                    dozeSensors.mSecureSettings.registerContentObserverForUserAsync(triggerSensor2.mSetting, dozeSensors.mSettingsObserver, -1);
                }
            }
        }
        this.mSettingRegistered = z4;
    }

    public void setProxListening(boolean z) {
        ProximitySensorImpl proximitySensorImpl = (ProximitySensorImpl) this.mProximitySensor;
        if (proximitySensorImpl.mRegistered && z) {
            proximitySensorImpl.alertListeners();
        } else if (z) {
            proximitySensorImpl.resume();
        } else {
            proximitySensorImpl.pause();
        }
    }

    public void setTouchscreenSensorsListening(boolean z) {
        for (TriggerSensor triggerSensor : this.mTriggerSensors) {
            if (triggerSensor.mRequiresTouchscreen) {
                triggerSensor.setListening(z);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    class TriggerSensor extends TriggerEventListener {
        public static final /* synthetic */ int $r8$clinit = 0;
        public boolean mConfigured;
        public boolean mDisabled;
        public final boolean mImmediatelyReRegister;
        public int mPosture;
        public final int mPulseReason;
        public boolean mRegistered;
        public final boolean mReportsTouchCoordinates;
        public boolean mRequested;
        public final boolean mRequiresProx;
        public final boolean mRequiresTouchscreen;
        public final Sensor[] mSensors;
        public final String mSetting;
        public final boolean mSettingDefault;

        public TriggerSensor(DozeSensors dozeSensors, Sensor sensor, String str, boolean z, boolean z2, int i, boolean z3, boolean z4, boolean z5, boolean z6) {
            this(new Sensor[]{sensor}, str, z, z2, i, z3, z4, z5, z6, 0);
        }

        public final boolean enabledBySetting() {
            DozeSensors dozeSensors = DozeSensors.this;
            if (!dozeSensors.mConfig.enabled(dozeSensors.mSelectedUserInteractor.getSelectedUserId())) {
                return false;
            }
            if (TextUtils.isEmpty(this.mSetting)) {
                return true;
            }
            DozeSensors dozeSensors2 = DozeSensors.this;
            return dozeSensors2.mSecureSettings.getIntForUser(this.mSetting, this.mSettingDefault ? 1 : 0, dozeSensors2.mSelectedUserInteractor.getSelectedUserId()) != 0;
        }

        @Override // android.hardware.TriggerEventListener
        public final void onTrigger(TriggerEvent triggerEvent) {
            Sensor sensor = this.mSensors[this.mPosture];
            DozeLog dozeLog = DozeSensors.this.mDozeLog;
            dozeLog.mLogger.logSensorTriggered(this.mPulseReason);
            DozeSensors dozeSensors = DozeSensors.this;
            Handler handler = dozeSensors.mHandler;
            WakeLock wakeLock = dozeSensors.mWakeLock;
            DozeSensors$TriggerSensor$$ExternalSyntheticLambda0 dozeSensors$TriggerSensor$$ExternalSyntheticLambda0 = new DozeSensors$TriggerSensor$$ExternalSyntheticLambda0();
            dozeSensors$TriggerSensor$$ExternalSyntheticLambda0.f$0 = this;
            dozeSensors$TriggerSensor$$ExternalSyntheticLambda0.f$1 = sensor;
            dozeSensors$TriggerSensor$$ExternalSyntheticLambda0.f$2 = triggerEvent;
            VarHandle.storeStoreFence();
            handler.post(wakeLock.wrap(dozeSensors$TriggerSensor$$ExternalSyntheticLambda0));
        }

        public void setConfigured(boolean z) {
            if (this.mConfigured == z) {
                return;
            }
            this.mConfigured = z;
            updateListening();
        }

        public void setDisabled(boolean z) {
            if (this.mDisabled == z) {
                return;
            }
            this.mDisabled = z;
            updateListening();
        }

        public void setListening(boolean z) {
            if (this.mRequested == z) {
                return;
            }
            this.mRequested = z;
            updateListening();
        }

        public boolean setPosture(int i) {
            int i2 = this.mPosture;
            if (i2 != i) {
                Sensor[] sensorArr = this.mSensors;
                if (sensorArr.length >= 2 && i < sensorArr.length) {
                    Sensor sensor = sensorArr[i2];
                    Sensor sensor2 = sensorArr[i];
                    if (Objects.equals(sensor, sensor2)) {
                        this.mPosture = i;
                        return false;
                    }
                    if (this.mRegistered) {
                        DozeSensors.this.mDozeLog.mLogger.logSensorUnregisterAttempt(sensor.toString(), DozeSensors.this.mSensorManager.cancelTriggerSensor(this, sensor), "posture changed");
                        this.mRegistered = false;
                    }
                    this.mPosture = i;
                    updateListening();
                    DozeLog dozeLog = DozeSensors.this.mDozeLog;
                    dozeLog.mLogger.logPostureChanged(this.mPosture, "DozeSensors swap {" + sensor + "} => {" + sensor2 + "}, mRegistered=" + this.mRegistered);
                    return true;
                }
            }
            return false;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("{mRegistered=");
            sb.append(this.mRegistered);
            sb.append(", mRequested=");
            sb.append(this.mRequested);
            sb.append(", mDisabled=");
            sb.append(this.mDisabled);
            sb.append(", mConfigured=");
            sb.append(this.mConfigured);
            sb.append(", mIgnoresSetting=false, mSensors=");
            sb.append(Arrays.toString(this.mSensors));
            if (this.mSensors.length > 2) {
                sb.append(", mPosture=");
                sb.append(DevicePostureController.devicePostureToString(DozeSensors.this.mDevicePosture));
            }
            sb.append("}");
            return sb.toString();
        }

        public void updateListening() {
            Sensor sensor = this.mSensors[this.mPosture];
            if (!this.mConfigured || sensor == null) {
                return;
            }
            if (!this.mRequested || this.mDisabled || !enabledBySetting()) {
                if (this.mRegistered) {
                    boolean zCancelTriggerSensor = DozeSensors.this.mSensorManager.cancelTriggerSensor(this, sensor);
                    DozeLog dozeLog = DozeSensors.this.mDozeLog;
                    dozeLog.mLogger.logSensorUnregisterAttempt(sensor.toString(), zCancelTriggerSensor);
                    this.mRegistered = false;
                    return;
                }
                return;
            }
            boolean z = this.mRegistered;
            DozeSensors dozeSensors = DozeSensors.this;
            if (z) {
                DozeLog dozeLog2 = dozeSensors.mDozeLog;
                dozeLog2.mLogger.logSkipSensorRegistration(sensor.toString());
            } else {
                this.mRegistered = dozeSensors.mSensorManager.requestTriggerSensor(this, sensor);
                DozeLog dozeLog3 = DozeSensors.this.mDozeLog;
                dozeLog3.mLogger.logSensorRegisterAttempt(sensor.toString(), this.mRegistered);
            }
        }

        public TriggerSensor(DozeSensors dozeSensors, Sensor sensor, String str, boolean z, int i, boolean z2, boolean z3) {
            this(dozeSensors, sensor, str, true, z, i, z2, z3, false, true);
        }

        public TriggerSensor(Sensor[] sensorArr, String str, boolean z, boolean z2, int i, boolean z3, boolean z4, boolean z5, boolean z6, int i2) {
            this.mSensors = sensorArr;
            this.mSetting = str;
            this.mSettingDefault = z;
            this.mConfigured = z2;
            this.mPulseReason = i;
            this.mReportsTouchCoordinates = z3;
            this.mRequiresTouchscreen = z4;
            this.mRequiresProx = z5;
            this.mPosture = i2;
            this.mImmediatelyReRegister = z6;
        }
    }
}
