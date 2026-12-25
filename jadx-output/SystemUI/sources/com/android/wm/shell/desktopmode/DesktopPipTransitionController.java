package com.android.wm.shell.desktopmode;

import android.app.ActivityManager;
import android.app.TaskInfo;
import android.app.WindowConfiguration;
import android.os.IBinder;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.window.WindowContainerToken;
import android.window.WindowContainerTransaction;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.apptoweb.AppToWebRepositoryImpl$$ExternalSyntheticOutline0;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.pip.PipDesktopState;
import com.android.wm.shell.desktopmode.DesktopModeEventLogger;
import com.android.wm.shell.desktopmode.data.DesktopRepository;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.SpreadBuilder;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class DesktopPipTransitionController {
    private static final Companion Companion = new Companion(null);
    private static final int INVALID_DESK_ID = -1;
    private static final String TAG = "DesktopPipTransitionController";
    private final DesktopTasksController desktopTasksController;
    private final DesktopUserRepositories desktopUserRepositories;
    private final DisplayController displayController;
    private final PipDesktopState pipDesktopState;
    private final ShellTaskOrganizer shellTaskOrganizer;

    public DesktopPipTransitionController(ShellTaskOrganizer shellTaskOrganizer, DesktopTasksController desktopTasksController, DesktopUserRepositories desktopUserRepositories, PipDesktopState pipDesktopState, DisplayController displayController) {
        this.shellTaskOrganizer = shellTaskOrganizer;
        this.desktopTasksController = desktopTasksController;
        this.desktopUserRepositories = desktopUserRepositories;
        this.pipDesktopState = pipDesktopState;
        this.displayController = displayController;
    }

    private final int getDeskId(DesktopRepository desktopRepository, int i) {
        Integer activeDeskId = desktopRepository.getActiveDeskId(i);
        if (activeDeskId != null) {
            return activeDeskId.intValue();
        }
        if (!this.pipDesktopState.isDisplayDesktopFirst(i)) {
            logW("getDeskId: Active desk not found for display id %d", Integer.valueOf(i));
            return -1;
        }
        Integer defaultDeskId = desktopRepository.getDefaultDeskId(i);
        if (defaultDeskId != null) {
            return defaultDeskId.intValue();
        }
        Path$$ExternalSyntheticBUOutline0.m((Object) ListPopupWindow$$ExternalSyntheticOutline0.m(i, "DesktopPipTransitionController: getDeskId: Expected a default desk to exist in display with id "));
        return 0;
    }

    private final void logD(String str, Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
        String strM = FileProvider$$ExternalSyntheticOutline0.m("%s: ", str);
        SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, TAG, objArr);
        ProtoLog.d(shellProtoLogGroup, strM, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
    }

    private final void logW(String str, Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
        String strM = FileProvider$$ExternalSyntheticOutline0.m("%s: ", str);
        SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, TAG, objArr);
        ProtoLog.w(shellProtoLogGroup, strM, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
    }

    private final RunOnTransitStart maybeAddMoveToFullscreenChanges(WindowContainerTransaction windowContainerTransaction, ActivityManager.RunningTaskInfo runningTaskInfo) {
        boolean zIsActiveTask = this.desktopUserRepositories.getProfile(runningTaskInfo.userId).isActiveTask(runningTaskInfo.taskId);
        int i = runningTaskInfo.taskId;
        if (zIsActiveTask) {
            logD("maybeAddMoveToFullscreenChanges: addMoveToFullscreenChanges, taskId=%d displayId=%d", Integer.valueOf(i), Integer.valueOf(runningTaskInfo.displayId));
            return DesktopTasksController.addMoveToFullscreenChanges$default(this.desktopTasksController, windowContainerTransaction, runningTaskInfo, true, 0, false, null, 56, null);
        }
        logW("maybeAddMoveToFullscreenChanges: parentTask with id=%d is not active in any desk", Integer.valueOf(i));
        return null;
    }

    private final void moveParentTaskToFront(WindowContainerTransaction windowContainerTransaction, ActivityManager.RunningTaskInfo runningTaskInfo, int i) {
        logD("moveParentTaskToFront: parentTaskId=%d deskId=%d", Integer.valueOf(runningTaskInfo.taskId), Integer.valueOf(i));
        this.desktopTasksController.addMoveTaskToFrontChanges(windowContainerTransaction, Integer.valueOf(i), runningTaskInfo);
    }

    public final DesktopTasksController getDesktopTasksController() {
        return this.desktopTasksController;
    }

    public final void handleRemovePipTransition(WindowContainerTransaction windowContainerTransaction, WindowContainerToken windowContainerToken) {
        if (!this.pipDesktopState.isPipInDesktopMode()) {
            logD("handleRemovePipTransition: PiP transition is not in Desktop session", new Object[0]);
        } else if (this.displayController.getDisplay(this.pipDesktopState.getCurrentDisplayId()) == null) {
            logD("handleRemovePipTransition: In Desktop session on recently disconnected display, will not remove PiP task entirely", new Object[0]);
        } else {
            logD("handleRemovePipTransition: In Desktop session, removing PiP task entirely", new Object[0]);
            windowContainerTransaction.removeTask(windowContainerToken);
        }
    }

    public final RunOnTransitStart maybeReparentTaskToDesk(WindowContainerTransaction windowContainerTransaction, ActivityManager.RunningTaskInfo runningTaskInfo, boolean z) {
        RunOnTransitStart runOnTransitStartAddDeskActivationChanges$default;
        if (!this.pipDesktopState.isDesktopWindowingPipEnabled() || this.pipDesktopState.isRecentsAnimating()) {
            return null;
        }
        if (!this.pipDesktopState.isPipInDesktopMode()) {
            logD("maybeReparentTaskToDesk: PiP transition is not in Desktop session", new Object[0]);
            return null;
        }
        DesktopRepository profile = this.desktopUserRepositories.getProfile(runningTaskInfo.userId);
        int i = runningTaskInfo.taskId;
        int currentDisplayId = this.pipDesktopState.getCurrentDisplayId();
        int deskId = getDeskId(profile, currentDisplayId);
        if (deskId == -1) {
            return null;
        }
        if (z && profile.isActiveTaskInDesk(i, deskId)) {
            logD("maybeReparentTaskToDesk: Multi-activity PiP with parent taskId=%d already in the Desk with id=%d, move parent task to front", Integer.valueOf(i), Integer.valueOf(deskId));
            moveParentTaskToFront(windowContainerTransaction, runningTaskInfo, deskId);
            return null;
        }
        if (profile.isDeskActive(deskId)) {
            runOnTransitStartAddDeskActivationChanges$default = null;
        } else {
            logD("maybeReparentTaskToDesk: addDeskActivationChanges, taskId=%d deskId=%d, displayId=%d", Integer.valueOf(i), Integer.valueOf(deskId), Integer.valueOf(currentDisplayId));
            runOnTransitStartAddDeskActivationChanges$default = DesktopTasksController.addDeskActivationChanges$default(this.desktopTasksController, deskId, windowContainerTransaction, runningTaskInfo, false, profile.getUserId(), false, currentDisplayId, DesktopModeEventLogger.Companion.EnterReason.EXIT_PIP, false, 296, null);
        }
        logD("maybeReparentTaskToDesk: addMoveToDeskTaskChanges, taskId=%d deskId=%d", Integer.valueOf(i), Integer.valueOf(deskId));
        this.desktopTasksController.addMoveToDeskTaskChanges(windowContainerTransaction, runningTaskInfo, deskId);
        windowContainerTransaction.reorder(runningTaskInfo.token, true, true);
        return runOnTransitStartAddDeskActivationChanges$default;
    }

    public final RunOnTransitStart maybeUpdateParentInWct(WindowContainerTransaction windowContainerTransaction, ActivityManager.RunningTaskInfo runningTaskInfo) {
        if (!this.pipDesktopState.isDesktopWindowingPipEnabled()) {
            return null;
        }
        int outPipWindowingMode = this.pipDesktopState.getOutPipWindowingMode(true);
        logD("maybeUpdateParentInWct: parentTaskId=%d parentWinMode=%s targetWinMode=%s", Integer.valueOf(runningTaskInfo.taskId), WindowConfiguration.windowingModeToString(runningTaskInfo.getWindowingMode()), WindowConfiguration.windowingModeToString(outPipWindowingMode));
        if (outPipWindowingMode != runningTaskInfo.getWindowingMode()) {
            windowContainerTransaction.setWindowingMode(runningTaskInfo.token, outPipWindowingMode);
        }
        if (outPipWindowingMode == 1) {
            return maybeAddMoveToFullscreenChanges(windowContainerTransaction, runningTaskInfo);
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [T, com.android.wm.shell.desktopmode.RunOnTransitStart] */
    public final RunOnTransitStart updateExpandWctForDesktop(WindowContainerTransaction windowContainerTransaction, TaskInfo taskInfo, int i) {
        if (windowContainerTransaction == null || taskInfo == null) {
            return null;
        }
        int i2 = taskInfo.lastParentTaskIdBeforePip;
        boolean z = i2 != -1;
        ActivityManager.RunningTaskInfo runningTaskInfo = this.shellTaskOrganizer.getRunningTaskInfo(z ? i2 : taskInfo.taskId);
        if (runningTaskInfo == null) {
            if (!z) {
                i2 = taskInfo.taskId;
            }
            logW("updateExpandWctForDesktop: Failed to find RunningTaskInfo for taskId=%d", Integer.valueOf(i2));
            return null;
        }
        final RunOnTransitStart runOnTransitStartMaybeUpdateParentInWct = z ? maybeUpdateParentInWct(windowContainerTransaction, runningTaskInfo) : null;
        final RunOnTransitStart runOnTransitStartMaybeReparentTaskToDesk = maybeReparentTaskToDesk(windowContainerTransaction, runningTaskInfo, z);
        final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        if (i != this.pipDesktopState.getCurrentDisplayId() && !this.pipDesktopState.isDisplayDesktopFirst(0)) {
            logD("updateExpandWctForDesktop: expanding PiP which was in displayId=%d to a different display (id=%d), call moveToDisplay ", Integer.valueOf(this.pipDesktopState.getCurrentDisplayId()), Integer.valueOf(i));
            ref$ObjectRef.element = DesktopTasksController.addMoveToDisplayChanges$default(this.desktopTasksController, windowContainerTransaction, runningTaskInfo, i, null, DesktopModeEventLogger.Companion.EnterReason.EXIT_PIP, 0, 40, null);
        }
        return new RunOnTransitStart() { // from class: com.android.wm.shell.desktopmode.DesktopPipTransitionController.updateExpandWctForDesktop.1
            @Override // com.android.wm.shell.desktopmode.RunOnTransitStart
            public final void invoke(IBinder iBinder) {
                RunOnTransitStart runOnTransitStart = runOnTransitStartMaybeUpdateParentInWct;
                if (runOnTransitStart != null) {
                    runOnTransitStart.invoke(iBinder);
                }
                RunOnTransitStart runOnTransitStart2 = runOnTransitStartMaybeReparentTaskToDesk;
                if (runOnTransitStart2 != null) {
                    runOnTransitStart2.invoke(iBinder);
                }
                RunOnTransitStart runOnTransitStart3 = ref$ObjectRef.element;
                if (runOnTransitStart3 != null) {
                    runOnTransitStart3.invoke(iBinder);
                }
            }
        };
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
