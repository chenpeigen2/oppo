package com.android.wm.shell.compatui.letterbox.state;

import android.app.ActivityManager;
import android.view.SurfaceControl;
import com.android.wm.shell.compatui.letterbox.lifecycle.LetterboxLifecycleEventKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class LetterboxTaskInfoRepositoryKt {
    public static final void updateConfiguration(LetterboxTaskInfoRepository letterboxTaskInfoRepository, ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl) {
        letterboxTaskInfoRepository.insert(runningTaskInfo.taskId, new LetterboxTaskInfoState(runningTaskInfo.token, surfaceControl, 0, 0, runningTaskInfo.configuration, 12, null), true);
    }

    public static final void updateTaskLeafState(LetterboxTaskInfoRepository letterboxTaskInfoRepository, ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl) {
        if (!LetterboxLifecycleEventKt.isALeafTask(runningTaskInfo)) {
            letterboxTaskInfoRepository.delete(runningTaskInfo.taskId);
        } else {
            int i = runningTaskInfo.taskId;
            letterboxTaskInfoRepository.insert(i, new LetterboxTaskInfoState(runningTaskInfo.token, surfaceControl, i, runningTaskInfo.parentTaskId, runningTaskInfo.configuration), true);
        }
    }
}
