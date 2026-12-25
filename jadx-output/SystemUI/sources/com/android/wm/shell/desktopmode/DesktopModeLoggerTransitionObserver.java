package com.android.wm.shell.desktopmode;

import android.app.ActivityManager;
import android.app.TaskInfo;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.IBinder;
import android.os.SystemProperties;
import android.os.Trace;
import android.util.SparseArray;
import android.view.SurfaceControl;
import android.window.TransitionInfo;
import androidx.core.util.SparseArrayKt;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.desktopmode.DesktopModeEventLogger;
import com.android.wm.shell.desktopmode.DesktopTasksLimiter;
import com.android.wm.shell.desktopmode.multidesks.DesksOrganizer;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.TransitionUtil;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.Transitions;
import com.oplus.transition.ShellContinuousTransitionController;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import java.util.Optional;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.optionals.OptionalsKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class DesktopModeLoggerTransitionObserver implements Transitions.TransitionObserver {
    public static final Companion Companion = new Companion(null);
    public static final String VISIBLE_TASKS_COUNTER_NAME = "desktop_mode_visible_tasks";
    public static final String VISIBLE_TASKS_COUNTER_SYSTEM_PROPERTY = "debug.tracing.desktop_mode_visible_tasks";
    public static final String VISIBLE_TASKS_COUNTER_SYSTEM_PROPERTY_DEFAULT_VALUE = "0";
    private final DesksOrganizer desksOrganizer;
    private final DesktopModeEventLogger desktopModeEventLogger;
    private final Optional<DesktopTasksLimiter> desktopTasksLimiter;
    private TaskInfo focusedFreeformTask;
    private boolean isSessionActive;
    private final SparseArray<TransitionInfo.Change> tasksSavedForRecents;
    private final SparseArray<TransitionInfo.Change> visibleFreeformTaskChanges;
    private boolean wasPreviousTransitionExitByScreenOff;
    private boolean wasPreviousTransitionExitToOverview;

    public DesktopModeLoggerTransitionObserver(ShellInit shellInit, DesktopModeEventLogger desktopModeEventLogger, Optional<DesktopTasksLimiter> optional, DesktopState desktopState, DesksOrganizer desksOrganizer) {
        this.desktopModeEventLogger = desktopModeEventLogger;
        this.desktopTasksLimiter = optional;
        this.desksOrganizer = desksOrganizer;
        if (desktopState.canEnterDesktopMode()) {
            shellInit.addInitCallback(new Runnable() { // from class: com.android.wm.shell.desktopmode.DesktopModeLoggerTransitionObserver.1
                @Override // java.lang.Runnable
                public final void run() {
                    DesktopModeLoggerTransitionObserver.this.onInit();
                }
            }, this);
        }
        this.visibleFreeformTaskChanges = new SparseArray<>();
        this.tasksSavedForRecents = new SparseArray<>();
    }

    private final DesktopModeEventLogger.Companion.TaskUpdate buildTaskUpdateForTask(TaskInfo taskInfo, int i, DesktopModeEventLogger.Companion.MinimizeReason minimizeReason, DesktopModeEventLogger.Companion.UnminimizeReason unminimizeReason, DesktopModeEventLogger.Companion.FocusReason focusReason) {
        Rect bounds = taskInfo.configuration.windowConfiguration.getBounds();
        Point point = taskInfo.positionInParent;
        return new DesktopModeEventLogger.Companion.TaskUpdate(taskInfo.taskId, taskInfo.effectiveUid, bounds.height(), bounds.width(), point.x, point.y, minimizeReason, unminimizeReason, i, focusReason);
    }

    public static /* synthetic */ DesktopModeEventLogger.Companion.TaskUpdate buildTaskUpdateForTask$default(DesktopModeLoggerTransitionObserver desktopModeLoggerTransitionObserver, TaskInfo taskInfo, int i, DesktopModeEventLogger.Companion.MinimizeReason minimizeReason, DesktopModeEventLogger.Companion.UnminimizeReason unminimizeReason, DesktopModeEventLogger.Companion.FocusReason focusReason, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            minimizeReason = null;
        }
        if ((i2 & 8) != 0) {
            unminimizeReason = null;
        }
        if ((i2 & 16) != 0) {
            focusReason = null;
        }
        return desktopModeLoggerTransitionObserver.buildTaskUpdateForTask(taskInfo, i, minimizeReason, unminimizeReason, focusReason);
    }

    private final DesktopModeEventLogger.Companion.EnterReason getEnterReason(TransitionInfo transitionInfo) {
        DesktopModeEventLogger.Companion.EnterReason enterReason;
        if ((transitionInfo != null && transitionInfo.getType() == 11) || (transitionInfo != null && transitionInfo.getType() == 4 && this.wasPreviousTransitionExitByScreenOff)) {
            enterReason = DesktopModeEventLogger.Companion.EnterReason.SCREEN_ON;
        } else if (transitionInfo != null && transitionInfo.getType() == 1110) {
            enterReason = DesktopModeEventLogger.Companion.EnterReason.APP_HANDLE_DRAG;
        } else if (transitionInfo != null && transitionInfo.getType() == 1101) {
            enterReason = DesktopModeEventLogger.Companion.EnterReason.APP_HANDLE_MENU_BUTTON;
        } else if (transitionInfo != null && transitionInfo.getType() == 1102) {
            enterReason = DesktopModeEventLogger.Companion.EnterReason.OVERVIEW_TASK_MENU;
        } else if (transitionInfo != null && transitionInfo.getType() == 1103) {
            enterReason = DesktopModeEventLogger.Companion.EnterReason.KEYBOARD_SHORTCUT_ENTER;
        } else if ((transitionInfo != null && transitionInfo.getType() == 3) || this.wasPreviousTransitionExitToOverview) {
            enterReason = DesktopModeEventLogger.Companion.EnterReason.OVERVIEW;
        } else if (transitionInfo == null || transitionInfo.getType() != 1) {
            ProtoLog.w(ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE, "Unknown enter reason for transition type: %s", new Object[]{transitionInfo != null ? Integer.valueOf(transitionInfo.getType()) : "null"});
            enterReason = DesktopModeEventLogger.Companion.EnterReason.UNKNOWN_ENTER;
        } else {
            enterReason = DesktopModeEventLogger.Companion.EnterReason.APP_FREEFORM_INTENT;
        }
        this.wasPreviousTransitionExitByScreenOff = false;
        return enterReason;
    }

    private final DesktopModeEventLogger.Companion.ExitReason getExitReason(TransitionInfo transitionInfo) {
        if (transitionInfo != null && transitionInfo.getType() == 12) {
            this.wasPreviousTransitionExitByScreenOff = true;
            return DesktopModeEventLogger.Companion.ExitReason.SCREEN_OFF;
        }
        if (transitionInfo != null && transitionInfo.getType() == 4) {
            return DesktopModeEventLogger.Companion.ExitReason.TASK_MOVED_TO_BACK;
        }
        if (transitionInfo != null && transitionInfo.getType() == 2) {
            return DesktopModeEventLogger.Companion.ExitReason.TASK_FINISHED;
        }
        if (transitionInfo != null && transitionInfo.getType() == 1105) {
            return DesktopModeEventLogger.Companion.ExitReason.DRAG_TO_EXIT;
        }
        if (transitionInfo != null && transitionInfo.getType() == 1106) {
            return DesktopModeEventLogger.Companion.ExitReason.APP_HANDLE_MENU_BUTTON_EXIT;
        }
        if (transitionInfo != null && transitionInfo.getType() == 1107) {
            return DesktopModeEventLogger.Companion.ExitReason.KEYBOARD_SHORTCUT_EXIT;
        }
        if (transitionInfo != null && isExitToRecentsTransition(transitionInfo)) {
            return DesktopModeEventLogger.Companion.ExitReason.RETURN_HOME_OR_OVERVIEW;
        }
        if (transitionInfo != null && transitionInfo.getType() == 1020) {
            return DesktopModeEventLogger.Companion.ExitReason.TASK_MINIMIZED;
        }
        ProtoLog.w(ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE, "Unknown exit reason for transition type: %s", new Object[]{transitionInfo != null ? Integer.valueOf(transitionInfo.getType()) : "null"});
        return DesktopModeEventLogger.Companion.ExitReason.UNKNOWN_EXIT;
    }

    private final DesktopModeEventLogger.Companion.FocusReason getFocusChangedReason(int i, TaskInfo taskInfo) {
        if (taskInfo == null || i != taskInfo.taskId || taskInfo.equals(this.focusedFreeformTask)) {
            return null;
        }
        return DesktopModeEventLogger.Companion.FocusReason.UNKNOWN;
    }

    private final DesktopModeEventLogger.Companion.MinimizeReason getMinimizeReason(IBinder iBinder, TransitionInfo transitionInfo, TaskInfo taskInfo) {
        DesktopTasksLimiter desktopTasksLimiter;
        if (transitionInfo != null && transitionInfo.getType() == 1020) {
            return DesktopModeEventLogger.Companion.MinimizeReason.MINIMIZE_BUTTON;
        }
        if (transitionInfo != null && transitionInfo.getType() == 1113) {
            return DesktopModeEventLogger.Companion.MinimizeReason.TASK_LIMIT;
        }
        DesktopTasksLimiter.TaskDetails minimizingTask = (iBinder == null || (desktopTasksLimiter = (DesktopTasksLimiter) OptionalsKt.getOrNull(this.desktopTasksLimiter)) == null) ? null : desktopTasksLimiter.getMinimizingTask(iBinder);
        if (minimizingTask == null || minimizingTask.getTaskId() != taskInfo.taskId) {
            return null;
        }
        return minimizingTask.getMinimizeReason();
    }

    private final TaskInfo getNewFocusedFreeformTask(TransitionInfo transitionInfo) {
        Object objPrevious;
        List changes = transitionInfo.getChanges();
        ArrayList arrayList = new ArrayList();
        for (Object obj : changes) {
            TransitionInfo.Change change = (TransitionInfo.Change) obj;
            if (change.getTaskInfo() != null && requireTaskInfo(change).taskId != -1) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            TransitionInfo.Change change2 = (TransitionInfo.Change) obj2;
            change2.getClass();
            if (isFreeformWindow(requireTaskInfo(change2))) {
                arrayList2.add(obj2);
            }
        }
        ListIterator listIterator = arrayList2.listIterator(arrayList2.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
            TransitionInfo.Change change3 = (TransitionInfo.Change) objPrevious;
            if (change3.hasFlags(ShellContinuousTransitionController.TRANSIT_FLAG_VIEW_SEAMLESS_REMOTE) || change3.getMode() == 1) {
                break;
            }
        }
        TransitionInfo.Change change4 = (TransitionInfo.Change) objPrevious;
        if (change4 != null) {
            return change4.getTaskInfo();
        }
        return null;
    }

    private final SparseArray<TransitionInfo.Change> getPostTransitionVisibleFreeformTaskInfos(TransitionInfo transitionInfo) {
        if (transitionInfo.getType() == 12) {
            return new SparseArray<>();
        }
        List changes = transitionInfo.getChanges();
        ArrayList arrayList = new ArrayList();
        for (Object obj : changes) {
            TransitionInfo.Change change = (TransitionInfo.Change) obj;
            if (change.getTaskInfo() != null && requireTaskInfo(change).taskId != -1) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj2 = arrayList.get(i2);
            i2++;
            TransitionInfo.Change change2 = (TransitionInfo.Change) obj2;
            change2.getClass();
            if (isFreeformWindow(requireTaskInfo(change2)) || this.visibleFreeformTaskChanges.indexOfKey(requireTaskInfo(change2).taskId) >= 0) {
                arrayList2.add(obj2);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList2.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj3 = arrayList2.get(i3);
            i3++;
            TransitionInfo.Change change3 = (TransitionInfo.Change) obj3;
            DesksOrganizer desksOrganizer = this.desksOrganizer;
            change3.getClass();
            if (!desksOrganizer.isDeskChange(change3, requireTaskInfo(change3).taskId)) {
                arrayList3.add(obj3);
            }
        }
        SparseArray<TransitionInfo.Change> sparseArray = new SparseArray<>();
        SparseArrayKt.putAll(sparseArray, this.visibleFreeformTaskChanges);
        int size3 = arrayList3.size();
        while (i < size3) {
            Object obj4 = arrayList3.get(i);
            i++;
            TransitionInfo.Change change4 = (TransitionInfo.Change) obj4;
            change4.getClass();
            TaskInfo taskInfoRequireTaskInfo = requireTaskInfo(change4);
            if (this.visibleFreeformTaskChanges.indexOfKey(taskInfoRequireTaskInfo.taskId) < 0 || !isFreeformWindow(requireTaskInfo(this.visibleFreeformTaskChanges.get(taskInfoRequireTaskInfo.taskId))) || isFreeformWindow(taskInfoRequireTaskInfo)) {
                boolean zIsTaskVisibleAfterChange = isTaskVisibleAfterChange(change4);
                int i4 = taskInfoRequireTaskInfo.taskId;
                if (zIsTaskVisibleAfterChange) {
                    sparseArray.put(i4, change4);
                } else {
                    sparseArray.remove(i4);
                }
            } else {
                sparseArray.remove(taskInfoRequireTaskInfo.taskId);
            }
        }
        ProtoLog.v(ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE, "DesktopModeLogger: taskInfo map after processing changes %d", new Object[]{Integer.valueOf(sparseArray.size())});
        return sparseArray;
    }

    private final DesktopModeEventLogger.Companion.UnminimizeReason getUnminimizeReason(IBinder iBinder, TaskInfo taskInfo) {
        DesktopTasksLimiter desktopTasksLimiter;
        DesktopTasksLimiter.TaskDetails unminimizingTask = (iBinder == null || (desktopTasksLimiter = (DesktopTasksLimiter) OptionalsKt.getOrNull(this.desktopTasksLimiter)) == null) ? null : desktopTasksLimiter.getUnminimizingTask(iBinder);
        if (unminimizingTask == null || unminimizingTask.getTaskId() != taskInfo.taskId) {
            return null;
        }
        return unminimizingTask.getUnminimizeReason();
    }

    private final void identifyAndLogTaskUpdates(IBinder iBinder, TransitionInfo transitionInfo, SparseArray<TransitionInfo.Change> sparseArray, SparseArray<TransitionInfo.Change> sparseArray2, TaskInfo taskInfo) {
        int size = sparseArray2.size();
        for (int i = 0; i < size; i++) {
            int iKeyAt = sparseArray2.keyAt(i);
            TransitionInfo.Change changeValueAt = sparseArray2.valueAt(i);
            TaskInfo taskInfoRequireTaskInfo = requireTaskInfo(changeValueAt);
            DesktopModeEventLogger.Companion.FocusReason focusChangedReason = getFocusChangedReason(iKeyAt, taskInfo);
            DesktopModeEventLogger.Companion.TaskUpdate taskUpdateBuildTaskUpdateForTask$default = buildTaskUpdateForTask$default(this, taskInfoRequireTaskInfo, sparseArray2.size(), null, null, focusChangedReason, 12, null);
            TransitionInfo.Change change = sparseArray.get(iKeyAt);
            TaskInfo taskInfoRequireTaskInfo2 = change != null ? requireTaskInfo(change) : null;
            if (taskInfoRequireTaskInfo2 == null) {
                this.desktopModeEventLogger.logTaskAdded(DesktopModeEventLogger.Companion.TaskUpdate.copy$default(taskUpdateBuildTaskUpdateForTask$default, 0, 0, 0, 0, 0, 0, null, getUnminimizeReason(iBinder, taskInfoRequireTaskInfo), 0, null, 895, null), this.desksOrganizer.getDeskAtEnd(changeValueAt));
            } else if (focusChangedReason != null) {
                this.desktopModeEventLogger.logTaskInfoChanged(taskUpdateBuildTaskUpdateForTask$default, this.desksOrganizer.getDeskIdFromChange(changeValueAt));
            } else if (!Intrinsics.areEqual(buildTaskUpdateForTask$default(this, taskInfoRequireTaskInfo2, sparseArray2.size(), null, null, focusChangedReason, 12, null), taskUpdateBuildTaskUpdateForTask$default)) {
                this.desktopModeEventLogger.logTaskInfoChanged(taskUpdateBuildTaskUpdateForTask$default, this.desksOrganizer.getDeskAtEnd(changeValueAt));
            }
        }
        int size2 = sparseArray.size();
        for (int i2 = 0; i2 < size2; i2++) {
            int iKeyAt2 = sparseArray.keyAt(i2);
            TransitionInfo.Change changeValueAt2 = sparseArray.valueAt(i2);
            TaskInfo taskInfoRequireTaskInfo3 = requireTaskInfo(changeValueAt2);
            if (sparseArray2.indexOfKey(iKeyAt2) < 0) {
                this.desktopModeEventLogger.logTaskRemoved(buildTaskUpdateForTask$default(this, taskInfoRequireTaskInfo3, sparseArray2.size(), getMinimizeReason(iBinder, transitionInfo, taskInfoRequireTaskInfo3), null, null, 24, null), this.desksOrganizer.getDeskAtEnd(changeValueAt2));
            }
        }
        if (sparseArray.size() != sparseArray2.size()) {
            Trace.setCounter(32L, VISIBLE_TASKS_COUNTER_NAME, sparseArray2.size());
            SystemProperties.set(VISIBLE_TASKS_COUNTER_SYSTEM_PROPERTY, String.valueOf(sparseArray2.size()));
        }
    }

    private final void identifyLogEventAndUpdateState(IBinder iBinder, TransitionInfo transitionInfo, SparseArray<TransitionInfo.Change> sparseArray, SparseArray<TransitionInfo.Change> sparseArray2, TaskInfo taskInfo) {
        identifyAndLogTaskUpdates(iBinder, transitionInfo, sparseArray, sparseArray2, taskInfo);
        if (transitionInfo != null && transitionInfo.getType() == 12) {
            this.desktopModeEventLogger.logScreenOff();
        }
        this.visibleFreeformTaskChanges.clear();
        SparseArrayKt.putAll(this.visibleFreeformTaskChanges, sparseArray2);
        this.focusedFreeformTask = taskInfo;
    }

    private final boolean isExitToRecentsTransition(TransitionInfo transitionInfo) {
        return transitionInfo.getType() == 3 && transitionInfo.getFlags() == 128;
    }

    private final boolean isFreeformWindow(TaskInfo taskInfo) {
        return taskInfo.getWindowingMode() == 5;
    }

    public static /* synthetic */ void isSessionActive$annotations() {
    }

    private final boolean isTaskVisibleAfterChange(TransitionInfo.Change change) {
        if (TransitionUtil.isOpeningType(change.getMode())) {
            return true;
        }
        return !TransitionUtil.isClosingType(change.getMode()) && change.getMode() == 6;
    }

    private final TaskInfo requireTaskInfo(TransitionInfo.Change change) {
        ActivityManager.RunningTaskInfo taskInfo = change.getTaskInfo();
        if (taskInfo != null) {
            return taskInfo;
        }
        Path$$ExternalSyntheticBUOutline0.m$1("Expected TaskInfo in the Change");
        return null;
    }

    public final void addChangeToCachedMap(TransitionInfo.Change change) {
        this.visibleFreeformTaskChanges.set(requireTaskInfo(change).taskId, change);
    }

    public final boolean isSessionActive() {
        return this.isSessionActive;
    }

    public final void onInit() {
        SystemProperties.set(VISIBLE_TASKS_COUNTER_SYSTEM_PROPERTY, "0");
        this.desktopModeEventLogger.logTaskInfoStateInit();
    }

    public final void onTaskVanished(ActivityManager.RunningTaskInfo runningTaskInfo) {
        if (this.visibleFreeformTaskChanges.indexOfKey(runningTaskInfo.taskId) >= 0) {
            SparseArray<TransitionInfo.Change> sparseArray = new SparseArray<>();
            SparseArrayKt.putAll(sparseArray, this.visibleFreeformTaskChanges);
            sparseArray.remove(runningTaskInfo.taskId);
            ProtoLog.v(ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE, "DesktopModeLogger: processing tasks after task vanished %d", new Object[]{Integer.valueOf(sparseArray.size())});
            identifyLogEventAndUpdateState(null, null, this.visibleFreeformTaskChanges, sparseArray, null);
        }
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionObserver
    public void onTransitionFinished(IBinder iBinder, boolean z) {
        this.desktopModeEventLogger.logSessionExitIfNeeded();
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionObserver
    public void onTransitionMerged(IBinder iBinder, IBinder iBinder2) {
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionObserver
    public void onTransitionReady(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2) {
        if (isExitToRecentsTransition(transitionInfo) && this.tasksSavedForRecents.size() == 0) {
            ProtoLog.v(ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE, "DesktopModeLogger: Recents animation running, saving tasks for later", new Object[0]);
            SparseArrayKt.putAll(this.tasksSavedForRecents, this.visibleFreeformTaskChanges);
        }
        SparseArray<TransitionInfo.Change> postTransitionVisibleFreeformTaskInfos = getPostTransitionVisibleFreeformTaskInfos(transitionInfo);
        if (transitionInfo.getType() == 0 && transitionInfo.getFlags() == 0 && this.tasksSavedForRecents.size() != 0) {
            ProtoLog.v(ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE, "DesktopModeLogger: Canceled recents animation, restoring tasks", new Object[0]);
            postTransitionVisibleFreeformTaskInfos = SparseArrayKt.plus(postTransitionVisibleFreeformTaskInfos, this.tasksSavedForRecents);
            this.tasksSavedForRecents.clear();
        }
        identifyLogEventAndUpdateState(iBinder, transitionInfo, this.visibleFreeformTaskChanges, postTransitionVisibleFreeformTaskInfos, getNewFocusedFreeformTask(transitionInfo));
        this.desktopModeEventLogger.logSessionExitIfNeeded();
        this.wasPreviousTransitionExitToOverview = isExitToRecentsTransition(transitionInfo);
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionObserver
    public void onTransitionStarting(IBinder iBinder) {
    }

    public final void setFocusedTaskForTesting(TaskInfo taskInfo) {
        this.focusedFreeformTask = taskInfo;
    }

    public final void setSessionActive(boolean z) {
        this.isSessionActive = z;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void getVISIBLE_TASKS_COUNTER_NAME$annotations() {
        }

        public static /* synthetic */ void getVISIBLE_TASKS_COUNTER_SYSTEM_PROPERTY$annotations() {
        }

        private Companion() {
        }
    }
}
