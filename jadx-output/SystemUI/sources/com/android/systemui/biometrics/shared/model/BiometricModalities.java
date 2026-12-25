package com.android.systemui.biometrics.shared.model;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class BiometricModalities {
    private final FaceSensorInfo faceSensorInfo;
    private final FingerprintSensorInfo fingerprintSensorInfo;

    public BiometricModalities(FingerprintSensorInfo fingerprintSensorInfo, FaceSensorInfo faceSensorInfo) {
        this.fingerprintSensorInfo = fingerprintSensorInfo;
        this.faceSensorInfo = faceSensorInfo;
    }

    public final FingerprintSensorInfo component1() {
        return this.fingerprintSensorInfo;
    }

    public final FaceSensorInfo component2() {
        return this.faceSensorInfo;
    }

    public final BiometricModalities copy(FingerprintSensorInfo fingerprintSensorInfo, FaceSensorInfo faceSensorInfo) {
        return new BiometricModalities(fingerprintSensorInfo, faceSensorInfo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BiometricModalities)) {
            return false;
        }
        BiometricModalities biometricModalities = (BiometricModalities) obj;
        return Intrinsics.areEqual(this.fingerprintSensorInfo, biometricModalities.fingerprintSensorInfo) && Intrinsics.areEqual(this.faceSensorInfo, biometricModalities.faceSensorInfo);
    }

    public final FaceSensorInfo getFaceSensorInfo() {
        return this.faceSensorInfo;
    }

    public final FingerprintSensorInfo getFingerprintSensorInfo() {
        return this.fingerprintSensorInfo;
    }

    public final boolean getHasFace() {
        return this.faceSensorInfo != null;
    }

    public final boolean getHasFaceAndFingerprint() {
        return getHasFingerprint() && getHasFace();
    }

    public final boolean getHasFaceOnly() {
        return this.faceSensorInfo != null && this.fingerprintSensorInfo == null;
    }

    public final boolean getHasFingerprint() {
        return this.fingerprintSensorInfo != null;
    }

    public final boolean getHasFingerprintOnly() {
        return getHasFingerprint() && !getHasFace();
    }

    public final boolean getHasSfps() {
        if (!getHasFingerprint()) {
            return false;
        }
        FingerprintSensorInfo fingerprintSensorInfo = this.fingerprintSensorInfo;
        fingerprintSensorInfo.getClass();
        return fingerprintSensorInfo.getType() == FingerprintSensorType.POWER_BUTTON;
    }

    public final boolean getHasUdfps() {
        if (!getHasFingerprint()) {
            return false;
        }
        FingerprintSensorInfo fingerprintSensorInfo = this.fingerprintSensorInfo;
        fingerprintSensorInfo.getClass();
        return fingerprintSensorInfo.getType() == FingerprintSensorType.UDFPS_OPTICAL || this.fingerprintSensorInfo.getType() == FingerprintSensorType.UDFPS_ULTRASONIC;
    }

    public final int hashCode() {
        FingerprintSensorInfo fingerprintSensorInfo = this.fingerprintSensorInfo;
        int iHashCode = (fingerprintSensorInfo == null ? 0 : fingerprintSensorInfo.hashCode()) * 31;
        FaceSensorInfo faceSensorInfo = this.faceSensorInfo;
        return iHashCode + (faceSensorInfo != null ? faceSensorInfo.hashCode() : 0);
    }

    public final boolean isEmpty() {
        return !getHasFingerprint() && this.faceSensorInfo == null;
    }

    public final boolean isFaceStrong() {
        FaceSensorInfo faceSensorInfo = this.faceSensorInfo;
        return (faceSensorInfo != null ? faceSensorInfo.getStrength() : null) == SensorStrength.STRONG;
    }

    public final boolean isSfpsStrong() {
        if (!getHasSfps()) {
            return false;
        }
        FingerprintSensorInfo fingerprintSensorInfo = this.fingerprintSensorInfo;
        return (fingerprintSensorInfo != null ? fingerprintSensorInfo.getStrength() : null) == SensorStrength.STRONG;
    }

    public final boolean isUdfpsStrong() {
        if (!getHasUdfps()) {
            return false;
        }
        FingerprintSensorInfo fingerprintSensorInfo = this.fingerprintSensorInfo;
        return (fingerprintSensorInfo != null ? fingerprintSensorInfo.getStrength() : null) == SensorStrength.STRONG;
    }

    public String toString() {
        return "BiometricModalities(fingerprintSensorInfo=" + this.fingerprintSensorInfo + ", faceSensorInfo=" + this.faceSensorInfo + ")";
    }
}
