package com.android.systemui.biometrics.shared.model;

import android.hardware.face.FaceSensorPropertiesInternal;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class FaceSensorInfoKt {
    public static final FaceSensorInfo toFaceSensorInfo(FaceSensorPropertiesInternal faceSensorPropertiesInternal) {
        return new FaceSensorInfo(faceSensorPropertiesInternal.sensorId, SensorStrengthKt.toSensorStrength(faceSensorPropertiesInternal.sensorStrength));
    }
}
