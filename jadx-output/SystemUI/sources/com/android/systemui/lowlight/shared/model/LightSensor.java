package com.android.systemui.lowlight.shared.model;

import android.hardware.Sensor;
import com.android.systemui.lowlight.AmbientLightModeMonitor;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class LightSensor {
    public static final Companion Companion = new Companion();
    private final AmbientLightModeMonitor.DebounceAlgorithm algorithm;
    private final Sensor sensor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final LightSensor from(Sensor sensor, AmbientLightModeMonitor.DebounceAlgorithm debounceAlgorithm) {
            if (sensor == null) {
                return null;
            }
            return new LightSensor(sensor, debounceAlgorithm);
        }
    }

    public LightSensor(Sensor sensor, AmbientLightModeMonitor.DebounceAlgorithm debounceAlgorithm) {
        this.sensor = sensor;
        this.algorithm = debounceAlgorithm;
    }

    public static final LightSensor from(Sensor sensor, AmbientLightModeMonitor.DebounceAlgorithm debounceAlgorithm) {
        return Companion.from(sensor, debounceAlgorithm);
    }

    public final Sensor component1() {
        return this.sensor;
    }

    public final AmbientLightModeMonitor.DebounceAlgorithm component2() {
        return this.algorithm;
    }

    public final LightSensor copy(Sensor sensor, AmbientLightModeMonitor.DebounceAlgorithm debounceAlgorithm) {
        return new LightSensor(sensor, debounceAlgorithm);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LightSensor)) {
            return false;
        }
        LightSensor lightSensor = (LightSensor) obj;
        return Intrinsics.areEqual(this.sensor, lightSensor.sensor) && Intrinsics.areEqual(this.algorithm, lightSensor.algorithm);
    }

    public final AmbientLightModeMonitor.DebounceAlgorithm getAlgorithm() {
        return this.algorithm;
    }

    public final Sensor getSensor() {
        return this.sensor;
    }

    public final int hashCode() {
        return this.algorithm.hashCode() + (this.sensor.hashCode() * 31);
    }

    public String toString() {
        return "LightSensor(sensor=" + this.sensor + ", algorithm=" + this.algorithm + ")";
    }
}
