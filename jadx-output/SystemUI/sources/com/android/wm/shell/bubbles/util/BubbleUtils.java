package com.android.wm.shell.bubbles.util;

import android.app.ActivityManager;
import android.graphics.Rect;
import android.os.Binder;
import android.view.WindowInsets;
import android.window.WindowContainerToken;
import android.window.WindowContainerTransaction;
import com.android.wm.shell.bubbles.Bubble;
import com.android.wm.shell.bubbles.BubbleHelper;
import com.android.wm.shell.shared.bubbles.BubbleFlagHelper;
import com.android.wm.shell.taskview.TaskView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class BubbleUtils {
    public static final BubbleUtils INSTANCE = new BubbleUtils();

    private BubbleUtils() {
    }

    private final WindowContainerTransaction getBubbleTransaction(BubbleHelper bubbleHelper, WindowContainerToken windowContainerToken, Rect rect, boolean z, boolean z2, boolean z3, Binder binder) {
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        if (BubbleFlagHelper.enableRootTaskForBubble() && z2) {
            WindowContainerToken appBubbleRootTaskToken = bubbleHelper.getAppBubbleRootTaskToken();
            if (z && appBubbleRootTaskToken != null) {
                windowContainerTransaction.setWindowingMode(windowContainerToken, 0);
                windowContainerTransaction.reparent(windowContainerToken, appBubbleRootTaskToken, true);
                if (rect != null) {
                    windowContainerTransaction.setBounds(appBubbleRootTaskToken, rect);
                }
                windowContainerTransaction.setBounds(windowContainerToken, new Rect());
                windowContainerTransaction.setAlwaysOnTop(appBubbleRootTaskToken, true);
            } else if (z3) {
                windowContainerTransaction.reparent(windowContainerToken, (WindowContainerToken) null, true);
            }
        } else {
            if (z3) {
                windowContainerTransaction.reparent(windowContainerToken, (WindowContainerToken) null, true);
            }
            windowContainerTransaction.setWindowingMode(windowContainerToken, z ? 6 : 0);
            windowContainerTransaction.setInterceptBackPressedOnTaskRoot(windowContainerToken, z);
            windowContainerTransaction.setTaskForceExcludedFromRecents(windowContainerToken, z);
            windowContainerTransaction.setDisablePip(windowContainerToken, z);
            if (!z2 || !BubbleFlagHelper.enableRootTaskForBubble()) {
                windowContainerTransaction.setAlwaysOnTop(windowContainerToken, z);
            }
            if (!z || z2) {
                windowContainerTransaction.setLaunchNextToBubble(windowContainerToken, z);
            }
            if (BubbleFlagHelper.enableCreateAnyBubble()) {
                windowContainerTransaction.setDisableLaunchAdjacent(windowContainerToken, z);
            }
        }
        if (BubbleFlagHelper.enableCreateAnyBubble() && !z && rect != null) {
            windowContainerTransaction.setBounds(windowContainerToken, rect);
        }
        if (BubbleFlagHelper.enableCreateAnyBubble() && !z && binder != null) {
            windowContainerTransaction.removeInsetsSource(windowContainerToken, binder, 0, WindowInsets.Type.captionBar());
        }
        return windowContainerTransaction;
    }

    public static final WindowContainerTransaction getEnterBubbleTransaction(BubbleHelper bubbleHelper, WindowContainerToken windowContainerToken, Rect rect, boolean z, boolean z2) {
        return INSTANCE.getBubbleTransaction(bubbleHelper, windowContainerToken, rect, true, z, z2, null);
    }

    public static /* synthetic */ WindowContainerTransaction getEnterBubbleTransaction$default(BubbleHelper bubbleHelper, WindowContainerToken windowContainerToken, Rect rect, boolean z, boolean z2, int i, Object obj) {
        if ((i & 16) != 0) {
            z2 = false;
        }
        return getEnterBubbleTransaction(bubbleHelper, windowContainerToken, rect, z, z2);
    }

    public static final WindowContainerTransaction getExitBubbleTransaction(BubbleHelper bubbleHelper, WindowContainerToken windowContainerToken, Binder binder, boolean z, boolean z2) {
        return INSTANCE.getBubbleTransaction(bubbleHelper, windowContainerToken, z ? new Rect() : null, false, true, z2, binder);
    }

    public static /* synthetic */ WindowContainerTransaction getExitBubbleTransaction$default(BubbleHelper bubbleHelper, WindowContainerToken windowContainerToken, Binder binder, boolean z, boolean z2, int i, Object obj) {
        if ((i & 8) != 0) {
            z = true;
        }
        if ((i & 16) != 0) {
            z2 = BubbleFlagHelper.enableRootTaskForBubble();
        }
        return getExitBubbleTransaction(bubbleHelper, windowContainerToken, binder, z, z2);
    }

    public static final WindowContainerToken getTaskTokenForBoundsUpdate(Bubble bubble, BubbleHelper bubbleHelper) {
        ActivityManager.RunningTaskInfo taskInfo;
        WindowContainerToken appBubbleRootTaskToken;
        TaskView taskView = bubble.getTaskView();
        if (taskView == null || (taskInfo = taskView.getTaskInfo()) == null) {
            return null;
        }
        return (!bubbleHelper.isAppBubbleTask(taskInfo) || (appBubbleRootTaskToken = bubbleHelper.getAppBubbleRootTaskToken()) == null) ? taskInfo.token : appBubbleRootTaskToken;
    }

    public static final boolean isBubbleMovedToAnotherRootTask(ActivityManager.RunningTaskInfo runningTaskInfo, BubbleHelper bubbleHelper) {
        return (runningTaskInfo == null || !runningTaskInfo.hasParentTask() || bubbleHelper.isAppBubbleTask(runningTaskInfo)) ? false : true;
    }

    public static final boolean isBubbleToFullscreen(ActivityManager.RunningTaskInfo runningTaskInfo) {
        return BubbleFlagHelper.enableCreateAnyBubble() && runningTaskInfo != null && runningTaskInfo.getWindowingMode() == 1;
    }

    public static final WindowContainerTransaction getEnterBubbleTransaction(BubbleHelper bubbleHelper, WindowContainerToken windowContainerToken, Rect rect, boolean z) {
        return getEnterBubbleTransaction$default(bubbleHelper, windowContainerToken, rect, z, false, 16, null);
    }

    public static final WindowContainerTransaction getExitBubbleTransaction(BubbleHelper bubbleHelper, WindowContainerToken windowContainerToken, Binder binder, boolean z) {
        return getExitBubbleTransaction$default(bubbleHelper, windowContainerToken, binder, z, false, 16, null);
    }

    public static final WindowContainerTransaction getExitBubbleTransaction(BubbleHelper bubbleHelper, WindowContainerToken windowContainerToken, Binder binder) {
        return getExitBubbleTransaction$default(bubbleHelper, windowContainerToken, binder, false, false, 24, null);
    }
}
