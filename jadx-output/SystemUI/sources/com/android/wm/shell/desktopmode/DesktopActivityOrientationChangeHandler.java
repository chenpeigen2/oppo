package com.android.wm.shell.desktopmode;

import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.graphics.Rect;
import android.window.WindowContainerTransaction;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.DisplayLayout;
import com.android.wm.shell.common.TaskStackListenerCallback;
import com.android.wm.shell.common.TaskStackListenerImpl;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.sysui.ShellInit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class DesktopActivityOrientationChangeHandler {
    private final DesktopState desktopState;
    private final DesktopUserRepositories desktopUserRepositories;
    private final DisplayController displayController;
    private final ToggleResizeDesktopTaskTransitionHandler resizeHandler;
    private final ShellTaskOrganizer shellTaskOrganizer;
    private final TaskStackListenerImpl taskStackListener;

    public DesktopActivityOrientationChangeHandler(Context context, ShellInit shellInit, ShellTaskOrganizer shellTaskOrganizer, TaskStackListenerImpl taskStackListenerImpl, ToggleResizeDesktopTaskTransitionHandler toggleResizeDesktopTaskTransitionHandler, DesktopUserRepositories desktopUserRepositories, DisplayController displayController, DesktopState desktopState) {
        this.shellTaskOrganizer = shellTaskOrganizer;
        this.taskStackListener = taskStackListenerImpl;
        this.resizeHandler = toggleResizeDesktopTaskTransitionHandler;
        this.desktopUserRepositories = desktopUserRepositories;
        this.displayController = displayController;
        this.desktopState = desktopState;
        if (desktopState.canEnterDesktopMode()) {
            shellInit.addInitCallback(new Runnable() { // from class: com.android.wm.shell.desktopmode.DesktopActivityOrientationChangeHandler.1
                @Override // java.lang.Runnable
                public final void run() {
                    DesktopActivityOrientationChangeHandler.this.onInit();
                }
            }, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleActivityOrientationChange(int i, int i2) {
        Rect bounds;
        int iHeight;
        int iWidth;
        DisplayLayout displayLayout;
        ActivityManager.RunningTaskInfo runningTaskInfo = this.shellTaskOrganizer.getRunningTaskInfo(i);
        if (runningTaskInfo == null || !this.desktopUserRepositories.getCurrent().isAnyDeskActive(runningTaskInfo.displayId) || !runningTaskInfo.isFreeform() || runningTaskInfo.isResizeable || (iWidth = bounds.width()) == (iHeight = (bounds = runningTaskInfo.configuration.windowConfiguration.getBounds()).height())) {
            return;
        }
        char c = iWidth > iHeight ? (char) 2 : (char) 1;
        if (!((c == 1 && ActivityInfo.isFixedOrientationLandscape(i2)) || (c == 2 && ActivityInfo.isFixedOrientationPortrait(i2))) || (displayLayout = this.displayController.getDisplayLayout(runningTaskInfo.displayId)) == null) {
            return;
        }
        Rect rectCalculateInitialBounds$default = DesktopModeUtils.calculateInitialBounds$default(displayLayout, runningTaskInfo, 0.0f, DesktopModeUtils.freeformCaptionInsets(runningTaskInfo, displayLayout), Integer.valueOf(i2), 4, null);
        int iCenterX = bounds.centerX() - (rectCalculateInitialBounds$default.width() / 2);
        int iWidth2 = rectCalculateInitialBounds$default.width() + iCenterX;
        int i3 = bounds.top;
        ToggleResizeDesktopTaskTransitionHandler.startTransition$default(this.resizeHandler, new WindowContainerTransaction().setBounds(runningTaskInfo.token, new Rect(iCenterX, i3, iWidth2, rectCalculateInitialBounds$default.height() + i3)), null, null, false, 14, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onInit() {
        this.taskStackListener.addListener(new TaskStackListenerCallback() { // from class: com.android.wm.shell.desktopmode.DesktopActivityOrientationChangeHandler.onInit.1
            @Override // com.android.wm.shell.common.TaskStackListenerCallback
            public void onActivityRequestedOrientationChanged(int i, int i2) {
                DesktopActivityOrientationChangeHandler.this.handleActivityOrientationChange(i, i2);
            }
        });
    }

    public final void handleActivityOrientationChange(ActivityManager.RunningTaskInfo runningTaskInfo, ActivityManager.RunningTaskInfo runningTaskInfo2) {
        ActivityInfo activityInfo;
        ActivityInfo activityInfo2 = runningTaskInfo2.topActivityInfo;
        if (activityInfo2 == null || (activityInfo = runningTaskInfo.topActivityInfo) == null) {
            return;
        }
        int i = activityInfo.screenOrientation;
        int i2 = activityInfo2.screenOrientation;
        if (i != i2) {
            handleActivityOrientationChange(runningTaskInfo2.taskId, i2);
        }
    }
}
