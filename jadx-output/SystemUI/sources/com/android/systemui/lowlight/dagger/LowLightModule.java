package com.android.systemui.lowlight.dagger;

import android.content.res.Resources;
import android.hardware.Sensor;
import android.text.TextUtils;
import android.util.TypedValue;
import com.android.systemui.R;
import com.android.systemui.lowlight.AmbientLightModeMonitor;
import com.android.systemui.lowlight.dagger.AmbientLightModeComponent;
import com.android.systemui.lowlight.shared.model.LightSensor;
import com.android.systemui.util.sensors.AsyncSensorManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class LowLightModule {
    public static final String BINNED_SENSOR_ALGORITHM = "binned_sensor_algorithm";
    public static final Companion Companion = new Companion();
    public static final String DARK_MODE_SAMPLING_FREQUENCY = "dark_mode_sampling_frequency";
    public static final String DARK_MODE_SAMPLING_SPAN = "dark_mode_sampling_span";
    public static final String DARK_MODE_THRESHOLD = "dark_mode_threshold";
    public static final String LIGHT_MODE_SAMPLING_FREQUENCY = "light_mode_sampling_frequency";
    public static final String LIGHT_MODE_SAMPLING_SPAN = "light_mode_sampling_span";
    public static final String LIGHT_MODE_THRESHOLD = "light_mode_threshold";
    public static final String SCREEN_ON_LIGHT_SENSOR = "screen_on_light_sensor";
    public static final String SCREEN_ON_LOW_LIGHT_MONITOR = "screen_on_low_light_monitor";
    public static final String SCREEN_ON_SENSOR_ALGORITHM = "screen_on_sensor_algorithm";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final int providesDarkModeSamplingFrequency(Resources resources) {
            return resources.getInteger(R.integer.config_ambientDarkModeSamplingFrequencyMillis);
        }

        public final int providesDarkModeSamplingSpan(Resources resources) {
            return resources.getInteger(R.integer.config_ambientDarkModeSamplingSpanMillis);
        }

        public final float providesDarkModeThreshold(Resources resources) throws Resources.NotFoundException {
            TypedValue typedValue = new TypedValue();
            resources.getValue(R.dimen.config_ambientDarkModeThreshold, typedValue, true);
            return typedValue.getFloat();
        }

        public final int providesLightModeSamplingFrequency(Resources resources) {
            return resources.getInteger(R.integer.config_ambientLightModeSamplingFrequencyMillis);
        }

        public final int providesLightModeSamplingSpan(Resources resources) {
            return resources.getInteger(R.integer.config_ambientLightModeSamplingSpanMillis);
        }

        public final float providesLightModeThreshold(Resources resources) throws Resources.NotFoundException {
            TypedValue typedValue = new TypedValue();
            resources.getValue(R.dimen.config_ambientLightModeThreshold, typedValue, true);
            return typedValue.getFloat();
        }

        public final LightSensor providesLightSensor(Resources resources, AmbientLightModeMonitor.DebounceAlgorithm debounceAlgorithm, AsyncSensorManager asyncSensorManager) throws Resources.NotFoundException {
            String string = resources.getString(R.string.config_lowLightMonitorLightSensorType);
            String string2 = resources.getString(R.string.config_lowLightMonitorLightSensorName);
            for (Sensor sensor : asyncSensorManager.getSensorList(-1)) {
                if (TextUtils.equals(sensor.getName(), string2) && TextUtils.equals(sensor.getStringType(), string)) {
                    return LightSensor.Companion.from(sensor, debounceAlgorithm);
                }
            }
            return LightSensor.Companion.from(asyncSensorManager.getDefaultSensor(5), debounceAlgorithm);
        }

        public final AmbientLightModeMonitor providesLowLightMonitor(AmbientLightModeComponent.Factory factory, LightSensor lightSensor) {
            if (lightSensor != null) {
                return factory.create(lightSensor).getAmbientLightModeMonitor();
            }
            return null;
        }
    }
}
