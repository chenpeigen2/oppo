package com.android.wm.shell.recents;

import android.app.ActivityManager;
import android.os.RemoteException;
import com.android.systemui.broadcast.ActionReceiver$$ExternalSyntheticOutline1;
import com.android.wm.shell.sysui.ShellCommandHandler;
import java.io.PrintWriter;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class RecentsShellCommandHandler implements ShellCommandHandler.ShellCommandActionHandler {
    private final RecentTasksController recentTasksController;

    public RecentsShellCommandHandler(RecentTasksController recentTasksController) {
        this.recentTasksController = recentTasksController;
    }

    private final boolean printVisibleCount(PrintWriter printWriter) {
        try {
            printWriter.println("Visible recent tasks: " + this.recentTasksController.getRecentTasks(Integer.MAX_VALUE, 2, ActivityManager.getCurrentUser()).size());
            return true;
        } catch (RemoteException e) {
            printWriter.println("Exception while getting visible recent tasks count");
            e.printStackTrace(printWriter);
            return false;
        }
    }

    private final boolean runClearAll(PrintWriter printWriter) {
        try {
            this.recentTasksController.removeAllVisibleRecentTasks();
            return true;
        } catch (RemoteException e) {
            printWriter.println("Exception while removing visible recent tasks:");
            e.printStackTrace(printWriter);
            return false;
        }
    }

    @Override // com.android.wm.shell.sysui.ShellCommandHandler.ShellCommandActionHandler
    public boolean onShellCommand(String[] strArr, PrintWriter printWriter) {
        String str = strArr[0];
        if (Intrinsics.areEqual(str, "clearAll")) {
            return runClearAll(printWriter);
        }
        if (Intrinsics.areEqual(str, "visibleCount")) {
            return printVisibleCount(printWriter);
        }
        ActionReceiver$$ExternalSyntheticOutline1.m("Invalid command: ", strArr[0], printWriter);
        return false;
    }

    @Override // com.android.wm.shell.sysui.ShellCommandHandler.ShellCommandActionHandler
    public void printShellCommandHelp(PrintWriter printWriter, String str) {
        printWriter.println(str + "clearAll");
        printWriter.println(str + "  Clears all visible recent tasks.");
    }
}
