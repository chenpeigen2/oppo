package com.android.wm.shell.bubbles;

import android.app.ActivityManager;
import android.window.TransitionInfo;
import android.window.WindowContainerToken;
import com.android.wm.shell.shared.TransitionUtil;
import com.android.wm.shell.shared.bubbles.BubbleFlagHelper;
import java.util.Iterator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class BubbleHelperImpl implements BubbleHelper {
    private final BubbleData bubbleData;
    private final BubbleRootTask bubbleRootTask;

    public BubbleHelperImpl(BubbleRootTask bubbleRootTask, BubbleData bubbleData) {
        this.bubbleRootTask = bubbleRootTask;
        this.bubbleData = bubbleData;
    }

    private final boolean isReparentChange(TransitionInfo.Change change) {
        return BubbleFlagHelper.enableRootTaskForBubble() ? change.getMode() == 6 && change.getLastParent() != null : change.getMode() == 6;
    }

    @Override // com.android.wm.shell.bubbles.BubbleHelper
    public boolean containsBubbleSwitch(TransitionInfo transitionInfo) {
        return (getEnterBubbleTask(transitionInfo) == null || getClosingBubbleTask(transitionInfo) == null) ? false : true;
    }

    @Override // com.android.wm.shell.bubbles.BubbleHelper
    public int getAppBubbleRootTaskId() {
        return this.bubbleRootTask.getTaskId();
    }

    @Override // com.android.wm.shell.bubbles.BubbleHelper
    public WindowContainerToken getAppBubbleRootTaskToken() {
        return this.bubbleRootTask.getWindowContainerToken();
    }

    @Override // com.android.wm.shell.bubbles.BubbleHelper
    public WindowContainerToken getAppBubbleVisibilityBarrierToken() {
        return this.bubbleRootTask.getVisibilityBarrierToken();
    }

    @Override // com.android.wm.shell.bubbles.BubbleHelper
    public TransitionInfo.Change getClosingBubbleTask(TransitionInfo transitionInfo) {
        Object next;
        Iterator it = transitionInfo.getChanges().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            TransitionInfo.Change change = (TransitionInfo.Change) next;
            ActivityManager.RunningTaskInfo taskInfo = change.getTaskInfo();
            if (taskInfo != null && taskInfo.getActivityType() == 1 && TransitionUtil.isClosingMode(change.getMode()) && isAppBubbleTask(taskInfo)) {
                break;
            }
        }
        return (TransitionInfo.Change) next;
    }

    @Override // com.android.wm.shell.bubbles.BubbleHelper
    public TransitionInfo.Change getEnterBubbleTask(TransitionInfo transitionInfo) {
        Object next;
        Iterator it = transitionInfo.getChanges().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            TransitionInfo.Change change = (TransitionInfo.Change) next;
            ActivityManager.RunningTaskInfo taskInfo = change.getTaskInfo();
            if (taskInfo != null && taskInfo.getActivityType() == 1 && (TransitionUtil.isOpeningMode(change.getMode()) || isReparentChange(change))) {
                if (isAppBubbleTask(taskInfo)) {
                    break;
                }
            }
        }
        return (TransitionInfo.Change) next;
    }

    @Override // com.android.wm.shell.bubbles.BubbleHelper
    public boolean isAppBubbleRootTask(int i) {
        return this.bubbleRootTask.getTaskId() == i && i != -1;
    }

    @Override // com.android.wm.shell.bubbles.BubbleHelper
    public boolean isAppBubbleTask(ActivityManager.RunningTaskInfo runningTaskInfo) {
        if (runningTaskInfo == null) {
            return false;
        }
        if (BubbleFlagHelper.enableRootTaskForBubble()) {
            return isAppBubbleRootTask(runningTaskInfo.parentTaskId);
        }
        if (runningTaskInfo.hasParentTask()) {
            return false;
        }
        return runningTaskInfo.isAppBubble;
    }

    @Override // com.android.wm.shell.bubbles.BubbleHelper
    public boolean isBubbleTask(ActivityManager.RunningTaskInfo runningTaskInfo) {
        if (runningTaskInfo == null) {
            return false;
        }
        return isAppBubbleTask(runningTaskInfo) || this.bubbleData.hasAnyBubbleWithTaskId(runningTaskInfo.taskId);
    }

    @Override // com.android.wm.shell.bubbles.BubbleHelper
    public boolean isAppBubbleRootTask(ActivityManager.RunningTaskInfo runningTaskInfo) {
        if (runningTaskInfo == null) {
            return false;
        }
        return isAppBubbleRootTask(runningTaskInfo.taskId);
    }
}
