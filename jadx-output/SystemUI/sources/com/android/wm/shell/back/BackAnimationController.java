package com.android.wm.shell.back;

import android.animation.ValueAnimator;
import android.annotation.NonNull;
import android.annotation.Nullable;
import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.app.ActivityTaskManager;
import android.app.IActivityTaskManager;
import android.app.TaskInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Point;
import android.graphics.Rect;
import android.hardware.input.InputManager;
import android.hardware.input.KeyGestureEvent;
import android.os.Bundle;
import android.os.Debug;
import android.os.Handler;
import android.os.IBinder;
import android.os.RemoteCallback;
import android.os.RemoteException;
import android.os.SystemClock;
import android.os.Trace;
import android.util.Log;
import android.util.SparseArray;
import android.view.IRemoteAnimationRunner;
import android.view.KeyEvent;
import android.view.RemoteAnimationTarget;
import android.view.SurfaceControl;
import android.view.WindowManager;
import android.window.BackAnimationAdapter;
import android.window.BackMotionEvent;
import android.window.BackNavigationInfo;
import android.window.BackTouchTracker;
import android.window.IBackAnimationFinishedCallback;
import android.window.IBackAnimationHandoffHandler;
import android.window.IBackAnimationRunner;
import android.window.IOnBackInvokedCallback;
import android.window.IRemoteTransitionFinishedCallback;
import android.window.RemoteTransition;
import android.window.TransitionInfo;
import android.window.TransitionRequestInfo;
import android.window.WindowAnimationState;
import android.window.WindowContainerToken;
import android.window.WindowContainerTransaction;
import android.window.WindowOrganizer;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.protolog.ProtoLogImpl_938057023;
import com.android.internal.util.LatencyTracker;
import com.android.internal.view.AppearanceRegion;
import com.android.systemui.animation.DefaultTransitionHelper$$ExternalSyntheticOutline0;
import com.android.systemui.qs.external.TileLifecycleManager$$ExternalSyntheticOutline0;
import com.android.wm.shell.R;
import com.android.wm.shell.back.BackAnimation;
import com.android.wm.shell.back.IBackAnimation;
import com.android.wm.shell.common.ExternalInterfaceBinder;
import com.android.wm.shell.common.RemoteCallable;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.TransitionUtil;
import com.android.wm.shell.shared.annotations.ShellMainThread;
import com.android.wm.shell.sysui.ConfigurationChangeListener;
import com.android.wm.shell.sysui.ShellCommandHandler;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.AdaptiveSmoothShellAnimManager;
import com.android.wm.shell.transition.TransitionLog;
import com.android.wm.shell.transition.Transitions;
import com.oplus.transition.SharedReflectionHelper;
import com.oplus.transition.ShellContinuousTransitionController;
import com.oplus.uifirst.OplusUIFirstManager;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class BackAnimationController implements RemoteCallable<BackAnimationController>, ConfigurationChangeListener {
    private static final int CALLER_DEPTH = 5;
    private static final int FLAG_BLOCK_SHELL_MAIN = 65536;
    private static final int FLAG_DISPATCH_BACKPRESSED = 4096;
    private static final String KEY_GESTURE_ENABLE = "gesture_mistouch_switch_app_enable";
    private static final long MAX_ANIMATION_DURATION = 2000;
    private static final String TAG = "ShellBackPreview";

    @Nullable
    private IOnBackInvokedCallback mActiveCallback;
    private final IActivityTaskManager mActivityTaskManager;
    private final BackAnimationBackground mAnimationBackground;
    private final ValueAnimator.DurationScaleChangeListener mAnimationScaleChangeListener;
    private final Runnable mAnimationTimeoutRunnable;

    @VisibleForTesting
    @Nullable
    RemoteAnimationTarget[] mApps;
    private final BackAnimationImpl mBackAnimation;

    @VisibleForTesting
    BackAnimationAdapter mBackAnimationAdapter;
    private IBackAnimationFinishedCallback mBackAnimationFinishedCallback;
    private boolean mBackAnimationTriggered;

    @VisibleForTesting
    public boolean mBackGestureStarted;

    @Nullable
    private BackNavigationInfo mBackNavigationInfo;

    @VisibleForTesting
    final BackTransitionHandler mBackTransitionHandler;
    private final BackTransitionObserver mBackTransitionObserver;
    private final Context mContext;
    private BackTouchTracker mCurrentTracker;
    private StatusBarCustomizer mCustomizer;
    private boolean mDispatchBackpressed;
    private BackAnimationControllerExt mExt;
    private boolean mGestureFinishedBeforeReady;

    @ShellMainThread
    private final Handler mHandler;
    private final IBackAnimationHandoffHandler mHandoffHandler;
    private final InputManager mInputManager;
    private boolean mIsEdgeLeft;
    private boolean mIsOpenSmartSideBar;
    private final LatencyTracker mLatencyTracker;
    private long mMaxAnimationDuration;

    @VisibleForTesting
    final RemoteCallback mNavigationObserver;
    private final ArrayDeque<NonGestureStartHandler> mNonGestureHandlers;
    private boolean mOnBackStartDispatched;
    private Runnable mPilferPointerCallback;
    private boolean mPointersPilfered;
    private boolean mPostCommitAnimationInProgress;
    private int mPreviousNavigationType;
    private BackTouchTracker mQueuedTracker;
    private boolean mRealCallbackInvoked;
    private boolean mReceivedNullNavigationInfo;
    private final SparseArray<RemoteTransition> mRemoteTransitionDefinition;
    private BackAnimation.TopUiRequest mRequestTopUiCallback;
    private final boolean mRequirePointerPilfer;
    private BackAnimationRunner mRunner;
    private final ShellBackAnimationRegistry mShellBackAnimationRegistry;
    private final ShellCommandHandler mShellCommandHandler;
    private final ShellController mShellController;
    private final ShellExecutor mShellExecutor;
    private boolean mShouldStartOnNextMoveEvent;
    private boolean mThresholdCrossed;

    @VisibleForTesting
    final Rect mTouchableArea;
    private boolean mTrackingLatency;
    private final TransitionIdleRunner mTransitionIdleRunner;
    private final Transitions mTransitions;
    private final WindowManager mWindowManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.back.BackAnimationController$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    class AnonymousClass1 implements RemoteCallback.OnResultListener {
        public AnonymousClass1() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onResult$0(Bundle bundle) {
            if (BackAnimationController.this.mBackGestureStarted && bundle != null && bundle.getBoolean("TouchGestureTransferred")) {
                BackAnimationController backAnimationController = BackAnimationController.this;
                if (!backAnimationController.shouldCancelBackNavigation(backAnimationController.mBackNavigationInfo)) {
                    BackAnimationController.this.mBackNavigationInfo.disableAppProgressGenerationAllowed();
                }
                BackAnimationController.this.tryPilferPointers();
                return;
            }
            BackAnimationController backAnimationController2 = BackAnimationController.this;
            if (!backAnimationController2.mBackGestureStarted || backAnimationController2.mPostCommitAnimationInProgress) {
                return;
            }
            BackAnimationController backAnimationController3 = BackAnimationController.this;
            if (backAnimationController3.mBackGestureStarted && backAnimationController3.mIsOpenSmartSideBar) {
                Log.d(BackAnimationController.TAG, "don`t reset touch tracker for open smart side bar!");
                BackAnimationController.this.mIsOpenSmartSideBar = false;
                return;
            }
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_BACK_PREVIEW_enabled[2]) {
                ProtoLogImpl_938057023.i(ShellProtoLogGroup.WM_SHELL_BACK_PREVIEW, -4676570246121374196L, 0L, null);
            }
            BackAnimationController.this.setTriggerBack(false);
            BackAnimationController.this.mBackTransitionHandler.onAnimationFinished();
            BackAnimationController.this.resetTouchTracker(true);
            BackAnimationController.this.mShellExecutor.removeCallbacks(BackAnimationController.this.mAnimationTimeoutRunnable);
        }

        public void onResult(@Nullable Bundle bundle) {
            Log.i(BackAnimationController.TAG, "navigationObserver onResult mBackGestureStarted:" + BackAnimationController.this.mBackGestureStarted + " mPostCommitAnimationInProgress:" + BackAnimationController.this.mPostCommitAnimationInProgress);
            ShellExecutor shellExecutor = BackAnimationController.this.mShellExecutor;
            BackAnimationController$1$$ExternalSyntheticLambda0 backAnimationController$1$$ExternalSyntheticLambda0 = new BackAnimationController$1$$ExternalSyntheticLambda0(0);
            backAnimationController$1$$ExternalSyntheticLambda0.f$0 = this;
            backAnimationController$1$$ExternalSyntheticLambda0.f$1 = bundle;
            VarHandle.storeStoreFence();
            shellExecutor.execute(backAnimationController$1$$ExternalSyntheticLambda0);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.back.BackAnimationController$3, reason: invalid class name */
    /* loaded from: classes4.dex */
    class AnonymousClass3 extends IBackAnimationRunner.Stub {
        public AnonymousClass3() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onAnimationCancelled$1() throws IllegalAccessException, NoSuchFieldException, IllegalArgumentException {
            ShellBackAnimationRegistry shellBackAnimationRegistry = BackAnimationController.this.mShellBackAnimationRegistry;
            BackNavigationInfo backNavigationInfo = BackAnimationController.this.mBackNavigationInfo;
            BackAnimationController backAnimationController = BackAnimationController.this;
            if (shellBackAnimationRegistry.cancel(backNavigationInfo != null ? backAnimationController.mBackNavigationInfo.getType() : backAnimationController.mPreviousNavigationType)) {
                BackAnimationController backAnimationController2 = BackAnimationController.this;
                if (backAnimationController2.mBackGestureStarted) {
                    return;
                }
                backAnimationController2.invokeOrCancelBack(backAnimationController2.mCurrentTracker);
                BackAnimationController.this.mShellExecutor.removeCallbacks(BackAnimationController.this.mAnimationTimeoutRunnable);
                BackAnimationController.this.resetTouchTracker();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onAnimationStart$0(RemoteAnimationTarget[] remoteAnimationTargetArr, IBackAnimationFinishedCallback iBackAnimationFinishedCallback, IBinder iBinder) {
            BackAnimationController.this.endLatencyTracking();
            if (!BackAnimationController.validateAnimationTargets(remoteAnimationTargetArr)) {
                Log.e(BackAnimationController.TAG, "Invalid animation targets!");
                return;
            }
            BackAnimationController.this.mBackAnimationFinishedCallback = iBackAnimationFinishedCallback;
            BackAnimationController.this.mApps = remoteAnimationTargetArr;
            Log.w(BackAnimationController.TAG, "BackAnimationAdapter onAnimationStart executed");
            if (iBinder != null) {
                Log.e(BackAnimationController.TAG, "already start Shell Transition, no need start legacy animation");
            } else {
                BackAnimationController.this.kickStartAnimation();
            }
        }

        public void onAnimationCancelled() {
            ShellExecutor shellExecutor = BackAnimationController.this.mShellExecutor;
            BackAnimationController$3$$ExternalSyntheticLambda1 backAnimationController$3$$ExternalSyntheticLambda1 = new BackAnimationController$3$$ExternalSyntheticLambda1(0);
            backAnimationController$3$$ExternalSyntheticLambda1.f$0 = this;
            VarHandle.storeStoreFence();
            shellExecutor.execute(backAnimationController$3$$ExternalSyntheticLambda1);
        }

        public void onAnimationStart(RemoteAnimationTarget[] remoteAnimationTargetArr, IBinder iBinder, IBackAnimationFinishedCallback iBackAnimationFinishedCallback) {
            ConstraintSet$$ExternalSyntheticOutline0.m(new StringBuilder("BackAnimationAdapter onAnimationStart apps: "), Arrays.toString(remoteAnimationTargetArr), BackAnimationController.TAG);
            ShellExecutor shellExecutor = BackAnimationController.this.mShellExecutor;
            BackAnimationController$3$$ExternalSyntheticLambda0 backAnimationController$3$$ExternalSyntheticLambda0 = new BackAnimationController$3$$ExternalSyntheticLambda0();
            backAnimationController$3$$ExternalSyntheticLambda0.f$0 = this;
            backAnimationController$3$$ExternalSyntheticLambda0.f$1 = remoteAnimationTargetArr;
            backAnimationController$3$$ExternalSyntheticLambda0.f$2 = iBackAnimationFinishedCallback;
            backAnimationController$3$$ExternalSyntheticLambda0.f$3 = iBinder;
            VarHandle.storeStoreFence();
            shellExecutor.execute(backAnimationController$3$$ExternalSyntheticLambda0);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public class BackTransitionHandler implements Transitions.TransitionHandler {
        IBinder mClosePrepareTransition;
        boolean mCloseTransitionRequested;
        SurfaceControl.Transaction mFinishOpenTransaction;
        Transitions.TransitionFinishCallback mFinishOpenTransitionCallback;
        Runnable mOnAnimationFinishCallback;
        TransitionInfo mOpenTransitionInfo;
        IBinder mPrepareOpenTransition;
        Transitions.TransitionHandler mTakeoverHandler;
        private final Transitions mTransitions;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.wm.shell.back.BackAnimationController$BackTransitionHandler$1, reason: invalid class name */
        /* loaded from: classes7.dex */
        class AnonymousClass1 extends IRemoteTransitionFinishedCallback.Stub {
            final /* synthetic */ Transitions.TransitionFinishCallback val$finishCallback;
            final /* synthetic */ RemoteTransition val$remote;
            final /* synthetic */ SurfaceControl.Transaction val$startT;
            final /* synthetic */ IBinder val$transition;

            public AnonymousClass1(SurfaceControl.Transaction transaction, IBinder iBinder, RemoteTransition remoteTransition, Transitions.TransitionFinishCallback transitionFinishCallback) {
                this.val$startT = transaction;
                this.val$transition = iBinder;
                this.val$remote = remoteTransition;
                this.val$finishCallback = transitionFinishCallback;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public /* synthetic */ void lambda$onTransitionFinished$0(SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, IBinder iBinder, RemoteTransition remoteTransition, Transitions.TransitionFinishCallback transitionFinishCallback) throws IllegalAccessException, NoSuchFieldException, IllegalArgumentException {
                TransitionLog.always("ShellBackPreview mergeAnimation finish callback for sct " + transaction);
                AdaptiveSmoothShellAnimManager.getInstance().setBackPredictiveToRemoteContinuous(true);
                transaction2.apply();
                SurfaceControl.Transaction transaction3 = transaction != null ? new SurfaceControl.Transaction() : null;
                if (transaction != null) {
                    TransitionLog.always("ShellBackPreview sct tx = " + transaction.getId() + " tmp tx = " + transaction3.getId());
                    transaction3.merge(transaction);
                }
                StringBuilder sbM = TileLifecycleManager$$ExternalSyntheticOutline0.m(iBinder, BackAnimationController.TAG, ", onTransitionFinished, finishTransaction");
                sbM.append(BackTransitionHandler.this.mFinishOpenTransaction);
                TransitionLog.always(sbM.toString());
                BackTransitionHandler.this.mTransitions.getRemoteTransitionHandler().unhandleDeathForPredictive(remoteTransition.asBinder(), transitionFinishCallback);
                if (transaction3 != null) {
                    SurfaceControl.Transaction transaction4 = BackTransitionHandler.this.mFinishOpenTransaction;
                    if (transaction4 == null || transaction4.mNativeObject == 0) {
                        TransitionLog.always(" finishTransaction Closed ");
                    } else {
                        TransitionLog.always("ShellBackPreview mFinishOpenTransaction tx = " + BackTransitionHandler.this.mFinishOpenTransaction.getId());
                        BackTransitionHandler.this.mFinishOpenTransaction.merge(transaction3);
                    }
                    transaction3.close();
                }
                BackAnimationRunner backAnimationRunner = BackAnimationController.this.mRunner;
                BackTransitionHandler backTransitionHandler = BackTransitionHandler.this;
                if (backAnimationRunner == null) {
                    BackAnimationController.this.finishBackAnimation();
                } else {
                    BackAnimationController.this.mRunner.onAnimationFinish(BackAnimationController.this.mRunner.getRemoteCallback());
                    TransitionLog.always(" onAnimationFinish in merge");
                }
            }

            public void onTransitionFinished(WindowContainerTransaction windowContainerTransaction, SurfaceControl.Transaction transaction) {
                ShellExecutor shellExecutor = BackAnimationController.this.mShellExecutor;
                SurfaceControl.Transaction transaction2 = this.val$startT;
                IBinder iBinder = this.val$transition;
                RemoteTransition remoteTransition = this.val$remote;
                Transitions.TransitionFinishCallback transitionFinishCallback = this.val$finishCallback;
                BackAnimationController$BackTransitionHandler$1$$ExternalSyntheticLambda0 backAnimationController$BackTransitionHandler$1$$ExternalSyntheticLambda0 = new BackAnimationController$BackTransitionHandler$1$$ExternalSyntheticLambda0();
                backAnimationController$BackTransitionHandler$1$$ExternalSyntheticLambda0.f$0 = this;
                backAnimationController$BackTransitionHandler$1$$ExternalSyntheticLambda0.f$1 = transaction;
                backAnimationController$BackTransitionHandler$1$$ExternalSyntheticLambda0.f$2 = transaction2;
                backAnimationController$BackTransitionHandler$1$$ExternalSyntheticLambda0.f$3 = iBinder;
                backAnimationController$BackTransitionHandler$1$$ExternalSyntheticLambda0.f$4 = remoteTransition;
                backAnimationController$BackTransitionHandler$1$$ExternalSyntheticLambda0.f$5 = transitionFinishCallback;
                VarHandle.storeStoreFence();
                shellExecutor.execute(backAnimationController$BackTransitionHandler$1$$ExternalSyntheticLambda0);
            }
        }

        public BackTransitionHandler(Transitions transitions) {
            this.mTransitions = transitions;
            transitions.setBackAnimTransitionHandler(this);
            AdaptiveSmoothShellAnimManager.getInstance().setBackAnimTransitionHandler(this);
        }

        private void applyAndFinish(@NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceControl.Transaction transaction2, @NonNull Transitions.TransitionFinishCallback transitionFinishCallback) {
            applyFinishOpenTransition();
            transaction.apply();
            transaction2.apply();
            transitionFinishCallback.onTransitionFinished(null);
            this.mCloseTransitionRequested = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean canHandOffAnimation() {
            return this.mTakeoverHandler != null;
        }

        private void cleanUpInternalState() {
            this.mOpenTransitionInfo = null;
            this.mPrepareOpenTransition = null;
            this.mFinishOpenTransaction = null;
            this.mFinishOpenTransitionCallback = null;
            this.mTakeoverHandler = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void handOffAnimation(RemoteAnimationTarget[] remoteAnimationTargetArr, WindowAnimationState[] windowAnimationStateArr) {
            if (this.mTakeoverHandler == null) {
                if (ProtoLogImpl_938057023.Cache.WM_SHELL_BACK_PREVIEW_enabled[4]) {
                    ProtoLogImpl_938057023.e(ShellProtoLogGroup.WM_SHELL_BACK_PREVIEW, -8708076958855907050L, 0L, null);
                    return;
                }
                return;
            }
            if (remoteAnimationTargetArr.length != windowAnimationStateArr.length) {
                if (ProtoLogImpl_938057023.Cache.WM_SHELL_BACK_PREVIEW_enabled[4]) {
                    ProtoLogImpl_938057023.e(ShellProtoLogGroup.WM_SHELL_BACK_PREVIEW, -9134176282565263384L, 0L, null);
                    return;
                }
                return;
            }
            WindowAnimationState[] windowAnimationStateArr2 = new WindowAnimationState[this.mOpenTransitionInfo.getChanges().size()];
            for (int i = 0; i < this.mOpenTransitionInfo.getChanges().size(); i++) {
                ActivityManager.RunningTaskInfo taskInfo = ((TransitionInfo.Change) this.mOpenTransitionInfo.getChanges().get(i)).getTaskInfo();
                if (taskInfo != null) {
                    int i2 = 0;
                    while (true) {
                        if (i2 >= remoteAnimationTargetArr.length) {
                            break;
                        }
                        if (taskInfo.taskId == remoteAnimationTargetArr[i2].taskId) {
                            windowAnimationStateArr2[i] = windowAnimationStateArr[i2];
                            break;
                        }
                        i2++;
                    }
                }
            }
            this.mTakeoverHandler.takeOverAnimation(this.mPrepareOpenTransition, this.mOpenTransitionInfo, new SurfaceControl.Transaction(), this.mFinishOpenTransitionCallback, windowAnimationStateArr2);
            cleanUpInternalState();
        }

        private boolean isSurfaceValid(SurfaceControl surfaceControl) {
            return surfaceControl != null && surfaceControl.isValid();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$handleCloseTransition$1(SurfaceControl.Transaction transaction, Transitions.TransitionFinishCallback transitionFinishCallback) {
            transaction.apply();
            transitionFinishCallback.onTransitionFinished(null);
            this.mCloseTransitionRequested = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$mergeAnimation$0() {
            applyFinishOpenTransition();
            this.mCloseTransitionRequested = false;
        }

        private void mergePendingTransitions(TransitionInfo transitionInfo) {
            if (this.mOpenTransitionInfo == null) {
                return;
            }
            if (AdaptiveSmoothShellAnimManager.getInstance().shouldSkipMergePendingTransitions(transitionInfo, this.mOpenTransitionInfo)) {
                Log.d(BackAnimationController.TAG, " shouldSkipMergePendingTransitions for " + transitionInfo);
                return;
            }
            TransitionInfo transitionInfo2 = this.mOpenTransitionInfo;
            ArrayList arrayList = new ArrayList();
            int i = 0;
            boolean z = false;
            for (int iM = DefaultTransitionHelper$$ExternalSyntheticOutline0.m(transitionInfo2, 1); iM >= 0; iM--) {
                TransitionInfo.Change change = (TransitionInfo.Change) transitionInfo2.getChanges().get(iM);
                if (change.hasFlags(131072) && TransitionUtil.isOpeningMode(change.getMode())) {
                    ComponentName componentNameFindComponentName = BackAnimationController.findComponentName(change);
                    int iFindTaskId = BackAnimationController.findTaskId(change);
                    WindowContainerToken windowContainerTokenFindToken = BackAnimationController.findToken(change);
                    if (componentNameFindComponentName != null || iFindTaskId != -1 || windowContainerTokenFindToken != null) {
                        arrayList.add(change.getLeash());
                        if (change.hasFlags(1)) {
                            z = true;
                        }
                    }
                }
            }
            if (arrayList.isEmpty()) {
                Log.e(BackAnimationController.TAG, "Unable to merge following transition, cannot find the gesture animated target from the open transition=" + this.mOpenTransitionInfo);
                this.mOpenTransitionInfo = null;
                return;
            }
            int size = transitionInfo.getChanges().size();
            int i2 = 0;
            boolean zIsOpeningMode = false;
            while (true) {
                if (i2 >= size) {
                    break;
                }
                TransitionInfo.Change change2 = (TransitionInfo.Change) transitionInfo.getChanges().get(i2);
                if (BackAnimationController.isOpenSurfaceMatched(arrayList, change2)) {
                    if (!change2.hasFlags(131072)) {
                        zIsOpeningMode = TransitionUtil.isOpeningMode(change2.getMode());
                        break;
                    }
                    zIsOpeningMode = !TransitionUtil.isClosingMode(change2.getMode());
                }
                i2++;
            }
            if (zIsOpeningMode) {
                int size2 = transitionInfo.getChanges().size();
                boolean zIsClosingMode = false;
                boolean zIsOpeningMode2 = false;
                while (i < size2) {
                    TransitionInfo.Change change3 = (TransitionInfo.Change) transitionInfo.getChanges().get(i);
                    if (!change3.hasFlags(131072) && BackAnimationController.canBeTransitionTarget(change3)) {
                        int mode = change3.getMode();
                        zIsOpeningMode2 |= TransitionUtil.isOpeningMode(mode);
                        zIsClosingMode |= TransitionUtil.isClosingMode(mode);
                    }
                    i++;
                }
                if (zIsClosingMode && zIsOpeningMode2) {
                    for (int iM2 = DefaultTransitionHelper$$ExternalSyntheticOutline0.m(transitionInfo, 1); iM2 >= 0; iM2--) {
                        TransitionInfo.Change change4 = (TransitionInfo.Change) transitionInfo.getChanges().get(iM2);
                        if (BackAnimationController.isOpenSurfaceMatched(arrayList, change4)) {
                            transitionInfo.getChanges().remove(iM2);
                        } else if (z && change4.hasFlags(2)) {
                            transitionInfo.getChanges().remove(iM2);
                        }
                    }
                }
            } else {
                boolean z2 = false;
                boolean z3 = false;
                boolean zHasFlags = false;
                for (int iM3 = DefaultTransitionHelper$$ExternalSyntheticOutline0.m(transitionInfo, 1); iM3 >= 0; iM3--) {
                    TransitionInfo.Change change5 = (TransitionInfo.Change) transitionInfo.getChanges().get(iM3);
                    if (BackAnimationController.isOpenSurfaceMatched(arrayList, change5)) {
                        if (TransitionUtil.isClosingMode(change5.getMode())) {
                            z3 = true;
                        }
                        zHasFlags = change5.hasFlags(ShellContinuousTransitionController.TRANSIT_FLAG_VIEW_SEAMLESS_REMOTE);
                        AdaptiveSmoothShellAnimManager.getInstance().setWallPaperChangeRemoved((TransitionInfo.Change) transitionInfo.getChanges().remove(iM3), transitionInfo);
                    } else if (z && change5.hasFlags(2)) {
                        transitionInfo.getChanges().remove(iM3);
                    } else if (!z2 && TransitionUtil.isClosingMode(change5.getMode())) {
                        z2 = true;
                    }
                }
                if (!transitionInfo.getChanges().isEmpty() && z2) {
                    int size3 = transitionInfo2.getChanges().size();
                    while (i < size3) {
                        TransitionInfo.Change change6 = (TransitionInfo.Change) transitionInfo2.getChanges().get(i);
                        if (!change6.hasFlags(2)) {
                            if (BackAnimationController.isOpenSurfaceMatched(arrayList, change6)) {
                                if (!z3) {
                                    if (zHasFlags) {
                                        change6.setFlags(change6.getFlags() | ShellContinuousTransitionController.TRANSIT_FLAG_VIEW_SEAMLESS_REMOTE);
                                    }
                                    transitionInfo.getChanges().add(i, change6);
                                }
                            } else if (!change6.hasFlags(131072) || change6.getMode() != 6 || !BackAnimationController.isCloseChangeExist(transitionInfo, change6)) {
                                transitionInfo.getChanges().add(i, change6);
                            }
                        }
                        i++;
                    }
                }
            }
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_BACK_PREVIEW_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BACK_PREVIEW, -3009748146244340534L, 0L, String.valueOf(transitionInfo));
            }
            this.mOpenTransitionInfo = null;
        }

        private void setupAnimHierarchy(TransitionInfo transitionInfo, SurfaceControl.Transaction transaction) {
            int i;
            RemoteAnimationTarget[] remoteAnimationTargetArr;
            int[] iArr = new int[2];
            SurfaceControl[] surfaceControlArr = new SurfaceControl[2];
            if (BackAnimationController.this.mBackNavigationInfo != null && BackAnimationController.this.mBackNavigationInfo.getType() == 3 && (remoteAnimationTargetArr = BackAnimationController.this.mApps) != null) {
                for (int length = remoteAnimationTargetArr.length - 1; length >= 0; length--) {
                    RemoteAnimationTarget remoteAnimationTarget = BackAnimationController.this.mApps[length];
                    int i2 = remoteAnimationTarget.mode;
                    if (i2 == 0) {
                        iArr[0] = remoteAnimationTarget.taskId;
                        surfaceControlArr[0] = remoteAnimationTarget.leash;
                    } else if (i2 == 1) {
                        iArr[1] = remoteAnimationTarget.taskId;
                        surfaceControlArr[1] = remoteAnimationTarget.leash;
                    }
                }
            }
            if (iArr[0] == 0 || iArr[1] == 0 || !isSurfaceValid(surfaceControlArr[0]) || !isSurfaceValid(surfaceControlArr[1])) {
                return;
            }
            int size = transitionInfo.getChanges().size();
            int i3 = size + 1;
            int i4 = size - 1;
            while (true) {
                if (i4 < 0) {
                    i = -1;
                    break;
                }
                TransitionInfo.Change change = (TransitionInfo.Change) transitionInfo.getChanges().get(i4);
                int mode = change.getMode();
                if ((mode == 2 || mode == 4) && change.getTaskInfo() != null && change.hasFlags(131072) && change.getTaskInfo().taskId == iArr[1]) {
                    i = (i3 + size) - i4;
                    break;
                }
                i4--;
            }
            if (i != -1) {
                transaction.setLayer(surfaceControlArr[0], i - 1);
                transaction.setLayer(surfaceControlArr[1], i);
            }
        }

        private boolean shouldCancelAnimation(@NonNull TransitionInfo transitionInfo) {
            boolean zHasFlags = false;
            boolean z = !this.mCloseTransitionRequested && transitionInfo.getType() == 13;
            boolean z2 = false;
            boolean z3 = false;
            for (int iM = DefaultTransitionHelper$$ExternalSyntheticOutline0.m(transitionInfo, 1); iM >= 0; iM--) {
                TransitionInfo.Change change = (TransitionInfo.Change) transitionInfo.getChanges().get(iM);
                boolean zHasFlags2 = change.hasFlags(131072);
                if (!zHasFlags2 && !change.hasFlags(2)) {
                    z2 = true;
                    z3 = true;
                } else if (z && zHasFlags2 && TransitionUtil.isClosingMode(change.getMode())) {
                    z2 = true;
                }
            }
            if (!z2) {
                return false;
            }
            if (!z3) {
                return true;
            }
            if (TransitionUtil.isOpeningType(transitionInfo.getType()) || TransitionUtil.isClosingType(transitionInfo.getType())) {
                for (int iM2 = DefaultTransitionHelper$$ExternalSyntheticOutline0.m(transitionInfo, 1); iM2 >= 0; iM2--) {
                    TransitionInfo.Change change2 = (TransitionInfo.Change) transitionInfo.getChanges().get(iM2);
                    if (change2.hasFlags(131072) && TransitionUtil.isOpeningMode(change2.getMode()) && !AdaptiveSmoothShellAnimManager.getInstance().shouldSkipRemoveChangeForBackAnimation(transitionInfo, change2)) {
                        transitionInfo.getChanges().remove(iM2);
                        zHasFlags |= change2.hasFlags(1);
                    }
                }
                if (zHasFlags) {
                    for (int iM3 = DefaultTransitionHelper$$ExternalSyntheticOutline0.m(transitionInfo, 1); iM3 >= 0; iM3--) {
                        if (((TransitionInfo.Change) transitionInfo.getChanges().get(iM3)).hasFlags(2)) {
                            transitionInfo.getChanges().remove(iM3);
                        }
                    }
                }
            }
            return true;
        }

        public void applyFinishOpenTransition() {
            SurfaceControl.Transaction transaction = this.mFinishOpenTransaction;
            if (transaction != null) {
                transaction.apply();
            }
            TransitionLog.always("BackAnimationController#applyFinishOpenTransition mFinishOpenTransitionCallback: " + this.mFinishOpenTransitionCallback + ", callers=" + Debug.getCallers(5));
            Transitions.TransitionFinishCallback transitionFinishCallback = this.mFinishOpenTransitionCallback;
            if (transitionFinishCallback != null) {
                transitionFinishCallback.onTransitionFinished(null);
            }
            cleanUpInternalState();
        }

        public void cancelOpenTransition(@NonNull IBinder iBinder, @NonNull IBinder iBinder2, @NonNull WindowOrganizer windowOrganizer) {
            StringBuilder sbM = TileLifecycleManager$$ExternalSyntheticOutline0.m(iBinder2, "cancelOpenTransition start for ", "; mPrepareOpenTransition: ");
            sbM.append(this.mPrepareOpenTransition);
            sbM.append(" mGestureFinishedBeforeReady ");
            sbM.append(BackAnimationController.this.mGestureFinishedBeforeReady);
            Log.d(BackAnimationController.TAG, sbM.toString());
            if (this.mPrepareOpenTransition == iBinder2) {
                ShellBackAnimationRegistry shellBackAnimationRegistry = BackAnimationController.this.mShellBackAnimationRegistry;
                BackNavigationInfo backNavigationInfo = BackAnimationController.this.mBackNavigationInfo;
                BackAnimationController backAnimationController = BackAnimationController.this;
                shellBackAnimationRegistry.cancel(backNavigationInfo != null ? backAnimationController.mBackNavigationInfo.getType() : backAnimationController.mPreviousNavigationType);
            }
            boolean z = BackAnimationController.this.mGestureFinishedBeforeReady;
            BackAnimationController backAnimationController2 = BackAnimationController.this;
            if (z) {
                backAnimationController2.resetTouchTracker();
            } else {
                backAnimationController2.mDispatchBackpressed = true;
            }
            windowOrganizer.notifyTransitionMerged(iBinder, iBinder2);
            cleanUpInternalState();
            Log.d(BackAnimationController.TAG, "cancelOpenTransition end for mBackNavigationInfo: " + BackAnimationController.this.mBackNavigationInfo + "; mDispatchBackpressed " + BackAnimationController.this.mDispatchBackpressed);
        }

        public void createClosePrepareTransition() {
            if (this.mClosePrepareTransition != null) {
                Log.e(BackAnimationController.TAG, "Re-create close prepare transition");
                return;
            }
            WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
            windowContainerTransaction.restoreBackNavi();
            this.mClosePrepareTransition = this.mTransitions.startTransition(14, windowContainerTransaction, BackAnimationController.this.mBackTransitionHandler);
        }

        public Runnable getOnAnimationFinishCallback() {
            return this.mOnAnimationFinishCallback;
        }

        public TransitionInfo getOpenTransitionInfo() {
            return this.mOpenTransitionInfo;
        }

        public RemoteAnimationTarget[] getRemoteAnimationTargets() {
            return BackAnimationController.this.mApps;
        }

        @VisibleForTesting
        public boolean handleCloseTransition(@NonNull TransitionInfo transitionInfo, @NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceControl.Transaction transaction2, @NonNull Transitions.TransitionFinishCallback transitionFinishCallback) {
            if (!this.mCloseTransitionRequested || !BackAnimationController.hasAnimationInMode(transitionInfo, new BackAnimationController$$ExternalSyntheticLambda10(1))) {
                return false;
            }
            RemoteAnimationTarget[] remoteAnimationTargetArr = BackAnimationController.this.mApps;
            if (remoteAnimationTargetArr == null) {
                applyAndFinish(transaction, transaction2, transitionFinishCallback);
                return true;
            }
            SurfaceControl surfaceControl = null;
            SurfaceControl surfaceControl2 = null;
            for (int length = remoteAnimationTargetArr.length - 1; length >= 0; length--) {
                RemoteAnimationTarget remoteAnimationTarget = BackAnimationController.this.mApps[length];
                int i = remoteAnimationTarget.mode;
                if (i == 0) {
                    surfaceControl = remoteAnimationTarget.leash;
                }
                if (i == 1) {
                    surfaceControl2 = remoteAnimationTarget.leash;
                }
            }
            if (surfaceControl != null && surfaceControl2 != null) {
                for (int iM = DefaultTransitionHelper$$ExternalSyntheticOutline0.m(transitionInfo, 1); iM >= 0; iM--) {
                    TransitionInfo.Change change = (TransitionInfo.Change) transitionInfo.getChanges().get(iM);
                    if (change.hasFlags(2)) {
                        transaction.setAlpha(change.getLeash(), 1.0f);
                    } else if (TransitionUtil.isOpeningMode(change.getMode())) {
                        Point endRelOffset = change.getEndRelOffset();
                        transaction.setPosition(change.getLeash(), endRelOffset.x, endRelOffset.y);
                        transaction.reparent(change.getLeash(), surfaceControl);
                        transaction.setAlpha(change.getLeash(), 1.0f);
                    } else if (TransitionUtil.isClosingMode(change.getMode())) {
                        transaction.reparent(change.getLeash(), surfaceControl2);
                    }
                }
            }
            if (!BackAnimationController.this.mPostCommitAnimationInProgress) {
                BackAnimationController.this.kickStartAnimation();
            }
            transaction.apply();
            TransitionLog.always("BackAnimationController#handleCloseTransition: init mOnAnimationFinishCallback");
            BackAnimationController$BackTransitionHandler$$ExternalSyntheticLambda3 backAnimationController$BackTransitionHandler$$ExternalSyntheticLambda3 = new BackAnimationController$BackTransitionHandler$$ExternalSyntheticLambda3();
            backAnimationController$BackTransitionHandler$$ExternalSyntheticLambda3.f$0 = this;
            backAnimationController$BackTransitionHandler$$ExternalSyntheticLambda3.f$1 = transaction2;
            backAnimationController$BackTransitionHandler$$ExternalSyntheticLambda3.f$2 = transitionFinishCallback;
            VarHandle.storeStoreFence();
            this.mOnAnimationFinishCallback = backAnimationController$BackTransitionHandler$$ExternalSyntheticLambda3;
            return true;
        }

        @VisibleForTesting
        public boolean handlePrepareTransition(@NonNull IBinder iBinder, @NonNull TransitionInfo transitionInfo, @NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceControl.Transaction transaction2, @NonNull Transitions.TransitionFinishCallback transitionFinishCallback) {
            SurfaceControl surfaceControl;
            SurfaceControl surfaceControl2;
            SurfaceControl surfaceControl3;
            RemoteAnimationTarget remoteAnimationTarget;
            RemoteAnimationTarget remoteAnimationTarget2;
            SurfaceControl leash;
            RemoteAnimationTarget remoteAnimationTarget3;
            SurfaceControl surfaceControl4;
            SurfaceControl surfaceControl5;
            RemoteAnimationTarget remoteAnimationTarget4;
            if (transitionInfo.getType() != 13 || BackAnimationController.hasAnimationInMode(transitionInfo, new BackAnimationController$$ExternalSyntheticLambda10(1)) || !BackAnimationController.hasAnimationInMode(transitionInfo, new BackAnimationController$$ExternalSyntheticLambda10(2))) {
                return false;
            }
            RemoteAnimationTarget[] remoteAnimationTargetArr = BackAnimationController.this.mApps;
            RemoteAnimationTarget remoteAnimationTarget5 = null;
            if (remoteAnimationTargetArr != null) {
                surfaceControl2 = null;
                SurfaceControl surfaceControl6 = null;
                RemoteAnimationTarget remoteAnimationTarget6 = null;
                RemoteAnimationTarget remoteAnimationTarget7 = null;
                for (int length = remoteAnimationTargetArr.length - 1; length >= 0; length--) {
                    RemoteAnimationTarget remoteAnimationTarget8 = BackAnimationController.this.mApps[length];
                    int i = remoteAnimationTarget8.mode;
                    if (i == 0) {
                        surfaceControl2 = remoteAnimationTarget8.leash;
                        remoteAnimationTarget7 = remoteAnimationTarget8;
                    } else if (i == 1) {
                        surfaceControl6 = remoteAnimationTarget8.leash;
                        remoteAnimationTarget6 = remoteAnimationTarget8;
                    }
                }
                surfaceControl = null;
                remoteAnimationTarget = remoteAnimationTarget6;
                remoteAnimationTarget5 = remoteAnimationTarget7;
                surfaceControl3 = surfaceControl6;
            } else {
                surfaceControl = null;
                surfaceControl2 = null;
                surfaceControl3 = null;
                remoteAnimationTarget = null;
            }
            if (surfaceControl2 == null || surfaceControl3 == null) {
                remoteAnimationTarget2 = remoteAnimationTarget;
                leash = surfaceControl;
            } else {
                leash = surfaceControl;
                int iM = DefaultTransitionHelper$$ExternalSyntheticOutline0.m(transitionInfo, 1);
                int iRootIndexFor = -1;
                while (iM >= 0) {
                    TransitionInfo.Change change = (TransitionInfo.Change) transitionInfo.getChanges().get(iM);
                    if (TransitionUtil.isOpeningMode(change.getMode())) {
                        Point endRelOffset = change.getEndRelOffset();
                        transaction.setPosition(change.getLeash(), endRelOffset.x, endRelOffset.y);
                        transaction.reparent(change.getLeash(), surfaceControl2);
                        transaction.setAlpha(change.getLeash(), 1.0f);
                        iRootIndexFor = TransitionUtil.rootIndexFor(change, transitionInfo);
                        AdaptiveSmoothShellAnimManager.getInstance().adjustBackAnimChangeLeashStateIfNeed(remoteAnimationTarget5, surfaceControl2, iBinder, change, transaction);
                        remoteAnimationTarget3 = remoteAnimationTarget5;
                        surfaceControl4 = surfaceControl2;
                    } else {
                        remoteAnimationTarget3 = remoteAnimationTarget5;
                        surfaceControl4 = surfaceControl2;
                        if (change.hasFlags(131072) && change.getMode() == 6) {
                            transaction.reparent(change.getLeash(), surfaceControl3);
                            leash = change.getLeash();
                            surfaceControl5 = surfaceControl3;
                            remoteAnimationTarget4 = remoteAnimationTarget;
                            AdaptiveSmoothShellAnimManager.getInstance().adjustBackAnimChangeLeashStateIfNeed(remoteAnimationTarget4, surfaceControl5, iBinder, change, transaction);
                        }
                        iM--;
                        remoteAnimationTarget = remoteAnimationTarget4;
                        surfaceControl3 = surfaceControl5;
                        surfaceControl2 = surfaceControl4;
                        remoteAnimationTarget5 = remoteAnimationTarget3;
                    }
                    surfaceControl5 = surfaceControl3;
                    remoteAnimationTarget4 = remoteAnimationTarget;
                    iM--;
                    remoteAnimationTarget = remoteAnimationTarget4;
                    surfaceControl3 = surfaceControl5;
                    surfaceControl2 = surfaceControl4;
                    remoteAnimationTarget5 = remoteAnimationTarget3;
                }
                remoteAnimationTarget2 = remoteAnimationTarget;
                if (iRootIndexFor >= 0 && transitionInfo.getRootCount() > 0) {
                    transaction.setLayer(transitionInfo.getRoot(iRootIndexFor).getLeash(), -1);
                }
            }
            if (BackAnimationController.this.mBackNavigationInfo != null && BackAnimationController.this.mBackNavigationInfo.getType() == 1 && leash != null && remoteAnimationTarget2 != null) {
                SharedReflectionHelper.setRemoteTaskLeash(remoteAnimationTarget2, leash);
            }
            transaction.apply();
            this.mPrepareOpenTransition = iBinder;
            this.mFinishOpenTransaction = transaction2;
            this.mFinishOpenTransitionCallback = transitionFinishCallback;
            this.mOpenTransitionInfo = transitionInfo;
            return true;
        }

        @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
        @Nullable
        public WindowContainerTransaction handleRequest(@NonNull IBinder iBinder, @NonNull TransitionRequestInfo transitionRequestInfo) {
            int type = transitionRequestInfo.getType();
            if (type == 13) {
                this.mPrepareOpenTransition = iBinder;
                return new WindowContainerTransaction();
            }
            if (type == 14) {
                return new WindowContainerTransaction();
            }
            if (TransitionUtil.isClosingType(transitionRequestInfo.getType()) && this.mCloseTransitionRequested) {
                return new WindowContainerTransaction();
            }
            return null;
        }

        /* JADX WARN: Removed duplicated region for block: B:124:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:38:0x00d4  */
        /* JADX WARN: Removed duplicated region for block: B:55:0x0110  */
        /* JADX WARN: Removed duplicated region for block: B:57:0x0127  */
        /* JADX WARN: Removed duplicated region for block: B:89:0x01ab  */
        @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void mergeAnimation(@android.annotation.NonNull android.os.IBinder r17, @android.annotation.NonNull android.window.TransitionInfo r18, @android.annotation.NonNull android.view.SurfaceControl.Transaction r19, @android.annotation.NonNull android.view.SurfaceControl.Transaction r20, @android.annotation.NonNull android.os.IBinder r21, @android.annotation.NonNull com.android.wm.shell.transition.Transitions.TransitionFinishCallback r22) throws java.lang.IllegalAccessException, java.lang.NoSuchFieldException, java.lang.IllegalArgumentException {
            /*
                Method dump skipped, instructions count: 560
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.back.BackAnimationController.BackTransitionHandler.mergeAnimation(android.os.IBinder, android.window.TransitionInfo, android.view.SurfaceControl$Transaction, android.view.SurfaceControl$Transaction, android.os.IBinder, com.android.wm.shell.transition.Transitions$TransitionFinishCallback):void");
        }

        public void notifyRecentsTransitionPlaying(int i) {
            TransitionInfo transitionInfo = this.mOpenTransitionInfo;
            if (transitionInfo == null) {
                return;
            }
            int track = transitionInfo.getTrack();
            ExifInterface$$ExternalSyntheticOutline1.m("notifyRecentsTransitionPlaying, activeTrack=", i, track, ",track=", BackAnimationController.TAG);
            if (BackAnimationController.this.mRunner == null || BackAnimationController.this.mBackNavigationInfo == null || track == i) {
                return;
            }
            if (BackAnimationController.this.mBackNavigationInfo.getType() == 2 || BackAnimationController.this.mBackNavigationInfo.getType() == 3) {
                Log.d(BackAnimationController.TAG, "notifyRecentsTransitionPlaying, onAnimationCancelled! ");
                BackAnimationController.this.mRunner.onAnimationCancelled();
                resetCloseTransitionRequestedIfNeed();
            }
        }

        public void onAnimationFinished() {
            if (!this.mCloseTransitionRequested && this.mPrepareOpenTransition != null) {
                createClosePrepareTransition();
            }
            Runnable runnable = this.mOnAnimationFinishCallback;
            if (runnable != null) {
                runnable.run();
                this.mOnAnimationFinishCallback = null;
                TransitionLog.always("BackAnimationController#onAnimationFinished: set mOnAnimationFinishCallback null");
            }
        }

        public void onTransitionAbort() {
            applyFinishOpenTransition();
            BackAnimationController.this.resetTouchTracker();
            this.mCloseTransitionRequested = false;
        }

        @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
        public void onTransitionConsumed(@NonNull IBinder iBinder, boolean z, @Nullable SurfaceControl.Transaction transaction) {
            SurfaceControl.Transaction transaction2;
            if (iBinder == this.mClosePrepareTransition && z) {
                this.mClosePrepareTransition = null;
                applyFinishOpenTransition();
            } else {
                if (z || (transaction2 = this.mFinishOpenTransaction) == null || transaction == null) {
                    return;
                }
                transaction2.merge(transaction);
            }
        }

        public void resetCloseTransitionRequestedIfNeed() {
            if (this.mCloseTransitionRequested) {
                this.mCloseTransitionRequested = false;
            }
        }

        public boolean shouldTriggerNormalBackAnim(@NonNull IBinder iBinder, @NonNull TransitionInfo transitionInfo) {
            if (transitionInfo.getType() == 14) {
                return false;
            }
            return (transitionInfo.getType() == 13 || !BackAnimationController.isNotGestureBackTransition(transitionInfo)) && !shouldCancelAnimation(transitionInfo) && transitionInfo.getType() == 13 && !BackAnimationController.hasAnimationInMode(transitionInfo, new BackAnimationController$$ExternalSyntheticLambda10(1)) && BackAnimationController.hasAnimationInMode(transitionInfo, new BackAnimationController$$ExternalSyntheticLambda10(2));
        }

        @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
        public boolean startAnimation(@NonNull IBinder iBinder, @NonNull TransitionInfo transitionInfo, @NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceControl.Transaction transaction2, @NonNull Transitions.TransitionFinishCallback transitionFinishCallback) {
            if (transitionInfo.getType() == 14) {
                if (this.mClosePrepareTransition != null) {
                    this.mClosePrepareTransition = null;
                    applyAndFinish(transaction, transaction2, transitionFinishCallback);
                    return true;
                }
            } else if (transitionInfo.getType() == 13 || !BackAnimationController.isNotGestureBackTransition(transitionInfo)) {
                if (shouldCancelAnimation(transitionInfo)) {
                    this.mPrepareOpenTransition = null;
                    return false;
                }
                RemoteAnimationTarget[] remoteAnimationTargetArr = BackAnimationController.this.mApps;
                if (remoteAnimationTargetArr == null || remoteAnimationTargetArr.length == 0) {
                    if (this.mCloseTransitionRequested) {
                        applyAndFinish(transaction, transaction2, transitionFinishCallback);
                        return true;
                    }
                    if (this.mClosePrepareTransition == null && transitionInfo.getType() == 13) {
                        createClosePrepareTransition();
                    }
                }
                if (!handlePrepareTransition(iBinder, transitionInfo, transaction, transaction2, transitionFinishCallback)) {
                    return handleCloseTransition(transitionInfo, transaction, transaction2, transitionFinishCallback);
                }
                this.mTakeoverHandler = this.mTransitions.getHandlerForTakeover(iBinder, transitionInfo);
                AdaptiveSmoothShellAnimManager.getInstance().prepareBackAnimContinueIfNeed(iBinder, BackAnimationController.this.mApps, transitionInfo);
                BackAnimationController.this.kickStartAnimation();
                return true;
            }
            return false;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    class BackTransitionObserver implements Transitions.TransitionObserver {
        private BackTransitionHandler mBackTransitionHandler;
        IBinder mFocusTaskMonitorToken;
        int mFocusedTaskId = -1;

        @Override // com.android.wm.shell.transition.Transitions.TransitionObserver
        public void onTransitionFinished(@NonNull IBinder iBinder, boolean z) {
            if (this.mFocusTaskMonitorToken == iBinder) {
                this.mFocusedTaskId = -1;
            }
            BackTransitionHandler backTransitionHandler = this.mBackTransitionHandler;
            if (backTransitionHandler.mClosePrepareTransition == iBinder) {
                backTransitionHandler.mClosePrepareTransition = null;
            }
        }

        @Override // com.android.wm.shell.transition.Transitions.TransitionObserver
        public void onTransitionMerged(@NonNull IBinder iBinder, @NonNull IBinder iBinder2) {
            if (this.mFocusTaskMonitorToken == iBinder) {
                this.mFocusTaskMonitorToken = iBinder2;
            }
            BackTransitionHandler backTransitionHandler = this.mBackTransitionHandler;
            if (backTransitionHandler.mClosePrepareTransition == iBinder) {
                backTransitionHandler.mClosePrepareTransition = null;
            }
        }

        @Override // com.android.wm.shell.transition.Transitions.TransitionObserver
        public void onTransitionReady(@NonNull IBinder iBinder, @NonNull TransitionInfo transitionInfo, @NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceControl.Transaction transaction2) {
            if (this.mFocusedTaskId == -1) {
                return;
            }
            int iM = DefaultTransitionHelper$$ExternalSyntheticOutline0.m(transitionInfo, 1);
            while (true) {
                if (iM < 0) {
                    break;
                }
                TransitionInfo.Change change = (TransitionInfo.Change) transitionInfo.getChanges().get(iM);
                if (change.getTaskInfo() != null && change.getTaskInfo().taskId == this.mFocusedTaskId) {
                    this.mFocusTaskMonitorToken = iBinder;
                    break;
                }
                iM--;
            }
            if (this.mFocusTaskMonitorToken == null) {
                this.mFocusedTaskId = -1;
            }
        }

        public void setBackTransitionHandler(BackTransitionHandler backTransitionHandler) {
            this.mBackTransitionHandler = backTransitionHandler;
        }

        public void update(int i) {
            this.mFocusedTaskId = i;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    class IBackAnimationImpl extends IBackAnimation.Stub implements ExternalInterfaceBinder {
        private BackAnimationController mController;

        public IBackAnimationImpl(BackAnimationController backAnimationController) {
            this.mController = backAnimationController;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$setBackToLauncherCallback$0(IOnBackInvokedCallback iOnBackInvokedCallback, IRemoteAnimationRunner iRemoteAnimationRunner, BackAnimationController backAnimationController) {
            backAnimationController.registerAnimation(1, new BackAnimationRunner(iOnBackInvokedCallback, iRemoteAnimationRunner, backAnimationController.mContext, 86, BackAnimationController.this.mHandler));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$setRemoteBackToLauncher$1(IOnBackInvokedCallback iOnBackInvokedCallback, IRemoteAnimationRunner iRemoteAnimationRunner, RemoteTransition remoteTransition, BackAnimationController backAnimationController) {
            backAnimationController.registerAnimation(1, new BackAnimationRunner(iOnBackInvokedCallback, iRemoteAnimationRunner, backAnimationController.mContext, 86, BackAnimationController.this.mHandler), remoteTransition);
        }

        @Override // com.android.wm.shell.back.IBackAnimation
        public void clearBackToLauncherCallback() {
            executeRemoteCallWithTaskPermission(this.mController, "clearBackToLauncherCallback", new BackAnimationController$IBackAnimationImpl$$ExternalSyntheticLambda2());
        }

        @Override // com.android.wm.shell.back.IBackAnimation
        public void customizeStatusBarAppearance(AppearanceRegion appearanceRegion) {
            BackAnimationController backAnimationController = this.mController;
            BackAnimationController$IBackAnimationImpl$$ExternalSyntheticLambda3 backAnimationController$IBackAnimationImpl$$ExternalSyntheticLambda3 = new BackAnimationController$IBackAnimationImpl$$ExternalSyntheticLambda3();
            backAnimationController$IBackAnimationImpl$$ExternalSyntheticLambda3.f$0 = appearanceRegion;
            VarHandle.storeStoreFence();
            executeRemoteCallWithTaskPermission(backAnimationController, "useLauncherSysBarFlags", backAnimationController$IBackAnimationImpl$$ExternalSyntheticLambda3);
        }

        @Override // com.android.wm.shell.common.ExternalInterfaceBinder
        public void invalidate() {
            this.mController = null;
        }

        @Override // com.android.wm.shell.back.IBackAnimation
        public void setBackToLauncherCallback(IOnBackInvokedCallback iOnBackInvokedCallback, IRemoteAnimationRunner iRemoteAnimationRunner) {
            BackAnimationController backAnimationController = this.mController;
            BackAnimationController$IBackAnimationImpl$$ExternalSyntheticLambda1 backAnimationController$IBackAnimationImpl$$ExternalSyntheticLambda1 = new BackAnimationController$IBackAnimationImpl$$ExternalSyntheticLambda1();
            backAnimationController$IBackAnimationImpl$$ExternalSyntheticLambda1.f$0 = this;
            backAnimationController$IBackAnimationImpl$$ExternalSyntheticLambda1.f$1 = iOnBackInvokedCallback;
            backAnimationController$IBackAnimationImpl$$ExternalSyntheticLambda1.f$2 = iRemoteAnimationRunner;
            VarHandle.storeStoreFence();
            executeRemoteCallWithTaskPermission(backAnimationController, "setBackToLauncherCallback", backAnimationController$IBackAnimationImpl$$ExternalSyntheticLambda1);
        }

        @Override // com.android.wm.shell.back.IBackAnimation
        public void setRemoteBackToLauncher(IOnBackInvokedCallback iOnBackInvokedCallback, IRemoteAnimationRunner iRemoteAnimationRunner, RemoteTransition remoteTransition) {
            BackAnimationController backAnimationController = this.mController;
            BackAnimationController$IBackAnimationImpl$$ExternalSyntheticLambda0 backAnimationController$IBackAnimationImpl$$ExternalSyntheticLambda0 = new BackAnimationController$IBackAnimationImpl$$ExternalSyntheticLambda0();
            backAnimationController$IBackAnimationImpl$$ExternalSyntheticLambda0.f$0 = this;
            backAnimationController$IBackAnimationImpl$$ExternalSyntheticLambda0.f$1 = iOnBackInvokedCallback;
            backAnimationController$IBackAnimationImpl$$ExternalSyntheticLambda0.f$2 = iRemoteAnimationRunner;
            backAnimationController$IBackAnimationImpl$$ExternalSyntheticLambda0.f$3 = remoteTransition;
            VarHandle.storeStoreFence();
            executeRemoteCallWithTaskPermission(backAnimationController, "setRemoteBackToLauncher", backAnimationController$IBackAnimationImpl$$ExternalSyntheticLambda0);
        }
    }

    /* renamed from: -$$Nest$mcustomizeStatusBarAppearance, reason: not valid java name */
    public static /* bridge */ /* synthetic */ void m7024$$Nest$mcustomizeStatusBarAppearance(AppearanceRegion appearanceRegion, BackAnimationController backAnimationController) {
        backAnimationController.customizeStatusBarAppearance(appearanceRegion);
    }

    @VisibleForTesting
    public BackAnimationController(@NonNull ShellInit shellInit, @NonNull ShellController shellController, @NonNull @ShellMainThread ShellExecutor shellExecutor, @NonNull IActivityTaskManager iActivityTaskManager, Context context, @NonNull BackAnimationBackground backAnimationBackground, ShellBackAnimationRegistry shellBackAnimationRegistry, ShellCommandHandler shellCommandHandler, Transitions transitions, @NonNull @ShellMainThread Handler handler) {
        this.mNonGestureHandlers = new ArrayDeque<>();
        this.mMaxAnimationDuration = MAX_ANIMATION_DURATION;
        int i = 0;
        this.mBackGestureStarted = false;
        this.mPostCommitAnimationInProgress = false;
        this.mRealCallbackInvoked = false;
        this.mShouldStartOnNextMoveEvent = false;
        this.mOnBackStartDispatched = false;
        this.mThresholdCrossed = false;
        this.mPointersPilfered = false;
        this.mBackAnimationTriggered = false;
        this.mRemoteTransitionDefinition = new SparseArray<>();
        this.mDispatchBackpressed = false;
        this.mGestureFinishedBeforeReady = false;
        this.mReceivedNullNavigationInfo = false;
        this.mTouchableArea = new Rect();
        this.mIsEdgeLeft = false;
        this.mIsOpenSmartSideBar = false;
        this.mCurrentTracker = new BackTouchTracker();
        this.mQueuedTracker = new BackTouchTracker();
        this.mTransitionIdleRunner = new TransitionIdleRunner(this, i);
        BackTransitionObserver backTransitionObserver = new BackTransitionObserver();
        this.mBackTransitionObserver = backTransitionObserver;
        BackAnimationController$$ExternalSyntheticLambda1 backAnimationController$$ExternalSyntheticLambda1 = new BackAnimationController$$ExternalSyntheticLambda1(7);
        backAnimationController$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        this.mAnimationTimeoutRunnable = backAnimationController$$ExternalSyntheticLambda1;
        this.mNavigationObserver = new RemoteCallback(new AnonymousClass1());
        this.mHandoffHandler = new IBackAnimationHandoffHandler.Stub() { // from class: com.android.wm.shell.back.BackAnimationController.2
            public void handOffAnimation(RemoteAnimationTarget[] remoteAnimationTargetArr, WindowAnimationState[] windowAnimationStateArr) {
                BackAnimationController.this.mBackTransitionHandler.handOffAnimation(remoteAnimationTargetArr, windowAnimationStateArr);
            }
        };
        this.mBackAnimation = new BackAnimationImpl(this, i);
        this.mShellController = shellController;
        this.mShellExecutor = shellExecutor;
        this.mActivityTaskManager = iActivityTaskManager;
        this.mContext = context;
        this.mRequirePointerPilfer = context.getResources().getBoolean(R.bool.config_backAnimationRequiresPointerPilfer);
        BackAnimationController$$ExternalSyntheticLambda1 backAnimationController$$ExternalSyntheticLambda12 = new BackAnimationController$$ExternalSyntheticLambda1(8);
        backAnimationController$$ExternalSyntheticLambda12.f$0 = this;
        VarHandle.storeStoreFence();
        shellInit.addInitCallback(backAnimationController$$ExternalSyntheticLambda12, this);
        this.mAnimationBackground = backAnimationBackground;
        this.mShellBackAnimationRegistry = shellBackAnimationRegistry;
        this.mLatencyTracker = LatencyTracker.getInstance(context);
        this.mShellCommandHandler = shellCommandHandler;
        this.mWindowManager = (WindowManager) context.getSystemService(WindowManager.class);
        this.mInputManager = (InputManager) context.getSystemService(InputManager.class);
        this.mTransitions = transitions;
        BackTransitionHandler backTransitionHandler = new BackTransitionHandler(transitions);
        this.mBackTransitionHandler = backTransitionHandler;
        transitions.addHandler(backTransitionHandler);
        this.mHandler = handler;
        transitions.registerObserver(backTransitionObserver);
        backTransitionObserver.setBackTransitionHandler(backTransitionHandler);
        updateTouchableArea();
        BackAnimationController$$ExternalSyntheticLambda9 backAnimationController$$ExternalSyntheticLambda9 = new BackAnimationController$$ExternalSyntheticLambda9();
        backAnimationController$$ExternalSyntheticLambda9.f$0 = this;
        VarHandle.storeStoreFence();
        this.mAnimationScaleChangeListener = backAnimationController$$ExternalSyntheticLambda9;
        this.mExt = new BackAnimationControllerExt(context, shellExecutor);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean canBeTransitionTarget(TransitionInfo.Change change) {
        return (findComponentName(change) == null && findTaskId(change) == -1) ? false : true;
    }

    private void cancelLatencyTracking() {
        if (this.mTrackingLatency) {
            this.mLatencyTracker.onActionCancel(25);
            this.mTrackingLatency = false;
        }
    }

    private void createAdapter() {
        this.mBackAnimationAdapter = new BackAnimationAdapter(new AnonymousClass3());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ExternalInterfaceBinder createExternalInterface() {
        return new IBackAnimationImpl(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void customizeStatusBarAppearance(AppearanceRegion appearanceRegion) {
        StatusBarCustomizer statusBarCustomizer = this.mCustomizer;
        if (statusBarCustomizer != null) {
            statusBarCustomizer.customizeStatusBarAppearance(appearanceRegion);
        }
    }

    private void dispatchOnBackInvoked(IOnBackInvokedCallback iOnBackInvokedCallback) {
        if (iOnBackInvokedCallback == null) {
            return;
        }
        try {
            Trace.traceBegin(32L, "dispatchOnBackInvoked");
            Log.d(TAG, "dispatchOnBackInvoked, callback: " + iOnBackInvokedCallback + ", " + Debug.getCallers(5));
            this.mExt.dispatchOnBackInvoked();
            setBinderThreadUxFlag(1);
            iOnBackInvokedCallback.onBackInvoked();
            setBinderThreadUxFlag(0);
            Trace.traceEnd(32L);
        } catch (RemoteException e) {
            Log.e(TAG, "dispatchOnBackInvoked error: ", e);
        }
    }

    private void dispatchOnBackProgressed(IOnBackInvokedCallback iOnBackInvokedCallback, BackMotionEvent backMotionEvent) {
        if (iOnBackInvokedCallback != null) {
            if (shouldDispatchToAnimator() || this.mBackNavigationInfo == null || !isAppProgressGenerationAllowed()) {
                try {
                    setBinderThreadUxFlag(1);
                    iOnBackInvokedCallback.onBackProgressed(backMotionEvent);
                    setBinderThreadUxFlag(0);
                } catch (RemoteException e) {
                    Log.e(TAG, "dispatchOnBackProgressed error: ", e);
                }
            }
        }
    }

    private void dispatchOnBackStarted(IOnBackInvokedCallback iOnBackInvokedCallback, BackMotionEvent backMotionEvent) {
        if (iOnBackInvokedCallback == null) {
            return;
        }
        try {
            Trace.traceBegin(32L, "dispatchOnBackStarted");
            Log.d(TAG, "dispatchOnBackStarted, callback: " + iOnBackInvokedCallback + ", backEvent: " + backMotionEvent + ", " + Debug.getCallers(5));
            setBinderThreadUxFlag(1);
            iOnBackInvokedCallback.onBackStarted(backMotionEvent);
            if (this.mBackTransitionHandler.canHandOffAnimation()) {
                iOnBackInvokedCallback.setHandoffHandler(this.mHandoffHandler);
            } else {
                iOnBackInvokedCallback.setHandoffHandler((IBackAnimationHandoffHandler) null);
            }
            setBinderThreadUxFlag(0);
            Trace.traceEnd(32L);
            this.mOnBackStartDispatched = true;
        } catch (RemoteException e) {
            Log.e(TAG, "dispatchOnBackStarted error: ", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dump(PrintWriter printWriter, String str) {
        printWriter.println(str + "BackAnimationController state:");
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("  mBackGestureStarted=");
        StringBuilder sbM = BackAnimationController$$ExternalSyntheticOutline0.m(BackAnimationController$$ExternalSyntheticOutline0.m(BackAnimationController$$ExternalSyntheticOutline0.m(BackAnimationController$$ExternalSyntheticOutline0.m(sb, this.mBackGestureStarted, printWriter, str, "  mPostCommitAnimationInProgress="), this.mPostCommitAnimationInProgress, printWriter, str, "  mShouldStartOnNextMoveEvent="), this.mShouldStartOnNextMoveEvent, printWriter, str, "  mPointerPilfered="), this.mThresholdCrossed, printWriter, str, "  mRequirePointerPilfer=");
        sbM.append(this.mRequirePointerPilfer);
        printWriter.println(sbM.toString());
        printWriter.println(str + "  mCurrentTracker state:");
        this.mCurrentTracker.dump(printWriter, str + "    ");
        printWriter.println(str + "  mQueuedTracker state:");
        this.mQueuedTracker.dump(printWriter, str + "    ");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void endLatencyTracking() {
        if (this.mTrackingLatency) {
            this.mLatencyTracker.onActionEnd(25);
            this.mTrackingLatency = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static ComponentName findComponentName(TransitionInfo.Change change) {
        ComponentName activityComponent = change.getActivityComponent();
        if (activityComponent != null) {
            return activityComponent;
        }
        ActivityManager.RunningTaskInfo taskInfo = change.getTaskInfo();
        if (taskInfo != null) {
            return ((TaskInfo) taskInfo).topActivity;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int findTaskId(TransitionInfo.Change change) {
        ActivityManager.RunningTaskInfo taskInfo = change.getTaskInfo();
        if (taskInfo != null) {
            return ((TaskInfo) taskInfo).taskId;
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static WindowContainerToken findToken(TransitionInfo.Change change) {
        return change.getContainer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void finishBackAnimation() throws IllegalAccessException, NoSuchFieldException, IllegalArgumentException {
        this.mShellExecutor.removeCallbacks(this.mAnimationTimeoutRunnable);
        this.mPostCommitAnimationInProgress = false;
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_BACK_PREVIEW_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BACK_PREVIEW, -8055404622877214646L, 0L, null);
        }
        if (this.mCurrentTracker.isActive() || this.mCurrentTracker.isFinished()) {
            invokeOrCancelBack(this.mCurrentTracker);
        } else if (ProtoLogImpl_938057023.Cache.WM_SHELL_BACK_PREVIEW_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BACK_PREVIEW, -4972748429022513286L, 0L, null);
        }
        resetTouchTracker();
        this.mBackTransitionHandler.onAnimationFinished();
    }

    private BackTouchTracker getActiveTracker() {
        if (this.mCurrentTracker.isActive()) {
            return this.mCurrentTracker;
        }
        if (this.mQueuedTracker.isActive()) {
            return this.mQueuedTracker;
        }
        return null;
    }

    private static int getTypeCancel() throws IllegalAccessException, NoSuchFieldException, IllegalArgumentException {
        try {
            return BackNavigationInfo.class.getDeclaredField("TYPE_CANCEL").getInt(null);
        } catch (IllegalAccessException unused) {
            Log.e(TAG, "getTypeCancel error");
            return 100;
        } catch (IllegalArgumentException unused2) {
            Log.e(TAG, "getTypeCancel error");
            return 100;
        } catch (NoSuchFieldException unused3) {
            Log.e(TAG, "getTypeCancel error");
            return 100;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleFinishKeyAction(int i) throws IllegalAccessException, NoSuchFieldException, IllegalArgumentException {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_BACK_PREVIEW_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BACK_PREVIEW, 8967565580839694775L, 1L, Long.valueOf(i));
        }
        if (i == 3) {
            setTriggerBack(false);
        }
        onGestureFinished();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean hasAnimationInMode(@NonNull TransitionInfo transitionInfo, Predicate<Integer> predicate) {
        for (int iM = DefaultTransitionHelper$$ExternalSyntheticOutline0.m(transitionInfo, 1); iM >= 0; iM--) {
            TransitionInfo.Change change = (TransitionInfo.Change) transitionInfo.getChanges().get(iM);
            if (change.hasFlags(131072) && predicate.test(Integer.valueOf(change.getMode()))) {
                return true;
            }
        }
        return false;
    }

    private void injectBackKey(int i) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_BACK_PREVIEW_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BACK_PREVIEW, -1127091700925973460L, 0L, null);
        }
        if (this.mExt.isTabletPanoramaWorkEnable()) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            sendBackEvent(0, i, jUptimeMillis);
            sendBackEvent(1, i, jUptimeMillis);
        } else {
            sendBackEvent(0, i);
            sendBackEvent(1, i);
        }
        if (this.mDispatchBackpressed) {
            this.mDispatchBackpressed = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void invokeOrCancelBack(@NonNull BackTouchTracker backTouchTracker) throws IllegalAccessException, NoSuchFieldException, IllegalArgumentException {
        IBackAnimationFinishedCallback iBackAnimationFinishedCallback = this.mBackAnimationFinishedCallback;
        if (iBackAnimationFinishedCallback != null) {
            try {
                iBackAnimationFinishedCallback.onAnimationFinished(backTouchTracker.getTriggerBack());
            } catch (RemoteException e) {
                Log.e(TAG, "Failed call IBackAnimationFinishedCallback", e);
            }
            this.mBackAnimationFinishedCallback = null;
        }
        if (!shouldCancelBackNavigation(this.mBackNavigationInfo) && !this.mRealCallbackInvoked) {
            IOnBackInvokedCallback onBackInvokedCallback = this.mBackNavigationInfo.getOnBackInvokedCallback();
            if (backTouchTracker.getTriggerBack()) {
                dispatchOnBackInvoked(onBackInvokedCallback);
            } else {
                tryDispatchOnBackCancelled(onBackInvokedCallback);
            }
        }
        this.mRealCallbackInvoked = false;
        finishBackNavigation(backTouchTracker.getTriggerBack());
    }

    private boolean isAnimationTargetLeashReleased(RemoteAnimationTarget[] remoteAnimationTargetArr) {
        if (remoteAnimationTargetArr != null && remoteAnimationTargetArr.length != 0) {
            for (int length = remoteAnimationTargetArr.length - 1; length >= 0; length--) {
                if (!remoteAnimationTargetArr[length].leash.isValid()) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean isAppProgressGenerationAllowed() {
        return this.mBackNavigationInfo.isAppProgressGenerationAllowed() && this.mBackNavigationInfo.getTouchableRegion().equals(this.mTouchableArea);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isCloseChangeExist(TransitionInfo transitionInfo, TransitionInfo.Change change) {
        for (int iM = DefaultTransitionHelper$$ExternalSyntheticOutline0.m(transitionInfo, 1); iM >= 0; iM--) {
            TransitionInfo.Change change2 = (TransitionInfo.Change) transitionInfo.getChanges().get(iM);
            if (TransitionUtil.isClosingMode(change2.getMode()) && change.getLeash().isSameSurface(change2.getLeash())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isNotGestureBackTransition(@NonNull TransitionInfo transitionInfo) {
        return !hasAnimationInMode(transitionInfo, new BackAnimationController$$ExternalSyntheticLambda10(0));
    }

    public static boolean isOpenSurfaceMatched(@NonNull ArrayList<SurfaceControl> arrayList, TransitionInfo.Change change) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size).isSameSurface(change.getLeash())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kickStartAnimation() {
        startSystemAnimation();
        BackMotionEvent backMotionEventCreateProgressEvent = this.mCurrentTracker.createProgressEvent();
        TransitionLog.always("BackAnimationController#kickStartAnimation backFinish=" + backMotionEventCreateProgressEvent);
        dispatchOnBackProgressed(this.mActiveCallback, backMotionEventCreateProgressEvent);
        if (this.mCurrentTracker.isFinished()) {
            startPostCommitAnimation();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0() throws IllegalAccessException, NoSuchFieldException, IllegalArgumentException {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_BACK_PREVIEW_enabled[3]) {
            ProtoLogImpl_938057023.w(ShellProtoLogGroup.WM_SHELL_BACK_PREVIEW, -7068333096785398281L, 1L, Long.valueOf(this.mMaxAnimationDuration));
        }
        finishBackAnimation();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$1(float f) {
        ShellExecutor shellExecutor = this.mShellExecutor;
        BackAnimationController$$ExternalSyntheticLambda1 backAnimationController$$ExternalSyntheticLambda1 = new BackAnimationController$$ExternalSyntheticLambda1(3);
        backAnimationController$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        shellExecutor.execute(backAnimationController$$ExternalSyntheticLambda1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onMotionEvent$3() {
        NonGestureStartHandler nonGestureStartHandlerPoll = this.mNonGestureHandlers.poll();
        if (nonGestureStartHandlerPoll != null) {
            this.mTransitions.runOnIdle(nonGestureStartHandlerPoll);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$registerBackGestureDelegate$6() throws IllegalAccessException, NoSuchFieldException, IllegalArgumentException {
        if (this.mBackGestureStarted) {
            Log.w(TAG, "Back gesture is running, ignore request");
            return;
        }
        onMotionEvent(0.0f, 0.0f, 0, 2, -1);
        setTriggerBack(true);
        onMotionEvent(0.0f, 0.0f, 1, 2, -1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$registerBackGestureDelegate$7(KeyGestureEvent keyGestureEvent, IBinder iBinder) {
        if (keyGestureEvent.getKeyGestureType() != 3) {
            Log.w(TAG, "Unsupported gesture " + keyGestureEvent + " received!");
            return;
        }
        ShellExecutor shellExecutor = this.mShellExecutor;
        BackAnimationController$$ExternalSyntheticLambda1 backAnimationController$$ExternalSyntheticLambda1 = new BackAnimationController$$ExternalSyntheticLambda1(2);
        backAnimationController$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        shellExecutor.execute(backAnimationController$$ExternalSyntheticLambda1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$scheduleTransitionIdleRunner$4() {
        this.mShellExecutor.executeDelayed(this.mTransitionIdleRunner, 0L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startPredictiveBackAnimationIfNeeded$2() {
        boolean zStartPredictiveBackAnimation;
        if (this.mBackAnimationTriggered || !shouldDispatchToAnimator()) {
            return;
        }
        this.mBackAnimationTriggered = true;
        try {
            zStartPredictiveBackAnimation = this.mActivityTaskManager.startPredictiveBackAnimation();
        } catch (RemoteException e) {
            Log.e(TAG, "Failed to start predictive animation", e);
            zStartPredictiveBackAnimation = false;
        }
        if (!zStartPredictiveBackAnimation) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_BACK_PREVIEW_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BACK_PREVIEW, -688110695959217339L, 0L, null);
            }
            finishBackNavigation(this.mCurrentTracker.getTriggerBack());
        } else {
            int type = this.mBackNavigationInfo.getType();
            if (!this.mShellBackAnimationRegistry.startGesture(type)) {
                this.mActiveCallback = null;
            }
            requestTopUi(true, type);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startSystemAnimation$5() {
        ShellExecutor shellExecutor = this.mShellExecutor;
        BackAnimationController$$ExternalSyntheticLambda1 backAnimationController$$ExternalSyntheticLambda1 = new BackAnimationController$$ExternalSyntheticLambda1(5);
        backAnimationController$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        shellExecutor.execute(backAnimationController$$ExternalSyntheticLambda1);
    }

    private void onBackNavigationInfoReceived(@Nullable BackNavigationInfo backNavigationInfo, @NonNull BackTouchTracker backTouchTracker) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_BACK_PREVIEW_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BACK_PREVIEW, -2720921649798499212L, 0L, String.valueOf(backNavigationInfo));
        }
        if (shouldCancelBackNavigation(backNavigationInfo)) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_BACK_PREVIEW_enabled[4]) {
                ProtoLogImpl_938057023.e(ShellProtoLogGroup.WM_SHELL_BACK_PREVIEW, -5836110555656668314L, 0L, null);
            }
            this.mReceivedNullNavigationInfo = true;
            cancelLatencyTracking();
            tryPilferPointers();
            return;
        }
        if (backNavigationInfo.getType() == 5) {
            scheduleTransitionIdleRunner();
            return;
        }
        if (shouldDispatchToAnimator()) {
            tryPilferPointers();
            return;
        }
        this.mActiveCallback = this.mBackNavigationInfo.getOnBackInvokedCallback();
        cancelLatencyTracking();
        tryDispatchOnBackStarted(this.mActiveCallback, backTouchTracker.createStartEvent());
        if (isAppProgressGenerationAllowed()) {
            return;
        }
        tryPilferPointers();
    }

    private void onGestureFinished() throws IllegalAccessException, NoSuchFieldException, IllegalArgumentException {
        BackTouchTracker activeTracker = getActiveTracker();
        if (!this.mBackGestureStarted || activeTracker == null) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_BACK_PREVIEW_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BACK_PREVIEW, -250489720305009514L, 0L, null);
            }
            this.mDispatchBackpressed = false;
            return;
        }
        boolean triggerBack = activeTracker.getTriggerBack();
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_BACK_PREVIEW_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BACK_PREVIEW, -2950212537194565022L, 3L, Boolean.valueOf(triggerBack));
        }
        if (triggerBack) {
            this.mBackTransitionObserver.update(!shouldCancelBackNavigation(this.mBackNavigationInfo) ? this.mBackNavigationInfo.getFocusedTaskId() : -1);
        }
        boolean z = this.mThresholdCrossed || this.mOnBackStartDispatched;
        this.mThresholdCrossed = false;
        this.mPointersPilfered = false;
        this.mBackAnimationTriggered = false;
        this.mBackGestureStarted = false;
        activeTracker.setState(BackTouchTracker.TouchTrackerState.FINISHED);
        this.mTransitionIdleRunner.mRequestCount = 0;
        if (this.mPostCommitAnimationInProgress) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_BACK_PREVIEW_enabled[3]) {
                ProtoLogImpl_938057023.w(ShellProtoLogGroup.WM_SHELL_BACK_PREVIEW, 6833772699392816046L, 0L, null);
            }
            this.mDispatchBackpressed = false;
            return;
        }
        this.mGestureFinishedBeforeReady = false;
        if (shouldCancelBackNavigation(this.mBackNavigationInfo) || this.mDispatchBackpressed) {
            if (!this.mQueuedTracker.isInInitialState() && ProtoLogImpl_938057023.Cache.WM_SHELL_BACK_PREVIEW_enabled[4]) {
                ProtoLogImpl_938057023.e(ShellProtoLogGroup.WM_SHELL_BACK_PREVIEW, 5250769310321425521L, 0L, null);
            }
            this.mCurrentTracker.reset();
            if (triggerBack) {
                injectBackKey(this.mBackAnimationAdapter.mOriginDisplayId);
            }
            finishBackNavigation(triggerBack);
            return;
        }
        int type = this.mBackNavigationInfo.getType();
        if (!shouldDispatchToAnimator() || !z || this.mShellBackAnimationRegistry.isAnimationCancelledOrNull(type)) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_BACK_PREVIEW_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BACK_PREVIEW, 7659773614139456476L, 0L, null);
            }
            invokeOrCancelBack(this.mCurrentTracker);
            this.mCurrentTracker.reset();
            return;
        }
        if (!this.mShellBackAnimationRegistry.isWaitingAnimation(type)) {
            startPostCommitAnimation();
            return;
        }
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_BACK_PREVIEW_enabled[3]) {
            ProtoLogImpl_938057023.w(ShellProtoLogGroup.WM_SHELL_BACK_PREVIEW, -8669768627275025840L, 0L, null);
        }
        this.mShellExecutor.executeDelayed(this.mAnimationTimeoutRunnable, this.mMaxAnimationDuration);
        this.mGestureFinishedBeforeReady = true;
        this.mBackTransitionHandler.mCloseTransitionRequested = triggerBack;
    }

    private void onGestureStarted(float f, float f2, int i) throws IllegalAccessException, NoSuchFieldException, IllegalArgumentException {
        BackTouchTracker backTouchTracker;
        BackTransitionHandler backTransitionHandler;
        boolean z = this.mPostCommitAnimationInProgress && this.mCurrentTracker.isFinished() && !this.mCurrentTracker.getTriggerBack() && this.mQueuedTracker.isInInitialState();
        if (z) {
            resetTouchTracker();
        }
        boolean z2 = this.mPostCommitAnimationInProgress && this.mCurrentTracker.isFinished() && this.mCurrentTracker.getTriggerBack() && this.mQueuedTracker.isInInitialState();
        BackNavigationInfo backNavigationInfo = this.mBackNavigationInfo;
        boolean z3 = backNavigationInfo != null && (backNavigationInfo.getType() == 3 || this.mBackNavigationInfo.getType() == 2);
        if (z2 && z3 && (backTransitionHandler = this.mBackTransitionHandler) != null && backTransitionHandler.mCloseTransitionRequested && backTransitionHandler.mOnAnimationFinishCallback != null) {
            BackAnimationRunner backAnimationRunner = this.mRunner;
            if (backAnimationRunner != null) {
                backAnimationRunner.removeFinishedCallback();
            }
            this.mShellExecutor.removeCallbacks(this.mAnimationTimeoutRunnable);
            this.mBackTransitionHandler.mOnAnimationFinishCallback.run();
            this.mBackTransitionHandler.mOnAnimationFinishCallback = null;
            onBackAnimationFinished();
            Log.d(TAG, "onGestureStarted, interruptPostCommitAnimation.");
        }
        if (this.mCurrentTracker.isInInitialState()) {
            backTouchTracker = this.mCurrentTracker;
        } else {
            if (!this.mQueuedTracker.isInInitialState()) {
                if (ProtoLogImpl_938057023.Cache.WM_SHELL_BACK_PREVIEW_enabled[3]) {
                    ProtoLogImpl_938057023.w(ShellProtoLogGroup.WM_SHELL_BACK_PREVIEW, -4950819966474305888L, 0L, null);
                    return;
                }
                return;
            }
            backTouchTracker = this.mQueuedTracker;
        }
        backTouchTracker.setGestureStartLocation(f, f2, i);
        backTouchTracker.setState(BackTouchTracker.TouchTrackerState.ACTIVE);
        this.mBackGestureStarted = true;
        this.mIsEdgeLeft = i == 0;
        if (!z) {
            startBackNavigation(backTouchTracker);
            startPredictiveBackAnimationIfNeeded();
        } else {
            if (isAnimationTargetLeashReleased(this.mApps)) {
                Log.w(TAG, "mApps not null but leash is invalid, skip this gesture");
                return;
            }
            this.mPostCommitAnimationInProgress = false;
            this.mShellExecutor.removeCallbacks(this.mAnimationTimeoutRunnable);
            startSystemAnimation();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onInit() {
        createAdapter();
        ShellController shellController = this.mShellController;
        BackAnimationController$$ExternalSyntheticLambda5 backAnimationController$$ExternalSyntheticLambda5 = new BackAnimationController$$ExternalSyntheticLambda5();
        backAnimationController$$ExternalSyntheticLambda5.f$0 = this;
        VarHandle.storeStoreFence();
        shellController.addExternalInterface(IBackAnimation.DESCRIPTOR, backAnimationController$$ExternalSyntheticLambda5, this);
        ShellCommandHandler shellCommandHandler = this.mShellCommandHandler;
        BackAnimationController$$ExternalSyntheticLambda6 backAnimationController$$ExternalSyntheticLambda6 = new BackAnimationController$$ExternalSyntheticLambda6();
        backAnimationController$$ExternalSyntheticLambda6.f$0 = this;
        VarHandle.storeStoreFence();
        shellCommandHandler.addDumpCallback(backAnimationController$$ExternalSyntheticLambda6, this);
        this.mShellController.addConfigurationChangeListener(this);
        registerBackGestureDelegate();
        ValueAnimator.registerDurationScaleChangeListener(this.mAnimationScaleChangeListener);
        updateAnimationScale();
    }

    private void onMove(int i) {
        if (this.mCurrentTracker.isActive()) {
            this.mCurrentTracker.updateSwipeEdge(i);
        }
        if (!this.mBackGestureStarted || shouldCancelBackNavigation(this.mBackNavigationInfo) || this.mActiveCallback == null || !this.mOnBackStartDispatched || this.mQueuedTracker.isActive()) {
            return;
        }
        dispatchOnBackProgressed(this.mActiveCallback, this.mCurrentTracker.createProgressEvent());
    }

    private void registerBackGestureDelegate() {
        InputManager inputManager = this.mInputManager;
        List listOf = List.of(3);
        BackAnimationController$$ExternalSyntheticLambda2 backAnimationController$$ExternalSyntheticLambda2 = new BackAnimationController$$ExternalSyntheticLambda2();
        backAnimationController$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        inputManager.registerKeyGestureEventHandler(listOf, backAnimationController$$ExternalSyntheticLambda2);
    }

    private void requestTopUi(boolean z, int i) {
        BackAnimation.TopUiRequest topUiRequest = this.mRequestTopUiCallback;
        if (topUiRequest != null) {
            if (i == 3 || i == 2) {
                topUiRequest.requestTopUi(z, TAG);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void resetTouchTracker(boolean z) {
        BackNavigationInfo backNavigationInfo;
        BackNavigationInfo backNavigationInfo2;
        BackTouchTracker backTouchTracker = this.mCurrentTracker;
        this.mCurrentTracker = this.mQueuedTracker;
        backTouchTracker.reset();
        this.mQueuedTracker = backTouchTracker;
        if (!this.mCurrentTracker.isInInitialState()) {
            if (this.mCurrentTracker.isFinished() && this.mCurrentTracker.getTriggerBack()) {
                if (ProtoLogImpl_938057023.Cache.WM_SHELL_BACK_PREVIEW_enabled[1]) {
                    ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BACK_PREVIEW, 3664543358694404916L, 0L, null);
                }
                injectBackKey(this.mBackAnimationAdapter.mOriginDisplayId);
                finishBackNavigation(true);
                this.mCurrentTracker.reset();
            } else if (this.mCurrentTracker.isFinished()) {
                if (ProtoLogImpl_938057023.Cache.WM_SHELL_BACK_PREVIEW_enabled[1]) {
                    ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BACK_PREVIEW, 3253074859835012044L, 0L, null);
                }
                this.mCurrentTracker.reset();
            } else if (ProtoLogImpl_938057023.Cache.WM_SHELL_BACK_PREVIEW_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BACK_PREVIEW, -1010179004277836389L, 0L, null);
            }
            this.mGestureFinishedBeforeReady = false;
            return;
        }
        if (!this.mBackGestureStarted) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_BACK_PREVIEW_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BACK_PREVIEW, -8000539581969842372L, 0L, null);
                return;
            }
            return;
        }
        this.mBackGestureStarted = false;
        tryDispatchOnBackCancelled(this.mActiveCallback);
        if (z && (backNavigationInfo2 = this.mBackNavigationInfo) != null) {
            boolean z2 = backNavigationInfo2.getType() == 2 || this.mBackNavigationInfo.getType() == 3 || this.mBackNavigationInfo.getType() == 1 || this.mBackNavigationInfo.getType() == 0;
            IOnBackInvokedCallback onBackInvokedCallback = this.mBackNavigationInfo.getOnBackInvokedCallback();
            if (z2 && onBackInvokedCallback != null && !onBackInvokedCallback.equals(this.mActiveCallback)) {
                tryDispatchOnBackCancelled(onBackInvokedCallback);
            }
        }
        if (this.mBackTransitionHandler.mClosePrepareTransition != null && this.mApps != null && this.mRunner != null && (backNavigationInfo = this.mBackNavigationInfo) != null && (backNavigationInfo.getType() == 2 || this.mBackNavigationInfo.getType() == 3)) {
            Log.d(TAG, "resetTouchTracker onAnimationCancelled! ");
            this.mRunner.onAnimationCancelled();
        }
        finishBackNavigation(false);
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_BACK_PREVIEW_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BACK_PREVIEW, 2388634208657817241L, 0L, null);
        }
    }

    private void scheduleTransitionIdleRunner() {
        this.mBackNavigationInfo = null;
        tryPilferPointers();
        this.mTransitionIdleRunner.mRequestCount++;
        Transitions transitions = this.mTransitions;
        BackAnimationController$$ExternalSyntheticLambda1 backAnimationController$$ExternalSyntheticLambda1 = new BackAnimationController$$ExternalSyntheticLambda1(1);
        backAnimationController$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        transitions.runOnIdle(backAnimationController$$ExternalSyntheticLambda1);
    }

    private void sendBackEvent(int i, int i2, long j) {
        KeyEvent keyEvent = new KeyEvent(j, j, i, 4, 0, 0, -1, 0, 72, 257);
        keyEvent.setFlags(keyEvent.getFlags() | 65536);
        if (this.mDispatchBackpressed) {
            keyEvent.setFlags(keyEvent.getFlags() | 4096);
        }
        Log.d(TAG, "sendBackEvent, action: " + i + " event: " + keyEvent);
        keyEvent.setDisplayId(i2);
        if (((InputManager) this.mContext.getSystemService(InputManager.class)).injectInputEvent(keyEvent, 0) || !ProtoLogImpl_938057023.Cache.WM_SHELL_BACK_PREVIEW_enabled[4]) {
            return;
        }
        ProtoLogImpl_938057023.e(ShellProtoLogGroup.WM_SHELL_BACK_PREVIEW, 351589376826358494L, 0L, null);
    }

    private void setBinderThreadUxFlag(int i) {
        OplusUIFirstManager.getInstance().setBinderThreadUxFlag(-1, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSwipeThresholds(float f, float f2, float f3) {
        this.mCurrentTracker.setProgressThresholds(f, f2, f3);
        this.mQueuedTracker.setProgressThresholds(f, f2, f3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean shouldCancelBackNavigation(BackNavigationInfo backNavigationInfo) throws IllegalAccessException, NoSuchFieldException, IllegalArgumentException {
        return backNavigationInfo == null || backNavigationInfo.getType() == getTypeCancel();
    }

    private boolean shouldDispatchLastProgressToLauncher() {
        BackNavigationInfo backNavigationInfo;
        return (this.mActiveCallback == null || (backNavigationInfo = this.mBackNavigationInfo) == null || backNavigationInfo.getType() != 1) ? false : true;
    }

    private boolean shouldDispatchToAnimator() {
        return !shouldCancelBackNavigation(this.mBackNavigationInfo) && this.mBackNavigationInfo.isPrepareRemoteAnimation();
    }

    private boolean shouldTriggerCloseTransition() {
        BackNavigationInfo backNavigationInfo = this.mBackNavigationInfo;
        if (backNavigationInfo == null) {
            return false;
        }
        int type = backNavigationInfo.getType();
        return type == 1 || type == 3 || type == 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startBackNavigation(@NonNull BackTouchTracker backTouchTracker) {
        if (backTouchTracker != this.mCurrentTracker) {
            Log.d(TAG, "startBackNavigation return since other gesture is being processed");
            scheduleTransitionIdleRunner();
            return;
        }
        try {
            startLatencyTracking();
            if (this.mBackAnimationAdapter != null && this.mShellBackAnimationRegistry.hasSupportedAnimatorsChanged()) {
                this.mBackAnimationAdapter.updateSupportedAnimators(this.mShellBackAnimationRegistry.getSupportedAnimators());
            }
            AdaptiveSmoothShellAnimManager.getInstance().setIsEdgeLeftInAdapter(this.mIsEdgeLeft, this.mBackAnimationAdapter);
            BackNavigationInfo backNavigationInfoStartBackNavigation = this.mActivityTaskManager.startBackNavigation(this.mNavigationObserver, this.mBackAnimationAdapter);
            this.mBackNavigationInfo = backNavigationInfoStartBackNavigation;
            onBackNavigationInfoReceived(backNavigationInfoStartBackNavigation, backTouchTracker);
        } catch (RemoteException e) {
            Log.e(TAG, "Failed to initAnimation", e);
            finishBackNavigation(backTouchTracker.getTriggerBack());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startGestureWithNoEdge() throws IllegalAccessException, NoSuchFieldException, IllegalArgumentException {
        this.mPointersPilfered = true;
        onGestureStarted(0.0f, 0.0f, 2);
        onThresholdCrossed();
        this.mShouldStartOnNextMoveEvent = false;
    }

    private void startLatencyTracking() {
        if (this.mTrackingLatency) {
            cancelLatencyTracking();
        }
        this.mLatencyTracker.onActionStart(25);
        this.mTrackingLatency = true;
    }

    private void startPostCommitAnimation() {
        if (this.mPostCommitAnimationInProgress) {
            return;
        }
        this.mShellExecutor.removeCallbacks(this.mAnimationTimeoutRunnable);
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_BACK_PREVIEW_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BACK_PREVIEW, 1780102699045957800L, 0L, null);
        }
        this.mPostCommitAnimationInProgress = true;
        this.mShellExecutor.executeDelayed(this.mAnimationTimeoutRunnable, this.mMaxAnimationDuration);
        if (!this.mCurrentTracker.getTriggerBack()) {
            tryDispatchOnBackCancelled(this.mActiveCallback);
            return;
        }
        if (shouldDispatchLastProgressToLauncher()) {
            dispatchOnBackProgressed(this.mActiveCallback, this.mCurrentTracker.createProgressEvent());
        }
        if (shouldTriggerCloseTransition()) {
            this.mBackTransitionHandler.mCloseTransitionRequested = true;
            dispatchOnBackInvoked(this.mBackNavigationInfo.getOnBackInvokedCallback());
            this.mRealCallbackInvoked = true;
        }
        dispatchOnBackInvoked(this.mActiveCallback);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startPredictiveBackAnimationIfNeeded() {
        if (this.mThresholdCrossed) {
            ShellExecutor shellExecutor = this.mShellExecutor;
            BackAnimationController$$ExternalSyntheticLambda1 backAnimationController$$ExternalSyntheticLambda1 = new BackAnimationController$$ExternalSyntheticLambda1(0);
            backAnimationController$$ExternalSyntheticLambda1.f$0 = this;
            VarHandle.storeStoreFence();
            shellExecutor.execute(backAnimationController$$ExternalSyntheticLambda1);
        }
    }

    private void startSystemAnimation() {
        if (shouldCancelBackNavigation(this.mBackNavigationInfo)) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_BACK_PREVIEW_enabled[4]) {
                ProtoLogImpl_938057023.e(ShellProtoLogGroup.WM_SHELL_BACK_PREVIEW, -7766921714291428237L, 0L, null);
                return;
            }
            return;
        }
        if (!validateAnimationTargets(this.mApps)) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_BACK_PREVIEW_enabled[3]) {
                ProtoLogImpl_938057023.w(ShellProtoLogGroup.WM_SHELL_BACK_PREVIEW, 6041743927302633703L, 0L, null);
                return;
            }
            return;
        }
        BackAnimationRunner animationRunnerAndInit = this.mShellBackAnimationRegistry.getAnimationRunnerAndInit(this.mBackNavigationInfo);
        if (animationRunnerAndInit == null) {
            IBackAnimationFinishedCallback iBackAnimationFinishedCallback = this.mBackAnimationFinishedCallback;
            if (iBackAnimationFinishedCallback != null) {
                try {
                    iBackAnimationFinishedCallback.onAnimationFinished(false);
                    return;
                } catch (RemoteException e) {
                    Log.w(TAG, "Failed call IBackNaviAnimationController", e);
                    return;
                }
            }
            return;
        }
        this.mActiveCallback = animationRunnerAndInit.getCallback();
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_BACK_PREVIEW_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BACK_PREVIEW, 6216410113069956923L, 0L, null);
        }
        AdaptiveSmoothShellAnimManager.getInstance().setActivityOrientationForRemoteAnimationTargets(this.mApps, this.mBackTransitionHandler.mOpenTransitionInfo);
        this.mRunner = animationRunnerAndInit;
        AdaptiveSmoothShellAnimManager.getInstance().setTaskLeashForRemoteAnimationTargets(this.mApps, this.mBackTransitionHandler.mOpenTransitionInfo);
        setBinderThreadUxFlag(1);
        RemoteAnimationTarget[] remoteAnimationTargetArr = this.mApps;
        BackAnimationController$$ExternalSyntheticLambda1 backAnimationController$$ExternalSyntheticLambda1 = new BackAnimationController$$ExternalSyntheticLambda1(6);
        backAnimationController$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        animationRunnerAndInit.startAnimation(remoteAnimationTargetArr, null, null, backAnimationController$$ExternalSyntheticLambda1);
        setBinderThreadUxFlag(0);
        if (this.mApps.length >= 1) {
            BackMotionEvent backMotionEventCreateStartEvent = this.mCurrentTracker.createStartEvent();
            dispatchOnBackStarted(this.mActiveCallback, backMotionEventCreateStartEvent);
            dispatchOnBackStarted(this.mBackNavigationInfo.getOnBackInvokedCallback(), backMotionEventCreateStartEvent);
        }
    }

    private void tryDispatchOnBackCancelled(IOnBackInvokedCallback iOnBackInvokedCallback) {
        if (!this.mOnBackStartDispatched) {
            Log.d(TAG, "Skipping dispatching onBackCancelled. Start was never dispatched.");
            return;
        }
        if (iOnBackInvokedCallback == null) {
            return;
        }
        try {
            Trace.traceBegin(32L, "dispatchOnBackCancelled");
            Log.d(TAG, "dispatchOnBackCancelled, callback: " + iOnBackInvokedCallback + ", " + Debug.getCallers(5));
            iOnBackInvokedCallback.onBackCancelled();
            Trace.traceEnd(32L);
        } catch (RemoteException e) {
            Log.e(TAG, "dispatchOnBackCancelled error: ", e);
        }
    }

    private void tryDispatchOnBackStarted(IOnBackInvokedCallback iOnBackInvokedCallback, BackMotionEvent backMotionEvent) {
        if (this.mOnBackStartDispatched || iOnBackInvokedCallback == null) {
            return;
        }
        if (this.mThresholdCrossed || !this.mRequirePointerPilfer) {
            dispatchOnBackStarted(iOnBackInvokedCallback, backMotionEvent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void tryPilferPointers() {
        if (this.mPointersPilfered || !this.mThresholdCrossed) {
            return;
        }
        Runnable runnable = this.mPilferPointerCallback;
        if (runnable != null) {
            runnable.run();
        }
        this.mPointersPilfered = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateAnimationScale() {
        this.mMaxAnimationDuration = Math.round(Math.max(Math.min(ValueAnimator.getDurationScale(), 20.0f), 1.0f) * 2000.0f);
    }

    private void updateTouchableArea() {
        this.mTouchableArea.set(this.mWindowManager.getCurrentWindowMetrics().getBounds());
    }

    public static boolean validateAnimationTargets(RemoteAnimationTarget[] remoteAnimationTargetArr) {
        if (remoteAnimationTargetArr == null || remoteAnimationTargetArr.length == 0) {
            Log.w(TAG, "validateAnimationTargets apps is null");
            return false;
        }
        for (int length = remoteAnimationTargetArr.length - 1; length >= 0; length--) {
            if (!remoteAnimationTargetArr[length].leash.isValid()) {
                Log.w(TAG, "validateAnimationTargets leash is invalid: " + remoteAnimationTargetArr[length].leash);
                return false;
            }
        }
        return true;
    }

    @VisibleForTesting
    public void finishBackNavigation(boolean z) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_BACK_PREVIEW_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BACK_PREVIEW, 2915969425923977423L, 0L, null);
        }
        this.mActiveCallback = null;
        this.mApps = null;
        this.mOnBackStartDispatched = false;
        this.mPointersPilfered = false;
        this.mBackAnimationTriggered = false;
        this.mDispatchBackpressed = false;
        this.mRunner = null;
        this.mGestureFinishedBeforeReady = false;
        this.mIsOpenSmartSideBar = false;
        this.mShellBackAnimationRegistry.resetDefaultCrossActivity();
        cancelLatencyTracking();
        this.mReceivedNullNavigationInfo = false;
        BackNavigationInfo backNavigationInfo = this.mBackNavigationInfo;
        if (backNavigationInfo != null) {
            this.mPreviousNavigationType = backNavigationInfo.getType();
            this.mBackNavigationInfo.onBackNavigationFinished(z);
            this.mBackNavigationInfo = null;
            requestTopUi(false, this.mPreviousNavigationType);
        }
    }

    public BackAnimation getBackAnimationImpl() {
        return this.mBackAnimation;
    }

    @Override // com.android.wm.shell.common.RemoteCallable
    public Context getContext() {
        return this.mContext;
    }

    public int getLatestTriggerBackTask() {
        return this.mBackTransitionObserver.mFocusedTaskId;
    }

    @Override // com.android.wm.shell.common.RemoteCallable
    public ShellExecutor getRemoteCallExecutor() {
        return this.mShellExecutor;
    }

    @VisibleForTesting
    public void onBackAnimationFinished() throws IllegalAccessException, NoSuchFieldException, IllegalArgumentException {
        if (this.mPostCommitAnimationInProgress) {
            finishBackAnimation();
        } else {
            TransitionLog.always("BackAnimationController#onBackAnimationFinished return mPostCommitAnimationInProgress is false");
        }
    }

    @Override // com.android.wm.shell.sysui.ConfigurationChangeListener
    public void onConfigurationChanged(Configuration configuration) {
        this.mShellBackAnimationRegistry.onConfigurationChanged(configuration);
        updateTouchableArea();
    }

    public void onMotionEvent(float f, float f2, int i, int i2, int i3) throws IllegalAccessException, NoSuchFieldException, IllegalArgumentException {
        boolean zSimulateTouchDisplay;
        this.mBackAnimationAdapter.mOriginDisplayId = i3;
        BackTouchTracker activeTracker = getActiveTracker();
        if (activeTracker != null) {
            activeTracker.update(f, f2);
        }
        if (this.mCurrentTracker.isFinished() && this.mQueuedTracker.isFinished()) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_BACK_PREVIEW_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BACK_PREVIEW, -2731934872007265096L, 0L, null);
                return;
            }
            return;
        }
        int i4 = 4;
        int i5 = 0;
        if (this.mBackGestureStarted && this.mCurrentTracker.isInInitialState() && this.mQueuedTracker.isInInitialState()) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_BACK_PREVIEW_enabled[4]) {
                ProtoLogImpl_938057023.e(ShellProtoLogGroup.WM_SHELL_BACK_PREVIEW, 5984358004837069330L, 0L, null);
            }
            this.mBackGestureStarted = false;
        }
        if (i != 0) {
            if (i == 2) {
                if (!this.mBackGestureStarted && this.mShouldStartOnNextMoveEvent) {
                    onGestureStarted(f, f2, i2);
                    this.mShouldStartOnNextMoveEvent = false;
                }
                onMove(i2);
                return;
            }
            if (i == 1 || i == 3) {
                if (this.mNonGestureHandlers.isEmpty()) {
                    handleFinishKeyAction(i);
                    return;
                } else {
                    this.mNonGestureHandlers.getLast().mLatestKeyAction = i;
                    return;
                }
            }
            return;
        }
        if (this.mBackGestureStarted) {
            return;
        }
        if (i2 != 2) {
            this.mShouldStartOnNextMoveEvent = true;
            return;
        }
        try {
            zSimulateTouchDisplay = this.mActivityTaskManager.simulateTouchDisplay(i3);
        } catch (RemoteException e) {
            Log.e(TAG, "Failed to simulateBackInject", e);
            zSimulateTouchDisplay = false;
        }
        if (!zSimulateTouchDisplay) {
            startGestureWithNoEdge();
            return;
        }
        this.mNonGestureHandlers.add(new NonGestureStartHandler(this, i5));
        ShellExecutor shellExecutor = this.mShellExecutor;
        BackAnimationController$$ExternalSyntheticLambda1 backAnimationController$$ExternalSyntheticLambda1 = new BackAnimationController$$ExternalSyntheticLambda1(i4);
        backAnimationController$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        shellExecutor.executeDelayed(backAnimationController$$ExternalSyntheticLambda1, 0L);
    }

    @VisibleForTesting
    public void onThresholdCrossed() {
        this.mThresholdCrossed = true;
        if (shouldCancelBackNavigation(this.mBackNavigationInfo) && this.mReceivedNullNavigationInfo) {
            tryPilferPointers();
            return;
        }
        boolean zShouldDispatchToAnimator = shouldDispatchToAnimator();
        if (!zShouldDispatchToAnimator && this.mActiveCallback != null) {
            this.mCurrentTracker.updateStartLocation();
            tryDispatchOnBackStarted(this.mActiveCallback, this.mCurrentTracker.createStartEvent());
            if (!shouldCancelBackNavigation(this.mBackNavigationInfo) && !isAppProgressGenerationAllowed()) {
                tryPilferPointers();
            }
        } else if (zShouldDispatchToAnimator) {
            tryPilferPointers();
        }
        if (getActiveTracker() != null && this.mActiveCallback == null && this.mBackGestureStarted) {
            startPredictiveBackAnimationIfNeeded();
        }
    }

    public void registerAnimation(int i, @NonNull BackAnimationRunner backAnimationRunner, @NonNull RemoteTransition remoteTransition) {
        this.mShellBackAnimationRegistry.registerAnimation(i, backAnimationRunner);
        this.mRemoteTransitionDefinition.set(i, remoteTransition);
    }

    public void setTriggerBack(boolean z) {
        if (!this.mNonGestureHandlers.isEmpty()) {
            this.mNonGestureHandlers.getLast().setTriggerBack(z);
            return;
        }
        IOnBackInvokedCallback iOnBackInvokedCallback = this.mActiveCallback;
        if (iOnBackInvokedCallback != null) {
            try {
                iOnBackInvokedCallback.setTriggerBack(z);
            } catch (RemoteException e) {
                Log.e(TAG, "remote setTriggerBack error: ", e);
            }
        }
        BackTouchTracker activeTracker = getActiveTracker();
        if (activeTracker != null) {
            activeTracker.setTriggerBack(z);
        }
    }

    public void unregisterAnimation(int i) {
        this.mShellBackAnimationRegistry.unregisterAnimation(i);
        this.mRemoteTransitionDefinition.remove(i);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class BackAnimationImpl implements BackAnimation {
        private BackAnimationImpl() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onBackMotion$0(float f, float f2, int i, int i2, int i3) throws IllegalAccessException, NoSuchFieldException, IllegalArgumentException {
            BackAnimationController.this.onMotionEvent(f, f2, i, i2, i3);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$setOpenSmartSideBarState$5(boolean z) {
            BackAnimationController.this.mIsOpenSmartSideBar = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$setPilferPointerCallback$3(Runnable runnable) {
            BackAnimationController.this.mPilferPointerCallback = runnable;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$setSwipeThresholds$2(float f, float f2, float f3) {
            BackAnimationController.this.setSwipeThresholds(f, f2, f3);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$setTopUiRequestCallback$4(BackAnimation.TopUiRequest topUiRequest) {
            BackAnimationController.this.mRequestTopUiCallback = topUiRequest;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$setTriggerBack$1(boolean z) {
            BackAnimationController.this.setTriggerBack(z);
        }

        @Override // com.android.wm.shell.back.BackAnimation
        public void onBackMotion(float f, float f2, int i, int i2, int i3) {
            ShellExecutor shellExecutor = BackAnimationController.this.mShellExecutor;
            BackAnimationController$BackAnimationImpl$$ExternalSyntheticLambda3 backAnimationController$BackAnimationImpl$$ExternalSyntheticLambda3 = new BackAnimationController$BackAnimationImpl$$ExternalSyntheticLambda3();
            backAnimationController$BackAnimationImpl$$ExternalSyntheticLambda3.f$0 = this;
            backAnimationController$BackAnimationImpl$$ExternalSyntheticLambda3.f$1 = f;
            backAnimationController$BackAnimationImpl$$ExternalSyntheticLambda3.f$2 = f2;
            backAnimationController$BackAnimationImpl$$ExternalSyntheticLambda3.f$3 = i;
            backAnimationController$BackAnimationImpl$$ExternalSyntheticLambda3.f$4 = i2;
            backAnimationController$BackAnimationImpl$$ExternalSyntheticLambda3.f$5 = i3;
            VarHandle.storeStoreFence();
            shellExecutor.execute(backAnimationController$BackAnimationImpl$$ExternalSyntheticLambda3);
        }

        @Override // com.android.wm.shell.back.BackAnimation
        public void onThresholdCrossed() {
            ShellExecutor shellExecutor = BackAnimationController.this.mShellExecutor;
            BackAnimationController backAnimationController = BackAnimationController.this;
            BackAnimationController$$ExternalSyntheticLambda1 backAnimationController$$ExternalSyntheticLambda1 = new BackAnimationController$$ExternalSyntheticLambda1(9);
            backAnimationController$$ExternalSyntheticLambda1.f$0 = backAnimationController;
            VarHandle.storeStoreFence();
            shellExecutor.execute(backAnimationController$$ExternalSyntheticLambda1);
        }

        @Override // com.android.wm.shell.back.BackAnimation
        public void setOpenSmartSideBarState(boolean z) {
            ShellExecutor shellExecutor = BackAnimationController.this.mShellExecutor;
            BackAnimationController$BackAnimationImpl$$ExternalSyntheticLambda5 backAnimationController$BackAnimationImpl$$ExternalSyntheticLambda5 = new BackAnimationController$BackAnimationImpl$$ExternalSyntheticLambda5(1);
            backAnimationController$BackAnimationImpl$$ExternalSyntheticLambda5.f$0 = this;
            backAnimationController$BackAnimationImpl$$ExternalSyntheticLambda5.f$1 = z;
            VarHandle.storeStoreFence();
            shellExecutor.execute(backAnimationController$BackAnimationImpl$$ExternalSyntheticLambda5);
        }

        @Override // com.android.wm.shell.back.BackAnimation
        public void setPilferPointerCallback(Runnable runnable) {
            ShellExecutor shellExecutor = BackAnimationController.this.mShellExecutor;
            BackAnimationController$1$$ExternalSyntheticLambda0 backAnimationController$1$$ExternalSyntheticLambda0 = new BackAnimationController$1$$ExternalSyntheticLambda0(1);
            backAnimationController$1$$ExternalSyntheticLambda0.f$0 = this;
            backAnimationController$1$$ExternalSyntheticLambda0.f$1 = runnable;
            VarHandle.storeStoreFence();
            shellExecutor.execute(backAnimationController$1$$ExternalSyntheticLambda0);
        }

        @Override // com.android.wm.shell.back.BackAnimation
        public void setStatusBarCustomizer(StatusBarCustomizer statusBarCustomizer) {
            BackAnimationController.this.mCustomizer = statusBarCustomizer;
            BackAnimationController.this.mAnimationBackground.setStatusBarCustomizer(statusBarCustomizer);
        }

        @Override // com.android.wm.shell.back.BackAnimation
        public void setSwipeThresholds(float f, float f2, float f3) {
            ShellExecutor shellExecutor = BackAnimationController.this.mShellExecutor;
            BackAnimationController$BackAnimationImpl$$ExternalSyntheticLambda4 backAnimationController$BackAnimationImpl$$ExternalSyntheticLambda4 = new BackAnimationController$BackAnimationImpl$$ExternalSyntheticLambda4();
            backAnimationController$BackAnimationImpl$$ExternalSyntheticLambda4.f$0 = this;
            backAnimationController$BackAnimationImpl$$ExternalSyntheticLambda4.f$1 = f;
            backAnimationController$BackAnimationImpl$$ExternalSyntheticLambda4.f$2 = f2;
            backAnimationController$BackAnimationImpl$$ExternalSyntheticLambda4.f$3 = f3;
            VarHandle.storeStoreFence();
            shellExecutor.execute(backAnimationController$BackAnimationImpl$$ExternalSyntheticLambda4);
        }

        @Override // com.android.wm.shell.back.BackAnimation
        public void setTopUiRequestCallback(BackAnimation.TopUiRequest topUiRequest) {
            ShellExecutor shellExecutor = BackAnimationController.this.mShellExecutor;
            BackAnimationController$1$$ExternalSyntheticLambda0 backAnimationController$1$$ExternalSyntheticLambda0 = new BackAnimationController$1$$ExternalSyntheticLambda0(2);
            backAnimationController$1$$ExternalSyntheticLambda0.f$0 = this;
            backAnimationController$1$$ExternalSyntheticLambda0.f$1 = topUiRequest;
            VarHandle.storeStoreFence();
            shellExecutor.execute(backAnimationController$1$$ExternalSyntheticLambda0);
        }

        @Override // com.android.wm.shell.back.BackAnimation
        public void setTriggerBack(boolean z) {
            ShellExecutor shellExecutor = BackAnimationController.this.mShellExecutor;
            BackAnimationController$BackAnimationImpl$$ExternalSyntheticLambda5 backAnimationController$BackAnimationImpl$$ExternalSyntheticLambda5 = new BackAnimationController$BackAnimationImpl$$ExternalSyntheticLambda5(0);
            backAnimationController$BackAnimationImpl$$ExternalSyntheticLambda5.f$0 = this;
            backAnimationController$BackAnimationImpl$$ExternalSyntheticLambda5.f$1 = z;
            VarHandle.storeStoreFence();
            shellExecutor.execute(backAnimationController$BackAnimationImpl$$ExternalSyntheticLambda5);
        }

        public /* synthetic */ BackAnimationImpl(BackAnimationController backAnimationController, int i) {
            this();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    class NonGestureStartHandler implements Runnable {
        private int mLatestKeyAction;
        private Boolean mSetTriggerBack;

        private NonGestureStartHandler() {
        }

        @Override // java.lang.Runnable
        public void run() throws IllegalAccessException, NoSuchFieldException, IllegalArgumentException {
            BackAnimationController.this.startGestureWithNoEdge();
            Boolean bool = this.mSetTriggerBack;
            if (bool != null) {
                BackAnimationController.this.setTriggerBack(bool.booleanValue());
            }
            int i = this.mLatestKeyAction;
            if (i == 1 || i == 3) {
                BackAnimationController.this.handleFinishKeyAction(i);
            }
        }

        public void setTriggerBack(boolean z) {
            this.mSetTriggerBack = Boolean.valueOf(z);
        }

        public /* synthetic */ NonGestureStartHandler(BackAnimationController backAnimationController, int i) {
            this();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    class TransitionIdleRunner implements Runnable {
        int mRequestCount;

        private TransitionIdleRunner() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.mRequestCount == 0 || !BackAnimationController.this.mCurrentTracker.isActive()) {
                return;
            }
            if (this.mRequestCount > 2) {
                this.mRequestCount = 0;
                return;
            }
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_BACK_PREVIEW_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BACK_PREVIEW, 8976027606002646254L, 0L, null);
            }
            this.mRequestCount = 0;
            BackAnimationController backAnimationController = BackAnimationController.this;
            backAnimationController.startBackNavigation(backAnimationController.mCurrentTracker);
            BackAnimationController.this.startPredictiveBackAnimationIfNeeded();
        }

        public /* synthetic */ TransitionIdleRunner(BackAnimationController backAnimationController, int i) {
            this();
        }
    }

    public void registerAnimation(int i, @NonNull BackAnimationRunner backAnimationRunner) {
        this.mShellBackAnimationRegistry.registerAnimation(i, backAnimationRunner);
    }

    @SuppressLint({"MissingPermission"})
    private void sendBackEvent(int i, int i2) {
        sendBackEvent(i, i2, SystemClock.uptimeMillis());
    }

    public BackAnimationController(@NonNull ShellInit shellInit, @NonNull ShellController shellController, @NonNull @ShellMainThread ShellExecutor shellExecutor, Context context, @NonNull BackAnimationBackground backAnimationBackground, ShellBackAnimationRegistry shellBackAnimationRegistry, ShellCommandHandler shellCommandHandler, Transitions transitions, @ShellMainThread Handler handler) {
        this(shellInit, shellController, shellExecutor, ActivityTaskManager.getService(), context, backAnimationBackground, shellBackAnimationRegistry, shellCommandHandler, transitions, handler);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void resetTouchTracker() {
        resetTouchTracker(false);
    }
}
