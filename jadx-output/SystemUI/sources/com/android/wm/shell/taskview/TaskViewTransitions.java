package com.android.wm.shell.taskview;

import android.annotation.NonNull;
import android.annotation.Nullable;
import android.app.ActivityManager;
import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ShortcutInfo;
import android.graphics.Rect;
import android.os.Binder;
import android.os.IBinder;
import android.util.Slog;
import android.view.SurfaceControl;
import android.view.WindowInsets;
import android.window.TransitionInfo;
import android.window.TransitionRequestInfo;
import android.window.WindowContainerToken;
import android.window.WindowContainerTransaction;
import com.android.internal.protolog.ProtoLogImpl_938057023;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.bubbles.BubbleHelper;
import com.android.wm.shell.bubbles.util.BubbleUtils;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.TransitionUtil;
import com.android.wm.shell.shared.bubbles.BubbleFlagHelper;
import com.android.wm.shell.shared.bubbles.logging.BubbleLog;
import com.android.wm.shell.taskview.TaskViewRepository;
import com.android.wm.shell.transition.TransitionDispatchState;
import com.android.wm.shell.transition.Transitions;
import com.oplus.transition.WCTExtInfoReflectionHelper;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class TaskViewTransitions implements Transitions.TransitionHandler, TaskViewController {
    static final String TAG = "TaskViewTransitions";
    private final Optional<BubbleHelper> mBubbleHelper;

    @Nullable
    private WindowContainerTransaction mFoldFinishWct;
    private PendingRedirectTransition mPendingRedirectTransition;
    private final Executor mShellExecutor;
    private final ShellTaskOrganizer mTaskOrganizer;
    private final TaskViewRepository mTaskViewRepo;
    private final Optional<TaskViewRootTask> mTaskViewRootTask;
    private final Transitions mTransitions;
    private final ArrayList<PendingTransition> mPending = new ArrayList<>();
    private final boolean[] mRegistered = {false};
    private PendingTransition mNeedRestartPending = null;
    private final SurfaceControl.Transaction mTransaction = new SurfaceControl.Transaction();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public interface ExternalTransition {
        IBinder start();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    class PendingRedirectTransition {
        static final long TIMEOUT_MS = 500;
        private final Runnable mDispatchTransition;
        private WindowContainerTransaction mWct;

        public PendingRedirectTransition(@NonNull Runnable runnable, @Nullable WindowContainerTransaction windowContainerTransaction) {
            this.mDispatchTransition = runnable;
            this.mWct = windowContainerTransaction;
        }

        public void dispatchTransition() {
            this.mDispatchTransition.run();
        }

        @NonNull
        public WindowContainerTransaction takePendingWct() {
            WindowContainerTransaction windowContainerTransaction = this.mWct;
            this.mWct = null;
            return windowContainerTransaction != null ? windowContainerTransaction : new WindowContainerTransaction();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    class PendingTransition {
        IBinder mClaimed;
        ExternalTransition mExternalTransition;
        final IBinder mLaunchCookie;

        @NonNull
        final TaskViewTaskController mTaskView;
        final int mType;
        final WindowContainerTransaction mWct;

        public PendingTransition(int i, @Nullable WindowContainerTransaction windowContainerTransaction, @NonNull TaskViewTaskController taskViewTaskController, @Nullable IBinder iBinder) {
            this.mType = i;
            this.mWct = windowContainerTransaction;
            this.mTaskView = taskViewTaskController;
            this.mLaunchCookie = iBinder;
        }

        public void dump(PrintWriter printWriter, String str) {
            printWriter.print(str);
            printWriter.println("Pending transition:");
            printWriter.print(str);
            printWriter.println("  task view: " + this.mTaskView);
            printWriter.print(str);
            printWriter.println("  transition type: " + this.mType);
            printWriter.print(str);
            printWriter.println("  external transition: " + this.mExternalTransition);
            printWriter.print(str);
            printWriter.println("  claim token: " + this.mClaimed);
        }
    }

    public TaskViewTransitions(Transitions transitions, TaskViewRepository taskViewRepository, ShellTaskOrganizer shellTaskOrganizer, Optional<BubbleHelper> optional, Optional<TaskViewRootTask> optional2) {
        this.mTransitions = transitions;
        this.mTaskOrganizer = shellTaskOrganizer;
        this.mShellExecutor = shellTaskOrganizer.getExecutor();
        this.mTaskViewRepo = taskViewRepository;
        this.mBubbleHelper = optional;
        this.mTaskViewRootTask = optional2;
    }

    private void executePendingRedirectTransition() {
        PendingRedirectTransition pendingRedirectTransition = this.mPendingRedirectTransition;
        if (pendingRedirectTransition != null) {
            pendingRedirectTransition.dispatchTransition();
            this.mPendingRedirectTransition = null;
        }
    }

    private TaskViewTaskController findTaskView(ActivityManager.RunningTaskInfo runningTaskInfo) {
        TaskViewRepository.TaskViewState taskViewStateByToken = this.mTaskViewRepo.byToken(runningTaskInfo.token);
        if (taskViewStateByToken != null) {
            return taskViewStateByToken.getTaskView();
        }
        return null;
    }

    @Nullable
    private ActivityManager.RunningTaskInfo getRootTaskInfo() {
        return (ActivityManager.RunningTaskInfo) this.mTaskViewRootTask.map(new TaskViewTransitions$$ExternalSyntheticLambda0()).orElse(null);
    }

    private boolean isTaskToTaskView(TransitionInfo.Change change, PendingTransition pendingTransition) {
        return BubbleFlagHelper.enableCreateAnyBubble() && change.getMode() == 3 && pendingTransition.mTaskView.getPendingInfo() != null && pendingTransition.mTaskView.getPendingInfo().taskId == change.getTaskInfo().taskId;
    }

    private boolean isValidTaskView(TransitionInfo transitionInfo, TransitionInfo.Change change, PendingTransition pendingTransition) {
        ActivityManager.RunningTaskInfo taskInfo = change.getTaskInfo();
        if (taskInfo == null) {
            return false;
        }
        if (change.getMode() == 1) {
            return pendingTransition != null && taskInfo.containsLaunchCookie(pendingTransition.mLaunchCookie);
        }
        if (isTaskViewTask(taskInfo) && (!BubbleFlagHelper.enableRootTaskForBubble() || !taskInfo.hasParentTask() || (this.mBubbleHelper.isPresent() && this.mBubbleHelper.get().isAppBubbleTask(taskInfo)))) {
            return true;
        }
        if (change.getMode() == 2) {
            if ((transitionInfo.getFlags() & 47360) == 0) {
                return true;
            }
            BubbleLog.d("TaskViewTransitions.isValidTaskView(): transition has keyguard flag, not handle");
            return false;
        }
        if (change.getMode() != 3 || pendingTransition == null) {
            return false;
        }
        return isTaskToTaskView(change, pendingTransition);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ IBinder lambda$enqueueRunningExternal$0(IBinder iBinder) {
        return iBinder;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$moveTaskViewToFullscreen$5(WindowContainerTransaction windowContainerTransaction, TaskViewTaskController taskViewTaskController) {
        this.mPending.add(new PendingTransition(6, windowContainerTransaction, taskViewTaskController, null));
        startNextTransition();
        taskViewTaskController.notifyTaskRemovalStarted(taskViewTaskController.getTaskInfo());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$prepareActivityOptions$1(Binder binder, TaskViewTaskController taskViewTaskController) {
        this.mTaskOrganizer.setPendingLaunchCookieListener(binder, taskViewTaskController);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$removeTaskView$4(WindowContainerTransaction windowContainerTransaction, TaskViewTaskController taskViewTaskController) {
        this.mPending.add(new PendingTransition(2, windowContainerTransaction, taskViewTaskController, null));
        startNextTransition();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startActivity$3(PendingIntent pendingIntent, Intent intent, ActivityOptions activityOptions, TaskViewTaskController taskViewTaskController) {
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        windowContainerTransaction.sendPendingIntent(pendingIntent, intent, activityOptions.toBundle());
        startTaskView(windowContainerTransaction, taskViewTaskController, activityOptions.getLaunchCookie());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startAnimation$7(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        this.mTransitions.dispatchTransition(iBinder, transitionInfo, transaction, transaction2, transitionFinishCallback, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startAnimation$8() {
        if (this.mPendingRedirectTransition != null) {
            Slog.w(TAG, "Timed out to wait for transition of setTaskBounds");
            executePendingRedirectTransition();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startAnimationLegacy$10() {
        if (this.mPendingRedirectTransition != null) {
            Slog.w(TAG, "Timed out to wait for transition of setTaskBounds");
            executePendingRedirectTransition();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startAnimationLegacy$9(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        this.mTransitions.dispatchTransition(iBinder, transitionInfo, transaction, transaction2, transitionFinishCallback, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startShortcutActivity$2(Context context, ShortcutInfo shortcutInfo, ActivityOptions activityOptions, TaskViewTaskController taskViewTaskController) {
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        windowContainerTransaction.startShortcut(context.getPackageName(), shortcutInfo, activityOptions.toBundle());
        startTaskView(windowContainerTransaction, taskViewTaskController, activityOptions.getLaunchCookie());
    }

    private void prepareActivityOptions(ActivityOptions activityOptions, Rect rect, @NonNull TaskViewTaskController taskViewTaskController) {
        Binder binder = new Binder();
        Executor executor = this.mShellExecutor;
        TaskViewTransitions$$ExternalSyntheticLambda7 taskViewTransitions$$ExternalSyntheticLambda7 = new TaskViewTransitions$$ExternalSyntheticLambda7(1);
        taskViewTransitions$$ExternalSyntheticLambda7.f$0 = this;
        taskViewTransitions$$ExternalSyntheticLambda7.f$2 = binder;
        taskViewTransitions$$ExternalSyntheticLambda7.f$1 = taskViewTaskController;
        VarHandle.storeStoreFence();
        executor.execute(taskViewTransitions$$ExternalSyntheticLambda7);
        activityOptions.setLaunchBounds(rect);
        activityOptions.setLaunchCookie(binder);
        activityOptions.setLaunchWindowingMode(6);
        activityOptions.setRemoveWithTaskOrganizer(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: setTaskBoundsInTransition, reason: merged with bridge method [inline-methods] */
    public void lambda$setTaskBounds$6(TaskViewTaskController taskViewTaskController, Rect rect) {
        TaskViewRepository.TaskViewState taskViewStateByTaskView = this.mTaskViewRepo.byTaskView(taskViewTaskController);
        if (taskViewStateByTaskView == null || Objects.equals(rect, taskViewStateByTaskView.mBounds)) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BUBBLES, 7610127392812184292L, 0L, null);
                return;
            }
            return;
        }
        taskViewStateByTaskView.mBounds.set(rect);
        if (!taskViewStateByTaskView.mVisible) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BUBBLES, 3771246484668232620L, 0L, null);
            }
        } else {
            if (hasPending()) {
                if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_enabled[1]) {
                    ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BUBBLES, 4345530609308416585L, 0L, null);
                    return;
                }
                return;
            }
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, 6169439557173130620L, 1L, Long.valueOf(taskViewTaskController.hashCode()), String.valueOf(rect));
            }
            PendingRedirectTransition pendingRedirectTransition = this.mPendingRedirectTransition;
            WindowContainerTransaction windowContainerTransactionTakePendingWct = pendingRedirectTransition != null ? pendingRedirectTransition.takePendingWct() : new WindowContainerTransaction();
            updateTaskViewTaskBounds(windowContainerTransactionTakePendingWct, taskViewTaskController.getTaskInfo(), rect);
            WCTExtInfoReflectionHelper.setTaskViewBoundsChangeTransition(windowContainerTransactionTakePendingWct, true);
            this.mPending.add(new PendingTransition(6, windowContainerTransactionTakePendingWct, taskViewTaskController, null));
            startNextTransition();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x00f0, code lost:
    
        if (r10 != null) goto L54;
     */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01ab  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean startAnimationLegacy(@android.annotation.NonNull android.os.IBinder r21, @android.annotation.NonNull android.window.TransitionInfo r22, @android.annotation.NonNull android.view.SurfaceControl.Transaction r23, @android.annotation.NonNull android.view.SurfaceControl.Transaction r24, @android.annotation.NonNull com.android.wm.shell.transition.Transitions.TransitionFinishCallback r25) {
        /*
            Method dump skipped, instructions count: 714
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.taskview.TaskViewTransitions.startAnimationLegacy(android.os.IBinder, android.window.TransitionInfo, android.view.SurfaceControl$Transaction, android.view.SurfaceControl$Transaction, com.android.wm.shell.transition.Transitions$TransitionFinishCallback):boolean");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startNextTransition() {
        if (this.mPending.isEmpty()) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, 8737288367760356642L, 0L, null);
                return;
            }
            return;
        }
        PendingTransition pendingTransition = this.mPending.get(0);
        if (pendingTransition.mClaimed != null) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, -4097179629432194136L, 1L, Long.valueOf(pendingTransition.mTaskView.hashCode()), String.valueOf(Transitions.transitTypeToString(pendingTransition.mType)), String.valueOf(pendingTransition.mClaimed));
                return;
            }
            return;
        }
        ExternalTransition externalTransition = pendingTransition.mExternalTransition;
        if (externalTransition != null) {
            IBinder iBinderStart = externalTransition.start();
            pendingTransition.mClaimed = iBinderStart;
            if (iBinderStart == null) {
                if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled[3]) {
                    ProtoLogImpl_938057023.w(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, -2698331033528225147L, 1L, Long.valueOf(pendingTransition.mTaskView.hashCode()));
                }
                this.mPending.remove(pendingTransition);
                startNextTransition();
                return;
            }
        } else {
            pendingTransition.mClaimed = this.mTransitions.startTransition(pendingTransition.mType, pendingTransition.mWct, this);
        }
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, -6702499332597860929L, 1L, Long.valueOf(pendingTransition.mTaskView.hashCode()), String.valueOf(Transitions.transitTypeToString(pendingTransition.mType)), String.valueOf(pendingTransition.mClaimed));
        }
    }

    private void updateBounds(TaskViewTaskController taskViewTaskController, Rect rect, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl, WindowContainerTransaction windowContainerTransaction) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, 7787091565244398414L, 1L, Long.valueOf(taskViewTaskController.hashCode()), String.valueOf(rect));
        }
        SurfaceControl surfaceControl2 = taskViewTaskController.getSurfaceControl();
        transaction.reparent(surfaceControl, surfaceControl2).show(surfaceControl);
        if (transaction2 != null) {
            transaction2.reparent(surfaceControl, surfaceControl2).setPosition(surfaceControl, 0.0f, 0.0f);
            if (!BubbleFlagHelper.enableRootTaskForBubble() || !runningTaskInfo.hasParentTask()) {
                transaction2.setWindowCrop(surfaceControl, rect.width(), rect.height());
            }
        }
        updateBoundsState(taskViewTaskController, rect);
        updateVisibilityState(taskViewTaskController, true);
        updateTaskViewTaskBounds(windowContainerTransaction, runningTaskInfo, rect);
        taskViewTaskController.applyCaptionInsetsIfNeeded();
    }

    private void updateSurface(@NonNull SurfaceControl surfaceControl, @NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceControl.Transaction transaction2, @NonNull TaskViewTaskController taskViewTaskController, int i, int i2) {
        transaction.reparent(surfaceControl, taskViewTaskController.getSurfaceControl()).setPosition(surfaceControl, 0.0f, 0.0f).setWindowCrop(surfaceControl, i, i2).show(surfaceControl);
        transaction2.reparent(surfaceControl, taskViewTaskController.getSurfaceControl()).setPosition(surfaceControl, 0.0f, 0.0f).setWindowCrop(surfaceControl, i, i2);
    }

    public boolean applyBoundsMergedIntoFold(@Nullable IBinder iBinder, @NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceControl.Transaction transaction2, @Nullable TaskViewTaskController taskViewTaskController) {
        if (taskViewTaskController != null && taskViewTaskController.getTaskInfo() != null) {
            SurfaceControl taskLeash = taskViewTaskController.getTaskLeash();
            TaskViewRepository.TaskViewState taskViewStateByTaskView = this.mTaskViewRepo.byTaskView(taskViewTaskController);
            Rect rect = taskViewStateByTaskView != null ? new Rect(taskViewStateByTaskView.mBounds) : null;
            if (taskLeash != null && rect != null && !rect.isEmpty() && (taskViewStateByTaskView == null || taskViewStateByTaskView.mVisible)) {
                updateSurface(taskLeash, transaction, transaction2, taskViewTaskController, rect.width(), rect.height());
                if (this.mFoldFinishWct == null) {
                    this.mFoldFinishWct = new WindowContainerTransaction();
                }
                updateTaskViewTaskBounds(this.mFoldFinishWct, taskViewTaskController.getTaskInfo(), rect);
                BubbleLog.d("TaskViewTransitions.applyBoundsMergedIntoFold() expandedTaskView=%d bounds=%s", Integer.valueOf(taskViewTaskController.hashCode()), rect);
                return true;
            }
        }
        return false;
    }

    public void dump(PrintWriter printWriter) {
        StringBuilder sbM = OplusLockIconView$$ExternalSyntheticOutline0.m("TaskViewTransitions state:", "  Pending transitions count: ", printWriter);
        sbM.append(this.mPending.size());
        printWriter.println(sbM.toString());
        ArrayList<PendingTransition> arrayList = this.mPending;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            PendingTransition pendingTransition = arrayList.get(i);
            i++;
            pendingTransition.dump(printWriter, "    ");
        }
        this.mTaskViewRepo.dump(printWriter, "  ");
    }

    public void enqueueExternal(@NonNull TaskViewTaskController taskViewTaskController, ExternalTransition externalTransition) {
        BubbleLog.d("TaskViewTransitions.enqueueExternal() transition=%s taskView=%d pending=%d", externalTransition, Integer.valueOf(taskViewTaskController.hashCode()), Integer.valueOf(this.mPending.size()));
        PendingTransition pendingTransition = new PendingTransition(0, null, taskViewTaskController, null);
        pendingTransition.mExternalTransition = externalTransition;
        this.mPending.add(pendingTransition);
        startNextTransition();
    }

    public void enqueueRunningExternal(@NonNull TaskViewTaskController taskViewTaskController, IBinder iBinder) {
        BubbleLog.d("TaskViewTransitions.enqueueRunningExternal() transition=%s taskView=%d pending=%d", iBinder, Integer.valueOf(taskViewTaskController.hashCode()), Integer.valueOf(this.mPending.size()));
        PendingTransition pendingTransition = new PendingTransition(0, null, taskViewTaskController, null);
        TaskViewTransitions$$ExternalSyntheticLambda11 taskViewTransitions$$ExternalSyntheticLambda11 = new TaskViewTransitions$$ExternalSyntheticLambda11();
        taskViewTransitions$$ExternalSyntheticLambda11.f$0 = iBinder;
        VarHandle.storeStoreFence();
        pendingTransition.mExternalTransition = taskViewTransitions$$ExternalSyntheticLambda11;
        pendingTransition.mClaimed = iBinder;
        this.mPending.add(pendingTransition);
    }

    public PendingTransition findPending(TaskViewTaskController taskViewTaskController, int i) {
        for (int size = this.mPending.size() - 1; size >= 0; size--) {
            if (this.mPending.get(size).mTaskView == taskViewTaskController && this.mPending.get(size).mExternalTransition == null && this.mPending.get(size).mType == i) {
                return this.mPending.get(size);
            }
        }
        return null;
    }

    public PendingTransition findPendingOpeningTransition(TaskViewTaskController taskViewTaskController) {
        for (int size = this.mPending.size() - 1; size >= 0; size--) {
            if (this.mPending.get(size).mTaskView == taskViewTaskController && this.mPending.get(size).mExternalTransition == null && TransitionUtil.isOpeningType(this.mPending.get(size).mType)) {
                return this.mPending.get(size);
            }
        }
        return null;
    }

    public TaskViewRepository getRepository() {
        return this.mTaskViewRepo;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public WindowContainerTransaction handleRequest(@NonNull IBinder iBinder, @Nullable TransitionRequestInfo transitionRequestInfo) {
        TaskViewTaskController taskViewTaskControllerFindTaskView;
        ActivityManager.RunningTaskInfo triggerTask = transitionRequestInfo.getTriggerTask();
        if (triggerTask == null || (taskViewTaskControllerFindTaskView = findTaskView(triggerTask)) == null) {
            return null;
        }
        if (!TransitionUtil.isClosingType(transitionRequestInfo.getType())) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, -5939057091593423711L, 5L, Long.valueOf(taskViewTaskControllerFindTaskView.hashCode()), Long.valueOf(iBinder.hashCode()));
            }
            return null;
        }
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, 462858916174118113L, 5L, Long.valueOf(taskViewTaskControllerFindTaskView.hashCode()), Long.valueOf(iBinder.hashCode()));
        }
        PendingTransition pendingTransition = new PendingTransition(transitionRequestInfo.getType(), null, taskViewTaskControllerFindTaskView, null);
        pendingTransition.mClaimed = iBinder;
        this.mPending.add(pendingTransition);
        return new WindowContainerTransaction();
    }

    public boolean hasPending() {
        return !this.mPending.isEmpty();
    }

    public boolean isTaskViewTask(ActivityManager.RunningTaskInfo runningTaskInfo) {
        return findTaskView(runningTaskInfo) != null;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public void mergeAnimation(@NonNull IBinder iBinder, @NonNull TransitionInfo transitionInfo, @NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceControl.Transaction transaction2, @NonNull IBinder iBinder2, @NonNull Transitions.TransitionFinishCallback transitionFinishCallback) {
        TaskViewTaskController taskViewTaskControllerFindTaskView;
        PendingTransition pendingTransitionFindPending = findPending(iBinder);
        if (pendingTransitionFindPending != null) {
            this.mPending.remove(pendingTransitionFindPending);
        }
        executePendingRedirectTransition();
        boolean z = false;
        for (int i = 0; i < transitionInfo.getChanges().size(); i++) {
            TransitionInfo.Change change = (TransitionInfo.Change) transitionInfo.getChanges().get(i);
            ActivityManager.RunningTaskInfo taskInfo = change.getTaskInfo();
            if (taskInfo != null && (taskViewTaskControllerFindTaskView = findTaskView(taskInfo)) != null) {
                SurfaceControl leash = change.getLeash();
                TaskViewRepository.TaskViewState taskViewStateByTaskView = this.mTaskViewRepo.byTaskView(taskViewTaskControllerFindTaskView);
                Rect endAbsBounds = taskViewStateByTaskView != null ? taskViewStateByTaskView.mBounds : change.getEndAbsBounds();
                updateSurface(leash, transaction, transaction2, taskViewTaskControllerFindTaskView, endAbsBounds.width(), endAbsBounds.height());
                z = true;
            }
        }
        BubbleLog.d("TaskViewTransitions.mergeAnimation() matchedPending=%b hasHandledTaskView=%b", Boolean.valueOf(pendingTransitionFindPending != null), Boolean.valueOf(z));
        if (z) {
            transaction.apply();
            transitionFinishCallback.onTransitionFinished(null);
        }
    }

    @Override // com.android.wm.shell.taskview.TaskViewController
    public void moveTaskViewToFullscreen(@NonNull TaskViewTaskController taskViewTaskController) {
        WindowContainerTransaction exitBubbleTransaction;
        WindowContainerToken taskToken = taskViewTaskController.getTaskToken();
        if (taskToken == null) {
            return;
        }
        int i = 1;
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, 802450122378590086L, 1L, Long.valueOf(taskViewTaskController.hashCode()));
        }
        if (this.mBubbleHelper.isPresent()) {
            exitBubbleTransaction = BubbleUtils.getExitBubbleTransaction(this.mBubbleHelper.get(), taskToken, taskViewTaskController.getCaptionInsetsOwner());
        } else {
            WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
            windowContainerTransaction.setWindowingMode(taskToken, 0);
            windowContainerTransaction.setInterceptBackPressedOnTaskRoot(taskToken, false);
            windowContainerTransaction.setTaskForceExcludedFromRecents(taskToken, false);
            windowContainerTransaction.setDisablePip(taskToken, false);
            windowContainerTransaction.setDisableLaunchAdjacent(taskToken, false);
            windowContainerTransaction.setAlwaysOnTop(taskToken, false);
            windowContainerTransaction.setBounds(taskToken, new Rect());
            if (taskViewTaskController.getCaptionInsetsOwner() != null) {
                windowContainerTransaction.removeInsetsSource(taskToken, taskViewTaskController.getCaptionInsetsOwner(), 0, WindowInsets.Type.captionBar());
            }
            exitBubbleTransaction = windowContainerTransaction;
        }
        Executor executor = this.mShellExecutor;
        TaskViewTransitions$$ExternalSyntheticLambda4 taskViewTransitions$$ExternalSyntheticLambda4 = new TaskViewTransitions$$ExternalSyntheticLambda4(i);
        taskViewTransitions$$ExternalSyntheticLambda4.f$0 = this;
        taskViewTransitions$$ExternalSyntheticLambda4.f$1 = exitBubbleTransaction;
        taskViewTransitions$$ExternalSyntheticLambda4.f$2 = taskViewTaskController;
        VarHandle.storeStoreFence();
        executor.execute(taskViewTransitions$$ExternalSyntheticLambda4);
    }

    public void onExternalDone(IBinder iBinder) {
        PendingTransition pendingTransitionFindPending = findPending(iBinder);
        if (pendingTransitionFindPending == null) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled[3]) {
                ProtoLogImpl_938057023.w(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, 1084607812428641646L, 0L, String.valueOf(iBinder));
                return;
            }
            return;
        }
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, 2492013566061525267L, 1L, Long.valueOf(pendingTransitionFindPending.mTaskView.hashCode()), String.valueOf(iBinder));
        }
        this.mPending.remove(pendingTransitionFindPending);
        startNextTransition();
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public void onTransitionConsumed(@NonNull IBinder iBinder, boolean z, @NonNull SurfaceControl.Transaction transaction) {
        PendingTransition pendingTransitionFindPending = findPending(iBinder);
        if (pendingTransitionFindPending == null) {
            return;
        }
        if (pendingTransitionFindPending.mType == 1) {
            this.mNeedRestartPending = pendingTransitionFindPending;
        }
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, 5554792260983272099L, 193L, Long.valueOf(pendingTransitionFindPending.mTaskView.hashCode()), String.valueOf(Transitions.transitTypeToString(pendingTransitionFindPending.mType)), String.valueOf(iBinder), Boolean.valueOf(z));
        }
        this.mPending.remove(pendingTransitionFindPending);
        startNextTransition();
    }

    public boolean prepareOpenAnimation(TaskViewTaskController taskViewTaskController, boolean z, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl, WindowContainerTransaction windowContainerTransaction) {
        WindowContainerTransaction windowContainerTransaction2;
        Rect rectPrepareOpen = taskViewTaskController.prepareOpen(runningTaskInfo, surfaceControl);
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, 5565864826739896736L, 13L, Long.valueOf(taskViewTaskController.hashCode()), Boolean.valueOf(z), String.valueOf(rectPrepareOpen));
        }
        boolean z2 = rectPrepareOpen != null;
        if (z2) {
            windowContainerTransaction2 = windowContainerTransaction;
            updateBounds(taskViewTaskController, rectPrepareOpen, transaction, transaction2, runningTaskInfo, surfaceControl, windowContainerTransaction2);
        } else {
            windowContainerTransaction2 = windowContainerTransaction;
            windowContainerTransaction2.setHidden(runningTaskInfo.token, true);
            updateVisibilityState(taskViewTaskController, false);
        }
        if (z && !runningTaskInfo.hasParentTask()) {
            windowContainerTransaction2.setInterceptBackPressedOnTaskRoot(runningTaskInfo.token, true);
        }
        ActivityManager.TaskDescription taskDescription = runningTaskInfo.taskDescription;
        if (taskDescription != null) {
            taskViewTaskController.setResizeBgColor(transaction, taskDescription.getBackgroundColor());
        }
        windowContainerTransaction2.setTaskTrimmableFromRecents(runningTaskInfo.token, false);
        taskViewTaskController.notifyAppeared(z);
        return z2;
    }

    @Override // com.android.wm.shell.taskview.TaskViewController
    public void registerTaskView(TaskViewTaskController taskViewTaskController) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, 7362694409935663789L, 1L, Long.valueOf(taskViewTaskController.hashCode()));
        }
        synchronized (this.mRegistered) {
            try {
                boolean[] zArr = this.mRegistered;
                if (!zArr[0]) {
                    zArr[0] = true;
                    this.mTransitions.addHandler(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.mTaskViewRepo.add(taskViewTaskController);
    }

    public void removePendingTransitions(TaskViewTaskController taskViewTaskController) {
        for (int size = this.mPending.size() - 1; size >= 0; size--) {
            if (this.mPending.get(size).mTaskView == taskViewTaskController && this.mPending.get(size).mExternalTransition == null) {
                this.mPending.remove(size);
            }
        }
    }

    public void removePendingWhenMerge(@NonNull IBinder iBinder) {
        PendingTransition pendingTransitionFindPending = findPending(iBinder);
        if (pendingTransitionFindPending == null) {
            return;
        }
        this.mPending.remove(pendingTransitionFindPending);
        Slog.d(TAG, "removePendingWhenMerge: " + pendingTransitionFindPending);
    }

    @Override // com.android.wm.shell.taskview.TaskViewController
    public void removeTaskView(@NonNull TaskViewTaskController taskViewTaskController, @Nullable WindowContainerToken windowContainerToken) {
        if (windowContainerToken == null) {
            windowContainerToken = taskViewTaskController.getTaskToken();
        }
        if (windowContainerToken == null) {
            Slog.d(TAG, "removeTaskView token null ");
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, 885750383800760194L, 1L, Long.valueOf(taskViewTaskController.hashCode()));
            }
            unregisterTaskView(taskViewTaskController);
            return;
        }
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, -723464216204134715L, 1L, Long.valueOf(taskViewTaskController.hashCode()));
        }
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        windowContainerTransaction.removeTask(windowContainerToken);
        updateVisibilityState(taskViewTaskController, false);
        Executor executor = this.mShellExecutor;
        TaskViewTransitions$$ExternalSyntheticLambda4 taskViewTransitions$$ExternalSyntheticLambda4 = new TaskViewTransitions$$ExternalSyntheticLambda4(0);
        taskViewTransitions$$ExternalSyntheticLambda4.f$0 = this;
        taskViewTransitions$$ExternalSyntheticLambda4.f$1 = windowContainerTransaction;
        taskViewTransitions$$ExternalSyntheticLambda4.f$2 = taskViewTaskController;
        VarHandle.storeStoreFence();
        executor.execute(taskViewTransitions$$ExternalSyntheticLambda4);
    }

    public void reorderTaskViewTask(TaskViewTaskController taskViewTaskController, boolean z) {
        if (this.mTaskViewRepo.byTaskView(taskViewTaskController) == null || taskViewTaskController.getTaskInfo() == null) {
            return;
        }
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, -1701988961369704839L, 13L, Long.valueOf(taskViewTaskController.hashCode()), Boolean.valueOf(z));
        }
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        windowContainerTransaction.reorder(taskViewTaskController.getTaskInfo().token, z);
        this.mPending.add(new PendingTransition(z ? 3 : 4, windowContainerTransaction, taskViewTaskController, null));
        startNextTransition();
    }

    @Override // com.android.wm.shell.taskview.TaskViewController
    public void setTaskBounds(TaskViewTaskController taskViewTaskController, Rect rect) {
        if (taskViewTaskController.getTaskToken() == null) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, -4496920626936857934L, 0L, null);
                return;
            }
            return;
        }
        Executor executor = this.mShellExecutor;
        TaskViewTransitions$$ExternalSyntheticLambda7 taskViewTransitions$$ExternalSyntheticLambda7 = new TaskViewTransitions$$ExternalSyntheticLambda7(0);
        taskViewTransitions$$ExternalSyntheticLambda7.f$0 = this;
        taskViewTransitions$$ExternalSyntheticLambda7.f$1 = taskViewTaskController;
        taskViewTransitions$$ExternalSyntheticLambda7.f$2 = rect;
        VarHandle.storeStoreFence();
        executor.execute(taskViewTransitions$$ExternalSyntheticLambda7);
    }

    public void setTaskViewVisible(TaskViewTaskController taskViewTaskController, boolean z, boolean z2, boolean z3, boolean z4, WindowContainerTransaction windowContainerTransaction) {
        TaskViewRepository.TaskViewState taskViewStateByTaskView = this.mTaskViewRepo.byTaskView(taskViewTaskController);
        if (taskViewStateByTaskView == null || taskViewStateByTaskView.mVisible == z || taskViewTaskController.getTaskInfo() == null) {
            return;
        }
        taskViewStateByTaskView.mVisible = z;
        if (windowContainerTransaction == null) {
            windowContainerTransaction = new WindowContainerTransaction();
            updateTaskViewTaskBounds(windowContainerTransaction, taskViewTaskController.getTaskInfo(), taskViewStateByTaskView.mBounds);
            if (!z2 || z3) {
                windowContainerTransaction.setHidden(taskViewTaskController.getTaskInfo().token, !z);
            } else {
                windowContainerTransaction.setHidden(taskViewTaskController.getTaskInfo().token, false);
                windowContainerTransaction.setAlwaysOnTop(taskViewTaskController.getTaskInfo().token, z);
            }
            if (z2) {
                windowContainerTransaction.reorder(taskViewTaskController.getTaskInfo().token, z);
            }
        }
        int i = 1;
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BUBBLES, -6663773441413008250L, 13L, Long.valueOf(taskViewTaskController.hashCode()), Boolean.valueOf(z));
        }
        this.mPending.add(new PendingTransition(z ? 3 : 4, windowContainerTransaction, taskViewTaskController, null));
        if (z4) {
            Executor executor = this.mShellExecutor;
            if (executor instanceof ShellExecutor) {
                TaskViewTransitions$$ExternalSyntheticLambda2 taskViewTransitions$$ExternalSyntheticLambda2 = new TaskViewTransitions$$ExternalSyntheticLambda2(i);
                taskViewTransitions$$ExternalSyntheticLambda2.f$0 = this;
                VarHandle.storeStoreFence();
                ((ShellExecutor) executor).executeDelayed(taskViewTransitions$$ExternalSyntheticLambda2, 0L);
                return;
            }
        }
        startNextTransition();
    }

    @Override // com.android.wm.shell.taskview.TaskViewController
    public void startActivity(@NonNull TaskViewTaskController taskViewTaskController, @NonNull PendingIntent pendingIntent, @Nullable Intent intent, @NonNull ActivityOptions activityOptions, @Nullable Rect rect) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, 1030203546025541488L, 1L, Long.valueOf(taskViewTaskController.hashCode()), String.valueOf(pendingIntent.getIntent()));
        }
        prepareActivityOptions(activityOptions, rect, taskViewTaskController);
        Executor executor = this.mShellExecutor;
        TaskViewTransitions$$ExternalSyntheticLambda8 taskViewTransitions$$ExternalSyntheticLambda8 = new TaskViewTransitions$$ExternalSyntheticLambda8(0);
        taskViewTransitions$$ExternalSyntheticLambda8.f$0 = this;
        taskViewTransitions$$ExternalSyntheticLambda8.f$1 = pendingIntent;
        taskViewTransitions$$ExternalSyntheticLambda8.f$2 = intent;
        taskViewTransitions$$ExternalSyntheticLambda8.f$3 = activityOptions;
        taskViewTransitions$$ExternalSyntheticLambda8.f$4 = taskViewTaskController;
        VarHandle.storeStoreFence();
        executor.execute(taskViewTransitions$$ExternalSyntheticLambda8);
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public boolean startAnimation(@NonNull IBinder iBinder, @Nullable TransitionInfo transitionInfo, @NonNull TransitionDispatchState transitionDispatchState, @NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceControl.Transaction transaction2, @NonNull Transitions.TransitionFinishCallback transitionFinishCallback) {
        boolean z;
        int i;
        ArrayList arrayList;
        ArrayList arrayList2;
        int i2;
        char c;
        WindowContainerTransaction windowContainerTransaction;
        TaskViewTransitions taskViewTransitions = this;
        boolean z2 = false;
        if (transitionInfo == null || transitionInfo.getChanges().isEmpty()) {
            PendingTransition pendingTransitionFindPending = findPending(iBinder);
            if (pendingTransitionFindPending == null) {
                return false;
            }
            BubbleLog.e("TaskViewTransitions.startAnimation(): found a transition with no changes that is managed by TaskViewTransitions. taskView=%d type=%s transition=%s", Integer.valueOf(pendingTransitionFindPending.mTaskView.hashCode()), Transitions.transitTypeToString(pendingTransitionFindPending.mType), iBinder);
            taskViewTransitions.mPending.remove(pendingTransitionFindPending);
            taskViewTransitions.startNextTransition();
            return false;
        }
        if (taskViewTransitions.mBubbleHelper.isPresent() && taskViewTransitions.mBubbleHelper.get().containsBubbleSwitch(transitionInfo)) {
            PendingTransition pendingTransitionFindPending2 = findPending(iBinder);
            if (pendingTransitionFindPending2 != null) {
                taskViewTransitions.mPending.remove(pendingTransitionFindPending2);
                taskViewTransitions.startNextTransition();
            }
            BubbleLog.d("TaskViewTransitions.startAnimation(): found a transition with Bubble switch, so leave it to the BubbleTransitions");
            return false;
        }
        PendingTransition pendingTransitionFindPending3 = findPending(iBinder);
        int i3 = 1;
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, -322257272505223407L, 1L, Long.valueOf(pendingTransitionFindPending3 != null ? pendingTransitionFindPending3.mTaskView.hashCode() : -1L), String.valueOf(pendingTransitionFindPending3 != null ? Transitions.transitTypeToString(pendingTransitionFindPending3.mType) : "unknown"), String.valueOf(iBinder));
        }
        if (pendingTransitionFindPending3 != null) {
            taskViewTransitions.mPending.remove(pendingTransitionFindPending3);
        }
        if (taskViewTransitions.mTaskViewRepo.isEmpty()) {
            if (pendingTransitionFindPending3 == null) {
                return false;
            }
            Slog.e(TAG, "Pending taskview transition but no task-views");
            return false;
        }
        boolean z3 = (pendingTransitionFindPending3 == null || pendingTransitionFindPending3.mLaunchCookie == null) ? false : true;
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        int i4 = 0;
        int endDisplayId = -1;
        while (true) {
            z = z2;
            if (i4 >= transitionInfo.getChanges().size()) {
                break;
            }
            TransitionInfo.Change change = (TransitionInfo.Change) transitionInfo.getChanges().get(i4);
            if (taskViewTransitions.isValidTaskView(transitionInfo, change, pendingTransitionFindPending3)) {
                arrayList3.add(change);
            } else {
                arrayList4.add(change);
                if (change.hasFlags(32) && change.getMode() == 6 && taskViewTransitions.mPendingRedirectTransition == null) {
                    endDisplayId = change.getEndDisplayId();
                }
            }
            i4++;
            z2 = z ? 1 : 0;
        }
        if (pendingTransitionFindPending3 == null && arrayList3.isEmpty()) {
            if (!ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
                return z;
            }
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, 809719676934959107L, 0L, null);
            return z;
        }
        WindowContainerTransaction windowContainerTransaction2 = null;
        boolean z4 = z3;
        boolean zPrepareOpenAnimation = true;
        int i5 = z ? 1 : 0;
        while (i5 < arrayList3.size()) {
            TransitionInfo.Change change2 = (TransitionInfo.Change) arrayList3.get(i5);
            ActivityManager.RunningTaskInfo taskInfo = change2.getTaskInfo();
            int i6 = endDisplayId;
            SurfaceControl leash = change2.getLeash();
            int i7 = i5;
            TaskViewTaskController taskViewTaskControllerFindTaskView = taskViewTransitions.findTaskView(taskInfo);
            int mode = change2.getMode();
            if (mode != i3) {
                if (mode != 2) {
                    if (mode == 3) {
                        arrayList = arrayList3;
                        arrayList2 = arrayList4;
                        i2 = i6;
                        c = 6;
                        if (windowContainerTransaction2 == null) {
                            windowContainerTransaction2 = new WindowContainerTransaction();
                        }
                        if (taskViewTaskControllerFindTaskView == null && pendingTransitionFindPending3 != null && taskViewTransitions.isTaskToTaskView(change2, pendingTransitionFindPending3)) {
                            windowContainerTransaction = windowContainerTransaction2;
                            zPrepareOpenAnimation &= taskViewTransitions.prepareOpenAnimation(pendingTransitionFindPending3.mTaskView, true, transaction, transaction2, taskInfo, leash, windowContainerTransaction);
                            taskViewTransitions = this;
                        } else {
                            WindowContainerTransaction windowContainerTransaction3 = windowContainerTransaction2;
                            taskViewTransitions = this;
                            zPrepareOpenAnimation &= taskViewTransitions.prepareOpenAnimation(taskViewTaskControllerFindTaskView, false, transaction, transaction2, taskInfo, leash, windowContainerTransaction3);
                            windowContainerTransaction2 = windowContainerTransaction3;
                        }
                    } else if (mode == 4) {
                        arrayList = arrayList3;
                        arrayList2 = arrayList4;
                        i2 = i6;
                        c = 6;
                        if (pendingTransitionFindPending3 != null && pendingTransitionFindPending3.mType == 4) {
                            transaction.hide(leash);
                        }
                        taskViewTaskControllerFindTaskView.prepareHideAnimation(transaction2);
                    } else if (mode != 6) {
                        arrayList = arrayList3;
                        arrayList2 = arrayList4;
                        i2 = i6;
                        c = 6;
                    } else {
                        Rect rectPrepareOpen = taskViewTaskControllerFindTaskView.prepareOpen(change2.getTaskInfo(), leash);
                        if (rectPrepareOpen != null) {
                            if (windowContainerTransaction2 == null) {
                                windowContainerTransaction2 = new WindowContainerTransaction();
                            }
                            arrayList = arrayList3;
                            arrayList2 = arrayList4;
                            i2 = i6;
                            c = 6;
                            WindowContainerTransaction windowContainerTransaction4 = windowContainerTransaction2;
                            taskViewTransitions.updateBounds(taskViewTaskControllerFindTaskView, rectPrepareOpen, transaction, transaction2, taskInfo, leash, windowContainerTransaction4);
                            windowContainerTransaction2 = windowContainerTransaction4;
                            if (i2 == change2.getEndDisplayId()) {
                                BubbleLog.d("TaskViewTransitions.startAnimation() display change, taskView=%d", Integer.valueOf(taskViewTaskControllerFindTaskView.hashCode()));
                                transitionInfo.getChanges().remove(change2);
                            }
                        } else {
                            arrayList = arrayList3;
                            arrayList2 = arrayList4;
                            i2 = i6;
                            c = 6;
                            transaction.reparent(leash, taskViewTaskControllerFindTaskView.getSurfaceControl());
                            transaction2.reparent(leash, taskViewTaskControllerFindTaskView.getSurfaceControl()).setPosition(leash, 0.0f, 0.0f);
                        }
                    }
                    i5 = i7 + 1;
                    endDisplayId = i2;
                    arrayList4 = arrayList2;
                    arrayList3 = arrayList;
                    i3 = 1;
                    z4 = z4;
                } else {
                    arrayList = arrayList3;
                    arrayList2 = arrayList4;
                    i2 = i6;
                    c = 6;
                    if (taskViewTaskControllerFindTaskView != null) {
                        taskViewTaskControllerFindTaskView.prepareCloseAnimation(leash, transaction);
                    }
                }
                taskViewTransitions = this;
                i5 = i7 + 1;
                endDisplayId = i2;
                arrayList4 = arrayList2;
                arrayList3 = arrayList;
                i3 = 1;
                z4 = z4;
            } else {
                arrayList = arrayList3;
                arrayList2 = arrayList4;
                i2 = i6;
                c = 6;
                if (windowContainerTransaction2 == null) {
                    windowContainerTransaction2 = new WindowContainerTransaction();
                }
                windowContainerTransaction = windowContainerTransaction2;
                taskViewTransitions = this;
                taskViewTransitions.prepareOpenAnimation(pendingTransitionFindPending3.mTaskView, true, transaction, transaction2, taskInfo, leash, windowContainerTransaction);
            }
            windowContainerTransaction2 = windowContainerTransaction;
            z4 = z ? 1 : 0;
            i5 = i7 + 1;
            endDisplayId = i2;
            arrayList4 = arrayList2;
            arrayList3 = arrayList;
            i3 = 1;
            z4 = z4;
        }
        ArrayList arrayList5 = arrayList3;
        ArrayList arrayList6 = arrayList4;
        int i8 = endDisplayId;
        int i9 = z ? 1 : 0;
        while (i9 < arrayList6.size()) {
            ArrayList arrayList7 = arrayList6;
            TransitionInfo.Change change3 = (TransitionInfo.Change) arrayList7.get(i9);
            ActivityManager.RunningTaskInfo taskInfo2 = change3.getTaskInfo();
            if (taskInfo2 == null) {
                i = i9;
            } else {
                i = i9;
                if (change3.getMode() != 1 || (pendingTransitionFindPending3 != null && taskInfo2.containsLaunchCookie(pendingTransitionFindPending3.mLaunchCookie))) {
                    Slog.w(TAG, "Found a non-TaskView task in a TaskView Transition. This shouldn't happen, so there may be a visual artifact: " + taskInfo2.taskId);
                    transitionDispatchState.addError(taskViewTransitions, change3, 4);
                    i9 = i + 1;
                    arrayList6 = arrayList7;
                } else {
                    Slog.e(TAG, "Found a launching TaskView in the wrong transition. All TaskView launches should be initiated by shell and in their own transition: " + taskInfo2.taskId);
                    transitionDispatchState.addError(taskViewTransitions, change3, 5);
                }
            }
            i9 = i + 1;
            arrayList6 = arrayList7;
        }
        if (z4) {
            Slog.w(TAG, "Expected a TaskView launch in this transition but didn't get one, cleaning up the task view");
            pendingTransitionFindPending3.mTaskView.setTaskNotFound();
        } else {
            if (windowContainerTransaction2 == null && pendingTransitionFindPending3 == null && arrayList5.size() != transitionInfo.getChanges().size()) {
                return z;
            }
            if (!zPrepareOpenAnimation) {
                Slog.w(TAG, "Animation not ready for all TaskViews, deferring to another handler.");
                return z;
            }
        }
        if (i8 <= -1) {
            transaction.apply();
            transitionFinishCallback.onTransitionFinished(windowContainerTransaction2);
            taskViewTransitions.startNextTransition();
            return true;
        }
        TaskViewTransitions$$ExternalSyntheticLambda1 taskViewTransitions$$ExternalSyntheticLambda1 = new TaskViewTransitions$$ExternalSyntheticLambda1(1);
        taskViewTransitions$$ExternalSyntheticLambda1.f$0 = taskViewTransitions;
        taskViewTransitions$$ExternalSyntheticLambda1.f$1 = iBinder;
        taskViewTransitions$$ExternalSyntheticLambda1.f$2 = transitionInfo;
        taskViewTransitions$$ExternalSyntheticLambda1.f$3 = transaction;
        taskViewTransitions$$ExternalSyntheticLambda1.f$4 = transaction2;
        taskViewTransitions$$ExternalSyntheticLambda1.f$5 = transitionFinishCallback;
        VarHandle.storeStoreFence();
        taskViewTransitions.mPendingRedirectTransition = new PendingRedirectTransition(taskViewTransitions$$ExternalSyntheticLambda1, windowContainerTransaction2);
        ShellExecutor mainExecutor = taskViewTransitions.mTransitions.getMainExecutor();
        TaskViewTransitions$$ExternalSyntheticLambda2 taskViewTransitions$$ExternalSyntheticLambda2 = new TaskViewTransitions$$ExternalSyntheticLambda2(2);
        taskViewTransitions$$ExternalSyntheticLambda2.f$0 = taskViewTransitions;
        VarHandle.storeStoreFence();
        mainExecutor.executeDelayed(taskViewTransitions$$ExternalSyntheticLambda2, 500L);
        return true;
    }

    public void startInstantTransition(int i, WindowContainerTransaction windowContainerTransaction) {
        this.mTransitions.startTransition(i, windowContainerTransaction, null);
    }

    @Override // com.android.wm.shell.taskview.TaskViewController
    public void startRootTask(@NonNull TaskViewTaskController taskViewTaskController, ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl, @Nullable WindowContainerTransaction windowContainerTransaction) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, 2539823920484923245L, 1L, Long.valueOf(taskViewTaskController.hashCode()), String.valueOf(runningTaskInfo));
        }
        if (windowContainerTransaction == null) {
            windowContainerTransaction = new WindowContainerTransaction();
        }
        WindowContainerTransaction windowContainerTransaction2 = windowContainerTransaction;
        prepareOpenAnimation(taskViewTaskController, true, this.mTransaction, null, runningTaskInfo, surfaceControl, windowContainerTransaction2);
        this.mTransaction.apply();
        this.mTransitions.startTransition(6, windowContainerTransaction2, null);
    }

    @Override // com.android.wm.shell.taskview.TaskViewController
    public void startShortcutActivity(@NonNull TaskViewTaskController taskViewTaskController, @NonNull ShortcutInfo shortcutInfo, @NonNull ActivityOptions activityOptions, @Nullable Rect rect) {
        int i = 1;
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, 5405228262971356678L, 1L, Long.valueOf(taskViewTaskController.hashCode()), String.valueOf(shortcutInfo), String.valueOf(rect));
        }
        prepareActivityOptions(activityOptions, rect, taskViewTaskController);
        Context context = taskViewTaskController.getContext();
        Executor executor = this.mShellExecutor;
        TaskViewTransitions$$ExternalSyntheticLambda8 taskViewTransitions$$ExternalSyntheticLambda8 = new TaskViewTransitions$$ExternalSyntheticLambda8(i);
        taskViewTransitions$$ExternalSyntheticLambda8.f$0 = this;
        taskViewTransitions$$ExternalSyntheticLambda8.f$1 = context;
        taskViewTransitions$$ExternalSyntheticLambda8.f$2 = shortcutInfo;
        taskViewTransitions$$ExternalSyntheticLambda8.f$3 = activityOptions;
        taskViewTransitions$$ExternalSyntheticLambda8.f$4 = taskViewTaskController;
        VarHandle.storeStoreFence();
        executor.execute(taskViewTransitions$$ExternalSyntheticLambda8);
    }

    public void startTaskView(@NonNull WindowContainerTransaction windowContainerTransaction, @NonNull TaskViewTaskController taskViewTaskController, @NonNull IBinder iBinder) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, 4973031001052691054L, 1L, Long.valueOf(taskViewTaskController.hashCode()));
        }
        updateVisibilityState(taskViewTaskController, true);
        this.mPending.add(new PendingTransition(1, windowContainerTransaction, taskViewTaskController, iBinder));
        startNextTransition();
    }

    @Nullable
    public WindowContainerTransaction takeFoldFinishWct() {
        WindowContainerTransaction windowContainerTransaction = this.mFoldFinishWct;
        this.mFoldFinishWct = null;
        return windowContainerTransaction;
    }

    @Override // com.android.wm.shell.taskview.TaskViewController
    public void unregisterTaskView(TaskViewTaskController taskViewTaskController) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, 3976368634482080634L, 1L, Long.valueOf(taskViewTaskController.hashCode()));
        }
        this.mTaskViewRepo.remove(taskViewTaskController);
    }

    public boolean updateBoundsForUnfold(Rect rect, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl) {
        PendingTransition pendingTransitionFindPending;
        TaskViewTaskController taskViewTaskControllerFindTaskView = findTaskView(runningTaskInfo);
        if (taskViewTaskControllerFindTaskView == null || (pendingTransitionFindPending = findPending(taskViewTaskControllerFindTaskView, 6)) == null) {
            return false;
        }
        this.mPending.remove(pendingTransitionFindPending);
        updateSurface(surfaceControl, transaction, transaction2, taskViewTaskControllerFindTaskView, rect.width(), rect.height());
        updateBoundsState(taskViewTaskControllerFindTaskView, rect);
        return true;
    }

    public void updateBoundsState(TaskViewTaskController taskViewTaskController, Rect rect) {
        TaskViewRepository.TaskViewState taskViewStateByTaskView = this.mTaskViewRepo.byTaskView(taskViewTaskController);
        if (taskViewStateByTaskView == null) {
            return;
        }
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, 16756012023101255L, 1L, Long.valueOf(taskViewTaskController.hashCode()), String.valueOf(rect));
        }
        taskViewStateByTaskView.mBounds.set(rect);
    }

    public void updateTaskViewTaskBounds(@NonNull WindowContainerTransaction windowContainerTransaction, @NonNull ActivityManager.RunningTaskInfo runningTaskInfo, @NonNull Rect rect) {
        ActivityManager.RunningTaskInfo rootTaskInfo = getRootTaskInfo();
        if (runningTaskInfo.hasParentTask() && rootTaskInfo != null && runningTaskInfo.parentTaskId == rootTaskInfo.taskId) {
            runningTaskInfo = rootTaskInfo;
        }
        windowContainerTransaction.setBounds(runningTaskInfo.token, rect);
    }

    public void updateVisibilityState(TaskViewTaskController taskViewTaskController, boolean z) {
        TaskViewRepository.TaskViewState taskViewStateByTaskView = this.mTaskViewRepo.byTaskView(taskViewTaskController);
        if (taskViewStateByTaskView == null) {
            return;
        }
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, -2957363029648395361L, 13L, Long.valueOf(taskViewTaskController.hashCode()), Boolean.valueOf(z));
        }
        taskViewStateByTaskView.mVisible = z;
    }

    public PendingTransition findPending(IBinder iBinder) {
        for (int i = 0; i < this.mPending.size(); i++) {
            if (this.mPending.get(i).mClaimed == iBinder) {
                return this.mPending.get(i);
            }
        }
        return null;
    }

    public void setTaskViewVisible(TaskViewTaskController taskViewTaskController, boolean z, boolean z2) {
        setTaskViewVisible(taskViewTaskController, z, z2, true);
    }

    public void setTaskViewVisible(TaskViewTaskController taskViewTaskController, boolean z, boolean z2, boolean z3) {
        setTaskViewVisible(taskViewTaskController, z, z2, z3, false, null);
    }

    @Override // com.android.wm.shell.taskview.TaskViewController
    public void setTaskViewVisible(TaskViewTaskController taskViewTaskController, boolean z) {
        setTaskViewVisible(taskViewTaskController, z, false);
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public boolean startAnimation(@NonNull IBinder iBinder, @NonNull TransitionInfo transitionInfo, @NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceControl.Transaction transaction2, @NonNull Transitions.TransitionFinishCallback transitionFinishCallback) {
        return startAnimation(iBinder, transitionInfo, TransitionDispatchState.getDummyInstance(), transaction, transaction2, transitionFinishCallback);
    }
}
