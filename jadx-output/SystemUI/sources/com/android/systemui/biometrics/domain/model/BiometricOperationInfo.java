package com.android.systemui.biometrics.domain.model;

import androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class BiometricOperationInfo {
    public final long gatekeeperChallenge;

    public BiometricOperationInfo(long j) {
        this.gatekeeperChallenge = j;
    }

    public final BiometricOperationInfo copy(long j) {
        return new BiometricOperationInfo(j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof BiometricOperationInfo) && this.gatekeeperChallenge == ((BiometricOperationInfo) obj).gatekeeperChallenge;
    }

    public final long getGatekeeperChallenge() {
        return this.gatekeeperChallenge;
    }

    public final int hashCode() {
        return Long.hashCode(this.gatekeeperChallenge);
    }

    public String toString() {
        return PointerEventTimeoutCancellationException$$ExternalSyntheticOutline0.m(this.gatekeeperChallenge, "BiometricOperationInfo(gatekeeperChallenge=", ")");
    }
}
