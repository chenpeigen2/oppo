package com.android.systemui.keyguard.shared.model;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class FailFingerprintAuthenticationStatus extends FingerprintAuthenticationStatus {
    public static final FailFingerprintAuthenticationStatus INSTANCE = new FailFingerprintAuthenticationStatus(Boolean.FALSE);

    public boolean equals(Object obj) {
        return this == obj || (obj instanceof FailFingerprintAuthenticationStatus);
    }

    public final int hashCode() {
        return -1516498837;
    }

    public String toString() {
        return "FailFingerprintAuthenticationStatus";
    }
}
