package com.android.wm.shell.windowdecor;

import android.app.ActivityManager;
import android.content.Intent;
import com.android.wm.shell.desktopmode.DesktopModeEventLogger;
import com.android.wm.shell.desktopmode.common.ToggleTaskSizeInteraction;
import com.android.wm.shell.shared.desktopmode.DesktopModeTransitionSource;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface WindowDecorationActions {
    void onCaptionViewReceivedInteraction(ActivityManager.RunningTaskInfo runningTaskInfo);

    void onChangeAspectRatio(ActivityManager.RunningTaskInfo runningTaskInfo);

    void onClose(ActivityManager.RunningTaskInfo runningTaskInfo);

    void onClose(ActivityManager.RunningTaskInfo runningTaskInfo, boolean z);

    void onImmersiveOrRestore(ActivityManager.RunningTaskInfo runningTaskInfo);

    void onLaunchGameControls(ActivityManager.RunningTaskInfo runningTaskInfo);

    void onLeftSnap(int i, DesktopModeEventLogger.Companion.InputMethod inputMethod);

    void onManageWindows(int i);

    void onMaximizeOrRestore(int i, ToggleTaskSizeInteraction.AmbiguousSource ambiguousSource, DesktopModeEventLogger.Companion.InputMethod inputMethod);

    void onMinimize(ActivityManager.RunningTaskInfo runningTaskInfo);

    void onNewWindow(int i);

    void onOpenHandleMenu(int i);

    void onOpenInBrowser(int i, Intent intent);

    void onOpenInstance(ActivityManager.RunningTaskInfo runningTaskInfo, int i);

    void onOpenIntent(int i, Intent intent);

    void onRestart(int i);

    void onRightSnap(int i, DesktopModeEventLogger.Companion.InputMethod inputMethod);

    void onSwitchToBrowser(ActivityManager.RunningTaskInfo runningTaskInfo, Intent intent);

    void onToDesktop(int i, DesktopModeTransitionSource desktopModeTransitionSource);

    void onToFloat(int i);

    void onToFullscreen(int i);

    void onToSplitScreen(int i);
}
