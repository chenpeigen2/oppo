package com.android.systemui.deviceentry.shared.model;

import android.hardware.face.FaceManager;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class SuccessFaceAuthenticationStatus extends FaceAuthenticationStatus {
    public final long createdAt;
    private final FaceManager.AuthenticationResult successResult;

    public SuccessFaceAuthenticationStatus(FaceManager.AuthenticationResult authenticationResult, long j) {
        this.successResult = authenticationResult;
        this.createdAt = j;
    }

    public final FaceManager.AuthenticationResult component1() {
        return this.successResult;
    }

    public final SuccessFaceAuthenticationStatus copy(FaceManager.AuthenticationResult authenticationResult, long j) {
        return new SuccessFaceAuthenticationStatus(authenticationResult, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SuccessFaceAuthenticationStatus)) {
            return false;
        }
        SuccessFaceAuthenticationStatus successFaceAuthenticationStatus = (SuccessFaceAuthenticationStatus) obj;
        return Intrinsics.areEqual(this.successResult, successFaceAuthenticationStatus.successResult) && this.createdAt == successFaceAuthenticationStatus.createdAt;
    }

    public final FaceManager.AuthenticationResult getSuccessResult() {
        return this.successResult;
    }

    public final int hashCode() {
        return Long.hashCode(this.createdAt) + (this.successResult.hashCode() * 31);
    }

    public String toString() {
        return "SuccessFaceAuthenticationStatus(successResult=" + this.successResult + ", createdAt=" + this.createdAt + ")";
    }
}
