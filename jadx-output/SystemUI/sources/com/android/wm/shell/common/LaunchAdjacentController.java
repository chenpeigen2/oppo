package com.android.wm.shell.common;

import android.window.WindowContainerToken;
import android.window.WindowContainerTransaction;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.protolog.ShellProtoLogGroup;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class LaunchAdjacentController {
    private WindowContainerToken container;
    private boolean launchAdjacentEnabled = true;
    private final SyncTransactionQueue syncQueue;

    public LaunchAdjacentController(SyncTransactionQueue syncTransactionQueue) {
        this.syncQueue = syncTransactionQueue;
    }

    private final void disableContainer(WindowContainerToken windowContainerToken) {
        ProtoLog.v(ShellProtoLogGroup.WM_SHELL_TASK_ORG, "disable launch adjacent flag root container", new Object[0]);
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        windowContainerTransaction.clearLaunchAdjacentFlagRoot(windowContainerToken);
        this.syncQueue.queue(windowContainerTransaction);
    }

    private final void enableContainer(WindowContainerToken windowContainerToken) {
        ProtoLog.v(ShellProtoLogGroup.WM_SHELL_TASK_ORG, "enable launch adjacent flag root container", new Object[0]);
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        windowContainerTransaction.setLaunchAdjacentFlagRoot(windowContainerToken);
        this.syncQueue.queue(windowContainerTransaction);
    }

    public final void clearLaunchAdjacentRoot() {
        ProtoLog.d(ShellProtoLogGroup.WM_SHELL_TASK_ORG, "clear launch adjacent flag root container", new Object[0]);
        WindowContainerToken windowContainerToken = this.container;
        if (windowContainerToken != null) {
            disableContainer(windowContainerToken);
            this.container = null;
        }
    }

    public final boolean getLaunchAdjacentEnabled() {
        return this.launchAdjacentEnabled;
    }

    public final void setLaunchAdjacentEnabled(boolean z) {
        if (this.launchAdjacentEnabled != z) {
            ProtoLog.d(ShellProtoLogGroup.WM_SHELL_TASK_ORG, "set launch adjacent flag root enabled=%b", new Object[]{Boolean.valueOf(z)});
            this.launchAdjacentEnabled = z;
            WindowContainerToken windowContainerToken = this.container;
            if (windowContainerToken != null) {
                if (z) {
                    enableContainer(windowContainerToken);
                } else {
                    disableContainer(windowContainerToken);
                }
            }
        }
    }

    public final void setLaunchAdjacentRoot(WindowContainerToken windowContainerToken) {
        ProtoLog.d(ShellProtoLogGroup.WM_SHELL_TASK_ORG, "set new launch adjacent flag root container", new Object[0]);
        this.container = windowContainerToken;
        if (this.launchAdjacentEnabled) {
            enableContainer(windowContainerToken);
        }
    }
}
