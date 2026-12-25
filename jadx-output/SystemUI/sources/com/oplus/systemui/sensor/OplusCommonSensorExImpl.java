package com.oplus.systemui.sensor;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import com.android.systemui.keyguard.OplusCommonSensorEx;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusCommonSensorExImpl extends OplusCommonSensorEx {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusCommonSensorExImpl";
    private final Context context;
    private Sensor mDefaultSensor;
    private Sensor mGestureProximitySensor;
    private Sensor mPocketSensor;
    private Sensor mProximitySensor;
    private SensorManager mSensorManager;
    private Sensor mTiltDetectorSensor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public OplusCommonSensorExImpl(Context context) {
        super(context);
        this.context = context;
    }

    public final Context getContext() {
        return this.context;
    }

    @Override // com.android.systemui.keyguard.OplusCommonSensorEx
    public Sensor getGestureProximityTypeSensor() {
        if (this.mSensorManager == null) {
            Object systemService = this.context.getSystemService("sensor");
            this.mSensorManager = systemService instanceof SensorManager ? (SensorManager) systemService : null;
        }
        SensorManager sensorManager = this.mSensorManager;
        if (sensorManager != null && this.mGestureProximitySensor == null) {
            LogUtil.i$default(LogUtil.TAG_AOD, TAG, "getGestureProximityTypeSensor register GestureProximity sensor", null, 8);
            this.mGestureProximitySensor = sensorManager.getDefaultSensor(33171066, true);
        }
        return this.mGestureProximitySensor;
    }

    @Override // com.android.systemui.keyguard.OplusCommonSensorEx
    public Sensor getPocketTypeSensor() {
        if (this.mSensorManager == null) {
            Object systemService = this.context.getSystemService("sensor");
            this.mSensorManager = systemService instanceof SensorManager ? (SensorManager) systemService : null;
        }
        SensorManager sensorManager = this.mSensorManager;
        if (sensorManager != null && this.mPocketSensor == null) {
            LogUtil.i$default(LogUtil.TAG_AOD, TAG, "getPocketTypeSensor register pocket sensor", null, 8);
            this.mPocketSensor = sensorManager.getDefaultSensor(33171075, true);
        }
        return this.mPocketSensor;
    }

    @Override // com.android.systemui.keyguard.OplusCommonSensorEx
    public Sensor getProximitySensor() {
        if (this.mSensorManager == null) {
            Object systemService = this.context.getSystemService("sensor");
            this.mSensorManager = systemService instanceof SensorManager ? (SensorManager) systemService : null;
        }
        SensorManager sensorManager = this.mSensorManager;
        if (sensorManager != null && this.mDefaultSensor == null) {
            Sensor defaultSensor = sensorManager.getDefaultSensor(33171075, true);
            this.mDefaultSensor = defaultSensor;
            if (defaultSensor == null) {
                LogUtil.i$default(LogUtil.TAG_AOD, TAG, "doesn't support pocket , register TYPE_PROXIMITY", null, 8);
                this.mDefaultSensor = sensorManager.getDefaultSensor(8);
            } else {
                LogUtil.i$default(LogUtil.TAG_AOD, TAG, "register pocket sensor", null, 8);
            }
        }
        return this.mDefaultSensor;
    }

    @Override // com.android.systemui.keyguard.OplusCommonSensorEx
    public Sensor getProximityTypeSensor() {
        if (this.mSensorManager == null) {
            Object systemService = this.context.getSystemService("sensor");
            this.mSensorManager = systemService instanceof SensorManager ? (SensorManager) systemService : null;
        }
        SensorManager sensorManager = this.mSensorManager;
        if (sensorManager != null && this.mProximitySensor == null) {
            LogUtil.i$default(LogUtil.TAG_AOD, TAG, "getProximityTypeSensor register TYPE_PROXIMITY", null, 8);
            this.mProximitySensor = sensorManager.getDefaultSensor(8);
        }
        return this.mProximitySensor;
    }

    @Override // com.android.systemui.keyguard.OplusCommonSensorEx
    public Sensor getTiltDetectorTypeSensor() {
        if (this.mSensorManager == null) {
            Object systemService = this.context.getSystemService("sensor");
            this.mSensorManager = systemService instanceof SensorManager ? (SensorManager) systemService : null;
        }
        SensorManager sensorManager = this.mSensorManager;
        if (sensorManager != null && this.mTiltDetectorSensor == null) {
            LogUtil.i$default(LogUtil.TAG_AOD, TAG, "getTiltDetectorTypeSensor register TiltDetector sensor", null, 8);
            this.mTiltDetectorSensor = sensorManager.getDefaultSensor(65611, true);
        }
        return this.mTiltDetectorSensor;
    }
}
