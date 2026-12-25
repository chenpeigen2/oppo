package com.android.wm.shell.transition;

import android.annotation.NonNull;
import android.annotation.Nullable;
import android.os.IBinder;
import android.view.SurfaceControl;
import android.window.TransitionInfo;
import android.window.WindowContainerTransaction;
import com.android.internal.protolog.ProtoLogImpl_938057023;
import com.android.systemui.animation.DefaultTransitionHelper$$ExternalSyntheticOutline0;
import com.android.wm.shell.bubbles.BubbleHelper;
import com.android.wm.shell.bubbles.transitions.BubbleTransitions;
import com.android.wm.shell.desktopmode.DesktopTasksController;
import com.android.wm.shell.keyguard.KeyguardTransitionHandler;
import com.android.wm.shell.pinnedlayer.phone.PinnedLayerHandler;
import com.android.wm.shell.pip.PipTransitionController;
import com.android.wm.shell.pip.PipTransitionState$$ExternalSyntheticBUOutline0;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.recents.RecentsTransitionHandler;
import com.android.wm.shell.splitscreen.StageCoordinator;
import com.android.wm.shell.transition.DefaultMixedHandler;
import com.android.wm.shell.transition.Transitions;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
class RecentsMixedTransition extends DefaultMixedHandler.MixedTransition {

    @Nullable
    private final Integer mActiveDeskIdOnStart;
    private boolean mAnimateRecentsDuringSplit;
    private final DesktopTasksController mDesktopTasksController;
    private final RecentsTransitionHandler mRecentsHandler;

    public RecentsMixedTransition(@DefaultMixedHandler.MixedTransition.MixedTransitionType int i, IBinder iBinder, Transitions transitions, MixedTransitionHandler mixedTransitionHandler, PipTransitionController pipTransitionController, StageCoordinator stageCoordinator, KeyguardTransitionHandler keyguardTransitionHandler, RecentsTransitionHandler recentsTransitionHandler, DesktopTasksController desktopTasksController, BubbleTransitions bubbleTransitions, BubbleHelper bubbleHelper, PinnedLayerHandler pinnedLayerHandler, int i2) {
        super(i, iBinder, transitions, mixedTransitionHandler, pipTransitionController, stageCoordinator, keyguardTransitionHandler, bubbleTransitions, bubbleHelper, pinnedLayerHandler);
        this.mAnimateRecentsDuringSplit = false;
        this.mRecentsHandler = recentsTransitionHandler;
        this.mDesktopTasksController = desktopTasksController;
        this.mLeftoversHandler = recentsTransitionHandler;
        this.mActiveDeskIdOnStart = this.mType == 7 ? desktopTasksController.getActiveDeskId(i2) : null;
    }

