package com.android.wm.shell.windowdecor.common;

import android.app.ActivityManager;
import android.graphics.Point;
import android.graphics.Rect;
import com.android.wm.shell.splitscreen.SplitScreenController;
import com.android.wm.shell.windowdecor.extension.TaskInfoKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class DesktopMenuPositionUtilityKt {
    public static final Point calculateMenuPosition(SplitScreenController splitScreenController, ActivityManager.RunningTaskInfo runningTaskInfo, int i, int i2, int i3, int i4, int i5, boolean z) {
        if (runningTaskInfo.isFreeform()) {
            Rect bounds = runningTaskInfo.configuration.windowConfiguration.getBounds();
            return z ? new Point(bounds.right - i5, bounds.top + i) : new Point(bounds.left, bounds.top + i);
        }
        Point point = new Point(((i4 / 2) + i2) - (i5 / 2), i3);
        if (TaskInfoKt.isFullscreen(runningTaskInfo)) {
            return new Point(point.x, point.y + i);
        }
        int splitPosition = splitScreenController.getSplitPosition(runningTaskInfo.taskId);
        Rect rect = new Rect();
        Rect rect2 = new Rect();
        splitScreenController.getRefStageBounds(rect, rect2);
        if (splitScreenController.isLeftRightSplit()) {
            return new Point((splitPosition == 1 ? rect2.left : 0) + point.x, point.y + i);
        }
        return new Point(point.x, point.y + (splitPosition == 1 ? rect2.top : 0) + i);
    }
}
