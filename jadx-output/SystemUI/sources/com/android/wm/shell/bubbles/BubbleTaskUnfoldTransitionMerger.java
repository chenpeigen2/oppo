package com.android.wm.shell.bubbles;

import android.app.ActivityManager;
import android.view.SurfaceControl;
import android.window.TransitionInfo;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface BubbleTaskUnfoldTransitionMerger {
    boolean mergeTaskWithUnfold(ActivityManager.RunningTaskInfo runningTaskInfo, TransitionInfo transitionInfo, TransitionInfo.Change change, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2);
}
