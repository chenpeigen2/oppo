package com.android.wm.shell.bubbles.util;

import android.app.ActivityManager;
import android.content.Context;
import com.android.wm.shell.bubbles.Bubble;
import com.android.wm.shell.bubbles.BubbleHelper;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface BubblePolicyHelper {
    boolean isValidToBubble(ActivityManager.RunningTaskInfo runningTaskInfo);

    void moveExistingTaskOutOfBubble(BubbleHelper bubbleHelper, Bubble bubble, ActivityManager.RunningTaskInfo runningTaskInfo);

    void showBubbleNotSupportedErrorToast(Context context);
}
