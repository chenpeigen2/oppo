package com.android.wm.shell.taskview;

import android.annotation.NonNull;
import android.annotation.Nullable;
import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.graphics.Insets;
import android.graphics.Rect;
import android.os.Binder;
import android.util.CloseGuard;
import android.view.SurfaceControl;
import android.view.WindowInsets;
import android.window.WindowContainerToken;
import android.window.WindowContainerTransaction;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.protolog.ProtoLogImpl_938057023;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.SyncTransactionQueue;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.bubbles.BubbleFlagHelper;
import com.android.wm.shell.taskview.TaskView;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class TaskViewTaskController implements ShellTaskOrganizer.TaskListener {
    private static final String TAG = "TaskViewTaskController";
    private Rect mCaptionInsets;
    private final Binder mCaptionInsetsOwner;
    private final Context mContext;
    private final CloseGuard mGuard;
    private boolean mHideTaskWithSurface;
    private TaskView.Listener mListener;
    private Executor mListenerExecutor;
    private boolean mNotifiedForInitialized;
    private ActivityManager.RunningTaskInfo mPendingInfo;
    private final Executor mShellExecutor;
    private SurfaceControl mSurfaceControl;
    private boolean mSurfaceCreated;
    private final SyncTransactionQueue mSyncQueue;
    protected ActivityManager.RunningTaskInfo mTaskInfo;
    private SurfaceControl mTaskLeash;
    private boolean mTaskNotFound;

    @NonNull
    private final ShellTaskOrganizer mTaskOrganizer;
    private WindowContainerToken mTaskToken;
    private TaskViewBase mTaskViewBase;
    private final TaskViewController mTaskViewController;
    private final SurfaceControl.Transaction mTransaction;

    public TaskViewTaskController(Context context, @NonNull ShellTaskOrganizer shellTaskOrganizer, TaskViewController taskViewController, SyncTransactionQueue syncTransactionQueue) {
        CloseGuard closeGuard = new CloseGuard();
        this.mGuard = closeGuard;
        this.mTransaction = new SurfaceControl.Transaction();
        this.mCaptionInsetsOwner = new Binder();
        this.mHideTaskWithSurface = true;
        this.mContext = context;
        this.mTaskOrganizer = shellTaskOrganizer;
        Executor executor = shellTaskOrganizer.getExecutor();
        this.mShellExecutor = executor;
        this.mSyncQueue = syncTransactionQueue;
        this.mTaskViewController = taskViewController;
        TaskViewTaskController$$ExternalSyntheticLambda0 taskViewTaskController$$ExternalSyntheticLambda0 = new TaskViewTaskController$$ExternalSyntheticLambda0(3);
        taskViewTaskController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        executor.execute(taskViewTaskController$$ExternalSyntheticLambda0);
        closeGuard.open("release");
    }

    private SurfaceControl findTaskSurface(int i) {
        SurfaceControl surfaceControl;
        ActivityManager.RunningTaskInfo runningTaskInfo = this.mTaskInfo;
        if (runningTaskInfo != null && (surfaceControl = this.mTaskLeash) != null && runningTaskInfo.taskId == i) {
            return surfaceControl;
        }
        Path$$ExternalSyntheticBUOutline0.m(ListPopupWindow$$ExternalSyntheticOutline0.m(i, "There is no surface for taskId="));
        return null;
    }

    private void handleAndNotifyTaskRemoval(ActivityManager.RunningTaskInfo runningTaskInfo) {
        if (runningTaskInfo != null) {
            notifyTaskRemovalStarted(runningTaskInfo);
            this.mTaskViewBase.onTaskVanished(runningTaskInfo);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0() {
        TaskViewController taskViewController = this.mTaskViewController;
        if (taskViewController != null) {
            taskViewController.registerTaskView(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$notifyAppeared$12(boolean z, int i, ComponentName componentName) {
        if (z) {
            this.mListener.onTaskCreated(i, componentName);
        }
        if (z && this.mSurfaceCreated) {
            return;
        }
        this.mListener.onTaskVisibilityChanged(i, this.mSurfaceCreated);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$notifyInitialized$9() {
        this.mListener.onInitialized();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$notifyReleased$2() {
        this.mListener.onReleased();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$notifySurfaceAlreadyCreated$10() {
        this.mListener.onSurfaceAlreadyCreated();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$notifyTaskRemovalStarted$11(int i) {
        this.mListener.onTaskRemovalStarted(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onBackOnTaskRoot$6(int i) {
        this.mListener.onBackPressedOnTaskRoot(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onTaskInfoChanged$5(ActivityManager.RunningTaskInfo runningTaskInfo) {
        this.mListener.onTaskInfoChanged(runningTaskInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$performRelease$1() {
        TaskViewController taskViewController = this.mTaskViewController;
        if (taskViewController != null) {
            taskViewController.unregisterTaskView(this);
        }
        this.mTaskOrganizer.removeListener(this);
        resetTaskInfo();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$surfaceCreated$7() {
        if (this.mTaskToken == null) {
            return;
        }
        this.mTaskViewController.setTaskViewVisible(this, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$surfaceDestroyed$8() {
        if (this.mTaskToken == null) {
            return;
        }
        this.mTaskViewController.setTaskViewVisible(this, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateTaskVisibility$3(int i) {
        this.mListener.onTaskVisibilityChanged(i, this.mSurfaceCreated);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateTaskVisibility$4(int i, SurfaceControl.Transaction transaction) {
        Executor executor = this.mListenerExecutor;
        TaskViewTaskController$$ExternalSyntheticLambda2 taskViewTaskController$$ExternalSyntheticLambda2 = new TaskViewTaskController$$ExternalSyntheticLambda2(2);
        taskViewTaskController$$ExternalSyntheticLambda2.f$0 = this;
        taskViewTaskController$$ExternalSyntheticLambda2.f$1 = i;
        VarHandle.storeStoreFence();
        executor.execute(taskViewTaskController$$ExternalSyntheticLambda2);
    }

    private void performRelease() {
        Executor executor = this.mShellExecutor;
        TaskViewTaskController$$ExternalSyntheticLambda0 taskViewTaskController$$ExternalSyntheticLambda0 = new TaskViewTaskController$$ExternalSyntheticLambda0(6);
        taskViewTaskController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        executor.execute(taskViewTaskController$$ExternalSyntheticLambda0);
        this.mGuard.close();
        notifyReleased();
    }

    private void resetTaskInfo() {
        SurfaceControl surfaceControl = this.mTaskLeash;
        if (surfaceControl != null) {
            surfaceControl.release();
        }
        this.mTaskInfo = null;
        this.mTaskToken = null;
        SurfaceControl surfaceControl2 = this.mTaskLeash;
        if (surfaceControl2 != null) {
            surfaceControl2.release();
            this.mTaskLeash = null;
        }
        this.mPendingInfo = null;
        this.mTaskNotFound = false;
    }

    private void updateTaskVisibility() {
        boolean z = this.mSurfaceCreated;
        if (!z && !this.mHideTaskWithSurface) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, -2431262909778086911L, 1L, Long.valueOf(hashCode()));
                return;
            }
            return;
        }
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, -686877288378125562L, 13L, Long.valueOf(hashCode()), Boolean.valueOf(z));
        }
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        windowContainerTransaction.setHidden(this.mTaskToken, !z);
        if (!z) {
            windowContainerTransaction.reorder(this.mTaskToken, false);
        }
        this.mSyncQueue.queue(windowContainerTransaction);
        if (this.mListener == null) {
            return;
        }
        int i = this.mTaskInfo.taskId;
        SyncTransactionQueue syncTransactionQueue = this.mSyncQueue;
        TaskViewTaskController$$ExternalSyntheticLambda1 taskViewTaskController$$ExternalSyntheticLambda1 = new TaskViewTaskController$$ExternalSyntheticLambda1();
        taskViewTaskController$$ExternalSyntheticLambda1.f$0 = this;
        taskViewTaskController$$ExternalSyntheticLambda1.f$1 = i;
        VarHandle.storeStoreFence();
        syncTransactionQueue.runInSync(taskViewTaskController$$ExternalSyntheticLambda1);
    }

    public void applyCaptionInsetsIfNeeded() {
        int i;
        int i2;
        if (this.mTaskToken == null) {
            return;
        }
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        if (this.mCaptionInsets != null) {
            if (BubbleFlagHelper.enableCreateAnyBubble()) {
                i2 = 20;
                i = 0;
            } else {
                i = 0;
                i2 = 0;
            }
            windowContainerTransaction.addInsetsSource(this.mTaskToken, this.mCaptionInsetsOwner, 0, WindowInsets.Type.captionBar(), Insets.of(i, this.mCaptionInsets.height(), i, i), (Rect[]) null, i2);
        } else {
            windowContainerTransaction.removeInsetsSource(this.mTaskToken, this.mCaptionInsetsOwner, 0, WindowInsets.Type.captionBar());
        }
        this.mTaskOrganizer.applyTransaction(windowContainerTransaction);
    }

    @Override // com.android.wm.shell.ShellTaskOrganizer.TaskListener
    public void attachChildSurfaceToTask(int i, SurfaceControl.Builder builder) {
        if (BubbleFlagHelper.enableCreateAnyBubble() && this.mTaskLeash == null) {
            return;
        }
        builder.setParent(findTaskSurface(i));
    }

    public void cleanUpPendingTask() {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, -89449624313712444L, 1L, Long.valueOf(hashCode()), String.valueOf(this.mPendingInfo));
        }
        ActivityManager.RunningTaskInfo runningTaskInfo = this.mPendingInfo;
        if (runningTaskInfo != null) {
            handleAndNotifyTaskRemoval(runningTaskInfo);
            this.mTaskViewController.removeTaskView(this, runningTaskInfo.token);
        }
        resetTaskInfo();
    }

    @Override // com.android.wm.shell.ShellTaskOrganizer.TaskListener
    public void dump(PrintWriter printWriter, String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("  ");
        printWriter.println(str + this);
    }

    public void finalize() throws Throwable {
        try {
            CloseGuard closeGuard = this.mGuard;
            if (closeGuard != null) {
                closeGuard.warnIfOpen();
                performRelease();
            }
        } finally {
            super.finalize();
        }
    }

    @Nullable
    public Binder getCaptionInsetsOwner() {
        return this.mCaptionInsetsOwner;
    }

    public Context getContext() {
        return this.mContext;
    }

    @VisibleForTesting
    public ActivityManager.RunningTaskInfo getPendingInfo() {
        return this.mPendingInfo;
    }

    public SurfaceControl getSurfaceControl() {
        return this.mSurfaceControl;
    }

    @Nullable
    public ActivityManager.RunningTaskInfo getTaskInfo() {
        return this.mTaskInfo;
    }

    public SurfaceControl getTaskLeash() {
        return this.mTaskLeash;
    }

    @NonNull
    public ShellTaskOrganizer getTaskOrganizer() {
        return this.mTaskOrganizer;
    }

    public WindowContainerToken getTaskToken() {
        return this.mTaskToken;
    }

    public boolean isSurfaceCreated() {
        return this.mSurfaceCreated;
    }

    public void notifyAppeared(boolean z) {
        this.mTaskViewBase.onTaskAppeared(this.mTaskInfo, this.mTaskLeash);
        if (this.mListener != null) {
            ActivityManager.RunningTaskInfo runningTaskInfo = this.mTaskInfo;
            int i = runningTaskInfo.taskId;
            ComponentName componentName = runningTaskInfo.baseActivity;
            Executor executor = this.mListenerExecutor;
            TaskViewTaskController$$ExternalSyntheticLambda11 taskViewTaskController$$ExternalSyntheticLambda11 = new TaskViewTaskController$$ExternalSyntheticLambda11();
            taskViewTaskController$$ExternalSyntheticLambda11.f$0 = this;
            taskViewTaskController$$ExternalSyntheticLambda11.f$1 = z;
            taskViewTaskController$$ExternalSyntheticLambda11.f$2 = i;
            taskViewTaskController$$ExternalSyntheticLambda11.f$3 = componentName;
            VarHandle.storeStoreFence();
            executor.execute(taskViewTaskController$$ExternalSyntheticLambda11);
        }
    }

    public void notifyInitialized() {
        if (this.mListener == null || this.mNotifiedForInitialized) {
            return;
        }
        this.mNotifiedForInitialized = true;
        Executor executor = this.mListenerExecutor;
        TaskViewTaskController$$ExternalSyntheticLambda0 taskViewTaskController$$ExternalSyntheticLambda0 = new TaskViewTaskController$$ExternalSyntheticLambda0(5);
        taskViewTaskController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        executor.execute(taskViewTaskController$$ExternalSyntheticLambda0);
    }

    public void notifyReleased() {
        if (this.mListener == null || !this.mNotifiedForInitialized) {
            return;
        }
        Executor executor = this.mListenerExecutor;
        TaskViewTaskController$$ExternalSyntheticLambda0 taskViewTaskController$$ExternalSyntheticLambda0 = new TaskViewTaskController$$ExternalSyntheticLambda0(0);
        taskViewTaskController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        executor.execute(taskViewTaskController$$ExternalSyntheticLambda0);
        this.mNotifiedForInitialized = false;
    }

    public void notifySurfaceAlreadyCreated() {
        if (this.mListener != null) {
            Executor executor = this.mListenerExecutor;
            TaskViewTaskController$$ExternalSyntheticLambda0 taskViewTaskController$$ExternalSyntheticLambda0 = new TaskViewTaskController$$ExternalSyntheticLambda0(2);
            taskViewTaskController$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            executor.execute(taskViewTaskController$$ExternalSyntheticLambda0);
        }
    }

    public void notifyTaskRemovalStarted(@NonNull ActivityManager.RunningTaskInfo runningTaskInfo) {
        if (this.mListener == null) {
            return;
        }
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, 8524812537064797310L, 1L, Long.valueOf(hashCode()), String.valueOf(runningTaskInfo));
        }
        if (BubbleFlagHelper.enableCreateAnyBubble()) {
            this.mTaskInfo = runningTaskInfo;
            this.mTaskToken = runningTaskInfo.token;
        }
        int i = runningTaskInfo.taskId;
        Executor executor = this.mListenerExecutor;
        TaskViewTaskController$$ExternalSyntheticLambda2 taskViewTaskController$$ExternalSyntheticLambda2 = new TaskViewTaskController$$ExternalSyntheticLambda2(0);
        taskViewTaskController$$ExternalSyntheticLambda2.f$0 = this;
        taskViewTaskController$$ExternalSyntheticLambda2.f$1 = i;
        VarHandle.storeStoreFence();
        executor.execute(taskViewTaskController$$ExternalSyntheticLambda2);
    }

    @Override // com.android.wm.shell.ShellTaskOrganizer.TaskListener
    public void onBackOnTaskRoot(ActivityManager.RunningTaskInfo runningTaskInfo, boolean z, boolean z2, boolean z3) {
        WindowContainerToken windowContainerToken = this.mTaskToken;
        int i = 1;
        if (windowContainerToken == null || !windowContainerToken.equals(runningTaskInfo.token)) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, -6306367295389616076L, 1L, Long.valueOf(hashCode()));
                return;
            }
            return;
        }
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, -6780203471343304764L, 1L, Long.valueOf(hashCode()), String.valueOf(runningTaskInfo));
        }
        if (this.mListener != null) {
            int i2 = runningTaskInfo.taskId;
            Executor executor = this.mListenerExecutor;
            TaskViewTaskController$$ExternalSyntheticLambda2 taskViewTaskController$$ExternalSyntheticLambda2 = new TaskViewTaskController$$ExternalSyntheticLambda2(i);
            taskViewTaskController$$ExternalSyntheticLambda2.f$0 = this;
            taskViewTaskController$$ExternalSyntheticLambda2.f$1 = i2;
            VarHandle.storeStoreFence();
            executor.execute(taskViewTaskController$$ExternalSyntheticLambda2);
        }
    }

    @Override // com.android.wm.shell.ShellTaskOrganizer.TaskListener
    public boolean onNewTaskListenerDetected(ActivityManager.RunningTaskInfo runningTaskInfo, ShellTaskOrganizer.TaskListener taskListener) {
        return !(taskListener instanceof TaskViewTaskController);
    }

    @Override // com.android.wm.shell.ShellTaskOrganizer.TaskAppearedListener
    public void onTaskAppeared(ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, 8149147775891816101L, 1L, Long.valueOf(hashCode()), String.valueOf(runningTaskInfo));
        }
        this.mPendingInfo = runningTaskInfo;
        if (this.mTaskNotFound) {
            cleanUpPendingTask();
        }
    }

    @Override // com.android.wm.shell.ShellTaskOrganizer.TaskInfoChangedListener
    public void onTaskInfoChanged(ActivityManager.RunningTaskInfo runningTaskInfo) {
        this.mTaskViewBase.onTaskInfoChanged(runningTaskInfo);
        if (!BubbleFlagHelper.enableCreateAnyBubble() || this.mListener == null) {
            return;
        }
        Executor executor = this.mListenerExecutor;
        TaskViewTaskController$$ExternalSyntheticLambda12 taskViewTaskController$$ExternalSyntheticLambda12 = new TaskViewTaskController$$ExternalSyntheticLambda12();
        taskViewTaskController$$ExternalSyntheticLambda12.f$0 = this;
        taskViewTaskController$$ExternalSyntheticLambda12.f$1 = runningTaskInfo;
        VarHandle.storeStoreFence();
        executor.execute(taskViewTaskController$$ExternalSyntheticLambda12);
    }

    @Override // com.android.wm.shell.ShellTaskOrganizer.TaskVanishedListener
    public void onTaskVanished(ActivityManager.RunningTaskInfo runningTaskInfo) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, 6947373302318120182L, 1L, Long.valueOf(hashCode()), String.valueOf(runningTaskInfo));
        }
        WindowContainerToken windowContainerToken = this.mTaskToken;
        if (windowContainerToken == null) {
            setTaskNotFound();
        } else if (windowContainerToken.equals(runningTaskInfo.token)) {
            if (BubbleFlagHelper.enableCreateAnyBubble()) {
                handleAndNotifyTaskRemoval(runningTaskInfo);
            } else {
                handleAndNotifyTaskRemoval(this.mTaskInfo);
            }
            resetTaskInfo();
        }
    }

    public void prepareCloseAnimation(SurfaceControl surfaceControl, SurfaceControl.Transaction transaction) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, 7013385707382322048L, 1L, Long.valueOf(hashCode()));
        }
        if (this.mTaskViewBase.shouldHideSurfaceWhileClosing()) {
            transaction.setAlpha(surfaceControl, 0.0f);
        }
        handleAndNotifyTaskRemoval(this.mTaskInfo);
        resetTaskInfo();
    }

    public void prepareHideAnimation(@NonNull SurfaceControl.Transaction transaction) {
        if (this.mTaskToken == null) {
            return;
        }
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, -8470060462288325707L, 1L, Long.valueOf(hashCode()));
        }
        transaction.reparent(this.mTaskLeash, null);
        TaskView.Listener listener = this.mListener;
        if (listener != null) {
            listener.onTaskVisibilityChanged(this.mTaskInfo.taskId, this.mSurfaceCreated);
        }
    }

    public Rect prepareOpen(ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, -2608110745167841291L, 1L, Long.valueOf(hashCode()));
        }
        this.mPendingInfo = null;
        this.mTaskInfo = runningTaskInfo;
        this.mTaskToken = runningTaskInfo.token;
        this.mTaskLeash = new SurfaceControl(surfaceControl, "TaskController.prepareOpen");
        if (this.mSurfaceCreated) {
            return this.mTaskViewBase.getCurrentBoundsOnScreen();
        }
        return null;
    }

    public void release() {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, -5169076939536515312L, 1L, Long.valueOf(hashCode()));
        }
        performRelease();
    }

    @Override // com.android.wm.shell.ShellTaskOrganizer.TaskListener
    public void reparentChildSurfaceToTask(int i, SurfaceControl surfaceControl, SurfaceControl.Transaction transaction) {
        if (BubbleFlagHelper.enableCreateAnyBubble() && this.mTaskLeash == null) {
            return;
        }
        transaction.reparent(surfaceControl, findTaskSurface(i));
    }

    public void setCaptionInsets(Rect rect) {
        Rect rect2 = this.mCaptionInsets;
        if (rect2 == null || !rect2.equals(rect)) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, 9034453937711626362L, 1L, Long.valueOf(hashCode()), String.valueOf(rect));
            }
            this.mCaptionInsets = rect;
            applyCaptionInsetsIfNeeded();
        }
    }

    public void setHideTaskWithSurface(boolean z) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, -7667328047162838595L, 13L, Long.valueOf(hashCode()), Boolean.valueOf(z));
        }
        this.mHideTaskWithSurface = z;
    }

    public void setListener(@NonNull Executor executor, TaskView.Listener listener) {
        if (this.mListener != null) {
            Path$$ExternalSyntheticBUOutline0.m$1("Trying to set a listener when one has already been set");
        } else {
            this.mListener = listener;
            this.mListenerExecutor = executor;
        }
    }

    public void setResizeBgColor(SurfaceControl.Transaction transaction, int i) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, -6183880593455040329L, 1L, Long.valueOf(hashCode()), String.valueOf(Integer.toHexString(i)));
        }
        this.mTaskViewBase.setResizeBgColor(transaction, i);
    }

    public void setTaskNotFound() {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, -2449561390339638988L, 1L, Long.valueOf(hashCode()));
        }
        this.mTaskNotFound = true;
        if (this.mPendingInfo != null) {
            cleanUpPendingTask();
        }
    }

    public void setTaskViewBase(TaskViewBase taskViewBase) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, 1558519240633826954L, 5L, Long.valueOf(hashCode()), Long.valueOf(taskViewBase.hashCode()));
        }
        this.mTaskViewBase = taskViewBase;
    }

    public void surfaceCreated(SurfaceControl surfaceControl) {
        int i = 1;
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, -5579796680627634634L, 1L, Long.valueOf(hashCode()));
        }
        this.mSurfaceCreated = true;
        this.mSurfaceControl = surfaceControl;
        if (surfaceControl != null) {
            this.mTransaction.setTrustedOverlay(surfaceControl, 1).apply();
        }
        if (this.mNotifiedForInitialized) {
            notifySurfaceAlreadyCreated();
        } else {
            notifyInitialized();
        }
        Executor executor = this.mShellExecutor;
        TaskViewTaskController$$ExternalSyntheticLambda0 taskViewTaskController$$ExternalSyntheticLambda0 = new TaskViewTaskController$$ExternalSyntheticLambda0(i);
        taskViewTaskController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        executor.execute(taskViewTaskController$$ExternalSyntheticLambda0);
    }

    public void surfaceDestroyed() {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, -4419738022541379724L, 1L, Long.valueOf(hashCode()));
        }
        this.mSurfaceCreated = false;
        this.mSurfaceControl = null;
        Executor executor = this.mShellExecutor;
        TaskViewTaskController$$ExternalSyntheticLambda0 taskViewTaskController$$ExternalSyntheticLambda0 = new TaskViewTaskController$$ExternalSyntheticLambda0(4);
        taskViewTaskController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        executor.execute(taskViewTaskController$$ExternalSyntheticLambda0);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("TaskViewTaskController:");
        ActivityManager.RunningTaskInfo runningTaskInfo = this.mTaskInfo;
        sb.append(runningTaskInfo != null ? Integer.valueOf(runningTaskInfo.taskId) : "null");
        return sb.toString();
    }
}
