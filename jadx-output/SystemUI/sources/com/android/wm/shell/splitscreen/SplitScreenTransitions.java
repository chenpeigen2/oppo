package com.android.wm.shell.splitscreen;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.annotation.NonNull;
import android.annotation.Nullable;
import android.graphics.Rect;
import android.os.IBinder;
import android.util.ArraySet;
import android.view.SurfaceControl;
import android.window.RemoteTransition;
import android.window.TransitionInfo;
import android.window.WindowContainerToken;
import android.window.WindowContainerTransaction;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.protolog.ProtoLogImpl_938057023;
import com.android.systemui.animation.DefaultTransitionHelper$$ExternalSyntheticOutline0;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.split.SplitDecorManager;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.TransactionPool;
import com.android.wm.shell.shared.TransitionUtil;
import com.android.wm.shell.shared.animation.Interpolators;
import com.android.wm.shell.shared.split.SplitScreenConstants;
import com.android.wm.shell.splitscreen.SplitScreen;
import com.android.wm.shell.transition.OneShotRemoteHandler;
import com.android.wm.shell.transition.Transitions;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class SplitScreenTransitions {
    private static final String TAG = "SplitScreenTransitions";
    private SurfaceControl.Transaction mFinishTransaction;
    private final Runnable mOnFinish;
    private SplitScreen.SplitInvocationListener mSplitInvocationListener;
    private Executor mSplitInvocationListenerExecutor;
    private final StageCoordinator mStageCoordinator;
    private final TransactionPool mTransactionPool;
    private final Transitions mTransitions;
    DismissSession mPendingDismiss = null;
    EnterSession mPendingEnter = null;
    TransitSession mPendingResize = null;
    TransitSession mPendingRemotePassthrough = null;
    private IBinder mAnimatingTransition = null;
    private OneShotRemoteHandler mActiveRemoteHandler = null;
    private final ArraySet<Animator> mAnimations = new ArraySet<>();
    private Transitions.TransitionFinishCallback mFinishCallback = null;
    private SplitTransitionAnimations mSplitTransitionAnimations = new SplitTransitionAnimations();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.splitscreen.SplitScreenTransitions$1, reason: invalid class name */
    /* loaded from: classes7.dex */
    class AnonymousClass1 extends AnimatorListenerAdapter {
        public AnonymousClass1() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onAnimationEnd$0(Animator animator) {
            SplitScreenTransitions.this.mAnimations.remove(animator);
            SplitScreenTransitions.this.onFinish(null);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NonNull Animator animator) {
            ShellExecutor mainExecutor = SplitScreenTransitions.this.mTransitions.getMainExecutor();
            SplitScreenTransitions$$ExternalSyntheticLambda7 splitScreenTransitions$$ExternalSyntheticLambda7 = new SplitScreenTransitions$$ExternalSyntheticLambda7(1);
            splitScreenTransitions$$ExternalSyntheticLambda7.f$0 = this;
            splitScreenTransitions$$ExternalSyntheticLambda7.f$1 = animator;
            VarHandle.storeStoreFence();
            mainExecutor.execute(splitScreenTransitions$$ExternalSyntheticLambda7);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.splitscreen.SplitScreenTransitions$2, reason: invalid class name */
    /* loaded from: classes7.dex */
    class AnonymousClass2 extends AnimatorListenerAdapter {
        public AnonymousClass2() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onAnimationEnd$0(Animator animator) {
            SplitScreenTransitions.this.mAnimations.remove(animator);
            SplitScreenTransitions.this.onFinish(null);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NonNull Animator animator) {
            ShellExecutor mainExecutor = SplitScreenTransitions.this.mTransitions.getMainExecutor();
            SplitScreenTransitions$$ExternalSyntheticLambda7 splitScreenTransitions$$ExternalSyntheticLambda7 = new SplitScreenTransitions$$ExternalSyntheticLambda7(2);
            splitScreenTransitions$$ExternalSyntheticLambda7.f$0 = this;
            splitScreenTransitions$$ExternalSyntheticLambda7.f$1 = animator;
            VarHandle.storeStoreFence();
            mainExecutor.execute(splitScreenTransitions$$ExternalSyntheticLambda7);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.splitscreen.SplitScreenTransitions$3, reason: invalid class name */
    /* loaded from: classes7.dex */
    class AnonymousClass3 extends AnimatorListenerAdapter {
        final /* synthetic */ float val$end;
        final /* synthetic */ SurfaceControl val$leash;
        final /* synthetic */ ValueAnimator val$va;

        public AnonymousClass3(SurfaceControl surfaceControl, float f, ValueAnimator valueAnimator) {
            this.val$leash = surfaceControl;
            this.val$end = f;
            this.val$va = valueAnimator;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onAnimationEnd$0(ValueAnimator valueAnimator) {
            SplitScreenTransitions.this.mAnimations.remove(valueAnimator);
            SplitScreenTransitions.this.onFinish(null);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            SurfaceControl.Transaction transactionAcquire = SplitScreenTransitions.this.mTransactionPool.acquire();
            transactionAcquire.setAlpha(this.val$leash, this.val$end);
            transactionAcquire.apply();
            SplitScreenTransitions.this.mTransactionPool.release(transactionAcquire);
            ShellExecutor mainExecutor = SplitScreenTransitions.this.mTransitions.getMainExecutor();
            ValueAnimator valueAnimator = this.val$va;
            SplitScreenTransitions$$ExternalSyntheticLambda7 splitScreenTransitions$$ExternalSyntheticLambda7 = new SplitScreenTransitions$$ExternalSyntheticLambda7(3);
            splitScreenTransitions$$ExternalSyntheticLambda7.f$0 = this;
            splitScreenTransitions$$ExternalSyntheticLambda7.f$1 = valueAnimator;
            VarHandle.storeStoreFence();
            mainExecutor.execute(splitScreenTransitions$$ExternalSyntheticLambda7);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public class DismissSession extends TransitSession {

        @SplitScreen.StageType
        final int mDismissTop;
        final int mReason;

        public DismissSession(SplitScreenTransitions splitScreenTransitions, IBinder iBinder, int i, int i2) {
            super(splitScreenTransitions, iBinder, null, null);
            this.mReason = i;
            this.mDismissTop = i2;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    class EnterSession extends TransitSession {

        @SplitScreenConstants.PersistentSnapPosition
        final int mEnteringPosition;
        final boolean mRequireRootsInTransition;
        final boolean mResizeAnim;

        public EnterSession(SplitScreenTransitions splitScreenTransitions, @Nullable IBinder iBinder, RemoteTransition remoteTransition, int i, boolean z, int i2) {
            super(splitScreenTransitions, iBinder, null, null, remoteTransition, i);
            this.mResizeAnim = z;
            this.mEnteringPosition = i2;
            this.mRequireRootsInTransition = remoteTransition != null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    interface TransitionConsumedCallback {
        void onConsumed(boolean z, SurfaceControl.Transaction transaction);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    interface TransitionFinishedCallback {
        void onFinished(WindowContainerTransaction windowContainerTransaction, SurfaceControl.Transaction transaction);
    }

    public SplitScreenTransitions(@NonNull TransactionPool transactionPool, @NonNull Transitions transitions, @NonNull Runnable runnable, StageCoordinator stageCoordinator) {
        this.mTransactionPool = transactionPool;
        this.mTransitions = transitions;
        this.mOnFinish = runnable;
        this.mStageCoordinator = stageCoordinator;
    }

    @Nullable
    private TransitSession getPendingTransition(IBinder iBinder) {
        if (isPendingEnter(iBinder)) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 3929944391949955522L, 0L, null);
            }
            return this.mPendingEnter;
        }
        if (isPendingDismiss(iBinder)) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, -1314223692559991014L, 0L, null);
            }
            return this.mPendingDismiss;
        }
        if (isPendingResize(iBinder)) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, -7711313386716908935L, 0L, null);
            }
            return this.mPendingResize;
        }
        if (!isPendingPassThrough(iBinder)) {
            return null;
        }
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 1627459327008717711L, 0L, null);
        }
        return this.mPendingRemotePassthrough;
    }

    private void initTransition(@NonNull IBinder iBinder, @NonNull SurfaceControl.Transaction transaction, @NonNull Transitions.TransitionFinishCallback transitionFinishCallback) {
        this.mAnimatingTransition = iBinder;
        this.mFinishTransaction = transaction;
        this.mFinishCallback = transitionFinishCallback;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$playDragDismissAnimation$0() {
        onFinish(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$playDragDismissAnimation$1(Boolean bool) {
        if (bool.booleanValue()) {
            ShellExecutor mainExecutor = this.mTransitions.getMainExecutor();
            SplitScreenTransitions$$ExternalSyntheticLambda0 splitScreenTransitions$$ExternalSyntheticLambda0 = new SplitScreenTransitions$$ExternalSyntheticLambda0(1);
            splitScreenTransitions$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            mainExecutor.execute(splitScreenTransitions$$ExternalSyntheticLambda0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$playResizeAnimation$2() {
        onFinish(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$playResizeAnimation$3(Boolean bool) {
        if (bool.booleanValue()) {
            ShellExecutor mainExecutor = this.mTransitions.getMainExecutor();
            SplitScreenTransitions$$ExternalSyntheticLambda0 splitScreenTransitions$$ExternalSyntheticLambda0 = new SplitScreenTransitions$$ExternalSyntheticLambda0(2);
            splitScreenTransitions$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            mainExecutor.execute(splitScreenTransitions$$ExternalSyntheticLambda0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startDismissAnimation$6(Animator animator) {
        this.mAnimations.remove(animator);
        onFinish(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startDismissAnimation$7(Animator animator) {
        ShellExecutor mainExecutor = this.mTransitions.getMainExecutor();
        SplitScreenTransitions$$ExternalSyntheticLambda7 splitScreenTransitions$$ExternalSyntheticLambda7 = new SplitScreenTransitions$$ExternalSyntheticLambda7(0);
        splitScreenTransitions$$ExternalSyntheticLambda7.f$0 = this;
        splitScreenTransitions$$ExternalSyntheticLambda7.f$1 = animator;
        VarHandle.storeStoreFence();
        mainExecutor.execute(splitScreenTransitions$$ExternalSyntheticLambda7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startEnterTransition$4() {
        this.mSplitInvocationListener.onSplitAnimationInvoked(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startFadeAnimation$5(SurfaceControl surfaceControl, float f, float f2, ValueAnimator valueAnimator) {
        float animatedFraction = valueAnimator.getAnimatedFraction();
        SurfaceControl.Transaction transactionAcquire = this.mTransactionPool.acquire();
        transactionAcquire.setAlpha(surfaceControl, (f2 * animatedFraction) + ((1.0f - animatedFraction) * f));
        transactionAcquire.apply();
        this.mTransactionPool.release(transactionAcquire);
    }

    private void playInternalAnimation(@NonNull IBinder iBinder, @NonNull TransitionInfo transitionInfo, @NonNull SurfaceControl.Transaction transaction, @NonNull WindowContainerToken windowContainerToken, @NonNull WindowContainerToken windowContainerToken2, @NonNull WindowContainerToken windowContainerToken3) {
        boolean z;
        WindowContainerToken windowContainerToken4 = windowContainerToken;
        boolean z2 = true;
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 1762009573334400102L, 1L, Long.valueOf(transitionInfo.getDebugId()));
        }
        boolean zIsPendingEnter = isPendingEnter(iBinder);
        boolean zIsPendingDismiss = isPendingDismiss(iBinder);
        int iM = DefaultTransitionHelper$$ExternalSyntheticOutline0.m(transitionInfo, 1);
        while (iM >= 0) {
            TransitionInfo.Change change = (TransitionInfo.Change) transitionInfo.getChanges().get(iM);
            SurfaceControl leash = change.getLeash();
            int mode = ((TransitionInfo.Change) transitionInfo.getChanges().get(iM)).getMode();
            int iRootIndexFor = TransitionUtil.rootIndexFor(change, transitionInfo);
            if (mode != 6 || change.getParent() == null || change.getTaskInfo() == null) {
                z = z2;
            } else {
                z = z2;
                TransitionInfo.Change change2 = transitionInfo.getChange(change.getParent());
                transaction.show(change2.getLeash());
                transaction.setAlpha(change2.getLeash(), 1.0f);
                transaction.reparent(change2.getLeash(), transitionInfo.getRoot(iRootIndexFor).getLeash());
                transaction.setLayer(change2.getLeash(), transitionInfo.getChanges().size() - iM);
                this.mFinishTransaction.reparent(leash, change2.getLeash());
                this.mFinishTransaction.setPosition(leash, change.getEndRelOffset().x, change.getEndRelOffset().y);
            }
            boolean zEquals = windowContainerToken3.equals(change.getContainer());
            boolean zEquals2 = windowContainerToken4.equals(change.getContainer());
            boolean zEquals3 = windowContainerToken2.equals(change.getContainer());
            boolean z3 = zIsPendingEnter;
            boolean z4 = zIsPendingDismiss;
            boolean z5 = change.getFlags() == 67108864 ? z : false;
            boolean zEquals4 = windowContainerToken4.equals(change.getParent());
            boolean zEquals5 = windowContainerToken2.equals(change.getParent());
            if (z3 && (zEquals4 || zEquals5)) {
                this.mFinishTransaction.setPosition(leash, change.getEndRelOffset().x, change.getEndRelOffset().y);
                this.mFinishTransaction.setCrop(leash, null);
            } else if (zEquals) {
                transaction.setAlpha(leash, 1.0f);
                transaction.show(leash);
            } else if ((z3 && zEquals2) || zEquals3) {
                transaction.setPosition(leash, change.getEndAbsBounds().left, change.getEndAbsBounds().top);
                transaction.setWindowCrop(leash, change.getEndAbsBounds().width(), change.getEndAbsBounds().height());
            } else if (z5) {
                transaction.setPosition(leash, change.getEndAbsBounds().left, change.getEndAbsBounds().top);
                transaction.setLayer(leash, Integer.MAX_VALUE);
                transaction.show(leash);
            }
            if (!zEquals && !zEquals2 && !zEquals3 && ((change.getTaskInfo() != null || z5) && ((!z3 || !this.mPendingEnter.mResizeAnim) && (!z4 || this.mPendingDismiss.mReason != 4)))) {
                if (!TransitionUtil.isOpeningType(transitionInfo.getType()) && TransitionUtil.isClosingMode(mode)) {
                    startFadeAnimation(leash, false);
                } else if (mode == 6 && change.getSnapshot() != null) {
                    transaction.reparent(change.getSnapshot(), transitionInfo.getRoot(iRootIndexFor).getLeash());
                    transaction.setLayer(change.getSnapshot(), transitionInfo.getChanges().size() + 1);
                    transaction.setPosition(change.getSnapshot(), change.getStartAbsBounds().left, change.getStartAbsBounds().top);
                    transaction.show(change.getSnapshot());
                    startFadeAnimation(change.getSnapshot(), false);
                }
            }
            iM--;
            windowContainerToken4 = windowContainerToken;
            z2 = z;
            zIsPendingEnter = z3;
            zIsPendingDismiss = z4;
        }
        transaction.apply();
        onFinish(null);
    }

    private void startDismissAnimation(@NonNull TransitionInfo.Change change, @NonNull SurfaceControl.Transaction transaction) {
        Rect rect = new Rect();
        Rect rect2 = new Rect();
        this.mStageCoordinator.getStageBounds(rect, rect2);
        float radius = this.mStageCoordinator.getRoundedCorner() != null ? r0.getRadius() : 0.0f;
        SplitTransitionAnimations splitTransitionAnimations = this.mSplitTransitionAnimations;
        SplitScreenTransitions$$ExternalSyntheticLambda4 splitScreenTransitions$$ExternalSyntheticLambda4 = new SplitScreenTransitions$$ExternalSyntheticLambda4(1);
        splitScreenTransitions$$ExternalSyntheticLambda4.f$0 = this;
        VarHandle.storeStoreFence();
        Animator animatorBuildDismissAnimation = splitTransitionAnimations.buildDismissAnimation(change, transaction, rect, rect2, radius, splitScreenTransitions$$ExternalSyntheticLambda4);
        if (animatorBuildDismissAnimation != null) {
            this.mAnimations.add(animatorBuildDismissAnimation);
            animatorBuildDismissAnimation.start();
        }
    }

    private void startFadeAnimation(@NonNull SurfaceControl surfaceControl, boolean z) {
        float f = z ? 1.0f : 0.0f;
        float f2 = 1.0f - f;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f2, f);
        valueAnimatorOfFloat.setDuration(133L);
        valueAnimatorOfFloat.setInterpolator(z ? Interpolators.ALPHA_IN : Interpolators.ALPHA_OUT);
        SplitScreenTransitions$$ExternalSyntheticLambda1 splitScreenTransitions$$ExternalSyntheticLambda1 = new SplitScreenTransitions$$ExternalSyntheticLambda1();
        splitScreenTransitions$$ExternalSyntheticLambda1.f$0 = this;
        splitScreenTransitions$$ExternalSyntheticLambda1.f$1 = surfaceControl;
        splitScreenTransitions$$ExternalSyntheticLambda1.f$2 = f2;
        splitScreenTransitions$$ExternalSyntheticLambda1.f$3 = f;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(splitScreenTransitions$$ExternalSyntheticLambda1);
        valueAnimatorOfFloat.addListener(new AnonymousClass3(surfaceControl, f, valueAnimatorOfFloat));
        this.mAnimations.add(valueAnimatorOfFloat);
        valueAnimatorOfFloat.start();
    }

    public boolean end() {
        if (this.mActiveRemoteHandler != null) {
            return false;
        }
        ArrayList arrayList = new ArrayList(this.mAnimations);
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((Animator) arrayList.get(size)).end();
        }
        return true;
    }

    @VisibleForTesting
    public SplitTransitionAnimations getSplitTransitionAnimations() {
        return this.mSplitTransitionAnimations;
    }

    @VisibleForTesting
    public boolean hasActiveRemoteHandler() {
        return this.mActiveRemoteHandler != null;
    }

    public boolean isPendingDismiss(IBinder iBinder) {
        DismissSession dismissSession = this.mPendingDismiss;
        return dismissSession != null && dismissSession.mTransition == iBinder;
    }

    public boolean isPendingEnter(IBinder iBinder) {
        EnterSession enterSession = this.mPendingEnter;
        return enterSession != null && enterSession.mTransition == iBinder;
    }

    public boolean isPendingPassThrough(IBinder iBinder) {
        TransitSession transitSession = this.mPendingRemotePassthrough;
        return transitSession != null && transitSession.mTransition == iBinder;
    }

    public boolean isPendingResize(IBinder iBinder) {
        TransitSession transitSession = this.mPendingResize;
        return transitSession != null && transitSession.mTransition == iBinder;
    }

    public boolean isPendingTransition(IBinder iBinder) {
        return getPendingTransition(iBinder) != null;
    }

    public void mergeAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, IBinder iBinder2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        if (iBinder2 != this.mAnimatingTransition) {
            return;
        }
        OneShotRemoteHandler oneShotRemoteHandler = this.mActiveRemoteHandler;
        if (oneShotRemoteHandler != null) {
            oneShotRemoteHandler.mergeAnimation(iBinder, transitionInfo, transaction, transaction2, iBinder2, transitionFinishCallback);
            return;
        }
        ArrayList arrayList = new ArrayList(this.mAnimations);
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((Animator) arrayList.get(size)).end();
        }
    }

    public void onFinish(WindowContainerTransaction windowContainerTransaction) {
        if (this.mAnimations.isEmpty()) {
            if (windowContainerTransaction == null) {
                windowContainerTransaction = new WindowContainerTransaction();
            }
            if (isPendingEnter(this.mAnimatingTransition)) {
                this.mPendingEnter.onFinished(windowContainerTransaction, this.mFinishTransaction);
                this.mPendingEnter = null;
                if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
                    ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 619325938945047095L, 0L, null);
                }
            } else if (isPendingDismiss(this.mAnimatingTransition)) {
                this.mPendingDismiss.onFinished(windowContainerTransaction, this.mFinishTransaction);
                this.mPendingDismiss = null;
                if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
                    ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 3953471079119598503L, 0L, null);
                }
            } else if (isPendingResize(this.mAnimatingTransition)) {
                this.mPendingResize.onFinished(windowContainerTransaction, this.mFinishTransaction);
                this.mPendingResize = null;
                if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
                    ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, -5975192824424219031L, 0L, null);
                }
            } else if (isPendingPassThrough(this.mAnimatingTransition)) {
                this.mPendingRemotePassthrough.onFinished(windowContainerTransaction, this.mFinishTransaction);
                this.mPendingRemotePassthrough = null;
                if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
                    ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 6666552884816591818L, 0L, null);
                }
            }
            this.mActiveRemoteHandler = null;
            this.mAnimatingTransition = null;
            this.mOnFinish.run();
            Transitions.TransitionFinishCallback transitionFinishCallback = this.mFinishCallback;
            if (transitionFinishCallback != null) {
                this.mFinishCallback = null;
                transitionFinishCallback.onTransitionFinished(null);
            }
            if (windowContainerTransaction.isEmpty()) {
                return;
            }
            this.mTransitions.startTransition(Transitions.TRANSIT_SPLIT_CANCEL, windowContainerTransaction, this.mStageCoordinator);
        }
    }

    public void onTransitionConsumed(@NonNull IBinder iBinder, boolean z, @Nullable SurfaceControl.Transaction transaction) {
        if (isPendingEnter(iBinder)) {
            if (!z) {
                this.mStageCoordinator.finishEnterSplitScreen(transaction);
            }
            this.mPendingEnter.onConsumed(z, transaction);
            this.mPendingEnter = null;
            this.mStageCoordinator.notifySplitAnimationStatus(false);
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, -6820546117650467136L, 0L, null);
            }
        } else if (isPendingDismiss(iBinder)) {
            this.mPendingDismiss.onConsumed(z, transaction);
            this.mPendingDismiss = null;
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 5648275469297727409L, 0L, null);
            }
        } else if (isPendingResize(iBinder)) {
            this.mPendingResize.onConsumed(z, transaction);
            this.mPendingResize = null;
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, -555665995816094727L, 0L, null);
            }
        } else if (isPendingPassThrough(iBinder)) {
            this.mPendingRemotePassthrough.onConsumed(z, transaction);
            this.mPendingRemotePassthrough.mRemoteHandler.onTransitionConsumed(iBinder, z, transaction);
            this.mPendingRemotePassthrough = null;
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 3690820204750712967L, 0L, null);
            }
        }
        OneShotRemoteHandler oneShotRemoteHandler = this.mActiveRemoteHandler;
        if (oneShotRemoteHandler != null) {
            oneShotRemoteHandler.onTransitionConsumed(iBinder, z, transaction);
        }
    }

    public void playAnimation(@NonNull IBinder iBinder, @NonNull TransitionInfo transitionInfo, @NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceControl.Transaction transaction2, @NonNull Transitions.TransitionFinishCallback transitionFinishCallback, @NonNull WindowContainerToken windowContainerToken, @NonNull WindowContainerToken windowContainerToken2, @NonNull WindowContainerToken windowContainerToken3) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 8470564445513330979L, 1L, Long.valueOf(transitionInfo.getDebugId()));
        }
        initTransition(iBinder, transaction2, transitionFinishCallback);
        TransitSession pendingTransition = getPendingTransition(iBinder);
        if (pendingTransition != null) {
            if (pendingTransition.mCanceled) {
                transaction.apply();
                onFinish(null);
                return;
            }
            OneShotRemoteHandler oneShotRemoteHandler = pendingTransition.mRemoteHandler;
            if (oneShotRemoteHandler != null) {
                this.mActiveRemoteHandler = oneShotRemoteHandler;
                SplitScreenTransitions$$ExternalSyntheticLambda2 splitScreenTransitions$$ExternalSyntheticLambda2 = new SplitScreenTransitions$$ExternalSyntheticLambda2();
                splitScreenTransitions$$ExternalSyntheticLambda2.f$0 = this;
                VarHandle.storeStoreFence();
                if (oneShotRemoteHandler.startAnimation(iBinder, transitionInfo, transaction, transaction2, splitScreenTransitions$$ExternalSyntheticLambda2)) {
                    return;
                } else {
                    this.mActiveRemoteHandler = null;
                }
            }
        }
        playInternalAnimation(iBinder, transitionInfo, transaction, windowContainerToken, windowContainerToken2, windowContainerToken3);
    }

    public void playDragDismissAnimation(@NonNull IBinder iBinder, @NonNull TransitionInfo transitionInfo, @NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceControl.Transaction transaction2, @NonNull Transitions.TransitionFinishCallback transitionFinishCallback, @NonNull WindowContainerToken windowContainerToken, @NonNull SplitDecorManager splitDecorManager, @NonNull WindowContainerToken windowContainerToken2) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 1705002808180947736L, 1L, Long.valueOf(transitionInfo.getDebugId()));
        }
        initTransition(iBinder, transaction2, transitionFinishCallback);
        for (int iM = DefaultTransitionHelper$$ExternalSyntheticOutline0.m(transitionInfo, 1); iM >= 0; iM--) {
            TransitionInfo.Change change = (TransitionInfo.Change) transitionInfo.getChanges().get(iM);
            SurfaceControl leash = change.getLeash();
            if (windowContainerToken.equals(change.getContainer())) {
                transaction.setAlpha(leash, 1.0f);
                transaction.show(leash);
                int i = 0;
                SplitScreenTransitions$$ExternalSyntheticLambda4 splitScreenTransitions$$ExternalSyntheticLambda4 = new SplitScreenTransitions$$ExternalSyntheticLambda4(i);
                splitScreenTransitions$$ExternalSyntheticLambda4.f$0 = this;
                VarHandle.storeStoreFence();
                splitDecorManager.onResized(transaction, splitScreenTransitions$$ExternalSyntheticLambda4);
                List<Animator> animators = splitDecorManager.getAnimators();
                while (i < animators.size()) {
                    animators.get(i).addListener(new AnonymousClass1());
                    i++;
                }
                this.mAnimations.addAll(animators);
            } else if (windowContainerToken2.equals(change.getContainer())) {
                transaction.setLayer(leash, Integer.MAX_VALUE);
                transaction.setAlpha(leash, 1.0f);
                transaction.show(leash);
            }
        }
        transaction.apply();
        transaction2.apply();
        onFinish(null);
    }

    public void playResizeAnimation(@NonNull IBinder iBinder, @NonNull TransitionInfo transitionInfo, @NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceControl.Transaction transaction2, @NonNull Transitions.TransitionFinishCallback transitionFinishCallback, @NonNull Map<WindowContainerToken, SplitDecorManager> map) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, -8615838818752709148L, 1L, Long.valueOf(transitionInfo.getDebugId()));
        }
        initTransition(iBinder, transaction2, transitionFinishCallback);
        Set<WindowContainerToken> setKeySet = map.keySet();
        for (int iM = DefaultTransitionHelper$$ExternalSyntheticOutline0.m(transitionInfo, 1); iM >= 0; iM--) {
            TransitionInfo.Change change = (TransitionInfo.Change) transitionInfo.getChanges().get(iM);
            if (setKeySet.contains(change.getContainer())) {
                SurfaceControl leash = change.getLeash();
                transaction.setPosition(leash, change.getEndAbsBounds().left, change.getEndAbsBounds().top);
                transaction.setWindowCrop(leash, change.getEndAbsBounds().width(), change.getEndAbsBounds().height());
                SurfaceControl snapshot = change.getSnapshot();
                if (snapshot != null && snapshot.isValid()) {
                    SplitDecorManager splitDecorManager = map.get(change.getContainer());
                    splitDecorManager.setScreenshotIfNeeded(snapshot, transaction);
                    SplitScreenTransitions$$ExternalSyntheticLambda4 splitScreenTransitions$$ExternalSyntheticLambda4 = new SplitScreenTransitions$$ExternalSyntheticLambda4(2);
                    splitScreenTransitions$$ExternalSyntheticLambda4.f$0 = this;
                    VarHandle.storeStoreFence();
                    splitDecorManager.onResized(transaction, splitScreenTransitions$$ExternalSyntheticLambda4);
                    List<Animator> animators = splitDecorManager.getAnimators();
                    for (int i = 0; i < animators.size(); i++) {
                        animators.get(i).addListener(new AnonymousClass2());
                    }
                    this.mAnimations.addAll(animators);
                } else if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
                    ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, -1113371615301061542L, 0L, String.valueOf(change));
                }
            }
        }
        transaction.apply();
        onFinish(null);
    }

    public void registerSplitAnimListener(@NonNull SplitScreen.SplitInvocationListener splitInvocationListener, @NonNull Executor executor) {
        this.mSplitInvocationListener = splitInvocationListener;
        this.mSplitInvocationListenerExecutor = executor;
    }

    public void setDismissTransition(@NonNull IBinder iBinder, @SplitScreen.StageType int i, int i2) {
        this.mPendingDismiss = new DismissSession(this, iBinder, i2, i);
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, -2018661040764077535L, 0L, String.valueOf(SplitScreenController.exitReasonToString(i2)), String.valueOf(SplitScreen.stageTypeToString(i)));
        }
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, -8087615531821482454L, 0L, String.valueOf(SplitScreenController.exitReasonToString(i2)), String.valueOf(SplitScreen.stageTypeToString(i)));
        }
    }

    public void setEnterTransition(@NonNull IBinder iBinder, @Nullable RemoteTransition remoteTransition, int i, boolean z, int i2) {
        this.mPendingEnter = new EnterSession(this, iBinder, remoteTransition, i, z, i2);
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, 4934693592186106874L, 0L, null);
        }
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, -2436541215950487753L, 13L, Long.valueOf(i), Boolean.valueOf(z));
        }
    }

    public void setRemotePassThroughTransition(@NonNull IBinder iBinder, @Nullable RemoteTransition remoteTransition) {
        this.mPendingRemotePassthrough = new TransitSession(this, iBinder, null, null, remoteTransition, Transitions.TRANSIT_SPLIT_PASSTHROUGH);
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, -1486730673797123039L, 0L, null);
        }
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 3031695091370835604L, 1L, 1018L, String.valueOf(remoteTransition));
        }
    }

    public IBinder startDismissTransition(WindowContainerTransaction windowContainerTransaction, Transitions.TransitionHandler transitionHandler, @SplitScreen.StageType int i, int i2) {
        if (this.mPendingDismiss == null) {
            IBinder iBinderStartTransition = this.mTransitions.startTransition(i2 == 4 ? 1006 : 1007, windowContainerTransaction, transitionHandler);
            setDismissTransition(iBinderStartTransition, i, i2);
            return iBinderStartTransition;
        }
        if (!ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
            return null;
        }
        ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, -954926772565557968L, 0L, String.valueOf(SplitScreenController.exitReasonToString(i2)));
        return null;
    }

    public IBinder startEnterTransition(int i, WindowContainerTransaction windowContainerTransaction, @Nullable RemoteTransition remoteTransition, Transitions.TransitionHandler transitionHandler, int i2, boolean z, @SplitScreenConstants.PersistentSnapPosition int i3) {
        int i4 = 0;
        if (this.mPendingEnter != null) {
            if (!ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
                return null;
            }
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, -6020188994636268501L, 0L, null);
            return null;
        }
        Executor executor = this.mSplitInvocationListenerExecutor;
        if (executor != null && this.mSplitInvocationListener != null) {
            SplitScreenTransitions$$ExternalSyntheticLambda0 splitScreenTransitions$$ExternalSyntheticLambda0 = new SplitScreenTransitions$$ExternalSyntheticLambda0(i4);
            splitScreenTransitions$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            executor.execute(splitScreenTransitions$$ExternalSyntheticLambda0);
        }
        if (remoteTransition != null && remoteTransition.getAppThread() != null) {
            windowContainerTransaction.setAnimationDelegate(remoteTransition.getAppThread().asBinder());
        }
        IBinder iBinderStartTransition = this.mTransitions.startTransition(i, windowContainerTransaction, transitionHandler);
        setEnterTransition(iBinderStartTransition, remoteTransition, i2, z, i3);
        return iBinderStartTransition;
    }

    public void startFullscreenTransition(WindowContainerTransaction windowContainerTransaction, @Nullable RemoteTransition remoteTransition) {
        OneShotRemoteHandler oneShotRemoteHandler = new OneShotRemoteHandler(this.mTransitions.getMainExecutor(), this.mTransitions.getLeashManager(), remoteTransition);
        oneShotRemoteHandler.setTransition(this.mTransitions.startTransition(1, windowContainerTransaction, oneShotRemoteHandler));
    }

    public IBinder startResizeTransition(WindowContainerTransaction windowContainerTransaction, Transitions.TransitionHandler transitionHandler, @Nullable TransitionConsumedCallback transitionConsumedCallback, @Nullable TransitionFinishedCallback transitionFinishedCallback) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, 4324715850741661479L, 0L, null);
        }
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 8318624295462056497L, 3L, Boolean.valueOf(this.mPendingResize != null));
        }
        TransitSession transitSession = this.mPendingResize;
        if (transitSession != null) {
            transitSession.cancel(null);
            end();
            onFinish(null);
        }
        IBinder iBinderStartTransition = this.mTransitions.startTransition(6, windowContainerTransaction, transitionHandler);
        this.mPendingResize = new TransitSession(this, iBinderStartTransition, transitionConsumedCallback, transitionFinishedCallback);
        return iBinderStartTransition;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    class TransitSession {
        boolean mCanceled;
        TransitionConsumedCallback mConsumedCallback;
        final int mExtraTransitType;
        TransitionFinishedCallback mFinishedCallback;
        OneShotRemoteHandler mRemoteHandler;
        final IBinder mTransition;

        public TransitSession(SplitScreenTransitions splitScreenTransitions, @Nullable IBinder iBinder, @Nullable TransitionConsumedCallback transitionConsumedCallback, @Nullable TransitionFinishedCallback transitionFinishedCallback, RemoteTransition remoteTransition, int i) {
            this.mTransition = iBinder;
            this.mConsumedCallback = transitionConsumedCallback;
            this.mFinishedCallback = transitionFinishedCallback;
            if (remoteTransition != null) {
                OneShotRemoteHandler oneShotRemoteHandler = new OneShotRemoteHandler(splitScreenTransitions.mTransitions.getMainExecutor(), splitScreenTransitions.mTransitions.getLeashManager(), remoteTransition);
                this.mRemoteHandler = oneShotRemoteHandler;
                oneShotRemoteHandler.setTransition(iBinder);
            }
            this.mExtraTransitType = i;
        }

        public void cancel(@Nullable TransitionFinishedCallback transitionFinishedCallback) {
            this.mCanceled = true;
            setFinishedCallback(transitionFinishedCallback);
        }

        public void onConsumed(boolean z, SurfaceControl.Transaction transaction) {
            TransitionConsumedCallback transitionConsumedCallback = this.mConsumedCallback;
            if (transitionConsumedCallback != null) {
                transitionConsumedCallback.onConsumed(z, transaction);
            }
        }

        public void onFinished(WindowContainerTransaction windowContainerTransaction, SurfaceControl.Transaction transaction) {
            TransitionFinishedCallback transitionFinishedCallback = this.mFinishedCallback;
            if (transitionFinishedCallback != null) {
                transitionFinishedCallback.onFinished(windowContainerTransaction, transaction);
            }
        }

        public void setConsumedCallback(@Nullable TransitionConsumedCallback transitionConsumedCallback) {
            this.mConsumedCallback = transitionConsumedCallback;
        }

        public void setFinishedCallback(@Nullable TransitionFinishedCallback transitionFinishedCallback) {
            this.mFinishedCallback = transitionFinishedCallback;
        }

        public TransitSession(SplitScreenTransitions splitScreenTransitions, @Nullable IBinder iBinder, @Nullable TransitionConsumedCallback transitionConsumedCallback, TransitionFinishedCallback transitionFinishedCallback) {
            this(splitScreenTransitions, iBinder, transitionConsumedCallback, transitionFinishedCallback, null, 0);
        }
    }
}
