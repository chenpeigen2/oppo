package com.android.systemui.biometrics.shared.model;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class FaceSensorInfo {
    public final int id;
    private final SensorStrength strength;

    public FaceSensorInfo(int i, SensorStrength sensorStrength) {
        this.id = i;
        this.strength = sensorStrength;
    }

    public final SensorStrength component2() {
        return this.strength;
    }

    public final FaceSensorInfo copy(int i, SensorStrength sensorStrength) {
        return new FaceSensorInfo(i, sensorStrength);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FaceSensorInfo)) {
            return false;
        }
        FaceSensorInfo faceSensorInfo = (FaceSensorInfo) obj;
        return this.id == faceSensorInfo.id && this.strength == faceSensorInfo.strength;
    }

    public final int getId() {
        return this.id;
    }

    public final SensorStrength getStrength() {
        return this.strength;
    }

    public final int hashCode() {
        return this.strength.hashCode() + (Integer.hashCode(this.id) * 31);
    }

    public String toString() {
        return "FaceSensorInfo(id=" + this.id + ", strength=" + this.strength + ")";
    }
}
