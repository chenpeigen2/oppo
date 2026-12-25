package com.android.wm.shell;

import android.annotation.NonNull;
import android.annotation.Nullable;
import android.app.ActivityManager;
import android.app.TaskInfo;
import android.content.LocusId;
import android.content.pm.ActivityInfo;
import android.os.Bundle;
import android.os.Debug;
import android.os.IBinder;
import android.os.RemoteException;
import android.os.SystemProperties;
import android.util.ArrayMap;
import android.util.Log;
import android.util.Pair;
import android.util.Slog;
import android.util.SparseArray;
import android.view.SurfaceControl;
import android.window.ITaskOrganizerController;
import android.window.StartingWindowInfo;
import android.window.StartingWindowRemovalInfo;
import android.window.TaskAppearedInfo;
import android.window.TaskCreationParams;
import android.window.TaskOrganizer;
import android.window.TransitionInfo;
import android.window.TransitionRequestInfo;
import android.window.WindowContainerToken;
import android.window.WindowContainerTransaction;
import android.window.WindowContainerTransactionCallback;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.input.internal.RecordingInputConnection$$ExternalSyntheticOutline0;
import androidx.recyclerview.widget.ChildHelper$$ExternalSyntheticOutline0;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.protolog.ProtoLogImpl_938057023;
import com.android.internal.util.FrameworkStatsLog;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.compatui.CompatUIController;
import com.android.wm.shell.compatui.api.CompatUIEvent;
import com.android.wm.shell.compatui.api.CompatUIHandler;
import com.android.wm.shell.compatui.api.CompatUIInfo;
import com.android.wm.shell.compatui.api.CompatUITypeUtils;
import com.android.wm.shell.compatui.impl.CompatUIEvents;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.recents.RecentTasksController;
import com.android.wm.shell.shared.IOplusTaskListener;
import com.android.wm.shell.shared.IOverviewOverlayLeashInvalidationCallback;
import com.android.wm.shell.shared.bubbles.BubbleFlagHelper;
import com.android.wm.shell.splitscreen.StageCoordinatorExt;
import com.android.wm.shell.startingsurface.StartingWindowController;
import com.android.wm.shell.sysui.ShellCommandHandler;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.TransitionAnimationUtil;
import com.android.wm.shell.transition.Transitions;
import com.android.wm.shell.unfold.UnfoldAnimationController;
import com.oplus.flexibletask.FlexibleController;
import com.oplus.flexibletask.seekbar.FlexibleSeekBarManager;
import com.oplus.flexibletask.utils.FlexibleUtils;
import com.oplus.splitscreen.util.LogUtil;
import com.oplus.transition.OplusTransitionReflectionHelper;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class ShellTaskOrganizer extends TaskOrganizer {
    private static final boolean DEBUG = SystemProperties.getBoolean("persist.sys.assert.panic", false);
    private static final int OPLUS_EVENT_APPEARED = 0;
    private static final int OPLUS_EVENT_INFO_CHANGED = 2;
    private static final int OPLUS_EVENT_ROOT_BACK_PRESSED = 3;
    private static final int OPLUS_EVENT_VANISHED = 1;
    private static final String TAG = "ShellTaskOrganizer";
    public static final int TASK_LISTENER_TYPE_FREEFORM = -5;
    public static final int TASK_LISTENER_TYPE_FULLSCREEN = -2;
    public static final int TASK_LISTENER_TYPE_MULTI_WINDOW = -3;
    public static final int TASK_LISTENER_TYPE_PIP = -4;
    public static final int TASK_LISTENER_TYPE_UNDEFINED = -1;
    public static final int TASK_LISTENER_TYPE_ZOOM = -100;
    public static final String TRANSITION_FINISH_IS_ABORTED = "isAborted";
    public static final String TRANSITION_FINISH_IS_RECENT = "isRecent";
    public static final String TRANSITION_FINISH_TRANSITION_ID = "transitionId";
    private static final int WINDOWING_MODE_BRACKET = 115;
    private static final int WINDOWING_MODE_COMPACT = 120;
    private final LinkedList<IOplusTaskListener> mClientTaskListeners;

    @Nullable
    private final CompatUIHandler mCompatUI;
    public ShellTaskOrganizerExt mExt;
    private FlexibleController mFlexibleController;
    private final CopyOnWriteArrayList<FocusListener> mFocusListeners;
    private final SurfaceControl mHomeTaskOverlayContainer;
    private final CopyOnWriteArrayList<KeyguardOccludingTaskListener> mKeyguardOccludingTaskListeners;

    @Nullable
    private ActivityManager.RunningTaskInfo mLastFocusedTaskInfo;
    private final ArrayMap<IBinder, TaskListener> mLaunchCookieToListener;
    private final SparseArray<IOverviewOverlayLeashInvalidationCallback> mLeashInvalidationCallbacks;
    private final Object mLock;
    private final CopyOnWriteArrayList<LocusIdListener> mLocusIdListeners;
    private final SparseArray<SurfaceControl> mOverviewOverlayLeashes;
    private final CopyOnWriteArrayList<PackageUpdateListener> mPackageUpdateListeners;
    private final ArrayMap<Integer, TaskListener> mPendingTaskToListener;

    @Nullable
    private final Optional<RecentTasksController> mRecentTasks;

    @Nullable
    private final RootTaskDisplayAreaOrganizer mRootTaskDisplayAreaOrganizer;
    private ContainerHierarchyRootTaskListener mRootTaskListener;

    @NonNull
    private final ShellCommandHandler mShellCommandHandler;
    private StageCoordinatorExt mStageCoordinatorExt;
    private StartingWindowController mStartingWindow;
    private final CopyOnWriteArrayList<TaskAppearedListener> mTaskAppearedListeners;
    private final CopyOnWriteArrayList<TaskInfoChangedListener> mTaskInfoChangedListeners;
    private final SparseArray<TaskListener> mTaskListeners;
    private final CopyOnWriteArrayList<TaskVanishedListener> mTaskVanishedListeners;
    private final SparseArray<TaskAppearedInfo> mTasks;
    private Transitions mTransitions;

    @Nullable
    private final UnfoldAnimationController mUnfoldAnimationController;
    private final SparseArray<LocusId> mVisibleTasksWithLocusId;
    private SurfaceControl mZoomTaskSurface;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public interface ContainerHierarchyRootTaskListener {
        default void onRootTaskCreated(@NonNull TaskAppearedInfo taskAppearedInfo, @NonNull String str) {
        }

        default void onRootTaskRemoved(@NonNull WindowContainerToken windowContainerToken) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface FocusListener {
        void onFocusTaskChanged(ActivityManager.RunningTaskInfo runningTaskInfo);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public interface KeyguardOccludingTaskListener {
        void onKeyguardOccludingTaskChanged(int i, @Nullable ActivityManager.RunningTaskInfo runningTaskInfo);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface LocusIdListener {
        void onVisibilityChanged(int i, LocusId locusId, boolean z);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface PackageUpdateListener {
        void onPackageUpdateFinished(List<ActivityManager.RunningTaskInfo> list);

        void onPackageUpdateRequested(List<ActivityManager.RunningTaskInfo> list);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface TaskAppearedListener {
        default void onTaskAppeared(ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface TaskInfoChangedListener {
        default void onTaskInfoChanged(ActivityManager.RunningTaskInfo runningTaskInfo) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface TaskListener extends TaskVanishedListener, TaskAppearedListener, TaskInfoChangedListener {
        default void attachChildSurfaceToTask(int i, SurfaceControl.Builder builder) {
            throw new IllegalStateException("This task listener doesn't support child surface attachment.");
        }

        default void dump(@NonNull PrintWriter printWriter, String str) {
        }

        default boolean hasVisibleFlexibleTasks() {
            return false;
        }

        default void onBackOnTaskRoot(ActivityManager.RunningTaskInfo runningTaskInfo, boolean z, boolean z2, boolean z3) {
        }

        default boolean onNewTaskListenerDetected(ActivityManager.RunningTaskInfo runningTaskInfo, TaskListener taskListener) {
            return true;
        }

        default void reparentChildSurfaceToTask(int i, SurfaceControl surfaceControl, SurfaceControl.Transaction transaction) {
            Log.w(ShellTaskOrganizer.TAG, "This task listener doesn't support child surface reparent." + this);
        }

        default boolean supportCompatUI() {
            return true;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public @interface TaskListenerType {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface TaskVanishedListener {
        default void onTaskVanished(ActivityManager.RunningTaskInfo runningTaskInfo) {
        }
    }

    @VisibleForTesting
    public ShellTaskOrganizer(ShellInit shellInit, ShellCommandHandler shellCommandHandler, @Nullable RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, ITaskOrganizerController iTaskOrganizerController, @Nullable CompatUIHandler compatUIHandler, Optional<UnfoldAnimationController> optional, Optional<RecentTasksController> optional2, ShellExecutor shellExecutor) {
        super(iTaskOrganizerController, shellExecutor);
        this.mTaskListeners = new SparseArray<>();
        this.mTasks = new SparseArray<>();
        this.mLaunchCookieToListener = new ArrayMap<>();
        this.mPendingTaskToListener = new ArrayMap<>();
        this.mVisibleTasksWithLocusId = new SparseArray<>();
        this.mLocusIdListeners = new CopyOnWriteArrayList<>();
        this.mFocusListeners = new CopyOnWriteArrayList<>();
        this.mTaskVanishedListeners = new CopyOnWriteArrayList<>();
        this.mTaskAppearedListeners = new CopyOnWriteArrayList<>();
        this.mTaskInfoChangedListeners = new CopyOnWriteArrayList<>();
        this.mPackageUpdateListeners = new CopyOnWriteArrayList<>();
        this.mKeyguardOccludingTaskListeners = new CopyOnWriteArrayList<>();
        this.mLock = new Object();
        this.mHomeTaskOverlayContainer = new SurfaceControl.Builder().setName("home_task_overlay_container").setContainerLayer().setHidden(false).setCallsite("ShellTaskOrganizer.mHomeTaskOverlayContainer").build();
        this.mOverviewOverlayLeashes = new SparseArray<>();
        this.mLeashInvalidationCallbacks = new SparseArray<>();
        this.mClientTaskListeners = new LinkedList<>();
        this.mShellCommandHandler = shellCommandHandler;
        this.mRootTaskDisplayAreaOrganizer = rootTaskDisplayAreaOrganizer;
        this.mCompatUI = compatUIHandler;
        this.mRecentTasks = optional2;
        this.mUnfoldAnimationController = optional.orElse(null);
        if (shellInit != null) {
            ShellTaskOrganizer$$ExternalSyntheticLambda3 shellTaskOrganizer$$ExternalSyntheticLambda3 = new ShellTaskOrganizer$$ExternalSyntheticLambda3();
            shellTaskOrganizer$$ExternalSyntheticLambda3.f$0 = this;
            VarHandle.storeStoreFence();
            shellInit.addInitCallback(shellTaskOrganizer$$ExternalSyntheticLambda3, this);
        }
        this.mExt = new ShellTaskOrganizerExt(this);
    }

    private void dispatchTaskEventToClientIfNeed(int i, ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl) {
        if (TransitionAnimationUtil.isFoldDevice() || TransitionAnimationUtil.isTabletDevice()) {
            if (this.mClientTaskListeners.isEmpty() || runningTaskInfo == null) {
                Slog.d(TAG, "dispatchTaskEventToClientIfNeed, taskInfo=" + runningTaskInfo);
                return;
            }
            int windowingMode = runningTaskInfo.getWindowingMode();
            if (windowingMode != 1 && windowingMode != 120) {
                KeyguardService$$ExternalSyntheticOutline0.m(windowingMode, "dispatchTaskEventToClientIfNeed, winMode=", TAG);
                return;
            }
            StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("dispatchTaskEventToClientIfNeed, eventType:", i, windowingMode, ", winMode:", ",   leash:");
            sbM.append(surfaceControl);
            Slog.d(TAG, sbM.toString());
            if (i == 0) {
                try {
                    this.mClientTaskListeners.peekLast().onTaskAppeared(runningTaskInfo, surfaceControl);
                    return;
                } catch (RemoteException e) {
                    Slog.e(TAG, "remote onTaskAppeared e:" + e);
                    return;
                }
            }
            if (i == 1) {
                try {
                    this.mClientTaskListeners.peekLast().onTaskVanished(runningTaskInfo);
                    return;
                } catch (RemoteException e2) {
                    Slog.e(TAG, "remote onTaskVanished e:" + e2);
                    return;
                }
            }
            if (i == 2) {
                try {
                    this.mClientTaskListeners.peekLast().onTaskInfoChanged(runningTaskInfo);
                    return;
                } catch (RemoteException e3) {
                    Slog.e(TAG, "remote onTaskInfoChanged e:" + e3);
                    return;
                }
            }
            if (i != 3) {
                return;
            }
            try {
                this.mClientTaskListeners.peekLast().onBackPressedOnTaskRoot(runningTaskInfo);
            } catch (RemoteException e4) {
                Slog.e(TAG, "remote onBackPressedOnTaskRoot e:" + e4);
            }
        }
    }

    @Nullable
    private SurfaceControl getOrCreateOverviewOverlayContainer(int i) {
        if (!isOverviewOverlayEnabled(i) || this.mRootTaskDisplayAreaOrganizer == null) {
            return null;
        }
        if (!this.mOverviewOverlayLeashes.contains(i)) {
            SurfaceControl.Builder callsite = new SurfaceControl.Builder().setName("overview_overlay_container").setContainerLayer().setHidden(false).setCallsite("ShellTaskOrganizer.mOverviewOverlayLeashes");
            this.mRootTaskDisplayAreaOrganizer.attachToDisplayArea(i, callsite);
            this.mOverviewOverlayLeashes.put(i, callsite.build());
        }
        return this.mOverviewOverlayLeashes.get(i);
    }

    private TaskListener getTaskListener(ActivityManager.RunningTaskInfo runningTaskInfo, boolean z) {
        TaskListener taskListener;
        TaskListener taskListener2;
        IBinder iBinder;
        TaskListener taskListener3;
        int i = runningTaskInfo.taskId;
        ArrayList arrayList = runningTaskInfo.launchCookies;
        int size = arrayList.size();
        do {
            size--;
            if (size < 0) {
                if (!this.mPendingTaskToListener.containsKey(Integer.valueOf(i)) || (taskListener2 = this.mPendingTaskToListener.get(Integer.valueOf(i))) == null) {
                    TaskListener taskListener4 = this.mTaskListeners.get(i);
                    return taskListener4 != null ? taskListener4 : (!runningTaskInfo.hasParentTask() || (taskListener = this.mTaskListeners.get(runningTaskInfo.parentTaskId)) == null) ? this.mTaskListeners.get(taskInfoToTaskListenerType(runningTaskInfo)) : taskListener;
                }
                if (z) {
                    if (ProtoLogImpl_938057023.Cache.WM_SHELL_TASK_ORG_enabled[0]) {
                        ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TASK_ORG, 200967326816482836L, 1L, Long.valueOf(i));
                    }
                    this.mPendingTaskToListener.remove(Integer.valueOf(i));
                    this.mTaskListeners.put(i, taskListener2);
                }
                return taskListener2;
            }
            iBinder = (IBinder) arrayList.get(size);
            taskListener3 = this.mLaunchCookieToListener.get(iBinder);
        } while (taskListener3 == null);
        if (z) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_TASK_ORG_enabled[0]) {
                ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TASK_ORG, 3208743327852999704L, 1L, Long.valueOf(i));
            }
            this.mLaunchCookieToListener.remove(iBinder);
            if (this.mPendingTaskToListener.containsKey(Integer.valueOf(i)) && this.mPendingTaskToListener.get(Integer.valueOf(i)) != taskListener3) {
                RecordingInputConnection$$ExternalSyntheticOutline0.m(i, "Conflicting pending task listeners reported for taskId=", TAG);
            }
            this.mPendingTaskToListener.remove(Integer.valueOf(i));
            this.mTaskListeners.put(i, taskListener3);
        }
        return taskListener3;
    }

    private boolean hasFreeformConfigurationChanged(ActivityManager.RunningTaskInfo runningTaskInfo, ActivityManager.RunningTaskInfo runningTaskInfo2) {
        if (runningTaskInfo2.getWindowingMode() != 5) {
            return false;
        }
        return (runningTaskInfo.isVisible == runningTaskInfo2.isVisible && runningTaskInfo.positionInParent.equals(runningTaskInfo2.positionInParent) && Objects.equals(runningTaskInfo.configuration.windowConfiguration.getAppBounds(), runningTaskInfo2.configuration.windowConfiguration.getAppBounds())) ? false : true;
    }

    private void holdZoomSurface(ActivityManager.RunningTaskInfo runningTaskInfo, ActivityManager.RunningTaskInfo runningTaskInfo2) {
        if (runningTaskInfo == null || runningTaskInfo.getWindowingMode() != 100 || runningTaskInfo.hasParentTask()) {
            if (runningTaskInfo == null || runningTaskInfo.getWindowingMode() == 100 || runningTaskInfo2 == null || runningTaskInfo2.getWindowingMode() != 100) {
                return;
            }
            Log.d(TAG, "zoomSurface change");
            this.mZoomTaskSurface = null;
            return;
        }
        if (!runningTaskInfo.isVisible) {
            Log.d(TAG, "zoomSurface invisible");
            this.mZoomTaskSurface = null;
            return;
        }
        TaskAppearedInfo taskAppearedInfo = this.mTasks.get(runningTaskInfo.taskId);
        if (taskAppearedInfo != null) {
            this.mZoomTaskSurface = taskAppearedInfo.getLeash();
            Log.d(TAG, "zoomSurface:" + this.mZoomTaskSurface);
        }
    }

    @VisibleForTesting
    public static boolean isHomeTaskOnDefaultDisplay(ActivityManager.RunningTaskInfo runningTaskInfo) {
        return runningTaskInfo.getActivityType() == 2 && runningTaskInfo.displayId == 0;
    }

    private boolean isOverviewOverlayEnabled(int i) {
        return i != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onInit$0(CompatUIEvent compatUIEvent) {
        int eventId = compatUIEvent.getEventId();
        if (eventId == 0) {
            onSizeCompatRestartButtonAppeared((CompatUIEvents.SizeCompatRestartButtonAppeared) CompatUITypeUtils.asTypeJava(compatUIEvent, CompatUIEvents.SizeCompatRestartButtonAppeared.class));
        } else {
            if (eventId != 1) {
                return;
            }
            onSizeCompatRestartButtonClicked((CompatUIEvents.SizeCompatRestartButtonClicked) CompatUITypeUtils.asTypeJava(compatUIEvent, CompatUIEvents.SizeCompatRestartButtonClicked.class));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onTaskAppeared$1(TaskAppearedInfo taskAppearedInfo, RecentTasksController recentTasksController) {
        recentTasksController.onTaskAdded(taskAppearedInfo.getTaskInfo());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onTaskInfoChanged$3(ActivityManager.RunningTaskInfo runningTaskInfo, RecentTasksController recentTasksController) {
        recentTasksController.removeSplitPair(runningTaskInfo.taskId);
    }

    private void logCompatRestartButtonClicked(@NonNull ActivityManager.RunningTaskInfo runningTaskInfo) {
        if (runningTaskInfo.appCompatTaskInfo.isRestartMenuEnabledForDisplayMove()) {
            logCompatRestartButtonEventReported(runningTaskInfo, 1134, 2);
        } else {
            logCompatRestartButtonEventReported(runningTaskInfo, 387, 2);
        }
    }

    private void logCompatRestartButtonEventReported(@NonNull ActivityManager.RunningTaskInfo runningTaskInfo, int i, int i2) {
        ActivityInfo activityInfo = runningTaskInfo.topActivityInfo;
        if (activityInfo == null) {
            return;
        }
        FrameworkStatsLog.write(i, activityInfo.applicationInfo.uid, i2);
    }

    private void notifyCompatUI(ActivityManager.RunningTaskInfo runningTaskInfo, @Nullable TaskListener taskListener) {
        if (this.mCompatUI == null) {
            return;
        }
        if (taskListener != null && taskListener.supportCompatUI() && runningTaskInfo.appCompatTaskInfo.hasCompatUI() && runningTaskInfo.isVisible) {
            this.mCompatUI.onCompatInfoChanged(new CompatUIInfo(runningTaskInfo, taskListener));
        } else {
            this.mCompatUI.onCompatInfoChanged(new CompatUIInfo(runningTaskInfo, null));
        }
    }

    private void notifyLocusIdChange(int i, LocusId locusId, boolean z) {
        Iterator<LocusIdListener> it = this.mLocusIdListeners.iterator();
        while (it.hasNext()) {
            it.next().onVisibilityChanged(i, locusId, z);
        }
    }

    private void notifyLocusVisibilityIfNeeded(TaskInfo taskInfo) {
        int i = taskInfo.taskId;
        LocusId locusId = this.mVisibleTasksWithLocusId.get(i);
        boolean zEquals = Objects.equals(locusId, taskInfo.mTopActivityLocusId);
        if (locusId == null) {
            LocusId locusId2 = taskInfo.mTopActivityLocusId;
            if (locusId2 == null || !taskInfo.isVisible) {
                return;
            }
            this.mVisibleTasksWithLocusId.put(i, locusId2);
            notifyLocusIdChange(i, taskInfo.mTopActivityLocusId, true);
            return;
        }
        if (zEquals && !taskInfo.isVisible) {
            this.mVisibleTasksWithLocusId.remove(i);
            notifyLocusIdChange(i, taskInfo.mTopActivityLocusId, false);
            return;
        }
        if (zEquals) {
            return;
        }
        boolean z = taskInfo.isVisible;
        SparseArray<LocusId> sparseArray = this.mVisibleTasksWithLocusId;
        if (!z) {
            sparseArray.remove(taskInfo.taskId);
            notifyLocusIdChange(i, locusId, false);
        } else {
            sparseArray.put(i, taskInfo.mTopActivityLocusId);
            notifyLocusIdChange(i, locusId, false);
            notifyLocusIdChange(i, taskInfo.mTopActivityLocusId, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onInit() {
        ShellCommandHandler shellCommandHandler = this.mShellCommandHandler;
        ShellTaskOrganizer$$ExternalSyntheticLambda4 shellTaskOrganizer$$ExternalSyntheticLambda4 = new ShellTaskOrganizer$$ExternalSyntheticLambda4();
        shellTaskOrganizer$$ExternalSyntheticLambda4.f$0 = this;
        VarHandle.storeStoreFence();
        shellCommandHandler.addDumpCallback(shellTaskOrganizer$$ExternalSyntheticLambda4, this);
        CompatUIHandler compatUIHandler = this.mCompatUI;
        if (compatUIHandler != null) {
            ShellTaskOrganizer$$ExternalSyntheticLambda0 shellTaskOrganizer$$ExternalSyntheticLambda0 = new ShellTaskOrganizer$$ExternalSyntheticLambda0(1);
            shellTaskOrganizer$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            compatUIHandler.setCallback(shellTaskOrganizer$$ExternalSyntheticLambda0);
        }
        registerOrganizer();
    }

    private void onTaskAppeared(TaskAppearedInfo taskAppearedInfo) {
        int i = taskAppearedInfo.getTaskInfo().taskId;
        this.mTasks.put(i, taskAppearedInfo);
        TaskListener taskListener = getTaskListener(taskAppearedInfo.getTaskInfo(), true);
        int i2 = 0;
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_TASK_ORG_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TASK_ORG, -3692726879013162739L, 1L, Long.valueOf(i), String.valueOf(taskListener));
        }
        StringBuilder sbM = ListPopupWindow$$ExternalSyntheticOutline0.m(i, "Task appeared taskId=", ", parentTaskId=");
        sbM.append(taskAppearedInfo.getTaskInfo().parentTaskId);
        sbM.append(", taskVisibility=");
        ChildHelper$$ExternalSyntheticOutline0.m(TAG, sbM, taskAppearedInfo.getTaskInfo().isVisible);
        if (taskListener != null) {
            taskListener.onTaskAppeared(taskAppearedInfo.getTaskInfo(), taskAppearedInfo.getLeash());
            dispatchTaskEventToClientIfNeed(0, taskAppearedInfo.getTaskInfo(), taskAppearedInfo.getLeash());
        }
        UnfoldAnimationController unfoldAnimationController = this.mUnfoldAnimationController;
        if (unfoldAnimationController != null) {
            unfoldAnimationController.onTaskAppeared(taskAppearedInfo.getTaskInfo(), taskAppearedInfo.getLeash());
        }
        int i3 = taskAppearedInfo.getTaskInfo().displayId;
        if (isOverviewOverlayEnabled(i3) && taskAppearedInfo.getTaskInfo().getActivityType() == 2) {
            SurfaceControl orCreateOverviewOverlayContainer = getOrCreateOverviewOverlayContainer(i3);
            if (orCreateOverviewOverlayContainer != null) {
                if (ProtoLogImpl_938057023.Cache.WM_SHELL_TASK_ORG_enabled[0]) {
                    ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TASK_ORG, -1900506973963143967L, 1L, Long.valueOf(i3));
                }
                SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
                transaction.setRelativeLayer(orCreateOverviewOverlayContainer, taskAppearedInfo.getLeash(), 1);
                transaction.apply();
            } else if (ProtoLogImpl_938057023.Cache.WM_SHELL_TASK_ORG_enabled[0]) {
                ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TASK_ORG, 6808212502724230558L, 1L, Long.valueOf(i3));
            }
        }
        if (isHomeTaskOnDefaultDisplay(taskAppearedInfo.getTaskInfo())) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_TASK_ORG_enabled[0]) {
                ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TASK_ORG, 4851942932365456466L, 0L, null);
            }
            SurfaceControl.Transaction transaction2 = new SurfaceControl.Transaction();
            transaction2.setLayer(this.mHomeTaskOverlayContainer, Integer.MAX_VALUE);
            transaction2.reparent(this.mHomeTaskOverlayContainer, taskAppearedInfo.getLeash());
            transaction2.apply();
        }
        notifyLocusVisibilityIfNeeded(taskAppearedInfo.getTaskInfo());
        notifyCompatUI(taskAppearedInfo.getTaskInfo(), taskListener);
        Optional<RecentTasksController> optional = this.mRecentTasks;
        ShellTaskOrganizer$$ExternalSyntheticLambda0 shellTaskOrganizer$$ExternalSyntheticLambda0 = new ShellTaskOrganizer$$ExternalSyntheticLambda0(i2);
        shellTaskOrganizer$$ExternalSyntheticLambda0.f$0 = taskAppearedInfo;
        VarHandle.storeStoreFence();
        optional.ifPresent(shellTaskOrganizer$$ExternalSyntheticLambda0);
        this.mExt.handleRunningTaskInfo(taskAppearedInfo.getTaskInfo());
        FlexibleController flexibleController = this.mFlexibleController;
        if (flexibleController != null) {
            flexibleController.onTaskAppeared(taskAppearedInfo.getTaskInfo(), taskAppearedInfo.getLeash());
        }
        Iterator<TaskAppearedListener> it = this.mTaskAppearedListeners.iterator();
        while (it.hasNext()) {
            it.next().onTaskAppeared(taskAppearedInfo.getTaskInfo(), taskAppearedInfo.getLeash());
        }
    }

    @TaskListenerType
    @VisibleForTesting
    public static int taskInfoToTaskListenerType(ActivityManager.RunningTaskInfo runningTaskInfo) {
        int windowingMode = runningTaskInfo.getWindowingMode();
        if (windowingMode == 1) {
            return -2;
        }
        if (windowingMode == 2) {
            return -4;
        }
        if (windowingMode == 5) {
            return -5;
        }
        if (windowingMode == 6) {
            return -3;
        }
        if (windowingMode != 100) {
            return (windowingMode == 115 || windowingMode == 120) ? -2 : -1;
        }
        return -100;
    }

    public static String taskListenerTypeToString(@TaskListenerType int i) {
        return i != -5 ? i != -4 ? i != -3 ? i != -2 ? i != -1 ? i != 100 ? ListPopupWindow$$ExternalSyntheticOutline0.m(i, "taskId#") : "TASK_LISTENER_TYPE_ZOOM" : "TASK_LISTENER_TYPE_UNDEFINED" : "TASK_LISTENER_TYPE_FULLSCREEN" : "TASK_LISTENER_TYPE_MULTI_WINDOW" : "TASK_LISTENER_TYPE_PIP" : "TASK_LISTENER_TYPE_FREEFORM";
    }

    private boolean updateTaskListenerIfNeeded(ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl, TaskListener taskListener, TaskListener taskListener2) {
        if (taskListener == taskListener2) {
            return false;
        }
        if (BubbleFlagHelper.enableRootTaskForBubble() && taskListener != null && !taskListener.onNewTaskListenerDetected(runningTaskInfo, taskListener2)) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_TASK_ORG_enabled[0]) {
                ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TASK_ORG, -4840672341876523810L, 0L, String.valueOf(taskListener), String.valueOf(taskListener2));
            }
            taskListener2.onTaskVanished(runningTaskInfo);
            this.mTaskListeners.put(runningTaskInfo.taskId, taskListener);
            return false;
        }
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_TASK_ORG_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TASK_ORG, -7000712128350831278L, 0L, String.valueOf(taskListener), String.valueOf(taskListener2));
        }
        if (taskListener != null) {
            taskListener.onTaskVanished(runningTaskInfo);
            dispatchTaskEventToClientIfNeed(1, runningTaskInfo, surfaceControl);
        }
        if (taskListener2 != null) {
            taskListener2.onTaskAppeared(runningTaskInfo, surfaceControl);
            dispatchTaskEventToClientIfNeed(0, runningTaskInfo, surfaceControl);
        }
        return true;
    }

    public void addFocusListener(FocusListener focusListener) {
        synchronized (this.mLock) {
            try {
                this.mFocusListeners.add(focusListener);
                ActivityManager.RunningTaskInfo runningTaskInfo = this.mLastFocusedTaskInfo;
                if (runningTaskInfo != null) {
                    focusListener.onFocusTaskChanged(runningTaskInfo);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void addKeyguardOccludingTaskListener(@NonNull KeyguardOccludingTaskListener keyguardOccludingTaskListener) {
        Objects.requireNonNull(keyguardOccludingTaskListener, "listener cannot be null");
        synchronized (this.mLock) {
            this.mKeyguardOccludingTaskListeners.add(keyguardOccludingTaskListener);
        }
    }

    public void addListenerForTaskId(TaskListener taskListener, int i) {
        synchronized (this.mLock) {
            try {
                if (ProtoLogImpl_938057023.Cache.WM_SHELL_TASK_ORG_enabled[0]) {
                    ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TASK_ORG, -1452534181178036150L, 1L, Long.valueOf(i));
                }
                TaskListener taskListener2 = this.mTaskListeners.get(i);
                if (taskListener2 != null) {
                    if (taskListener2 == taskListener) {
                        return;
                    }
                    throw new IllegalArgumentException("Listener for taskId=" + i + " already exists");
                }
                TaskAppearedInfo taskAppearedInfo = this.mTasks.get(i);
                if (taskAppearedInfo == null) {
                    if (ProtoLogImpl_938057023.Cache.WM_SHELL_TASK_ORG_enabled[0]) {
                        ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TASK_ORG, -275453194482074594L, 0L, null);
                    }
                    this.mPendingTaskToListener.put(Integer.valueOf(i), taskListener);
                } else {
                    TaskListener taskListener3 = getTaskListener(taskAppearedInfo.getTaskInfo());
                    this.mTaskListeners.put(i, taskListener);
                    updateTaskListenerIfNeeded(taskAppearedInfo.getTaskInfo(), taskAppearedInfo.getLeash(), taskListener3, taskListener);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void addListenerForType(TaskListener taskListener, @TaskListenerType int... iArr) {
        synchronized (this.mLock) {
            try {
                if (ProtoLogImpl_938057023.Cache.WM_SHELL_TASK_ORG_enabled[0]) {
                    ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TASK_ORG, -3661524279245587623L, 0L, String.valueOf(Arrays.toString(iArr)), String.valueOf(taskListener));
                }
                for (int i : iArr) {
                    if (this.mTaskListeners.get(i) != null) {
                        throw new IllegalArgumentException("Listener for listenerType=" + i + " already exists");
                    }
                    this.mTaskListeners.put(i, taskListener);
                }
                for (int size = this.mTasks.size() - 1; size >= 0; size--) {
                    TaskAppearedInfo taskAppearedInfoValueAt = this.mTasks.valueAt(size);
                    if (getTaskListener(taskAppearedInfoValueAt.getTaskInfo()) == taskListener) {
                        taskListener.onTaskAppeared(taskAppearedInfoValueAt.getTaskInfo(), taskAppearedInfoValueAt.getLeash());
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void addLocusIdListener(LocusIdListener locusIdListener) {
        synchronized (this.mLock) {
            try {
                this.mLocusIdListeners.add(locusIdListener);
                for (int i = 0; i < this.mVisibleTasksWithLocusId.size(); i++) {
                    locusIdListener.onVisibilityChanged(this.mVisibleTasksWithLocusId.keyAt(i), this.mVisibleTasksWithLocusId.valueAt(i), true);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void addPackageUpdateListener(PackageUpdateListener packageUpdateListener) {
        synchronized (this.mLock) {
            this.mPackageUpdateListeners.add(packageUpdateListener);
        }
    }

    public void addStartingWindow(StartingWindowInfo startingWindowInfo) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        OplusTransitionReflectionHelper.callGcSupression();
        if (startingWindowInfo == null) {
            return;
        }
        StartingWindowController startingWindowController = this.mStartingWindow;
        if (startingWindowController != null) {
            startingWindowController.addStartingWindow(startingWindowInfo);
        }
        this.mExt.onStartingWindowAdding(startingWindowInfo);
    }

    public void addTaskAppearedListener(TaskAppearedListener taskAppearedListener) {
        synchronized (this.mLock) {
            this.mTaskAppearedListeners.add(taskAppearedListener);
        }
    }

    public void addTaskInfoChangedListener(TaskInfoChangedListener taskInfoChangedListener) {
        synchronized (this.mLock) {
            this.mTaskInfoChangedListeners.add(taskInfoChangedListener);
        }
    }

    public void addTaskVanishedListener(TaskVanishedListener taskVanishedListener) {
        synchronized (this.mLock) {
            this.mTaskVanishedListeners.add(taskVanishedListener);
        }
    }

    public void adjustChangeForFlexibleMinimizeIfNeed(Transitions.ActiveTransition activeTransition, SurfaceControl.Transaction transaction) {
        this.mExt.adjustChangeForFlexibleMinimizeIfNeed(activeTransition, transaction);
        this.mExt.adjustChangeForExitingMinimizeIfNeed(activeTransition, transaction);
    }

    public int applySyncTransaction(@NonNull WindowContainerTransaction windowContainerTransaction, @NonNull WindowContainerTransactionCallback windowContainerTransactionCallback) {
        if (!windowContainerTransaction.isEmpty() && ProtoLogImpl_938057023.Cache.WM_SHELL_TASK_ORG_NOISY_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TASK_ORG_NOISY, 4306359064628376430L, 0L, String.valueOf(windowContainerTransaction), String.valueOf(Debug.getCallers(4)));
        }
        return super.applySyncTransaction(windowContainerTransaction, windowContainerTransactionCallback);
    }

    public void applyTransaction(@NonNull WindowContainerTransaction windowContainerTransaction) {
        if (!windowContainerTransaction.isEmpty() && ProtoLogImpl_938057023.Cache.WM_SHELL_TASK_ORG_NOISY_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TASK_ORG_NOISY, 4566121869627963792L, 0L, String.valueOf(windowContainerTransaction), String.valueOf(Debug.getCallers(4)));
        }
        super.applyTransaction(windowContainerTransaction);
    }

    public void applyTransactionWithLog(WindowContainerTransaction windowContainerTransaction, String str, int i) {
        String str2;
        StringBuilder sb = new StringBuilder("applyTransaction, wct=");
        sb.append(windowContainerTransaction);
        sb.append(", callsite=");
        sb.append(str);
        if (i > 0) {
            str2 = ", caller=" + Debug.getCallers(i);
        } else {
            str2 = "";
        }
        sb.append(str2);
        LogUtil.debugD(TAG, sb.toString());
        applyTransaction(windowContainerTransaction);
    }

    public void copySplashScreenView(int i) {
        StartingWindowController startingWindowController = this.mStartingWindow;
        if (startingWindowController != null) {
            startingWindowController.copySplashScreenView(i);
        }
    }

    @Nullable
    public TaskAppearedInfo createTask(@NonNull TaskCreationParams taskCreationParams, TaskListener taskListener) {
        if (taskListener != null) {
            setPendingLaunchCookieListener(taskCreationParams.getLaunchCookie(), taskListener);
        }
        TaskAppearedInfo taskAppearedInfoCreateTask = createTask(taskCreationParams);
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_TASK_ORG_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TASK_ORG, -1981914776022468108L, 20L, String.valueOf(taskAppearedInfoCreateTask != null ? taskAppearedInfoCreateTask.getTaskInfo().token : null), Long.valueOf(taskCreationParams.getDisplayId()), Long.valueOf(taskCreationParams.getWindowingMode()), String.valueOf(taskListener));
        }
        return taskAppearedInfoCreateTask;
    }

    public boolean deleteTask(@NonNull WindowContainerToken windowContainerToken) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_TASK_ORG_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TASK_ORG, -2833889420813059540L, 0L, String.valueOf(windowContainerToken));
        }
        ContainerHierarchyRootTaskListener containerHierarchyRootTaskListener = this.mRootTaskListener;
        if (containerHierarchyRootTaskListener != null) {
            containerHierarchyRootTaskListener.onRootTaskRemoved(windowContainerToken);
        }
        return super.deleteTask(windowContainerToken);
    }

    public void dump(@NonNull PrintWriter printWriter, String str) {
        synchronized (this.mLock) {
            try {
                String str2 = str + "  ";
                String strConcat = str2.concat("  ");
                printWriter.println(str + TAG);
                printWriter.println(str2 + this.mTaskListeners.size() + " Listeners");
                for (int size = this.mTaskListeners.size() + (-1); size >= 0; size += -1) {
                    int iKeyAt = this.mTaskListeners.keyAt(size);
                    TaskListener taskListenerValueAt = this.mTaskListeners.valueAt(size);
                    printWriter.println(str2 + "#" + size + " " + taskListenerTypeToString(iKeyAt));
                    taskListenerValueAt.dump(printWriter, strConcat);
                }
                printWriter.println();
                printWriter.println(str2 + this.mTasks.size() + " Tasks");
                for (int size2 = this.mTasks.size() + (-1); size2 >= 0; size2 += -1) {
                    int iKeyAt2 = this.mTasks.keyAt(size2);
                    TaskAppearedInfo taskAppearedInfoValueAt = this.mTasks.valueAt(size2);
                    TaskListener taskListener = getTaskListener(taskAppearedInfoValueAt.getTaskInfo());
                    int windowingMode = taskAppearedInfoValueAt.getTaskInfo().getWindowingMode();
                    String packageName = "";
                    if (taskAppearedInfoValueAt.getTaskInfo().baseActivity != null) {
                        packageName = taskAppearedInfoValueAt.getTaskInfo().baseActivity.getPackageName();
                    }
                    printWriter.println(str2 + "#" + size2 + " task=" + iKeyAt2 + " listener=" + taskListener + " wmMode=" + windowingMode + " pkg=" + packageName + " bounds=" + taskAppearedInfoValueAt.getTaskInfo().getConfiguration().windowConfiguration.getBounds() + " running=" + taskAppearedInfoValueAt.getTaskInfo().isRunning + " visible=" + taskAppearedInfoValueAt.getTaskInfo().isVisible + " focused=" + taskAppearedInfoValueAt.getTaskInfo().isFocused);
                }
                printWriter.println();
                printWriter.println(str2 + this.mLaunchCookieToListener.size() + " Pending launch cookies listeners");
                for (int size3 = this.mLaunchCookieToListener.size() + (-1); size3 >= 0; size3 += -1) {
                    printWriter.println(str2 + "#" + size3 + " cookie=" + this.mLaunchCookieToListener.keyAt(size3) + " listener=" + this.mLaunchCookieToListener.valueAt(size3));
                }
                printWriter.println();
                printWriter.println(str2 + this.mPendingTaskToListener.size() + " Pending task listeners");
                for (int size4 = this.mPendingTaskToListener.size() + (-1); size4 >= 0; size4 += -1) {
                    printWriter.println(str2 + "#" + size4 + " taskId=" + this.mPendingTaskToListener.keyAt(size4).intValue() + " listener=" + this.mPendingTaskToListener.valueAt(size4));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public ActivityManager.RunningTaskInfo getBracketModeTaskInfo() {
        synchronized (this.mLock) {
            try {
                for (int size = this.mTasks.size() - 1; size >= 0; size--) {
                    ActivityManager.RunningTaskInfo taskInfo = this.mTasks.valueAt(size).getTaskInfo();
                    if (taskInfo.getWindowingMode() == 115) {
                        return taskInfo;
                    }
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public ActivityManager.RunningTaskInfo getCompactModeTaskInfo() {
        synchronized (this.mLock) {
            try {
                for (int size = this.mTasks.size() - 1; size >= 0; size--) {
                    ActivityManager.RunningTaskInfo taskInfo = this.mTasks.valueAt(size).getTaskInfo();
                    if (taskInfo.getWindowingMode() == 120) {
                        return taskInfo;
                    }
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public ActivityManager.RunningTaskInfo getHomeOrRecentsTaskInfo() {
        int i;
        synchronized (this.mLock) {
            while (i < this.mTasks.size()) {
                try {
                    ActivityManager.RunningTaskInfo taskInfo = this.mTasks.valueAt(i).getTaskInfo();
                    Log.d(TAG, "getHomeOrRecentsTaskInfo taskInfo:" + taskInfo + " type:" + taskInfo.topActivityType + " visible:" + taskInfo.isVisible + " ACTIVITY_TYPE_HOME:2 ACTIVITY_TYPE_RECENTS:3");
                    int i2 = taskInfo.topActivityType;
                    i = (i2 == 2 || i2 == 3) ? 0 : i + 1;
                    return taskInfo;
                } finally {
                }
            }
            return null;
        }
    }

    @NonNull
    public SurfaceControl getHomeTaskOverlayContainer() {
        return this.mHomeTaskOverlayContainer;
    }

    @Nullable
    public SurfaceControl getHomeTaskSurface(int i) {
        for (int i2 = 0; i2 < this.mTasks.size(); i2++) {
            TaskAppearedInfo taskAppearedInfoValueAt = this.mTasks.valueAt(i2);
            if (taskAppearedInfoValueAt.getTaskInfo().getActivityType() == 2 && taskAppearedInfoValueAt.getTaskInfo().displayId == i) {
                return taskAppearedInfoValueAt.getLeash();
            }
        }
        return null;
    }

    @NonNull
    public List<Pair<ActivityManager.RunningTaskInfo, SurfaceControl>> getInitialTasks() {
        ArrayList arrayList = new ArrayList();
        for (int size = this.mTasks.size() - 1; size >= 0; size--) {
            TaskAppearedInfo taskAppearedInfoValueAt = this.mTasks.valueAt(size);
            arrayList.add(new Pair(taskAppearedInfoValueAt.getTaskInfo(), taskAppearedInfoValueAt.getLeash()));
        }
        return arrayList;
    }

    public ActivityManager.RunningTaskInfo getLastFocusedTaskInfo() {
        ActivityManager.RunningTaskInfo runningTaskInfo = this.mLastFocusedTaskInfo;
        if (runningTaskInfo != null) {
            return getRunningTaskInfo(runningTaskInfo.taskId);
        }
        return null;
    }

    @Nullable
    public SurfaceControl getOverviewOverlayContainer(int i) {
        return getOrCreateOverviewOverlayContainer(i);
    }

    @Nullable
    public ActivityManager.RunningTaskInfo getRunningTaskInfo(int i) {
        ActivityManager.RunningTaskInfo taskInfo;
        synchronized (this.mLock) {
            try {
                TaskAppearedInfo taskAppearedInfo = this.mTasks.get(i);
                taskInfo = taskAppearedInfo != null ? taskAppearedInfo.getTaskInfo() : null;
            } catch (Throwable th) {
                throw th;
            }
        }
        return taskInfo;
    }

    public ArrayList<ActivityManager.RunningTaskInfo> getRunningTasks(int i) {
        ArrayList<ActivityManager.RunningTaskInfo> arrayList = new ArrayList<>();
        for (int i2 = 0; i2 < this.mTasks.size(); i2++) {
            ActivityManager.RunningTaskInfo taskInfo = this.mTasks.valueAt(i2).getTaskInfo();
            if (taskInfo.displayId == i) {
                arrayList.add(taskInfo);
            }
        }
        return arrayList;
    }

    public StageCoordinatorExt getStageCoordinator() {
        return this.mStageCoordinatorExt;
    }

    public SurfaceControl getTaskSurface(int i) {
        SurfaceControl leash;
        synchronized (this.mLock) {
            try {
                TaskAppearedInfo taskAppearedInfo = this.mTasks.get(i);
                leash = taskAppearedInfo != null ? taskAppearedInfo.getLeash() : null;
            } catch (Throwable th) {
                throw th;
            }
        }
        return leash;
    }

    public SparseArray<TaskAppearedInfo> getTasks() {
        return this.mTasks;
    }

    public SparseArray<ActivityManager.RunningTaskInfo> getVisibleFlexibleTaskInfo() {
        return this.mExt.getVisibleFlexibleTaskInfo();
    }

    public ActivityManager.RunningTaskInfo getVisibleStandardFullscreenTaskInfo() {
        synchronized (this.mLock) {
            try {
                for (int size = this.mTasks.size() - 1; size >= 0; size--) {
                    ActivityManager.RunningTaskInfo taskInfo = this.mTasks.valueAt(size).getTaskInfo();
                    if (taskInfo.topActivityType == 1 && (taskInfo.getWindowingMode() == 1 || taskInfo.getWindowingMode() == 120)) {
                        if (taskInfo.displayId == 0 && taskInfo.isVisible && taskInfo.taskId != this.mStageCoordinatorExt.getRootTaskId()) {
                            Log.d(TAG, "getVisibleStandardFullscreenTaskInfo taskInfo:" + taskInfo + " type:" + taskInfo.topActivityType + " visible:" + taskInfo.isVisible);
                            return taskInfo;
                        }
                    }
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public SurfaceControl getZoomTaskSurface(int i) {
        TaskAppearedInfo taskAppearedInfo = this.mTasks.get(i);
        if (taskAppearedInfo != null) {
            return taskAppearedInfo.getLeash();
        }
        return null;
    }

    @VisibleForTesting
    public boolean hasTaskListener(int i) {
        return this.mTaskListeners.contains(i);
    }

    public boolean hasVisibleFlexibleTasks() {
        return this.mTaskListeners.get(-2).hasVisibleFlexibleTasks();
    }

    public void initStartingWindow(StartingWindowController startingWindowController) {
        this.mStartingWindow = startingWindowController;
    }

    public void initializeDependencies(Transitions transitions) {
        this.mTransitions = transitions;
        registerOrganizer();
    }

    public boolean isOnCanvas() {
        return this.mExt.isOnCanvas();
    }

    public boolean isOnThreeFlexibleCanvas() {
        return this.mExt.isOnThreeFlexibleCanvas();
    }

    public void onAppSplashScreenViewRemoved(int i) {
        StartingWindowController startingWindowController = this.mStartingWindow;
        if (startingWindowController != null) {
            startingWindowController.onAppSplashScreenViewRemoved(i);
        }
    }

    public void onBackOnTaskRoot(ActivityManager.RunningTaskInfo runningTaskInfo, boolean z, boolean z2, boolean z3) {
        synchronized (this.mLock) {
            try {
                if (ProtoLogImpl_938057023.Cache.WM_SHELL_TASK_ORG_enabled[0]) {
                    ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TASK_ORG, -4917107799715332197L, 253L, Long.valueOf(runningTaskInfo.taskId), Boolean.valueOf(z), Boolean.valueOf(z2), Boolean.valueOf(z3));
                }
                TaskListener taskListener = getTaskListener(runningTaskInfo);
                if (taskListener != null) {
                    taskListener.onBackOnTaskRoot(runningTaskInfo, z, z2, z3);
                    dispatchTaskEventToClientIfNeed(3, runningTaskInfo, null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void onImeDrawnOnTask(int i) {
        StartingWindowController startingWindowController = this.mStartingWindow;
        if (startingWindowController != null) {
            startingWindowController.onImeDrawnOnTask(i);
        }
    }

    public void onKeyguardOccludingTaskChanged(int i, @Nullable ActivityManager.RunningTaskInfo runningTaskInfo) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, 117783400847456595L, 5L, Long.valueOf(i), Long.valueOf(runningTaskInfo != null ? runningTaskInfo.taskId : -1L));
        }
        Iterator<KeyguardOccludingTaskListener> it = this.mKeyguardOccludingTaskListeners.iterator();
        while (it.hasNext()) {
            it.next().onKeyguardOccludingTaskChanged(i, runningTaskInfo);
        }
    }

    public void onLandScapeSceneExit(boolean z) {
        if (this.mClientTaskListeners.isEmpty() || this.mClientTaskListeners.peekLast() == null) {
            return;
        }
        Slog.d(TAG, "onLandScapeSceneExit, isRecent is: " + z);
        try {
            this.mClientTaskListeners.peekLast().onLandScapeSceneExit(z);
        } catch (RemoteException e) {
            Slog.e(TAG, "remote onLandScapeSceneExit e:" + e);
        }
    }

    public void onPackageUpdateFinished(@NonNull List<ActivityManager.RunningTaskInfo> list) {
        synchronized (this.mLock) {
            try {
                Iterator<PackageUpdateListener> it = this.mPackageUpdateListeners.iterator();
                while (it.hasNext()) {
                    it.next().onPackageUpdateFinished(list);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void onPackageUpdateRequested(@NonNull List<ActivityManager.RunningTaskInfo> list) {
        synchronized (this.mLock) {
            try {
                Iterator<PackageUpdateListener> it = this.mPackageUpdateListeners.iterator();
                while (it.hasNext()) {
                    it.next().onPackageUpdateRequested(list);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @VisibleForTesting
    public void onSizeCompatRestartButtonAppeared(@NonNull CompatUIEvents.SizeCompatRestartButtonAppeared sizeCompatRestartButtonAppeared) {
        TaskAppearedInfo taskAppearedInfo;
        int taskId = sizeCompatRestartButtonAppeared.getTaskId();
        synchronized (this.mLock) {
            taskAppearedInfo = this.mTasks.get(taskId);
        }
        if (taskAppearedInfo == null) {
            return;
        }
        logCompatRestartButtonEventReported(taskAppearedInfo.getTaskInfo(), 387, 1);
    }

    @VisibleForTesting
    public void onSizeCompatRestartButtonClicked(@NonNull CompatUIEvents.SizeCompatRestartButtonClicked sizeCompatRestartButtonClicked) {
        TaskAppearedInfo taskAppearedInfo;
        int taskId = sizeCompatRestartButtonClicked.getTaskId();
        synchronized (this.mLock) {
            taskAppearedInfo = this.mTasks.get(taskId);
        }
        if (taskAppearedInfo == null) {
            return;
        }
        ActivityManager.RunningTaskInfo taskInfo = taskAppearedInfo.getTaskInfo();
        logCompatRestartButtonClicked(taskInfo);
        restartTaskTopActivityProcessIfVisible(taskInfo.token);
    }

    public void onTaskInfoChanged(ActivityManager.RunningTaskInfo runningTaskInfo) {
        CompatUIController compatUIController;
        synchronized (this.mLock) {
            try {
                int i = 0;
                if (ProtoLogImpl_938057023.Cache.WM_SHELL_TASK_ORG_NOISY_enabled[0]) {
                    ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TASK_ORG_NOISY, -1432489343202410693L, 1L, Long.valueOf(runningTaskInfo.taskId));
                }
                UnfoldAnimationController unfoldAnimationController = this.mUnfoldAnimationController;
                if (unfoldAnimationController != null) {
                    unfoldAnimationController.onTaskInfoChanged(runningTaskInfo);
                }
                TaskAppearedInfo taskAppearedInfo = this.mTasks.get(runningTaskInfo.taskId);
                if (taskAppearedInfo == null) {
                    Log.d(TAG, "Task info changed, not found taskId=" + runningTaskInfo.taskId);
                    return;
                }
                TaskListener taskListener = getTaskListener(taskAppearedInfo.getTaskInfo());
                int i2 = 1;
                TaskListener taskListener2 = getTaskListener(runningTaskInfo, true);
                runningTaskInfo.isInteractive = taskAppearedInfo.getTaskInfo().isInteractive;
                this.mTasks.put(runningTaskInfo.taskId, new TaskAppearedInfo(runningTaskInfo, taskAppearedInfo.getLeash()));
                if (DEBUG) {
                    Slog.d(TAG, "onTaskInfoChanged in shell\n    old --> taskId " + taskAppearedInfo.getTaskInfo().taskId + " parentTaskId " + taskAppearedInfo.getTaskInfo().parentTaskId + " taskVisibility " + taskAppearedInfo.getTaskInfo().isVisible + " bounds" + taskAppearedInfo.getTaskInfo().configuration.windowConfiguration.getBounds() + " oldListener " + taskListener + "\n    new --> taskId " + runningTaskInfo.taskId + " parentTaskId " + runningTaskInfo.parentTaskId + " taskVisibility " + runningTaskInfo.isVisible + " bounds" + runningTaskInfo.configuration.windowConfiguration.getBounds() + " newListener " + taskListener2 + " isLaunchTaskToFullScreen " + FlexibleUtils.getLaunchTaskToFullscreen(runningTaskInfo) + " scenario " + TransitionAnimationUtil.getScenario(runningTaskInfo.getConfiguration()));
                }
                boolean zUpdateTaskListenerIfNeeded = updateTaskListenerIfNeeded(runningTaskInfo, taskAppearedInfo.getLeash(), taskListener, taskListener2);
                if (!zUpdateTaskListenerIfNeeded && taskListener != null) {
                    taskListener.onTaskInfoChanged(runningTaskInfo);
                    dispatchTaskEventToClientIfNeed(2, runningTaskInfo, null);
                }
                notifyLocusVisibilityIfNeeded(runningTaskInfo);
                if (zUpdateTaskListenerIfNeeded || !runningTaskInfo.equalsForCompatUi(taskAppearedInfo.getTaskInfo())) {
                    notifyCompatUI(runningTaskInfo, taskListener2);
                } else {
                    CompatUIHandler compatUIHandler = this.mCompatUI;
                    if (compatUIHandler != null && (compatUIHandler instanceof CompatUIController) && (compatUIController = (CompatUIController) compatUIHandler) != null) {
                        compatUIController.getExtImpl().topActivityChanged(runningTaskInfo, taskAppearedInfo.getTaskInfo());
                    }
                }
                if (taskAppearedInfo.getTaskInfo().getWindowingMode() != runningTaskInfo.getWindowingMode() || hasFreeformConfigurationChanged(taskAppearedInfo.getTaskInfo(), runningTaskInfo)) {
                    Optional<RecentTasksController> optional = this.mRecentTasks;
                    ShellTaskOrganizer$$ExternalSyntheticLambda1 shellTaskOrganizer$$ExternalSyntheticLambda1 = new ShellTaskOrganizer$$ExternalSyntheticLambda1(i);
                    shellTaskOrganizer$$ExternalSyntheticLambda1.f$0 = runningTaskInfo;
                    VarHandle.storeStoreFence();
                    optional.ifPresent(shellTaskOrganizer$$ExternalSyntheticLambda1);
                }
                if (runningTaskInfo.getWindowingMode() == 120 && runningTaskInfo.isVisible) {
                    Optional<RecentTasksController> optional2 = this.mRecentTasks;
                    ShellTaskOrganizer$$ExternalSyntheticLambda1 shellTaskOrganizer$$ExternalSyntheticLambda12 = new ShellTaskOrganizer$$ExternalSyntheticLambda1(i2);
                    shellTaskOrganizer$$ExternalSyntheticLambda12.f$0 = runningTaskInfo;
                    VarHandle.storeStoreFence();
                    optional2.ifPresent(shellTaskOrganizer$$ExternalSyntheticLambda12);
                }
                if (runningTaskInfo.isFocused || (runningTaskInfo.topActivityType == 2 && runningTaskInfo.isVisible)) {
                    i = 1;
                }
                ActivityManager.RunningTaskInfo runningTaskInfo2 = this.mLastFocusedTaskInfo;
                if ((runningTaskInfo2 == null || runningTaskInfo2.taskId != runningTaskInfo.taskId || runningTaskInfo2.getWindowingMode() != runningTaskInfo.getWindowingMode()) && i != 0) {
                    Iterator<FocusListener> it = this.mFocusListeners.iterator();
                    while (it.hasNext()) {
                        it.next().onFocusTaskChanged(runningTaskInfo);
                    }
                    this.mLastFocusedTaskInfo = runningTaskInfo;
                }
                holdZoomSurface(runningTaskInfo, taskAppearedInfo.getTaskInfo());
                this.mExt.handleRunningTaskInfo(runningTaskInfo);
                SurfaceControl leash = taskAppearedInfo.getLeash();
                Iterator<TaskInfoChangedListener> it2 = this.mTaskInfoChangedListeners.iterator();
                while (it2.hasNext()) {
                    it2.next().onTaskInfoChanged(runningTaskInfo);
                }
                FlexibleController flexibleController = this.mFlexibleController;
                if (flexibleController != null) {
                    flexibleController.onTaskInfoChanged(runningTaskInfo, leash);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void onTaskInfoUpdated(ActivityManager.RunningTaskInfo runningTaskInfo) {
        synchronized (this.mLock) {
            try {
                TaskAppearedInfo taskAppearedInfo = this.mTasks.get(runningTaskInfo.taskId);
                if (taskAppearedInfo != null) {
                    taskAppearedInfo.getTaskInfo().isInteractive = runningTaskInfo.isInteractive;
                } else {
                    if (ProtoLogImpl_938057023.Cache.WM_SHELL_TASK_ORG_NOISY_enabled[0]) {
                        ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TASK_ORG_NOISY, -4010020626628529944L, 1L, Long.valueOf(runningTaskInfo.taskId));
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void onTaskVanished(ActivityManager.RunningTaskInfo runningTaskInfo) {
        synchronized (this.mLock) {
            try {
                if (ProtoLogImpl_938057023.Cache.WM_SHELL_TASK_ORG_enabled[0]) {
                    ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TASK_ORG, 8756077958776566595L, 1L, Long.valueOf(runningTaskInfo.taskId));
                }
                UnfoldAnimationController unfoldAnimationController = this.mUnfoldAnimationController;
                if (unfoldAnimationController != null) {
                    unfoldAnimationController.onTaskVanished(runningTaskInfo);
                }
                int i = runningTaskInfo.taskId;
                Log.d(TAG, "Task vanished taskId=" + i);
                if (this.mTasks.get(i) == null) {
                    Log.d(TAG, "Task vanished, not found taskId=" + i);
                    return;
                }
                TaskAppearedInfo taskAppearedInfo = this.mTasks.get(i);
                TaskListener taskListener = getTaskListener(taskAppearedInfo.getTaskInfo());
                this.mTasks.remove(i);
                if (taskListener != null) {
                    taskListener.onTaskVanished(runningTaskInfo);
                    dispatchTaskEventToClientIfNeed(1, runningTaskInfo, null);
                }
                notifyLocusVisibilityIfNeeded(runningTaskInfo);
                notifyCompatUI(runningTaskInfo, null);
                Optional<RecentTasksController> optional = this.mRecentTasks;
                ShellTaskOrganizer$$ExternalSyntheticLambda1 shellTaskOrganizer$$ExternalSyntheticLambda1 = new ShellTaskOrganizer$$ExternalSyntheticLambda1(2);
                shellTaskOrganizer$$ExternalSyntheticLambda1.f$0 = runningTaskInfo;
                VarHandle.storeStoreFence();
                optional.ifPresent(shellTaskOrganizer$$ExternalSyntheticLambda1);
                int i2 = taskAppearedInfo.getTaskInfo().displayId;
                if (isOverviewOverlayEnabled(i2) && runningTaskInfo.getActivityType() == 2 && this.mOverviewOverlayLeashes.contains(i2)) {
                    if (ProtoLogImpl_938057023.Cache.WM_SHELL_TASK_ORG_enabled[0]) {
                        ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TASK_ORG, -693807859080545037L, 1L, Long.valueOf(i2));
                    }
                    SurfaceControl surfaceControl = (SurfaceControl) this.mOverviewOverlayLeashes.removeReturnOld(i2);
                    SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
                    transaction.remove(surfaceControl);
                    transaction.apply();
                    IOverviewOverlayLeashInvalidationCallback iOverviewOverlayLeashInvalidationCallback = this.mLeashInvalidationCallbacks.get(i2);
                    if (iOverviewOverlayLeashInvalidationCallback != null) {
                        try {
                            if (ProtoLogImpl_938057023.Cache.WM_SHELL_TASK_ORG_enabled[0]) {
                                ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TASK_ORG, 4836741699795105103L, 1L, Long.valueOf(i2));
                            }
                            iOverviewOverlayLeashInvalidationCallback.onOverviewOverlayLeashInvalidated();
                        } catch (RemoteException unused) {
                            if (ProtoLogImpl_938057023.Cache.WM_SHELL_TASK_ORG_enabled[0]) {
                                ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TASK_ORG, -5666039323759331616L, 1L, Long.valueOf(i2));
                            }
                        }
                    }
                }
                if (isHomeTaskOnDefaultDisplay(runningTaskInfo)) {
                    SurfaceControl.Transaction transaction2 = new SurfaceControl.Transaction();
                    transaction2.reparent(this.mHomeTaskOverlayContainer, null);
                    transaction2.apply();
                    if (ProtoLogImpl_938057023.Cache.WM_SHELL_TASK_ORG_enabled[0]) {
                        ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TASK_ORG, 2257855729973411439L, 0L, null);
                    }
                }
                Iterator<TaskVanishedListener> it = this.mTaskVanishedListeners.iterator();
                while (it.hasNext()) {
                    it.next().onTaskVanished(runningTaskInfo);
                }
                this.mExt.handleRunningTaskInfo(runningTaskInfo);
                FlexibleController flexibleController = this.mFlexibleController;
                if (flexibleController != null) {
                    flexibleController.onTaskVanished(runningTaskInfo);
                }
                FlexibleSeekBarManager.getInstance().removeAlpha(runningTaskInfo);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void onTransitionFinish(boolean z, int i, boolean z2) {
        if (this.mClientTaskListeners.isEmpty() || this.mClientTaskListeners.peekLast() == null) {
            return;
        }
        Slog.d(TAG, "onTransitionFinish, isRecent:" + z);
        try {
            Bundle bundle = new Bundle();
            bundle.putBoolean(TRANSITION_FINISH_IS_RECENT, z);
            bundle.putInt(TRANSITION_FINISH_TRANSITION_ID, i);
            bundle.putBoolean(TRANSITION_FINISH_IS_ABORTED, z2);
            this.mClientTaskListeners.peekLast().onTransitionFinished(bundle);
        } catch (RemoteException e) {
            Slog.e(TAG, "remote onTransitionFinish e:" + e);
        }
    }

    public void onTransitionReady(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2) {
    }

    public SurfaceControl peekTaskLeash(int i) {
        TaskAppearedInfo taskAppearedInfo = this.mTasks.get(i);
        if (taskAppearedInfo == null) {
            return null;
        }
        return taskAppearedInfo.getLeash();
    }

    public List<TaskAppearedInfo> registerOrganizer() {
        List<TaskAppearedInfo> listRegisterOrganizer;
        synchronized (this.mLock) {
            try {
                if (ProtoLogImpl_938057023.Cache.WM_SHELL_TASK_ORG_enabled[0]) {
                    ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TASK_ORG, 471160942078541602L, 0L, null);
                }
                listRegisterOrganizer = super.registerOrganizer();
                for (int i = 0; i < listRegisterOrganizer.size(); i++) {
                    TaskAppearedInfo taskAppearedInfo = listRegisterOrganizer.get(i);
                    if (ProtoLogImpl_938057023.Cache.WM_SHELL_TASK_ORG_NOISY_enabled[0]) {
                        ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TASK_ORG_NOISY, 8605986456892157962L, 1L, Long.valueOf(taskAppearedInfo.getTaskInfo().taskId), String.valueOf(taskAppearedInfo.getTaskInfo().baseIntent));
                    }
                    onTaskAppeared(taskAppearedInfo);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return listRegisterOrganizer;
    }

    public void registerOverviewOverlayLeashInvalidationCallback(int i, IOverviewOverlayLeashInvalidationCallback iOverviewOverlayLeashInvalidationCallback) {
        if (!isOverviewOverlayEnabled(i)) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_TASK_ORG_enabled[0]) {
                ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TASK_ORG, -4034559349824276319L, 1L, Long.valueOf(i));
            }
        } else {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_TASK_ORG_enabled[0]) {
                ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TASK_ORG, -77842898862523768L, 1L, Long.valueOf(i), String.valueOf(iOverviewOverlayLeashInvalidationCallback));
            }
            this.mLeashInvalidationCallbacks.put(i, iOverviewOverlayLeashInvalidationCallback);
        }
    }

    public void registerRemoteTaskListener(IOplusTaskListener iOplusTaskListener) {
        synchronized (this.mLock) {
            try {
                if (iOplusTaskListener == null) {
                    return;
                }
                this.mClientTaskListeners.add(iOplusTaskListener);
                for (int size = this.mTasks.size() - 1; size >= 0; size--) {
                    TaskAppearedInfo taskAppearedInfoValueAt = this.mTasks.valueAt(size);
                    if (taskAppearedInfoValueAt == null) {
                        Slog.d(TAG, "registerRemoteTaskListener, data is null");
                    } else {
                        int windowingMode = taskAppearedInfoValueAt.getTaskInfo().getWindowingMode();
                        Slog.d(TAG, "registerRemoteTaskListener, listener:" + iOplusTaskListener + ", winMode:" + windowingMode);
                        if (windowingMode == 1 || windowingMode == 120) {
                            try {
                                iOplusTaskListener.onTaskAppeared(taskAppearedInfoValueAt.getTaskInfo(), taskAppearedInfoValueAt.getLeash());
                            } catch (RemoteException e) {
                                Slog.e(TAG, "remote onTaskAppeared e:" + e);
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void removeFocusListener(FocusListener focusListener) {
        synchronized (this.mLock) {
            this.mFocusListeners.remove(focusListener);
        }
    }

    public void removeKeyguardOccludingTaskListener(@NonNull KeyguardOccludingTaskListener keyguardOccludingTaskListener) {
        Objects.requireNonNull(keyguardOccludingTaskListener, "listener cannot be null");
        synchronized (this.mLock) {
            this.mKeyguardOccludingTaskListeners.remove(keyguardOccludingTaskListener);
        }
    }

    public void removeListener(TaskListener taskListener) {
        synchronized (this.mLock) {
            try {
                if (ProtoLogImpl_938057023.Cache.WM_SHELL_TASK_ORG_enabled[0]) {
                    ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TASK_ORG, -2293990469534138854L, 0L, String.valueOf(taskListener));
                }
                for (int size = this.mLaunchCookieToListener.size() - 1; size >= 0; size--) {
                    if (this.mLaunchCookieToListener.valueAt(size) == taskListener) {
                        this.mLaunchCookieToListener.removeAt(size);
                    }
                }
                for (int size2 = this.mPendingTaskToListener.size() - 1; size2 >= 0; size2--) {
                    if (this.mPendingTaskToListener.valueAt(size2) == taskListener) {
                        this.mPendingTaskToListener.removeAt(size2);
                    }
                }
                if (this.mTaskListeners.indexOfValue(taskListener) == -1) {
                    Log.w(TAG, "No registered listener found");
                    return;
                }
                ArrayList arrayList = new ArrayList();
                for (int size3 = this.mTasks.size() - 1; size3 >= 0; size3--) {
                    TaskAppearedInfo taskAppearedInfoValueAt = this.mTasks.valueAt(size3);
                    if (getTaskListener(taskAppearedInfoValueAt.getTaskInfo()) == taskListener) {
                        arrayList.add(taskAppearedInfoValueAt);
                    }
                }
                for (int size4 = this.mTaskListeners.size() - 1; size4 >= 0; size4--) {
                    if (this.mTaskListeners.valueAt(size4) == taskListener) {
                        this.mTaskListeners.removeAt(size4);
                    }
                }
                for (int size5 = arrayList.size() - 1; size5 >= 0; size5--) {
                    TaskAppearedInfo taskAppearedInfo = (TaskAppearedInfo) arrayList.get(size5);
                    updateTaskListenerIfNeeded(taskAppearedInfo.getTaskInfo(), taskAppearedInfo.getLeash(), null, getTaskListener(taskAppearedInfo.getTaskInfo()));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void removeLocusIdListener(LocusIdListener locusIdListener) {
        synchronized (this.mLock) {
            this.mLocusIdListeners.remove(locusIdListener);
        }
    }

    public void removePackageUpdateListener(PackageUpdateListener packageUpdateListener) {
        synchronized (this.mLock) {
            this.mPackageUpdateListeners.remove(packageUpdateListener);
        }
    }

    public void removeStartingWindow(StartingWindowRemovalInfo startingWindowRemovalInfo) {
        StartingWindowController startingWindowController = this.mStartingWindow;
        if (startingWindowController != null) {
            startingWindowController.removeStartingWindow(startingWindowRemovalInfo);
        }
        this.mExt.onStartingWindowRemoving(startingWindowRemovalInfo);
    }

    public void removeTaskAppearedListener(TaskAppearedListener taskAppearedListener) {
        synchronized (this.mLock) {
            this.mTaskAppearedListeners.remove(taskAppearedListener);
        }
    }

    public void removeTaskInfoChangedListener(TaskInfoChangedListener taskInfoChangedListener) {
        synchronized (this.mLock) {
            this.mTaskInfoChangedListeners.remove(taskInfoChangedListener);
        }
    }

    public void removeTaskVanishedListener(TaskVanishedListener taskVanishedListener) {
        synchronized (this.mLock) {
            this.mTaskVanishedListeners.remove(taskVanishedListener);
        }
    }

    public void reparentChildSurfaceToTask(int i, SurfaceControl surfaceControl, SurfaceControl.Transaction transaction) {
        TaskListener taskListener;
        synchronized (this.mLock) {
            try {
                taskListener = this.mTasks.contains(i) ? getTaskListener(this.mTasks.get(i).getTaskInfo()) : null;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (taskListener != null) {
            taskListener.reparentChildSurfaceToTask(i, surfaceControl, transaction);
        } else if (ProtoLogImpl_938057023.Cache.WM_SHELL_TASK_ORG_enabled[3]) {
            ProtoLogImpl_938057023.w(ShellProtoLogGroup.WM_SHELL_TASK_ORG, -2252708287258544819L, 1L, Long.valueOf(i));
        }
    }

    public void requestStartTransition(IBinder iBinder, TransitionRequestInfo transitionRequestInfo) {
    }

    public void setContainerHierarchyCreateRootTaskListener(@NonNull ContainerHierarchyRootTaskListener containerHierarchyRootTaskListener) {
        this.mRootTaskListener = containerHierarchyRootTaskListener;
    }

    public void setFlexibleController(FlexibleController flexibleController) {
        this.mFlexibleController = flexibleController;
    }

    public void setPendingLaunchCookieListener(IBinder iBinder, TaskListener taskListener) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_TASK_ORG_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TASK_ORG, 3306738549577038966L, 0L, String.valueOf(iBinder), String.valueOf(taskListener));
        }
        synchronized (this.mLock) {
            this.mLaunchCookieToListener.put(iBinder, taskListener);
        }
    }

    public void setStageCoordinator(StageCoordinatorExt stageCoordinatorExt) {
        this.mStageCoordinatorExt = stageCoordinatorExt;
        this.mExt.addStartingWindowStateChangeListener(stageCoordinatorExt);
    }

    public void setTaskSurfaceVisibility(int i, boolean z) {
        synchronized (this.mLock) {
            try {
                TaskAppearedInfo taskAppearedInfo = this.mTasks.get(i);
                if (taskAppearedInfo != null) {
                    SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
                    transaction.setVisibility(taskAppearedInfo.getLeash(), z);
                    transaction.apply();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void unregisterOrganizer() {
        super.unregisterOrganizer();
        StartingWindowController startingWindowController = this.mStartingWindow;
        if (startingWindowController != null) {
            startingWindowController.clearAllWindows();
        }
    }

    public void unregisterOverviewOverlayLeashInvalidationCallback(int i, IOverviewOverlayLeashInvalidationCallback iOverviewOverlayLeashInvalidationCallback) {
        if (!isOverviewOverlayEnabled(i)) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_TASK_ORG_enabled[0]) {
                ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TASK_ORG, 2985175874574037867L, 1L, Long.valueOf(i));
                return;
            }
            return;
        }
        IOverviewOverlayLeashInvalidationCallback iOverviewOverlayLeashInvalidationCallback2 = this.mLeashInvalidationCallbacks.get(i);
        if (iOverviewOverlayLeashInvalidationCallback2 != null && iOverviewOverlayLeashInvalidationCallback != null && iOverviewOverlayLeashInvalidationCallback2.asBinder() == iOverviewOverlayLeashInvalidationCallback.asBinder()) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_TASK_ORG_enabled[0]) {
                ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TASK_ORG, 7275331395966482795L, 1L, Long.valueOf(i), String.valueOf(iOverviewOverlayLeashInvalidationCallback));
            }
            this.mLeashInvalidationCallbacks.remove(i);
            return;
        }
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_TASK_ORG_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TASK_ORG, -3477322613544372185L, 1L, Long.valueOf(i), String.valueOf(iOverviewOverlayLeashInvalidationCallback), String.valueOf(iOverviewOverlayLeashInvalidationCallback2));
        }
    }

    public void unregisterRemoteTaskListener(IOplusTaskListener iOplusTaskListener) {
        synchronized (this.mLock) {
            try {
                Slog.d(TAG, "unregisterRemoteTaskListener, listener:" + iOplusTaskListener);
                if (iOplusTaskListener != null) {
                    this.mClientTaskListeners.remove(iOplusTaskListener);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public SurfaceControl getZoomTaskSurface() {
        return this.mZoomTaskSurface;
    }

    public ArrayList<ActivityManager.RunningTaskInfo> getRunningTasks() {
        ArrayList<ActivityManager.RunningTaskInfo> arrayList = new ArrayList<>();
        for (int i = 0; i < this.mTasks.size(); i++) {
            arrayList.add(this.mTasks.valueAt(i).getTaskInfo());
        }
        return arrayList;
    }

    public void applyTransactionWithLog(WindowContainerTransaction windowContainerTransaction, String str) {
        applyTransactionWithLog(windowContainerTransaction, str, 0);
    }

    @Nullable
    public TaskAppearedInfo createTask(@NonNull TaskCreationParams taskCreationParams) {
        String name;
        TaskAppearedInfo taskAppearedInfoCreateTask = super.createTask(taskCreationParams);
        if (taskAppearedInfoCreateTask != null && this.mRootTaskListener != null) {
            if (taskCreationParams.getName() != null) {
                name = taskCreationParams.getName();
            } else {
                name = "unknown_root_task";
            }
            this.mRootTaskListener.onRootTaskCreated(taskAppearedInfoCreateTask, name);
        }
        return taskAppearedInfoCreateTask;
    }

    public ShellTaskOrganizer(ShellInit shellInit, ShellCommandHandler shellCommandHandler, @Nullable RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, @Nullable CompatUIHandler compatUIHandler, Optional<UnfoldAnimationController> optional, Optional<RecentTasksController> optional2, ShellExecutor shellExecutor) {
        this(shellInit, shellCommandHandler, rootTaskDisplayAreaOrganizer, null, compatUIHandler, optional, optional2, shellExecutor);
    }

    public ShellTaskOrganizer(ShellExecutor shellExecutor) {
        this(null, null, null, null, Optional.empty(), Optional.empty(), shellExecutor);
    }

    private TaskListener getTaskListener(ActivityManager.RunningTaskInfo runningTaskInfo) {
        return getTaskListener(runningTaskInfo, false);
    }

    public void onTaskAppeared(ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl) {
        if (surfaceControl != null) {
            surfaceControl.setUnreleasedWarningCallSite("ShellTaskOrganizer.onTaskAppeared");
        }
        synchronized (this.mLock) {
            onTaskAppeared(new TaskAppearedInfo(runningTaskInfo, surfaceControl));
        }
    }
}
