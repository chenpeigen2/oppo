package com.android.systemui.keyguard.data.repository;

import android.os.IRemoteCallback;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ShowLockscreenCallback {
    private final IRemoteCallback remoteCallback;
    public final int userId;

    public ShowLockscreenCallback(int i, IRemoteCallback iRemoteCallback) {
        this.userId = i;
        this.remoteCallback = iRemoteCallback;
    }

    public final IRemoteCallback component2() {
        return this.remoteCallback;
    }

    public final ShowLockscreenCallback copy(int i, IRemoteCallback iRemoteCallback) {
        return new ShowLockscreenCallback(i, iRemoteCallback);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShowLockscreenCallback)) {
            return false;
        }
        ShowLockscreenCallback showLockscreenCallback = (ShowLockscreenCallback) obj;
        return this.userId == showLockscreenCallback.userId && Intrinsics.areEqual(this.remoteCallback, showLockscreenCallback.remoteCallback);
    }

    public final IRemoteCallback getRemoteCallback() {
        return this.remoteCallback;
    }

    public final int getUserId() {
        return this.userId;
    }

    public final int hashCode() {
        return this.remoteCallback.hashCode() + (Integer.hashCode(this.userId) * 31);
    }

    public String toString() {
        return "ShowLockscreenCallback(userId=" + this.userId + ", remoteCallback=" + this.remoteCallback + ")";
    }
}
