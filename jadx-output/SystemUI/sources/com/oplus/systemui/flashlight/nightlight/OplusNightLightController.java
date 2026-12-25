package com.oplus.systemui.flashlight.nightlight;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Handler;
import android.provider.Settings;
import android.util.Log;
import androidx.car.app.model.TimerSpan$$ExternalSyntheticOutline0;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.notification.OplusPhysicsPropertyAnimator$$ExternalSyntheticOutline0;
import com.oplus.systemui.flashlight.FlavorOneFlashLightControllerExImpl;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusNightLightController {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusNightLightController";
    private final OplusNightLightCallBack callback;
    private final Context context;
    public boolean isNightLightChecking;
    public boolean isNightLightOpen;
    private OplusNightLightSensorListener sensorListener;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface OplusNightLightCallBack {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class OplusNightLightSensorListener implements SensorEventListener {
        public boolean reported;
        public /* synthetic */ OplusNightLightController this$0;

        public final boolean getReported() {
            return this.reported;
        }

        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int i) {
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent sensorEvent) {
            if (sensorEvent != null) {
                OplusNightLightController oplusNightLightController = this.this$0;
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                    OplusPhysicsPropertyAnimator$$ExternalSyntheticOutline0.m("nightlight lux:", sensorEvent.values[0], "OplusNightLightController-->", "SystemUi--QuickSettings");
                }
                if (this.reported) {
                    return;
                }
                oplusNightLightController.notifyNightLightStateChanged(sensorEvent.values[0] <= 50.0f);
                this.reported = true;
            }
        }

        public final void setReported(boolean z) {
            this.reported = z;
        }
    }

    public OplusNightLightController(Context context, OplusNightLightCallBack oplusNightLightCallBack) {
        this.context = context;
        this.callback = oplusNightLightCallBack;
    }

    public final void checkingNightLightOpen() {
        if (this.isNightLightChecking) {
            return;
        }
        this.isNightLightChecking = true;
        SensorManager sensorManager = (SensorManager) this.context.getSystemService("sensor");
        OplusNightLightSensorListener oplusNightLightSensorListener = new OplusNightLightSensorListener();
        oplusNightLightSensorListener.this$0 = this;
        VarHandle.storeStoreFence();
        this.sensorListener = oplusNightLightSensorListener;
        Sensor defaultSensor = sensorManager.getDefaultSensor(5);
        OplusNightLightSensorListener oplusNightLightSensorListener2 = this.sensorListener;
        if (oplusNightLightSensorListener2 != null) {
            sensorManager.registerListener(oplusNightLightSensorListener2, defaultSensor, 0);
            Handler mainThreadHandler = this.context.getMainThreadHandler();
            OplusNightLightController$checkLight$1$1 oplusNightLightController$checkLight$1$1 = new OplusNightLightController$checkLight$1$1();
            oplusNightLightController$checkLight$1$1.$it = oplusNightLightSensorListener2;
            oplusNightLightController$checkLight$1$1.this$0 = this;
            oplusNightLightController$checkLight$1$1.$sensorManager = sensorManager;
            VarHandle.storeStoreFence();
            mainThreadHandler.postDelayed(oplusNightLightController$checkLight$1$1, 400L);
        }
    }

    public final boolean getNightLightOpen() {
        return this.isNightLightOpen;
    }

    public final boolean isNightLightEnabled() {
        OplusNightLightRepository.ensureMigrated(this.context);
        if (Settings.System.getInt(this.context.getContentResolver(), OplusNightLightRepository.KEY_ENABLE, 0) == 1) {
            long timeFromCalendarInDay = OplusNightLightTimeUtils.getTimeFromCalendarInDay();
            long j = Settings.System.getLong(this.context.getContentResolver(), OplusNightLightRepository.KEY_START_TIME, 79200000L);
            long j2 = Settings.System.getLong(this.context.getContentResolver(), OplusNightLightRepository.KEY_STOP_TIME, 25200000L);
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                StringBuilder sbM = TimerSpan$$ExternalSyntheticOutline0.m(j, " checkTime()， startTime:", ",endTime:");
                sbM.append(j2);
                sbM.append(", nowTime:");
                sbM.append(timeFromCalendarInDay);
                Log.d("SystemUi--QuickSettings", "OplusNightLightController-->".concat(sbM.toString()));
            }
            if (j <= j2 ? !(j + 1 > timeFromCalendarInDay || timeFromCalendarInDay >= j2) : !(timeFromCalendarInDay <= j && timeFromCalendarInDay >= j2)) {
                return true;
            }
        }
        return false;
    }

    public final void notifyNightLightStateChanged(boolean z) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("notifyNightLightStateChanged:isNightLightOpen:", " enabled:", "OplusNightLightController-->", this.isNightLightOpen, z));
        }
        this.isNightLightOpen = z;
        ((FlavorOneFlashLightControllerExImpl) this.callback).onNightStateChanged(z);
    }
}
