package com.android.wm.shell.splitscreen;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.os.IBinder;
import android.window.WindowContainerTransaction;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.ClientFullscreenRequestController;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.split.SplitScreenConstants;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SplitScreenFullscreenRequestHandler implements ClientFullscreenRequestController.FullscreenRequestHandler {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "SplitScreenFullscreenRequestHandler";
    private final String name;
    private final ShellTaskOrganizer shellTaskOrganizer;
    private final StageCoordinatorAbstract stageCoordinator;

    public SplitScreenFullscreenRequestHandler(ShellTaskOrganizer shellTaskOrganizer, StageCoordinatorAbstract stageCoordinatorAbstract, ClientFullscreenRequestController clientFullscreenRequestController) {
        this.shellTaskOrganizer = shellTaskOrganizer;
        this.stageCoordinator = stageCoordinatorAbstract;
        clientFullscreenRequestController.addHandler(this);
        stageCoordinatorAbstract.setFullscreenRequestAllowMode(2);
        this.name = TAG;
    }

    @Override // com.android.wm.shell.common.ClientFullscreenRequestController.FullscreenRequestHandler
    public String getName() {
        return this.name;
    }

    @Override // com.android.wm.shell.common.ClientFullscreenRequestController.FullscreenRequestHandler
    @SuppressLint({"WrongConstant"})
    public ClientFullscreenRequestController.FullscreenRequestHandler.EnterResult handleEnterFullscreen(IBinder iBinder, ActivityManager.RunningTaskInfo runningTaskInfo) {
        if (!this.stageCoordinator.isSplitActive() || !this.stageCoordinator.isSplitScreenVisible() || !this.stageCoordinator.isTaskOnSplitDisplay(runningTaskInfo)) {
            return null;
        }
        int currentStageTypeOfTask = this.stageCoordinator.getCurrentStageTypeOfTask(runningTaskInfo.taskId);
        int splitPosition = this.stageCoordinator.getSplitPosition(runningTaskInfo.taskId);
        int iCalculateCurrentSnapPosition = this.stageCoordinator.calculateCurrentSnapPosition();
        int taskId = this.stageCoordinator.getTaskId(splitPosition == 0 ? 1 : 0);
        if (!SplitScreenConstants.isPersistentSnapPosition(iCalculateCurrentSnapPosition)) {
            ProtoLog.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, "handleEnterFullscreen: snap position is not persistent, rejecting request for transition=%s, taskId=%d, stageType=%d, position=%d, snapPosition=%d, otherTaskId=%d", new Object[]{iBinder, Integer.valueOf(runningTaskInfo.taskId), Integer.valueOf(currentStageTypeOfTask), Integer.valueOf(splitPosition), Integer.valueOf(iCalculateCurrentSnapPosition), Integer.valueOf(taskId)});
            return new ClientFullscreenRequestController.FullscreenRequestHandler.EnterResult.Failed(4, this);
        }
        ProtoLog.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, "handleEnterFullscreen: approving request for transition=%s, taskId=%d, stageType=%d, position=%d, snapPosition=%d, otherTaskId=%d", new Object[]{iBinder, Integer.valueOf(runningTaskInfo.taskId), Integer.valueOf(currentStageTypeOfTask), Integer.valueOf(splitPosition), Integer.valueOf(iCalculateCurrentSnapPosition), Integer.valueOf(taskId)});
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        this.stageCoordinator.prepareExitSplitScreen(currentStageTypeOfTask, windowContainerTransaction, 13);
        this.stageCoordinator.getSplitTransitions().setDismissTransition(iBinder, currentStageTypeOfTask, 13);
        return new ClientFullscreenRequestController.FullscreenRequestHandler.EnterResult.Approved(windowContainerTransaction, this, new ClientFullscreenRequestController.FullscreenRequestHandler.EnterResult.Approved.RestorableState.SplitScreen(splitPosition, iCalculateCurrentSnapPosition, taskId));
    }

    @Override // com.android.wm.shell.common.ClientFullscreenRequestController.FullscreenRequestHandler
    public ClientFullscreenRequestController.FullscreenRequestHandler.ExitResult handleExitFullscreen(IBinder iBinder, ActivityManager.RunningTaskInfo runningTaskInfo, ClientFullscreenRequestController.FullscreenRequestHandler.EnterResult.Approved.RestorableState restorableState) {
        if (restorableState == null) {
            ProtoLog.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, "handleExitFullscreen with null restorable state, ignoring", new Object[0]);
            return null;
        }
        if (!(restorableState instanceof ClientFullscreenRequestController.FullscreenRequestHandler.EnterResult.Approved.RestorableState.SplitScreen)) {
            ProtoLog.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, "handleExitFullscreen for non split-screen state, ignoring", new Object[0]);
            return null;
        }
        ClientFullscreenRequestController.FullscreenRequestHandler.EnterResult.Approved.RestorableState.SplitScreen splitScreen = (ClientFullscreenRequestController.FullscreenRequestHandler.EnterResult.Approved.RestorableState.SplitScreen) restorableState;
        int otherTaskId = splitScreen.getOtherTaskId();
        if (this.shellTaskOrganizer.getRunningTaskInfo(otherTaskId) == null) {
            ProtoLog.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, "handleExitFullscreen but other task is not running, rejecting", new Object[0]);
            return new ClientFullscreenRequestController.FullscreenRequestHandler.ExitResult.Failed(4, this);
        }
        ProtoLog.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, "handleExitFullscreen: approving request for transition=%s, taskId=%d, otherTaskId=%d", new Object[]{iBinder, Integer.valueOf(runningTaskInfo.taskId), Integer.valueOf(otherTaskId)});
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        this.stageCoordinator.startTasksWithExistingTransition(iBinder, windowContainerTransaction, runningTaskInfo.taskId, null, otherTaskId, null, splitScreen.getOriginalSplitPosition(), splitScreen.getOriginalSnapPosition());
        return new ClientFullscreenRequestController.FullscreenRequestHandler.ExitResult.Approved(windowContainerTransaction, this);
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
