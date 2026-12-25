package com.android.systemui.keyguard.shared.model;

import android.support.v4.media.session.MediaSessionCompat$QueueItem$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ErrorFingerprintAuthenticationStatus extends FingerprintAuthenticationStatus {
    public final long createdAt;
    private final String msg;
    public final int msgId;

    public ErrorFingerprintAuthenticationStatus(int i, String str, long j) {
        super(Boolean.FALSE);
        this.msgId = i;
        this.msg = str;
        this.createdAt = j;
    }

    public final String component2() {
        return this.msg;
    }

    public final ErrorFingerprintAuthenticationStatus copy(int i, String str, long j) {
        return new ErrorFingerprintAuthenticationStatus(i, str, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ErrorFingerprintAuthenticationStatus)) {
            return false;
        }
        ErrorFingerprintAuthenticationStatus errorFingerprintAuthenticationStatus = (ErrorFingerprintAuthenticationStatus) obj;
        return this.msgId == errorFingerprintAuthenticationStatus.msgId && Intrinsics.areEqual(this.msg, errorFingerprintAuthenticationStatus.msg) && this.createdAt == errorFingerprintAuthenticationStatus.createdAt;
    }

    public final long getCreatedAt() {
        return this.createdAt;
    }

    public final String getMsg() {
        return this.msg;
    }

    public final int getMsgId() {
        return this.msgId;
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.msgId) * 31;
        String str = this.msg;
        return Long.hashCode(this.createdAt) + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public String toString() {
        return MediaSessionCompat$QueueItem$$ExternalSyntheticOutline0.m(this.createdAt, ")", KeyguardLogger$$ExternalSyntheticOutline0.m(this.msgId, "ErrorFingerprintAuthenticationStatus(msgId=", ", msg=", this.msg, ", createdAt="));
    }
}
