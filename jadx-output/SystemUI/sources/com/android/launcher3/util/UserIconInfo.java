package com.android.launcher3.util;

import android.os.UserHandle;
import android.support.v4.media.session.MediaSessionCompat$QueueItem$$ExternalSyntheticOutline0;
import com.android.users.UserType;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class UserIconInfo {
    public final UserType type;
    public final UserHandle user;
    public final long userSerial;

    public UserIconInfo(UserHandle userHandle, UserType userType, long j) {
        this.user = userHandle;
        this.type = userType;
        this.userSerial = j;
    }

    public final FlagOp applyBitmapInfoFlags(FlagOp flagOp) {
        return flagOp.setFlag(1, this.type == UserType.WORK).setFlag(4, this.type == UserType.CLONED).setFlag(8, this.type == UserType.PRIVATE).setFlag(32, this.type == UserType.SYSTEM_HEADLESS);
    }

    public final UserHandle component1() {
        return this.user;
    }

    public final UserType component2() {
        return this.type;
    }

    public final UserIconInfo copy(UserHandle userHandle, UserType userType, long j) {
        return new UserIconInfo(userHandle, userType, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UserIconInfo)) {
            return false;
        }
        UserIconInfo userIconInfo = (UserIconInfo) obj;
        return Intrinsics.areEqual(this.user, userIconInfo.user) && this.type == userIconInfo.type && this.userSerial == userIconInfo.userSerial;
    }

    public final int hashCode() {
        return Long.hashCode(this.userSerial) + ((this.type.hashCode() + (this.user.hashCode() * 31)) * 31);
    }

    public String toString() {
        UserHandle userHandle = this.user;
        UserType userType = this.type;
        StringBuilder sb = new StringBuilder("UserIconInfo(user=");
        sb.append(userHandle);
        sb.append(", type=");
        sb.append(userType);
        sb.append(", userSerial=");
        return MediaSessionCompat$QueueItem$$ExternalSyntheticOutline0.m(this.userSerial, ")", sb);
    }

    public UserIconInfo(UserHandle userHandle, UserType userType) {
        this(userHandle, userType, 0);
    }

    public /* synthetic */ UserIconInfo(UserHandle userHandle, UserType userType, int i) {
        this(userHandle, userType, userHandle.hashCode());
    }
}
