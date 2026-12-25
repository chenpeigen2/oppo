package com.android.wm.shell.desktopmode;

import android.app.TaskInfo;
import android.graphics.Rect;
import android.window.DisplayAreaInfo;
import android.window.WindowContainerToken;
import android.window.WindowContainerTransaction;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.RootTaskDisplayAreaOrganizer;
import com.android.wm.shell.common.pip.PipBoundsState;
import com.android.wm.shell.common.pip.PipDisplayLayoutState;
import com.android.wm.shell.pip2.phone.PipDisplayTransferHandler;
import com.android.wm.shell.pip2.phone.PipScheduler;
import com.android.wm.shell.pip2.phone.PipTransitionState;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class PipDisplayDisconnectHandler {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "PipDisplayDisconnectHandler";
    private final ShellDesktopState desktopState;
    private final PipBoundsState pipBoundsState;
    private final PipDisplayLayoutState pipDisplayLayoutState;
    private final PipDisplayReconnectHandler pipDisplayReconnectHandler;
    private final PipDisplayTransferHandler pipDisplayTransferHandler;
    private final PipScheduler pipScheduler;
    private final PipTransitionState pipState;
    private final RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer;

    public PipDisplayDisconnectHandler(PipScheduler pipScheduler, PipTransitionState pipTransitionState, PipBoundsState pipBoundsState, PipDisplayLayoutState pipDisplayLayoutState, ShellDesktopState shellDesktopState, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, PipDisplayTransferHandler pipDisplayTransferHandler, PipDisplayReconnectHandler pipDisplayReconnectHandler) {
        this.pipScheduler = pipScheduler;
        this.pipState = pipTransitionState;
        this.pipBoundsState = pipBoundsState;
        this.pipDisplayLayoutState = pipDisplayLayoutState;
        this.desktopState = shellDesktopState;
        this.rootTaskDisplayAreaOrganizer = rootTaskDisplayAreaOrganizer;
        this.pipDisplayTransferHandler = pipDisplayTransferHandler;
        this.pipDisplayReconnectHandler = pipDisplayReconnectHandler;
    }

    private final void scheduleMovePipToInternalDisplay(TaskInfo taskInfo, int i, DisplayAreaInfo displayAreaInfo, WindowContainerTransaction windowContainerTransaction) {
        boolean zIsInMotion = this.pipBoundsState.getMotionBoundsState().isInMotion();
        PipBoundsState pipBoundsState = this.pipBoundsState;
        Rect boundsInMotion = zIsInMotion ? pipBoundsState.getMotionBoundsState().getBoundsInMotion() : pipBoundsState.getBounds();
        boundsInMotion.getClass();
        windowContainerTransaction.reparent(taskInfo.token, displayAreaInfo.token, true);
        this.pipDisplayTransferHandler.scheduleMovePipToDisplay(i, displayAreaInfo.displayId, boundsInMotion);
    }

    private final void schedulePipExitOnInternalDisplay(WindowContainerToken windowContainerToken, TaskInfo taskInfo, WindowContainerTransaction windowContainerTransaction) {
        windowContainerTransaction.reparent(taskInfo.token, windowContainerToken, false);
        this.pipScheduler.scheduleRemovePip(false);
    }

    public final WindowContainerTransaction onDisplayDisconnect(int i, int i2) {
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        TaskInfo pipTaskInfo = this.pipState.getPipTaskInfo();
        DisplayAreaInfo displayAreaInfo = this.rootTaskDisplayAreaOrganizer.getDisplayAreaInfo(i2);
        if (displayAreaInfo == null) {
            ProtoLog.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, "reparentDisplayAreaInfo is null; aborting", new Object[0]);
            return windowContainerTransaction;
        }
        if (pipTaskInfo == null) {
            ProtoLog.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, "pipTask is null; aborting", new Object[0]);
            return windowContainerTransaction;
        }
        if (this.pipDisplayLayoutState.getDisplayId() != i) {
            ProtoLog.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, "pipTask not on disconnected display; aborting", new Object[0]);
            return windowContainerTransaction;
        }
        if (!this.desktopState.isDesktopModeSupportedOnDisplay(0)) {
            ProtoLog.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, "Scheduling pip exit.", new Object[0]);
            schedulePipExitOnInternalDisplay(displayAreaInfo.token, pipTaskInfo, windowContainerTransaction);
            return windowContainerTransaction;
        }
        ProtoLog.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, "Moving pipTask to internal display", new Object[0]);
        this.pipDisplayReconnectHandler.preserveTask(pipTaskInfo.taskId, i, pipTaskInfo.userId, this.pipBoundsState.getBounds());
        scheduleMovePipToInternalDisplay(pipTaskInfo, i, displayAreaInfo, windowContainerTransaction);
        return windowContainerTransaction;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
