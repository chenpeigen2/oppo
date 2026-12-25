package com.android.wm.shell.fullscreen;

import android.app.ActivityManager;
import android.window.DisplayAreaInfo;
import android.window.WindowContainerTransaction;
import com.android.wm.shell.RootTaskDisplayAreaOrganizer;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.desktopmode.DesktopWallpaperActivity;
import com.android.wm.shell.windowdecor.extension.TaskInfoKt;
import java.util.Iterator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class FullscreenDisconnectHandler {
    private final FullscreenReconnectHandler fullscreenReconnectHandler;
    private final RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer;
    private final ShellTaskOrganizer shellTaskOrganizer;

    public FullscreenDisconnectHandler(ShellTaskOrganizer shellTaskOrganizer, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, FullscreenReconnectHandler fullscreenReconnectHandler) {
        this.shellTaskOrganizer = shellTaskOrganizer;
        this.rootTaskDisplayAreaOrganizer = rootTaskDisplayAreaOrganizer;
        this.fullscreenReconnectHandler = fullscreenReconnectHandler;
    }

    public final WindowContainerTransaction onDisplayDisconnect(int i, int i2) {
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        DisplayAreaInfo displayAreaInfo = this.rootTaskDisplayAreaOrganizer.getDisplayAreaInfo(i2);
        if (displayAreaInfo != null) {
            boolean zIsDesktopDisplayConnected = this.fullscreenReconnectHandler.isDesktopDisplayConnected(i);
            this.fullscreenReconnectHandler.clearDesktopDisplayId(i);
            Iterator<ActivityManager.RunningTaskInfo> it = this.shellTaskOrganizer.getRunningTasks(i).iterator();
            while (it.hasNext()) {
                ActivityManager.RunningTaskInfo next = it.next();
                next.getClass();
                if (TaskInfoKt.isFullscreen(next) && next.getActivityType() == 1 && !DesktopWallpaperActivity.Companion.isWallpaperTask(next)) {
                    if (!zIsDesktopDisplayConnected) {
                        this.fullscreenReconnectHandler.preserveTask(next.taskId, i, next.userId, next.isFocused);
                    }
                    if (zIsDesktopDisplayConnected && next.isVisible) {
                        windowContainerTransaction.reparent(next.token, displayAreaInfo.token, true);
                    } else {
                        windowContainerTransaction.reparent(next.token, displayAreaInfo.token, false);
                    }
                }
            }
        }
        return windowContainerTransaction;
    }
}
