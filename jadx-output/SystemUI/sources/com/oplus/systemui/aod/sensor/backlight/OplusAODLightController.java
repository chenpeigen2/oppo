package com.oplus.systemui.aod.sensor.backlight;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.util.Log;
import com.oplus.dispatch.OCDHandler;
import com.oplus.systemui.aod.aodclock.constant.AodData;
import com.oplus.systemui.aod.aodclock.util.AodThreadUtil;
import com.oplus.systemui.aod.sensor.AodSensorManager;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class OplusAODLightController {
    public static final Companion Companion = new Companion();
    public static final String OPLUS_DISPLAY_MANAGER_CLASS_NAME = "android.hardware.display.OplusDisplayManager";
    public static final String TAG = "OplusAODLightController";
    public static float curPeakRefreshRate;
    public static boolean isLightSensorUpdated;
    private final SensorEventListener aodLuxSensorEventListener;
    private final Context context;
    public final OCDHandler handler = AodThreadUtil.getsWorkHandler();
    public boolean isFullScreenWithMultiLightSensor;
    public boolean isRegistered;
    public SensorEvent latestBrightnessEvent;
    private WeakReference<SensorManager> sensorManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final float getCurPeakRefreshRate() {
            return OplusAODLightController.curPeakRefreshRate;
        }

        public final void setCurPeakRefreshRate(float f) {
            OplusAODLightController.curPeakRefreshRate = f;
        }

        public final void setLightSensorUpdated(boolean z) {
            OplusAODLightController.isLightSensorUpdated = z;
        }
    }

    public OplusAODLightController(Context context) {
        this.context = context;
        this.sensorManager = AodSensorManager.getInstance(context).getSensorManagerReference();
        OplusAODLightController$aodLuxSensorEventListener$1 oplusAODLightController$aodLuxSensorEventListener$1 = new OplusAODLightController$aodLuxSensorEventListener$1();
        oplusAODLightController$aodLuxSensorEventListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.aodLuxSensorEventListener = oplusAODLightController$aodLuxSensorEventListener$1;
    }

    public void cancelBrightnessAnimation() {
    }

    public void cancelDelayRegisTask() {
    }

    public final SensorEventListener getAodLuxSensorEventListener() {
        return this.aodLuxSensorEventListener;
    }

    public final Context getContext() {
        return this.context;
    }

    public int getDozeBrightness() {
        return -1;
    }

    public final OCDHandler getHandler() {
        return this.handler;
    }

    public final SensorEvent getLatestBrightnessEvent() {
        SensorEvent sensorEvent = this.latestBrightnessEvent;
        if (sensorEvent != null) {
            return sensorEvent;
        }
        return null;
    }

    public final Sensor getLuxAodSensor(boolean z) {
        SensorManager sensorManager;
        SensorManager sensorManager2;
        SensorManager sensorManager3;
        SensorManager sensorManager4;
        boolean zIsCurrentFullScreen = AodData.getInstance(this.context).mAodOptionsMgr.isCurrentFullScreen();
        if (this.isFullScreenWithMultiLightSensor == zIsCurrentFullScreen && this.isRegistered == z) {
            return null;
        }
        this.isFullScreenWithMultiLightSensor = zIsCurrentFullScreen;
        FeatureOption.INSTANCE.getClass();
        boolean zIsPlatformMTK = FeatureOption.isPlatformMTK();
        WeakReference<SensorManager> weakReference = this.sensorManager;
        if (zIsPlatformMTK) {
            if (zIsCurrentFullScreen) {
                if (weakReference == null || (sensorManager4 = weakReference.get()) == null) {
                    return null;
                }
                return sensorManager4.getDefaultSensor(65614);
            }
            if (weakReference == null || (sensorManager3 = weakReference.get()) == null) {
                return null;
            }
            return sensorManager3.getDefaultSensor(65614);
        }
        if (zIsCurrentFullScreen) {
            if (weakReference == null || (sensorManager2 = weakReference.get()) == null) {
                return null;
            }
            return sensorManager2.getDefaultSensor(33171032);
        }
        if (weakReference == null || (sensorManager = weakReference.get()) == null) {
            return null;
        }
        return sensorManager.getDefaultSensor(33171032);
    }

    public final WeakReference<SensorManager> getSensorManager() {
        return this.sensorManager;
    }

    public void onAodLightSensorChanged(SensorEvent sensorEvent) {
    }

    public void registerLightSensor(String str) {
    }

    public void registerLuxAodSensorImpl(boolean z) {
    }

    public final void registerSensor(boolean z) {
        if (this.isFullScreenWithMultiLightSensor == AodData.getInstance(this.context).isAodFullScreenEnable() && z == this.isRegistered) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                Log.d("SystemUi--Aod", "OplusAODLightController-->registerSensor no need!");
                return;
            }
            return;
        }
        if (z) {
            registerLuxAodSensorImpl(z);
        } else {
            unRegisterLuxAodSensorImpl("SCREEN_OFF");
        }
    }

    public void setDozeBrightness(SensorEvent sensorEvent) {
    }

    public void setDozeBrightnessFromEnv() {
    }

    public final void setFullScreenWithMultiLightSensor(boolean z) {
        this.isFullScreenWithMultiLightSensor = z;
    }

    public final void setLatestBrightnessEvent(SensorEvent sensorEvent) {
        this.latestBrightnessEvent = sensorEvent;
    }

    public final void setRegistered(boolean z) {
        this.isRegistered = z;
    }

    public final void setSensorManager(WeakReference<SensorManager> weakReference) {
        this.sensorManager = weakReference;
    }

    public final void unRegisterLuxAodSensorImpl(String str) {
        SensorManager sensorManager;
        WeakReference<SensorManager> weakReference = this.sensorManager;
        if (weakReference != null && (sensorManager = weakReference.get()) != null) {
            sensorManager.unregisterListener(this.aodLuxSensorEventListener);
        }
        LogUtil.i$default(LogUtil.TAG_AOD, TAG, "unRegisterLuxAodSensorImpl, by ".concat(str), null, 8);
        this.isRegistered = false;
    }

    public void unregisterLightSensor(String str) {
    }
}
