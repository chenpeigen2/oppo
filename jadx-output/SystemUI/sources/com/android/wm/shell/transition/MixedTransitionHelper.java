package com.android.wm.shell.transition;

import android.annotation.NonNull;
import android.annotation.Nullable;
import android.os.IBinder;
import android.view.SurfaceControl;
import android.window.TransitionInfo;
import android.window.WindowContainerTransaction;
import com.android.internal.protolog.ProtoLogImpl_938057023;
import com.android.systemui.animation.DefaultTransitionHelper$$ExternalSyntheticOutline0;
import com.android.wm.shell.keyguard.KeyguardTransitionHandler;
import com.android.wm.shell.pinnedlayer.phone.PinnedLayerHandler;
import com.android.wm.shell.pip.PipTransitionController;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.TransitionUtil;
import com.android.wm.shell.shared.pip.PipFlags;
import com.android.wm.shell.splitscreen.SplitScreen;
import com.android.wm.shell.splitscreen.StageCoordinator;
import com.android.wm.shell.transition.DefaultMixedHandler;
import com.android.wm.shell.transition.Transitions;
import com.google.gson.Gson$$ExternalSyntheticBUOutline0;
import java.lang.invoke.VarHandle;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class MixedTransitionHelper {
    public static boolean animateEnterPipFromSplit(@NonNull DefaultMixedHandler.MixedTransition mixedTransition, @NonNull TransitionInfo transitionInfo, @NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceControl.Transaction transaction2, @NonNull Transitions.TransitionFinishCallback transitionFinishCallback, @NonNull Transitions transitions, @NonNull MixedTransitionHandler mixedTransitionHandler, @NonNull PipTransitionController pipTransitionController, @NonNull StageCoordinator stageCoordinator, @Nullable PinnedLayerHandler pinnedLayerHandler, boolean z) {
        SurfaceControl.Transaction transaction3;
        MixedTransitionHelper$$ExternalSyntheticLambda0 mixedTransitionHelper$$ExternalSyntheticLambda0;
        int i;
        int splitItemStage;
        MixedTransitionHelper$$ExternalSyntheticLambda0 mixedTransitionHelper$$ExternalSyntheticLambda02;
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, 3121430122282955888L, 0L, null);
        }
        TransitionInfo transitionInfoSubCopy = DefaultMixedHandler.subCopy(transitionInfo, 4, true);
        TransitionInfo.Change change = null;
        TransitionInfo.Change change2 = null;
        TransitionInfo.Change change3 = null;
        boolean z2 = false;
        for (int iM = DefaultTransitionHelper$$ExternalSyntheticOutline0.m(transitionInfo, 1); iM >= 0; iM--) {
            TransitionInfo.Change change4 = (TransitionInfo.Change) transitionInfo.getChanges().get(iM);
            if (pipTransitionController.isEnteringPip(change4, transitionInfo.getType())) {
                if (change2 != null) {
                    Gson$$ExternalSyntheticBUOutline0.m$1(transitionInfo, "More than 1 pip-entering changes in one transition? ");
                    return false;
                }
                transitionInfoSubCopy.getChanges().remove(iM);
                change2 = change4;
            } else if (change4.getTaskInfo() == null && change4.getParent() != null && change2 != null && change4.getParent().equals(change2.getContainer())) {
                transitionInfoSubCopy.getChanges().remove(iM);
                change3 = change4;
            } else if (isHomeOpening(change4)) {
                z2 = true;
            } else if (isWallpaper(change4)) {
                change = change4;
            }
        }
        if (change2 == null) {
            return false;
        }
        MixedTransitionHelper$$ExternalSyntheticLambda0 mixedTransitionHelper$$ExternalSyntheticLambda03 = new MixedTransitionHelper$$ExternalSyntheticLambda0();
        mixedTransitionHelper$$ExternalSyntheticLambda03.f$0 = mixedTransition;
        mixedTransitionHelper$$ExternalSyntheticLambda03.f$1 = z2;
        mixedTransitionHelper$$ExternalSyntheticLambda03.f$2 = stageCoordinator;
        mixedTransitionHelper$$ExternalSyntheticLambda03.f$3 = transitionFinishCallback;
        VarHandle.storeStoreFence();
        if (z2 || stageCoordinator.getSplitItemPosition(change2.getLastParent()) != -1) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
                ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, -1810151520396169018L, 0L, null);
            }
            mixedTransition.mInFlightSubAnimations = 2;
            if (change != null) {
                transaction.show(change.getLeash()).setAlpha(change.getLeash(), 1.0f);
            }
            SurfaceControl.Transaction transaction4 = new SurfaceControl.Transaction();
            if (stageCoordinator.isSplitScreenVisible() && !z) {
                int iM2 = DefaultTransitionHelper$$ExternalSyntheticOutline0.m(transitionInfo, 1);
                while (true) {
                    if (iM2 < 0) {
                        i = -1;
                        break;
                    }
                    TransitionInfo.Change change5 = (TransitionInfo.Change) transitionInfo.getChanges().get(iM2);
                    if (change5 != change2 && (splitItemStage = stageCoordinator.getSplitItemStage(change5.getLastParent())) != -1) {
                        i = splitItemStage;
                        break;
                    }
                    iM2--;
                }
                stageCoordinator.prepareDismissAnimation(i, 9, transitionInfoSubCopy, transaction4, transaction2);
            }
            int iM3 = DefaultTransitionHelper$$ExternalSyntheticOutline0.m(transitionInfoSubCopy, 1);
            while (true) {
                if (iM3 < 0) {
                    break;
                }
                if ((((TransitionInfo.Change) transitionInfoSubCopy.getChanges().get(iM3)).getFlags() & 67108864) != 0) {
                    transitionInfoSubCopy.getChanges().remove(iM3);
                    break;
                }
                iM3--;
            }
            pipTransitionController.setEnterAnimationType(1);
            if (PipFlags.isPip2ExperimentEnabled()) {
                TransitionInfo transitionInfoSubCopy2 = DefaultMixedHandler.subCopy(transitionInfo, 10, false);
                transitionInfoSubCopy2.getChanges().add(change2);
                if (change3 != null) {
                    transitionInfoSubCopy2.getChanges().add(change3);
                }
                if (pinnedLayerHandler == null || !pinnedLayerHandler.observes(mixedTransition.mTransition)) {
                    mixedTransitionHelper$$ExternalSyntheticLambda0 = mixedTransitionHelper$$ExternalSyntheticLambda03;
                } else {
                    mixedTransition.mInFlightSubAnimations++;
                    mixedTransitionHelper$$ExternalSyntheticLambda0 = mixedTransitionHelper$$ExternalSyntheticLambda03;
                    pinnedLayerHandler.startAnimation(mixedTransition.mTransition, removePinnedLayerTaskChangesFrom(pinnedLayerHandler, transitionInfo, mixedTransition.mTransition), transaction, transaction2, mixedTransitionHelper$$ExternalSyntheticLambda0);
                }
                transaction3 = transaction2;
                pipTransitionController.startAnimation(mixedTransition.mTransition, transitionInfoSubCopy2, transaction, transaction3, mixedTransitionHelper$$ExternalSyntheticLambda0);
            } else {
                transaction3 = transaction2;
                mixedTransitionHelper$$ExternalSyntheticLambda0 = mixedTransitionHelper$$ExternalSyntheticLambda03;
                pipTransitionController.startEnterAnimation(change2, transaction, transaction3, mixedTransitionHelper$$ExternalSyntheticLambda0);
            }
            mixedTransition.mLeftoversHandler = transitions.dispatchTransition(mixedTransition.mTransition, transitionInfoSubCopy, transaction4, transaction3, mixedTransitionHelper$$ExternalSyntheticLambda0, mixedTransitionHandler);
        } else {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
                ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, 7735013801377545332L, 0L, null);
            }
            mixedTransition.mInFlightSubAnimations = 1;
            if (pinnedLayerHandler == null || !pinnedLayerHandler.observes(mixedTransition.mTransition)) {
                mixedTransitionHelper$$ExternalSyntheticLambda02 = mixedTransitionHelper$$ExternalSyntheticLambda03;
            } else {
                mixedTransition.mInFlightSubAnimations++;
                mixedTransitionHelper$$ExternalSyntheticLambda02 = mixedTransitionHelper$$ExternalSyntheticLambda03;
                pinnedLayerHandler.startAnimation(mixedTransition.mTransition, transitionInfo, transaction, transaction2, mixedTransitionHelper$$ExternalSyntheticLambda02);
            }
            pipTransitionController.startAnimation(mixedTransition.mTransition, transitionInfo, transaction, transaction2, mixedTransitionHelper$$ExternalSyntheticLambda02);
        }
        return true;
    }

    public static boolean animateKeyguard(@NonNull DefaultMixedHandler.MixedTransition mixedTransition, @NonNull TransitionInfo transitionInfo, @NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceControl.Transaction transaction2, @NonNull Transitions.TransitionFinishCallback transitionFinishCallback, @NonNull KeyguardTransitionHandler keyguardTransitionHandler, PipTransitionController pipTransitionController) {
        if (mixedTransition.mFinishT == null) {
            mixedTransition.mFinishT = transaction2;
            mixedTransition.mFinishCB = transitionFinishCallback;
        }
        if (pipTransitionController != null) {
            pipTransitionController.syncPipSurfaceState(transitionInfo, transaction, transaction2);
        }
        return mixedTransition.startSubAnimation(keyguardTransitionHandler, transitionInfo, transaction, transaction2);
    }

    @Nullable
    public static TransitionInfo.Change getHomeChange(@NonNull TransitionInfo transitionInfo) {
        for (TransitionInfo.Change change : transitionInfo.getChanges()) {
            if (change.getTaskInfo() != null && change.getTaskInfo().getActivityType() == 2) {
                return change;
            }
        }
        return null;
    }

    @Nullable
    public static TransitionInfo.Change getPipReplacingChange(TransitionInfo transitionInfo, TransitionInfo.Change change, int i, int i2, @SplitScreen.StageType int i3) {
        if (i3 != 0) {
            i = i3 == 1 ? i2 : -1;
        }
        for (int iM = DefaultTransitionHelper$$ExternalSyntheticOutline0.m(transitionInfo, 1); iM >= 0; iM--) {
            TransitionInfo.Change change2 = (TransitionInfo.Change) transitionInfo.getChanges().get(iM);
            if (change2 != change && TransitionUtil.isOpeningMode(change2.getMode()) && change2.getTaskInfo() != null && change2.getTaskInfo().parentTaskId == i) {
                return change2;
            }
        }
        return null;
    }

    @SplitScreen.StageType
    public static int getTopSplitStageToKeep(@NonNull List<TransitionInfo.Change> list, @Nullable StageCoordinator stageCoordinator, @Nullable TransitionInfo.Change change) {
        int splitItemStage;
        if (stageCoordinator == null) {
            return -1;
        }
        for (int size = list.size() - 1; size >= 0; size--) {
            TransitionInfo.Change change2 = list.get(size);
            if (change2 != change && (splitItemStage = stageCoordinator.getSplitItemStage(change2.getLastParent())) != -1) {
                return splitItemStage;
            }
        }
        return -1;
    }

    private static boolean isHomeOpening(@NonNull TransitionInfo.Change change) {
        return change.getTaskInfo() != null && change.getTaskInfo().getActivityType() == 2;
    }

    private static boolean isWallpaper(@NonNull TransitionInfo.Change change) {
        return (change.getFlags() & 2) != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$animateEnterPipFromSplit$0(DefaultMixedHandler.MixedTransition mixedTransition, boolean z, StageCoordinator stageCoordinator, Transitions.TransitionFinishCallback transitionFinishCallback, WindowContainerTransaction windowContainerTransaction) {
        mixedTransition.mInFlightSubAnimations--;
        mixedTransition.joinFinishArgs(windowContainerTransaction);
        if (mixedTransition.mInFlightSubAnimations > 0) {
            return;
        }
        if (z) {
            stageCoordinator.onTransitionAnimationComplete();
        }
        transitionFinishCallback.onTransitionFinished(mixedTransition.mFinishWCT);
    }

    @NonNull
    public static TransitionInfo removePinnedLayerTaskChangesFrom(@NonNull PinnedLayerHandler pinnedLayerHandler, @NonNull TransitionInfo transitionInfo, @NonNull IBinder iBinder) {
        TransitionInfo transitionInfoSubCopy = DefaultMixedHandler.subCopy(transitionInfo, transitionInfo.getType(), false);
        for (int iM = DefaultTransitionHelper$$ExternalSyntheticOutline0.m(transitionInfo, 1); iM >= 0; iM--) {
            TransitionInfo.Change change = (TransitionInfo.Change) transitionInfo.getChanges().get(iM);
            if (pinnedLayerHandler.awaitsChangesFor(change.getTaskInfo(), iBinder)) {
                transitionInfo.getChanges().remove(iM);
                transitionInfoSubCopy.getChanges().add(change);
            }
        }
        return transitionInfoSubCopy;
    }
}
