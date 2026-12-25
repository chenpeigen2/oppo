package com.android.wm.shell.bubbles.util;

import android.app.ActivityManager;
import android.content.Context;
import android.widget.Toast;
import com.android.wm.shell.R;
import com.android.wm.shell.bubbles.Bubble;
import com.android.wm.shell.bubbles.BubbleHelper;
import com.android.wm.shell.shared.bubbles.logging.BubbleLog;
import com.android.wm.shell.taskview.TaskViewTaskController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class DefaultBubblePolicyHelper implements BubblePolicyHelper {
    public static final DefaultBubblePolicyHelper INSTANCE = new DefaultBubblePolicyHelper();

    private DefaultBubblePolicyHelper() {
    }

    @Override // com.android.wm.shell.bubbles.util.BubblePolicyHelper
    public boolean isValidToBubble(ActivityManager.RunningTaskInfo runningTaskInfo) {
        return runningTaskInfo.supportsMultiWindow;
    }

    @Override // com.android.wm.shell.bubbles.util.BubblePolicyHelper
    public void moveExistingTaskOutOfBubble(BubbleHelper bubbleHelper, Bubble bubble, ActivityManager.RunningTaskInfo runningTaskInfo) {
        BubbleLog.d$default("BubblePolicyHelper.moveExistingTaskOutOfBubble() taskId=%d bubble=%s", new Object[]{Integer.valueOf(runningTaskInfo.taskId), bubble.getKey()}, null, 4, null);
        if (!isValidToBubble(runningTaskInfo)) {
            showBubbleNotSupportedErrorToast(bubble.getTaskView().getContext());
        }
        TaskViewTaskController controller = bubble.getTaskView().getController();
        controller.getTaskOrganizer().applyTransaction(BubbleUtils.getExitBubbleTransaction$default(bubbleHelper, runningTaskInfo.token, bubble.getTaskView().getCaptionInsetsOwner(), false, false, 24, null));
        controller.notifyTaskRemovalStarted(runningTaskInfo);
    }

    @Override // com.android.wm.shell.bubbles.util.BubblePolicyHelper
    public void showBubbleNotSupportedErrorToast(Context context) {
        Toast.makeText(context, R.string.bubble_not_supported_text, 0).show();
    }
}
