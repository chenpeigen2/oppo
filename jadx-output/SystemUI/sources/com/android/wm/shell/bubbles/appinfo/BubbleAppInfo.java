package com.android.wm.shell.bubbles.appinfo;

import android.graphics.drawable.Drawable;
import android.os.UserHandle;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class BubbleAppInfo {
    private final Drawable appIcon;
    private final String appName;
    private final Drawable badgeIcon;
    private final UserHandle user;

    public BubbleAppInfo(String str, Drawable drawable, Drawable drawable2, UserHandle userHandle) {
        this.appName = str;
        this.appIcon = drawable;
        this.badgeIcon = drawable2;
        this.user = userHandle;
    }

    public static /* synthetic */ BubbleAppInfo copy$default(BubbleAppInfo bubbleAppInfo, String str, Drawable drawable, Drawable drawable2, UserHandle userHandle, int i, Object obj) {
        if ((i & 1) != 0) {
            str = bubbleAppInfo.appName;
        }
        if ((i & 2) != 0) {
            drawable = bubbleAppInfo.appIcon;
        }
        if ((i & 4) != 0) {
            drawable2 = bubbleAppInfo.badgeIcon;
        }
        if ((i & 8) != 0) {
            userHandle = bubbleAppInfo.user;
        }
        return bubbleAppInfo.copy(str, drawable, drawable2, userHandle);
    }

    public final String component1() {
        return this.appName;
    }

    public final Drawable component2() {
        return this.appIcon;
    }

    public final Drawable component3() {
        return this.badgeIcon;
    }

    public final UserHandle component4() {
        return this.user;
    }

    public final BubbleAppInfo copy(String str, Drawable drawable, Drawable drawable2, UserHandle userHandle) {
        return new BubbleAppInfo(str, drawable, drawable2, userHandle);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BubbleAppInfo)) {
            return false;
        }
        BubbleAppInfo bubbleAppInfo = (BubbleAppInfo) obj;
        return Intrinsics.areEqual(this.appName, bubbleAppInfo.appName) && Intrinsics.areEqual(this.appIcon, bubbleAppInfo.appIcon) && Intrinsics.areEqual(this.badgeIcon, bubbleAppInfo.badgeIcon) && Intrinsics.areEqual(this.user, bubbleAppInfo.user);
    }

    public final Drawable getAppIcon() {
        return this.appIcon;
    }

    public final String getAppName() {
        return this.appName;
    }

    public final Drawable getBadgeIcon() {
        return this.badgeIcon;
    }

    public final UserHandle getUser() {
        return this.user;
    }

    public int hashCode() {
        String str = this.appName;
        return this.user.hashCode() + ((this.badgeIcon.hashCode() + ((this.appIcon.hashCode() + ((str == null ? 0 : str.hashCode()) * 31)) * 31)) * 31);
    }

    public String toString() {
        return "BubbleAppInfo(appName=" + this.appName + ", appIcon=" + this.appIcon + ", badgeIcon=" + this.badgeIcon + ", user=" + this.user + ")";
    }
}
