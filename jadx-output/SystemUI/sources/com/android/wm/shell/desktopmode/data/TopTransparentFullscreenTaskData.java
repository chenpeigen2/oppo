package com.android.wm.shell.desktopmode.data;

import android.window.WindowContainerToken;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class TopTransparentFullscreenTaskData {
    private final int taskId;
    private final WindowContainerToken token;

    public TopTransparentFullscreenTaskData(int i, WindowContainerToken windowContainerToken) {
        this.taskId = i;
        this.token = windowContainerToken;
    }

    public static /* synthetic */ TopTransparentFullscreenTaskData copy$default(TopTransparentFullscreenTaskData topTransparentFullscreenTaskData, int i, WindowContainerToken windowContainerToken, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = topTransparentFullscreenTaskData.taskId;
        }
        if ((i2 & 2) != 0) {
            windowContainerToken = topTransparentFullscreenTaskData.token;
        }
        return topTransparentFullscreenTaskData.copy(i, windowContainerToken);
    }

    public final int component1() {
        return this.taskId;
    }

    public final WindowContainerToken component2() {
        return this.token;
    }

    public final TopTransparentFullscreenTaskData copy(int i, WindowContainerToken windowContainerToken) {
        return new TopTransparentFullscreenTaskData(i, windowContainerToken);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TopTransparentFullscreenTaskData)) {
            return false;
        }
        TopTransparentFullscreenTaskData topTransparentFullscreenTaskData = (TopTransparentFullscreenTaskData) obj;
        return this.taskId == topTransparentFullscreenTaskData.taskId && Intrinsics.areEqual(this.token, topTransparentFullscreenTaskData.token);
    }

    public final int getTaskId() {
        return this.taskId;
    }

    public final WindowContainerToken getToken() {
        return this.token;
    }

    public int hashCode() {
        return this.token.hashCode() + (Integer.hashCode(this.taskId) * 31);
    }

    public String toString() {
        return "TopTransparentFullscreenTaskData(taskId=" + this.taskId + ", token=" + this.token + ")";
    }
}
