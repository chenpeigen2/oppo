package com.android.wm.shell.desktopmode;

import android.app.ActivityManager;
import android.content.Context;
import android.os.IBinder;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.util.ArraySet;
import android.view.SurfaceControl;
import android.window.DesktopModeFlags;
import android.window.TransitionInfo;
import android.window.WindowContainerTransaction;
import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.apptoweb.AppToWebRepositoryImpl$$ExternalSyntheticOutline0;
import com.android.wm.shell.desktopmode.DesktopModeEventLogger;
import com.android.wm.shell.desktopmode.data.DesktopRepository;
import com.android.wm.shell.desktopmode.multidesks.DesksOrganizer;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.sysui.UserChangeListener;
import com.android.wm.shell.transition.Transitions;
import com.android.wm.shell.windowdecor.tiling.SnapEventHandler;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SpreadBuilder;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class DesktopTasksLimiter {
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final String TAG = "DesktopTasksLimiter";
    private final DesksOrganizer desksOrganizer;
    private final DesktopMixedTransitionHandler desktopMixedTransitionHandler;
    private final DesktopUserRepositories desktopUserRepositories;
    private final LeftoverMinimizedTasksRemover leftoverMinimizedTasksRemover;
    private final Integer maxTasksLimit;
    private final MinimizeTransitionObserver minimizeTransitionObserver;
    private final ShellTaskOrganizer shellTaskOrganizer;
    private final SnapEventHandler snapEventHandler;
    private final Transitions transitions;
    private int userId;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class LaunchDetails {
        private final int deskId;
        private final Integer taskId;

        public LaunchDetails(int i, Integer num) {
            this.deskId = i;
            this.taskId = num;
        }

        public static /* synthetic */ LaunchDetails copy$default(LaunchDetails launchDetails, int i, Integer num, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = launchDetails.deskId;
            }
            if ((i2 & 2) != 0) {
                num = launchDetails.taskId;
            }
            return launchDetails.copy(i, num);
        }

        public final int component1() {
            return this.deskId;
        }

        public final Integer component2() {
            return this.taskId;
        }

        public final LaunchDetails copy(int i, Integer num) {
            return new LaunchDetails(i, num);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof LaunchDetails)) {
                return false;
            }
            LaunchDetails launchDetails = (LaunchDetails) obj;
            return this.deskId == launchDetails.deskId && Intrinsics.areEqual(this.taskId, launchDetails.taskId);
        }

        public final int getDeskId() {
            return this.deskId;
        }

        public final Integer getTaskId() {
            return this.taskId;
        }

        public int hashCode() {
            int iHashCode = Integer.hashCode(this.deskId) * 31;
            Integer num = this.taskId;
            return iHashCode + (num == null ? 0 : num.hashCode());
        }

        public String toString() {
            return "LaunchDetails(deskId=" + this.deskId + ", taskId=" + this.taskId + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class LeftoverMinimizedTasksRemover implements DesktopRepository.ActiveTasksListener, UserChangeListener {
        public LeftoverMinimizedTasksRemover() {
        }

        @Override // com.android.wm.shell.desktopmode.data.DesktopRepository.ActiveTasksListener
        public void onActiveTasksChanged(int i) {
            if (DesktopModeFlags.ENABLE_DESKTOP_WINDOWING_BACK_NAVIGATION.isTrue()) {
                return;
            }
            WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
            removeLeftoverMinimizedTasks(i, windowContainerTransaction);
            DesktopTasksLimiter.this.shellTaskOrganizer.applyTransaction(windowContainerTransaction);
        }

        @Override // com.android.wm.shell.sysui.UserChangeListener
        public void onUserChanged(int i, Context context) {
            DesktopTasksLimiter.this.desktopUserRepositories.getProfile(DesktopTasksLimiter.this.userId).removeActiveTasksListener(this);
            DesktopTasksLimiter.this.userId = i;
            DesktopTasksLimiter.this.desktopUserRepositories.getProfile(i).addActiveTaskListener(this);
        }

        public final void removeLeftoverMinimizedTasks(int i, WindowContainerTransaction windowContainerTransaction) {
            DesktopRepository current = DesktopTasksLimiter.this.desktopUserRepositories.getCurrent();
            if (current.getExpandedTasksOrdered(i).isEmpty()) {
                ArraySet<Integer> minimizedTasks = current.getMinimizedTasks(i);
                if (minimizedTasks.isEmpty()) {
                    return;
                }
                DesktopTasksLimiter.this.logV("Removing leftover minimized tasks: %s", minimizedTasks);
                DesktopTasksLimiter desktopTasksLimiter = DesktopTasksLimiter.this;
                for (Integer num : minimizedTasks) {
                    ShellTaskOrganizer shellTaskOrganizer = desktopTasksLimiter.shellTaskOrganizer;
                    num.getClass();
                    ActivityManager.RunningTaskInfo runningTaskInfo = shellTaskOrganizer.getRunningTaskInfo(num.intValue());
                    if (runningTaskInfo != null) {
                        windowContainerTransaction.removeTask(runningTaskInfo.token);
                    }
                }
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class MinimizeTransitionObserver implements Transitions.TransitionObserver {
        private final Map<IBinder, LaunchDetails> pendingTaskLimitTransitionTokens = new LinkedHashMap();
        private final Map<IBinder, TaskDetails> pendingTransitionTokensAndTasks = new LinkedHashMap();
        private final Map<IBinder, TaskDetails> activeTransitionTokensAndTasks = new LinkedHashMap();
        private final Map<IBinder, TaskDetails> pendingUnminimizeTransitionTokensAndTasks = new LinkedHashMap();
        private final Map<IBinder, TaskDetails> activeUnminimizeTransitionTokensAndTasks = new LinkedHashMap();

        public MinimizeTransitionObserver() {
        }

        private final TransitionInfo.Change getMinimizeChange(TransitionInfo transitionInfo, int i) {
            Object next;
            Iterator it = transitionInfo.getChanges().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                TransitionInfo.Change change = (TransitionInfo.Change) next;
                ActivityManager.RunningTaskInfo taskInfo = change.getTaskInfo();
                if (taskInfo != null && taskInfo.taskId == i && change.getMode() == 4) {
                    break;
                }
            }
            return (TransitionInfo.Change) next;
        }

        private final ActivityManager.RunningTaskInfo getRunningTaskToMinimize(List<Integer> list) {
            int size = list.size();
            int i = 1;
            if (1 <= size) {
                while (true) {
                    Integer taskIdToMinimize = DesktopTasksLimiter.this.getTaskIdToMinimize(list, false);
                    if (taskIdToMinimize == null) {
                        break;
                    }
                    ActivityManager.RunningTaskInfo runningTaskInfo = DesktopTasksLimiter.this.shellTaskOrganizer.getRunningTaskInfo(taskIdToMinimize.intValue());
                    if (runningTaskInfo == null) {
                        DesktopTasksLimiter.this.logW("Tried to minimize non-running task#%d, Try next task instead.", taskIdToMinimize);
                        list = CollectionsKt___CollectionsKt.minus(list, taskIdToMinimize);
                        if (i == size) {
                            break;
                        }
                        i++;
                    } else {
                        return runningTaskInfo;
                    }
                }
            }
            return null;
        }

        private final void handleMinimizeTransitionReady(DesktopRepository desktopRepository, IBinder iBinder, TransitionInfo transitionInfo) {
            Object next;
            TaskDetails taskDetailsRemove = this.pendingTransitionTokensAndTasks.remove(iBinder);
            if (taskDetailsRemove != null && desktopRepository.isActiveTask(taskDetailsRemove.getTaskId())) {
                if (!isTaskReadyForMinimize(transitionInfo, taskDetailsRemove)) {
                    DesktopTasksLimiter.this.logV("task %d is not reordered to back nor invis", Integer.valueOf(taskDetailsRemove.getTaskId()));
                    return;
                }
                taskDetailsRemove.setTransitionInfo(transitionInfo);
                this.activeTransitionTokensAndTasks.put(iBinder, taskDetailsRemove);
                Iterator it = transitionInfo.getChanges().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    ActivityManager.RunningTaskInfo taskInfo = ((TransitionInfo.Change) next).getTaskInfo();
                    if (taskInfo != null && taskInfo.taskId == taskDetailsRemove.getTaskId()) {
                        break;
                    }
                }
                TransitionInfo.Change change = (TransitionInfo.Change) next;
                desktopRepository.saveBoundsBeforeMinimize(taskDetailsRemove.getTaskId(), change != null ? change.getStartAbsBounds() : null);
                DesktopTasksLimiter.this.minimizeTask(taskDetailsRemove.getDisplayId(), taskDetailsRemove.getTaskId());
            }
        }

        private final void handleTaskLimitTransitionReady(final DesktopRepository desktopRepository, final IBinder iBinder, TransitionInfo transitionInfo) {
            final LaunchDetails launchDetailsRemove = this.pendingTaskLimitTransitionTokens.remove(iBinder);
            if (launchDetailsRemove == null) {
                return;
            }
            DesktopTasksLimiter.this.logV("handleTaskLimitTransitionReady, transition=%s, info=%s", iBinder, transitionInfo);
            Transitions transitions = DesktopTasksLimiter.this.transitions;
            final DesktopTasksLimiter desktopTasksLimiter = DesktopTasksLimiter.this;
            transitions.runOnIdle(new Runnable() { // from class: com.android.wm.shell.desktopmode.DesktopTasksLimiter$MinimizeTransitionObserver$handleTaskLimitTransitionReady$1
                @Override // java.lang.Runnable
                public final void run() {
                    List<Integer> expandedTasksIdsInDeskOrdered = desktopRepository.getExpandedTasksIdsInDeskOrdered(launchDetailsRemove.getDeskId());
                    DesktopRepository desktopRepository2 = desktopRepository;
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : expandedTasksIdsInDeskOrdered) {
                        if (!desktopRepository2.isClosingTask(((Number) obj).intValue())) {
                            arrayList.add(obj);
                        }
                    }
                    desktopTasksLimiter.logV("runOnIdle, expandedTasks=%s, after transition=%s", arrayList, iBinder);
                    this.triggerMinimizeTransition(launchDetailsRemove.getDeskId(), arrayList);
                }
            });
        }

        private final void handleUnminimizeTransitionReady(IBinder iBinder) {
            TaskDetails taskDetailsRemove = this.pendingUnminimizeTransitionTokensAndTasks.remove(iBinder);
            if (taskDetailsRemove == null) {
                return;
            }
            this.activeUnminimizeTransitionTokensAndTasks.put(iBinder, taskDetailsRemove);
        }

        private final boolean isTaskReadyForMinimize(TransitionInfo transitionInfo, TaskDetails taskDetails) {
            Object next;
            ActivityManager.RunningTaskInfo runningTaskInfo;
            Iterator it = transitionInfo.getChanges().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                ActivityManager.RunningTaskInfo taskInfo = ((TransitionInfo.Change) next).getTaskInfo();
                if (taskInfo != null && taskInfo.taskId == taskDetails.getTaskId()) {
                    break;
                }
            }
            TransitionInfo.Change change = (TransitionInfo.Change) next;
            DesktopRepository current = DesktopTasksLimiter.this.desktopUserRepositories.getCurrent();
            if (change != null) {
                return change.getMode() == 4;
            }
            if (current.isVisibleTask(taskDetails.getTaskId())) {
                return (!current.isActiveTask(taskDetails.getTaskId()) || (runningTaskInfo = DesktopTasksLimiter.this.shellTaskOrganizer.getRunningTaskInfo(taskDetails.getTaskId())) == null || runningTaskInfo.isVisible) ? false : true;
            }
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void triggerMinimizeTransition(int i, List<Integer> list) {
            ActivityManager.RunningTaskInfo runningTaskToMinimize = getRunningTaskToMinimize(list);
            if (runningTaskToMinimize == null) {
                return;
            }
            DesktopTasksLimiter.this.logV("triggerMinimizeTransition, found running task -> start transition, %s", runningTaskToMinimize);
            WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
            DesktopTasksLimiter.this.addMinimizeChange(i, runningTaskToMinimize, windowContainerTransaction);
            DesktopTasksLimiter.this.snapEventHandler.removeTaskIfTiled(runningTaskToMinimize.displayId, runningTaskToMinimize.taskId);
            DesktopTasksLimiter.this.addPendingMinimizeChange(DesktopTasksLimiter.this.desktopMixedTransitionHandler.startTaskLimitMinimizeTransition(windowContainerTransaction, runningTaskToMinimize.taskId), runningTaskToMinimize.displayId, runningTaskToMinimize.taskId, DesktopModeEventLogger.Companion.MinimizeReason.TASK_LIMIT);
        }

        public final void addPendingTaskLimitTransitionToken(IBinder iBinder, LaunchDetails launchDetails) {
            this.pendingTaskLimitTransitionTokens.put(iBinder, launchDetails);
        }

        public final void addPendingTransitionToken(IBinder iBinder, TaskDetails taskDetails) {
            this.pendingTransitionTokensAndTasks.put(iBinder, taskDetails);
        }

        public final void addPendingUnminimizeTransitionToken(IBinder iBinder, TaskDetails taskDetails) {
            this.pendingUnminimizeTransitionTokensAndTasks.put(iBinder, taskDetails);
        }

        public final TaskDetails getMinimizingTask(IBinder iBinder) {
            TaskDetails taskDetails = this.pendingTransitionTokensAndTasks.get(iBinder);
            return taskDetails == null ? this.activeTransitionTokensAndTasks.get(iBinder) : taskDetails;
        }

        public final TaskDetails getUnminimizingTask(IBinder iBinder) {
            TaskDetails taskDetails = this.pendingUnminimizeTransitionTokensAndTasks.get(iBinder);
            return taskDetails == null ? this.activeUnminimizeTransitionTokensAndTasks.get(iBinder) : taskDetails;
        }

        public final boolean hasTaskLimitTransition(IBinder iBinder) {
            return this.pendingTaskLimitTransitionTokens.containsKey(iBinder);
        }

        @Override // com.android.wm.shell.transition.Transitions.TransitionObserver
        public void onTransitionFinished(IBinder iBinder, boolean z) {
            this.activeTransitionTokensAndTasks.remove(iBinder);
            this.pendingTransitionTokensAndTasks.remove(iBinder);
            this.activeUnminimizeTransitionTokensAndTasks.remove(iBinder);
            this.pendingUnminimizeTransitionTokensAndTasks.remove(iBinder);
            this.pendingTaskLimitTransitionTokens.remove(iBinder);
        }

        @Override // com.android.wm.shell.transition.Transitions.TransitionObserver
        public void onTransitionMerged(IBinder iBinder, IBinder iBinder2) {
            this.activeTransitionTokensAndTasks.remove(iBinder);
            TaskDetails taskDetailsRemove = this.pendingTransitionTokensAndTasks.remove(iBinder);
            if (taskDetailsRemove != null) {
                this.pendingTransitionTokensAndTasks.put(iBinder2, taskDetailsRemove);
            }
            this.activeUnminimizeTransitionTokensAndTasks.remove(iBinder);
            TaskDetails taskDetailsRemove2 = this.pendingUnminimizeTransitionTokensAndTasks.remove(iBinder);
            if (taskDetailsRemove2 != null) {
                this.pendingUnminimizeTransitionTokensAndTasks.put(iBinder2, taskDetailsRemove2);
            }
        }

        @Override // com.android.wm.shell.transition.Transitions.TransitionObserver
        public void onTransitionReady(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2) {
            DesktopRepository current = DesktopTasksLimiter.this.desktopUserRepositories.getCurrent();
            handleTaskLimitTransitionReady(current, iBinder, transitionInfo);
            handleMinimizeTransitionReady(current, iBinder, transitionInfo);
            handleUnminimizeTransitionReady(iBinder);
        }
    }

    public DesktopTasksLimiter(Transitions transitions, DesktopUserRepositories desktopUserRepositories, ShellTaskOrganizer shellTaskOrganizer, DesksOrganizer desksOrganizer, DesktopMixedTransitionHandler desktopMixedTransitionHandler, SnapEventHandler snapEventHandler, Integer num) {
        int iIntValue;
        this.transitions = transitions;
        this.desktopUserRepositories = desktopUserRepositories;
        this.shellTaskOrganizer = shellTaskOrganizer;
        this.desksOrganizer = desksOrganizer;
        this.desktopMixedTransitionHandler = desktopMixedTransitionHandler;
        this.snapEventHandler = snapEventHandler;
        this.maxTasksLimit = num;
        MinimizeTransitionObserver minimizeTransitionObserver = new MinimizeTransitionObserver();
        this.minimizeTransitionObserver = minimizeTransitionObserver;
        LeftoverMinimizedTasksRemover leftoverMinimizedTasksRemover = new LeftoverMinimizedTasksRemover();
        this.leftoverMinimizedTasksRemover = leftoverMinimizedTasksRemover;
        if (num != null && (iIntValue = num.intValue()) <= 0) {
            Path$$ExternalSyntheticBUOutline0.m$1((Object) ActionsConstraints$$ExternalSyntheticOutline0.m(iIntValue, "DesktopTasksLimiter: maxTasksLimit should be greater than 0. Current value: ", "."));
            throw null;
        }
        transitions.registerObserver(minimizeTransitionObserver);
        this.userId = ActivityManager.getCurrentUser();
        desktopUserRepositories.getCurrent().addActiveTaskListener(leftoverMinimizedTasksRemover);
        if (num != null) {
            logV("Starting limiter with a maximum of %d tasks", num);
        } else {
            logV("Starting limiter without the task limit", new Object[0]);
        }
    }

    public static /* synthetic */ Integer addAndGetMinimizeTaskChanges$default(DesktopTasksLimiter desktopTasksLimiter, int i, WindowContainerTransaction windowContainerTransaction, Integer num, boolean z, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            z = false;
        }
        return desktopTasksLimiter.addAndGetMinimizeTaskChanges(i, windowContainerTransaction, num, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void addMinimizeChange(int i, ActivityManager.RunningTaskInfo runningTaskInfo, WindowContainerTransaction windowContainerTransaction) {
        this.desksOrganizer.minimizeTask(windowContainerTransaction, i, runningTaskInfo);
    }

    private final List<Integer> createOrderedTaskListWithGivenTaskInFront(List<Integer> list, Integer num) {
        if (num == null) {
            return list;
        }
        List listListOf = CollectionsKt__CollectionsJVMKt.listOf(num);
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((Number) obj).intValue() != num.intValue()) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt___CollectionsKt.plus((Collection) listListOf, (Iterable) arrayList);
    }

    public static /* synthetic */ void getLeftoverMinimizedTasksRemover$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Integer getTaskIdToMinimize(List<Integer> list, boolean z) {
        Integer num = this.maxTasksLimit;
        int iIntValue = num != null ? num.intValue() : Integer.MAX_VALUE;
        if (list.size() + (z ? 1 : 0) > iIntValue) {
            return (Integer) CollectionsKt___CollectionsKt.last((List) list);
        }
        logV("No need to minimize; tasks below limit,  visible tasks: %s, new task: %b, task limit: %d", list, Boolean.valueOf(z), Integer.valueOf(iIntValue));
        return null;
    }

    public static /* synthetic */ Integer getTaskIdToMinimize$default(DesktopTasksLimiter desktopTasksLimiter, List list, Integer num, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            num = null;
        }
        if ((i & 4) != 0) {
            z = false;
        }
        return desktopTasksLimiter.getTaskIdToMinimize(list, num, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void logV(String str, Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
        String strM = FileProvider$$ExternalSyntheticOutline0.m("%s: ", str);
        SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, TAG, objArr);
        ProtoLog.v(shellProtoLogGroup, strM, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void logW(String str, Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
        String strM = FileProvider$$ExternalSyntheticOutline0.m("%s: ", str);
        SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, TAG, objArr);
        ProtoLog.w(shellProtoLogGroup, strM, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void minimizeTask(int i, int i2) {
        logV("Minimize taskId=%d, displayId=%d", Integer.valueOf(i2), Integer.valueOf(i));
        this.desktopUserRepositories.getCurrent().minimizeTask(i, i2);
    }

    public final Integer addAndGetMinimizeTaskChanges(int i, WindowContainerTransaction windowContainerTransaction, Integer num, boolean z) {
        logV("addAndGetMinimizeTaskChanges, newFrontTask=%d", num);
        Integer taskIdToMinimize = getTaskIdToMinimize(this.desktopUserRepositories.getCurrent().getExpandedTasksIdsInDeskOrdered(i), num, z);
        if (taskIdToMinimize != null) {
            ActivityManager.RunningTaskInfo runningTaskInfo = this.shellTaskOrganizer.getRunningTaskInfo(taskIdToMinimize.intValue());
            if (runningTaskInfo != null) {
                addMinimizeChange(i, runningTaskInfo, windowContainerTransaction);
            }
        }
        return taskIdToMinimize;
    }

    public final void addPendingMinimizeChange(IBinder iBinder, int i, int i2, DesktopModeEventLogger.Companion.MinimizeReason minimizeReason) {
        this.minimizeTransitionObserver.addPendingTransitionToken(iBinder, new TaskDetails(i, i2, null, minimizeReason, null, 16, null));
    }

    public final void addPendingTaskLimitTransition(IBinder iBinder, int i, Integer num) {
        this.minimizeTransitionObserver.addPendingTaskLimitTransitionToken(iBinder, new LaunchDetails(i, num));
    }

    public final void addPendingUnminimizeChange(IBinder iBinder, int i, int i2, DesktopModeEventLogger.Companion.UnminimizeReason unminimizeReason) {
        this.minimizeTransitionObserver.addPendingUnminimizeTransitionToken(iBinder, new TaskDetails(i, i2, null, null, unminimizeReason, 12, null));
    }

    public final LeftoverMinimizedTasksRemover getLeftoverMinimizedTasksRemover() {
        return this.leftoverMinimizedTasksRemover;
    }

    public final TaskDetails getMinimizingTask(IBinder iBinder) {
        return this.minimizeTransitionObserver.getMinimizingTask(iBinder);
    }

    public final Transitions.TransitionObserver getTransitionObserver() {
        return this.minimizeTransitionObserver;
    }

    public final TaskDetails getUnminimizingTask(IBinder iBinder) {
        return this.minimizeTransitionObserver.getUnminimizingTask(iBinder);
    }

    public final boolean hasTaskLimitTransitionForTesting(IBinder iBinder) {
        return this.minimizeTransitionObserver.hasTaskLimitTransition(iBinder);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class TaskDetails {
        private final int displayId;
        private final DesktopModeEventLogger.Companion.MinimizeReason minimizeReason;
        private final int taskId;
        private TransitionInfo transitionInfo;
        private final DesktopModeEventLogger.Companion.UnminimizeReason unminimizeReason;

        public /* synthetic */ TaskDetails(int i, int i2, TransitionInfo transitionInfo, DesktopModeEventLogger.Companion.MinimizeReason minimizeReason, DesktopModeEventLogger.Companion.UnminimizeReason unminimizeReason, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(i, i2, (i3 & 4) != 0 ? null : transitionInfo, (i3 & 8) != 0 ? null : minimizeReason, (i3 & 16) != 0 ? null : unminimizeReason);
        }

        public static /* synthetic */ TaskDetails copy$default(TaskDetails taskDetails, int i, int i2, TransitionInfo transitionInfo, DesktopModeEventLogger.Companion.MinimizeReason minimizeReason, DesktopModeEventLogger.Companion.UnminimizeReason unminimizeReason, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i = taskDetails.displayId;
            }
            if ((i3 & 2) != 0) {
                i2 = taskDetails.taskId;
            }
            if ((i3 & 4) != 0) {
                transitionInfo = taskDetails.transitionInfo;
            }
            if ((i3 & 8) != 0) {
                minimizeReason = taskDetails.minimizeReason;
            }
            if ((i3 & 16) != 0) {
                unminimizeReason = taskDetails.unminimizeReason;
            }
            DesktopModeEventLogger.Companion.UnminimizeReason unminimizeReason2 = unminimizeReason;
            TransitionInfo transitionInfo2 = transitionInfo;
            return taskDetails.copy(i, i2, transitionInfo2, minimizeReason, unminimizeReason2);
        }

        public final int component1() {
            return this.displayId;
        }

        public final int component2() {
            return this.taskId;
        }

        public final TransitionInfo component3() {
            return this.transitionInfo;
        }

        public final DesktopModeEventLogger.Companion.MinimizeReason component4() {
            return this.minimizeReason;
        }

        public final DesktopModeEventLogger.Companion.UnminimizeReason component5() {
            return this.unminimizeReason;
        }

        public final TaskDetails copy(int i, int i2, TransitionInfo transitionInfo, DesktopModeEventLogger.Companion.MinimizeReason minimizeReason, DesktopModeEventLogger.Companion.UnminimizeReason unminimizeReason) {
            return new TaskDetails(i, i2, transitionInfo, minimizeReason, unminimizeReason);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof TaskDetails)) {
                return false;
            }
            TaskDetails taskDetails = (TaskDetails) obj;
            return this.displayId == taskDetails.displayId && this.taskId == taskDetails.taskId && Intrinsics.areEqual(this.transitionInfo, taskDetails.transitionInfo) && this.minimizeReason == taskDetails.minimizeReason && this.unminimizeReason == taskDetails.unminimizeReason;
        }

        public final int getDisplayId() {
            return this.displayId;
        }

        public final DesktopModeEventLogger.Companion.MinimizeReason getMinimizeReason() {
            return this.minimizeReason;
        }

        public final int getTaskId() {
            return this.taskId;
        }

        public final TransitionInfo getTransitionInfo() {
            return this.transitionInfo;
        }

        public final DesktopModeEventLogger.Companion.UnminimizeReason getUnminimizeReason() {
            return this.unminimizeReason;
        }

        public int hashCode() {
            int iM = MonoSpline$$ExternalSyntheticOutline0.m(this.taskId, Integer.hashCode(this.displayId) * 31, 31);
            TransitionInfo transitionInfo = this.transitionInfo;
            int iHashCode = (iM + (transitionInfo == null ? 0 : transitionInfo.hashCode())) * 31;
            DesktopModeEventLogger.Companion.MinimizeReason minimizeReason = this.minimizeReason;
            int iHashCode2 = (iHashCode + (minimizeReason == null ? 0 : minimizeReason.hashCode())) * 31;
            DesktopModeEventLogger.Companion.UnminimizeReason unminimizeReason = this.unminimizeReason;
            return iHashCode2 + (unminimizeReason != null ? unminimizeReason.hashCode() : 0);
        }

        public final void setTransitionInfo(TransitionInfo transitionInfo) {
            this.transitionInfo = transitionInfo;
        }

        public String toString() {
            int i = this.displayId;
            int i2 = this.taskId;
            TransitionInfo transitionInfo = this.transitionInfo;
            DesktopModeEventLogger.Companion.MinimizeReason minimizeReason = this.minimizeReason;
            DesktopModeEventLogger.Companion.UnminimizeReason unminimizeReason = this.unminimizeReason;
            StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("TaskDetails(displayId=", i, i2, ", taskId=", ", transitionInfo=");
            sbM.append(transitionInfo);
            sbM.append(", minimizeReason=");
            sbM.append(minimizeReason);
            sbM.append(", unminimizeReason=");
            sbM.append(unminimizeReason);
            sbM.append(")");
            return sbM.toString();
        }

        public TaskDetails(int i, int i2, TransitionInfo transitionInfo, DesktopModeEventLogger.Companion.MinimizeReason minimizeReason, DesktopModeEventLogger.Companion.UnminimizeReason unminimizeReason) {
            this.displayId = i;
            this.taskId = i2;
            this.transitionInfo = transitionInfo;
            this.minimizeReason = minimizeReason;
            this.unminimizeReason = unminimizeReason;
        }
    }

    public final Integer getTaskIdToMinimize(List<Integer> list, Integer num, boolean z) {
        return getTaskIdToMinimize(createOrderedTaskListWithGivenTaskInFront(list, num), z);
    }
}
