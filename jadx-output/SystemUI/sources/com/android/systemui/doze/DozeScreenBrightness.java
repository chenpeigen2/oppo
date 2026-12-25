package com.android.systemui.doze;

import android.R;
import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.os.SystemProperties;
import com.android.app.tracing.TraceUtils;
import com.android.internal.display.BrightnessSynchronizer;
import com.android.systemui.doze.DozeMachine;
import com.android.systemui.keyguard.WakefulnessLifecycle;
import com.android.systemui.statusbar.phone.DozeParameters;
import com.android.systemui.statusbar.policy.DevicePostureController;
import com.android.systemui.statusbar.policy.DevicePostureControllerImpl;
import com.android.systemui.util.sensors.AsyncSensorManager;
import com.android.systemui.util.settings.SystemSettings;
import com.android.systemui.wallpapers.domain.interactor.WallpaperInteractor;
import java.lang.invoke.VarHandle;
import java.util.Objects;
import java.util.Optional;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class DozeScreenBrightness extends BroadcastReceiver implements DozeMachine.Part, SensorEventListener {
    public static final /* synthetic */ int $r8$clinit = 0;
    public final float mDefaultDozeBrightness;
    public int mDevicePosture;
    public final AnonymousClass1 mDevicePostureCallback;
    public final DevicePostureController mDevicePostureController;
    public final DisplayManager mDisplayManager;
    public final DozeHost mDozeHost;
    public final DozeLog mDozeLog;
    public final DozeParameters mDozeParameters;
    public final DozeMachine.Service mDozeService;
    public final Handler mHandler;
    public final Optional[] mLightSensorOptional;
    public boolean mRegistered;
    public final CoroutineScope mScope;
    public final float mScreenBrightnessDim;
    public final float mScreenBrightnessMinimumDimAmount;
    public final AsyncSensorManager mSensorManager;
    public final float[] mSensorToBrightness;
    public final int[] mSensorToScrimOpacity;
    public final int[] mSensorToWallpaperScrimOpacity;
    public final SystemSettings mSystemSettings;
    public final WakefulnessLifecycle mWakefulnessLifecycle;
    public final WallpaperInteractor mWallpaperInteractor;
    public boolean mWallpaperSupportsAmbientMode;
    public Job mWallpaperSupportsAmbientModeJob = null;
    public boolean mPaused = false;
    public boolean mScreenOff = false;
    public int mLastSensorValue = -1;
    public DozeMachine.State mState = DozeMachine.State.UNINITIALIZED;
    public int mDebugBrightnessBucket = -1;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.doze.DozeScreenBrightness$1, reason: invalid class name */
    public final class AnonymousClass1 implements DevicePostureController.Callback {
        public /* synthetic */ DozeScreenBrightness this$0;

        @Override // com.android.systemui.statusbar.policy.DevicePostureController.Callback
        public final void onPostureChanged(int i) {
            DozeScreenBrightness dozeScreenBrightness = this.this$0;
            int i2 = dozeScreenBrightness.mDevicePosture;
            if (i2 != i) {
                Optional[] optionalArr = dozeScreenBrightness.mLightSensorOptional;
                if (optionalArr.length < 2 || i >= optionalArr.length) {
                    return;
                }
                Sensor sensor = (Sensor) optionalArr[i2].orElse(null);
                Sensor sensor2 = (Sensor) dozeScreenBrightness.mLightSensorOptional[i].orElse(null);
                if (Objects.equals(sensor, sensor2)) {
                    dozeScreenBrightness.mDevicePosture = i;
                    return;
                }
                if (dozeScreenBrightness.mRegistered) {
                    dozeScreenBrightness.setLightSensorEnabled(false);
                    dozeScreenBrightness.mDevicePosture = i;
                    dozeScreenBrightness.setLightSensorEnabled(true);
                } else {
                    dozeScreenBrightness.mDevicePosture = i;
                }
                DozeLog dozeLog = dozeScreenBrightness.mDozeLog;
                dozeLog.mLogger.logPostureChanged(dozeScreenBrightness.mDevicePosture, "DozeScreenBrightness swap {" + sensor + "} => {" + sensor2 + "}, mRegistered=" + dozeScreenBrightness.mRegistered);
            }
        }
    }

    static {
        SystemProperties.getBoolean("debug.aod_brightness", false);
    }

    @SuppressLint({"AndroidFrameworkRequiresPermission"})
    public DozeScreenBrightness(Context context, DozeMachine.Service service, AsyncSensorManager asyncSensorManager, Optional<Sensor>[] optionalArr, DozeHost dozeHost, Handler handler, AlwaysOnDisplayPolicy alwaysOnDisplayPolicy, WakefulnessLifecycle wakefulnessLifecycle, DozeParameters dozeParameters, DevicePostureController devicePostureController, DozeLog dozeLog, SystemSettings systemSettings, DisplayManager displayManager, WallpaperInteractor wallpaperInteractor, CoroutineScope coroutineScope) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mDevicePostureCallback = anonymousClass1;
        this.mDozeService = service;
        this.mSensorManager = asyncSensorManager;
        this.mDisplayManager = displayManager;
        this.mLightSensorOptional = optionalArr;
        this.mDevicePostureController = devicePostureController;
        this.mDevicePosture = devicePostureController.getDevicePosture();
        this.mWakefulnessLifecycle = wakefulnessLifecycle;
        this.mDozeParameters = dozeParameters;
        this.mDozeHost = dozeHost;
        this.mHandler = handler;
        this.mDozeLog = dozeLog;
        this.mSystemSettings = systemSettings;
        this.mWallpaperInteractor = wallpaperInteractor;
        this.mScope = coroutineScope;
        this.mScreenBrightnessMinimumDimAmount = context.getResources().getFloat(R.dimen.default_background_blur_radius);
        this.mDefaultDozeBrightness = displayManager.getDefaultDozeBrightness(context.getDisplayId());
        this.mScreenBrightnessDim = alwaysOnDisplayPolicy.dimBrightness;
        float[] dozeBrightnessSensorValueToBrightness = displayManager.getDozeBrightnessSensorValueToBrightness(context.getDisplayId());
        if (dozeBrightnessSensorValueToBrightness == null) {
            int[] iArr = alwaysOnDisplayPolicy.screenBrightnessArray;
            float[] fArr = new float[iArr.length];
            for (int i = 0; i < iArr.length; i++) {
                fArr[i] = BrightnessSynchronizer.brightnessIntToFloat(iArr[i]);
            }
            dozeBrightnessSensorValueToBrightness = fArr;
        }
        this.mSensorToBrightness = dozeBrightnessSensorValueToBrightness;
        this.mSensorToScrimOpacity = alwaysOnDisplayPolicy.dimmingScrimArray;
        this.mSensorToWallpaperScrimOpacity = alwaysOnDisplayPolicy.wallpaperDimmingScrimArray;
        ((DevicePostureControllerImpl) this.mDevicePostureController).addCallback(this.mDevicePostureCallback);
    }

    private Sensor getLightSensor() {
        int i;
        Optional[] optionalArr = this.mLightSensorOptional;
        if (optionalArr == null || (i = this.mDevicePosture) >= optionalArr.length) {
            return null;
        }
        return (Sensor) optionalArr[i].get();
    }

    @SuppressLint({"AndroidFrameworkRequiresPermission"})
    private float getScreenBrightness() {
        return this.mDisplayManager.getBrightness(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setLightSensorEnabled(boolean z) {
        int i;
        if (z && !this.mRegistered) {
            Optional[] optionalArr = this.mLightSensorOptional;
            if ((optionalArr == null || (i = this.mDevicePosture) >= optionalArr.length) ? optionalArr != null && optionalArr[0].isPresent() : optionalArr[i].isPresent()) {
                this.mRegistered = this.mSensorManager.registerListener(this, getLightSensor(), 3, this.mHandler);
                this.mLastSensorValue = -1;
                return;
            }
        }
        if (z || !this.mRegistered) {
            return;
        }
        this.mSensorManager.unregisterListener(this);
        this.mRegistered = false;
        this.mLastSensorValue = -1;
    }

    private void setPaused(boolean z) {
        if (this.mPaused != z) {
            this.mPaused = z;
            updateBrightnessAndReady(false);
        }
    }

    private void setScreenOff(boolean z) {
        if (this.mScreenOff != z) {
            this.mScreenOff = z;
            updateBrightnessAndReady(true);
        }
    }

    public final float clampToDimBrightnessForScreenOff(float f) {
        return ((this.mDozeParameters.mScreenOffAnimationController.shouldClampDozeScreenBrightness() || this.mWakefulnessLifecycle.getWakefulness() == 3) && this.mState == DozeMachine.State.INITIALIZED && this.mWakefulnessLifecycle.getLastSleepReason() == 2) ? Math.max(0.0f, Math.min(f - this.mScreenBrightnessMinimumDimAmount, this.mScreenBrightnessDim)) : f;
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        this.mDebugBrightnessBucket = intent.getIntExtra("brightness_bucket", -1);
        updateBrightnessAndReady(false);
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        DozeScreenBrightness$$ExternalSyntheticLambda0 dozeScreenBrightness$$ExternalSyntheticLambda0 = new DozeScreenBrightness$$ExternalSyntheticLambda0();
        dozeScreenBrightness$$ExternalSyntheticLambda0.f$0 = sensorEvent;
        VarHandle.storeStoreFence();
        DozeScreenBrightness$$ExternalSyntheticLambda1 dozeScreenBrightness$$ExternalSyntheticLambda1 = new DozeScreenBrightness$$ExternalSyntheticLambda1();
        dozeScreenBrightness$$ExternalSyntheticLambda1.f$0 = this;
        dozeScreenBrightness$$ExternalSyntheticLambda1.f$1 = sensorEvent;
        VarHandle.storeStoreFence();
        TraceUtils.trace(dozeScreenBrightness$$ExternalSyntheticLambda0, dozeScreenBrightness$$ExternalSyntheticLambda1);
    }

    public final void resetBrightnessToDefault() {
        this.mDozeService.setDozeScreenBrightness(clampToDimBrightnessForScreenOff(Math.min(this.mDefaultDozeBrightness, getScreenBrightness())));
        this.mDozeHost.setAodDimmingScrim(0.0f);
        this.mDozeHost.setAodWallpaperDimmingScrim(0.0f);
    }

    @Override // com.android.systemui.doze.DozeMachine.Part
    public /* bridge */ /* synthetic */ void setDozeMachine(DozeMachine dozeMachine) {
        super.setDozeMachine(dozeMachine);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x004a  */
    @Override // com.android.systemui.doze.DozeMachine.Part
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void transitionTo(com.android.systemui.doze.DozeMachine.State r6, com.android.systemui.doze.DozeMachine.State r7) {
        /*
            r5 = this;
            r5.mState = r7
            int r6 = r7.ordinal()
            r0 = 0
            r1 = 1
            if (r6 == r1) goto L55
            r2 = 2
            if (r6 == r2) goto L4e
            r2 = 3
            if (r6 == r2) goto L4e
            r2 = 4
            if (r6 == r2) goto L4a
            r2 = 5
            if (r6 == r2) goto L4a
            r2 = 11
            if (r6 == r2) goto L2b
            r2 = 12
            if (r6 == r2) goto L27
            r2 = 14
            if (r6 == r2) goto L4a
            r2 = 15
            if (r6 == r2) goto L4a
            goto L79
        L27:
            r5.setLightSensorEnabled(r0)
            goto L79
        L2b:
            kotlinx.coroutines.Job r6 = r5.mWallpaperSupportsAmbientModeJob
            if (r6 != 0) goto L30
            goto L3d
        L30:
            java.util.concurrent.CancellationException r2 = new java.util.concurrent.CancellationException
            java.lang.String r3 = "Stop monitoring"
            r2.<init>(r3)
            r6.cancel(r2)
            r6 = 0
            r5.mWallpaperSupportsAmbientModeJob = r6
        L3d:
            r5.setLightSensorEnabled(r0)
            com.android.systemui.statusbar.policy.DevicePostureController r6 = r5.mDevicePostureController
            com.android.systemui.doze.DozeScreenBrightness$1 r2 = r5.mDevicePostureCallback
            com.android.systemui.statusbar.policy.DevicePostureControllerImpl r6 = (com.android.systemui.statusbar.policy.DevicePostureControllerImpl) r6
            r6.removeCallback(r2)
            goto L79
        L4a:
            r5.setLightSensorEnabled(r1)
            goto L79
        L4e:
            r5.setLightSensorEnabled(r0)
            r5.resetBrightnessToDefault()
            goto L79
        L55:
            kotlinx.coroutines.Job r6 = r5.mWallpaperSupportsAmbientModeJob
            if (r6 == 0) goto L5a
            goto L76
        L5a:
            kotlinx.coroutines.CoroutineScope r6 = r5.mScope
            kotlin.coroutines.CoroutineContext r2 = r6.getCoroutineContext()
            com.android.systemui.wallpapers.domain.interactor.WallpaperInteractor r3 = r5.mWallpaperInteractor
            kotlinx.coroutines.flow.Flow r3 = r3.getWallpaperSupportsAmbientMode()
            com.android.systemui.doze.DozeScreenBrightness$$ExternalSyntheticLambda2 r4 = new com.android.systemui.doze.DozeScreenBrightness$$ExternalSyntheticLambda2
            r4.<init>()
            r4.f$0 = r5
            java.lang.invoke.VarHandle.storeStoreFence()
            kotlinx.coroutines.Job r6 = com.android.systemui.util.kotlin.JavaAdapterKt.collectFlow(r6, r2, r3, r4)
            r5.mWallpaperSupportsAmbientModeJob = r6
        L76:
            r5.resetBrightnessToDefault()
        L79:
            com.android.systemui.doze.DozeMachine$State r6 = com.android.systemui.doze.DozeMachine.State.FINISH
            if (r7 == r6) goto L8f
            com.android.systemui.doze.DozeMachine$State r6 = com.android.systemui.doze.DozeMachine.State.DOZE
            if (r7 != r6) goto L83
            r6 = r1
            goto L84
        L83:
            r6 = r0
        L84:
            r5.setScreenOff(r6)
            com.android.systemui.doze.DozeMachine$State r6 = com.android.systemui.doze.DozeMachine.State.DOZE_AOD_PAUSED
            if (r7 != r6) goto L8c
            r0 = r1
        L8c:
            r5.setPaused(r0)
        L8f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.doze.DozeScreenBrightness.transitionTo(com.android.systemui.doze.DozeMachine$State, com.android.systemui.doze.DozeMachine$State):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x001c  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0085  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updateBrightnessAndReady(boolean r10) {
        /*
            r9 = this;
            r0 = -1
            if (r10 != 0) goto Lb
            boolean r10 = r9.mRegistered
            if (r10 != 0) goto Lb
            int r10 = r9.mDebugBrightnessBucket
            if (r10 == r0) goto L9e
        Lb:
            int r10 = r9.mDebugBrightnessBucket
            if (r10 != r0) goto L11
            int r10 = r9.mLastSensorValue
        L11:
            if (r10 < 0) goto L1c
            float[] r1 = r9.mSensorToBrightness
            int r2 = r1.length
            if (r10 < r2) goto L19
            goto L1c
        L19:
            r1 = r1[r10]
            goto L1e
        L1c:
            r1 = -1082130432(0xffffffffbf800000, float:-1.0)
        L1e:
            r2 = 0
            int r2 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            r3 = 1
            r4 = 0
            if (r2 < 0) goto L27
            r2 = r3
            goto L28
        L27:
            r2 = r4
        L28:
            if (r2 == 0) goto L47
            com.android.systemui.doze.DozeMachine$Service r5 = r9.mDozeService
            com.android.systemui.util.settings.SystemSettings r6 = r9.mSystemSettings
            java.lang.String r7 = "screen_brightness_mode"
            r8 = -2
            int r6 = r6.getIntForUser(r7, r4, r8)
            if (r6 != r3) goto L38
            goto L40
        L38:
            float r6 = r9.getScreenBrightness()
            float r1 = java.lang.Math.min(r1, r6)
        L40:
            float r1 = r9.clampToDimBrightnessForScreenOff(r1)
            r5.setDozeScreenBrightness(r1)
        L47:
            java.util.Optional[] r1 = r9.mLightSensorOptional
            if (r1 == 0) goto L57
            int r5 = r9.mDevicePosture
            int r6 = r1.length
            if (r5 >= r6) goto L57
            r1 = r1[r5]
            boolean r3 = r1.isPresent()
            goto L63
        L57:
            if (r1 == 0) goto L62
            r1 = r1[r4]
            boolean r1 = r1.isPresent()
            if (r1 == 0) goto L62
            goto L63
        L62:
            r3 = r4
        L63:
            if (r3 != 0) goto L67
            r0 = r4
            goto L8a
        L67:
            if (r2 == 0) goto L89
            if (r10 < 0) goto L85
            int[] r1 = r9.mSensorToScrimOpacity
            int r2 = r1.length
            if (r10 < r2) goto L71
            goto L85
        L71:
            boolean r2 = r9.mWallpaperSupportsAmbientMode
            if (r2 == 0) goto L7d
            int[] r2 = r9.mSensorToWallpaperScrimOpacity
            int r3 = r2.length
            if (r10 >= r3) goto L7d
            r2 = r2[r10]
            goto L7e
        L7d:
            r2 = r0
        L7e:
            r10 = r1[r10]
            int r10 = java.lang.Integer.max(r2, r10)
            goto L86
        L85:
            r10 = r0
        L86:
            r4 = r0
            r0 = r10
            goto L8a
        L89:
            r4 = r0
        L8a:
            r10 = 1132396544(0x437f0000, float:255.0)
            if (r0 < 0) goto L95
            com.android.systemui.doze.DozeHost r1 = r9.mDozeHost
            float r0 = (float) r0
            float r0 = r0 / r10
            r1.setAodDimmingScrim(r0)
        L95:
            if (r4 < 0) goto L9e
            com.android.systemui.doze.DozeHost r9 = r9.mDozeHost
            float r0 = (float) r4
            float r0 = r0 / r10
            r9.setAodWallpaperDimmingScrim(r0)
        L9e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.doze.DozeScreenBrightness.updateBrightnessAndReady(boolean):void");
    }
}
