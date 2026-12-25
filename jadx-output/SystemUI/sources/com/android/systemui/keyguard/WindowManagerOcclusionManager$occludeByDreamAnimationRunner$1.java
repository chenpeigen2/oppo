package com.android.systemui.keyguard;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.app.ActivityManager;
import android.os.RemoteException;
import android.util.Log;
import android.view.IRemoteAnimationFinishedCallback;
import android.view.IRemoteAnimationRunner;
import android.view.RemoteAnimationTarget;
import android.view.SyncRtSurfaceTransactionApplier;
import com.android.app.animation.Interpolators;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.keyguard.KeyguardViewController;
import com.android.systemui.keyguard.WindowManagerOcclusionManager;
import com.android.systemui.keyguard.domain.interactor.KeyguardOcclusionInteractor;
import com.android.systemui.keyguard.ui.viewmodel.LockscreenToDreamingTransitionViewModel;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class WindowManagerOcclusionManager$occludeByDreamAnimationRunner$1 extends IRemoteAnimationRunner.Stub {
    final /* synthetic */ Executor $executor;
    private ValueAnimator occludeByDreamAnimator;
    final /* synthetic */ WindowManagerOcclusionManager this$0;

    public WindowManagerOcclusionManager$occludeByDreamAnimationRunner$1(WindowManagerOcclusionManager windowManagerOcclusionManager, Executor executor) {
        this.this$0 = windowManagerOcclusionManager;
        this.$executor = executor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void finishAnimation(IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback, int i) {
        try {
            try {
                iRemoteAnimationFinishedCallback.onAnimationFinished();
            } catch (RemoteException e) {
                Log.e(WindowManagerOcclusionManager.Companion.getTAG(), "Failed to call onAnimationFinished", e);
            }
        } finally {
            this.this$0.getInteractionJankMonitor().end(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startDreamFadeInAnimation(RemoteAnimationTarget remoteAnimationTarget, SyncRtSurfaceTransactionApplier syncRtSurfaceTransactionApplier, final Function0 function0) {
        ValueAnimator valueAnimator = this.occludeByDreamAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(LockscreenToDreamingTransitionViewModel.DREAMING_ANIMATION_DURATION_MS);
        valueAnimatorOfFloat.setInterpolator(Interpolators.LINEAR);
        WindowManagerOcclusionManager$occludeByDreamAnimationRunner$1$startDreamFadeInAnimation$animator$1$1 windowManagerOcclusionManager$occludeByDreamAnimationRunner$1$startDreamFadeInAnimation$animator$1$1 = new WindowManagerOcclusionManager$occludeByDreamAnimationRunner$1$startDreamFadeInAnimation$animator$1$1();
        windowManagerOcclusionManager$occludeByDreamAnimationRunner$1$startDreamFadeInAnimation$animator$1$1.$target = remoteAnimationTarget;
        windowManagerOcclusionManager$occludeByDreamAnimationRunner$1$startDreamFadeInAnimation$animator$1$1.$applier = syncRtSurfaceTransactionApplier;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(windowManagerOcclusionManager$occludeByDreamAnimationRunner$1$startDreamFadeInAnimation$animator$1$1);
        valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.android.systemui.keyguard.WindowManagerOcclusionManager$occludeByDreamAnimationRunner$1$startDreamFadeInAnimation$animator$1$2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                function0.invoke();
                this.occludeByDreamAnimator = null;
            }
        });
        this.occludeByDreamAnimator = valueAnimatorOfFloat;
        valueAnimatorOfFloat.start();
    }

    public void onAnimationCancelled() {
        Log.d(WindowManagerOcclusionManager.Companion.getTAG(), "occludeByDreamAnimationRunner#onAnimationCancelled");
        Executor mainExecutor = this.this$0.getContext().getMainExecutor();
        WindowManagerOcclusionManager$unoccludeAnimationRunner$1$onAnimationCancelled$1 windowManagerOcclusionManager$unoccludeAnimationRunner$1$onAnimationCancelled$1 = new WindowManagerOcclusionManager$unoccludeAnimationRunner$1$onAnimationCancelled$1(1);
        windowManagerOcclusionManager$unoccludeAnimationRunner$1$onAnimationCancelled$1.this$0 = this;
        VarHandle.storeStoreFence();
        mainExecutor.execute(windowManagerOcclusionManager$unoccludeAnimationRunner$1$onAnimationCancelled$1);
        this.this$0.getInteractionJankMonitor().cancel(64);
    }

    public void onAnimationStart(int i, RemoteAnimationTarget[] remoteAnimationTargetArr, RemoteAnimationTarget[] remoteAnimationTargetArr2, RemoteAnimationTarget[] remoteAnimationTargetArr3, IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback) {
        WindowManagerOcclusionManager.Companion companion = WindowManagerOcclusionManager.Companion;
        Log.d(companion.getTAG(), "occludeByDreamAnimationRunner#onAnimationStart");
        this.this$0.getInteractionJankMonitor().begin(InteractionJankMonitor.Configuration.Builder.withView(64, ((KeyguardViewController) this.this$0.keyguardViewController.get()).getViewRootImpl().getView()).setTag("OCCLUDE_BY_DREAM"));
        RemoteAnimationTarget remoteAnimationTarget = (RemoteAnimationTarget) ArraysKt___ArraysKt.firstOrNull(remoteAnimationTargetArr);
        ActivityManager.RunningTaskInfo runningTaskInfo = remoteAnimationTarget != null ? remoteAnimationTarget.taskInfo : null;
        boolean z = false;
        if (runningTaskInfo != null && runningTaskInfo.topActivityType == 5) {
            z = true;
        }
        if (remoteAnimationTarget == null || !z) {
            Log.w(companion.getTAG(), "Animation skipped: target is null or not a Dream.");
            finishAnimation(iRemoteAnimationFinishedCallback, 64);
            return;
        }
        KeyguardOcclusionInteractor keyguardOcclusionInteractor = this.this$0.getKeyguardOcclusionInteractor();
        runningTaskInfo.getClass();
        keyguardOcclusionInteractor.setOccludedFromRemoteAnimation(true, runningTaskInfo);
        Executor executor = this.$executor;
        WindowManagerOcclusionManager windowManagerOcclusionManager = this.this$0;
        WindowManagerOcclusionManager$occludeByDreamAnimationRunner$1$onAnimationStart$1 windowManagerOcclusionManager$occludeByDreamAnimationRunner$1$onAnimationStart$1 = new WindowManagerOcclusionManager$occludeByDreamAnimationRunner$1$onAnimationStart$1();
        windowManagerOcclusionManager$occludeByDreamAnimationRunner$1$onAnimationStart$1.$target = remoteAnimationTarget;
        windowManagerOcclusionManager$occludeByDreamAnimationRunner$1$onAnimationStart$1.this$0 = this;
        windowManagerOcclusionManager$occludeByDreamAnimationRunner$1$onAnimationStart$1.$finishedCallback = iRemoteAnimationFinishedCallback;
        windowManagerOcclusionManager$occludeByDreamAnimationRunner$1$onAnimationStart$1.this$1 = windowManagerOcclusionManager;
        VarHandle.storeStoreFence();
        executor.execute(windowManagerOcclusionManager$occludeByDreamAnimationRunner$1$onAnimationStart$1);
    }
}
