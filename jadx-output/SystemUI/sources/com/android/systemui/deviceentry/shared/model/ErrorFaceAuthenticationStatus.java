package com.android.systemui.deviceentry.shared.model;

import android.os.SystemClock;
import android.support.v4.media.session.MediaSessionCompat$QueueItem$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ErrorFaceAuthenticationStatus extends FaceAuthenticationStatus {
    public static final Companion Companion = new Companion();
    public final long createdAt;
    private final String msg;
    public final int msgId;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final ErrorFaceAuthenticationStatus cancelNotReceivedError() {
            return new ErrorFaceAuthenticationStatus(-1, "");
        }
    }

    public ErrorFaceAuthenticationStatus(int i, String str, long j) {
        this.msgId = i;
        this.msg = str;
        this.createdAt = j;
    }

    public final String component2() {
        return this.msg;
    }

    public final ErrorFaceAuthenticationStatus copy(int i, String str, long j) {
        return new ErrorFaceAuthenticationStatus(i, str, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ErrorFaceAuthenticationStatus)) {
            return false;
        }
        ErrorFaceAuthenticationStatus errorFaceAuthenticationStatus = (ErrorFaceAuthenticationStatus) obj;
        return this.msgId == errorFaceAuthenticationStatus.msgId && Intrinsics.areEqual(this.msg, errorFaceAuthenticationStatus.msg) && this.createdAt == errorFaceAuthenticationStatus.createdAt;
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

    public final boolean isLockoutError() {
        int i = this.msgId;
        return i == 9 || i == 7;
    }

    public String toString() {
        return MediaSessionCompat$QueueItem$$ExternalSyntheticOutline0.m(this.createdAt, ")", KeyguardLogger$$ExternalSyntheticOutline0.m(this.msgId, "ErrorFaceAuthenticationStatus(msgId=", ", msg=", this.msg, ", createdAt="));
    }

    public /* synthetic */ ErrorFaceAuthenticationStatus(int i, String str) {
        this(i, str, SystemClock.elapsedRealtime());
    }
}
