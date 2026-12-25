package com.android.systemui.biometrics.shared.model;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class FingerprintSensorInfo {
    private final SensorStrength strength;
    private final FingerprintSensorType type;

    public FingerprintSensorInfo(FingerprintSensorType fingerprintSensorType, SensorStrength sensorStrength) {
        this.type = fingerprintSensorType;
        this.strength = sensorStrength;
    }

    public final FingerprintSensorType component1() {
        return this.type;
    }

    public final SensorStrength component2() {
        return this.strength;
    }

    public final FingerprintSensorInfo copy(FingerprintSensorType fingerprintSensorType, SensorStrength sensorStrength) {
        return new FingerprintSensorInfo(fingerprintSensorType, sensorStrength);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FingerprintSensorInfo)) {
            return false;
        }
        FingerprintSensorInfo fingerprintSensorInfo = (FingerprintSensorInfo) obj;
        return this.type == fingerprintSensorInfo.type && this.strength == fingerprintSensorInfo.strength;
    }

    public final SensorStrength getStrength() {
        return this.strength;
    }

    public final FingerprintSensorType getType() {
        return this.type;
    }

    public final int hashCode() {
        return this.strength.hashCode() + (this.type.hashCode() * 31);
    }

    public String toString() {
        return "FingerprintSensorInfo(type=" + this.type + ", strength=" + this.strength + ")";
    }
}
