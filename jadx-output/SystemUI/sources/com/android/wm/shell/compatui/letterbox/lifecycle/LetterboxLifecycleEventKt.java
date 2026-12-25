package com.android.wm.shell.compatui.letterbox.lifecycle;

import android.app.ActivityManager;
import android.app.AppCompatTaskInfo;
import android.app.TaskInfo;
import android.window.ActivityTransitionInfo;
import android.window.AppCompatTransitionInfo;
import android.window.TransitionInfo;
import com.android.wm.shell.compatui.letterbox.LetterboxKey;
import com.android.wm.shell.shared.TransitionUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class LetterboxLifecycleEventKt {
    public static final LetterboxLifecycleEventType asLetterboxLifecycleEventType(TransitionInfo.Change change) {
        return TransitionUtil.isClosingType(change.getMode()) ? LetterboxLifecycleEventType.CLOSE : TransitionUtil.isOpeningType(change.getMode()) ? LetterboxLifecycleEventType.OPEN : LetterboxLifecycleEventType.NONE;
    }

    public static final boolean isALeafTask(TaskInfo taskInfo) {
        AppCompatTaskInfo appCompatTaskInfo = taskInfo.appCompatTaskInfo;
        if (appCompatTaskInfo != null) {
            return appCompatTaskInfo.isLeafTask();
        }
        return false;
    }

    public static final boolean isActivityChange(TransitionInfo.Change change) {
        return change.getActivityTransitionInfo() != null;
    }

    public static final boolean isChangeForALeafTask(TransitionInfo.Change change) {
        AppCompatTaskInfo appCompatTaskInfo;
        ActivityManager.RunningTaskInfo taskInfo = change.getTaskInfo();
        return (taskInfo == null || (appCompatTaskInfo = taskInfo.appCompatTaskInfo) == null) ? isActivityChange(change) : appCompatTaskInfo.isLeafTask();
    }

    public static final boolean isTranslucent(TransitionInfo.Change change) {
        ActivityManager.RunningTaskInfo taskInfo = change.getTaskInfo();
        if (taskInfo != null) {
            return taskInfo.isTopActivityTransparent;
        }
        return false;
    }

    public static final LetterboxKey letterboxKey(LetterboxLifecycleEvent letterboxLifecycleEvent) {
        return new LetterboxKey(letterboxLifecycleEvent.getDisplayId(), letterboxLifecycleEvent.getTaskId());
    }

    public static final boolean mainWindowHasRoundedCorners(TransitionInfo.Change change) {
        AppCompatTransitionInfo appCompatTransitionInfo;
        AppCompatTaskInfo appCompatTaskInfo;
        ActivityManager.RunningTaskInfo taskInfo = change.getTaskInfo();
        if ((taskInfo == null || (appCompatTaskInfo = taskInfo.appCompatTaskInfo) == null) ? false : appCompatTaskInfo.hasMainWindowRoundedCorners()) {
            return true;
        }
        ActivityTransitionInfo activityTransitionInfo = change.getActivityTransitionInfo();
        return (activityTransitionInfo == null || (appCompatTransitionInfo = activityTransitionInfo.getAppCompatTransitionInfo()) == null) ? false : appCompatTransitionInfo.isHasRoundedCorners();
    }

    public static final boolean shouldSkipForLetterbox(TransitionInfo.Change change) {
        return TransitionUtil.isClosingType(change.getMode());
    }
}
