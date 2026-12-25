package com.android.wm.shell.windowdecor.tiling;

import android.app.ActivityManager;
import android.content.res.Configuration;
import android.graphics.Rect;
import com.android.wm.shell.desktopmode.DesktopTasksController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface SnapEventHandler {
    Rect getDividerBounds(int i);

    Rect getLeftSnapBoundsIfTiled(int i);

    Rect getRightSnapBoundsIfTiled(int i);

    boolean moveTaskToFrontIfTiled(ActivityManager.RunningTaskInfo runningTaskInfo);

    void notifyTilingOfExplodedViewReorder(int i, int i2);

    void onDeskActivated(int i, int i2);

    void onDeskDeactivated(int i);

    void onDeskRemoved(int i);

    void onDeskSwitchAnimationEnded(int i, int i2);

    void onDeskSwitchAnimationStarting(int i, int i2, int i3);

    void onDisplayDisconnected(int i);

    void onDisplayLayoutChange(int i, Configuration configuration, Rect rect, double d);

    void onRecentsAnimationEndedToSameDesk();

    void onTaskLaunchStarted();

    void onUserChange(int i);

    void removeTaskIfTiled(int i, int i2);

    boolean snapPersistedTaskToHalfScreen(ActivityManager.RunningTaskInfo runningTaskInfo, Rect rect, DesktopTasksController.SnapPosition snapPosition);

    boolean snapToHalfScreen(ActivityManager.RunningTaskInfo runningTaskInfo, Rect rect, DesktopTasksController.SnapPosition snapPosition);
}
