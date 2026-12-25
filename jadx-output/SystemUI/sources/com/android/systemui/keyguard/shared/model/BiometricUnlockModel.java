package com.android.systemui.keyguard.shared.model;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class BiometricUnlockModel {
    private final BiometricUnlockMode mode;
    private final BiometricUnlockSource source;

    public BiometricUnlockModel(BiometricUnlockMode biometricUnlockMode, BiometricUnlockSource biometricUnlockSource) {
        this.mode = biometricUnlockMode;
        this.source = biometricUnlockSource;
    }

    public final BiometricUnlockMode component1() {
        return this.mode;
    }

    public final BiometricUnlockSource component2() {
        return this.source;
    }

    public final BiometricUnlockModel copy(BiometricUnlockMode biometricUnlockMode, BiometricUnlockSource biometricUnlockSource) {
        return new BiometricUnlockModel(biometricUnlockMode, biometricUnlockSource);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BiometricUnlockModel)) {
            return false;
        }
        BiometricUnlockModel biometricUnlockModel = (BiometricUnlockModel) obj;
        return this.mode == biometricUnlockModel.mode && this.source == biometricUnlockModel.source;
    }

    public final BiometricUnlockMode getMode() {
        return this.mode;
    }

    public final BiometricUnlockSource getSource() {
        return this.source;
    }

    public final int hashCode() {
        int iHashCode = this.mode.hashCode() * 31;
        BiometricUnlockSource biometricUnlockSource = this.source;
        return iHashCode + (biometricUnlockSource == null ? 0 : biometricUnlockSource.hashCode());
    }

    public String toString() {
        return "BiometricUnlockModel(mode=" + this.mode + ", source=" + this.source + ")";
    }
}
