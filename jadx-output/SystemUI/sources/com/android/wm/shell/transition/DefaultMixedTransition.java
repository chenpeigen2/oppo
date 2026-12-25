package com.android.wm.shell.transition;

import android.annotation.NonNull;
import android.annotation.Nullable;
import android.os.IBinder;
import android.view.SurfaceControl;
import android.window.TransitionInfo;
import android.window.WindowContainerTransaction;
import com.android.internal.protolog.ProtoLogImpl_938057023;
import com.android.systemui.animation.DefaultTransitionHelper$$ExternalSyntheticOutline0;
import com.android.wm.shell.activityembedding.ActivityEmbeddingController;
import com.android.wm.shell.bubbles.BubbleHelper;
import com.android.wm.shell.bubbles.transitions.BubbleTransitions;
import com.android.wm.shell.desktopmode.DesktopTasksController;
import com.android.wm.shell.keyguard.KeyguardTransitionHandler;
import com.android.wm.shell.pinnedlayer.phone.PinnedLayerHandler;
import com.android.wm.shell.pip.PipTransitionController;
import com.android.wm.shell.pip.PipTransitionState$$ExternalSyntheticBUOutline0;
import com.android.wm.shell.pip2.phone.transition.PipTransitionUtils;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.bubbles.BubbleFlagHelper;
import com.android.wm.shell.shared.pip.PipFlags;
import com.android.wm.shell.splitscreen.StageCoordinator;
import com.android.wm.shell.transition.DefaultMixedHandler;
import com.android.wm.shell.transition.Transitions;
import com.android.wm.shell.unfold.UnfoldTransitionHandler;
import com.google.gson.Gson$$ExternalSyntheticBUOutline0;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.stream.Stream;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
class DefaultMixedTransition extends DefaultMixedHandler.MixedTransition {
    private final ActivityEmbeddingController mActivityEmbeddingController;
    private final BubbleHelper mBubbleHelper;

    @Nullable
    private final DesktopTasksController mDesktopTasksController;
    private final UnfoldTransitionHandler mUnfoldHandler;

    public DefaultMixedTransition(@DefaultMixedHandler.MixedTransition.MixedTransitionType int i, IBinder iBinder, Transitions transitions, MixedTransitionHandler mixedTransitionHandler, PipTransitionController pipTransitionController, StageCoordinator stageCoordinator, KeyguardTransitionHandler keyguardTransitionHandler, UnfoldTransitionHandler unfoldTransitionHandler, ActivityEmbeddingController activityEmbeddingController, @Nullable DesktopTasksController desktopTasksController, BubbleTransitions bubbleTransitions, BubbleHelper bubbleHelper, PinnedLayerHandler pinnedLayerHandler) {
        super(i, iBinder, transitions, mixedTransitionHandler, pipTransitionController, stageCoordinator, keyguardTransitionHandler, bubbleTransitions, bubbleHelper, pinnedLayerHandler);
        this.mUnfoldHandler = unfoldTransitionHandler;
        this.mActivityEmbeddingController = activityEmbeddingController;
        this.mDesktopTasksController = desktopTasksController;
        this.mBubbleHelper = bubbleHelper;
        if (i != 8) {
            return;
        }
        this.mLeftoversHandler = unfoldTransitionHandler;
    }

