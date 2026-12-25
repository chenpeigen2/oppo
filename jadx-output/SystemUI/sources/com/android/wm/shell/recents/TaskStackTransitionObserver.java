package com.android.wm.shell.recents;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.os.IBinder;
import android.util.ArrayMap;
import android.view.SurfaceControl;
import android.window.DesktopModeFlags;
import android.window.TransitionInfo;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.TransitionUtil;
import com.android.wm.shell.sysui.ShellCommandHandler;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.Transitions;
import com.oplus.transition.ShellContinuousTransitionController;
import dagger.Lazy;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.StringJoiner;
import java.util.concurrent.Executor;
import java.util.function.BiConsumer;
import java.util.function.Predicate;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class TaskStackTransitionObserver implements Transitions.TransitionObserver, ShellTaskOrganizer.TaskVanishedListener {
    public static final Companion Companion = new Companion(null);
    public static final String TAG = "TaskStackTransitionObserver";
    private final ShellCommandHandler shellCommandHandler;
    private final Lazy shellTaskOrganizer;
    private final Lazy transitions;
    private List<ActivityManager.RunningTaskInfo> visibleTasks = new ArrayList();
    private final List<ActivityManager.RunningTaskInfo> pendingCloseTasks = new ArrayList();
    private final ArrayMap<TaskStackTransitionObserverListener, Executor> taskStackTransitionObserverListeners = new ArrayMap<>();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface TaskStackTransitionObserverListener {
        default void onTaskChangedThroughTransition(ActivityManager.RunningTaskInfo runningTaskInfo) {
        }

        default void onTaskMovedToFrontThroughTransition(ActivityManager.RunningTaskInfo runningTaskInfo) {
        }

        default void onVisibleTasksChanged(List<? extends ActivityManager.RunningTaskInfo> list) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.recents.TaskStackTransitionObserver$onTaskVanished$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes7.dex */
    final class C18931<T> implements Predicate {
        final /* synthetic */ ActivityManager.RunningTaskInfo $taskInfo;

        public C18931(ActivityManager.RunningTaskInfo runningTaskInfo) {
            this.$taskInfo = runningTaskInfo;
        }

        @Override // java.util.function.Predicate
        public final boolean test(ActivityManager.RunningTaskInfo runningTaskInfo) {
            ActivityManager.RunningTaskInfo runningTaskInfo2 = this.$taskInfo;
            return runningTaskInfo2 != null && runningTaskInfo.taskId == runningTaskInfo2.taskId;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.recents.TaskStackTransitionObserver$onTaskVanished$3, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes7.dex */
    final class C18943<T> implements Predicate {
        final /* synthetic */ ActivityManager.RunningTaskInfo $taskInfo;

        public C18943(ActivityManager.RunningTaskInfo runningTaskInfo) {
            this.$taskInfo = runningTaskInfo;
        }

        @Override // java.util.function.Predicate
        public final boolean test(ActivityManager.RunningTaskInfo runningTaskInfo) {
            ActivityManager.RunningTaskInfo runningTaskInfo2 = this.$taskInfo;
            return runningTaskInfo2 != null && runningTaskInfo.taskId == runningTaskInfo2.taskId;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.recents.TaskStackTransitionObserver$onTransitionFinished$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes7.dex */
    final class C18951<T> implements Predicate {
        final /* synthetic */ ActivityManager.RunningTaskInfo $change;

        public C18951(ActivityManager.RunningTaskInfo runningTaskInfo) {
            this.$change = runningTaskInfo;
        }

        @Override // java.util.function.Predicate
        public final boolean test(ActivityManager.RunningTaskInfo runningTaskInfo) {
            return runningTaskInfo.taskId == this.$change.taskId;
        }
    }

    public TaskStackTransitionObserver(ShellInit shellInit, Lazy lazy, ShellCommandHandler shellCommandHandler, Lazy lazy2) {
        this.shellTaskOrganizer = lazy;
        this.shellCommandHandler = shellCommandHandler;
        this.transitions = lazy2;
        shellInit.addInitCallback(new Runnable() { // from class: com.android.wm.shell.recents.TaskStackTransitionObserver.1
            @Override // java.lang.Runnable
            public final void run() {
                TaskStackTransitionObserver.this.onInit();
            }
        }, this);
    }

    private final void dumpVisibleTasks(String str) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_TASK_OBSERVER;
        if (shellProtoLogGroup.isEnabled()) {
            ProtoLog.v(shellProtoLogGroup, "\tVisible tasks (%s)", new Object[]{str});
            for (ActivityManager.RunningTaskInfo runningTaskInfo : this.visibleTasks) {
                ShellProtoLogGroup shellProtoLogGroup2 = ShellProtoLogGroup.WM_SHELL_TASK_OBSERVER;
                Integer numValueOf = Integer.valueOf(runningTaskInfo.taskId);
                ComponentName component = runningTaskInfo.baseIntent.getComponent();
                ProtoLog.v(shellProtoLogGroup2, "\t\ttaskId=%d package=%s", new Object[]{numValueOf, component != null ? component.getPackageName() : null});
            }
        }
    }

    private final void notifyOnTaskChanged(final ActivityManager.RunningTaskInfo runningTaskInfo) {
        for (Map.Entry<TaskStackTransitionObserverListener, Executor> entry : this.taskStackTransitionObserverListeners.entrySet()) {
            final TaskStackTransitionObserverListener key = entry.getKey();
            entry.getValue().execute(new Runnable() { // from class: com.android.wm.shell.recents.TaskStackTransitionObserver$notifyOnTaskChanged$1$1
                @Override // java.lang.Runnable
                public final void run() {
                    key.onTaskChangedThroughTransition(runningTaskInfo);
                }
            });
        }
    }

    private final void notifyOnTaskMovedToFront(final ActivityManager.RunningTaskInfo runningTaskInfo) {
        for (Map.Entry<TaskStackTransitionObserverListener, Executor> entry : this.taskStackTransitionObserverListeners.entrySet()) {
            final TaskStackTransitionObserverListener key = entry.getKey();
            entry.getValue().execute(new Runnable() { // from class: com.android.wm.shell.recents.TaskStackTransitionObserver$notifyOnTaskMovedToFront$1$1
                @Override // java.lang.Runnable
                public final void run() {
                    key.onTaskMovedToFrontThroughTransition(runningTaskInfo);
                }
            });
        }
    }

    private final void notifyVisibleTasksChanged(final List<? extends ActivityManager.RunningTaskInfo> list) {
        for (Map.Entry<TaskStackTransitionObserverListener, Executor> entry : this.taskStackTransitionObserverListeners.entrySet()) {
            final TaskStackTransitionObserverListener key = entry.getKey();
            entry.getValue().execute(new Runnable() { // from class: com.android.wm.shell.recents.TaskStackTransitionObserver$notifyVisibleTasksChanged$1$1
                @Override // java.lang.Runnable
                public final void run() {
                    key.onVisibleTasksChanged(list);
                }
            });
        }
    }

    private final void onDesktopOnlyFlagTransitionReady(TransitionInfo transitionInfo) {
        ActivityManager.RunningTaskInfo taskInfo;
        for (TransitionInfo.Change change : transitionInfo.getChanges()) {
            if ((change.getFlags() & 2) == 0 && (taskInfo = change.getTaskInfo()) != null && taskInfo.taskId != -1) {
                if (TransitionUtil.isOpeningType(change.getMode()) || (change.getMode() == 6 && (change.getFlags() & ShellContinuousTransitionController.TRANSIT_FLAG_VIEW_SEAMLESS_REMOTE) != 0)) {
                    notifyOnTaskMovedToFront(taskInfo);
                    return;
                } else if (change.getMode() == 6) {
                    notifyOnTaskChanged(taskInfo);
                }
            }
        }
    }

    private final void onShellTopTaskTrackerFlagTransitionReady(TransitionInfo transitionInfo) {
        ProtoLog.v(ShellProtoLogGroup.WM_SHELL_TASK_OBSERVER, "Transition ready: %d", new Object[]{Integer.valueOf(transitionInfo.getDebugId())});
        TransitionUtil.LeafTaskFilter leafTaskFilter = new TransitionUtil.LeafTaskFilter(transitionInfo);
        ArrayList arrayList = new ArrayList();
        for (TransitionInfo.Change change : transitionInfo.getChanges()) {
            if (leafTaskFilter.test(change)) {
                change.getClass();
                arrayList.add(0, change);
            }
        }
        int size = arrayList.size();
        boolean z = false;
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            TransitionInfo.Change change2 = (TransitionInfo.Change) obj;
            final ActivityManager.RunningTaskInfo taskInfo = change2.getTaskInfo();
            if (taskInfo != null && taskInfo.taskId != -1) {
                if (TransitionUtil.isClosingMode(change2.getMode())) {
                    ProtoLog.v(ShellProtoLogGroup.WM_SHELL_TASK_OBSERVER, "\tClosing task=%d", new Object[]{Integer.valueOf(taskInfo.taskId)});
                    List<ActivityManager.RunningTaskInfo> list = this.pendingCloseTasks;
                    if (!(list instanceof Collection) || !list.isEmpty()) {
                        Iterator<T> it = list.iterator();
                        while (it.hasNext()) {
                            if (((ActivityManager.RunningTaskInfo) it.next()).taskId == taskInfo.taskId) {
                                break;
                            }
                        }
                    }
                    this.pendingCloseTasks.add(taskInfo);
                } else if (TransitionUtil.isOpeningMode(change2.getMode()) || TransitionUtil.isOrderOnly(change2)) {
                    ProtoLog.v(ShellProtoLogGroup.WM_SHELL_TASK_OBSERVER, "\tOpening task=%d", new Object[]{Integer.valueOf(taskInfo.taskId)});
                    this.pendingCloseTasks.removeIf(new Predicate() { // from class: com.android.wm.shell.recents.TaskStackTransitionObserver.onShellTopTaskTrackerFlagTransitionReady.2
                        @Override // java.util.function.Predicate
                        public final boolean test(ActivityManager.RunningTaskInfo runningTaskInfo) {
                            return runningTaskInfo.taskId == taskInfo.taskId;
                        }
                    });
                    this.visibleTasks.removeIf(new Predicate() { // from class: com.android.wm.shell.recents.TaskStackTransitionObserver.onShellTopTaskTrackerFlagTransitionReady.3
                        @Override // java.util.function.Predicate
                        public final boolean test(ActivityManager.RunningTaskInfo runningTaskInfo) {
                            return runningTaskInfo.taskId == taskInfo.taskId;
                        }
                    });
                    this.visibleTasks.add(0, taskInfo);
                    z = true;
                }
            }
        }
        if (z) {
            updateVisibleTasksList("transition-start");
        }
    }

    private final void updateVisibleTasksList(String str) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (ActivityManager.RunningTaskInfo runningTaskInfo : this.visibleTasks) {
            if (runningTaskInfo.getWindowingMode() == 2 || runningTaskInfo.configuration.windowConfiguration.isAlwaysOnTop()) {
                arrayList.add(i, runningTaskInfo);
                i++;
            } else {
                arrayList.add(runningTaskInfo);
            }
        }
        this.visibleTasks = arrayList;
        dumpVisibleTasks(str);
        notifyVisibleTasksChanged(this.visibleTasks);
    }

    public final void addTaskStackTransitionObserverListener(TaskStackTransitionObserverListener taskStackTransitionObserverListener, Executor executor) {
        this.taskStackTransitionObserverListeners.put(taskStackTransitionObserverListener, executor);
    }

    public final void dump(PrintWriter printWriter, String str) {
        printWriter.println(str + "TaskStackTransitionObserver:");
        if (this.visibleTasks.isEmpty()) {
            printWriter.println(str + "  visibleTasks=[]");
            return;
        }
        StringJoiner stringJoiner = new StringJoiner(",\n\t", "[\n\t", "\n]");
        for (ActivityManager.RunningTaskInfo runningTaskInfo : this.visibleTasks) {
            stringJoiner.add("id=" + runningTaskInfo.taskId + " cmp=" + runningTaskInfo.baseIntent.getComponent());
        }
        printWriter.println(str + "  visibleTasks=" + stringJoiner);
    }

    public final void onInit() {
        ((ShellTaskOrganizer) this.shellTaskOrganizer.get()).addTaskVanishedListener(this);
        this.shellCommandHandler.addDumpCallback(new BiConsumer() { // from class: com.android.wm.shell.recents.TaskStackTransitionObserver.onInit.1
            @Override // java.util.function.BiConsumer
            public final void accept(PrintWriter printWriter, String str) {
                TaskStackTransitionObserver.this.dump(printWriter, str);
            }
        }, this);
        ((Transitions) this.transitions.get()).registerObserver(this);
    }

    @Override // com.android.wm.shell.ShellTaskOrganizer.TaskVanishedListener
    public void onTaskVanished(ActivityManager.RunningTaskInfo runningTaskInfo) {
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionObserver
    public void onTransitionFinished(IBinder iBinder, boolean z) {
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionObserver
    public void onTransitionMerged(IBinder iBinder, IBinder iBinder2) {
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionObserver
    public void onTransitionReady(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2) {
        if (DesktopModeFlags.ENABLE_TASK_STACK_OBSERVER_IN_SHELL.isTrue()) {
            onDesktopOnlyFlagTransitionReady(transitionInfo);
        }
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionObserver
    public void onTransitionStarting(IBinder iBinder) {
    }

    public final void removeTaskStackTransitionObserverListener(TaskStackTransitionObserverListener taskStackTransitionObserverListener) {
        this.taskStackTransitionObserverListeners.remove(taskStackTransitionObserverListener);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
