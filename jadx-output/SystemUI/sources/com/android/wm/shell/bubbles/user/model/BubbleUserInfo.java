package com.android.wm.shell.bubbles.user.model;

import com.android.users.UserType;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class BubbleUserInfo {
    private final int userId;
    private final UserType userType;

    public BubbleUserInfo(int i, UserType userType) {
        this.userId = i;
        this.userType = userType;
    }

    public static /* synthetic */ BubbleUserInfo copy$default(BubbleUserInfo bubbleUserInfo, int i, UserType userType, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = bubbleUserInfo.userId;
        }
        if ((i2 & 2) != 0) {
            userType = bubbleUserInfo.userType;
        }
        return bubbleUserInfo.copy(i, userType);
    }

    public final int component1() {
        return this.userId;
    }

    public final UserType component2() {
        return this.userType;
    }

    public final BubbleUserInfo copy(int i, UserType userType) {
        return new BubbleUserInfo(i, userType);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BubbleUserInfo)) {
            return false;
        }
        BubbleUserInfo bubbleUserInfo = (BubbleUserInfo) obj;
        return this.userId == bubbleUserInfo.userId && this.userType == bubbleUserInfo.userType;
    }

    public final int getUserId() {
        return this.userId;
    }

    public final UserType getUserType() {
        return this.userType;
    }

    public int hashCode() {
        return this.userType.hashCode() + (Integer.hashCode(this.userId) * 31);
    }

    public String toString() {
        return "BubbleUserInfo(userId=" + this.userId + ", userType=" + this.userType + ")";
    }
}
