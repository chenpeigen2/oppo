package com.android.wm.shell.unfold;

import android.annotation.NonNull;
import android.app.ActivityManager;
import android.app.TaskInfo;
import android.util.SparseArray;
import android.view.SurfaceControl;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.shared.TransactionPool;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.unfold.ShellUnfoldProgressProvider;
import com.android.wm.shell.unfold.animation.UnfoldTaskAnimator;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class UnfoldAnimationController implements ShellUnfoldProgressProvider.UnfoldListener {
    private final List<UnfoldTaskAnimator> mAnimators;
    private final ShellExecutor mExecutor;
    private boolean mIsInStageChange;
    private final TransactionPool mTransactionPool;
    private final ShellUnfoldProgressProvider mUnfoldProgressProvider;
    private final Lazy mUnfoldTransitionHandler;
    private final SparseArray<SurfaceControl> mTaskSurfaces = new SparseArray<>();
    private final SparseArray<UnfoldTaskAnimator> mAnimatorsByTaskId = new SparseArray<>();

    public UnfoldAnimationController(@NonNull ShellInit shellInit, @NonNull TransactionPool transactionPool, @NonNull ShellUnfoldProgressProvider shellUnfoldProgressProvider, @NonNull List<UnfoldTaskAnimator> list, @NonNull Lazy lazy, @NonNull ShellExecutor shellExecutor) {
        this.mUnfoldProgressProvider = shellUnfoldProgressProvider;
        this.mUnfoldTransitionHandler = lazy;
        this.mTransactionPool = transactionPool;
        this.mExecutor = shellExecutor;
        this.mAnimators = list;
        if (shellUnfoldProgressProvider != ShellUnfoldProgressProvider.NO_PROVIDER) {
            UnfoldAnimationController$$ExternalSyntheticLambda0 unfoldAnimationController$$ExternalSyntheticLambda0 = new UnfoldAnimationController$$ExternalSyntheticLambda0(1);
            unfoldAnimationController$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            shellInit.addInitCallback(unfoldAnimationController$$ExternalSyntheticLambda0, this);
        }
    }

    private void maybeResetTask(UnfoldTaskAnimator unfoldTaskAnimator, TaskInfo taskInfo) {
        if (this.mIsInStageChange) {
            SurfaceControl.Transaction transactionAcquire = this.mTransactionPool.acquire();
            unfoldTaskAnimator.resetSurface(taskInfo, transactionAcquire);
            transactionAcquire.apply();
            this.mTransactionPool.release(transactionAcquire);
        }
    }

    public void onInit() {
        this.mUnfoldProgressProvider.addListener(this.mExecutor, this);
        for (int i = 0; i < this.mAnimators.size(); i++) {
            UnfoldTaskAnimator unfoldTaskAnimator = this.mAnimators.get(i);
            unfoldTaskAnimator.init();
            ShellExecutor shellExecutor = this.mExecutor;
            UnfoldAnimationController$$ExternalSyntheticLambda0 unfoldAnimationController$$ExternalSyntheticLambda0 = new UnfoldAnimationController$$ExternalSyntheticLambda0(0);
            unfoldAnimationController$$ExternalSyntheticLambda0.f$0 = unfoldTaskAnimator;
            VarHandle.storeStoreFence();
            shellExecutor.executeDelayed(unfoldAnimationController$$ExternalSyntheticLambda0, 0L);
        }
    }

    @Override // com.android.wm.shell.unfold.ShellUnfoldProgressProvider.UnfoldListener
    public void onStateChangeFinished() {
        if (((UnfoldTransitionHandler) ((Optional) this.mUnfoldTransitionHandler.get()).get()).willHandleTransition()) {
            return;
        }
        SurfaceControl.Transaction transactionAcquire = this.mTransactionPool.acquire();
        for (int i = 0; i < this.mAnimators.size(); i++) {
            UnfoldTaskAnimator unfoldTaskAnimator = this.mAnimators.get(i);
            unfoldTaskAnimator.resetAllSurfaces(transactionAcquire);
            unfoldTaskAnimator.prepareFinishTransaction(transactionAcquire);
        }
        transactionAcquire.apply();
        this.mTransactionPool.release(transactionAcquire);
        this.mIsInStageChange = false;
    }

    @Override // com.android.wm.shell.unfold.ShellUnfoldProgressProvider.UnfoldListener
    public void onStateChangeProgress(float f) {
        if (((UnfoldTransitionHandler) ((Optional) this.mUnfoldTransitionHandler.get()).get()).willHandleTransition()) {
            return;
        }
        SurfaceControl.Transaction transactionAcquire = null;
        for (int i = 0; i < this.mAnimators.size(); i++) {
            UnfoldTaskAnimator unfoldTaskAnimator = this.mAnimators.get(i);
            if (unfoldTaskAnimator.hasActiveTasks()) {
                if (transactionAcquire == null) {
                    transactionAcquire = this.mTransactionPool.acquire();
                }
                unfoldTaskAnimator.applyAnimationProgress(f, transactionAcquire);
            }
        }
        if (transactionAcquire != null) {
            transactionAcquire.apply();
            this.mTransactionPool.release(transactionAcquire);
        }
    }

    @Override // com.android.wm.shell.unfold.ShellUnfoldProgressProvider.UnfoldListener
    public void onStateChangeStarted() {
        if (((UnfoldTransitionHandler) ((Optional) this.mUnfoldTransitionHandler.get()).get()).willHandleTransition()) {
            return;
        }
        this.mIsInStageChange = true;
        SurfaceControl.Transaction transactionAcquire = null;
        for (int i = 0; i < this.mAnimators.size(); i++) {
            UnfoldTaskAnimator unfoldTaskAnimator = this.mAnimators.get(i);
            if (unfoldTaskAnimator.hasActiveTasks()) {
                if (transactionAcquire == null) {
                    transactionAcquire = this.mTransactionPool.acquire();
                }
                unfoldTaskAnimator.prepareStartTransaction(transactionAcquire);
            }
        }
        if (transactionAcquire != null) {
            transactionAcquire.apply();
            this.mTransactionPool.release(transactionAcquire);
        }
    }

    public void onTaskAppeared(ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl) {
        this.mTaskSurfaces.put(runningTaskInfo.taskId, surfaceControl);
        for (int i = 0; i < this.mAnimators.size(); i++) {
            UnfoldTaskAnimator unfoldTaskAnimator = this.mAnimators.get(i);
            if (unfoldTaskAnimator.isApplicableTask(runningTaskInfo)) {
                this.mAnimatorsByTaskId.put(runningTaskInfo.taskId, unfoldTaskAnimator);
                unfoldTaskAnimator.onTaskAppeared(runningTaskInfo, surfaceControl);
                return;
            }
        }
    }

    public void onTaskInfoChanged(ActivityManager.RunningTaskInfo runningTaskInfo) {
        UnfoldTaskAnimator unfoldTaskAnimator = this.mAnimatorsByTaskId.get(runningTaskInfo.taskId);
        if (unfoldTaskAnimator != null) {
            if (unfoldTaskAnimator.isApplicableTask(runningTaskInfo)) {
                unfoldTaskAnimator.onTaskChanged(runningTaskInfo);
                return;
            }
            maybeResetTask(unfoldTaskAnimator, runningTaskInfo);
            unfoldTaskAnimator.onTaskVanished(runningTaskInfo);
            this.mAnimatorsByTaskId.remove(runningTaskInfo.taskId);
            return;
        }
        for (int i = 0; i < this.mAnimators.size(); i++) {
            UnfoldTaskAnimator unfoldTaskAnimator2 = this.mAnimators.get(i);
            if (unfoldTaskAnimator2.isApplicableTask(runningTaskInfo)) {
                this.mAnimatorsByTaskId.put(runningTaskInfo.taskId, unfoldTaskAnimator2);
                unfoldTaskAnimator2.onTaskAppeared(runningTaskInfo, this.mTaskSurfaces.get(runningTaskInfo.taskId));
                return;
            }
        }
    }

    public void onTaskVanished(ActivityManager.RunningTaskInfo runningTaskInfo) {
        this.mTaskSurfaces.remove(runningTaskInfo.taskId);
        UnfoldTaskAnimator unfoldTaskAnimator = this.mAnimatorsByTaskId.get(runningTaskInfo.taskId);
        if (unfoldTaskAnimator != null) {
            maybeResetTask(unfoldTaskAnimator, runningTaskInfo);
            unfoldTaskAnimator.onTaskVanished(runningTaskInfo);
            this.mAnimatorsByTaskId.remove(runningTaskInfo.taskId);
        }
    }
}
