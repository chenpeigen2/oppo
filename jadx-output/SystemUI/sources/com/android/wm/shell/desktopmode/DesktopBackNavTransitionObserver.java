package com.android.wm.shell.desktopmode;

import android.app.ActivityManager;
import android.os.IBinder;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.view.WindowManager;
import android.window.DesktopModeFlags;
import android.window.TransitionInfo;
import android.window.WindowContainerTransaction;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.room.BaseRoomConnectionManager$$ExternalSyntheticBUOutline0;
import com.android.internal.protolog.ProtoLog;
import com.android.systemui.inputmethod.ui.viewmodel.ImeSwitcherMenuViewModel$MenuItem$$ExternalSyntheticOutline0;
import com.android.wm.shell.apptoweb.AppToWebRepositoryImpl$$ExternalSyntheticOutline0;
import com.android.wm.shell.back.BackAnimationController;
import com.android.wm.shell.desktopmode.DesktopMixedTransitionHandler;
import com.android.wm.shell.desktopmode.DesktopWallpaperActivity;
import com.android.wm.shell.desktopmode.data.DesktopRepository;
import com.android.wm.shell.desktopmode.multidesks.DesksOrganizer;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.TransitionUtil;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.Transitions;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SpreadBuilder;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class DesktopBackNavTransitionObserver {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "DesktopBackNavTransitionObserver";
    private final BackAnimationController backAnimationController;
    private final DesksOrganizer desksOrganizer;
    private final DesktopMixedTransitionHandler desktopMixedTransitionHandler;
    private final DesktopUserRepositories desktopUserRepositories;
    private final Transitions transitions;

    public DesktopBackNavTransitionObserver(DesktopUserRepositories desktopUserRepositories, DesktopMixedTransitionHandler desktopMixedTransitionHandler, BackAnimationController backAnimationController, DesksOrganizer desksOrganizer, Transitions transitions, DesktopState desktopState, ShellInit shellInit) {
        this.desktopUserRepositories = desktopUserRepositories;
        this.desktopMixedTransitionHandler = desktopMixedTransitionHandler;
        this.backAnimationController = backAnimationController;
        this.desksOrganizer = desksOrganizer;
        this.transitions = transitions;
        if (desktopState.canEnterDesktopMode()) {
            shellInit.addInitCallback(new Runnable() { // from class: com.android.wm.shell.desktopmode.DesktopBackNavTransitionObserver.1
                @Override // java.lang.Runnable
                public final void run() {
                    DesktopBackNavTransitionObserver.this.onInit();
                }
            }, this);
        }
    }

    private final TaskToMinimize findTaskToMinimize(TransitionInfo transitionInfo) {
        TaskToMinimize minimizingTaskForClosingTransition;
        if (transitionInfo.getType() != 4 && transitionInfo.getType() != 2) {
            return null;
        }
        List<TransitionInfo.Change> listTaskChanges = taskChanges(transitionInfo);
        boolean z = false;
        if (!(listTaskChanges instanceof Collection) || !listTaskChanges.isEmpty()) {
            Iterator<T> it = listTaskChanges.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                TransitionInfo.Change change = (TransitionInfo.Change) it.next();
                if (TransitionUtil.isClosingMode(change.getMode())) {
                    DesktopWallpaperActivity.Companion companion = DesktopWallpaperActivity.Companion;
                    ActivityManager.RunningTaskInfo taskInfo = change.getTaskInfo();
                    if (taskInfo == null) {
                        Path$$ExternalSyntheticBUOutline0.m$1("Required value was null.");
                        return null;
                    }
                    if (companion.isWallpaperTask(taskInfo)) {
                        z = true;
                        break;
                    }
                }
            }
        }
        for (TransitionInfo.Change change2 : taskChanges(transitionInfo)) {
            int mode = change2.getMode();
            int type = transitionInfo.getType();
            if (type != 2) {
                if (type != 4) {
                    BaseRoomConnectionManager$$ExternalSyntheticBUOutline0.m(WindowManager.transitTypeToString(transitionInfo.getType()), "Unsupported transition type: ");
                    return null;
                }
                TaskToMinimize minimizingTaskForToBackTransition = getMinimizingTaskForToBackTransition(change2);
                if (minimizingTaskForToBackTransition != null) {
                    return minimizingTaskForToBackTransition;
                }
            } else if (mode == 2 && (minimizingTaskForClosingTransition = getMinimizingTaskForClosingTransition(change2, z)) != null) {
                return minimizingTaskForClosingTransition;
            }
        }
        return null;
    }

    private final TaskToMinimize getMinimizingTaskForClosingTransition(TransitionInfo.Change change, boolean z) {
        DesktopRepository profile;
        Integer deskIdForTask;
        ActivityManager.RunningTaskInfo taskInfo = change.getTaskInfo();
        if (taskInfo != null && taskInfo.taskId != -1 && (deskIdForTask = (profile = this.desktopUserRepositories.getProfile(taskInfo.userId)).getDeskIdForTask(taskInfo.taskId)) != null) {
            int latestTriggerBackTask = this.backAnimationController.getLatestTriggerBackTask();
            int i = taskInfo.taskId;
            if (latestTriggerBackTask == i && !profile.isClosingTask(i)) {
                return new TaskToMinimize(taskInfo, deskIdForTask.intValue(), z, false);
            }
        }
        return null;
    }

    private final TaskToMinimize getMinimizingTaskForToBackTransition(TransitionInfo.Change change) {
        DesktopRepository profile;
        Integer deskIdForTask;
        ActivityManager.RunningTaskInfo taskInfo = change.getTaskInfo();
        if (taskInfo == null || taskInfo.taskId == -1 || change.getMode() != 4 || (deskIdForTask = (profile = this.desktopUserRepositories.getProfile(taskInfo.userId)).getDeskIdForTask(taskInfo.taskId)) == null) {
            return null;
        }
        return new TaskToMinimize(taskInfo, deskIdForTask.intValue(), isLastTask(profile, taskInfo, deskIdForTask.intValue()), !this.desksOrganizer.isMinimizedInDeskAtEnd(change));
    }

    private final void handleBackNavigation(IBinder iBinder, TransitionInfo transitionInfo) {
        TaskToMinimize taskToMinimizeFindTaskToMinimize = findTaskToMinimize(transitionInfo);
        if (taskToMinimizeFindTaskToMinimize == null) {
            return;
        }
        logD("handleBackNavigation taskToMinimize=%s", taskToMinimizeFindTaskToMinimize);
        this.desktopUserRepositories.getProfile(taskToMinimizeFindTaskToMinimize.getTaskInfo().userId).minimizeTaskInDesk(taskToMinimizeFindTaskToMinimize.getDisplayId(), taskToMinimizeFindTaskToMinimize.getDeskId(), taskToMinimizeFindTaskToMinimize.getTaskId());
        this.desktopMixedTransitionHandler.addPendingMixedTransition(new DesktopMixedTransitionHandler.PendingMixedTransition.Minimize(iBinder, taskToMinimizeFindTaskToMinimize.getTaskId(), taskToMinimizeFindTaskToMinimize.isLastTask()));
        if (taskToMinimizeFindTaskToMinimize.getShouldReparentToDesk()) {
            WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
            this.desksOrganizer.moveTaskToDesk(windowContainerTransaction, taskToMinimizeFindTaskToMinimize.getDeskId(), taskToMinimizeFindTaskToMinimize.getTaskInfo(), true);
            if (windowContainerTransaction.isEmpty()) {
                return;
            }
            this.transitions.startTransition(6, windowContainerTransaction, null);
        }
    }

    private final boolean isDesktopTask(DesktopRepository desktopRepository, ActivityManager.RunningTaskInfo runningTaskInfo) {
        return desktopRepository.isActiveTask(runningTaskInfo.taskId);
    }

    private final boolean isExitingDesktopTask(DesktopRepository desktopRepository, TransitionInfo.Change change) {
        ActivityManager.RunningTaskInfo taskInfo = change.getTaskInfo();
        return taskInfo != null && desktopRepository.isActiveTask(taskInfo.taskId) && this.desksOrganizer.getDeskAtEnd(change) == null;
    }

    private final boolean isLastTask(DesktopRepository desktopRepository, ActivityManager.RunningTaskInfo runningTaskInfo, int i) {
        return desktopRepository.isOnlyVisibleTaskInDesk(runningTaskInfo.taskId, i);
    }

    private final void logD(String str, Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
        String strM = FileProvider$$ExternalSyntheticOutline0.m("%s: ", str);
        SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, TAG, objArr);
        ProtoLog.d(shellProtoLogGroup, strM, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
    }

    private final void removeTaskIfNeeded(TransitionInfo transitionInfo) {
        if (TransitionUtil.isOpeningType(transitionInfo.getType()) || DesktopModeTransitionTypes.isExitDesktopModeTransition(transitionInfo.getType())) {
            for (TransitionInfo.Change change : transitionInfo.getChanges()) {
                ActivityManager.RunningTaskInfo taskInfo = change.getTaskInfo();
                if (taskInfo != null && taskInfo.taskId != -1) {
                    DesktopRepository profile = this.desktopUserRepositories.getProfile(taskInfo.userId);
                    if (isExitingDesktopTask(profile, change)) {
                        logD("removeTaskIfNeeded taskId=%d", Integer.valueOf(taskInfo.taskId));
                        profile.removeTask(taskInfo.taskId);
                    }
                }
            }
        }
    }

    private final List<TransitionInfo.Change> taskChanges(TransitionInfo transitionInfo) {
        ActivityManager.RunningTaskInfo taskInfo;
        List changes = transitionInfo.getChanges();
        ArrayList arrayList = new ArrayList();
        for (Object obj : changes) {
            TransitionInfo.Change change = (TransitionInfo.Change) obj;
            if (change.getTaskInfo() != null && ((taskInfo = change.getTaskInfo()) == null || taskInfo.taskId != -1)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final void onInit() {
        logD("onInit", new Object[0]);
    }

    public final void onTransitionReady(IBinder iBinder, TransitionInfo transitionInfo) {
        if (DesktopModeFlags.ENABLE_DESKTOP_WINDOWING_BACK_NAVIGATION.isTrue()) {
            handleBackNavigation(iBinder, transitionInfo);
            removeTaskIfNeeded(transitionInfo);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class TaskToMinimize {
        private final int deskId;
        private final int displayId;
        private final boolean isLastTask;
        private final boolean shouldReparentToDesk;
        private final int taskId;
        public ActivityManager.RunningTaskInfo taskInfo;

        public TaskToMinimize(ActivityManager.RunningTaskInfo runningTaskInfo, int i, boolean z, boolean z2) {
            this(runningTaskInfo.taskId, i, runningTaskInfo.displayId, z, z2);
            setTaskInfo(runningTaskInfo);
        }

        public static /* synthetic */ TaskToMinimize copy$default(TaskToMinimize taskToMinimize, int i, int i2, int i3, boolean z, boolean z2, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                i = taskToMinimize.taskId;
            }
            if ((i4 & 2) != 0) {
                i2 = taskToMinimize.deskId;
            }
            if ((i4 & 4) != 0) {
                i3 = taskToMinimize.displayId;
            }
            if ((i4 & 8) != 0) {
                z = taskToMinimize.isLastTask;
            }
            if ((i4 & 16) != 0) {
                z2 = taskToMinimize.shouldReparentToDesk;
            }
            boolean z3 = z2;
            int i5 = i3;
            return taskToMinimize.copy(i, i2, i5, z, z3);
        }

        public final int component1() {
            return this.taskId;
        }

        public final int component2() {
            return this.deskId;
        }

        public final int component3() {
            return this.displayId;
        }

        public final boolean component4() {
            return this.isLastTask;
        }

        public final boolean component5() {
            return this.shouldReparentToDesk;
        }

        public final TaskToMinimize copy(int i, int i2, int i3, boolean z, boolean z2) {
            return new TaskToMinimize(i, i2, i3, z, z2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof TaskToMinimize)) {
                return false;
            }
            TaskToMinimize taskToMinimize = (TaskToMinimize) obj;
            return this.taskId == taskToMinimize.taskId && this.deskId == taskToMinimize.deskId && this.displayId == taskToMinimize.displayId && this.isLastTask == taskToMinimize.isLastTask && this.shouldReparentToDesk == taskToMinimize.shouldReparentToDesk;
        }

        public final int getDeskId() {
            return this.deskId;
        }

        public final int getDisplayId() {
            return this.displayId;
        }

        public final boolean getShouldReparentToDesk() {
            return this.shouldReparentToDesk;
        }

        public final int getTaskId() {
            return this.taskId;
        }

        public final ActivityManager.RunningTaskInfo getTaskInfo() {
            ActivityManager.RunningTaskInfo runningTaskInfo = this.taskInfo;
            if (runningTaskInfo != null) {
                return runningTaskInfo;
            }
            return null;
        }

        public int hashCode() {
            return Boolean.hashCode(this.shouldReparentToDesk) + ChangeSize$$ExternalSyntheticOutline0.m(MonoSpline$$ExternalSyntheticOutline0.m(this.displayId, MonoSpline$$ExternalSyntheticOutline0.m(this.deskId, Integer.hashCode(this.taskId) * 31, 31), 31), 31, this.isLastTask);
        }

        public final boolean isLastTask() {
            return this.isLastTask;
        }

        public final void setTaskInfo(ActivityManager.RunningTaskInfo runningTaskInfo) {
            this.taskInfo = runningTaskInfo;
        }

        public String toString() {
            int i = this.taskId;
            int i2 = this.deskId;
            int i3 = this.displayId;
            boolean z = this.isLastTask;
            boolean z2 = this.shouldReparentToDesk;
            StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("TaskToMinimize(taskId=", i, i2, ", deskId=", ", displayId=");
            ImeSwitcherMenuViewModel$MenuItem$$ExternalSyntheticOutline0.m(i3, ", isLastTask=", ", shouldReparentToDesk=", sbM, z);
            return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(")", sbM, z2);
        }

        public TaskToMinimize(int i, int i2, int i3, boolean z, boolean z2) {
            this.taskId = i;
            this.deskId = i2;
            this.displayId = i3;
            this.isLastTask = z;
            this.shouldReparentToDesk = z2;
        }
    }
}
