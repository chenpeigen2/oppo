package com.android.systemui.deviceentry.shared.model;

import androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class FailedFaceAuthenticationStatus extends FaceAuthenticationStatus {
    public final long createdAt;

    public FailedFaceAuthenticationStatus(long j) {
        this.createdAt = j;
    }

    public final FailedFaceAuthenticationStatus copy(long j) {
        return new FailedFaceAuthenticationStatus(j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof FailedFaceAuthenticationStatus) && this.createdAt == ((FailedFaceAuthenticationStatus) obj).createdAt;
    }

    public final int hashCode() {
        return Long.hashCode(this.createdAt);
    }

    public String toString() {
        return PointerEventTimeoutCancellationException$$ExternalSyntheticOutline0.m(this.createdAt, "FailedFaceAuthenticationStatus(createdAt=", ")");
    }
}
