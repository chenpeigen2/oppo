package com.android.wm.shell.transition;

import android.annotation.NonNull;
import android.annotation.Nullable;
import android.app.ActivityManager;
import android.app.PendingIntent;
import android.app.TaskInfo;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.ArrayMap;
import android.util.Log;
import android.view.SurfaceControl;
import android.window.RemoteTransition;
import android.window.TransitionInfo;
import android.window.TransitionRequestInfo;
import android.window.WindowContainerToken;
import android.window.WindowContainerTransaction;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.protolog.ProtoLogImpl_938057023;
import com.android.systemui.animation.DefaultTransitionHelper$$ExternalSyntheticOutline0;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.activityembedding.ActivityEmbeddingController;
import com.android.wm.shell.bubbles.BubbleHelper;
import com.android.wm.shell.bubbles.transitions.BubbleTransitions;
import com.android.wm.shell.common.ComponentUtils;
import com.android.wm.shell.desktopmode.DesktopTasksController;
import com.android.wm.shell.desktopmode.NormalAppLayerHandler;
import com.android.wm.shell.desktopmode.desktoptaskshandlers.DesktopTasksTransitionHandler;
import com.android.wm.shell.flexibletask.FlexibleTaskTransitionUtils;
import com.android.wm.shell.keyguard.KeyguardTransitionHandler;
import com.android.wm.shell.pinnedlayer.phone.PinnedLayerHandler;
import com.android.wm.shell.pip.PipTransitionController;
import com.android.wm.shell.pip2.phone.PipScheduler;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.recents.RecentsTransitionHandler;
import com.android.wm.shell.shared.TransitionUtil;
import com.android.wm.shell.shared.bubbles.BubbleFlagHelper;
import com.android.wm.shell.shared.pip.PipFlags;
import com.android.wm.shell.splitscreen.SplitScreenController;
import com.android.wm.shell.splitscreen.StageCoordinator;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.Transitions;
import com.android.wm.shell.unfold.UnfoldTransitionHandler;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class DefaultMixedHandler implements MixedTransitionHandler, RecentsTransitionHandler.RecentsMixedHandler {

    @VisibleForTesting
    final ArrayList<MixedTransition> mActiveTransitions = new ArrayList<>();
    private ActivityEmbeddingController mActivityEmbeddingController;
    private BubbleHelper mBubbleHelper;
    private BubbleTransitions mBubbleTransitions;
    private DesktopTasksController mDesktopTasksController;
    private DesktopTasksTransitionHandler mDesktopTasksTransitionHandler;
    private final KeyguardTransitionHandler mKeyguardHandler;

    @Nullable
    private NormalAppLayerHandler mNormalAppLayerHandler;

    @Nullable
    private PinnedLayerHandler mPinnedLayerHandler;
    private PipTransitionController mPipHandler;

    @Nullable
    private PipScheduler mPipScheduler;
    private final Transitions mPlayer;
    private RecentsTransitionHandler mRecentsHandler;

    @Nullable
    private StageCoordinator mSplitHandler;
    private UnfoldTransitionHandler mUnfoldHandler;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    abstract class MixedTransition {
        static final int ANIM_TYPE_DEFAULT = 0;
        static final int ANIM_TYPE_GOING_HOME = 1;
        static final int ANIM_TYPE_PAIR_TO_PAIR = 2;
        static final int TYPE_DISPLAY_AND_SPLIT_CHANGE = 2;
        static final int TYPE_ENTER_PIP_FROM_ACTIVITY_EMBEDDING = 9;
        static final int TYPE_ENTER_PIP_FROM_SPLIT = 1;
        static final int TYPE_ENTER_PIP_REPLACE_FROM_SPLIT = 10;
        static final int TYPE_ENTER_PIP_WITH_DISPLAY_CHANGE = 11;
        static final int TYPE_ENTER_PIP_WITH_PINNED_LAYER_DISMISS = 18;
        static final int TYPE_KEYGUARD = 5;
        static final int TYPE_LAUNCH_OR_CONVERT_DESKTOP_TASK_TO_BUBBLE = 17;
        static final int TYPE_LAUNCH_OR_CONVERT_PIP_TASK_TO_BUBBLE = 15;
        static final int TYPE_LAUNCH_OR_CONVERT_SPLIT_TASK_TO_BUBBLE = 14;
        static final int TYPE_LAUNCH_OR_CONVERT_TO_BUBBLE = 13;
        static final int TYPE_LAUNCH_OR_CONVERT_TO_BUBBLE_FROM_EXISTING_BUBBLE = 16;
        static final int TYPE_OPEN_IN_DESKTOP = 12;
        static final int TYPE_OPTIONS_REMOTE_AND_PIP_OR_DESKTOP_CHANGE = 3;
        static final int TYPE_RECENTS_DURING_DESKTOP = 7;
        static final int TYPE_RECENTS_DURING_KEYGUARD = 6;
        static final int TYPE_RECENTS_DURING_SPLIT = 4;
        static final int TYPE_UNFOLD = 8;
        protected final BubbleHelper mBubbleHelper;
        protected final BubbleTransitions mBubbleTransitions;
        boolean mHasRequestToRemote;
        protected final KeyguardTransitionHandler mKeyguardHandler;
        protected final MixedTransitionHandler mMixedHandler;

        @Nullable
        protected final PinnedLayerHandler mPinnedLayerHandler;
        protected final PipTransitionController mPipHandler;
        protected final Transitions mPlayer;
        protected final StageCoordinator mSplitHandler;
        final IBinder mTransition;

        @MixedTransitionType
        final int mType;

        @SubAnimationType
        int mAnimType = 0;
        Transitions.TransitionHandler mLeftoversHandler = null;
        TransitionInfo mInfo = null;
        WindowContainerTransaction mFinishWCT = null;
        SurfaceControl.Transaction mFinishT = null;
        Transitions.TransitionFinishCallback mFinishCB = null;
        int mInFlightSubAnimations = 0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        @Retention(RetentionPolicy.RUNTIME)
        /* loaded from: classes7.dex */
        public @interface MixedTransitionType {
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes7.dex */
        public @interface SubAnimationType {
        }

        public MixedTransition(@MixedTransitionType int i, IBinder iBinder, Transitions transitions, MixedTransitionHandler mixedTransitionHandler, PipTransitionController pipTransitionController, StageCoordinator stageCoordinator, KeyguardTransitionHandler keyguardTransitionHandler, BubbleTransitions bubbleTransitions, BubbleHelper bubbleHelper, PinnedLayerHandler pinnedLayerHandler) {
            this.mType = i;
            this.mTransition = iBinder;
            this.mPlayer = transitions;
            this.mMixedHandler = mixedTransitionHandler;
            this.mPipHandler = pipTransitionController;
            this.mSplitHandler = stageCoordinator;
            this.mKeyguardHandler = keyguardTransitionHandler;
            this.mBubbleTransitions = bubbleTransitions;
            this.mBubbleHelper = bubbleHelper;
            this.mPinnedLayerHandler = pinnedLayerHandler;
        }

        public static boolean isAppBubbleTypeTransition(@MixedTransitionType int i) {
            return i == 13 || i == 14 || i == 15 || i == 16 || i == 17;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: onSubAnimationFinished, reason: merged with bridge method [inline-methods] */
        public void lambda$startSubAnimation$0(TransitionInfo transitionInfo, WindowContainerTransaction windowContainerTransaction) {
            this.mInFlightSubAnimations--;
            if (this.mInfo != null && ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, -1915658714613334671L, 21L, Long.valueOf(r0.getDebugId()), Long.valueOf(transitionInfo.getDebugId()), Long.valueOf(this.mInFlightSubAnimations));
            }
            joinFinishArgs(windowContainerTransaction);
            if (this.mInFlightSubAnimations == 0) {
                this.mFinishCB.onTransitionFinished(this.mFinishWCT);
            }
        }

        public boolean canAnimateTransition(@NonNull IBinder iBinder, @NonNull TransitionInfo transitionInfo) {
            if (!BubbleFlagHelper.enableRootTaskForBubble()) {
                return true;
            }
            if (isAppBubbleTypeTransition(this.mType)) {
                return this.mBubbleTransitions.canAnimateTransition(iBinder, transitionInfo);
            }
            List openingAppBubbleChangeIndexes = DefaultMixedHandler.getOpeningAppBubbleChangeIndexes(this.mBubbleHelper, transitionInfo);
            return openingAppBubbleChangeIndexes.isEmpty() || openingAppBubbleChangeIndexes.size() != transitionInfo.getChanges().size();
        }

        public void joinFinishArgs(WindowContainerTransaction windowContainerTransaction) {
            if (windowContainerTransaction != null) {
                WindowContainerTransaction windowContainerTransaction2 = this.mFinishWCT;
                if (windowContainerTransaction2 == null) {
                    this.mFinishWCT = windowContainerTransaction;
                } else {
                    windowContainerTransaction2.merge(windowContainerTransaction, true);
                }
            }
        }

        public abstract void mergeAnimation(@NonNull IBinder iBinder, @NonNull TransitionInfo transitionInfo, @NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceControl.Transaction transaction2, @NonNull IBinder iBinder2, @NonNull Transitions.TransitionFinishCallback transitionFinishCallback);

        public abstract void onTransitionConsumed(@NonNull IBinder iBinder, boolean z, @Nullable SurfaceControl.Transaction transaction);

        public abstract boolean startAnimation(@NonNull IBinder iBinder, @NonNull TransitionInfo transitionInfo, @NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceControl.Transaction transaction2, @NonNull Transitions.TransitionFinishCallback transitionFinishCallback);

        public boolean startSubAnimation(Transitions.TransitionHandler transitionHandler, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2) {
            int i = 1;
            if (this.mInfo != null && ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, 2342603963533375943L, 5L, Long.valueOf(r0.getDebugId()), Long.valueOf(transitionInfo.getDebugId()));
            }
            this.mInFlightSubAnimations++;
            IBinder iBinder = this.mTransition;
            DefaultMixedHandler$$ExternalSyntheticLambda2 defaultMixedHandler$$ExternalSyntheticLambda2 = new DefaultMixedHandler$$ExternalSyntheticLambda2(i);
            defaultMixedHandler$$ExternalSyntheticLambda2.f$0 = this;
            defaultMixedHandler$$ExternalSyntheticLambda2.f$1 = transitionInfo;
            VarHandle.storeStoreFence();
            if (transitionHandler.startAnimation(iBinder, transitionInfo, transaction, transaction2, defaultMixedHandler$$ExternalSyntheticLambda2)) {
                return true;
            }
            this.mInFlightSubAnimations--;
            return false;
        }
    }

    public DefaultMixedHandler(@NonNull ShellInit shellInit, @NonNull Transitions transitions, Optional<SplitScreenController> optional, @Nullable PipTransitionController pipTransitionController, @Nullable Optional<PipScheduler> optional2, @Nullable NormalAppLayerHandler normalAppLayerHandler, @Nullable PinnedLayerHandler pinnedLayerHandler, Optional<RecentsTransitionHandler> optional3, KeyguardTransitionHandler keyguardTransitionHandler, Optional<DesktopTasksController> optional4, DesktopTasksTransitionHandler desktopTasksTransitionHandler, Optional<UnfoldTransitionHandler> optional5, Optional<ActivityEmbeddingController> optional6, BubbleTransitions bubbleTransitions, BubbleHelper bubbleHelper) {
        this.mPlayer = transitions;
        this.mKeyguardHandler = keyguardTransitionHandler;
        this.mPipHandler = pipTransitionController;
        DefaultMixedHandler$$ExternalSyntheticLambda11 defaultMixedHandler$$ExternalSyntheticLambda11 = new DefaultMixedHandler$$ExternalSyntheticLambda11();
        defaultMixedHandler$$ExternalSyntheticLambda11.f$0 = this;
        defaultMixedHandler$$ExternalSyntheticLambda11.f$1 = optional2;
        defaultMixedHandler$$ExternalSyntheticLambda11.f$2 = normalAppLayerHandler;
        defaultMixedHandler$$ExternalSyntheticLambda11.f$3 = pinnedLayerHandler;
        defaultMixedHandler$$ExternalSyntheticLambda11.f$4 = optional;
        defaultMixedHandler$$ExternalSyntheticLambda11.f$5 = optional3;
        defaultMixedHandler$$ExternalSyntheticLambda11.f$6 = optional4;
        defaultMixedHandler$$ExternalSyntheticLambda11.f$7 = desktopTasksTransitionHandler;
        defaultMixedHandler$$ExternalSyntheticLambda11.f$8 = optional5;
        defaultMixedHandler$$ExternalSyntheticLambda11.f$9 = optional6;
        defaultMixedHandler$$ExternalSyntheticLambda11.f$10 = bubbleTransitions;
        defaultMixedHandler$$ExternalSyntheticLambda11.f$11 = bubbleHelper;
        VarHandle.storeStoreFence();
        shellInit.addInitCallback(defaultMixedHandler$$ExternalSyntheticLambda11, this);
    }

    private void animateExpandBubblesFromKeyguard(@NonNull IBinder iBinder, @NonNull TransitionInfo transitionInfo, @NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceControl.Transaction transaction2, @NonNull Transitions.TransitionFinishCallback transitionFinishCallback) {
        TransitionInfo.Change enterBubbleTask = this.mBubbleHelper.getEnterBubbleTask(transitionInfo);
        if (enterBubbleTask == null || enterBubbleTask.getTaskInfo() == null) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[3]) {
                ProtoLogImpl_938057023.w(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, -67593305375162499L, 0L, null);
            }
            transitionFinishCallback.onTransitionFinished(null);
            return;
        }
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, -6194568898687716860L, 0L, null);
        }
        TransitionInfo.Change homeChange = MixedTransitionHelper.getHomeChange(transitionInfo);
        if (homeChange != null) {
            SurfaceControl.Transaction transaction3 = new SurfaceControl.Transaction();
            try {
                transaction3.reparent(homeChange.getLeash(), transitionInfo.getRoot(0).getLeash());
                transaction3.apply();
                transaction3.close();
            } finally {
            }
        }
        DefaultMixedHandler$$ExternalSyntheticLambda7 defaultMixedHandler$$ExternalSyntheticLambda7 = new DefaultMixedHandler$$ExternalSyntheticLambda7();
        defaultMixedHandler$$ExternalSyntheticLambda7.f$0 = iBinder;
        defaultMixedHandler$$ExternalSyntheticLambda7.f$1 = transitionInfo;
        defaultMixedHandler$$ExternalSyntheticLambda7.f$2 = transaction;
        defaultMixedHandler$$ExternalSyntheticLambda7.f$3 = transaction2;
        defaultMixedHandler$$ExternalSyntheticLambda7.f$4 = transitionFinishCallback;
        VarHandle.storeStoreFence();
        this.mBubbleTransitions.startExpandAndSelectBubbleForExistingTransition(iBinder, enterBubbleTask.getTaskInfo(), defaultMixedHandler$$ExternalSyntheticLambda7);
    }

    private static boolean animateKeyguard(@NonNull MixedTransition mixedTransition, @NonNull TransitionInfo transitionInfo, @NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceControl.Transaction transaction2, @NonNull Transitions.TransitionFinishCallback transitionFinishCallback, @NonNull KeyguardTransitionHandler keyguardTransitionHandler, PipTransitionController pipTransitionController) {
        if (mixedTransition.mFinishT == null) {
            mixedTransition.mFinishT = transaction2;
            mixedTransition.mFinishCB = transitionFinishCallback;
        }
        if (pipTransitionController != null) {
            pipTransitionController.syncPipSurfaceState(transitionInfo, transaction, transaction2);
        }
        return mixedTransition.startSubAnimation(keyguardTransitionHandler, transitionInfo, transaction, transaction2);
    }

    private boolean animateKeyguardWithBubbles(MixedTransition mixedTransition, @NonNull IBinder iBinder, @NonNull TransitionInfo transitionInfo, @NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceControl.Transaction transaction2, @NonNull Transitions.TransitionFinishCallback transitionFinishCallback) {
        TransitionInfo transitionInfoSubCopy = subCopy(transitionInfo, transitionInfo.getType(), false);
        TransitionInfo transitionInfoSubCopy2 = subCopy(transitionInfo, transitionInfo.getType(), false);
        transitionInfoSubCopy.setFlags(transitionInfo.getFlags());
        HashSet hashSet = new HashSet(getOpeningAppBubbleChangeIndexes(this.mBubbleHelper, transitionInfo));
        for (int i = 0; i < transitionInfo.getChanges().size(); i++) {
            TransitionInfo.Change change = (TransitionInfo.Change) transitionInfo.getChanges().get(i);
            if (change.getTaskInfo() != null && change.getTaskInfo().getActivityType() == 2) {
                transitionInfoSubCopy2.addChange(change);
                transitionInfoSubCopy.addChange(change);
            } else if (hashSet.contains(Integer.valueOf(i))) {
                transitionInfoSubCopy2.addChange(change);
            } else {
                transitionInfoSubCopy.addChange(change);
            }
        }
        DefaultMixedHandler$$ExternalSyntheticLambda8 defaultMixedHandler$$ExternalSyntheticLambda8 = new DefaultMixedHandler$$ExternalSyntheticLambda8();
        defaultMixedHandler$$ExternalSyntheticLambda8.f$0 = this;
        defaultMixedHandler$$ExternalSyntheticLambda8.f$1 = iBinder;
        defaultMixedHandler$$ExternalSyntheticLambda8.f$2 = transitionInfoSubCopy2;
        defaultMixedHandler$$ExternalSyntheticLambda8.f$3 = transaction2;
        defaultMixedHandler$$ExternalSyntheticLambda8.f$4 = transitionFinishCallback;
        VarHandle.storeStoreFence();
        return animateKeyguard(mixedTransition, transitionInfoSubCopy, transaction, transaction2, defaultMixedHandler$$ExternalSyntheticLambda8, this.mKeyguardHandler, this.mPipHandler);
    }

    private void consumeRemoteTransitionIfNecessary(@NonNull IBinder iBinder, @Nullable RemoteTransition remoteTransition) {
        if (remoteTransition != null) {
            try {
                remoteTransition.getRemoteTransition().onTransitionConsumed(iBinder, false);
            } catch (RemoteException e) {
                Log.e(ShellProtoLogGroup.WM_SHELL_TRANSITIONS.getTag(), "Error notifying remote onTransitionConsumed()", e);
            }
        }
    }

    private DefaultMixedTransition createDefaultMixedTransition(@MixedTransition.MixedTransitionType int i, IBinder iBinder) {
        return new DefaultMixedTransition(i, iBinder, this.mPlayer, this, this.mPipHandler, this.mSplitHandler, this.mKeyguardHandler, this.mUnfoldHandler, this.mActivityEmbeddingController, this.mDesktopTasksController, this.mBubbleTransitions, this.mBubbleHelper, this.mPinnedLayerHandler);
    }

    private MixedTransition createRecentsMixedTransition(@MixedTransition.MixedTransitionType int i, IBinder iBinder, int i2) {
        return new RecentsMixedTransition(i, iBinder, this.mPlayer, this, this.mPipHandler, this.mSplitHandler, this.mKeyguardHandler, this.mRecentsHandler, this.mDesktopTasksController, this.mBubbleTransitions, this.mBubbleHelper, this.mPinnedLayerHandler, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static List<Integer> getOpeningAppBubbleChangeIndexes(@NonNull BubbleHelper bubbleHelper, @NonNull TransitionInfo transitionInfo) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < transitionInfo.getChanges().size(); i++) {
            TransitionInfo.Change change = (TransitionInfo.Change) transitionInfo.getChanges().get(i);
            ActivityManager.RunningTaskInfo taskInfo = change.getTaskInfo();
            if (taskInfo != null && taskInfo.getActivityType() == 1 && TransitionUtil.isOpeningMode(change.getMode()) && (bubbleHelper.isAppBubbleTask(taskInfo) || bubbleHelper.isAppBubbleRootTask(taskInfo))) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        return arrayList;
    }

    public static void handoverTransitionLeashes(@NonNull TransitionInfo transitionInfo, @NonNull TransitionInfo transitionInfo2, @NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceControl.Transaction transaction2) {
        for (int rootCount = transitionInfo2.getRootCount() - 1; rootCount >= 0; rootCount--) {
            transaction.show(transitionInfo2.getRoot(rootCount).getLeash());
        }
        ArrayMap arrayMap = new ArrayMap();
        for (TransitionInfo.Change change : transitionInfo.getChanges()) {
            if (change.getContainer() != null) {
                arrayMap.put(change.getContainer(), change);
            }
        }
        for (TransitionInfo.Change change2 : transitionInfo2.getChanges()) {
            if (arrayMap.containsKey(change2.getContainer())) {
                TransitionInfo.Change change3 = (TransitionInfo.Change) arrayMap.get(change2.getContainer());
                transaction.reparent(change2.getLeash(), null);
                change2.setLeash(change3.getLeash());
            }
        }
    }

    private boolean isSplitToBubbleTrampolineTransition(@NonNull MixedTransition mixedTransition, @NonNull TransitionInfo transitionInfo) {
        return mixedTransition.mType == 13 && transitionInfo.getType() == 1007 && MixedTransitionHelper.getTopSplitStageToKeep(transitionInfo.getChanges(), this.mSplitHandler, null) != -1;
    }

    private boolean isSplitToPip(@NonNull TransitionRequestInfo transitionRequestInfo) {
        if (this.mSplitHandler == null) {
            return false;
        }
        if ((transitionRequestInfo.getType() != 10 && transitionRequestInfo.getPipChange() == null) || !this.mSplitHandler.isSplitActive()) {
            return false;
        }
        ActivityManager.RunningTaskInfo triggerTask = transitionRequestInfo.getTriggerTask();
        if (triggerTask != null) {
            if (!this.mSplitHandler.isTaskOnSplitDisplay(triggerTask)) {
                return false;
            }
            if (this.mSplitHandler.getSplitPositionIgnoreVisible(((TaskInfo) triggerTask).taskId) != -1) {
                return true;
            }
        }
        if (PipFlags.isPip2ExperimentEnabled() && transitionRequestInfo.getPipChange() != null) {
            if (this.mSplitHandler.getSplitPositionIgnoreVisible(((TaskInfo) transitionRequestInfo.getPipChange().getTaskInfo()).taskId) != -1) {
                return true;
            }
        }
        return this.mSplitHandler.hasEmptyStage();
    }

    private boolean isWithinTask(TransitionInfo transitionInfo, TransitionInfo.Change change) {
        while (change != null) {
            if (change.getTaskInfo() != null) {
                return true;
            }
            if (change.getParent() == null) {
                return false;
            }
            change = transitionInfo.getChange(change.getParent());
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$animateEnteringPipWithDisplayChange$8(MixedTransition mixedTransition, Transitions.TransitionFinishCallback transitionFinishCallback, WindowContainerTransaction windowContainerTransaction) {
        mixedTransition.mInFlightSubAnimations--;
        mixedTransition.joinFinishArgs(windowContainerTransaction);
        if (mixedTransition.mInFlightSubAnimations > 0) {
            return;
        }
        this.mActiveTransitions.remove(mixedTransition);
        transitionFinishCallback.onTransitionFinished(mixedTransition.mFinishWCT);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$animateEnteringPipWithDisplayChange$9(Transitions.TransitionFinishCallback transitionFinishCallback, WindowContainerTransaction windowContainerTransaction) {
        this.mPipHandler.applyTransaction(windowContainerTransaction);
        transitionFinishCallback.onTransitionFinished(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$animateKeyguardWithBubbles$10(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, Transitions.TransitionFinishCallback transitionFinishCallback, WindowContainerTransaction windowContainerTransaction) {
        animateExpandBubblesFromKeyguard(iBinder, transitionInfo, new SurfaceControl.Transaction(), transaction, transitionFinishCallback);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$animatePendingEnterPipFromSplit$6(MixedTransition mixedTransition, Transitions.TransitionFinishCallback transitionFinishCallback, WindowContainerTransaction windowContainerTransaction) {
        this.mActiveTransitions.remove(mixedTransition);
        transitionFinishCallback.onTransitionFinished(windowContainerTransaction);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$animatePendingSplitWithDisplayChange$7(MixedTransition mixedTransition, Transitions.TransitionFinishCallback transitionFinishCallback, WindowContainerTransaction windowContainerTransaction) {
        mixedTransition.mInFlightSubAnimations--;
        mixedTransition.joinFinishArgs(windowContainerTransaction);
        if (mixedTransition.mInFlightSubAnimations > 0) {
            return;
        }
        this.mActiveTransitions.remove(mixedTransition);
        transitionFinishCallback.onTransitionFinished(mixedTransition.mFinishWCT);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(Optional optional, NormalAppLayerHandler normalAppLayerHandler, PinnedLayerHandler pinnedLayerHandler, Optional optional2, Optional optional3, Optional optional4, DesktopTasksTransitionHandler desktopTasksTransitionHandler, Optional optional5, Optional optional6, BubbleTransitions bubbleTransitions, BubbleHelper bubbleHelper) {
        PipTransitionController pipTransitionController = this.mPipHandler;
        if (pipTransitionController != null) {
            pipTransitionController.setMixedHandler(this);
        }
        this.mPipScheduler = (PipScheduler) optional.orElse(null);
        this.mNormalAppLayerHandler = normalAppLayerHandler;
        this.mPinnedLayerHandler = pinnedLayerHandler;
        StageCoordinator stageCoordinator = (StageCoordinator) optional2.map(new DefaultMixedHandler$$ExternalSyntheticLambda3()).orElse(null);
        this.mSplitHandler = stageCoordinator;
        if (stageCoordinator != null) {
            stageCoordinator.setMixedHandler(this);
        }
        RecentsTransitionHandler recentsTransitionHandler = (RecentsTransitionHandler) optional3.orElse(null);
        this.mRecentsHandler = recentsTransitionHandler;
        if (recentsTransitionHandler != null) {
            recentsTransitionHandler.addMixer(this);
        }
        this.mDesktopTasksController = (DesktopTasksController) optional4.orElse(null);
        this.mDesktopTasksTransitionHandler = desktopTasksTransitionHandler;
        this.mUnfoldHandler = (UnfoldTransitionHandler) optional5.orElse(null);
        this.mActivityEmbeddingController = (ActivityEmbeddingController) optional6.orElse(null);
        this.mBubbleTransitions = bubbleTransitions;
        this.mBubbleHelper = bubbleHelper;
        this.mPlayer.addHandler(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startAnimation$4(MixedTransition mixedTransition, Transitions.TransitionFinishCallback transitionFinishCallback, WindowContainerTransaction windowContainerTransaction) {
        this.mActiveTransitions.remove(mixedTransition);
        transitionFinishCallback.onTransitionFinished(windowContainerTransaction);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startAnimation$5(MixedTransition mixedTransition, Transitions.TransitionFinishCallback transitionFinishCallback, WindowContainerTransaction windowContainerTransaction) {
        this.mActiveTransitions.remove(mixedTransition);
        transitionFinishCallback.onTransitionFinished(windowContainerTransaction);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: setRecentsTransitionDuringDesktop, reason: merged with bridge method [inline-methods] */
    public void lambda$handleRecentsRequest$3(IBinder iBinder, int i) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, 417213042499073320L, 0L, null);
        }
        this.mActiveTransitions.add(createRecentsMixedTransition(7, iBinder, i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: setRecentsTransitionDuringKeyguard, reason: merged with bridge method [inline-methods] */
    public void lambda$handleRecentsRequest$2(IBinder iBinder, int i) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, -7902460613169563333L, 0L, null);
        }
        this.mActiveTransitions.add(createRecentsMixedTransition(6, iBinder, i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: setRecentsTransitionDuringSplit, reason: merged with bridge method [inline-methods] */
    public void lambda$handleRecentsRequest$1(IBinder iBinder, int i) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, 2427705020513597812L, 0L, null);
        }
        this.mActiveTransitions.add(createRecentsMixedTransition(4, iBinder, i));
    }

    private boolean shouldMergeSplitToBubbleTrampolineTransition(@NonNull MixedTransition mixedTransition, @NonNull TransitionInfo transitionInfo) {
        return isSplitToBubbleTrampolineTransition(mixedTransition, transitionInfo);
    }

    public static TransitionInfo subCopy(@NonNull TransitionInfo transitionInfo, int i, boolean z) {
        TransitionInfo transitionInfo2 = new TransitionInfo(i, z ? transitionInfo.getFlags() : 0);
        transitionInfo2.setTrack(transitionInfo.getTrack());
        transitionInfo2.setDebugId(transitionInfo.getDebugId());
        if (z) {
            for (int i2 = 0; i2 < transitionInfo.getChanges().size(); i2++) {
                transitionInfo2.getChanges().add((TransitionInfo.Change) transitionInfo.getChanges().get(i2));
            }
        }
        for (int i3 = 0; i3 < transitionInfo.getRootCount(); i3++) {
            transitionInfo2.addRoot(transitionInfo.getRoot(i3));
        }
        return transitionInfo2;
    }

    private void unlinkMissingParents(TransitionInfo transitionInfo) {
        for (int i = 0; i < transitionInfo.getChanges().size(); i++) {
            TransitionInfo.Change change = (TransitionInfo.Change) transitionInfo.getChanges().get(i);
            if (change.getParent() != null && transitionInfo.getChange(change.getParent()) == null) {
                ((TransitionInfo.Change) transitionInfo.getChanges().get(i)).setParent((WindowContainerToken) null);
            }
        }
    }

    public void animateEnteringPipWithDisplayChange(@NonNull IBinder iBinder, @NonNull TransitionInfo transitionInfo, @NonNull TransitionInfo.Change change, @NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceControl.Transaction transaction2, @NonNull Transitions.TransitionFinishCallback transitionFinishCallback, boolean z) {
        TransitionInfo transitionInfoSubCopy = transitionInfo.getType() != 6 ? subCopy(transitionInfo, 6, true) : transitionInfo;
        transitionInfoSubCopy.getChanges().remove(change);
        DefaultMixedTransition defaultMixedTransitionCreateDefaultMixedTransition = createDefaultMixedTransition(11, iBinder);
        this.mActiveTransitions.add(defaultMixedTransitionCreateDefaultMixedTransition);
        defaultMixedTransitionCreateDefaultMixedTransition.mInFlightSubAnimations = 2;
        DefaultMixedHandler$$ExternalSyntheticLambda0 defaultMixedHandler$$ExternalSyntheticLambda0 = new DefaultMixedHandler$$ExternalSyntheticLambda0(2);
        defaultMixedHandler$$ExternalSyntheticLambda0.f$0 = this;
        defaultMixedHandler$$ExternalSyntheticLambda0.f$1 = defaultMixedTransitionCreateDefaultMixedTransition;
        defaultMixedHandler$$ExternalSyntheticLambda0.f$2 = transitionFinishCallback;
        VarHandle.storeStoreFence();
        defaultMixedTransitionCreateDefaultMixedTransition.mLeftoversHandler = this.mPlayer.dispatchTransition(defaultMixedTransitionCreateDefaultMixedTransition.mTransition, transitionInfoSubCopy, transaction, transaction2, defaultMixedHandler$$ExternalSyntheticLambda0, this.mPipHandler);
        SurfaceControl.Transaction transaction3 = new SurfaceControl.Transaction();
        PipTransitionController pipTransitionController = this.mPipHandler;
        DefaultMixedHandler$$ExternalSyntheticLambda2 defaultMixedHandler$$ExternalSyntheticLambda2 = new DefaultMixedHandler$$ExternalSyntheticLambda2(0);
        defaultMixedHandler$$ExternalSyntheticLambda2.f$0 = this;
        defaultMixedHandler$$ExternalSyntheticLambda2.f$1 = defaultMixedHandler$$ExternalSyntheticLambda0;
        VarHandle.storeStoreFence();
        pipTransitionController.startEnterAnimation(change, transaction, transaction3, defaultMixedHandler$$ExternalSyntheticLambda2);
        if (!z) {
            this.mPipHandler.end();
        }
        this.mPipHandler.syncPipSurfaceState(transitionInfo, transaction, transaction2);
    }

    public boolean animatePendingEnterPipFromSplit(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback, boolean z) {
        int i = 1;
        DefaultMixedTransition defaultMixedTransitionCreateDefaultMixedTransition = createDefaultMixedTransition(z ? 10 : 1, iBinder);
        this.mActiveTransitions.add(defaultMixedTransitionCreateDefaultMixedTransition);
        DefaultMixedHandler$$ExternalSyntheticLambda0 defaultMixedHandler$$ExternalSyntheticLambda0 = new DefaultMixedHandler$$ExternalSyntheticLambda0(i);
        defaultMixedHandler$$ExternalSyntheticLambda0.f$0 = this;
        defaultMixedHandler$$ExternalSyntheticLambda0.f$1 = defaultMixedTransitionCreateDefaultMixedTransition;
        defaultMixedHandler$$ExternalSyntheticLambda0.f$2 = transitionFinishCallback;
        VarHandle.storeStoreFence();
        return defaultMixedTransitionCreateDefaultMixedTransition.startAnimation(iBinder, transitionInfo, transaction, transaction2, defaultMixedHandler$$ExternalSyntheticLambda0);
    }

    public boolean animatePendingSplitWithDisplayChange(@NonNull IBinder iBinder, @NonNull TransitionInfo transitionInfo, @NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceControl.Transaction transaction2, @NonNull Transitions.TransitionFinishCallback transitionFinishCallback) {
        TransitionInfo transitionInfoSubCopy = subCopy(transitionInfo, transitionInfo.getType(), true);
        int i = 0;
        TransitionInfo transitionInfoSubCopy2 = subCopy(transitionInfo, 6, false);
        for (int iM = DefaultTransitionHelper$$ExternalSyntheticOutline0.m(transitionInfo, 1); iM >= 0; iM--) {
            TransitionInfo.Change change = (TransitionInfo.Change) transitionInfo.getChanges().get(iM);
            if (!isWithinTask(transitionInfo, change)) {
                transitionInfoSubCopy2.addChange(change);
                transitionInfoSubCopy.getChanges().remove(iM);
            }
        }
        if (transitionInfoSubCopy2.getChanges().isEmpty()) {
            return false;
        }
        unlinkMissingParents(transitionInfoSubCopy);
        DefaultMixedTransition defaultMixedTransitionCreateDefaultMixedTransition = createDefaultMixedTransition(2, iBinder);
        this.mActiveTransitions.add(defaultMixedTransitionCreateDefaultMixedTransition);
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, -3728697233680287407L, 0L, null);
        }
        defaultMixedTransitionCreateDefaultMixedTransition.mInFlightSubAnimations = 2;
        DefaultMixedHandler$$ExternalSyntheticLambda0 defaultMixedHandler$$ExternalSyntheticLambda0 = new DefaultMixedHandler$$ExternalSyntheticLambda0(i);
        defaultMixedHandler$$ExternalSyntheticLambda0.f$0 = this;
        defaultMixedHandler$$ExternalSyntheticLambda0.f$1 = defaultMixedTransitionCreateDefaultMixedTransition;
        defaultMixedHandler$$ExternalSyntheticLambda0.f$2 = transitionFinishCallback;
        VarHandle.storeStoreFence();
        defaultMixedTransitionCreateDefaultMixedTransition.mLeftoversHandler = this.mPlayer.dispatchTransition(defaultMixedTransitionCreateDefaultMixedTransition.mTransition, transitionInfoSubCopy2, transaction, transaction2, defaultMixedHandler$$ExternalSyntheticLambda0, this.mSplitHandler);
        this.mSplitHandler.startPendingAnimation(iBinder, transitionInfoSubCopy, transaction, transaction2, defaultMixedHandler$$ExternalSyntheticLambda0);
        return true;
    }

    @Override // com.android.wm.shell.recents.RecentsTransitionHandler.RecentsMixedHandler
    public void handleFinishRecents(boolean z, @NonNull WindowContainerTransaction windowContainerTransaction, @NonNull SurfaceControl.Transaction transaction) {
        if (this.mRecentsHandler != null) {
            for (int size = this.mActiveTransitions.size() - 1; size >= 0; size--) {
                MixedTransition mixedTransition = this.mActiveTransitions.get(size);
                int i = mixedTransition.mType;
                if (i == 4) {
                    ((RecentsMixedTransition) mixedTransition).onAnimateRecentsDuringSplitFinishing(z, windowContainerTransaction, transaction);
                } else if (i == 7) {
                    ((RecentsMixedTransition) mixedTransition).onAnimateRecentsDuringDesktopFinishing(z, windowContainerTransaction);
                }
            }
        }
    }

    @Override // com.android.wm.shell.recents.RecentsTransitionHandler.RecentsMixedHandler
    public Consumer<IBinder> handleRecentsRequest(int i) {
        int i2 = 0;
        int i3 = 1;
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
            long j = i;
            DesktopTasksController desktopTasksController = this.mDesktopTasksController;
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, -3320653936184444672L, 13L, Long.valueOf(j), Boolean.valueOf(desktopTasksController != null && desktopTasksController.isAnyDeskActive(i)));
        }
        if (this.mRecentsHandler == null) {
            return null;
        }
        StageCoordinator stageCoordinator = this.mSplitHandler;
        if (stageCoordinator != null && stageCoordinator.isSplitScreenVisible()) {
            DefaultMixedHandler$$ExternalSyntheticLambda4 defaultMixedHandler$$ExternalSyntheticLambda4 = new DefaultMixedHandler$$ExternalSyntheticLambda4(i2);
            defaultMixedHandler$$ExternalSyntheticLambda4.f$0 = this;
            defaultMixedHandler$$ExternalSyntheticLambda4.f$1 = i;
            VarHandle.storeStoreFence();
            return defaultMixedHandler$$ExternalSyntheticLambda4;
        }
        if (this.mKeyguardHandler.isKeyguardShowing() && !this.mKeyguardHandler.isKeyguardAnimating()) {
            DefaultMixedHandler$$ExternalSyntheticLambda4 defaultMixedHandler$$ExternalSyntheticLambda42 = new DefaultMixedHandler$$ExternalSyntheticLambda4(i3);
            defaultMixedHandler$$ExternalSyntheticLambda42.f$0 = this;
            defaultMixedHandler$$ExternalSyntheticLambda42.f$1 = i;
            VarHandle.storeStoreFence();
            return defaultMixedHandler$$ExternalSyntheticLambda42;
        }
        DesktopTasksController desktopTasksController2 = this.mDesktopTasksController;
        if (desktopTasksController2 == null || !desktopTasksController2.isAnyDeskActive(i)) {
            return null;
        }
        DefaultMixedHandler$$ExternalSyntheticLambda4 defaultMixedHandler$$ExternalSyntheticLambda43 = new DefaultMixedHandler$$ExternalSyntheticLambda4(2);
        defaultMixedHandler$$ExternalSyntheticLambda43.f$0 = this;
        defaultMixedHandler$$ExternalSyntheticLambda43.f$1 = i;
        VarHandle.storeStoreFence();
        return defaultMixedHandler$$ExternalSyntheticLambda43;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    @Nullable
    public Transitions.RequestResult handleRequestOnly(@NonNull IBinder iBinder, @NonNull TransitionRequestInfo transitionRequestInfo) {
        PinnedLayerHandler pinnedLayerHandler;
        int i;
        int windowingMode;
        DesktopTasksController desktopTasksController;
        ActivityManager.RunningTaskInfo triggerTask = transitionRequestInfo.getTriggerTask();
        if (requestHasBubbleEnter(transitionRequestInfo)) {
            consumeRemoteTransitionIfNecessary(iBinder, transitionRequestInfo.getRemoteTransition());
            WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
            StageCoordinator stageCoordinator = this.mSplitHandler;
            if (stageCoordinator != null && stageCoordinator.requestImpliesSplitToBubble(triggerTask)) {
                if (ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
                    ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, 1370738050654879666L, 0L, null);
                }
                this.mBubbleTransitions.storePendingEnterTransition(iBinder, transitionRequestInfo);
                this.mActiveTransitions.add(createDefaultMixedTransition(14, iBinder));
                this.mBubbleTransitions.handleRequestOnly(windowContainerTransaction, iBinder, transitionRequestInfo);
                this.mSplitHandler.addExitForBubblesIfNeeded(transitionRequestInfo, windowContainerTransaction);
                return new Transitions.RequestResult(windowContainerTransaction, this);
            }
            if (triggerTask != null && this.mPipHandler.isTaskActiveInPip(triggerTask.taskId)) {
                if (ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
                    ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, -911639938032649669L, 0L, null);
                }
                this.mBubbleTransitions.storePendingEnterTransition(iBinder, transitionRequestInfo);
                this.mActiveTransitions.add(createDefaultMixedTransition(15, iBinder));
                this.mBubbleTransitions.handleRequestOnly(windowContainerTransaction, iBinder, transitionRequestInfo);
                return new Transitions.RequestResult(windowContainerTransaction, this);
            }
            if (triggerTask != null && (desktopTasksController = this.mDesktopTasksController) != null && desktopTasksController.isDesktopTask(triggerTask)) {
                if (ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
                    ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, 8361168526069870749L, 0L, null);
                }
                this.mBubbleTransitions.storePendingEnterTransition(iBinder, transitionRequestInfo);
                this.mActiveTransitions.add(createDefaultMixedTransition(17, iBinder));
                this.mBubbleTransitions.handleRequestOnly(windowContainerTransaction, iBinder, transitionRequestInfo);
                this.mDesktopTasksController.addMoveToBubbleFromDesktopChange(windowContainerTransaction, triggerTask, iBinder);
                return new Transitions.RequestResult(windowContainerTransaction, this);
            }
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
                ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, 4071658939237349862L, 0L, null);
            }
            this.mBubbleTransitions.storePendingEnterTransition(iBinder, transitionRequestInfo);
            if (BubbleFlagHelper.isBubbleTransitionPlannerEnabled()) {
                Transitions.RequestResult requestResultHandleRequestOnly = this.mBubbleTransitions.handleRequestOnly(windowContainerTransaction, iBinder, transitionRequestInfo);
                if (requestResultHandleRequestOnly != null && requestResultHandleRequestOnly.hasInterestPlanners()) {
                    return requestResultHandleRequestOnly;
                }
            } else {
                this.mActiveTransitions.add(createDefaultMixedTransition(13, iBinder));
                this.mBubbleTransitions.handleRequestOnly(windowContainerTransaction, iBinder, transitionRequestInfo);
            }
            return new Transitions.RequestResult(windowContainerTransaction, this);
        }
        if (requestHasBubbleEnterFromAppBubbleOrExistingBubble(transitionRequestInfo)) {
            consumeRemoteTransitionIfNecessary(iBinder, transitionRequestInfo.getRemoteTransition());
            StageCoordinator stageCoordinator2 = this.mSplitHandler;
            if (stageCoordinator2 == null || !stageCoordinator2.requestImpliesSplitToBubble(triggerTask)) {
                if (ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
                    ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, -811482789944216133L, 0L, null);
                }
                WindowContainerTransaction windowContainerTransaction2 = new WindowContainerTransaction();
                if (!BubbleFlagHelper.enableRootTaskForBubble() && triggerTask != null && this.mBubbleHelper.isAppBubbleTask(triggerTask) && (windowingMode = triggerTask.getWindowingMode()) != 6) {
                    if (ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
                        ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, -3826037925588615705L, 5L, Long.valueOf(windowingMode), 6L);
                    }
                    windowContainerTransaction2.setWindowingMode(triggerTask.token, 6);
                }
                this.mActiveTransitions.add(createDefaultMixedTransition(16, iBinder));
                return new Transitions.RequestResult(windowContainerTransaction2, this);
            }
        }
        if (isSplitToPip(transitionRequestInfo)) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
                ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, -2686821093972033600L, 0L, null);
            }
            this.mActiveTransitions.add(createDefaultMixedTransition(1, iBinder));
            WindowContainerTransaction windowContainerTransaction3 = new WindowContainerTransaction();
            this.mPipHandler.augmentRequest(iBinder, transitionRequestInfo, windowContainerTransaction3);
            PinnedLayerHandler pinnedLayerHandler2 = this.mPinnedLayerHandler;
            if (pinnedLayerHandler2 != null && pinnedLayerHandler2.hasActivePinnedTask()) {
                this.mPinnedLayerHandler.augmentRequestDismissPinnedTask(iBinder, transitionRequestInfo, windowContainerTransaction3);
            }
            if (PipFlags.isPip2ExperimentEnabled() && this.mSplitHandler.isSplitScreenVisible()) {
                this.mSplitHandler.removePipFromSplitIfNeeded(transitionRequestInfo, windowContainerTransaction3);
            }
            this.mSplitHandler.addEnterOrExitForPipIfNeeded(transitionRequestInfo, windowContainerTransaction3);
            if (TransitionUtil.isOpeningType(transitionRequestInfo.getType()) && triggerTask != null && this.mSplitHandler.getSplitItemPosition(triggerTask.token) == -1) {
                windowContainerTransaction3.reorder(triggerTask.token, true);
            }
            return new Transitions.RequestResult(windowContainerTransaction3, this);
        }
        if (transitionRequestInfo.getType() == 10 && (transitionRequestInfo.getFlags() & 512) != 0 && this.mActivityEmbeddingController != null) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
                ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, 8328820818454394116L, 0L, null);
            }
            this.mActiveTransitions.add(createDefaultMixedTransition(9, iBinder));
            WindowContainerTransaction windowContainerTransaction4 = new WindowContainerTransaction();
            this.mPipHandler.augmentRequest(iBinder, transitionRequestInfo, windowContainerTransaction4);
            PinnedLayerHandler pinnedLayerHandler3 = this.mPinnedLayerHandler;
            if (pinnedLayerHandler3 != null && pinnedLayerHandler3.hasActivePinnedTask()) {
                this.mPinnedLayerHandler.augmentRequestDismissPinnedTask(iBinder, transitionRequestInfo, windowContainerTransaction4);
            }
            return new Transitions.RequestResult(windowContainerTransaction4, this);
        }
        if (transitionRequestInfo.getRemoteTransition() != null && TransitionUtil.isOpeningType(transitionRequestInfo.getType()) && (triggerTask == null || ((i = triggerTask.topActivityType) != 2 && i != 3))) {
            Transitions.RequestResult requestResultDispatchRequest = this.mPlayer.dispatchRequest(iBinder, transitionRequestInfo, this);
            TransitionLog.debug("DefaultMixedHandler handleRequest, handler:" + requestResultDispatchRequest);
            if (requestResultDispatchRequest == null) {
                return null;
            }
            DefaultMixedTransition defaultMixedTransitionCreateDefaultMixedTransition = createDefaultMixedTransition(3, iBinder);
            defaultMixedTransitionCreateDefaultMixedTransition.mLeftoversHandler = requestResultDispatchRequest.mHandler;
            this.mActiveTransitions.add(defaultMixedTransitionCreateDefaultMixedTransition);
            if (defaultMixedTransitionCreateDefaultMixedTransition.mLeftoversHandler != this.mPlayer.getRemoteTransitionHandler() && !FlexibleTaskTransitionUtils.isFlexibleTaskNotNeedRemoteAnim(transitionRequestInfo)) {
                defaultMixedTransitionCreateDefaultMixedTransition.mHasRequestToRemote = true;
                this.mPlayer.getRemoteTransitionHandler().handleRequest(iBinder, transitionRequestInfo);
            }
            if (requestResultDispatchRequest.mHandler == this.mPipHandler && (pinnedLayerHandler = this.mPinnedLayerHandler) != null && pinnedLayerHandler.hasActivePinnedTask()) {
                this.mPinnedLayerHandler.augmentRequestDismissPinnedTask(iBinder, transitionRequestInfo, requestResultDispatchRequest.mWct);
            }
            return new Transitions.RequestResult(requestResultDispatchRequest.mWct, this);
        }
        StageCoordinator stageCoordinator3 = this.mSplitHandler;
        if (stageCoordinator3 != null && stageCoordinator3.isSplitScreenVisible() && TransitionUtil.isOpeningType(transitionRequestInfo.getType()) && triggerTask != null && triggerTask.getWindowingMode() == 1 && triggerTask.getActivityType() == 2) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
                ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, 533703778315874542L, 0L, null);
            }
            Transitions.RequestResult requestResultDispatchRequest2 = this.mPlayer.dispatchRequest(iBinder, transitionRequestInfo, this);
            if (requestResultDispatchRequest2 == null) {
                if (ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
                    ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, -1432596578455044936L, 0L, null);
                }
                requestResultDispatchRequest2 = new Transitions.RequestResult(new WindowContainerTransaction(), this.mPlayer.getRemoteTransitionHandler());
            }
            MixedTransition mixedTransitionCreateRecentsMixedTransition = createRecentsMixedTransition(4, iBinder, triggerTask.displayId);
            mixedTransitionCreateRecentsMixedTransition.mLeftoversHandler = requestResultDispatchRequest2.mHandler;
            this.mActiveTransitions.add(mixedTransitionCreateRecentsMixedTransition);
            return new Transitions.RequestResult(requestResultDispatchRequest2.mWct, this);
        }
        UnfoldTransitionHandler unfoldTransitionHandler = this.mUnfoldHandler;
        if (unfoldTransitionHandler != null && unfoldTransitionHandler.shouldPlayUnfoldAnimation(transitionRequestInfo)) {
            WindowContainerTransaction windowContainerTransactionHandleRequest = this.mUnfoldHandler.handleRequest(iBinder, transitionRequestInfo);
            if (windowContainerTransactionHandleRequest != null) {
                this.mActiveTransitions.add(createDefaultMixedTransition(8, iBinder));
                this.mBubbleTransitions.notifyUnfoldTransitionStarting(iBinder);
            }
            return new Transitions.RequestResult(windowContainerTransactionHandleRequest, this);
        }
        DesktopTasksController desktopTasksController2 = this.mDesktopTasksController;
        if (desktopTasksController2 != null && desktopTasksController2.shouldPlayDesktopAnimation(transitionRequestInfo)) {
            Transitions.RequestResult requestResultDispatchRequest3 = this.mPlayer.dispatchRequest(iBinder, transitionRequestInfo, this);
            if (requestResultDispatchRequest3 == null) {
                return null;
            }
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
                ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, 7723280085640558664L, 0L, String.valueOf(requestResultDispatchRequest3.mHandler));
            }
            DefaultMixedTransition defaultMixedTransitionCreateDefaultMixedTransition2 = createDefaultMixedTransition(12, iBinder);
            defaultMixedTransitionCreateDefaultMixedTransition2.mLeftoversHandler = requestResultDispatchRequest3.mHandler;
            this.mActiveTransitions.add(defaultMixedTransitionCreateDefaultMixedTransition2);
            return new Transitions.RequestResult(requestResultDispatchRequest3.mWct, this);
        }
        PinnedLayerHandler pinnedLayerHandler4 = this.mPinnedLayerHandler;
        if (pinnedLayerHandler4 != null && this.mPipScheduler != null) {
            if (pinnedLayerHandler4.isPinningRequest(transitionRequestInfo) && this.mPipHandler.isInPip()) {
                this.mPipScheduler.scheduleRemovePip(true);
                return null;
            }
            if (requestHasPipEnter(transitionRequestInfo) && this.mPinnedLayerHandler.hasActivePinnedTask()) {
                this.mActiveTransitions.add(createDefaultMixedTransition(18, iBinder));
                WindowContainerTransaction windowContainerTransaction5 = new WindowContainerTransaction();
                this.mPipHandler.augmentRequest(iBinder, transitionRequestInfo, windowContainerTransaction5);
                this.mPinnedLayerHandler.augmentRequestDismissPinnedTask(iBinder, transitionRequestInfo, windowContainerTransaction5);
                return new Transitions.RequestResult(windowContainerTransaction5, this);
            }
        }
        return null;
    }

    public boolean isEnteringPip(TransitionInfo.Change change, int i) {
        return this.mPipHandler.isEnteringPip(change, i);
    }

    public boolean isIntentInPip(PendingIntent pendingIntent) {
        PipTransitionController pipTransitionController = this.mPipHandler;
        if (pipTransitionController != null) {
            return pipTransitionController.isPackageActiveInPip(ComponentUtils.getPackageName(pendingIntent.getIntent()));
        }
        return false;
    }

    public boolean isTaskInPip(int i, ShellTaskOrganizer shellTaskOrganizer) {
        PipTransitionController pipTransitionController = this.mPipHandler;
        if (pipTransitionController != null) {
            return pipTransitionController.isPackageActiveInPip(ComponentUtils.getPackageName(i, shellTaskOrganizer));
        }
        return false;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public void mergeAnimation(@NonNull IBinder iBinder, @NonNull TransitionInfo transitionInfo, @NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceControl.Transaction transaction2, @NonNull IBinder iBinder2, @NonNull Transitions.TransitionFinishCallback transitionFinishCallback) {
        IBinder iBinder3;
        TransitionInfo transitionInfo2;
        SurfaceControl.Transaction transaction3;
        SurfaceControl.Transaction transaction4;
        IBinder iBinder4;
        Transitions.TransitionFinishCallback transitionFinishCallback2;
        int i = 0;
        while (i < this.mActiveTransitions.size()) {
            if (this.mActiveTransitions.get(i).mTransition != iBinder2) {
                iBinder3 = iBinder;
                transitionInfo2 = transitionInfo;
                transaction3 = transaction;
                transaction4 = transaction2;
                iBinder4 = iBinder2;
                transitionFinishCallback2 = transitionFinishCallback;
            } else {
                MixedTransition mixedTransition = this.mActiveTransitions.get(i);
                if (mixedTransition.mInFlightSubAnimations <= 0 && !shouldMergeSplitToBubbleTrampolineTransition(mixedTransition, transitionInfo)) {
                    return;
                }
                iBinder3 = iBinder;
                transitionInfo2 = transitionInfo;
                transaction3 = transaction;
                transaction4 = transaction2;
                iBinder4 = iBinder2;
                transitionFinishCallback2 = transitionFinishCallback;
                mixedTransition.mergeAnimation(iBinder3, transitionInfo2, transaction3, transaction4, iBinder4, transitionFinishCallback2);
            }
            i++;
            iBinder = iBinder3;
            transitionInfo = transitionInfo2;
            transaction = transaction3;
            transaction2 = transaction4;
            iBinder2 = iBinder4;
            transitionFinishCallback = transitionFinishCallback2;
        }
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public void onTransitionConsumed(@NonNull IBinder iBinder, boolean z, @Nullable SurfaceControl.Transaction transaction) {
        MixedTransition mixedTransitionRemove;
        int size = this.mActiveTransitions.size() - 1;
        while (true) {
            if (size < 0) {
                mixedTransitionRemove = null;
                break;
            } else {
                if (this.mActiveTransitions.get(size).mTransition == iBinder) {
                    mixedTransitionRemove = this.mActiveTransitions.remove(size);
                    break;
                }
                size--;
            }
        }
        if (mixedTransitionRemove != null) {
            mixedTransitionRemove.onTransitionConsumed(iBinder, z, transaction);
        }
    }

    public boolean requestHasBubbleEnter(@NonNull TransitionRequestInfo transitionRequestInfo) {
        return BubbleFlagHelper.enableCreateAnyBubble() && transitionRequestInfo.getTriggerTask() != null && this.mBubbleTransitions.hasPendingEnterTransition(transitionRequestInfo);
    }

    public boolean requestHasBubbleEnterFromAppBubbleOrExistingBubble(@NonNull TransitionRequestInfo transitionRequestInfo) {
        return BubbleFlagHelper.enableCreateAnyBubble() && transitionRequestInfo.getTriggerTask() != null && this.mBubbleHelper.isAppBubbleTask(transitionRequestInfo.getTriggerTask());
    }

    public boolean requestHasPipEnter(TransitionRequestInfo transitionRequestInfo) {
        return this.mPipHandler.requestHasPipEnter(transitionRequestInfo);
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public boolean startAnimation(@NonNull IBinder iBinder, @NonNull TransitionInfo transitionInfo, @NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceControl.Transaction transaction2, @NonNull Transitions.TransitionFinishCallback transitionFinishCallback) {
        MixedTransition mixedTransitionCreateDefaultMixedTransition;
        StageCoordinator stageCoordinator;
        SurfaceControl.Transaction transaction3;
        DefaultMixedHandler defaultMixedHandler;
        IBinder iBinder2;
        DefaultMixedTransition defaultMixedTransition;
        boolean zAnimateKeyguard;
        StageCoordinator stageCoordinator2;
        TransitionInfo transitionInfo2 = transitionInfo;
        SurfaceControl.Transaction transaction4 = transaction2;
        int size = this.mActiveTransitions.size() - 1;
        while (true) {
            if (size < 0) {
                mixedTransitionCreateDefaultMixedTransition = null;
                break;
            }
            if (this.mActiveTransitions.get(size).mTransition == iBinder) {
                mixedTransitionCreateDefaultMixedTransition = this.mActiveTransitions.get(size);
                break;
            }
            size--;
        }
        if (mixedTransitionCreateDefaultMixedTransition != null && !mixedTransitionCreateDefaultMixedTransition.canAnimateTransition(iBinder, transitionInfo2)) {
            mixedTransitionCreateDefaultMixedTransition.onTransitionConsumed(iBinder, true, transaction4);
            this.mActiveTransitions.remove(mixedTransitionCreateDefaultMixedTransition);
            mixedTransitionCreateDefaultMixedTransition = null;
        }
        if (!BubbleFlagHelper.enableRootTaskForBubble()) {
            TransitionInfo.Change changeTransitionHasBubbleEnterFromAppBubbleOrExistingBubble = transitionHasBubbleEnterFromAppBubbleOrExistingBubble(transitionInfo2);
            if (mixedTransitionCreateDefaultMixedTransition == null && changeTransitionHasBubbleEnterFromAppBubbleOrExistingBubble != null && ((stageCoordinator = this.mSplitHandler) == null || !stageCoordinator.requestImpliesSplitToBubble(changeTransitionHasBubbleEnterFromAppBubbleOrExistingBubble.getTaskInfo()))) {
                if (ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
                    ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, 955525992200221279L, 0L, null);
                }
                mixedTransitionCreateDefaultMixedTransition = createDefaultMixedTransition(16, iBinder);
                this.mActiveTransitions.add(mixedTransitionCreateDefaultMixedTransition);
            }
        } else if (mixedTransitionCreateDefaultMixedTransition == null) {
            List<Integer> openingAppBubbleChangeIndexes = getOpeningAppBubbleChangeIndexes(this.mBubbleHelper, transitionInfo2);
            if (!openingAppBubbleChangeIndexes.isEmpty() && ((stageCoordinator2 = this.mSplitHandler) == null || !stageCoordinator2.requestImpliesSplitToBubble(((TransitionInfo.Change) transitionInfo2.getChanges().get(((Integer) openingAppBubbleChangeIndexes.getFirst()).intValue())).getTaskInfo()))) {
                if (ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
                    ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, 955525992200221279L, 0L, null);
                }
                mixedTransitionCreateDefaultMixedTransition = createDefaultMixedTransition(16, iBinder);
                this.mActiveTransitions.add(mixedTransitionCreateDefaultMixedTransition);
            }
        }
        MixedTransition mixedTransition = mixedTransitionCreateDefaultMixedTransition;
        if (!KeyguardTransitionHandler.handles(transitionInfo2)) {
            transaction3 = transaction;
            defaultMixedHandler = this;
            iBinder2 = iBinder;
        } else if (mixedTransition == null || mixedTransition.mType == 5) {
            defaultMixedHandler = this;
            iBinder2 = iBinder;
            PipTransitionController pipTransitionController = defaultMixedHandler.mPipHandler;
            transaction3 = transaction;
            if (pipTransitionController != null) {
                pipTransitionController.syncPipSurfaceState(transitionInfo2, transaction3, transaction4);
            }
        } else {
            DefaultMixedTransition defaultMixedTransitionCreateDefaultMixedTransition = createDefaultMixedTransition(5, iBinder);
            this.mActiveTransitions.add(defaultMixedTransitionCreateDefaultMixedTransition);
            DefaultMixedHandler$$ExternalSyntheticLambda0 defaultMixedHandler$$ExternalSyntheticLambda0 = new DefaultMixedHandler$$ExternalSyntheticLambda0(3);
            defaultMixedHandler$$ExternalSyntheticLambda0.f$0 = this;
            defaultMixedHandler$$ExternalSyntheticLambda0.f$1 = defaultMixedTransitionCreateDefaultMixedTransition;
            defaultMixedHandler$$ExternalSyntheticLambda0.f$2 = transitionFinishCallback;
            VarHandle.storeStoreFence();
            if (MixedTransition.isAppBubbleTypeTransition(mixedTransition.mType)) {
                zAnimateKeyguard = animateKeyguardWithBubbles(defaultMixedTransitionCreateDefaultMixedTransition, iBinder, transitionInfo2, transaction, transaction4, defaultMixedHandler$$ExternalSyntheticLambda0);
                defaultMixedHandler = this;
                iBinder2 = iBinder;
                transitionInfo2 = transitionInfo;
                transaction4 = transaction2;
                defaultMixedTransition = defaultMixedTransitionCreateDefaultMixedTransition;
            } else {
                defaultMixedHandler = this;
                iBinder2 = iBinder;
                defaultMixedTransition = defaultMixedTransitionCreateDefaultMixedTransition;
                transaction4 = transaction2;
                zAnimateKeyguard = animateKeyguard(defaultMixedTransition, transitionInfo, transaction, transaction4, defaultMixedHandler$$ExternalSyntheticLambda0, defaultMixedHandler.mKeyguardHandler, defaultMixedHandler.mPipHandler);
                transitionInfo2 = transitionInfo;
            }
            if (zAnimateKeyguard) {
                if (ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[3]) {
                    ProtoLogImpl_938057023.w(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, 2769322071729320114L, 0L, null);
                }
                defaultMixedHandler.mActiveTransitions.remove(mixedTransition);
                mixedTransition.onTransitionConsumed(iBinder2, false, null);
                return true;
            }
            defaultMixedHandler.mActiveTransitions.remove(defaultMixedTransition);
            transaction3 = transaction;
        }
        if (mixedTransition == null) {
            return false;
        }
        DefaultMixedHandler$$ExternalSyntheticLambda0 defaultMixedHandler$$ExternalSyntheticLambda02 = new DefaultMixedHandler$$ExternalSyntheticLambda0(4);
        defaultMixedHandler$$ExternalSyntheticLambda02.f$0 = defaultMixedHandler;
        defaultMixedHandler$$ExternalSyntheticLambda02.f$1 = mixedTransition;
        defaultMixedHandler$$ExternalSyntheticLambda02.f$2 = transitionFinishCallback;
        VarHandle.storeStoreFence();
        boolean zStartAnimation = mixedTransition.startAnimation(iBinder2, transitionInfo2, transaction3, transaction4, defaultMixedHandler$$ExternalSyntheticLambda02);
        if (!zStartAnimation) {
            defaultMixedHandler.mActiveTransitions.remove(mixedTransition);
        }
        return zStartAnimation;
    }

    public TransitionInfo.Change transitionHasBubbleEnterFromAppBubbleOrExistingBubble(@NonNull TransitionInfo transitionInfo) {
        TransitionInfo.Change enterBubbleTask;
        if (BubbleFlagHelper.enableCreateAnyBubble() && (enterBubbleTask = this.mBubbleHelper.getEnterBubbleTask(transitionInfo)) != null && TransitionUtil.isOpeningMode(enterBubbleTask.getMode())) {
            return enterBubbleTask;
        }
        return null;
    }
}
