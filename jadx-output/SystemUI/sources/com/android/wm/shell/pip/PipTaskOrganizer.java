package com.android.wm.shell.pip;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.annotation.NonNull;
import android.annotation.Nullable;
import android.app.ActivityManager;
import android.app.PictureInPictureParams;
import android.app.RemoteAction;
import android.app.TaskInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Debug;
import android.os.SystemProperties;
import android.util.RotationUtils;
import android.view.Choreographer;
import android.view.SurfaceControl;
import android.window.DisplayAreaInfo;
import android.window.TaskSnapshot;
import android.window.WindowContainerToken;
import android.window.WindowContainerTransaction;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.compose.runtime.composer.gapbuffer.changelist.ChangeList$$ExternalSyntheticOutline0;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.protolog.ProtoLogImpl_938057023;
import com.android.systemui.accessibility.data.repository.UserA11yQsShortcutsRepository;
import com.android.wm.shell.R;
import com.android.wm.shell.RootTaskDisplayAreaOrganizer;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.ScreenshotUtils;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.SyncTransactionQueue;
import com.android.wm.shell.common.pip.PipBoundsAlgorithm;
import com.android.wm.shell.common.pip.PipBoundsState;
import com.android.wm.shell.common.pip.PipDisplayLayoutState;
import com.android.wm.shell.common.pip.PipMenuController;
import com.android.wm.shell.common.pip.PipPerfHintController;
import com.android.wm.shell.common.pip.PipUiEventLogger;
import com.android.wm.shell.common.pip.PipUtils;
import com.android.wm.shell.desktopmode.DesktopModeUtils;
import com.android.wm.shell.desktopmode.DesktopUserRepositories;
import com.android.wm.shell.desktopmode.data.DesktopRepository;
import com.android.wm.shell.pip.PipAnimationController;
import com.android.wm.shell.pip.PipSurfaceTransactionHelper;
import com.android.wm.shell.pip.PipTransitionController;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.animation.Interpolators;
import com.android.wm.shell.shared.annotations.ShellMainThread;
import com.android.wm.shell.shared.pip.PipFlags;
import com.android.wm.shell.splitscreen.SplitScreenController;
import com.android.wm.shell.startingsurface.OplusShellStartingWindowUtils;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.Transitions;
import com.oplus.dynamicframerate.DynamicFrameRateManager;
import com.oplus.pip.util.LogUtil;
import com.oplus.zoom.common.ZoomParameterHelper;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.StringJoiner;
import java.util.concurrent.Executor;
import java.util.function.Consumer;
import java.util.function.IntConsumer;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class PipTaskOrganizer implements ShellTaskOrganizer.TaskListener, DisplayController.OnDisplaysChangedListener {
    private static final int ANIMATION_TYPE_ID = 20102;
    private static final int CONTENT_OVERLAY_FADE_OUT_DELAY_MS = 500;
    private static final int CONTENT_OVERLAY_FADE_OUT_DELAY_MS_FOR_PAD = 400;
    private static final String TAG = "PipTaskOrganizer";
    private final Context mContext;
    private final int mCrossFadeAnimationDuration;
    private int mCurrentRotation;
    private ActivityManager.RunningTaskInfo mDeferredTaskInfo;
    private final Optional<DesktopUserRepositories> mDesktopUserRepositoriesOptional;
    private final DisplayController mDisplayController;
    private final int mEnterAnimationDuration;
    private final int mExitAnimationDuration;
    protected SurfaceControl mLeash;
    protected final ShellExecutor mMainExecutor;
    private int mNextRotation;
    private IntConsumer mOnDisplayIdChangeCallback;
    protected PictureInPictureParams mPictureInPictureParams;
    private final PipAnimationController mPipAnimationController;
    private final PipBoundsAlgorithm mPipBoundsAlgorithm;
    private final PipBoundsState mPipBoundsState;
    private final PipDisplayLayoutState mPipDisplayLayoutState;
    private Runnable mPipFinishResizeWCTRunnable;

    @NonNull
    private final PipMenuController mPipMenuController;

    @Nullable
    SurfaceControl mPipOverlay;
    protected final PipParamsChangedForwarder mPipParamsChangedForwarder;

    @Nullable
    private final PipPerfHintController mPipPerfHintController;
    protected final PipTransitionController mPipTransitionController;
    protected PipTransitionState mPipTransitionState;
    private final PipUiEventLogger mPipUiEventLoggerLogger;
    private final RootTaskDisplayAreaOrganizer mRootTaskDisplayAreaOrganizer;
    private final Optional<SplitScreenController> mSplitScreenOptional;
    private final PipSurfaceTransactionHelper mSurfaceTransactionHelper;

    @Nullable
    private Rect mSwipeSourceRectHint;
    private final SyncTransactionQueue mSyncTransactionQueue;
    private ActivityManager.RunningTaskInfo mTaskInfo;
    protected final ShellTaskOrganizer mTaskOrganizer;
    private WindowContainerToken mToken;
    private boolean mWaitForFixedRotation;
    private static final boolean DEBUG = LogUtil.DEBUG;
    private static final int mDynamicFrameRateType = DynamicFrameRateManager.getDynamicFrameRateType();
    private static final int EXTRA_CONTENT_OVERLAY_FADE_OUT_DELAY_MS = SystemProperties.getInt("persist.wm.debug.extra_content_overlay_fade_out_delay_ms", 400);
    boolean mHasSetCornerShadowRadius = false;
    private final Rect mTaskBounds = new Rect();
    private final PipAnimationController.PipAnimationCallback mPipAnimationCallback = new AnonymousClass1();

    @VisibleForTesting
    final PipTransitionController.PipTransitionCallback mPipTransitionCallback = new PipTransitionController.PipTransitionCallback() { // from class: com.android.wm.shell.pip.PipTaskOrganizer.2
        @Override // com.android.wm.shell.pip.PipTransitionController.PipTransitionCallback
        public void onPipTransitionCanceled(int i) {
        }

        @Override // com.android.wm.shell.pip.PipTransitionController.PipTransitionCallback
        public void onPipTransitionFinished(int i) {
            if (i != 2 || PipTaskOrganizer.this.mDeferredTaskInfo == null) {
                return;
            }
            PipTaskOrganizer pipTaskOrganizer = PipTaskOrganizer.this;
            pipTaskOrganizer.onTaskInfoChanged(pipTaskOrganizer.mDeferredTaskInfo);
            PipTaskOrganizer.this.mDeferredTaskInfo = null;
        }

        @Override // com.android.wm.shell.pip.PipTransitionController.PipTransitionCallback
        public void onPipTransitionStarted(int i, Rect rect) {
        }
    };
    private final PipAnimationController.PipTransactionHandler mPipTransactionHandler = new PipAnimationController.PipTransactionHandler() { // from class: com.android.wm.shell.pip.PipTaskOrganizer.3
        @Override // com.android.wm.shell.pip.PipAnimationController.PipTransactionHandler
        public boolean handlePipTransaction(SurfaceControl surfaceControl, SurfaceControl.Transaction transaction, Rect rect, float f) {
            if (!PipTaskOrganizer.this.shouldSyncPipTransactionWithMenu()) {
                return false;
            }
            PipTaskOrganizer.this.mPipMenuController.movePipMenu(surfaceControl, transaction, rect, f);
            return true;
        }
    };

    @NonNull
    final Rect mAppBounds = new Rect();
    protected PipSurfaceTransactionHelper.SurfaceControlTransactionFactory mSurfaceControlTransactionFactory = new PipSurfaceTransactionHelper.VsyncSurfaceControlTransactionFactory();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.pip.PipTaskOrganizer$1, reason: invalid class name */
    class AnonymousClass1 extends PipAnimationController.PipAnimationCallback {
        private boolean mIsCancelled;

        @Nullable
        private PipPerfHintController.PipHighPerfSession mPipHighPerfSession;

        public AnonymousClass1() {
        }

        private void cleanUpHighPerfSessionMaybe() {
            PipPerfHintController.PipHighPerfSession pipHighPerfSession = this.mPipHighPerfSession;
            if (pipHighPerfSession != null) {
                pipHighPerfSession.close();
                this.mPipHighPerfSession = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onPipAnimationEnd$0(SurfaceControl.Transaction transaction, Rect rect, int i, int i2) {
            PipTaskOrganizer.this.finishResize(transaction, rect, i, i2);
            PipTaskOrganizer.this.sendOnPipTransitionFinished(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void onHighPerfSessionTimeout(PipPerfHintController.PipHighPerfSession pipHighPerfSession) {
        }

        @Override // com.android.wm.shell.pip.PipAnimationController.PipAnimationCallback
        public void onPipAnimationCancel(TaskInfo taskInfo, PipAnimationController.PipTransitionAnimator pipTransitionAnimator) {
            PipTaskOrganizer pipTaskOrganizer;
            SurfaceControl surfaceControl;
            int transitionDirection = pipTransitionAnimator.getTransitionDirection();
            this.mIsCancelled = true;
            if (PipAnimationController.isInPipDirection(transitionDirection) && (surfaceControl = (pipTaskOrganizer = PipTaskOrganizer.this).mPipOverlay) != null) {
                pipTaskOrganizer.fadeOutAndRemoveOverlay(surfaceControl, null, true);
            }
            PipTaskOrganizer.this.sendOnPipTransitionCancelled(transitionDirection);
        }

        @Override // com.android.wm.shell.pip.PipAnimationController.PipAnimationCallback
        public void onPipAnimationEnd(TaskInfo taskInfo, SurfaceControl.Transaction transaction, PipAnimationController.PipTransitionAnimator pipTransitionAnimator) {
            PipTaskOrganizer pipTaskOrganizer;
            SurfaceControl surfaceControl;
            cleanUpHighPerfSessionMaybe();
            int transitionDirection = pipTransitionAnimator.getTransitionDirection();
            if (this.mIsCancelled) {
                PipTaskOrganizer.this.sendOnPipTransitionFinished(transitionDirection);
                PipTaskOrganizer.this.maybePerformFinishResizeCallback();
                return;
            }
            int animationType = pipTransitionAnimator.getAnimationType();
            Rect destinationBounds = pipTransitionAnimator.getDestinationBounds();
            boolean z = true;
            if (PipAnimationController.isInPipDirection(transitionDirection) && (surfaceControl = (pipTaskOrganizer = PipTaskOrganizer.this).mPipOverlay) != null) {
                pipTaskOrganizer.fadeOutAndRemoveOverlay(surfaceControl, null, true);
            }
            if (PipTaskOrganizer.this.mWaitForFixedRotation && animationType == 0 && transitionDirection == 2) {
                PipSurfaceTransactionHelper pipSurfaceTransactionHelper = PipTaskOrganizer.this.mSurfaceTransactionHelper;
                PipTaskOrganizer pipTaskOrganizer2 = PipTaskOrganizer.this;
                pipSurfaceTransactionHelper.round(transaction, pipTaskOrganizer2.mLeash, pipTaskOrganizer2.isInPip());
                return;
            }
            if (!PipAnimationController.isOutPipDirection(transitionDirection) && !PipAnimationController.isRemovePipDirection(transitionDirection)) {
                z = false;
            }
            if (PipTaskOrganizer.this.mPipTransitionState.getTransitionState() != 5 || z) {
                PipTaskOrganizer pipTaskOrganizer3 = PipTaskOrganizer.this;
                Executor executor = pipTaskOrganizer3.mMainExecutor;
                PipTaskOrganizer$1$$ExternalSyntheticLambda1 pipTaskOrganizer$1$$ExternalSyntheticLambda1 = new PipTaskOrganizer$1$$ExternalSyntheticLambda1();
                pipTaskOrganizer$1$$ExternalSyntheticLambda1.f$0 = pipTaskOrganizer3;
                VarHandle.storeStoreFence();
                transaction.addTransactionCommittedListener(executor, pipTaskOrganizer$1$$ExternalSyntheticLambda1);
                PipTaskOrganizer pipTaskOrganizer4 = PipTaskOrganizer.this;
                PipTaskOrganizer$1$$ExternalSyntheticLambda2 pipTaskOrganizer$1$$ExternalSyntheticLambda2 = new PipTaskOrganizer$1$$ExternalSyntheticLambda2();
                pipTaskOrganizer$1$$ExternalSyntheticLambda2.f$0 = this;
                pipTaskOrganizer$1$$ExternalSyntheticLambda2.f$1 = transaction;
                pipTaskOrganizer$1$$ExternalSyntheticLambda2.f$2 = destinationBounds;
                pipTaskOrganizer$1$$ExternalSyntheticLambda2.f$3 = transitionDirection;
                pipTaskOrganizer$1$$ExternalSyntheticLambda2.f$4 = animationType;
                VarHandle.storeStoreFence();
                pipTaskOrganizer4.finishResizeDelayedIfNeeded(pipTaskOrganizer$1$$ExternalSyntheticLambda2);
            }
        }

        @Override // com.android.wm.shell.pip.PipAnimationController.PipAnimationCallback
        public void onPipAnimationStart(TaskInfo taskInfo, PipAnimationController.PipTransitionAnimator pipTransitionAnimator) {
            if (PipTaskOrganizer.this.mPipPerfHintController != null) {
                PipPerfHintController pipPerfHintController = PipTaskOrganizer.this.mPipPerfHintController;
                PipTaskOrganizer$$ExternalSyntheticLambda5 pipTaskOrganizer$$ExternalSyntheticLambda5 = new PipTaskOrganizer$$ExternalSyntheticLambda5(1);
                pipTaskOrganizer$$ExternalSyntheticLambda5.f$0 = this;
                VarHandle.storeStoreFence();
                this.mPipHighPerfSession = pipPerfHintController.startSession(pipTaskOrganizer$$ExternalSyntheticLambda5, "PipTaskOrganizer::mPipAnimationCallback");
            }
            int transitionDirection = pipTransitionAnimator.getTransitionDirection();
            this.mIsCancelled = false;
            PipTaskOrganizer.this.sendOnPipTransitionStarted(transitionDirection);
        }
    }

    public PipTaskOrganizer(Context context, @NonNull ShellInit shellInit, @NonNull SyncTransactionQueue syncTransactionQueue, @NonNull PipTransitionState pipTransitionState, @NonNull PipBoundsState pipBoundsState, @NonNull PipDisplayLayoutState pipDisplayLayoutState, @NonNull PipBoundsAlgorithm pipBoundsAlgorithm, @NonNull PipMenuController pipMenuController, @NonNull PipAnimationController pipAnimationController, @NonNull PipSurfaceTransactionHelper pipSurfaceTransactionHelper, @NonNull PipTransitionController pipTransitionController, @NonNull PipParamsChangedForwarder pipParamsChangedForwarder, Optional<SplitScreenController> optional, Optional<PipPerfHintController> optional2, Optional<DesktopUserRepositories> optional3, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, @NonNull DisplayController displayController, @NonNull PipUiEventLogger pipUiEventLogger, @NonNull ShellTaskOrganizer shellTaskOrganizer, @ShellMainThread ShellExecutor shellExecutor) {
        int i = 0;
        this.mContext = context;
        this.mSyncTransactionQueue = syncTransactionQueue;
        this.mPipTransitionState = pipTransitionState;
        this.mPipBoundsState = pipBoundsState;
        this.mPipDisplayLayoutState = pipDisplayLayoutState;
        this.mPipBoundsAlgorithm = pipBoundsAlgorithm;
        this.mPipMenuController = pipMenuController;
        this.mPipTransitionController = pipTransitionController;
        this.mPipParamsChangedForwarder = pipParamsChangedForwarder;
        this.mEnterAnimationDuration = context.getResources().getInteger(R.integer.config_pipEnterAnimationDuration);
        this.mExitAnimationDuration = context.getResources().getInteger(R.integer.config_pipExitAnimationDuration);
        this.mCrossFadeAnimationDuration = context.getResources().getInteger(R.integer.config_pipCrossfadeAnimationDuration);
        this.mSurfaceTransactionHelper = pipSurfaceTransactionHelper;
        this.mPipAnimationController = pipAnimationController;
        this.mPipUiEventLoggerLogger = pipUiEventLogger;
        this.mSplitScreenOptional = optional;
        this.mPipPerfHintController = optional2.orElse(null);
        this.mDesktopUserRepositoriesOptional = optional3;
        this.mRootTaskDisplayAreaOrganizer = rootTaskDisplayAreaOrganizer;
        this.mDisplayController = displayController;
        this.mTaskOrganizer = shellTaskOrganizer;
        this.mMainExecutor = shellExecutor;
        if (PipFlags.isPip2ExperimentEnabled()) {
            return;
        }
        PipTaskOrganizer$$ExternalSyntheticLambda0 pipTaskOrganizer$$ExternalSyntheticLambda0 = new PipTaskOrganizer$$ExternalSyntheticLambda0(i);
        pipTaskOrganizer$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        shellInit.addInitCallback(pipTaskOrganizer$$ExternalSyntheticLambda0, this);
    }

    @Nullable
    private PipAnimationController.PipTransitionAnimator<?> animateResizePip(Rect rect, Rect rect2, Rect rect3, int i, int i2, float f) {
        Rect rectComputeRotatedBounds;
        if (this.mToken == null || this.mLeash == null) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[3]) {
                ProtoLogImpl_938057023.w(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 5014614599801648599L, 0L, String.valueOf(TAG));
            }
            return null;
        }
        if (PipAnimationController.isInPipDirection(i)) {
            rectComputeRotatedBounds = rect3;
            if (!PipBoundsAlgorithm.isSourceRectHintValidForEnterPip(rectComputeRotatedBounds, rect2)) {
                rectComputeRotatedBounds = null;
            }
        } else {
            rectComputeRotatedBounds = rect3;
        }
        int iDeltaRotation = this.mWaitForFixedRotation ? RotationUtils.deltaRotation(this.mCurrentRotation, this.mNextRotation) : 0;
        if (iDeltaRotation != 0) {
            rectComputeRotatedBounds = computeRotatedBounds(iDeltaRotation, i, rect2, rectComputeRotatedBounds);
        }
        Rect rect4 = rectComputeRotatedBounds;
        Rect bounds = i == 6 ? this.mPipBoundsState.getBounds() : rect;
        if (this.mPipBoundsState.getFadeOutPipMenu() && this.mPipAnimationController.getCurrentAnimator() != null && this.mPipAnimationController.getCurrentAnimator().isRunning()) {
            LogUtil.d(TAG, "animateResizePip, currentAanimator is running: " + this.mPipAnimationController.getCurrentAnimator().toString());
            this.mPipAnimationController.getCurrentAnimator().end();
        }
        boolean z = this.mPipAnimationController.getCurrentAnimator() != null && this.mPipAnimationController.getCurrentAnimator().isRunning();
        PipAnimationController.PipTransitionAnimator<?> animator = this.mPipAnimationController.getAnimator(this.mTaskInfo, this.mLeash, bounds, rect, rect2, rect4, i, f, iDeltaRotation, true);
        animator.setTransitionDirection(i).setPipTransactionHandler(this.mPipTransactionHandler).setDuration(i2);
        if (!z) {
            animator.setPipAnimationCallback(this.mPipAnimationCallback);
        }
        if (PipAnimationController.isInPipDirection(i)) {
            ActivityManager.RunningTaskInfo runningTaskInfo = this.mTaskInfo;
            if (rect4 == null) {
                ActivityInfo activityInfo = runningTaskInfo.topActivityInfo;
                if (activityInfo != null) {
                    animator.setAppIconContentOverlay(this.mContext, rect, rect2, activityInfo, this.mPipBoundsState.getLauncherState().getAppIconSizePx());
                } else {
                    if (ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[3]) {
                        ProtoLogImpl_938057023.w(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, 5787572776858302708L, 0L, String.valueOf(TAG));
                    }
                    animator.setColorContentOverlay(this.mContext);
                }
            } else {
                TaskSnapshot taskSnapshot = PipUtils.getTaskSnapshot(runningTaskInfo.launchIntoPipHostTaskId, false);
                if (taskSnapshot != null) {
                    animator.setSnapshotContentOverlay(taskSnapshot, rect4);
                }
            }
            this.mPipOverlay = animator.getContentOverlayLeash();
            if (iDeltaRotation != 0) {
                animator.setDestinationBounds(this.mPipBoundsAlgorithm.getEntryDestinationBounds());
            }
        }
        animator.start();
        return animator;
    }

    private void applyEnterPipSyncTransaction(Rect rect, Runnable runnable, @Nullable SurfaceControl.Transaction transaction) {
        if (!shouldAttachMenuEarly()) {
            this.mPipMenuController.attach(this.mLeash);
        }
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        int i = 0;
        windowContainerTransaction.setActivityWindowingMode(this.mToken, 0);
        windowContainerTransaction.setBounds(this.mToken, rect);
        if (transaction != null) {
            windowContainerTransaction.setBoundsChangeTransaction(this.mToken, transaction);
        }
        this.mSyncTransactionQueue.queue(windowContainerTransaction);
        if (runnable != null) {
            SyncTransactionQueue syncTransactionQueue = this.mSyncTransactionQueue;
            PipTaskOrganizer$$ExternalSyntheticLambda2 pipTaskOrganizer$$ExternalSyntheticLambda2 = new PipTaskOrganizer$$ExternalSyntheticLambda2(i);
            pipTaskOrganizer$$ExternalSyntheticLambda2.f$0 = runnable;
            VarHandle.storeStoreFence();
            syncTransactionQueue.runInSync(pipTaskOrganizer$$ExternalSyntheticLambda2);
        }
    }

    private void clearWaitForFixedRotation() {
        this.mWaitForFixedRotation = false;
    }

    @Nullable
    private Rect computeRotatedBounds(int i, int i2, Rect rect, Rect rect2) {
        Rect rect3;
        if (i2 == 2) {
            this.mPipDisplayLayoutState.rotateTo(this.mNextRotation);
            Rect displayBounds = this.mPipBoundsState.getDisplayBounds();
            rect.set(this.mPipBoundsAlgorithm.getEntryDestinationBounds());
            RotationUtils.rotateBounds(rect, displayBounds, this.mNextRotation, this.mCurrentRotation);
            if (rect2 != null && (rect3 = this.mTaskInfo.displayCutoutInsets) != null && i == 3) {
                rect2.offset(rect3.left, rect3.top);
                return rect2;
            }
        } else if (i2 == 3) {
            Rect rect4 = new Rect(rect);
            RotationUtils.rotateBounds(rect4, this.mPipBoundsState.getDisplayBounds(), i);
            return PipBoundsAlgorithm.getValidSourceHintRect(this.mPictureInPictureParams, rect4);
        }
        return rect2;
    }

    private SurfaceControl.Transaction createFinishResizeSurfaceTransaction(Rect rect) {
        SurfaceControl.Transaction transaction = this.mSurfaceControlTransactionFactory.getTransaction();
        this.mSurfaceTransactionHelper.cropAndPosition(transaction, this.mLeash, rect).resetScale(transaction, this.mLeash, rect).round(transaction, this.mLeash, this.mPipTransitionState.isInPip());
        return transaction;
    }

    private void exitLaunchIntoPipTask(WindowContainerTransaction windowContainerTransaction) {
        windowContainerTransaction.startTask(this.mTaskInfo.launchIntoPipHostTaskId, (Bundle) null);
        this.mTaskOrganizer.applyTransaction(windowContainerTransaction);
        removePip();
    }

    private SurfaceControl findTaskSurface(int i) {
        SurfaceControl surfaceControl;
        ActivityManager.RunningTaskInfo runningTaskInfo = this.mTaskInfo;
        if (runningTaskInfo != null && (surfaceControl = this.mLeash) != null && runningTaskInfo.taskId == i) {
            return surfaceControl;
        }
        Path$$ExternalSyntheticBUOutline0.m(ListPopupWindow$$ExternalSyntheticOutline0.m(i, "There is no surface for taskId="));
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void finishResize(SurfaceControl.Transaction transaction, Rect rect, int i, int i2) {
        PictureInPictureParams pictureInPictureParams;
        LogUtil.d(TAG, "finishResize: destinationBounds=" + rect + ", direction=" + i);
        Rect rect2 = new Rect(this.mPipBoundsState.getBounds());
        this.mPipBoundsState.setBounds(rect);
        if (i == 5) {
            removePipImmediately();
            return;
        }
        int i3 = 1;
        if (PipAnimationController.isInPipDirection(i) && i2 == 1) {
            finishResizeForMenu(rect);
            return;
        }
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        prepareFinishResizeTransaction(rect, i, transaction, windowContainerTransaction);
        if ((i != 7 && i != 6 && i != 8) || (pictureInPictureParams = this.mPictureInPictureParams) == null || pictureInPictureParams.isSeamlessResizeEnabled()) {
            applyFinishBoundsResize(windowContainerTransaction, i, isPipToTopLeft());
            if (i == 4) {
                SyncTransactionQueue syncTransactionQueue = this.mSyncTransactionQueue;
                PipTaskOrganizer$$ExternalSyntheticLambda2 pipTaskOrganizer$$ExternalSyntheticLambda2 = new PipTaskOrganizer$$ExternalSyntheticLambda2(i3);
                pipTaskOrganizer$$ExternalSyntheticLambda2.f$0 = transaction;
                VarHandle.storeStoreFence();
                syncTransactionQueue.runInSync(pipTaskOrganizer$$ExternalSyntheticLambda2);
            }
        } else {
            rect2.offsetTo(0, 0);
            Rect rect3 = new Rect(0, 0, rect.width(), rect.height());
            SurfaceControl surfaceControlTakeScreenshot = ScreenshotUtils.takeScreenshot(this.mSurfaceControlTransactionFactory.getTransaction(), this.mLeash, rect2, 2147483645);
            if (surfaceControlTakeScreenshot != null) {
                this.mSyncTransactionQueue.queue(windowContainerTransaction);
                SyncTransactionQueue syncTransactionQueue2 = this.mSyncTransactionQueue;
                PipTaskOrganizer$$ExternalSyntheticLambda6 pipTaskOrganizer$$ExternalSyntheticLambda6 = new PipTaskOrganizer$$ExternalSyntheticLambda6();
                pipTaskOrganizer$$ExternalSyntheticLambda6.f$0 = this;
                pipTaskOrganizer$$ExternalSyntheticLambda6.f$1 = surfaceControlTakeScreenshot;
                pipTaskOrganizer$$ExternalSyntheticLambda6.f$2 = rect2;
                pipTaskOrganizer$$ExternalSyntheticLambda6.f$3 = rect3;
                VarHandle.storeStoreFence();
                syncTransactionQueue2.runInSync(pipTaskOrganizer$$ExternalSyntheticLambda6);
            } else {
                applyFinishBoundsResize(windowContainerTransaction, i, false);
            }
        }
        finishResizeForMenu(rect);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void finishResizeDelayedIfNeeded(Runnable runnable) {
        if (!shouldSyncPipTransactionWithMenu()) {
            runnable.run();
            return;
        }
        Choreographer choreographer = Choreographer.getInstance();
        PipTaskOrganizer$$ExternalSyntheticLambda10 pipTaskOrganizer$$ExternalSyntheticLambda10 = new PipTaskOrganizer$$ExternalSyntheticLambda10(0);
        pipTaskOrganizer$$ExternalSyntheticLambda10.f$0 = this;
        pipTaskOrganizer$$ExternalSyntheticLambda10.f$1 = runnable;
        VarHandle.storeStoreFence();
        choreographer.postCallback(4, pipTaskOrganizer$$ExternalSyntheticLambda10, null);
    }

    private DesktopRepository getCurrentRepo() {
        return (DesktopRepository) this.mDesktopUserRepositoriesOptional.map(new PipTaskOrganizer$$ExternalSyntheticLambda1()).orElse(null);
    }

    private boolean isDisplayInFreeform() {
        DisplayAreaInfo displayAreaInfo = this.mRootTaskDisplayAreaOrganizer.getDisplayAreaInfo(this.mTaskInfo.displayId);
        return displayAreaInfo != null && displayAreaInfo.configuration.windowConfiguration.getWindowingMode() == 5;
    }

    private boolean isLaunchIntoPipTask() {
        PictureInPictureParams pictureInPictureParams = this.mPictureInPictureParams;
        return pictureInPictureParams != null && pictureInPictureParams.isLaunchIntoPip();
    }

    private boolean isPipExitingToDesktopMode() {
        DesktopRepository currentRepo = getCurrentRepo();
        if (currentRepo != null) {
            return currentRepo.isAnyDeskActive(this.mTaskInfo.displayId) || isDisplayInFreeform();
        }
        return false;
    }

    private boolean isPipToTopLeft() {
        return this.mSplitScreenOptional.isPresent() && this.mSplitScreenOptional.get().getActivateSplitPosition(this.mTaskInfo) == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$applyFinishBoundsResize$9(boolean z, WindowContainerTransaction windowContainerTransaction, SplitScreenController splitScreenController) {
        splitScreenController.enterSplitScreen(this.mTaskInfo.taskId, z, windowContainerTransaction);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$enterPipWithAlphaAnimation$4(Rect rect, long j) {
        this.mPipAnimationController.getAnimator(this.mTaskInfo, this.mLeash, rect, 0.0f, 1.0f).setTransitionDirection(2).setPipAnimationCallback(this.mPipAnimationCallback).setPipTransactionHandler(this.mPipTransactionHandler).setDuration(j).start();
        this.mPipTransitionState.setTransitionState(3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$exitPip$3(int i, boolean z) {
        this.mPipTransitionState.setTransitionState(4);
        exitPip(i, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$fadeOutAndRemoveOverlay$10(SurfaceControl surfaceControl, Runnable runnable, ValueAnimator valueAnimator) {
        if (this.mPipTransitionState.getTransitionState() != 0) {
            if (surfaceControl.isValid()) {
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                SurfaceControl.Transaction transaction = this.mSurfaceControlTransactionFactory.getTransaction();
                transaction.setAlpha(surfaceControl, fFloatValue);
                transaction.apply();
                return;
            }
            return;
        }
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 3979649941011313715L, 0L, String.valueOf(TAG));
        }
        PipAnimationController.quietCancel(valueAnimator);
        if (surfaceControl.isValid() && surfaceControl.toString().contains("ScreenshotUtils screenshot")) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -8047615284502643870L, 0L, String.valueOf(TAG));
            }
            removeContentOverlay(surfaceControl, runnable);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$finishResize$7(SurfaceControl surfaceControl, Rect rect, Rect rect2, SurfaceControl.Transaction transaction) {
        maybePerformFinishResizeCallback();
        this.mSurfaceTransactionHelper.scale(transaction, surfaceControl, rect, rect2);
        fadeOutAndRemoveOverlay(surfaceControl, null, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$finishResizeDelayedIfNeeded$0(Runnable runnable) {
        this.mMainExecutor.execute(runnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$logRemoteActions$6(StringJoiner stringJoiner, RemoteAction remoteAction) {
        stringJoiner.add(remoteAction.getTitle());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$mayRemoveContentOverlay$2(WeakReference weakReference) {
        SurfaceControl surfaceControl = (SurfaceControl) weakReference.get();
        if (surfaceControl != null && surfaceControl.isValid() && surfaceControl == this.mPipOverlay) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[3]) {
                ProtoLogImpl_938057023.w(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -4618800347912193311L, 0L, String.valueOf(surfaceControl));
            }
            removeContentOverlay(surfaceControl, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onInit$1() {
        this.mTaskOrganizer.addListenerForType(this, -4);
    }

    private void logRemoteActions(@NonNull PictureInPictureParams pictureInPictureParams) {
        StringJoiner stringJoiner = new StringJoiner("|", "[", "]");
        if (pictureInPictureParams.hasSetActions()) {
            List<RemoteAction> actions = pictureInPictureParams.getActions();
            PipTaskOrganizer$$ExternalSyntheticLambda5 pipTaskOrganizer$$ExternalSyntheticLambda5 = new PipTaskOrganizer$$ExternalSyntheticLambda5(0);
            pipTaskOrganizer$$ExternalSyntheticLambda5.f$0 = stringJoiner;
            VarHandle.storeStoreFence();
            actions.forEach(pipTaskOrganizer$$ExternalSyntheticLambda5);
        }
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -348090866542953596L, 0L, String.valueOf(TAG), String.valueOf(stringJoiner.toString()));
        }
    }

    private void mayRemoveContentOverlay(SurfaceControl surfaceControl) {
        WeakReference weakReference = new WeakReference(surfaceControl);
        ShellExecutor shellExecutor = this.mMainExecutor;
        PipTaskOrganizer$$ExternalSyntheticLambda10 pipTaskOrganizer$$ExternalSyntheticLambda10 = new PipTaskOrganizer$$ExternalSyntheticLambda10(1);
        pipTaskOrganizer$$ExternalSyntheticLambda10.f$0 = this;
        pipTaskOrganizer$$ExternalSyntheticLambda10.f$1 = weakReference;
        VarHandle.storeStoreFence();
        shellExecutor.executeDelayed(pipTaskOrganizer$$ExternalSyntheticLambda10, (this.mEnterAnimationDuration + 500 + EXTRA_CONTENT_OVERLAY_FADE_OUT_DELAY_MS) * 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void maybePerformFinishResizeCallback() {
        Runnable runnable = this.mPipFinishResizeWCTRunnable;
        if (runnable != null) {
            runnable.run();
            this.mPipFinishResizeWCTRunnable = null;
        }
    }

    private void offsetPip(Rect rect, int i, int i2, int i3) {
        if (this.mTaskInfo != null) {
            Rect rect2 = new Rect(rect);
            rect2.offset(i, i2);
            animateResizePip(rect, rect2, null, 1, i3, 0.0f);
        } else if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[3]) {
            ProtoLogImpl_938057023.w(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -6507529459632686448L, 0L, String.valueOf(TAG));
        }
    }

    private void prepareFinishResizeTransaction(Rect rect, int i, SurfaceControl.Transaction transaction, WindowContainerTransaction windowContainerTransaction) {
        SurfaceControl surfaceControl = this.mLeash;
        if (surfaceControl == null || !surfaceControl.isValid()) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[3]) {
                ProtoLogImpl_938057023.w(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 5269185598020532283L, 0L, String.valueOf(TAG), String.valueOf(this.mLeash));
                return;
            }
            return;
        }
        if (PipAnimationController.isInPipDirection(i)) {
            windowContainerTransaction.setActivityWindowingMode(this.mToken, 0);
        } else if (PipAnimationController.isOutPipDirection(i)) {
            applyWindowingModeChangeOnExit(windowContainerTransaction, i);
            rect = null;
        }
        this.mSurfaceTransactionHelper.round(transaction, this.mLeash, isInPip());
        LogUtil.d(TAG, "transfer to WMCore to set bounds: " + rect);
        windowContainerTransaction.setBounds(this.mToken, rect);
        if (rect != null) {
            this.mTaskBounds.set(rect);
        }
        if (i != 4) {
            windowContainerTransaction.setBoundsChangeTransaction(this.mToken, transaction);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeContentOverlay(SurfaceControl surfaceControl, Runnable runnable) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[3]) {
            ProtoLogImpl_938057023.w(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -120396860233338433L, 0L, String.valueOf(this.mTaskInfo), String.valueOf(this.mPipTransitionState), String.valueOf(surfaceControl));
        }
        SurfaceControl surfaceControl2 = this.mPipOverlay;
        if (surfaceControl2 != null) {
            if (surfaceControl2 != surfaceControl && ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[3]) {
                ProtoLogImpl_938057023.w(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 8642786175402916205L, 0L, String.valueOf(TAG), String.valueOf(surfaceControl), String.valueOf(this.mPipOverlay));
            }
            clearContentOverlay();
        }
        if (surfaceControl == null || !surfaceControl.isValid()) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[3]) {
                ProtoLogImpl_938057023.w(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -7547412454914050634L, 0L, String.valueOf(TAG), String.valueOf(surfaceControl));
                return;
            }
            return;
        }
        SurfaceControl.Transaction transaction = this.mSurfaceControlTransactionFactory.getTransaction();
        transaction.remove(surfaceControl);
        transaction.apply();
        if (runnable != null) {
            runnable.run();
        }
    }

    private void removePipImmediately() {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -2824616701459812156L, 0L, String.valueOf(this.mTaskInfo.topActivity), String.valueOf(this.mPipTransitionState));
        }
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        windowContainerTransaction.setBounds(this.mToken, (Rect) null);
        windowContainerTransaction.setWindowingMode(this.mToken, getOutPipWindowingMode());
        windowContainerTransaction.reorder(this.mToken, false);
        this.mPipTransitionController.startExitTransition(1003, windowContainerTransaction, null);
    }

    private void resetShadowRadius() {
        if (this.mPipTransitionState.getTransitionState() == 0) {
            return;
        }
        SurfaceControl.Transaction transaction = this.mSurfaceControlTransactionFactory.getTransaction();
        this.mSurfaceTransactionHelper.shadow(transaction, this.mLeash, false);
        transaction.apply();
    }

    @Nullable
    private PipAnimationController.PipTransitionAnimator<?> scheduleAnimateResizePip(Rect rect, Rect rect2, float f, Rect rect3, int i, int i2, Consumer<Rect> consumer) {
        LogUtil.d(TAG, "scheduleAnimateResizePip, currentBounds: " + rect + ", destinationBounds: " + rect2 + ", sourceHintRect: " + rect3 + ", caller: " + Debug.getCallers(5));
        if (!this.mPipTransitionState.isInPip()) {
            return null;
        }
        PipAnimationController.PipTransitionAnimator<?> pipTransitionAnimatorAnimateResizePip = animateResizePip(rect, rect2, rect3, i, i2, f);
        if (consumer != null) {
            consumer.accept(rect2);
        }
        return pipTransitionAnimatorAnimateResizePip;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendOnPipTransitionCancelled(int i) {
        this.mPipTransitionController.sendOnPipTransitionCancelled(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendOnPipTransitionStarted(int i) {
        if (i == 2) {
            this.mPipTransitionState.setTransitionState(3);
        }
        this.mPipTransitionController.sendOnPipTransitionStarted(i);
    }

    private void setBoundsStateForEntry(ComponentName componentName, PictureInPictureParams pictureInPictureParams, ActivityInfo activityInfo) {
        this.mPipBoundsState.setBoundsStateForEntry(componentName, activityInfo, pictureInPictureParams, this.mPipBoundsAlgorithm);
    }

    private boolean syncWithSplitScreenBounds(Rect rect, boolean z) {
        if (this.mSplitScreenOptional.isEmpty()) {
            return false;
        }
        SplitScreenController splitScreenController = this.mSplitScreenOptional.get();
        int i = this.mTaskInfo.lastParentTaskIdBeforePip;
        int splitPosition = i > 0 ? splitScreenController.getSplitPosition(i) : -1;
        if (splitPosition == -1 && !z) {
            return false;
        }
        Rect rect2 = new Rect();
        Rect rect3 = new Rect();
        splitScreenController.getStageBounds(rect2, rect3);
        if (z) {
            if (!isPipToTopLeft()) {
                rect2 = rect3;
            }
            rect.set(rect2);
            return true;
        }
        if (splitPosition != 0) {
            rect2 = rect3;
        }
        rect.set(rect2);
        return false;
    }

    public void abortSwipePipToHome(int i, ComponentName componentName) {
        if (this.mPipTransitionState.getInSwipePipToHomeTransition()) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -308783681684358284L, 0L, String.valueOf(componentName));
            }
            sendOnPipTransitionCancelled(2);
            this.mPipTransitionState.setInSwipePipToHomeTransition(false);
            this.mPictureInPictureParams = null;
            this.mPipTransitionState.setTransitionState(0);
        }
    }

    public void applyFinishBoundsResize(@NonNull WindowContainerTransaction windowContainerTransaction, int i, boolean z) {
        if (i != 4) {
            this.mTaskOrganizer.applyTransaction(windowContainerTransaction);
            return;
        }
        Optional<SplitScreenController> optional = this.mSplitScreenOptional;
        PipTaskOrganizer$$ExternalSyntheticLambda11 pipTaskOrganizer$$ExternalSyntheticLambda11 = new PipTaskOrganizer$$ExternalSyntheticLambda11();
        pipTaskOrganizer$$ExternalSyntheticLambda11.f$0 = this;
        pipTaskOrganizer$$ExternalSyntheticLambda11.f$1 = z;
        pipTaskOrganizer$$ExternalSyntheticLambda11.f$2 = windowContainerTransaction;
        VarHandle.storeStoreFence();
        optional.ifPresent(pipTaskOrganizer$$ExternalSyntheticLambda11);
    }

    public void applyNewPictureInPictureParams(@NonNull PictureInPictureParams pictureInPictureParams) {
        if (PipUtils.aspectRatioChanged(pictureInPictureParams.getAspectRatioFloat(), this.mPictureInPictureParams.getAspectRatioFloat())) {
            if (this.mPipBoundsAlgorithm.isValidPictureInPictureAspectRatio(pictureInPictureParams.getAspectRatioFloat())) {
                this.mPipParamsChangedForwarder.notifyAspectRatioChanged(pictureInPictureParams.getAspectRatioFloat());
            } else if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -1532372524740561787L, 44L, String.valueOf(TAG), Boolean.valueOf(pictureInPictureParams.hasSetAspectRatio()), Double.valueOf(pictureInPictureParams.getAspectRatioFloat()));
            }
        }
        if (PipUtils.remoteActionsChanged(pictureInPictureParams.getActions(), this.mPictureInPictureParams.getActions()) || !PipUtils.remoteActionsMatch(pictureInPictureParams.getCloseAction(), this.mPictureInPictureParams.getCloseAction())) {
            this.mPipParamsChangedForwarder.notifyActionsChanged(pictureInPictureParams.getActions(), pictureInPictureParams.getCloseAction());
        }
    }

    public void applyWindowingModeChangeOnExit(WindowContainerTransaction windowContainerTransaction, int i) {
        windowContainerTransaction.setWindowingMode(this.mToken, getOutPipWindowingMode());
        windowContainerTransaction.setActivityWindowingMode(this.mToken, 0);
    }

    @Override // com.android.wm.shell.ShellTaskOrganizer.TaskListener
    public void attachChildSurfaceToTask(int i, SurfaceControl.Builder builder) {
        builder.setParent(findTaskSurface(i));
    }

    public void cancelAnimationOnTaskVanished() {
        cancelCurrentAnimator();
    }

    public void cancelCurrentAnimator() {
        PipAnimationController.PipTransitionAnimator currentAnimator = this.mPipAnimationController.getCurrentAnimator();
        SurfaceControl surfaceControl = this.mPipOverlay;
        if (surfaceControl != null) {
            removeContentOverlay(surfaceControl, null);
        }
        if (currentAnimator != null) {
            currentAnimator.cancel();
            this.mPipAnimationController.resetAnimatorState();
        }
    }

    public void clearContentOverlay() {
        this.mPipOverlay = null;
        this.mAppBounds.setEmpty();
    }

    @Override // com.android.wm.shell.ShellTaskOrganizer.TaskListener
    public void dump(PrintWriter printWriter, String str) {
        String strM = Bundler$$ExternalSyntheticOutline0.m(str, "  ");
        StringBuilder sbM = ChangeList$$ExternalSyntheticOutline0.m(str);
        sbM.append(TAG);
        printWriter.println(sbM.toString());
        printWriter.println(strM + "mTaskInfo=" + this.mTaskInfo);
        StringBuilder sb = new StringBuilder();
        sb.append(strM);
        sb.append("mToken=");
        sb.append(this.mToken);
        sb.append(" binder=");
        WindowContainerToken windowContainerToken = this.mToken;
        sb.append(windowContainerToken != null ? windowContainerToken.asBinder() : null);
        printWriter.println(sb.toString());
        printWriter.println(strM + "mLeash=" + this.mLeash);
        printWriter.println(strM + "mPipOverlay=" + this.mPipOverlay);
        printWriter.println(strM + "mState=" + this.mPipTransitionState.getTransitionState());
        printWriter.println(strM + "mPictureInPictureParams=" + this.mPictureInPictureParams);
        this.mPipTransitionController.dump(printWriter, strM);
        PipPerfHintController pipPerfHintController = this.mPipPerfHintController;
        if (pipPerfHintController != null) {
            pipPerfHintController.dump(printWriter, strM);
        }
    }

    @VisibleForTesting
    public void enterPipWithAlphaAnimation(Rect rect, long j) {
        LogUtil.d(TAG, "enterPipWithAlphaAnimation, destinationBounds = " + rect + ", durationMs = " + j);
        SurfaceControl.Transaction transaction = this.mSurfaceControlTransactionFactory.getTransaction();
        transaction.setAlpha(this.mLeash, 0.0f);
        transaction.apply();
        SurfaceControl.Transaction transaction2 = this.mSurfaceControlTransactionFactory.getTransaction();
        this.mSurfaceTransactionHelper.cropAndPosition(transaction2, this.mLeash, rect).round(transaction2, this.mLeash, true);
        this.mPipTransitionState.setTransitionState(2);
        PipTaskOrganizer$$ExternalSyntheticLambda8 pipTaskOrganizer$$ExternalSyntheticLambda8 = new PipTaskOrganizer$$ExternalSyntheticLambda8();
        pipTaskOrganizer$$ExternalSyntheticLambda8.f$0 = this;
        pipTaskOrganizer$$ExternalSyntheticLambda8.f$1 = rect;
        pipTaskOrganizer$$ExternalSyntheticLambda8.f$2 = j;
        VarHandle.storeStoreFence();
        applyEnterPipSyncTransaction(rect, pipTaskOrganizer$$ExternalSyntheticLambda8, transaction2);
    }

    public void exitPip(int i, boolean z) {
        if (!this.mPipTransitionState.isInPip() || this.mPipTransitionState.getTransitionState() == 5 || this.mPipTransitionState.getInSwipePipToHomeTransition() || this.mToken == null) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[5]) {
                ProtoLogImpl_938057023.wtf(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -5264225491116346090L, 4L, String.valueOf(TAG), Long.valueOf(this.mPipTransitionState.getTransitionState()), String.valueOf(this.mToken), String.valueOf(this.mLeash));
                return;
            }
            return;
        }
        if (this.mPipTransitionState.isEnteringPip() && !this.mPipTransitionState.getInSwipePipToHomeTransition()) {
            PipTransitionController pipTransitionController = this.mPipTransitionController;
            PipTaskOrganizer$$ExternalSyntheticLambda9 pipTaskOrganizer$$ExternalSyntheticLambda9 = new PipTaskOrganizer$$ExternalSyntheticLambda9();
            pipTaskOrganizer$$ExternalSyntheticLambda9.f$0 = this;
            pipTaskOrganizer$$ExternalSyntheticLambda9.f$1 = i;
            pipTaskOrganizer$$ExternalSyntheticLambda9.f$2 = z;
            VarHandle.storeStoreFence();
            pipTransitionController.end(pipTaskOrganizer$$ExternalSyntheticLambda9);
            return;
        }
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 782274582501407908L, 0L, String.valueOf(this.mTaskInfo.topActivity), String.valueOf(this.mPipTransitionState));
        }
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        if (isLaunchIntoPipTask()) {
            exitLaunchIntoPipTask(windowContainerTransaction);
            return;
        }
        if (this.mLeash == null) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 2329284483158324524L, 0L, null);
                return;
            }
            return;
        }
        Rect rect = new Rect(getExitDestinationBounds());
        syncWithSplitScreenBounds(rect, z);
        if (Transitions.SHELL_TRANSITIONS_ROTATION) {
            windowContainerTransaction.setWindowingMode(this.mToken, getOutPipWindowingMode());
            windowContainerTransaction.setBounds(this.mToken, (Rect) null);
        } else {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 7638765887972195355L, 0L, String.valueOf(this.mTaskInfo.topActivity), String.valueOf(rect));
            }
            SurfaceControl.Transaction transaction = this.mSurfaceControlTransactionFactory.getTransaction();
            this.mSurfaceTransactionHelper.scale(transaction, this.mLeash, rect, this.mPipBoundsState.getBounds());
            SurfaceControl surfaceControl = this.mLeash;
            if (surfaceControl != null && surfaceControl.isValid()) {
                transaction.setWindowCrop(this.mLeash, rect.width(), rect.height());
            }
            windowContainerTransaction.setActivityWindowingMode(this.mToken, 1);
            windowContainerTransaction.setBounds(this.mToken, rect);
            windowContainerTransaction.setBoundsChangeTransaction(this.mToken, transaction);
        }
        this.mPipTransitionState.setTransitionState(5);
        if (z && this.mSplitScreenOptional.isPresent()) {
            windowContainerTransaction.setWindowingMode(this.mToken, 0);
            this.mSplitScreenOptional.get().onPipExpandToSplit(windowContainerTransaction, this.mTaskInfo);
            this.mPipTransitionController.startExitTransition(1002, windowContainerTransaction, rect);
        } else {
            if (this.mSplitScreenOptional.isPresent()) {
                SplitScreenController splitScreenController = this.mSplitScreenOptional.get();
                if (splitScreenController.isTaskInSplitScreen(this.mTaskInfo.lastParentTaskIdBeforePip)) {
                    splitScreenController.prepareExitSplitScreen(windowContainerTransaction, splitScreenController.getStageOfTask(this.mTaskInfo.lastParentTaskIdBeforePip), 2);
                }
            }
            this.mPipTransitionController.startExitTransition(1001, windowContainerTransaction, rect);
        }
    }

    public void fadeOutAndRemoveOverlay(final SurfaceControl surfaceControl, final Runnable runnable, boolean z) {
        int i;
        if (surfaceControl == null || !surfaceControl.isValid()) {
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.setDuration(this.mCrossFadeAnimationDuration);
        PipTaskOrganizer$$ExternalSyntheticLambda3 pipTaskOrganizer$$ExternalSyntheticLambda3 = new PipTaskOrganizer$$ExternalSyntheticLambda3();
        pipTaskOrganizer$$ExternalSyntheticLambda3.f$0 = this;
        pipTaskOrganizer$$ExternalSyntheticLambda3.f$1 = surfaceControl;
        pipTaskOrganizer$$ExternalSyntheticLambda3.f$2 = runnable;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(pipTaskOrganizer$$ExternalSyntheticLambda3);
        valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.android.wm.shell.pip.PipTaskOrganizer.4
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                PipTaskOrganizer.this.removeContentOverlay(surfaceControl, runnable);
            }
        });
        if (ZoomParameterHelper.getInstance().getScreenType() != 3 || OplusShellStartingWindowUtils.LIGHT_OS_ANIM_LEVEL) {
            i = 500;
        } else {
            LogUtil.d(TAG, "fadeOutAndRemoveOverlay, current device is large overLayDelays: 400");
            i = 400;
        }
        if (!z) {
            i = EXTRA_CONTENT_OVERLAY_FADE_OUT_DELAY_MS;
        }
        valueAnimatorOfFloat.setStartDelay(i);
        valueAnimatorOfFloat.start();
    }

    public void finishResizeForMenu(Rect rect) {
        if (isInPip()) {
            this.mPipMenuController.movePipMenu(null, null, rect, -1.0f);
            this.mPipMenuController.updateMenuBounds(rect);
        }
    }

    public Rect getCurrentOrAnimatingBounds() {
        PipAnimationController.PipTransitionAnimator currentAnimator = this.mPipAnimationController.getCurrentAnimator();
        return (currentAnimator == null || !currentAnimator.isRunning()) ? this.mPipBoundsState.getBounds() : new Rect(currentAnimator.getDestinationBounds());
    }

    public Rect getExitDestinationBounds() {
        if (!isPipExitingToDesktopMode()) {
            return this.mPipBoundsState.getDisplayBounds();
        }
        Rect rectRemoveBoundsBeforeMinimize = getCurrentRepo().removeBoundsBeforeMinimize(this.mTaskInfo.taskId);
        return rectRemoveBoundsBeforeMinimize != null ? rectRemoveBoundsBeforeMinimize : DesktopModeUtils.calculateInitialBounds(this.mDisplayController.getDisplayLayout(this.mTaskInfo.displayId), this.mTaskInfo, DesktopModeUtils.DESKTOP_MODE_INITIAL_BOUNDS_SCALE);
    }

    public int getOutPipWindowingMode() {
        return (!isPipExitingToDesktopMode() || isDisplayInFreeform()) ? 0 : 5;
    }

    public PipAnimationController.PipTransactionHandler getPipTransactionHandler() {
        return this.mPipTransactionHandler;
    }

    public SurfaceControl getSurfaceControl() {
        return this.mLeash;
    }

    public ActivityManager.RunningTaskInfo getTaskInfo() {
        return this.mTaskInfo;
    }

    public PipTransitionController getTransitionController() {
        return this.mPipTransitionController;
    }

    public boolean isEntryScheduled() {
        return this.mPipTransitionState.getTransitionState() == 2;
    }

    public boolean isInPip() {
        return this.mPipTransitionState.isInPip();
    }

    public boolean isLaunchToSplit(TaskInfo taskInfo) {
        return this.mSplitScreenOptional.isPresent() && this.mSplitScreenOptional.get().isLaunchToSplit(taskInfo);
    }

    public boolean isWaittingForFixedRotation() {
        return this.mWaitForFixedRotation;
    }

    public void onDensityOrFontScaleChanged(Context context) {
        this.mSurfaceTransactionHelper.onDensityOrFontScaleChanged(context);
    }

    @Override // com.android.wm.shell.common.DisplayController.OnDisplaysChangedListener
    public void onDisplayConfigurationChanged(int i, Configuration configuration) {
        this.mCurrentRotation = configuration.windowConfiguration.getRotation();
    }

    public void onDisplayRotationSkipped() {
        if (isEntryScheduled()) {
            enterPipWithAlphaAnimation(this.mPipBoundsAlgorithm.getEntryDestinationBounds(), this.mEnterAnimationDuration);
        }
    }

    public void onExitPipFinished(TaskInfo taskInfo) {
        IntConsumer intConsumer;
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 7149452265929981864L, 0L, String.valueOf(taskInfo.topActivity), String.valueOf(this.mPipTransitionState), String.valueOf(this.mLeash));
        }
        if (this.mLeash == null) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[3]) {
                ProtoLogImpl_938057023.w(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 3082465182618566532L, 0L, null);
                return;
            }
            return;
        }
        clearWaitForFixedRotation();
        SurfaceControl surfaceControl = this.mPipOverlay;
        if (surfaceControl != null) {
            removeContentOverlay(surfaceControl, null);
            this.mPipOverlay = null;
        }
        resetShadowRadius();
        this.mPipTransitionState.setInSwipePipToHomeTransition(false);
        this.mPictureInPictureParams = null;
        this.mPipTransitionState.setTransitionState(0);
        this.mPipBoundsState.setBounds(new Rect());
        this.mPipUiEventLoggerLogger.setTaskInfo(null);
        this.mPipMenuController.detach();
        this.mTaskBounds.setEmpty();
        this.mLeash = null;
        if (taskInfo.displayId == 0 || (intConsumer = this.mOnDisplayIdChangeCallback) == null) {
            return;
        }
        intConsumer.accept(0);
    }

    @Override // com.android.wm.shell.common.DisplayController.OnDisplaysChangedListener
    public void onFixedRotationFinished(int i) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 8640602037472934694L, 0L, String.valueOf(this.mTaskInfo), String.valueOf(this.mPipTransitionState));
        }
        if (this.mWaitForFixedRotation) {
            this.mPipTransitionController.onFixedRotationFinished();
            clearWaitForFixedRotation();
        }
    }

    @Override // com.android.wm.shell.common.DisplayController.OnDisplaysChangedListener
    public void onFixedRotationStarted(int i, int i2) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -356536982456617445L, 0L, String.valueOf(this.mTaskInfo), String.valueOf(this.mPipTransitionState));
        }
        this.mNextRotation = i2;
        this.mWaitForFixedRotation = true;
        this.mPipTransitionController.onFixedRotationStarted();
    }

    @VisibleForTesting
    public void onInit() {
        ShellExecutor shellExecutor = this.mMainExecutor;
        PipTaskOrganizer$$ExternalSyntheticLambda0 pipTaskOrganizer$$ExternalSyntheticLambda0 = new PipTaskOrganizer$$ExternalSyntheticLambda0(1);
        pipTaskOrganizer$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        shellExecutor.execute(pipTaskOrganizer$$ExternalSyntheticLambda0);
        this.mPipTransitionController.setPipOrganizer(this);
        this.mDisplayController.addDisplayWindowListener(this);
        this.mPipTransitionController.registerPipTransitionCallback(this.mPipTransitionCallback, this.mMainExecutor);
    }

    public void onMovementBoundsChanged(Rect rect, boolean z, boolean z2, boolean z3, WindowContainerTransaction windowContainerTransaction) {
        int transitionDirection = 0;
        boolean z4 = this.mWaitForFixedRotation && this.mPipTransitionState.getTransitionState() != 4;
        if ((this.mPipTransitionState.getInSwipePipToHomeTransition() || z4) && z) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 1955999652116970868L, 124L, String.valueOf(TAG), Boolean.valueOf(this.mPipTransitionState.getInSwipePipToHomeTransition()), Boolean.valueOf(this.mWaitForFixedRotation), Long.valueOf(this.mPipTransitionState.getTransitionState()));
                return;
            }
            return;
        }
        PipAnimationController.PipTransitionAnimator currentAnimator = this.mPipAnimationController.getCurrentAnimator();
        if (currentAnimator != null && currentAnimator.isRunning() && currentAnimator.getTransitionDirection() == 2) {
            Rect destinationBounds = currentAnimator.getDestinationBounds();
            rect.set(destinationBounds);
            if (z2 || z3 || !this.mPipBoundsState.getDisplayBounds().contains(destinationBounds)) {
                Rect entryDestinationBounds = this.mPipBoundsAlgorithm.getEntryDestinationBounds();
                if (entryDestinationBounds.equals(destinationBounds)) {
                    return;
                }
                updateAnimatorBounds(entryDestinationBounds);
                rect.set(entryDestinationBounds);
                return;
            }
            return;
        }
        boolean z5 = this.mPipTransitionState.isInPip() && z;
        if (z5) {
            this.mPipBoundsState.setBounds(rect);
            return;
        }
        if (z5) {
            this.mPipBoundsState.setBounds(rect);
            if (currentAnimator != null) {
                transitionDirection = currentAnimator.getTransitionDirection();
                PipAnimationController.quietCancel(currentAnimator);
                sendOnPipTransitionCancelled(transitionDirection);
                sendOnPipTransitionFinished(transitionDirection);
            }
            prepareFinishResizeTransaction(rect, transitionDirection, createFinishResizeSurfaceTransaction(rect), windowContainerTransaction);
            return;
        }
        if (currentAnimator == null || !currentAnimator.isRunning()) {
            if (this.mPipBoundsState.getBounds().isEmpty()) {
                return;
            }
            rect.set(this.mPipBoundsState.getBounds());
        } else {
            if (currentAnimator.getDestinationBounds().isEmpty()) {
                return;
            }
            rect.set(currentAnimator.getDestinationBounds());
        }
    }

    @Override // com.android.wm.shell.ShellTaskOrganizer.TaskAppearedListener
    public void onTaskAppeared(ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl) {
        IntConsumer intConsumer;
        Objects.requireNonNull(runningTaskInfo, "Requires RunningTaskInfo");
        this.mTaskInfo = runningTaskInfo;
        this.mToken = runningTaskInfo.token;
        this.mPipTransitionState.setTransitionState(1);
        this.mLeash = surfaceControl;
        this.mPictureInPictureParams = this.mTaskInfo.pictureInPictureParams;
        this.mTaskBounds.setEmpty();
        if (this.mPipTransitionController.mLeashEmpty) {
            SurfaceControl surfaceControl2 = this.mLeash;
            if (surfaceControl2 != null && surfaceControl2.isValid()) {
                SurfaceControl.Transaction transaction = this.mSurfaceControlTransactionFactory.getTransaction();
                Rect entryDestinationBounds = this.mPipBoundsAlgorithm.getEntryDestinationBounds();
                this.mSurfaceTransactionHelper.cropAndPosition(transaction, this.mLeash, entryDestinationBounds).resetScale(transaction, this.mLeash, entryDestinationBounds).round(transaction, this.mLeash, true);
                LogUtil.d(TAG, "onTaskAppeared, pip transition executes early,leash is null. destinationBounds: " + entryDestinationBounds);
                finishResizeForMenu(entryDestinationBounds);
                transaction.apply();
            }
            this.mPipTransitionController.mLeashEmpty = false;
        }
        ActivityManager.RunningTaskInfo runningTaskInfo2 = this.mTaskInfo;
        setBoundsStateForEntry(runningTaskInfo2.topActivity, this.mPictureInPictureParams, runningTaskInfo2.topActivityInfo);
        PictureInPictureParams pictureInPictureParams = this.mPictureInPictureParams;
        if (pictureInPictureParams != null) {
            this.mPipParamsChangedForwarder.notifyActionsChanged(pictureInPictureParams.getActions(), this.mPictureInPictureParams.getCloseAction());
            this.mPipParamsChangedForwarder.notifyTitleChanged(this.mPictureInPictureParams.getTitle());
            this.mPipParamsChangedForwarder.notifySubtitleChanged(this.mPictureInPictureParams.getSubtitle());
            logRemoteActions(this.mPictureInPictureParams);
        }
        this.mPipUiEventLoggerLogger.setTaskInfo(this.mTaskInfo);
        if (runningTaskInfo.displayId != this.mPipDisplayLayoutState.getDisplayId() && (intConsumer = this.mOnDisplayIdChangeCallback) != null) {
            intConsumer.accept(runningTaskInfo.displayId);
        }
        this.mPipUiEventLoggerLogger.log(isLaunchIntoPipTask() ? PipUiEventLogger.PipUiEventEnum.PICTURE_IN_PICTURE_ENTER_CONTENT_PIP : this.mPipTransitionState.getInSwipePipToHomeTransition() ? PipUiEventLogger.PipUiEventEnum.PICTURE_IN_PICTURE_AUTO_ENTER : PipUiEventLogger.PipUiEventEnum.PICTURE_IN_PICTURE_ENTER);
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 7535366871814190130L, 16L, String.valueOf(this.mTaskInfo.topActivity), String.valueOf(this.mPipTransitionState), Long.valueOf(this.mTaskInfo.taskId));
        }
        if (this.mPipTransitionState.getInSwipePipToHomeTransition()) {
            if (this.mWaitForFixedRotation && ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -4076966838573842892L, 0L, String.valueOf(TAG));
                return;
            }
            return;
        }
        int iTakeOneShotEnterAnimationType = shouldAlwaysFadeIn() ? 1 : this.mPipAnimationController.takeOneShotEnterAnimationType();
        LogUtil.d(TAG, "onTaskAppeared, mTaskInfo: " + this.mTaskInfo.toString() + ", animationType = " + iTakeOneShotEnterAnimationType + ",mTaskInfo.topActivity: " + this.mTaskInfo.topActivity);
        this.mPipTransitionController.setEnterAnimationType(iTakeOneShotEnterAnimationType);
    }

    @Override // com.android.wm.shell.ShellTaskOrganizer.TaskInfoChangedListener
    public void onTaskInfoChanged(ActivityManager.RunningTaskInfo runningTaskInfo) {
        Objects.requireNonNull(this.mToken, "onTaskInfoChanged requires valid existing mToken");
        String str = TAG;
        LogUtil.d(str, "onTaskInfoChanged, getTransitionState = " + this.mPipTransitionState.getTransitionState());
        if ((this.mPipTransitionState.getTransitionState() != 4 || this.mPipTransitionController.isInUnhandledTransition()) && this.mPipTransitionState.getTransitionState() != 5) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 2914282123698584728L, 4L, String.valueOf(str), Long.valueOf(this.mPipTransitionState.getTransitionState()));
            }
            this.mDeferredTaskInfo = runningTaskInfo;
            return;
        }
        this.mPipBoundsState.setLastPipComponentName(runningTaskInfo.topActivity);
        this.mPipBoundsState.setOverrideMinSize(this.mPipBoundsAlgorithm.getMinimalSize(runningTaskInfo.topActivityInfo));
        PictureInPictureParams pictureInPictureParams = runningTaskInfo.pictureInPictureParams;
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 746359617845803761L, 0L, String.valueOf(this.mTaskInfo.topActivity), String.valueOf(this.mPipTransitionState), String.valueOf(this.mPictureInPictureParams), String.valueOf(pictureInPictureParams));
        }
        if (pictureInPictureParams == null || this.mPictureInPictureParams == null) {
            return;
        }
        applyNewPictureInPictureParams(pictureInPictureParams);
        this.mPictureInPictureParams = pictureInPictureParams;
        logRemoteActions(pictureInPictureParams);
    }

    @Override // com.android.wm.shell.ShellTaskOrganizer.TaskVanishedListener
    public void onTaskVanished(ActivityManager.RunningTaskInfo runningTaskInfo) {
        String str = TAG;
        LogUtil.d(str, "onTaskVanished, getTransitionState = " + this.mPipTransitionState.getTransitionState());
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -1012745480904164740L, 0L, String.valueOf(this.mTaskInfo.topActivity), String.valueOf(this.mPipTransitionState));
        }
        if (this.mPipTransitionState.getTransitionState() == 0 || this.mPipTransitionState.getTransitionState() == 5) {
            return;
        }
        WindowContainerToken windowContainerToken = runningTaskInfo.token;
        Objects.requireNonNull(windowContainerToken, "Requires valid WindowContainerToken");
        if (windowContainerToken.asBinder() != this.mToken.asBinder()) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[5]) {
                ProtoLogImpl_938057023.wtf(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -6968527793433002429L, 0L, String.valueOf(str), String.valueOf(windowContainerToken));
                return;
            }
            return;
        }
        cancelAnimationOnTaskVanished();
        onExitPipFinished(runningTaskInfo);
        PipBoundsAlgorithm.resetMobileScreenSharePip();
        this.mPipBoundsAlgorithm.resetMobileScreenShareRect();
        this.mPipTransitionController.forceFinishTransition();
    }

    public void onThemeChanged(Context context) {
        if (isInPip()) {
            this.mSurfaceTransactionHelper.onThemeChanged(context);
            SurfaceControl.Transaction transaction = this.mSurfaceControlTransactionFactory.getTransaction();
            this.mSurfaceTransactionHelper.shadow(transaction, this.mLeash, true);
            transaction.apply();
        }
    }

    public void registerOnDisplayIdChangeCallback(IntConsumer intConsumer) {
        this.mOnDisplayIdChangeCallback = intConsumer;
    }

    public void removePip() {
        SurfaceControl surfaceControl;
        if (!this.mPipTransitionState.isInPip() || this.mToken == null || (surfaceControl = this.mLeash) == null) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[5]) {
                ProtoLogImpl_938057023.wtf(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -6380143430162039061L, 4L, String.valueOf(TAG), Long.valueOf(this.mPipTransitionState.getTransitionState()), String.valueOf(this.mToken), String.valueOf(this.mLeash));
                return;
            }
            return;
        }
        PipAnimationController.PipTransitionAnimator pipAnimationCallback = this.mPipAnimationController.getAnimator(this.mTaskInfo, surfaceControl, this.mPipBoundsState.getBounds(), 1.0f, 0.0f).setTransitionDirection(5).setPipTransactionHandler(this.mPipTransactionHandler).setPipAnimationCallback(this.mPipAnimationCallback);
        pipAnimationCallback.setDuration(this.mExitAnimationDuration);
        pipAnimationCallback.setInterpolator(Interpolators.ALPHA_OUT);
        pipAnimationCallback.start();
        this.mPipTransitionState.setTransitionState(5);
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 7643269468650160002L, 0L, String.valueOf(this.mTaskInfo.topActivity), String.valueOf(this.mPipTransitionState));
        }
    }

    @Override // com.android.wm.shell.ShellTaskOrganizer.TaskListener
    public void reparentChildSurfaceToTask(int i, SurfaceControl surfaceControl, SurfaceControl.Transaction transaction) {
        transaction.reparent(surfaceControl, findTaskSurface(i));
    }

    public void scheduleFinishResizePip(Rect rect, int i, Consumer<Rect> consumer) {
        if (this.mPipTransitionState.shouldBlockResizeRequest()) {
            return;
        }
        SurfaceControl surfaceControl = this.mLeash;
        if (surfaceControl != null && surfaceControl.isValid()) {
            finishResize(createFinishResizeSurfaceTransaction(rect), rect, i, -1);
            if (consumer != null) {
                consumer.accept(rect);
                return;
            }
            return;
        }
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 259530626753245214L, 4L, String.valueOf(TAG), Long.valueOf(this.mPipTransitionState.getTransitionState()));
        }
    }

    public void scheduleOffsetPip(Rect rect, int i, int i2, Consumer<Rect> consumer) {
        if (this.mPipTransitionState.shouldBlockResizeRequest() || this.mPipTransitionState.getInSwipePipToHomeTransition()) {
            return;
        }
        if (this.mWaitForFixedRotation) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 3384126671658565527L, 0L, String.valueOf(TAG));
                return;
            }
            return;
        }
        offsetPip(rect, 0, i, i2);
        Rect rect2 = new Rect(rect);
        rect2.offset(0, i);
        if (consumer != null) {
            consumer.accept(rect2);
        }
    }

    public void scheduleResizePip(Rect rect, Consumer<Rect> consumer) {
        if (this.mToken == null || this.mLeash == null) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[3]) {
                ProtoLogImpl_938057023.w(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 5014614599801648599L, 0L, String.valueOf(TAG));
                return;
            }
            return;
        }
        this.mPipBoundsState.setBounds(rect);
        SurfaceControl.Transaction transaction = this.mSurfaceControlTransactionFactory.getTransaction();
        this.mSurfaceTransactionHelper.cropAndPosition(transaction, this.mLeash, rect).round(transaction, this.mLeash, this.mPipTransitionState.isInPip());
        if (shouldSyncPipTransactionWithMenu()) {
            this.mPipMenuController.resizePipMenu(this.mLeash, transaction, rect);
        } else {
            transaction.apply();
        }
        if (consumer != null) {
            consumer.accept(rect);
        }
    }

    public void scheduleUserResizePip(Rect rect, Rect rect2, float f, Consumer<Rect> consumer) {
        if (this.mToken == null || this.mLeash == null) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[3]) {
                ProtoLogImpl_938057023.w(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 5014614599801648599L, 0L, String.valueOf(TAG));
                return;
            }
            return;
        }
        if (rect.isEmpty() || rect2.isEmpty()) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[3]) {
                ProtoLogImpl_938057023.w(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -3648754248347208168L, 0L, String.valueOf(TAG));
                return;
            }
            return;
        }
        SurfaceControl.Transaction transaction = this.mSurfaceControlTransactionFactory.getTransaction();
        this.mSurfaceTransactionHelper.scale(transaction, this.mLeash, rect, rect2, f).round(transaction, this.mLeash, rect, rect2);
        if (shouldSyncPipTransactionWithMenu()) {
            this.mPipMenuController.movePipMenu(this.mLeash, transaction, rect2, -1.0f);
        } else {
            transaction.apply();
        }
        if (consumer != null) {
            consumer.accept(rect2);
        }
    }

    @VisibleForTesting
    public void sendOnPipTransitionFinished(int i) {
        if (i == 2) {
            this.mPipTransitionState.setTransitionState(4);
        }
        this.mPipTransitionController.sendOnPipTransitionFinished(i);
    }

    public void setContentOverlay(@Nullable SurfaceControl surfaceControl, @NonNull Rect rect) {
        this.mPipOverlay = surfaceControl;
        Rect rect2 = this.mAppBounds;
        if (surfaceControl != null) {
            rect2.set(rect);
        } else {
            rect2.setEmpty();
        }
    }

    public void setFrameRateIfNeed(boolean z) {
        SurfaceControl surfaceControl;
        if (mDynamicFrameRateType != 0 && DynamicFrameRateManager.isTypeEnable(ANIMATION_TYPE_ID) && (surfaceControl = this.mLeash) != null && surfaceControl.isValid()) {
            SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
            boolean frameRate = DynamicFrameRateManager.setFrameRate(this.mLeash, transaction, ANIMATION_TYPE_ID, z ? -1 : -2, (Bundle) null);
            transaction.apply();
            LogUtil.d(TAG, "setFrameRateIfNeed frResult = " + frameRate + " start = " + z);
        }
    }

    public void setKeyguardShow(boolean z) {
        this.mSurfaceTransactionHelper.setKeyguardShow(z);
    }

    public void setPipVisibility(boolean z) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ActivityManager.RunningTaskInfo runningTaskInfo = this.mTaskInfo;
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 5685097972124432067L, 48L, String.valueOf(runningTaskInfo != null ? runningTaskInfo.topActivity : null), String.valueOf(this.mPipTransitionState), Boolean.valueOf(z));
        }
        if (isInPip()) {
            SurfaceControl surfaceControl = this.mLeash;
            if (surfaceControl == null || !surfaceControl.isValid()) {
                if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[3]) {
                    ProtoLogImpl_938057023.w(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 5221631017727243831L, 0L, String.valueOf(TAG), String.valueOf(this.mLeash));
                }
            } else {
                SurfaceControl.Transaction transaction = this.mSurfaceControlTransactionFactory.getTransaction();
                this.mSurfaceTransactionHelper.alpha(transaction, this.mLeash, z ? 1.0f : 0.0f);
                transaction.apply();
            }
        }
    }

    @VisibleForTesting
    public void setSurfaceControlTransactionFactory(PipSurfaceTransactionHelper.SurfaceControlTransactionFactory surfaceControlTransactionFactory) {
        this.mSurfaceControlTransactionFactory = surfaceControlTransactionFactory;
    }

    public void setTaskBounds(@NonNull Rect rect) {
        this.mTaskBounds.set(rect);
    }

    public boolean shouldAlwaysFadeIn() {
        return false;
    }

    public boolean shouldAttachMenuEarly() {
        return false;
    }

    public boolean shouldSyncPipTransactionWithMenu() {
        return this.mPipMenuController.isMenuVisible();
    }

    public Rect startSwipePipToHome(ComponentName componentName, ActivityInfo activityInfo, PictureInPictureParams pictureInPictureParams) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 8997930464045709859L, 0L, String.valueOf(componentName), String.valueOf(this.mPipTransitionState));
        }
        this.mPipTransitionState.setInSwipePipToHomeTransition(true);
        this.mPipTransitionController.onStartSwipePipToHome();
        setBoundsStateForEntry(componentName, pictureInPictureParams, activityInfo);
        return this.mPipBoundsAlgorithm.getEntryDestinationBounds();
    }

    public void stopSwipePipToHome(int i, ComponentName componentName, Rect rect, SurfaceControl surfaceControl, Rect rect2, Rect rect3) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -193681310390012114L, 0L, String.valueOf(componentName), String.valueOf(this.mPipTransitionState));
        }
        if (this.mPipTransitionState.getInSwipePipToHomeTransition()) {
            this.mPipBoundsState.setBounds(rect);
            setContentOverlay(surfaceControl, rect2);
            this.mSwipeSourceRectHint = rect3;
            if (surfaceControl != null) {
                SurfaceControl.Transaction transaction = this.mSurfaceControlTransactionFactory.getTransaction();
                this.mTaskOrganizer.reparentChildSurfaceToTask(i, surfaceControl, transaction);
                transaction.setLayer(surfaceControl, Integer.MAX_VALUE);
                transaction.apply();
                mayRemoveContentOverlay(surfaceControl);
            }
        }
    }

    @Override // com.android.wm.shell.ShellTaskOrganizer.TaskListener
    public boolean supportCompatUI() {
        return false;
    }

    public void syncTaskBoundInCore() {
        if (this.mToken == null || this.mTaskBounds.equals(this.mPipBoundsState.getBounds())) {
            return;
        }
        LogUtil.d(TAG, "mTaskBounds is diff from bound in mPipBoundsState, sync task bound in core");
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        windowContainerTransaction.setBounds(this.mToken, this.mPipBoundsState.getBounds());
        this.mTaskOrganizer.applyTransaction(windowContainerTransaction);
        this.mTaskBounds.set(this.mPipBoundsState.getBounds());
    }

    @Nullable
    public Rect takeSwipeSourceRectHint() {
        Rect rect = this.mSwipeSourceRectHint;
        if (rect != null && !rect.isEmpty()) {
            this.mSwipeSourceRectHint = null;
            if (this.mPipTransitionState.getInSwipePipToHomeTransition()) {
                return rect;
            }
        }
        return null;
    }

    public String toString() {
        return TAG + UserA11yQsShortcutsRepository.SETTING_SEPARATOR + ShellTaskOrganizer.taskListenerTypeToString(-4);
    }

    public void updateAnimatorBounds(Rect rect) {
        PipAnimationController.PipTransitionAnimator currentAnimator = this.mPipAnimationController.getCurrentAnimator();
        if (currentAnimator == null || !currentAnimator.isRunning()) {
            return;
        }
        if (currentAnimator.getAnimationType() == 0) {
            if (this.mWaitForFixedRotation) {
                Rect displayBounds = this.mPipBoundsState.getDisplayBounds();
                Rect rect2 = new Rect(rect);
                RotationUtils.rotateBounds(rect2, displayBounds, this.mNextRotation, this.mCurrentRotation);
                currentAnimator.updateEndValue(rect2);
            } else {
                currentAnimator.updateEndValue(rect);
            }
        }
        currentAnimator.setDestinationBounds(rect);
    }

    public void scheduleAnimateResizePip(Rect rect, int i, int i2, Consumer<Rect> consumer) {
        if (this.mWaitForFixedRotation) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 3575265343742099329L, 0L, String.valueOf(TAG));
                return;
            }
            return;
        }
        scheduleAnimateResizePip(this.mPipBoundsState.getBounds(), rect, 0.0f, null, i2, i, consumer);
    }

    public void scheduleFinishResizePip(Rect rect, Consumer<Rect> consumer) {
        scheduleFinishResizePip(rect, 0, consumer);
    }

    public void scheduleFinishResizePip(Rect rect) {
        scheduleFinishResizePip(rect, null);
    }

    public void scheduleAnimateResizePip(Rect rect, Rect rect2, int i, float f, Consumer<Rect> consumer, Runnable runnable) {
        this.mPipFinishResizeWCTRunnable = runnable;
        if (runnable != null && ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -8534472667399376535L, 0L, null);
        }
        scheduleAnimateResizePip(rect, rect2, i, f, consumer);
    }

    private void scheduleAnimateResizePip(Rect rect, Rect rect2, int i, float f, Consumer<Rect> consumer) {
        if (this.mWaitForFixedRotation) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 3575265343742099329L, 0L, String.valueOf(TAG));
                return;
            }
            return;
        }
        scheduleAnimateResizePip(rect, rect2, f, null, 6, i, consumer);
    }

    public void scheduleAnimateResizePip(Rect rect, int i, Consumer<Rect> consumer) {
        scheduleAnimateResizePip(rect, i, 0, consumer);
    }

    public void scheduleUserResizePip(Rect rect, Rect rect2, Consumer<Rect> consumer) {
        scheduleUserResizePip(rect, rect2, 0.0f, consumer);
    }
}
