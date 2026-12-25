package com.android.systemui.biometrics.shared.model;

import android.hardware.fingerprint.FingerprintSensorPropertiesInternal;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class FingerprintSensorInfoKt {
    public static final FingerprintSensorInfo toFingerprintSensorInfo(FingerprintSensorPropertiesInternal fingerprintSensorPropertiesInternal) {
        return new FingerprintSensorInfo(FingerprintSensorTypeKt.toSensorType(fingerprintSensorPropertiesInternal.sensorType), SensorStrengthKt.toSensorStrength(fingerprintSensorPropertiesInternal.sensorStrength));
    }
}
