package com.android.systemui.keyguard.shared.model;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class SuccessFingerprintAuthenticationStatus extends FingerprintAuthenticationStatus {
    public final boolean isStrongBiometric;
    public final int userId;

    public SuccessFingerprintAuthenticationStatus(int i, boolean z) {
        super(Boolean.FALSE);
        this.userId = i;
        this.isStrongBiometric = z;
    }

    public final SuccessFingerprintAuthenticationStatus copy(int i, boolean z) {
        return new SuccessFingerprintAuthenticationStatus(i, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SuccessFingerprintAuthenticationStatus)) {
            return false;
        }
        SuccessFingerprintAuthenticationStatus successFingerprintAuthenticationStatus = (SuccessFingerprintAuthenticationStatus) obj;
        return this.userId == successFingerprintAuthenticationStatus.userId && this.isStrongBiometric == successFingerprintAuthenticationStatus.isStrongBiometric;
    }

    public final int getUserId() {
        return this.userId;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.isStrongBiometric) + (Integer.hashCode(this.userId) * 31);
    }

    public String toString() {
        return "SuccessFingerprintAuthenticationStatus(userId=" + this.userId + ", isStrongBiometric=" + this.isStrongBiometric + ")";
    }
}
