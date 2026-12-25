package com.android.wm.shell.pip2.phone.transition;

import android.annotation.NonNull;
import android.annotation.Nullable;
import android.app.ActivityManager;
import android.content.Context;
import android.graphics.Rect;
import android.os.IBinder;
import android.view.SurfaceControl;
import android.window.TransitionInfo;
import android.window.TransitionRequestInfo;
import android.window.WindowContainerTransaction;
import com.android.internal.annotations.VisibleForTesting;
import com.android.wm.shell.common.pip.PipBoundsState;
import com.android.wm.shell.common.pip.PipDisplayLayoutState;
import com.android.wm.shell.pip2.PipSurfaceTransactionHelper;
import com.android.wm.shell.pip2.animation.PipAlphaAnimator;
import com.android.wm.shell.pip2.phone.PipInteractionHandler;
import com.android.wm.shell.pip2.phone.PipTransitionState;
import com.android.wm.shell.shared.TransitionUtil;
import com.android.wm.shell.transition.Transitions;
import com.oplus.flexibletask.utils.FlexibleUtils;
import com.oplus.pip.util.LogUtil;
import com.oplus.pip2.OplusPipShellExt;
import java.lang.invoke.VarHandle;
import java.util.stream.Stream;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class PipRemoveHandler implements Transitions.TransitionHandler, PipDisplayLayoutState.DisplayIdListener {
    private static final String TAG = "PipRemoveHandler";
    private Context mContext;
    private boolean mPendingRemoveWithFadeout;
    private PipAlphaAnimatorSupplier mPipAlphaAnimatorSupplier = new PipRemoveHandler$$ExternalSyntheticLambda1();
    private final PipBoundsState mPipBoundsState;

    @NonNull
    private final PipInteractionHandler mPipInteractionHandler;
    private final PipTransitionState mPipTransitionState;

    @Nullable
    private IBinder mRemoveTransition;

    @NonNull
    private final PipSurfaceTransactionHelper mSurfaceTransactionHelper;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @VisibleForTesting
    /* loaded from: classes4.dex */
    interface PipAlphaAnimatorSupplier {
        PipAlphaAnimator get(Context context, PipSurfaceTransactionHelper pipSurfaceTransactionHelper, SurfaceControl surfaceControl, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, int i);
    }

    public PipRemoveHandler(Context context, @NonNull PipSurfaceTransactionHelper pipSurfaceTransactionHelper, PipBoundsState pipBoundsState, PipTransitionState pipTransitionState, PipInteractionHandler pipInteractionHandler) {
        this.mContext = context;
        this.mSurfaceTransactionHelper = pipSurfaceTransactionHelper;
        this.mPipBoundsState = pipBoundsState;
        this.mPipTransitionState = pipTransitionState;
        this.mPipInteractionHandler = pipInteractionHandler;
    }

    private boolean isPipClosing(@NonNull TransitionInfo transitionInfo) {
        if (this.mPipTransitionState.getPipTaskToken() == null) {
            return false;
        }
        TransitionInfo.Change change = transitionInfo.getChange(this.mPipTransitionState.getPipTaskToken());
        Stream stream = transitionInfo.getChanges().stream();
        PipRemoveHandler$$ExternalSyntheticLambda3 pipRemoveHandler$$ExternalSyntheticLambda3 = new PipRemoveHandler$$ExternalSyntheticLambda3();
        pipRemoveHandler$$ExternalSyntheticLambda3.f$0 = this;
        VarHandle.storeStoreFence();
        TransitionInfo.Change change2 = (TransitionInfo.Change) stream.filter(pipRemoveHandler$$ExternalSyntheticLambda3).findFirst().orElse(null);
        return (change != null && change.getMode() == 2) || (change2 != null && change2.getMode() == 2);
    }

    private boolean isRemovePipTransition(@NonNull TransitionInfo transitionInfo) {
        TransitionInfo.Change change;
        ActivityManager.RunningTaskInfo taskInfo;
        if (this.mPipTransitionState.getPipTaskToken() == null || (change = transitionInfo.getChange(this.mPipTransitionState.getPipTaskToken())) == null) {
            return false;
        }
        boolean z = transitionInfo.getType() == 4 && change.getMode() == 4;
        if (z && (taskInfo = change.getTaskInfo()) != null && taskInfo.getWindowingMode() == 2) {
            LogUtil.logD(TAG, "skip remove: incidental TO_BACK while still PINNED, task=" + taskInfo);
            z = false;
        }
        return z || isPipClosing(transitionInfo) || (transitionInfo.getType() == 1003 && change.getMode() == 4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$isPipClosing$2(TransitionInfo.Change change) {
        return change.getTaskInfo() == null && change.getParent() != null && change.getParent() == this.mPipTransitionState.getPipTaskToken();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startRemoveAnimation$1(Runnable runnable) {
        this.mPipInteractionHandler.end();
        runnable.run();
    }

    private boolean startRemoveAnimation(@NonNull TransitionInfo transitionInfo, @NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceControl.Transaction transaction2, @NonNull Runnable runnable) {
        TransitionInfo.Change changeByToken = PipTransitionUtils.getChangeByToken(transitionInfo, this.mPipTransitionState.getPipTaskToken());
        if (changeByToken == null) {
            if (LogUtil.DEBUG) {
                LogUtil.logD(TAG, "skip startRemoveAnimation: no matching PiP task change, preserving state, transitionId=" + transitionInfo.getDebugId() + ", pipTaskToken=" + this.mPipTransitionState.getPipTaskToken() + ", pipState=" + this.mPipTransitionState);
            }
            return false;
        }
        this.mPipTransitionState.setState(8);
        if (isPipClosing(transitionInfo)) {
            this.mPipBoundsState.setLastPipComponentName(null);
            OplusPipShellExt oplusPipShellExt = OplusPipShellExt.getInstance();
            oplusPipShellExt.mCachedUserPipBounds.setEmpty();
            oplusPipShellExt.mCachedUserPipRotation = -1;
            oplusPipShellExt.mCachedUserPipComponent = null;
        }
        this.mPipInteractionHandler.begin(changeByToken.getLeash(), 3);
        Rect startAbsBounds = changeByToken.getStartAbsBounds();
        transaction.setWindowCrop(changeByToken.getLeash(), startAbsBounds.width(), startAbsBounds.height());
        transaction2.setAlpha(changeByToken.getLeash(), 0.0f);
        if (!this.mPendingRemoveWithFadeout) {
            transaction.setAlpha(changeByToken.getLeash(), 0.0f);
            transaction.apply();
            this.mPipInteractionHandler.end();
            FlexibleUtils.setFrameRateIfNeed(this.mPipTransitionState.getPinnedTaskLeash(), false);
            runnable.run();
            return true;
        }
        this.mPendingRemoveWithFadeout = false;
        PipAlphaAnimator pipAlphaAnimator = this.mPipAlphaAnimatorSupplier.get(this.mContext, this.mSurfaceTransactionHelper, changeByToken.getLeash(), transaction, transaction2, 1);
        PipRemoveHandler$$ExternalSyntheticLambda2 pipRemoveHandler$$ExternalSyntheticLambda2 = new PipRemoveHandler$$ExternalSyntheticLambda2();
        pipRemoveHandler$$ExternalSyntheticLambda2.f$0 = this;
        pipRemoveHandler$$ExternalSyntheticLambda2.f$1 = runnable;
        VarHandle.storeStoreFence();
        pipAlphaAnimator.setAnimationEndCallback(pipRemoveHandler$$ExternalSyntheticLambda2);
        pipAlphaAnimator.start();
        return true;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public WindowContainerTransaction handleRequest(@NonNull IBinder iBinder, @NonNull TransitionRequestInfo transitionRequestInfo) {
        ActivityManager.RunningTaskInfo triggerTask = transitionRequestInfo.getTriggerTask();
        if (triggerTask == null || !TransitionUtil.isClosingType(transitionRequestInfo.getType()) || !triggerTask.getToken().equals(this.mPipTransitionState.getPipTaskToken())) {
            return null;
        }
        this.mRemoveTransition = iBinder;
        return new WindowContainerTransaction();
    }

    public boolean isRemoveTransition(@NonNull IBinder iBinder) {
        return this.mRemoveTransition == iBinder;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public void mergeAnimation(@NonNull IBinder iBinder, @NonNull TransitionInfo transitionInfo, @NonNull SurfaceControl.Transaction transaction, @NonNull IBinder iBinder2, @NonNull Transitions.TransitionFinishCallback transitionFinishCallback) {
    }

    @Override // com.android.wm.shell.common.pip.PipDisplayLayoutState.DisplayIdListener
    public void onDisplayIdChanged(Context context) {
        this.mContext = context;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public void onTransitionConsumed(@NonNull IBinder iBinder, boolean z, SurfaceControl.Transaction transaction) {
        this.mPipTransitionState.setState(isRemoveTransition(iBinder) ? 9 : 0);
        this.mRemoveTransition = null;
        this.mPendingRemoveWithFadeout = false;
    }

    public void setPendingRemoveWithFadeout(boolean z) {
        this.mPendingRemoveWithFadeout = z;
    }

    @VisibleForTesting
    public void setPipAlphaAnimatorSupplier(@NonNull PipAlphaAnimatorSupplier pipAlphaAnimatorSupplier) {
        this.mPipAlphaAnimatorSupplier = pipAlphaAnimatorSupplier;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public boolean startAnimation(@NonNull IBinder iBinder, @NonNull TransitionInfo transitionInfo, @NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceControl.Transaction transaction2, @NonNull Transitions.TransitionFinishCallback transitionFinishCallback) {
        if (iBinder != this.mRemoveTransition && !isRemovePipTransition(transitionInfo)) {
            return false;
        }
        this.mRemoveTransition = null;
        PipRemoveHandler$$ExternalSyntheticLambda0 pipRemoveHandler$$ExternalSyntheticLambda0 = new PipRemoveHandler$$ExternalSyntheticLambda0();
        pipRemoveHandler$$ExternalSyntheticLambda0.f$0 = transitionFinishCallback;
        VarHandle.storeStoreFence();
        return startRemoveAnimation(transitionInfo, transaction, transaction2, pipRemoveHandler$$ExternalSyntheticLambda0);
    }
}