    private boolean animateRecentsDuringDesktop(@NonNull TransitionInfo transitionInfo, @NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceControl.Transaction transaction2, @NonNull Transitions.TransitionFinishCallback transitionFinishCallback) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, -4327489982751689646L, 1L, Long.valueOf(transitionInfo.getDebugId()));
        }
        if (this.mInfo == null) {
            this.mInfo = transitionInfo;
            this.mFinishT = transaction2;
            this.mFinishCB = transitionFinishCallback;
        }
        RecentsMixedTransition$$ExternalSyntheticLambda0 recentsMixedTransition$$ExternalSyntheticLambda0 = new RecentsMixedTransition$$ExternalSyntheticLambda0();
        recentsMixedTransition$$ExternalSyntheticLambda0.f$0 = this;
        recentsMixedTransition$$ExternalSyntheticLambda0.f$1 = transitionFinishCallback;
        VarHandle.storeStoreFence();
        this.mInFlightSubAnimations++;
        if (!this.mRecentsHandler.startAnimation(this.mTransition, transitionInfo, transaction, transaction2, recentsMixedTransition$$ExternalSyntheticLambda0)) {
            this.mInFlightSubAnimations--;
            return false;
        }
        DesktopTasksController desktopTasksController = this.mDesktopTasksController;
        if (desktopTasksController == null) {
            return false;
        }
        desktopTasksController.syncSurfaceState(transitionInfo, transaction2);
        return true;
    }

    private boolean animateRecentsDuringKeyguard(@NonNull TransitionInfo transitionInfo, @NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceControl.Transaction transaction2, @NonNull Transitions.TransitionFinishCallback transitionFinishCallback) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, -7297861622461350897L, 1L, Long.valueOf(transitionInfo.getDebugId()));
        }
        if (!this.mKeyguardHandler.isKeyguardShowing() || this.mKeyguardHandler.isKeyguardAnimating()) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[3]) {
                ProtoLogImpl_938057023.w(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, -5448931542140636427L, 1L, Long.valueOf(transitionInfo.getDebugId()));
            }
            return false;
        }
        if (this.mInfo == null) {
            this.mInfo = transitionInfo;
            this.mFinishT = transaction2;
            this.mFinishCB = transitionFinishCallback;
        }
        return startSubAnimation(this.mRecentsHandler, transitionInfo, transaction, transaction2);
    }

    private boolean animateRecentsDuringSplit(@NonNull TransitionInfo transitionInfo, @NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceControl.Transaction transaction2, @NonNull Transitions.TransitionFinishCallback transitionFinishCallback) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, -7057538322415863605L, 1L, Long.valueOf(transitionInfo.getDebugId()));
        }
        for (int iM = DefaultTransitionHelper$$ExternalSyntheticOutline0.m(transitionInfo, 1); iM >= 0; iM--) {
            TransitionInfo.Change change = (TransitionInfo.Change) transitionInfo.getChanges().get(iM);
            if (this.mPipHandler.isEnteringPip(change, transitionInfo.getType()) && this.mSplitHandler.getSplitItemPosition(change.getLastParent()) != -1) {
                return MixedTransitionHelper.animateEnterPipFromSplit(this, transitionInfo, transaction, transaction2, transitionFinishCallback, this.mPlayer, this.mMixedHandler, this.mPipHandler, this.mSplitHandler, this.mPinnedLayerHandler, false);
            }
        }
        RecentsMixedTransition$$ExternalSyntheticLambda1 recentsMixedTransition$$ExternalSyntheticLambda1 = new RecentsMixedTransition$$ExternalSyntheticLambda1();
        recentsMixedTransition$$ExternalSyntheticLambda1.f$0 = this;
        recentsMixedTransition$$ExternalSyntheticLambda1.f$1 = transaction2;
        recentsMixedTransition$$ExternalSyntheticLambda1.f$2 = transitionFinishCallback;
        VarHandle.storeStoreFence();
        this.mInFlightSubAnimations = 1;
        this.mSplitHandler.onRecentsInSplitAnimationStart(transitionInfo);
        boolean zStartAnimation = this.mLeftoversHandler.startAnimation(this.mTransition, transitionInfo, transaction, transaction2, recentsMixedTransition$$ExternalSyntheticLambda1);
        if (!zStartAnimation) {
            this.mSplitHandler.onRecentsInSplitAnimationCanceled(this.mInfo);
        }
        return zStartAnimation;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$animateRecentsDuringDesktop$0(Transitions.TransitionFinishCallback transitionFinishCallback, WindowContainerTransaction windowContainerTransaction) {
        int i = this.mInFlightSubAnimations - 1;
        this.mInFlightSubAnimations = i;
        if (i == 0) {
            transitionFinishCallback.onTransitionFinished(windowContainerTransaction);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$animateRecentsDuringSplit$1(SurfaceControl.Transaction transaction, Transitions.TransitionFinishCallback transitionFinishCallback, WindowContainerTransaction windowContainerTransaction) {
        this.mInFlightSubAnimations = 0;
        this.mAnimateRecentsDuringSplit = true;
        if (windowContainerTransaction == null) {
            windowContainerTransaction = new WindowContainerTransaction();
        }
        if (this.mAnimType == 2) {
            this.mSplitHandler.onRecentsPairToPairAnimationFinish(windowContainerTransaction);
        } else if (this.mRecentsHandler != this.mLeftoversHandler) {
            StageCoordinator stageCoordinator = this.mSplitHandler;
            stageCoordinator.onRecentsInSplitAnimationFinishing(stageCoordinator.wctIsReorderingSplitToTop(windowContainerTransaction), windowContainerTransaction, transaction, this.mInfo);
        }
        this.mSplitHandler.onTransitionAnimationComplete();
        transitionFinishCallback.onTransitionFinished(windowContainerTransaction);
        this.mAnimateRecentsDuringSplit = false;
    }

    public boolean isAnimateRecentsDuringSplit() {
        return this.mAnimateRecentsDuringSplit;
    }

    @Override // com.android.wm.shell.transition.DefaultMixedHandler.MixedTransition
    public void mergeAnimation(@NonNull IBinder iBinder, @NonNull TransitionInfo transitionInfo, @NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceControl.Transaction transaction2, @NonNull IBinder iBinder2, @NonNull Transitions.TransitionFinishCallback transitionFinishCallback) {
        int i = this.mType;
        if (i == 4) {
            if (this.mSplitHandler.isPendingEnter(iBinder)) {
                this.mAnimType = 2;
            }
            this.mLeftoversHandler.mergeAnimation(iBinder, transitionInfo, transaction, transaction2, iBinder2, transitionFinishCallback);
        } else {
            if (i != 6) {
                if (i == 7) {
                    this.mLeftoversHandler.mergeAnimation(iBinder, transitionInfo, transaction, transaction2, iBinder2, transitionFinishCallback);
                    return;
                } else {
                    PipTransitionState$$ExternalSyntheticBUOutline0.m(this.mType, "Playing a Recents mixed transition with unknown or illegal type: ");
                    return;
                }
            }
            if ((transitionInfo.getFlags() & 8192) != 0) {
                DefaultMixedHandler.handoverTransitionLeashes(this.mInfo, transitionInfo, transaction, transaction2);
                if (MixedTransitionHelper.animateKeyguard(this, transitionInfo, transaction, transaction2, this.mFinishCB, this.mKeyguardHandler, this.mPipHandler)) {
                    transitionFinishCallback.onTransitionFinished(null);
                }
            }
            this.mLeftoversHandler.mergeAnimation(iBinder, transitionInfo, transaction, transaction2, iBinder2, transitionFinishCallback);
        }
    }

    public void onAnimateRecentsDuringDesktopFinishing(boolean z, @NonNull WindowContainerTransaction windowContainerTransaction) {
        this.mDesktopTasksController.onRecentsInDesktopAnimationFinishing(this.mTransition, windowContainerTransaction, z, this.mActiveDeskIdOnStart);
    }

    public void onAnimateRecentsDuringSplitFinishing(boolean z, @NonNull WindowContainerTransaction windowContainerTransaction, @NonNull SurfaceControl.Transaction transaction) {
        if (this.mAnimType != 2) {
            this.mSplitHandler.onRecentsInSplitAnimationFinishing(z, windowContainerTransaction, transaction, this.mInfo);
        }
    }

    @Override // com.android.wm.shell.transition.DefaultMixedHandler.MixedTransition
    public void onTransitionConsumed(@NonNull IBinder iBinder, boolean z, @Nullable SurfaceControl.Transaction transaction) {
        int i = this.mType;
        if (i == 4 || i == 6 || i == 7) {
            this.mLeftoversHandler.onTransitionConsumed(iBinder, z, transaction);
        }
        if (this.mHasRequestToRemote) {
            this.mPlayer.getRemoteTransitionHandler().onTransitionConsumed(iBinder, z, transaction);
        }
    }

    @Override // com.android.wm.shell.transition.DefaultMixedHandler.MixedTransition
    public boolean startAnimation(@NonNull IBinder iBinder, @NonNull TransitionInfo transitionInfo, @NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceControl.Transaction transaction2, @NonNull Transitions.TransitionFinishCallback transitionFinishCallback) {
        int i = this.mType;
        if (i == 4) {
            return animateRecentsDuringSplit(transitionInfo, transaction, transaction2, transitionFinishCallback);
        }
        if (i == 6) {
            return animateRecentsDuringKeyguard(transitionInfo, transaction, transaction2, transitionFinishCallback);
        }
        if (i == 7) {
            return animateRecentsDuringDesktop(transitionInfo, transaction, transaction2, transitionFinishCallback);
        }
        PipTransitionState$$ExternalSyntheticBUOutline0.m(this.mType, "Starting Recents mixed animation with unknown or illegal type: ");
        return false;
    }
}
