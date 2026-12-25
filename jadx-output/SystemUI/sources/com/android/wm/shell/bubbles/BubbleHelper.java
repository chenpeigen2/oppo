package com.android.wm.shell.bubbles;

import android.app.ActivityManager;
import android.window.TransitionInfo;
import android.window.WindowContainerToken;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface BubbleHelper {
    boolean containsBubbleSwitch(TransitionInfo transitionInfo);

    int getAppBubbleRootTaskId();

    WindowContainerToken getAppBubbleRootTaskToken();

    WindowContainerToken getAppBubbleVisibilityBarrierToken();

    TransitionInfo.Change getClosingBubbleTask(TransitionInfo transitionInfo);

    TransitionInfo.Change getEnterBubbleTask(TransitionInfo transitionInfo);

    boolean isAppBubbleRootTask(int i);

    boolean isAppBubbleRootTask(ActivityManager.RunningTaskInfo runningTaskInfo);

    boolean isAppBubbleTask(ActivityManager.RunningTaskInfo runningTaskInfo);

    boolean isBubbleTask(ActivityManager.RunningTaskInfo runningTaskInfo);
}
