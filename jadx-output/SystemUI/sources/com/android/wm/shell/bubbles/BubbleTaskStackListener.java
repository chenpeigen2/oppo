package com.android.wm.shell.bubbles;

import android.app.ActivityManager;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.bubbles.util.BubbleUtils;
import com.android.wm.shell.bubbles.util.DefaultBubblePolicyHelper;
import com.android.wm.shell.common.TaskStackListenerCallback;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.bubbles.logging.BubbleLog;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class BubbleTaskStackListener implements TaskStackListenerCallback {
    private final BubbleData bubbleData;
    private final BubbleHelper bubbleHelper;

    public BubbleTaskStackListener(BubbleHelper bubbleHelper, BubbleData bubbleData) {
        this.bubbleHelper = bubbleHelper;
        this.bubbleData = bubbleData;
    }

    private final boolean isAppBubbleMovingToFront(ActivityManager.RunningTaskInfo runningTaskInfo) {
        return runningTaskInfo != null && runningTaskInfo.getActivityType() == 1 && this.bubbleHelper.isAppBubbleTask(runningTaskInfo);
    }

    private final void selectAndExpandInStackBubble(Bubble bubble, ActivityManager.RunningTaskInfo runningTaskInfo) {
        BubbleLog.d$default("BubbleTaskStackListener.selectAndExpandInStackBubble() taskId=%d bubble=%s", new Object[]{Integer.valueOf(runningTaskInfo.taskId), bubble.getKey()}, null, 4, null);
        this.bubbleData.setSelectedBubbleAndExpandStack(bubble);
    }

    @Override // com.android.wm.shell.common.TaskStackListenerCallback
    public void onActivityRestartAttempt(ActivityManager.RunningTaskInfo runningTaskInfo, boolean z, boolean z2, boolean z3) {
        int i = runningTaskInfo.taskId;
        ProtoLog.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, "BubbleTaskStackListener.onActivityRestartAttempt(): taskId=%d", new Object[]{Integer.valueOf(i)});
        Bubble bubbleInStackWithTaskId = this.bubbleData.getBubbleInStackWithTaskId(i);
        if (bubbleInStackWithTaskId != null) {
            if (BubbleUtils.isBubbleToFullscreen(runningTaskInfo)) {
                DefaultBubblePolicyHelper.INSTANCE.moveExistingTaskOutOfBubble(this.bubbleHelper, bubbleInStackWithTaskId, runningTaskInfo);
                if (this.bubbleData.isExpanded()) {
                    this.bubbleData.setExpanded(false);
                    return;
                }
                return;
            }
            if (BubbleUtils.isBubbleMovedToAnotherRootTask(runningTaskInfo, this.bubbleHelper) || isAppBubbleMovingToFront(runningTaskInfo)) {
                return;
            }
            selectAndExpandInStackBubble(bubbleInStackWithTaskId, runningTaskInfo);
        }
    }

    @Override // com.android.wm.shell.common.TaskStackListenerCallback
    public void onTaskMovedToFront(ActivityManager.RunningTaskInfo runningTaskInfo) {
        int i = runningTaskInfo.taskId;
        Bubble bubbleInStackWithTaskId = this.bubbleData.getBubbleInStackWithTaskId(i);
        if (bubbleInStackWithTaskId != null) {
            if (bubbleInStackWithTaskId.getCurrentTransition() != null) {
                BubbleLog.d$default("BubbleTaskStackListener.onTaskMovedToFront(): taskId=%d bubble=%s has an active transition, skip handling", new Object[]{Integer.valueOf(i), bubbleInStackWithTaskId.getKey()}, null, 4, null);
                return;
            }
            BubbleLog.d$default("BubbleTaskStackListener.onTaskMovedToFront(): taskId=%d bubble=%s", new Object[]{Integer.valueOf(i), bubbleInStackWithTaskId.getKey()}, null, 4, null);
            if (BubbleUtils.isBubbleToFullscreen(runningTaskInfo)) {
                DefaultBubblePolicyHelper.INSTANCE.moveExistingTaskOutOfBubble(this.bubbleHelper, bubbleInStackWithTaskId, runningTaskInfo);
                if (this.bubbleData.isExpanded()) {
                    this.bubbleData.setExpanded(false);
                }
            }
        }
    }
}
