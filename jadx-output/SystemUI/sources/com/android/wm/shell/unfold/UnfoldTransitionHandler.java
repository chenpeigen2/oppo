package com.android.wm.shell.unfold;

import android.animation.ValueAnimator;
import android.app.ActivityManager;
import android.os.Handler;
import android.os.IBinder;
import android.util.Slog;
import android.view.SurfaceControl;
import android.window.TransitionInfo;
import android.window.TransitionRequestInfo;
import android.window.WindowContainerTransaction;
import com.android.internal.protolog.ProtoLogImpl_938057023;
import com.android.wm.shell.bubbles.BubbleTaskUnfoldTransitionMerger;
import com.android.wm.shell.dagger.WMShellModule$$ExternalSyntheticLambda0;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.TransactionPool;
import com.android.wm.shell.shared.TransitionUtil;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.Transitions;
import com.android.wm.shell.unfold.ShellUnfoldProgressProvider;
import com.android.wm.shell.unfold.animation.FullscreenUnfoldTaskAnimator;
import com.android.wm.shell.unfold.animation.SplitTaskUnfoldAnimator;
import com.android.wm.shell.unfold.animation.UnfoldTaskAnimator;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class UnfoldTransitionHandler implements Transitions.TransitionHandler, ShellUnfoldProgressProvider.UnfoldListener {
    static final int FINISH_ANIMATION_TIMEOUT_MILLIS = 5000;
    private static final String TAG = "UnfoldTransitionHandler";
    private final Runnable mAnimationPlayingTimeoutRunnable;
    private final List<UnfoldTaskAnimator> mAnimators;
    private final Optional<BubbleTaskUnfoldTransitionMerger> mBubbleTaskUnfoldTransitionMerger;
    private final Executor mExecutor;
    private Transitions.TransitionFinishCallback mFinishCallback;
    private final Handler mHandler;
    private final TransactionPool mTransactionPool;
    private IBinder mTransition;
    private final Transitions mTransitions;
    private final ShellUnfoldProgressProvider mUnfoldProgressProvider;
    private boolean mAnimationFinished = false;
    private float mLastAnimationProgress = 0.0f;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes7.dex */
    @interface DefaultDisplayChange {
        public static final int DEFAULT_DISPLAY_FOLD = 2;
        public static final int DEFAULT_DISPLAY_NO_CHANGE = 0;
        public static final int DEFAULT_DISPLAY_UNFOLD = 1;
    }

    public UnfoldTransitionHandler(ShellInit shellInit, ShellUnfoldProgressProvider shellUnfoldProgressProvider, FullscreenUnfoldTaskAnimator fullscreenUnfoldTaskAnimator, Optional<SplitTaskUnfoldAnimator> optional, TransactionPool transactionPool, Executor executor, Handler handler, Transitions transitions, Optional<BubbleTaskUnfoldTransitionMerger> optional2) {
        ArrayList arrayList = new ArrayList();
        this.mAnimators = arrayList;
        UnfoldTransitionHandler$$ExternalSyntheticLambda0 unfoldTransitionHandler$$ExternalSyntheticLambda0 = new UnfoldTransitionHandler$$ExternalSyntheticLambda0(0);
        unfoldTransitionHandler$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mAnimationPlayingTimeoutRunnable = unfoldTransitionHandler$$ExternalSyntheticLambda0;
        this.mUnfoldProgressProvider = shellUnfoldProgressProvider;
        this.mTransitions = transitions;
        this.mTransactionPool = transactionPool;
        this.mExecutor = executor;
        this.mHandler = handler;
        this.mBubbleTaskUnfoldTransitionMerger = optional2;
        Objects.requireNonNull(arrayList);
        WMShellModule$$ExternalSyntheticLambda0 wMShellModule$$ExternalSyntheticLambda0 = new WMShellModule$$ExternalSyntheticLambda0();
        wMShellModule$$ExternalSyntheticLambda0.f$0 = arrayList;
        VarHandle.storeStoreFence();
        optional.ifPresent(wMShellModule$$ExternalSyntheticLambda0);
        arrayList.add(fullscreenUnfoldTaskAnimator);
        if (shellUnfoldProgressProvider != ShellUnfoldProgressProvider.NO_PROVIDER) {
            UnfoldTransitionHandler$$ExternalSyntheticLambda0 unfoldTransitionHandler$$ExternalSyntheticLambda02 = new UnfoldTransitionHandler$$ExternalSyntheticLambda0(1);
            unfoldTransitionHandler$$ExternalSyntheticLambda02.f$0 = this;
            VarHandle.storeStoreFence();
            shellInit.addInitCallback(unfoldTransitionHandler$$ExternalSyntheticLambda02, this);
        }
    }

    private void finishTransitionIfNeeded() {
        if (this.mFinishCallback == null) {
            return;
        }
        for (int i = 0; i < this.mAnimators.size(); i++) {
            UnfoldTaskAnimator unfoldTaskAnimator = this.mAnimators.get(i);
            unfoldTaskAnimator.clearTasks();
            unfoldTaskAnimator.stop();
        }
        this.mHandler.removeCallbacks(this.mAnimationPlayingTimeoutRunnable);
        this.mFinishCallback.onTransitionFinished(null);
        this.mFinishCallback = null;
        this.mTransition = null;
    }

    private int getDefaultDisplayChange(List<TransitionRequestInfo.DisplayChange> list) {
        TransitionRequestInfo.DisplayChange displayChange;
        if (list == null) {
            return 0;
        }
        int i = 0;
        while (true) {
            if (i >= list.size()) {
                displayChange = null;
                break;
            }
            displayChange = list.get(i);
            if (displayChange.getDisplayId() == 0) {
                break;
            }
            i++;
        }
        if (displayChange == null || !displayChange.isPhysicalDisplayChanged() || displayChange.getStartAbsBounds() == null || displayChange.getEndAbsBounds() == null) {
            return 0;
        }
        return displayChange.getEndAbsBounds().height() * displayChange.getEndAbsBounds().width() > displayChange.getStartAbsBounds().height() * displayChange.getStartAbsBounds().width() ? 1 : 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0() {
        Slog.wtf(TAG, "Timeout occurred when playing the unfold animation, force finishing the transition");
        finishTransitionIfNeeded();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$startAnimation$1(UnfoldTaskAnimator unfoldTaskAnimator, TransitionInfo.Change change) {
        if (change.getTaskInfo() != null && ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, 7505579051502744872L, 48L, String.valueOf(change.getTaskInfo()), String.valueOf(TransitionInfo.modeToString(change.getMode())), Boolean.valueOf(unfoldTaskAnimator.isApplicableTask(change.getTaskInfo())));
        }
        if (change.getTaskInfo() != null) {
            if ((change.getMode() == 6 || TransitionUtil.isOpeningType(change.getMode())) && unfoldTaskAnimator.isApplicableTask(change.getTaskInfo())) {
                unfoldTaskAnimator.onTaskAppeared(change.getTaskInfo(), change.getLeash());
            }
        }
    }

    private boolean tryMergeBubbleTaskTransition(TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2) {
        TransitionInfo transitionInfo2;
        SurfaceControl.Transaction transaction3;
        SurfaceControl.Transaction transaction4;
        int i = 0;
        while (i < transitionInfo.getChanges().size()) {
            TransitionInfo.Change change = (TransitionInfo.Change) transitionInfo.getChanges().get(i);
            ActivityManager.RunningTaskInfo taskInfo = change.getTaskInfo();
            if (taskInfo != null && taskInfo.configuration.windowConfiguration.isAlwaysOnTop()) {
                if (this.mBubbleTaskUnfoldTransitionMerger.isPresent()) {
                    transitionInfo2 = transitionInfo;
                    transaction3 = transaction;
                    transaction4 = transaction2;
                    if (!this.mBubbleTaskUnfoldTransitionMerger.get().mergeTaskWithUnfold(taskInfo, transitionInfo2, change, transaction3, transaction4)) {
                    }
                }
                return false;
            }
            transitionInfo2 = transitionInfo;
            transaction3 = transaction;
            transaction4 = transaction2;
            i++;
            transitionInfo = transitionInfo2;
            transaction = transaction3;
            transaction2 = transaction4;
        }
        return true;
    }

    private boolean tryMergeTaskFragmentClose(TransitionInfo transitionInfo, SurfaceControl.Transaction transaction) {
        boolean z = false;
        for (int i = 0; i < transitionInfo.getChanges().size(); i++) {
            TransitionInfo.Change change = (TransitionInfo.Change) transitionInfo.getChanges().get(i);
            boolean z2 = change.getMode() == 4 || change.getMode() == 2;
            if (change.getTaskFragmentToken() != null && z2) {
                transaction.hide(change.getLeash());
                z = true;
            }
        }
        return z;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public WindowContainerTransaction handleRequest(IBinder iBinder, TransitionRequestInfo transitionRequestInfo) {
        if (!shouldPlayUnfoldAnimation(transitionRequestInfo)) {
            return null;
        }
        this.mTransition = iBinder;
        return new WindowContainerTransaction();
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public void mergeAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, IBinder iBinder2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        if ((transitionInfo.getFlags() & 47360) != 0) {
            return;
        }
        int type = transitionInfo.getType();
        if (type != 2 ? (type == 6 || type == 1025) ? tryMergeBubbleTaskTransition(transitionInfo, transaction, transaction2) : false : tryMergeTaskFragmentClose(transitionInfo, transaction)) {
            transaction.apply();
            transitionFinishCallback.onTransitionFinished(null);
            if (getDefaultDisplayChange(transitionInfo) == 2) {
                finishTransitionIfNeeded();
            }
        }
    }

    @Override // com.android.wm.shell.unfold.ShellUnfoldProgressProvider.UnfoldListener
    public void onFoldStateChanged(boolean z) {
        if (z) {
            finishTransitionIfNeeded();
        }
    }

    public void onInit() {
        for (int i = 0; i < this.mAnimators.size(); i++) {
            this.mAnimators.get(i).init();
        }
        this.mTransitions.addHandler(this);
        this.mUnfoldProgressProvider.addListener(this.mExecutor, this);
    }

    @Override // com.android.wm.shell.unfold.ShellUnfoldProgressProvider.UnfoldListener
    public void onStateChangeFinished() {
        finishTransitionIfNeeded();
        this.mAnimationFinished = !(this.mLastAnimationProgress == 0.0f);
    }

    @Override // com.android.wm.shell.unfold.ShellUnfoldProgressProvider.UnfoldListener
    public void onStateChangeProgress(float f) {
        this.mLastAnimationProgress = f;
        if (this.mTransition == null) {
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

    public boolean shouldPlayUnfoldAnimation(TransitionRequestInfo transitionRequestInfo) {
        return ValueAnimator.areAnimatorsEnabled() && transitionRequestInfo.getType() == 6 && getDefaultDisplayChange(transitionRequestInfo.getDisplayChanges()) == 1;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public boolean startAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        if (iBinder != this.mTransition) {
            return false;
        }
        for (int i = 0; i < this.mAnimators.size(); i++) {
            UnfoldTaskAnimator unfoldTaskAnimator = this.mAnimators.get(i);
            unfoldTaskAnimator.clearTasks();
            List changes = transitionInfo.getChanges();
            UnfoldTransitionHandler$$ExternalSyntheticLambda2 unfoldTransitionHandler$$ExternalSyntheticLambda2 = new UnfoldTransitionHandler$$ExternalSyntheticLambda2();
            unfoldTransitionHandler$$ExternalSyntheticLambda2.f$0 = unfoldTaskAnimator;
            VarHandle.storeStoreFence();
            changes.forEach(unfoldTransitionHandler$$ExternalSyntheticLambda2);
            if (unfoldTaskAnimator.hasActiveTasks()) {
                unfoldTaskAnimator.prepareStartTransaction(transaction);
                unfoldTaskAnimator.prepareFinishTransaction(transaction2);
                unfoldTaskAnimator.start();
            }
        }
        transaction.apply();
        this.mFinishCallback = transitionFinishCallback;
        if (this.mAnimationFinished) {
            finishTransitionIfNeeded();
            return true;
        }
        this.mHandler.removeCallbacks(this.mAnimationPlayingTimeoutRunnable);
        this.mHandler.postDelayed(this.mAnimationPlayingTimeoutRunnable, 5000L);
        return true;
    }

    public boolean willHandleTransition() {
        return this.mTransition != null;
    }

    private int getDefaultDisplayChange(TransitionInfo transitionInfo) {
        for (int i = 0; i < transitionInfo.getChanges().size(); i++) {
            TransitionInfo.Change change = (TransitionInfo.Change) transitionInfo.getChanges().get(i);
            if ((change.getFlags() & 32) != 0 && change.getEndAbsBounds() != null && change.getStartAbsBounds() != null) {
                return change.getEndAbsBounds().height() * change.getEndAbsBounds().width() > change.getStartAbsBounds().height() * change.getStartAbsBounds().width() ? 1 : 2;
            }
        }
        return 0;
    }
}