    public static boolean animateEnterBubbles(@NonNull IBinder iBinder, @NonNull TransitionInfo transitionInfo, @NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceControl.Transaction transaction2, @NonNull Transitions.TransitionFinishCallback transitionFinishCallback, @NonNull BubbleTransitions bubbleTransitions) {
        Transitions.TransitionHandler runningEnterTransition = bubbleTransitions.getRunningEnterTransition(iBinder);
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, -2391628651502356237L, 0L, String.valueOf(runningEnterTransition));
        }
        runningEnterTransition.startAnimation(iBinder, transitionInfo, transaction, transaction2, transitionFinishCallback);
        return true;
    }

    public static boolean animateEnterBubblesFromBubble(@NonNull IBinder iBinder, @NonNull TransitionInfo transitionInfo, @NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceControl.Transaction transaction2, @NonNull Transitions.TransitionFinishCallback transitionFinishCallback, @NonNull BubbleTransitions bubbleTransitions, @NonNull BubbleHelper bubbleHelper) {
        TransitionInfo.Change enterBubbleTask = bubbleHelper.getEnterBubbleTask(transitionInfo);
        if (enterBubbleTask == null) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
                ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, -4158587808787908483L, 0L, null);
            }
            if (bubbleTransitions.containsExpandedBubbledTaskNoLongerBubbled(transitionInfo) && ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[3]) {
                ProtoLogImpl_938057023.w(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, -3661598812740634947L, 0L, null);
            }
            return false;
        }
        DefaultMixedTransition$$ExternalSyntheticLambda4 defaultMixedTransition$$ExternalSyntheticLambda4 = new DefaultMixedTransition$$ExternalSyntheticLambda4();
        defaultMixedTransition$$ExternalSyntheticLambda4.f$0 = bubbleTransitions;
        defaultMixedTransition$$ExternalSyntheticLambda4.f$1 = iBinder;
        defaultMixedTransition$$ExternalSyntheticLambda4.f$2 = transitionInfo;
        defaultMixedTransition$$ExternalSyntheticLambda4.f$3 = transaction;
        defaultMixedTransition$$ExternalSyntheticLambda4.f$4 = transaction2;
        defaultMixedTransition$$ExternalSyntheticLambda4.f$5 = transitionFinishCallback;
        VarHandle.storeStoreFence();
        TransitionInfo.Change closingBubbleTask = bubbleHelper.getClosingBubbleTask(transitionInfo);
        if (closingBubbleTask == null) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
                ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, 2080605685737206740L, 0L, null);
            }
            bubbleTransitions.startExpandAndSelectBubbleForExistingTransition(iBinder, enterBubbleTask.getTaskInfo(), defaultMixedTransition$$ExternalSyntheticLambda4);
            return true;
        }
        if (closingBubbleTask.getMode() == 2 && enterBubbleTask.getMode() == 1) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
                ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, -8671306410548772968L, 0L, null);
            }
            bubbleTransitions.startTaskTrampolineBubbleLaunch(iBinder, enterBubbleTask.getTaskInfo(), closingBubbleTask.getTaskInfo(), defaultMixedTransition$$ExternalSyntheticLambda4);
            return true;
        }
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, 8933633817737116890L, 0L, null);
        }
        bubbleTransitions.startExpandAndSelectBubbleForExistingTransition(iBinder, enterBubbleTask.getTaskInfo(), defaultMixedTransition$$ExternalSyntheticLambda4);
        return true;
    }

    public static boolean animateEnterBubblesFromDesktop(@NonNull DefaultMixedHandler.MixedTransition mixedTransition, @NonNull IBinder iBinder, @NonNull TransitionInfo transitionInfo, @NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceControl.Transaction transaction2, @NonNull Transitions.TransitionFinishCallback transitionFinishCallback, @NonNull BubbleTransitions bubbleTransitions) {
        Transitions.TransitionHandler runningEnterTransition = bubbleTransitions.getRunningEnterTransition(iBinder);
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, -5324960472985683152L, 0L, String.valueOf(runningEnterTransition));
        }
        runningEnterTransition.startAnimation(iBinder, transitionInfo, transaction, transaction2, transitionFinishCallback);
        return true;
    }

    public static boolean animateEnterBubblesFromPip(@NonNull DefaultMixedHandler.MixedTransition mixedTransition, @NonNull IBinder iBinder, @NonNull TransitionInfo transitionInfo, @NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceControl.Transaction transaction2, @NonNull Transitions.TransitionFinishCallback transitionFinishCallback, @NonNull PipTransitionController pipTransitionController, @NonNull BubbleTransitions bubbleTransitions) {
        Transitions.TransitionHandler runningEnterTransition = bubbleTransitions.getRunningEnterTransition(iBinder);
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, 3460505686111631038L, 0L, String.valueOf(runningEnterTransition));
        }
        pipTransitionController.cleanUpState();
        runningEnterTransition.startAnimation(iBinder, transitionInfo, transaction, transaction2, transitionFinishCallback);
        return true;
    }

    public static boolean animateEnterBubblesFromSplit(@NonNull DefaultMixedHandler.MixedTransition mixedTransition, @NonNull IBinder iBinder, @NonNull TransitionInfo transitionInfo, @NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceControl.Transaction transaction2, @NonNull Transitions.TransitionFinishCallback transitionFinishCallback, @NonNull StageCoordinator stageCoordinator, @NonNull BubbleTransitions bubbleTransitions, @NonNull BubbleHelper bubbleHelper) {
        Transitions.TransitionHandler runningEnterTransition = bubbleTransitions.getRunningEnterTransition(iBinder);
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, -8780410168458726193L, 0L, String.valueOf(runningEnterTransition));
        }
        stageCoordinator.prepareDismissAnimation(MixedTransitionHelper.getTopSplitStageToKeep(transitionInfo.getChanges(), stageCoordinator, bubbleHelper.getEnterBubbleTask(transitionInfo)), 14, transitionInfo, transaction, transaction2);
        runningEnterTransition.startAnimation(iBinder, transitionInfo, transaction, transaction2, transitionFinishCallback);
        return true;
    }

    private boolean animateEnterPipFromActivityEmbedding(@NonNull TransitionInfo transitionInfo, @NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceControl.Transaction transaction2, @NonNull Transitions.TransitionFinishCallback transitionFinishCallback) {
        PinnedLayerHandler pinnedLayerHandler;
        int i = 0;
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, 5943843376640900060L, 1L, Long.valueOf(transitionInfo.getDebugId()));
        }
        TransitionInfo transitionInfoSubCopy = DefaultMixedHandler.subCopy(transitionInfo, 4, true);
        TransitionInfo.Change deferConfigActivityChange = null;
        TransitionInfo.Change change = null;
        for (int iM = DefaultTransitionHelper$$ExternalSyntheticOutline0.m(transitionInfo, 1); iM >= 0; iM--) {
            TransitionInfo.Change change2 = (TransitionInfo.Change) transitionInfo.getChanges().get(iM);
            if (this.mPipHandler.isEnteringPip(change2, transitionInfo.getType())) {
                if (change != null) {
                    Gson$$ExternalSyntheticBUOutline0.m$1(transitionInfo, "More than 1 pip-entering changes in one transition? ");
                    return false;
                }
                transitionInfoSubCopy.getChanges().remove(iM);
                change = change2;
            }
        }
        if (change != null) {
            deferConfigActivityChange = PipTransitionUtils.getDeferConfigActivityChange(transitionInfo, change.getContainer());
            transitionInfoSubCopy.getChanges().remove(deferConfigActivityChange);
        }
        DefaultMixedTransition$$ExternalSyntheticLambda2 defaultMixedTransition$$ExternalSyntheticLambda2 = new DefaultMixedTransition$$ExternalSyntheticLambda2(i);
        defaultMixedTransition$$ExternalSyntheticLambda2.f$0 = this;
        defaultMixedTransition$$ExternalSyntheticLambda2.f$1 = transitionFinishCallback;
        VarHandle.storeStoreFence();
        if (!this.mActivityEmbeddingController.shouldAnimate(transitionInfoSubCopy)) {
            return false;
        }
        if (change != null && deferConfigActivityChange == null) {
            this.mInFlightSubAnimations = 2;
            this.mPipHandler.startEnterAnimation(change, transaction.setLayer(change.getLeash(), Integer.MAX_VALUE), transaction2, defaultMixedTransition$$ExternalSyntheticLambda2);
        } else if (deferConfigActivityChange != null) {
            this.mInFlightSubAnimations = 2;
            TransitionInfo transitionInfoSubCopy2 = DefaultMixedHandler.subCopy(transitionInfo, 10, false);
            transitionInfoSubCopy2.getChanges().addAll(List.of(change, deferConfigActivityChange));
            this.mPipHandler.startAnimation(this.mTransition, transitionInfoSubCopy2, transaction.setLayer(change.getLeash(), Integer.MAX_VALUE), transaction2, defaultMixedTransition$$ExternalSyntheticLambda2);
        } else {
            this.mInFlightSubAnimations = 1;
        }
        if ((change != null || deferConfigActivityChange != null) && (pinnedLayerHandler = this.mPinnedLayerHandler) != null && pinnedLayerHandler.observes(this.mTransition)) {
            this.mInFlightSubAnimations++;
            this.mPinnedLayerHandler.startAnimation(this.mTransition, removePinnedLayerTaskChangesFrom(transitionInfo, this.mTransition), transaction, transaction2, defaultMixedTransition$$ExternalSyntheticLambda2);
        }
        this.mActivityEmbeddingController.startAnimation(this.mTransition, transitionInfoSubCopy, transaction, transaction2, defaultMixedTransition$$ExternalSyntheticLambda2);
        return true;
    }

    private boolean animateEnterPipWithPinnedDismiss(@NonNull IBinder iBinder, @NonNull TransitionInfo transitionInfo, @NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceControl.Transaction transaction2, @NonNull Transitions.TransitionFinishCallback transitionFinishCallback) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, -545385323140989505L, 1L, Long.valueOf(transitionInfo.getDebugId()));
        }
        DefaultMixedTransition$$ExternalSyntheticLambda2 defaultMixedTransition$$ExternalSyntheticLambda2 = new DefaultMixedTransition$$ExternalSyntheticLambda2(2);
        defaultMixedTransition$$ExternalSyntheticLambda2.f$0 = this;
        defaultMixedTransition$$ExternalSyntheticLambda2.f$1 = transitionFinishCallback;
        VarHandle.storeStoreFence();
        this.mInFlightSubAnimations = 2;
        TransitionInfo transitionInfoRemovePinnedLayerTaskChangesFrom = removePinnedLayerTaskChangesFrom(transitionInfo, iBinder);
        this.mPipHandler.startAnimation(iBinder, transitionInfo, transaction, transaction2, defaultMixedTransition$$ExternalSyntheticLambda2);
        this.mPinnedLayerHandler.startAnimation(iBinder, transitionInfoRemovePinnedLayerTaskChangesFrom, transaction, transaction2, defaultMixedTransition$$ExternalSyntheticLambda2);
        return true;
    }

    private boolean animateOpenInDesktop(@NonNull IBinder iBinder, @NonNull TransitionInfo transitionInfo, @NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceControl.Transaction transaction2, @NonNull Transitions.TransitionFinishCallback transitionFinishCallback) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, 8548083066899020117L, 0L, null);
        }
        int i = 1;
        TransitionInfo.Change change = null;
        for (int iM = DefaultTransitionHelper$$ExternalSyntheticOutline0.m(transitionInfo, 1); iM >= 0; iM--) {
            TransitionInfo.Change change2 = (TransitionInfo.Change) transitionInfo.getChanges().get(iM);
            if (this.mDesktopTasksController.isDesktopChange(this.mTransition, change2)) {
                if (change != null) {
                    Gson$$ExternalSyntheticBUOutline0.m$1(transitionInfo, "More than 1 desktop changes in one transition? ");
                    return false;
                }
                transitionInfo.getChanges().remove(iM);
                change = change2;
            }
        }
        DefaultMixedTransition$$ExternalSyntheticLambda2 defaultMixedTransition$$ExternalSyntheticLambda2 = new DefaultMixedTransition$$ExternalSyntheticLambda2(i);
        defaultMixedTransition$$ExternalSyntheticLambda2.f$0 = this;
        defaultMixedTransition$$ExternalSyntheticLambda2.f$1 = transitionFinishCallback;
        VarHandle.storeStoreFence();
        if (change == null) {
            Transitions.TransitionHandler transitionHandler = this.mLeftoversHandler;
            if (transitionHandler == null) {
                return false;
            }
            this.mInFlightSubAnimations = 1;
            return transitionHandler.startAnimation(this.mTransition, transitionInfo, transaction, transaction2, defaultMixedTransition$$ExternalSyntheticLambda2);
        }
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, 2941158815916571903L, 1L, Long.valueOf(transitionInfo.getDebugId()));
        }
        this.mInFlightSubAnimations = 2;
        this.mDesktopTasksController.animateDesktopChange(iBinder, change, transaction, transaction2, defaultMixedTransition$$ExternalSyntheticLambda2);
        this.mLeftoversHandler = this.mPlayer.dispatchTransition(this.mTransition, transitionInfo, transaction, transaction2, defaultMixedTransition$$ExternalSyntheticLambda2, this.mMixedHandler);
        return true;
    }

    private boolean animateOpenIntentWithRemoteAndPipOrDesktop(@NonNull IBinder iBinder, @NonNull TransitionInfo transitionInfo, @NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceControl.Transaction transaction2, @NonNull Transitions.TransitionFinishCallback transitionFinishCallback, @Nullable StageCoordinator stageCoordinator) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, 3729383924039431110L, 1L, Long.valueOf(transitionInfo.getDebugId()));
        }
        boolean zTryAnimateOpenIntentWithRemoteAndPipOrDesktop = tryAnimateOpenIntentWithRemoteAndPipOrDesktop(transitionInfo, transaction, transaction2, transitionFinishCallback, stageCoordinator);
        if (zTryAnimateOpenIntentWithRemoteAndPipOrDesktop && this.mHasRequestToRemote && this.mLeftoversHandler != this.mPlayer.getRemoteTransitionHandler()) {
            this.mPlayer.getRemoteTransitionHandler().onTransitionConsumed(iBinder, false, null);
        }
        return zTryAnimateOpenIntentWithRemoteAndPipOrDesktop;
    }

    private boolean animateUnfold(@NonNull IBinder iBinder, @NonNull TransitionInfo transitionInfo, @NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceControl.Transaction transaction2, @NonNull Transitions.TransitionFinishCallback transitionFinishCallback) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, -1296414416203729424L, 1L, Long.valueOf(transitionInfo.getDebugId()));
        }
        DefaultMixedTransition$$ExternalSyntheticLambda1 defaultMixedTransition$$ExternalSyntheticLambda1 = new DefaultMixedTransition$$ExternalSyntheticLambda1(1);
        defaultMixedTransition$$ExternalSyntheticLambda1.f$0 = this;
        defaultMixedTransition$$ExternalSyntheticLambda1.f$1 = iBinder;
        defaultMixedTransition$$ExternalSyntheticLambda1.f$2 = transitionFinishCallback;
        VarHandle.storeStoreFence();
        this.mInFlightSubAnimations = 1;
        PipTransitionController pipTransitionController = this.mPipHandler;
        if (pipTransitionController != null) {
            pipTransitionController.syncPipSurfaceState(transitionInfo, transaction, transaction2);
        }
        StageCoordinator stageCoordinator = this.mSplitHandler;
        if (stageCoordinator != null && stageCoordinator.isSplitActive()) {
            this.mSplitHandler.updateSurfaces(transaction);
        }
        return this.mUnfoldHandler.startAnimation(this.mTransition, transitionInfo, transaction, transaction2, defaultMixedTransition$$ExternalSyntheticLambda1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$animateEnterBubblesFromBubble$3(BubbleTransitions bubbleTransitions, IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback, Transitions.TransitionHandler transitionHandler) {
        Transitions.TransitionHandler runningEnterTransition = bubbleTransitions.getRunningEnterTransition(iBinder);
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, 7303238308178571548L, 0L, String.valueOf(runningEnterTransition));
        }
        runningEnterTransition.startAnimation(iBinder, transitionInfo, transaction, transaction2, transitionFinishCallback);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$animateEnterPipFromActivityEmbedding$0(Transitions.TransitionFinishCallback transitionFinishCallback, WindowContainerTransaction windowContainerTransaction) {
        this.mInFlightSubAnimations--;
        joinFinishArgs(windowContainerTransaction);
        if (this.mInFlightSubAnimations > 0) {
            return;
        }
        transitionFinishCallback.onTransitionFinished(this.mFinishWCT);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$animateEnterPipWithPinnedDismiss$6(Transitions.TransitionFinishCallback transitionFinishCallback, WindowContainerTransaction windowContainerTransaction) {
        int i = this.mInFlightSubAnimations - 1;
        this.mInFlightSubAnimations = i;
        if (i > 0) {
            return;
        }
        transitionFinishCallback.onTransitionFinished(windowContainerTransaction);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$animateOpenInDesktop$5(Transitions.TransitionFinishCallback transitionFinishCallback, WindowContainerTransaction windowContainerTransaction) {
        this.mInFlightSubAnimations--;
        joinFinishArgs(windowContainerTransaction);
        if (this.mInFlightSubAnimations > 0) {
            return;
        }
        transitionFinishCallback.onTransitionFinished(this.mFinishWCT);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$animateUnfold$4(IBinder iBinder, Transitions.TransitionFinishCallback transitionFinishCallback, WindowContainerTransaction windowContainerTransaction) {
        this.mBubbleTransitions.notifyUnfoldTransitionFinished(iBinder);
        int i = this.mInFlightSubAnimations - 1;
        this.mInFlightSubAnimations = i;
        if (i > 0) {
            return;
        }
        transitionFinishCallback.onTransitionFinished(windowContainerTransaction);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$tryAnimateOpenIntentWithRemoteAndPipOrDesktop$1(TransitionInfo transitionInfo, TransitionInfo.Change change) {
        return this.mPipHandler.isEnteringPip(change, transitionInfo.getType());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$tryAnimateOpenIntentWithRemoteAndPipOrDesktop$2(TransitionInfo transitionInfo, Transitions.TransitionFinishCallback transitionFinishCallback, WindowContainerTransaction windowContainerTransaction) {
        this.mInFlightSubAnimations--;
        joinFinishArgs(windowContainerTransaction);
        if (this.mInFlightSubAnimations <= 0) {
            transitionFinishCallback.onTransitionFinished(this.mFinishWCT);
        } else if (ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, -7716761274766573803L, 5L, Long.valueOf(transitionInfo.getDebugId()), Long.valueOf(this.mInFlightSubAnimations));
        }
    }

    private void mergeSplitToBubbleTransitionIfPossible(@NonNull IBinder iBinder, @NonNull TransitionInfo transitionInfo, @NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceControl.Transaction transaction2, @NonNull IBinder iBinder2, @NonNull Transitions.TransitionFinishCallback transitionFinishCallback) {
        Transitions.TransitionHandler runningEnterTransition;
        int topSplitStageToKeep;
        Transitions.TransitionHandler runningEnterTransition2 = this.mBubbleTransitions.getRunningEnterTransition(iBinder);
        if (runningEnterTransition2 != null) {
            runningEnterTransition2.mergeAnimation(iBinder, transitionInfo, transaction, transaction2, iBinder2, transitionFinishCallback);
        } else {
            if (transitionInfo.getType() != 1007 || (runningEnterTransition = this.mBubbleTransitions.getRunningEnterTransition(iBinder2)) == null || (topSplitStageToKeep = MixedTransitionHelper.getTopSplitStageToKeep(transitionInfo.getChanges(), this.mSplitHandler, null)) == -1) {
                return;
            }
            this.mSplitHandler.prepareDismissAnimation(topSplitStageToKeep, 14, transitionInfo, transaction, transaction2);
            runningEnterTransition.mergeAnimation(iBinder, transitionInfo, transaction, transaction2, iBinder2, transitionFinishCallback);
        }
    }

    @NonNull
    private TransitionInfo removePinnedLayerTaskChangesFrom(@NonNull TransitionInfo transitionInfo, @NonNull IBinder iBinder) {
        return MixedTransitionHelper.removePinnedLayerTaskChangesFrom(this.mPinnedLayerHandler, transitionInfo, iBinder);
    }

    @NonNull
    private TransitionInfo removePipChangesFrom(@NonNull TransitionInfo transitionInfo) {
        TransitionInfo transitionInfoSubCopy = DefaultMixedHandler.subCopy(transitionInfo, PipFlags.isPip2ExperimentEnabled() ? transitionInfo.getType() : 10, false);
        TransitionInfo.Change change = null;
        for (int iM = DefaultTransitionHelper$$ExternalSyntheticOutline0.m(transitionInfo, 1); iM >= 0; iM--) {
            TransitionInfo.Change change2 = (TransitionInfo.Change) transitionInfo.getChanges().get(iM);
            if (this.mPipHandler.isEnteringPip(change2, transitionInfo.getType())) {
                if (change != null) {
                    Gson$$ExternalSyntheticBUOutline0.m$1(transitionInfo, "More than 1 enter-pip changes in one transition? ");
                    return null;
                }
                transitionInfo.getChanges().remove(iM);
                transitionInfoSubCopy.getChanges().addFirst(change2);
                change = change2;
            } else if (PipFlags.isPip2ExperimentEnabled() && change2.getTaskInfo() != null && change2.getTaskInfo().getWindowingMode() == 2) {
                transitionInfo.getChanges().remove(iM);
                transitionInfoSubCopy.addChange(change2);
            } else if (change2.getTaskInfo() == null && change != null && change2.getParent() != null && change2.getParent().equals(change.getContainer())) {
                transitionInfoSubCopy.getChanges().addFirst((TransitionInfo.Change) transitionInfo.getChanges().remove(iM));
            }
        }
        return transitionInfoSubCopy;
    }

    private boolean tryAnimateOpenIntentWithRemoteAndPipOrDesktop(@NonNull TransitionInfo transitionInfo, @NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceControl.Transaction transaction2, @NonNull Transitions.TransitionFinishCallback transitionFinishCallback, @Nullable StageCoordinator stageCoordinator) {
        SurfaceControl.Transaction transaction3;
        Transitions.TransitionHandler transitionHandler;
        PinnedLayerHandler pinnedLayerHandler;
        int i = 0;
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, -4548418617625529791L, 0L, null);
        }
        if (stageCoordinator != null && stageCoordinator.transitionImpliesSplitToFullscreen(transitionInfo)) {
            stageCoordinator.dismissSplitInBackground(13);
        }
        TransitionInfo transitionInfoRemovePipChangesFrom = removePipChangesFrom(transitionInfo);
        boolean zIsEmpty = transitionInfoRemovePipChangesFrom.getChanges().isEmpty();
        Stream stream = transitionInfoRemovePipChangesFrom.getChanges().stream();
        DefaultMixedTransition$$ExternalSyntheticLambda0 defaultMixedTransition$$ExternalSyntheticLambda0 = new DefaultMixedTransition$$ExternalSyntheticLambda0();
        defaultMixedTransition$$ExternalSyntheticLambda0.f$0 = this;
        defaultMixedTransition$$ExternalSyntheticLambda0.f$1 = transitionInfo;
        VarHandle.storeStoreFence();
        TransitionInfo.Change change = (TransitionInfo.Change) stream.filter(defaultMixedTransition$$ExternalSyntheticLambda0).findFirst().orElse(null);
        TransitionInfo.Change change2 = null;
        for (int iM = DefaultTransitionHelper$$ExternalSyntheticOutline0.m(transitionInfo, 1); iM >= 0; iM--) {
            TransitionInfo.Change change3 = (TransitionInfo.Change) transitionInfo.getChanges().get(iM);
            DesktopTasksController desktopTasksController = this.mDesktopTasksController;
            if (desktopTasksController != null && desktopTasksController.isDesktopChange(this.mTransition, change3)) {
                if (change2 != null) {
                    Gson$$ExternalSyntheticBUOutline0.m$1(transitionInfo, "More than 1 desktop changes in one transition? ");
                    return false;
                }
                transitionInfo.getChanges().remove(iM);
                change2 = change3;
            }
        }
        DefaultMixedTransition$$ExternalSyntheticLambda1 defaultMixedTransition$$ExternalSyntheticLambda1 = new DefaultMixedTransition$$ExternalSyntheticLambda1(i);
        defaultMixedTransition$$ExternalSyntheticLambda1.f$0 = this;
        defaultMixedTransition$$ExternalSyntheticLambda1.f$1 = transitionInfo;
        defaultMixedTransition$$ExternalSyntheticLambda1.f$2 = transitionFinishCallback;
        VarHandle.storeStoreFence();
        if ((zIsEmpty && change2 == null) || (!zIsEmpty && change2 != null)) {
            int i2 = this.mLeftoversHandler != null ? 1 : 0;
            int i3 = (zIsEmpty || !PipFlags.isPip2ExperimentEnabled() || (pinnedLayerHandler = this.mPinnedLayerHandler) == null || !pinnedLayerHandler.observes(this.mTransition)) ? 0 : 1;
            this.mInFlightSubAnimations = i2 + i3;
            if (i3 != 0) {
                this.mPinnedLayerHandler.startAnimation(this.mTransition, removePinnedLayerTaskChangesFrom(transitionInfo, this.mTransition), transaction, transaction2, defaultMixedTransition$$ExternalSyntheticLambda1);
            }
            if (i2 != 0) {
                return this.mLeftoversHandler.startAnimation(this.mTransition, transitionInfo, transaction, transaction2, defaultMixedTransition$$ExternalSyntheticLambda1);
            }
            return false;
        }
        if (zIsEmpty || change2 != null) {
            if (!zIsEmpty || change2 == null) {
                Path$$ExternalSyntheticBUOutline0.m$1("All PIP and Immersive combinations should've been handled");
                return false;
            }
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
                ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, 3431072179921369533L, 1L, Long.valueOf(transitionInfo.getDebugId()));
            }
            this.mInFlightSubAnimations = 2;
            this.mDesktopTasksController.animateDesktopChange(this.mTransition, change2, new SurfaceControl.Transaction(), transaction2, defaultMixedTransition$$ExternalSyntheticLambda1);
            Transitions.TransitionHandler transitionHandler2 = this.mLeftoversHandler;
            if (transitionHandler2 != null && transitionHandler2.startAnimation(this.mTransition, transitionInfo, transaction, transaction2, defaultMixedTransition$$ExternalSyntheticLambda1)) {
                return true;
            }
            this.mLeftoversHandler = this.mPlayer.dispatchTransition(this.mTransition, transitionInfo, transaction, transaction2, defaultMixedTransition$$ExternalSyntheticLambda1, this.mMixedHandler);
            return true;
        }
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, 2748168339669728004L, 1L, Long.valueOf(transitionInfo.getDebugId()));
        }
        this.mInFlightSubAnimations = 2;
        SurfaceControl.Transaction transaction4 = new SurfaceControl.Transaction();
        this.mPipHandler.setMergeFinishTransition(false);
        if (!PipFlags.isPip2ExperimentEnabled()) {
            if (change != null) {
                transaction3 = transaction2;
                this.mPipHandler.startEnterAnimation(change, transaction4, transaction3, defaultMixedTransition$$ExternalSyntheticLambda1);
            }
            this.mPipHandler.setMergeFinishTransition(true);
            transitionHandler = this.mLeftoversHandler;
            if (transitionHandler == null && transitionHandler != this.mPipHandler && transitionHandler.startAnimation(this.mTransition, transitionInfo, transaction, transaction3, defaultMixedTransition$$ExternalSyntheticLambda1)) {
                return true;
            }
            this.mLeftoversHandler = this.mPlayer.dispatchTransition(this.mTransition, transitionInfo, transaction, transaction2, defaultMixedTransition$$ExternalSyntheticLambda1, this.mMixedHandler);
            return true;
        }
        PinnedLayerHandler pinnedLayerHandler2 = this.mPinnedLayerHandler;
        if (pinnedLayerHandler2 != null && pinnedLayerHandler2.observes(this.mTransition)) {
            this.mInFlightSubAnimations++;
            this.mPinnedLayerHandler.startAnimation(this.mTransition, removePinnedLayerTaskChangesFrom(transitionInfo, this.mTransition), transaction, transaction2, defaultMixedTransition$$ExternalSyntheticLambda1);
        }
        boolean zStartAnimation = this.mPipHandler.startAnimation(this.mTransition, transitionInfoRemovePipChangesFrom, transaction, transaction2, defaultMixedTransition$$ExternalSyntheticLambda1);
        defaultMixedTransition$$ExternalSyntheticLambda1 = defaultMixedTransition$$ExternalSyntheticLambda1;
        if (!zStartAnimation) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
                ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, 7057217607100283163L, 1L, Long.valueOf(transitionInfo.getDebugId()));
            }
            this.mInFlightSubAnimations--;
        }
        transaction3 = transaction2;
        this.mPipHandler.setMergeFinishTransition(true);
        transitionHandler = this.mLeftoversHandler;
        if (transitionHandler == null) {
        }
        this.mLeftoversHandler = this.mPlayer.dispatchTransition(this.mTransition, transitionInfo, transaction, transaction2, defaultMixedTransition$$ExternalSyntheticLambda1, this.mMixedHandler);
        return true;
    }

    @Override // com.android.wm.shell.transition.DefaultMixedHandler.MixedTransition
    public void mergeAnimation(@NonNull IBinder iBinder, @NonNull TransitionInfo transitionInfo, @NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceControl.Transaction transaction2, @NonNull IBinder iBinder2, @NonNull Transitions.TransitionFinishCallback transitionFinishCallback) {
        switch (this.mType) {
            case 1:
                if (this.mAnimType == 1 && this.mSplitHandler.end()) {
                    this.mPipHandler.end();
                    Transitions.TransitionHandler transitionHandler = this.mLeftoversHandler;
                    if (transitionHandler != null) {
                        transitionHandler.mergeAnimation(iBinder, transitionInfo, transaction, transaction2, iBinder2, transitionFinishCallback);
                        break;
                    }
                }
                break;
            case 2:
            case 11:
            case 12:
                break;
            case 3:
                this.mPipHandler.end();
                Transitions.TransitionHandler transitionHandler2 = this.mLeftoversHandler;
                if (transitionHandler2 != null) {
                    transitionHandler2.mergeAnimation(iBinder, transitionInfo, transaction, transaction2, iBinder2, transitionFinishCallback);
                    break;
                }
                break;
            case 4:
            case 6:
            case 7:
            case 10:
            default:
                PipTransitionState$$ExternalSyntheticBUOutline0.m(this.mType, "Playing a default mixed transition with unknown or illegal type: ");
                break;
            case 5:
                this.mKeyguardHandler.mergeAnimation(iBinder, transitionInfo, transaction, transaction2, iBinder2, transitionFinishCallback);
                break;
            case 8:
                this.mUnfoldHandler.mergeAnimation(iBinder, transitionInfo, transaction, transaction2, iBinder2, transitionFinishCallback);
                break;
            case 9:
                this.mPipHandler.end();
                this.mActivityEmbeddingController.mergeAnimation(iBinder, transitionInfo, transaction, transaction2, iBinder2, transitionFinishCallback);
                break;
            case 13:
                if (!BubbleFlagHelper.isBubbleTransitionPlannerEnabled()) {
                    mergeSplitToBubbleTransitionIfPossible(iBinder, transitionInfo, transaction, transaction2, iBinder2, transitionFinishCallback);
                    break;
                }
                break;
            case 14:
            case 15:
            case 16:
            case 17:
                Transitions.TransitionHandler runningEnterTransition = this.mBubbleTransitions.getRunningEnterTransition(iBinder);
                if (runningEnterTransition != null) {
                    runningEnterTransition.mergeAnimation(iBinder, transitionInfo, transaction, transaction2, iBinder2, transitionFinishCallback);
                    break;
                }
                break;
            case 18:
                this.mPipHandler.end();
                this.mPinnedLayerHandler.mergeAnimation(iBinder, transitionInfo, transaction, transaction2, iBinder2, transitionFinishCallback);
                break;
        }
    }

    @Override // com.android.wm.shell.transition.DefaultMixedHandler.MixedTransition
    public void onTransitionConsumed(@NonNull IBinder iBinder, boolean z, @Nullable SurfaceControl.Transaction transaction) {
        int i = this.mType;
        if (i == 1) {
            this.mPipHandler.onTransitionConsumed(iBinder, z, transaction);
        } else if (i == 3) {
            this.mLeftoversHandler.onTransitionConsumed(iBinder, z, transaction);
        } else if (i == 5) {
            this.mKeyguardHandler.onTransitionConsumed(iBinder, z, transaction);
        } else if (i == 8) {
            this.mBubbleTransitions.notifyUnfoldTransitionFinished(iBinder);
            this.mUnfoldHandler.onTransitionConsumed(iBinder, z, transaction);
        } else if (i != 9) {
            switch (i) {
                case 13:
                case 14:
                case 15:
                case 16:
                case 17:
                    Transitions.TransitionHandler runningEnterTransition = this.mBubbleTransitions.getRunningEnterTransition(iBinder);
                    if (runningEnterTransition != null) {
                        if (ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
                            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, -7964970104831591562L, 3L, Boolean.valueOf(z));
                        }
                        runningEnterTransition.onTransitionConsumed(iBinder, z, transaction);
                        break;
                    }
                    break;
                case 18:
                    this.mPipHandler.onTransitionConsumed(iBinder, z, transaction);
                    break;
            }
        } else {
            this.mPipHandler.onTransitionConsumed(iBinder, z, transaction);
            this.mActivityEmbeddingController.onTransitionConsumed(iBinder, z, transaction);
        }
        if (this.mHasRequestToRemote) {
            this.mPlayer.getRemoteTransitionHandler().onTransitionConsumed(iBinder, z, transaction);
        }
    }

    @Override // com.android.wm.shell.transition.DefaultMixedHandler.MixedTransition
    public boolean startAnimation(@NonNull IBinder iBinder, @NonNull TransitionInfo transitionInfo, @NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceControl.Transaction transaction2, @NonNull Transitions.TransitionFinishCallback transitionFinishCallback) {
        int i = this.mType;
        if (i == 1) {
            return MixedTransitionHelper.animateEnterPipFromSplit(this, transitionInfo, transaction, transaction2, transitionFinishCallback, this.mPlayer, this.mMixedHandler, this.mPipHandler, this.mSplitHandler, this.mPinnedLayerHandler, false);
        }
        if (i != 2) {
            if (i == 3) {
                return animateOpenIntentWithRemoteAndPipOrDesktop(iBinder, transitionInfo, transaction, transaction2, transitionFinishCallback, this.mSplitHandler);
            }
            if (i == 5) {
                return MixedTransitionHelper.animateKeyguard(this, transitionInfo, transaction, transaction2, transitionFinishCallback, this.mKeyguardHandler, this.mPipHandler);
            }
            switch (i) {
                case 8:
                    return animateUnfold(iBinder, transitionInfo, transaction, transaction2, transitionFinishCallback);
                case 9:
                    return animateEnterPipFromActivityEmbedding(transitionInfo, transaction, transaction2, transitionFinishCallback);
                case 10:
                    return MixedTransitionHelper.animateEnterPipFromSplit(this, transitionInfo, transaction, transaction2, transitionFinishCallback, this.mPlayer, this.mMixedHandler, this.mPipHandler, this.mSplitHandler, this.mPinnedLayerHandler, true);
                case 11:
                    break;
                case 12:
                    return animateOpenInDesktop(iBinder, transitionInfo, transaction, transaction2, transitionFinishCallback);
                case 13:
                    return !BubbleFlagHelper.isBubbleTransitionPlannerEnabled() && animateEnterBubbles(iBinder, transitionInfo, transaction, transaction2, transitionFinishCallback, this.mBubbleTransitions);
                case 14:
                    return animateEnterBubblesFromSplit(this, iBinder, transitionInfo, transaction, transaction2, transitionFinishCallback, this.mSplitHandler, this.mBubbleTransitions, this.mBubbleHelper);
                case 15:
                    return animateEnterBubblesFromPip(this, iBinder, transitionInfo, transaction, transaction2, transitionFinishCallback, this.mPipHandler, this.mBubbleTransitions);
                case 16:
                    return animateEnterBubblesFromBubble(iBinder, transitionInfo, transaction, transaction2, transitionFinishCallback, this.mBubbleTransitions, this.mBubbleHelper);
                case 17:
                    return animateEnterBubblesFromDesktop(this, iBinder, transitionInfo, transaction, transaction2, transitionFinishCallback, this.mBubbleTransitions);
                case 18:
                    return animateEnterPipWithPinnedDismiss(iBinder, transitionInfo, transaction, transaction2, transitionFinishCallback);
                default:
                    PipTransitionState$$ExternalSyntheticBUOutline0.m(this.mType, "Starting default mixed animation with unknown or illegal type: ");
                    return false;
            }
        }
        return false;
    }
}
