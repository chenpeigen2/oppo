package com.android.systemui.util.sensors;

import android.content.res.Resources;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.text.TextUtils;
import android.util.Log;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.keyguard.OplusCommonSensorEx;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.Execution;
import com.android.systemui.util.sensors.ThresholdSensorImpl;
import com.android.systemui.util.settings.SecureSettings;
import dagger.Lazy;
import java.util.Arrays;
import java.util.HashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class SensorModule {
    public static ThresholdSensor[] createPostureToSensorMapping(ThresholdSensorImpl.BuilderFactory builderFactory, String[] strArr, int i, int i2) {
        Resources resources = builderFactory.mResources;
        AsyncSensorManager asyncSensorManager = builderFactory.mSensorManager;
        Execution execution = builderFactory.mExecution;
        ThresholdSensorImpl thresholdSensorImplBuild = new ThresholdSensorImpl.Builder(resources, asyncSensorManager, execution).setSensor(null).setThresholdValue(0.0f).build();
        ThresholdSensor[] thresholdSensorArr = new ThresholdSensor[5];
        Arrays.fill(thresholdSensorArr, thresholdSensorImplBuild);
        if (strArr != null && strArr.length != 0) {
            for (String str : strArr) {
                if (!TextUtils.isEmpty(str)) {
                    HashMap map = new HashMap();
                    for (int i3 = 0; i3 < strArr.length; i3++) {
                        try {
                            String str2 = strArr[i3];
                            if (map.containsKey(str2)) {
                                thresholdSensorArr[i3] = (ThresholdSensor) map.get(str2);
                            } else {
                                ThresholdSensorImpl.Builder builder = new ThresholdSensorImpl.Builder(builderFactory.mResources, asyncSensorManager, execution);
                                Sensor sensorFindSensorByType = builder.findSensorByType(strArr[i3], true);
                                if (sensorFindSensorByType != null) {
                                    builder.setSensor(sensorFindSensorByType);
                                }
                                ThresholdSensorImpl thresholdSensorImplBuild2 = builder.setThresholdResourceId(i).setThresholdLatchResourceId(i2).build();
                                thresholdSensorArr[i3] = thresholdSensorImplBuild2;
                                map.put(str2, thresholdSensorImplBuild2);
                            }
                        } catch (IllegalStateException unused) {
                        }
                    }
                    return thresholdSensorArr;
                }
            }
        }
        Log.e("SensorModule", "config doesn't support postures, but attempting to retrieve proxSensorMapping");
        return thresholdSensorArr;
    }

    public static ProximityCheck provideActivityDetectionProximityCheck(ProximitySensor proximitySensor, DelayableExecutor delayableExecutor) {
        return new ProximityCheck(proximitySensor, delayableExecutor);
    }

    public static ProximitySensor provideActivityDetectionProximitySensor(Lazy lazy, ThresholdSensorImpl.Builder builder, SecureSettings secureSettings, Resources resources, SelectedUserInteractor selectedUserInteractor, ThresholdSensor thresholdSensor, DelayableExecutor delayableExecutor, Execution execution) {
        return (ProximitySensor) lazy.get();
    }

    public static ThresholdSensor[] providePostureToProximitySensorMapping(ThresholdSensorImpl.BuilderFactory builderFactory, Resources resources) {
        return createPostureToSensorMapping(builderFactory, resources.getStringArray(R.array.proximity_sensor_posture_mapping), R.dimen.proximity_sensor_threshold, R.dimen.proximity_sensor_threshold_latch);
    }

    public static ThresholdSensor[] providePostureToSecondaryProximitySensorMapping(ThresholdSensorImpl.BuilderFactory builderFactory, Resources resources) {
        return createPostureToSensorMapping(builderFactory, resources.getStringArray(R.array.proximity_sensor_secondary_posture_mapping), R.dimen.proximity_sensor_secondary_threshold, R.dimen.proximity_sensor_secondary_threshold_latch);
    }

    public static ThresholdSensor providePrimaryProximitySensor(SensorManager sensorManager, ThresholdSensorImpl.Builder builder) {
        try {
            ThresholdSensorImpl.Builder sensorDelay = builder.setSensorDelay(3);
            Sensor sensorFindSensorByType = sensorDelay.findSensorByType(sensorDelay.mResources.getString(R.string.proximity_sensor_type), true);
            if (sensorFindSensorByType != null) {
                sensorDelay.setSensor(sensorFindSensorByType);
            }
            return sensorDelay.setThresholdResourceId(R.dimen.proximity_sensor_threshold).setThresholdLatchResourceId(R.dimen.proximity_sensor_threshold_latch).build();
        } catch (IllegalStateException unused) {
            Sensor proximitySensor = ((OplusCommonSensorEx) DependencyEx.sDependency.getDependency(OplusCommonSensorEx.class)).getProximitySensor();
            return builder.setSensor(proximitySensor).setThresholdValue(proximitySensor != null ? proximitySensor.getMaximumRange() : 0.0f).build();
        }
    }

    public static ProximityCheck provideProximityCheck(ProximitySensor proximitySensor, DelayableExecutor delayableExecutor) {
        return new ProximityCheck(proximitySensor, delayableExecutor);
    }

    public static ProximitySensor provideProximitySensor(Resources resources, Lazy lazy, Lazy lazy2) throws Resources.NotFoundException {
        String[] stringArray = resources.getStringArray(R.array.proximity_sensor_posture_mapping);
        if (stringArray != null && stringArray.length != 0) {
            for (String str : stringArray) {
                if (!TextUtils.isEmpty(str)) {
                    return (ProximitySensor) lazy.get();
                }
            }
        }
        return (ProximitySensor) lazy2.get();
    }

    public static ThresholdSensor provideSecondaryProximitySensor(ThresholdSensorImpl.Builder builder) {
        try {
            Sensor sensorFindSensorByType = builder.findSensorByType(builder.mResources.getString(R.string.proximity_sensor_secondary_type), true);
            if (sensorFindSensorByType != null) {
                builder.setSensor(sensorFindSensorByType);
            }
            return builder.setThresholdResourceId(R.dimen.proximity_sensor_secondary_threshold).setThresholdLatchResourceId(R.dimen.proximity_sensor_secondary_threshold_latch).build();
        } catch (IllegalStateException unused) {
            return builder.setSensor(null).setThresholdValue(0.0f).build();
        }
    }
}
