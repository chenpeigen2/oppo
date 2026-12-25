package com.android.systemui.statusbar.notification.row.data.model;

import android.os.UserHandle;
import android.support.v4.media.session.MediaSessionCompat$QueueItem$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class AppData {
    private final String packageName;
    public final long timeAddedToBundle;
    private final UserHandle user;

    public AppData(String str, UserHandle userHandle, long j) {
        this.packageName = str;
        this.user = userHandle;
        this.timeAddedToBundle = j;
    }

    public final String component1() {
        return this.packageName;
    }

    public final UserHandle component2() {
        return this.user;
    }

    public final AppData copy(String str, UserHandle userHandle, long j) {
        return new AppData(str, userHandle, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AppData)) {
            return false;
        }
        AppData appData = (AppData) obj;
        return Intrinsics.areEqual(this.packageName, appData.packageName) && Intrinsics.areEqual(this.user, appData.user) && this.timeAddedToBundle == appData.timeAddedToBundle;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final long getTimeAddedToBundle() {
        return this.timeAddedToBundle;
    }

    public final UserHandle getUser() {
        return this.user;
    }

    public final int hashCode() {
        return Long.hashCode(this.timeAddedToBundle) + ((this.user.hashCode() + (this.packageName.hashCode() * 31)) * 31);
    }

    public String toString() {
        String str = this.packageName;
        UserHandle userHandle = this.user;
        StringBuilder sb = new StringBuilder("AppData(packageName=");
        sb.append(str);
        sb.append(", user=");
        sb.append(userHandle);
        sb.append(", timeAddedToBundle=");
        return MediaSessionCompat$QueueItem$$ExternalSyntheticOutline0.m(this.timeAddedToBundle, ")", sb);
    }
}
