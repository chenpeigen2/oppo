package com.android.wm.shell.transition;

import android.annotation.NonNull;
import android.annotation.Nullable;
import android.os.IBinder;
import android.util.ArrayMap;
import android.util.Log;
import android.view.SurfaceControl;
import android.window.TransitionInfo;
import android.window.WindowAnimationState;
import android.window.WindowContainerToken;
import android.window.WindowContainerTransaction;
import com.android.internal.protolog.ProtoLogImpl_938057023;
import com.android.systemui.animation.DefaultTransitionHelper$$ExternalSyntheticOutline0;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.keyguard.KeyguardTransitionPlanner;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.annotations.ShellMainThread;
import io.grpc.internal.JsonUtil$$ExternalSyntheticBUOutline0;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class TransitionMixpatcher {
    static final String TAG = "TransitionMixpatcher";
    private final ITransitionPlanner mInvisiblesPlanner;
    private ITransitionPlanner mKeyguardPlanner;
    final ShellExecutor mMainExecutor;
    final ShellTaskOrganizer mOrganizer;
    private ITransitionPlanner mSleepPlanner;
    final ArrayList<ITransitionPlanner> mPlanners = new ArrayList<>();
    final WindowContainerToken mSleepProxy = WindowContainerToken.createProxy("SleepProxy");
    private final ArrayList<AnimatingContainer> mContainers = new ArrayList<>();
    private final ArrayList<TransitionState> mPending = new ArrayList<>();
    private final ArrayList<TransitionState> mReadyOrder = new ArrayList<>();
    private final ArrayList<TransitionState> mDispatchQueue = new ArrayList<>();
    private TransitionState mTransferring = null;
    private final ArrayList<TransitionState> mPlaying = new ArrayList<>();
    private final ArrayList<TransitionState> mFinished = new ArrayList<>();
    private final ArrayList<Runnable> mRunWhenIdleQueue = new ArrayList<>();
    private float mAnimScaleSetting = 1.0f;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class AnimatingContainer {

        @NonNull
        ITransitionAnimation mAnimation;

        @NonNull
        final WindowContainerToken mContainer;

        public AnimatingContainer(@NonNull WindowContainerToken windowContainerToken, @NonNull ITransitionAnimation iTransitionAnimation) {
            this.mContainer = windowContainerToken;
            this.mAnimation = iTransitionAnimation;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class TransitionState {
        TransitionInfo mBaseInfo;
        SurfaceControl.Transaction mFinishT;
        AnimationPlan mPlan;
        SurfaceControl.Transaction mStartT;

        @NonNull
        final IBinder mTransition;
        int mDebugId = -1;
        List<ITransitionPlanner> mInterest = null;
        final ArrayList<ITransitionAnimation> mAnimations = new ArrayList<>();
        final ArrayList<SurfaceControl> mCleanupSurfaces = new ArrayList<>();

        public TransitionState(@NonNull IBinder iBinder) {
            this.mTransition = iBinder;
        }
    }

    public TransitionMixpatcher(@NonNull ShellTaskOrganizer shellTaskOrganizer, @NonNull ShellExecutor shellExecutor) {
        int i = 0;
        this.mInvisiblesPlanner = new InvisiblesPlanner(this, i);
        this.mSleepPlanner = new SleepPlanner(this, i);
        this.mOrganizer = shellTaskOrganizer;
        this.mMainExecutor = shellExecutor;
        this.mKeyguardPlanner = new KeyguardTransitionPlanner(shellExecutor);
    }

    private boolean addToPlan(@NonNull AnimationPlan animationPlan, @NonNull TransitionInfo transitionInfo, ITransitionPlanner iTransitionPlanner, @NonNull IBinder iBinder, @NonNull SurfaceControl.Transaction transaction) {
        iTransitionPlanner.plan(animationPlan, transitionInfo, iBinder, animationPlan.mUnplannedInfo, transaction);
        if (animationPlan.mPlannedSoFar.isEmpty()) {
            return false;
        }
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_MIXPATCHER_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_MIXPATCHER, -91374489590350740L, 5L, Long.valueOf(animationPlan.mPlannedSoFar.size()), Long.valueOf(transitionInfo.getDebugId()), String.valueOf(iTransitionPlanner.getDebugName()));
        }
        for (int i = 0; i < animationPlan.mPlannedSoFar.size(); i++) {
            animationPlan.mUnplannedInfo.removeChangeFor(animationPlan.mPlannedSoFar.get(i));
        }
        animationPlan.mPlannedSoFar.clear();
        return true;
    }

    private void checkAllFinished() {
        if (!this.mPlaying.isEmpty() || this.mTransferring != null || !this.mDispatchQueue.isEmpty()) {
            return;
        }
        if (this.mFinished.isEmpty()) {
            Path$$ExternalSyntheticBUOutline0.m$1("Called allFinished with no finished transitions");
            return;
        }
        if (this.mFinished.size() != this.mReadyOrder.size()) {
            Path$$ExternalSyntheticBUOutline0.m$1("A transition got lost somewhere");
            return;
        }
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_MIXPATCHER_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_MIXPATCHER, -5996467905800422715L, 0L, null);
        }
        SurfaceControl.Transaction transaction = this.mReadyOrder.get(0).mFinishT;
        for (int i = 1; i < this.mReadyOrder.size(); i++) {
            transaction.merge(this.mReadyOrder.get(i).mFinishT);
        }
        transaction.apply();
        int i2 = 0;
        while (true) {
            int size = this.mReadyOrder.size();
            ArrayList<TransitionState> arrayList = this.mReadyOrder;
            if (i2 >= size) {
                arrayList.clear();
                this.mFinished.clear();
                executeIdle();
                return;
            }
            TransitionState transitionState = arrayList.get(i2);
            SurfaceControl.Transaction transaction2 = transitionState.mStartT;
            if (transaction2 != null) {
                transaction2.clear();
            }
            for (int i3 = 0; i3 < transitionState.mCleanupSurfaces.size(); i3++) {
                transitionState.mCleanupSurfaces.get(i3).release();
            }
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_MIXPATCHER_enabled[0]) {
                ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_MIXPATCHER, 1992709946068057482L, 1L, Long.valueOf(transitionState.mDebugId), String.valueOf(transitionState.mTransition));
            }
            this.mOrganizer.finishTransition(transitionState.mTransition, (WindowContainerTransaction) null);
            i2++;
        }
    }

    private void dispatch(@NonNull TransitionState transitionState) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_MIXPATCHER_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_MIXPATCHER, -8947478835301108013L, 1L, Long.valueOf(transitionState.mDebugId), String.valueOf(transitionState.mTransition));
        }
        if (this.mTransferring != null) {
            Path$$ExternalSyntheticBUOutline0.m$1("Can't dispatch while a transfer is ongoing");
            return;
        }
        ShellExecutor shellExecutor = this.mMainExecutor;
        TransitionMixpatcher$$ExternalSyntheticLambda0 transitionMixpatcher$$ExternalSyntheticLambda0 = new TransitionMixpatcher$$ExternalSyntheticLambda0(1);
        transitionMixpatcher$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        AnimationPlan animationPlan = new AnimationPlan(shellExecutor, transitionMixpatcher$$ExternalSyntheticLambda0);
        TransitionInfo transitionInfoCopyInfoWithoutChanges = AnimationPlan.copyInfoWithoutChanges(transitionState.mBaseInfo);
        animationPlan.mUnplannedInfo = transitionInfoCopyInfoWithoutChanges;
        transitionInfoCopyInfoWithoutChanges.getChanges().addAll(transitionState.mBaseInfo.getChanges());
        addToPlan(animationPlan, transitionState.mBaseInfo, this.mKeyguardPlanner, transitionState.mTransition, transitionState.mStartT);
        addToPlan(animationPlan, transitionState.mBaseInfo, this.mSleepPlanner, transitionState.mTransition, transitionState.mStartT);
        addToPlan(animationPlan, transitionState.mBaseInfo, this.mInvisiblesPlanner, transitionState.mTransition, transitionState.mStartT);
        if (transitionState.mInterest != null) {
            for (int i = 0; i < transitionState.mInterest.size(); i++) {
                addToPlan(animationPlan, transitionState.mBaseInfo, transitionState.mInterest.get(i), transitionState.mTransition, transitionState.mStartT);
            }
        }
        for (int size = this.mPlanners.size() - 1; size >= 0; size--) {
            ITransitionPlanner iTransitionPlanner = this.mPlanners.get(size);
            List<ITransitionPlanner> list = transitionState.mInterest;
            if (list == null || !list.contains(iTransitionPlanner)) {
                addToPlan(animationPlan, transitionState.mBaseInfo, iTransitionPlanner, transitionState.mTransition, transitionState.mStartT);
            }
        }
        if (!animationPlan.mUnplannedInfo.getChanges().isEmpty()) {
            JsonUtil$$ExternalSyntheticBUOutline0.m(animationPlan.mUnplannedInfo, "Transition wasn't fully planned. This should be impossible since the default-planner should consume everything: ");
            return;
        }
        transitionState.mPlan = animationPlan;
        for (int i2 = 0; i2 < animationPlan.mAnims.size(); i2++) {
            ITransitionAnimation iTransitionAnimationKeyAt = animationPlan.mAnims.keyAt(i2);
            transitionState.mAnimations.add(iTransitionAnimationKeyAt);
            for (int i3 = 0; i3 < animationPlan.mAnims.valueAt(i2).getChanges().size(); i3++) {
                WindowContainerToken container = ((TransitionInfo.Change) animationPlan.mAnims.valueAt(i2).getChanges().get(i3)).getContainer();
                int iFindAnimatingContainer = findAnimatingContainer(container);
                ArrayList<AnimatingContainer> arrayList = this.mContainers;
                if (iFindAnimatingContainer < 0) {
                    arrayList.add(new AnimatingContainer(container, iTransitionAnimationKeyAt));
                } else {
                    animationPlan.mToDetach.computeIfAbsent(arrayList.get(iFindAnimatingContainer).mAnimation, new TransitionMixpatcher$$ExternalSyntheticLambda2()).add(container);
                    this.mContainers.get(iFindAnimatingContainer).mAnimation = iTransitionAnimationKeyAt;
                }
            }
        }
        if (animationPlan.hasPendingTransfer()) {
            startTransfer(transitionState);
        } else {
            startAnimations(transitionState);
        }
    }

    private void executeIdle() {
        int i = 0;
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_MIXPATCHER_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_MIXPATCHER, -5137569031368331232L, 0L, null);
        }
        while (true) {
            int size = this.mRunWhenIdleQueue.size();
            ArrayList<Runnable> arrayList = this.mRunWhenIdleQueue;
            if (i >= size) {
                arrayList.clear();
                return;
            } else {
                arrayList.get(i).run();
                i++;
            }
        }
    }

    private int findAnimatingContainer(@NonNull WindowContainerToken windowContainerToken) {
        for (int i = 0; i < this.mContainers.size(); i++) {
            if (this.mContainers.get(i).mContainer.equals(windowContainerToken)) {
                return i;
            }
        }
        return -1;
    }

    private static int findTransition(@NonNull IBinder iBinder, @NonNull ArrayList<TransitionState> arrayList) {
        for (int i = 0; i < arrayList.size(); i++) {
            if (arrayList.get(i).mTransition == iBinder) {
                return i;
            }
        }
        return -1;
    }

    private TransitionState getKnownTransition(@NonNull IBinder iBinder) {
        int iFindTransition = findTransition(iBinder, this.mReadyOrder);
        if (iFindTransition >= 0) {
            return this.mReadyOrder.get(iFindTransition);
        }
        int iFindTransition2 = findTransition(iBinder, this.mPending);
        if (iFindTransition2 < 0) {
            return null;
        }
        return this.mPending.get(iFindTransition2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$dispatch$0(WindowContainerToken windowContainerToken) {
        return findAnimatingContainer(windowContainerToken) >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ArrayList lambda$dispatch$1(ITransitionAnimation iTransitionAnimation) {
        return new ArrayList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$onFinish$6(ITransitionAnimation iTransitionAnimation, AnimatingContainer animatingContainer) {
        return animatingContainer.mAnimation == iTransitionAnimation;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startAnimations$5(ITransitionAnimation iTransitionAnimation, SurfaceControl.Transaction transaction) {
        ShellExecutor shellExecutor = this.mMainExecutor;
        TransitionMixpatcher$$ExternalSyntheticLambda3 transitionMixpatcher$$ExternalSyntheticLambda3 = new TransitionMixpatcher$$ExternalSyntheticLambda3();
        transitionMixpatcher$$ExternalSyntheticLambda3.f$0 = this;
        transitionMixpatcher$$ExternalSyntheticLambda3.f$1 = iTransitionAnimation;
        transitionMixpatcher$$ExternalSyntheticLambda3.f$2 = transaction;
        VarHandle.storeStoreFence();
        shellExecutor.execute(transitionMixpatcher$$ExternalSyntheticLambda3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$startTransfer$2(TransitionState transitionState, ArrayList arrayList, List list, Throwable th) {
        transitionState.mPlan.detachPending(arrayList, list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startTransfer$3(TransitionState transitionState) {
        this.mTransferring = null;
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_MIXPATCHER_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_MIXPATCHER, -7251886952496548600L, 1L, Long.valueOf(transitionState.mDebugId));
        }
        startAnimations(transitionState);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @ShellMainThread
    /* renamed from: onFinish, reason: merged with bridge method [inline-methods] */
    public void lambda$startAnimations$4(@NonNull ITransitionAnimation iTransitionAnimation, @Nullable SurfaceControl.Transaction transaction) {
        this.mMainExecutor.assertCurrentThread();
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= this.mPlaying.size()) {
                i2 = -1;
                break;
            } else if (this.mPlaying.get(i2).mAnimations.remove(iTransitionAnimation)) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 < 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("All animations must be associated with a transition");
            return;
        }
        TransitionState transitionState = this.mPlaying.get(i2);
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_MIXPATCHER_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_MIXPATCHER, 6558994061963049279L, 1L, Long.valueOf(transitionState.mDebugId), String.valueOf(iTransitionAnimation.getDebugName()));
        }
        ArrayList<AnimatingContainer> arrayList = this.mContainers;
        TransitionMixpatcher$$ExternalSyntheticLambda0 transitionMixpatcher$$ExternalSyntheticLambda0 = new TransitionMixpatcher$$ExternalSyntheticLambda0(i);
        transitionMixpatcher$$ExternalSyntheticLambda0.f$0 = iTransitionAnimation;
        VarHandle.storeStoreFence();
        arrayList.removeIf(transitionMixpatcher$$ExternalSyntheticLambda0);
        if (transaction != null) {
            transitionState.mFinishT.merge(transaction);
        }
        if (transitionState.mAnimations.isEmpty()) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_MIXPATCHER_enabled[0]) {
                ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_MIXPATCHER, -7871230905907924321L, 1L, Long.valueOf(transitionState.mDebugId));
            }
            this.mPlaying.remove(i2);
            this.mFinished.add(transitionState);
            checkAllFinished();
        }
    }

    private void startAnimations(@NonNull TransitionState transitionState) {
        ArrayMap<ITransitionAnimation, TransitionInfo> arrayMap;
        AnimationPlan animationPlan = transitionState.mPlan;
        transitionState.mPlan = null;
        this.mPlaying.add(transitionState);
        transitionState.mStartT.apply();
        int i = 0;
        while (true) {
            int size = animationPlan.mAnims.size();
            arrayMap = animationPlan.mAnims;
            if (i >= size) {
                break;
            }
            TransitionInfo transitionInfoValueAt = arrayMap.valueAt(i);
            ArrayList arrayList = new ArrayList();
            for (int i2 = 0; i2 < transitionInfoValueAt.getChanges().size(); i2++) {
                WindowAnimationState windowAnimationState = animationPlan.mTransferStates.get(((TransitionInfo.Change) transitionInfoValueAt.getChanges().get(i2)).getContainer());
                if (windowAnimationState == null) {
                    windowAnimationState = new WindowAnimationState();
                }
                arrayList.add(windowAnimationState);
            }
            Transitions.recordReleaseSurfaces(transitionState.mCleanupSurfaces, transitionInfoValueAt.getChanges());
            ITransitionAnimation iTransitionAnimationKeyAt = animationPlan.mAnims.keyAt(i);
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_MIXPATCHER_enabled[0]) {
                ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_MIXPATCHER, -7683918396971139208L, 1L, Long.valueOf(transitionState.mDebugId), String.valueOf(iTransitionAnimationKeyAt.getDebugName()));
            }
            iTransitionAnimationKeyAt.setAnimScaleSetting(this.mAnimScaleSetting);
            TransitionInfo transitionInfoValueAt2 = animationPlan.mAnims.valueAt(i);
            TransitionMixpatcher$$ExternalSyntheticLambda6 transitionMixpatcher$$ExternalSyntheticLambda6 = new TransitionMixpatcher$$ExternalSyntheticLambda6();
            transitionMixpatcher$$ExternalSyntheticLambda6.f$0 = this;
            transitionMixpatcher$$ExternalSyntheticLambda6.f$1 = iTransitionAnimationKeyAt;
            VarHandle.storeStoreFence();
            iTransitionAnimationKeyAt.start(transitionInfoValueAt2, arrayList, transitionMixpatcher$$ExternalSyntheticLambda6);
            i++;
        }
        if (arrayMap.isEmpty()) {
            this.mPlaying.removeLast();
            this.mFinished.add(transitionState);
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_MIXPATCHER_enabled[0]) {
                ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_MIXPATCHER, 4553149050539358610L, 1L, Long.valueOf(transitionState.mDebugId));
            }
            checkAllFinished();
        }
        if (this.mDispatchQueue.isEmpty()) {
            return;
        }
        dispatch((TransitionState) this.mDispatchQueue.removeFirst());
    }

    private void startTransfer(@NonNull TransitionState transitionState) {
        if (!transitionState.mPlan.hasPendingTransfer()) {
            Path$$ExternalSyntheticBUOutline0.m$1("Can't start non-existent transfer");
            return;
        }
        if (!transitionState.mPlan.mPendingDetachments.isEmpty() && ProtoLogImpl_938057023.Cache.WM_SHELL_MIXPATCHER_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_MIXPATCHER, -3360199983719301388L, 5L, Long.valueOf(transitionState.mPlan.mPendingDetachments.size()), Long.valueOf(transitionState.mDebugId));
        }
        ArrayMap<ITransitionAnimation, ArrayList<WindowContainerToken>> arrayMap = transitionState.mPlan.mToDetach;
        if (!arrayMap.isEmpty()) {
            for (int i = 0; i < arrayMap.size(); i++) {
                ArrayList<WindowContainerToken> arrayListValueAt = arrayMap.valueAt(i);
                if (ProtoLogImpl_938057023.Cache.WM_SHELL_MIXPATCHER_enabled[0]) {
                    ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_MIXPATCHER, -6093808961374046328L, 16L, String.valueOf(arrayListValueAt), String.valueOf(arrayMap.keyAt(i).getDebugName()), Long.valueOf(transitionState.mDebugId));
                }
                transitionState.mPlan.mPendingDetachments.addAll(arrayListValueAt);
                DetachResult detachResultDetach = arrayMap.keyAt(i).detach(arrayListValueAt, transitionState.mStartT);
                if (detachResultDetach.isDone()) {
                    transitionState.mPlan.detachPending(arrayListValueAt, (List) detachResultDetach.resultNow());
                } else {
                    TransitionMixpatcher$$ExternalSyntheticLambda4 transitionMixpatcher$$ExternalSyntheticLambda4 = new TransitionMixpatcher$$ExternalSyntheticLambda4();
                    transitionMixpatcher$$ExternalSyntheticLambda4.f$0 = transitionState;
                    transitionMixpatcher$$ExternalSyntheticLambda4.f$1 = arrayListValueAt;
                    VarHandle.storeStoreFence();
                    detachResultDetach.whenCompleteAsync(transitionMixpatcher$$ExternalSyntheticLambda4, this.mMainExecutor);
                }
            }
            arrayMap.clear();
        }
        if (!transitionState.mPlan.hasPendingTransfer()) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_MIXPATCHER_enabled[0]) {
                ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_MIXPATCHER, -1306723488400393829L, 1L, Long.valueOf(transitionState.mDebugId));
            }
            startAnimations(transitionState);
            return;
        }
        this.mTransferring = transitionState;
        AnimationPlan animationPlan = transitionState.mPlan;
        TransitionMixpatcher$$ExternalSyntheticLambda5 transitionMixpatcher$$ExternalSyntheticLambda5 = new TransitionMixpatcher$$ExternalSyntheticLambda5();
        transitionMixpatcher$$ExternalSyntheticLambda5.f$0 = this;
        transitionMixpatcher$$ExternalSyntheticLambda5.f$1 = transitionState;
        VarHandle.storeStoreFence();
        animationPlan.whenAllDetached(transitionMixpatcher$$ExternalSyntheticLambda5);
    }

    private static TransitionState takeTransition(@NonNull IBinder iBinder, @NonNull ArrayList<TransitionState> arrayList) {
        int iFindTransition = findTransition(iBinder, arrayList);
        if (iFindTransition >= 0) {
            return arrayList.remove(iFindTransition);
        }
        return null;
    }

    public void onTransitionReady(@NonNull IBinder iBinder, @NonNull TransitionInfo transitionInfo, @NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceControl.Transaction transaction2) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_MIXPATCHER_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_MIXPATCHER, 7237384668120494094L, 0L, String.valueOf(iBinder), String.valueOf(transitionInfo));
        }
        TransitionState transitionStateTakeTransition = takeTransition(iBinder, this.mPending);
        if (transitionStateTakeTransition == null) {
            if (getKnownTransition(iBinder) != null) {
                Log.wtf(TAG, "Trying to re-dispatch a transition that is no-longer pending #" + transitionInfo.getDebugId() + " " + iBinder);
                return;
            }
            Log.wtf(TAG, "Trying to dispatch an unknown transition #" + transitionInfo.getDebugId() + " " + iBinder);
            return;
        }
        this.mReadyOrder.add(transitionStateTakeTransition);
        transitionStateTakeTransition.mBaseInfo = transitionInfo;
        transitionStateTakeTransition.mDebugId = transitionInfo.getDebugId();
        transitionStateTakeTransition.mStartT = transaction;
        transitionStateTakeTransition.mFinishT = transaction2;
        for (int i = 0; i < transitionInfo.getRootCount(); i++) {
            transitionStateTakeTransition.mCleanupSurfaces.add(transitionInfo.getRoot(i).getLeash());
        }
        if (this.mDispatchQueue.isEmpty() && this.mTransferring == null) {
            dispatch(transitionStateTakeTransition);
            return;
        }
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_MIXPATCHER_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_MIXPATCHER, -2331513270417017260L, 1L, Long.valueOf(transitionInfo.getDebugId()), String.valueOf(iBinder));
        }
        this.mDispatchQueue.add(transitionStateTakeTransition);
    }

    @Deprecated
    public void overridePrePlanner(@NonNull ITransitionPlanner iTransitionPlanner) {
        this.mKeyguardPlanner = iTransitionPlanner;
        this.mSleepPlanner = new ITransitionPlanner(this) { // from class: com.android.wm.shell.transition.TransitionMixpatcher.1
            @Override // com.android.wm.shell.transition.ITransitionPlanner
            @NonNull
            public String getDebugName() {
                return "NoOpSleep";
            }

            @Override // com.android.wm.shell.transition.ITransitionPlanner
            public void plan(@NonNull AnimationPlan animationPlan, @NonNull TransitionInfo transitionInfo, @NonNull IBinder iBinder, @NonNull TransitionInfo transitionInfo2, @NonNull SurfaceControl.Transaction transaction) {
            }
        };
    }

    public void runOnIdle(Runnable runnable) {
        this.mMainExecutor.assertCurrentThread();
        if (this.mReadyOrder.isEmpty() && this.mPending.isEmpty()) {
            runnable.run();
        } else {
            this.mRunWhenIdleQueue.add(runnable);
        }
    }

    public void setAnimScaleSetting(float f) {
        this.mAnimScaleSetting = f;
    }

    public IBinder startTransition(@Nullable IBinder iBinder, int i, @Nullable WindowContainerTransaction windowContainerTransaction, @Nullable List<ITransitionPlanner> list) {
        TransitionState transitionState;
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_MIXPATCHER_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_MIXPATCHER, 5161790970503508636L, 0L, String.valueOf(iBinder), String.valueOf(Transitions.transitTypeToString(i)), String.valueOf(windowContainerTransaction), String.valueOf(list));
        }
        ShellTaskOrganizer shellTaskOrganizer = this.mOrganizer;
        if (iBinder == null) {
            transitionState = new TransitionState(shellTaskOrganizer.startNewTransition(i, windowContainerTransaction));
        } else {
            shellTaskOrganizer.startTransition(iBinder, windowContainerTransaction);
            transitionState = new TransitionState(iBinder);
        }
        transitionState.mInterest = list;
        this.mPending.add(transitionState);
        return transitionState.mTransition;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class InvisiblesPlanner implements ITransitionPlanner {
        private InvisiblesPlanner() {
        }

        @Override // com.android.wm.shell.transition.ITransitionPlanner
        @NonNull
        public String getDebugName() {
            return "Invisibles";
        }

        @Override // com.android.wm.shell.transition.ITransitionPlanner
        @Nullable
        public void plan(@NonNull AnimationPlan animationPlan, @NonNull TransitionInfo transitionInfo, @NonNull IBinder iBinder, @NonNull TransitionInfo transitionInfo2, @NonNull SurfaceControl.Transaction transaction) {
            NoAnimation noAnimation = null;
            for (int iM = DefaultTransitionHelper$$ExternalSyntheticOutline0.m(transitionInfo2, 1); iM >= 0; iM--) {
                TransitionInfo.Change change = (TransitionInfo.Change) transitionInfo2.getChanges().get(iM);
                if (change.hasAllFlags(278528) || change.hasAllFlags(16896) || change.hasAllFlags(294912)) {
                    if (noAnimation == null) {
                        noAnimation = new NoAnimation(TransitionMixpatcher.this.mMainExecutor);
                    }
                    animationPlan.setAnimation(change.getContainer(), noAnimation);
                }
            }
            if (noAnimation == null || !ProtoLogImpl_938057023.Cache.WM_SHELL_MIXPATCHER_enabled[0]) {
                return;
            }
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_MIXPATCHER, 4344709149860247856L, 1L, Long.valueOf(transitionInfo2.getDebugId()));
        }

        public /* synthetic */ InvisiblesPlanner(TransitionMixpatcher transitionMixpatcher, int i) {
            this();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class SleepPlanner implements ITransitionPlanner {
        private SleepPlanner() {
        }

        @Override // com.android.wm.shell.transition.ITransitionPlanner
        @NonNull
        public String getDebugName() {
            return "Sleep";
        }

        @Override // com.android.wm.shell.transition.ITransitionPlanner
        public void plan(@NonNull AnimationPlan animationPlan, @NonNull TransitionInfo transitionInfo, @NonNull IBinder iBinder, @NonNull TransitionInfo transitionInfo2, @NonNull SurfaceControl.Transaction transaction) {
            if (transitionInfo2.getType() == 12 || (transitionInfo2.getFlags() & 2097152) != 0) {
                NoAnimation noAnimation = new NoAnimation(TransitionMixpatcher.this.mMainExecutor);
                TransitionInfo.Change change = new TransitionInfo.Change(TransitionMixpatcher.this.mSleepProxy, new SurfaceControl.Builder().setName("SleepProxy").build());
                transitionInfo2.addChange(change);
                animationPlan.setAnimation(change.getContainer(), noAnimation);
                if (ProtoLogImpl_938057023.Cache.WM_SHELL_MIXPATCHER_enabled[0]) {
                    ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_MIXPATCHER, 4741472149994946026L, 1L, Long.valueOf(transitionInfo2.getDebugId()));
                }
            }
        }

        public /* synthetic */ SleepPlanner(TransitionMixpatcher transitionMixpatcher, int i) {
            this();
        }
    }
}
