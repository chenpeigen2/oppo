package com.android.wm.shell.compatui.letterbox;

import android.app.ActivityManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class LetterboxDataKt {
    public static final LetterboxKey letterboxKey(ActivityManager.RunningTaskInfo runningTaskInfo) {
        return new LetterboxKey(runningTaskInfo.displayId, runningTaskInfo.taskId);
    }
}
