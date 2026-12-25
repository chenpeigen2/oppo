package com.android.wm.shell.pip;

import android.app.ActivityManager;
import android.app.PictureInPictureParams;
import android.app.TaskInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.IBinder;
import android.util.RotationUtils;
import android.util.Slog;
import android.view.SurfaceControl;
import android.window.TaskSnapshot;
import android.window.TransitionInfo;
import android.window.TransitionRequestInfo;
import android.window.WindowContainerToken;
import android.window.WindowContainerTransaction;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.compose.runtime.composer.gapbuffer.changelist.ChangeList$$ExternalSyntheticOutline0;
import com.android.internal.protolog.ProtoLogImpl_938057023;
import com.android.systemui.animation.DefaultTransitionHelper$$ExternalSyntheticOutline0;
import com.android.wm.shell.R;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.ComponentUtils;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.pip.PipBoundsAlgorithm;
import com.android.wm.shell.common.pip.PipBoundsState;
import com.android.wm.shell.common.pip.PipDisplayLayoutState;
import com.android.wm.shell.common.pip.PipMenuController;
import com.android.wm.shell.common.pip.PipUtils;
import com.android.wm.shell.flexibletask.FlexibleTaskTransitionHandler;
import com.android.wm.shell.flexibletask.FlexibleTaskTransitionUtils;
import com.android.wm.shell.pip.PipAnimationController;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.TransitionUtil;
import com.android.wm.shell.shared.pip.PipContentOverlay;
import com.android.wm.shell.shared.pip.PipFlags;
import com.android.wm.shell.splitscreen.SplitScreenController;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.CounterRotatorHelper;
import com.android.wm.shell.transition.HomeTransitionObserver;
import com.android.wm.shell.transition.Transitions;
import com.oplus.ocs.icdf.utils.a$$ExternalSyntheticBUOutline0;
import com.oplus.pip.util.LogUtil;
import com.oplus.transition.WCTExtInfoReflectionHelper;
import io.grpc.internal.JsonUtil$$ExternalSyntheticBUOutline0;
import java.io.PrintWriter;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.invoke.VarHandle;
import java.util.Optional;
import java.util.concurrent.Executor;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class PipTransition extends PipTransitionController {
    private static final int FIXED_ROTATION_CALLBACK = 1;
    private static final int FIXED_ROTATION_TRANSITION = 2;
    private static final int FIXED_ROTATION_UNDEFINED = 0;
    private static final String JIOHOTSTAR = "in.startv.hotstar/com.hotstar.MainActivity";
    private static final String QQLIVE_VLIVE = "com.tencent.qqlive/com.tencent.vlive.VLiveActivity";
    private static final String TAG = "PipTransition";
    private static final String TENCENT_WMEET = "com.tencent.wemeet.app/com.tencent.wemeet.sdk.meeting.inmeeting.InMeetingActivity";
    private static final int TINY_DP = 1;
    private IBinder mCleanupTransition;
    private final Context mContext;
    private WindowContainerToken mCurrentPipTaskToken;
    private int mEndFixedRotation;
    private int mEnterAnimationType;
    private final int mEnterExitAnimationDuration;
    private final Rect mExitDestinationBounds;
    private IBinder mExitTransition;
    private Transitions.TransitionFinishCallback mFinishCallback;
    private SurfaceControl.Transaction mFinishTransaction;
    private int mFixedRotationState;
    private boolean mHasFadeOut;
    private final HomeTransitionObserver mHomeTransitionObserver;
    private IBinder mMoveToBackTransition;
    private final PipAnimationController mPipAnimationController;
    private final PipDisplayLayoutState mPipDisplayLayoutState;
    private final PipTransitionState mPipTransitionState;
    private WindowContainerToken mRequestedEnterTask;
    private IBinder mRequestedEnterTransition;
    private boolean mShouldFadeInAfterOnFinishResize;
    private final Optional<SplitScreenController> mSplitScreenOptional;
    private final PipSurfaceTransactionHelper mSurfaceTransactionHelper;
    private final PipAnimationController.PipTransactionHandler mTransactionConsumer;
    private boolean mfadeExistingPipIfNeed;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes7.dex */
    public @interface FixedRotationState {
    }

    public PipTransition(Context context, ShellInit shellInit, ShellTaskOrganizer shellTaskOrganizer, Transitions transitions, PipBoundsState pipBoundsState, PipDisplayLayoutState pipDisplayLayoutState, PipTransitionState pipTransitionState, PipMenuController pipMenuController, PipBoundsAlgorithm pipBoundsAlgorithm, PipAnimationController pipAnimationController, PipSurfaceTransactionHelper pipSurfaceTransactionHelper, HomeTransitionObserver homeTransitionObserver, Optional<SplitScreenController> optional) {
        super(shellInit, shellTaskOrganizer, transitions, pipBoundsState, pipMenuController, pipBoundsAlgorithm);
        this.mEnterAnimationType = 0;
        this.mExitDestinationBounds = new Rect();
        this.mFixedRotationState = 0;
        this.mShouldFadeInAfterOnFinishResize = true;
        this.mTransactionConsumer = new PipAnimationController.PipTransactionHandler(this) { // from class: com.android.wm.shell.pip.PipTransition.1
            @Override // com.android.wm.shell.pip.PipAnimationController.PipTransactionHandler
            public boolean handlePipTransaction(SurfaceControl surfaceControl, SurfaceControl.Transaction transaction, Rect rect, float f) {
                return true;
            }
        };
        this.mContext = context;
        this.mPipTransitionState = pipTransitionState;
        this.mPipDisplayLayoutState = pipDisplayLayoutState;
        this.mPipAnimationController = pipAnimationController;
        this.mEnterExitAnimationDuration = context.getResources().getInteger(R.integer.config_pipResizeAnimationDuration);
        this.mSurfaceTransactionHelper = pipSurfaceTransactionHelper;
        this.mHomeTransitionObserver = homeTransitionObserver;
        this.mSplitScreenOptional = optional;
    }

    private void callFinishCallback(WindowContainerTransaction windowContainerTransaction) {
        Transitions.TransitionFinishCallback transitionFinishCallback = this.mFinishCallback;
        this.mFinishCallback = null;
        transitionFinishCallback.onTransitionFinished(windowContainerTransaction);
    }

    private void cleanupPipExitTransition(SurfaceControl.Transaction transaction, Transitions.TransitionFinishCallback transitionFinishCallback) {
        transaction.apply();
        transitionFinishCallback.onTransitionFinished(null);
    }

    private void computeEnterPipRotatedBounds(int i, int i2, int i3, TaskInfo taskInfo, Rect rect, Rect rect2) {
        Rect rect3;
        this.mPipDisplayLayoutState.rotateTo(i3);
        PipBoundsState pipBoundsState = this.mPipBoundsState;
        pipBoundsState.updateMinMaxSize(pipBoundsState.getAspectRatio());
        Rect displayBounds = this.mPipDisplayLayoutState.getDisplayBounds();
        rect.set(this.mPipBoundsAlgorithm.getEntryDestinationBounds());
        if (this.mFixedRotationState == 2) {
            RotationUtils.rotateBounds(rect, displayBounds, i3, i2);
        }
        if (rect2 == null || (rect3 = taskInfo.displayCutoutInsets) == null || i != 3) {
            return;
        }
        rect2.offset(rect3.left, rect3.top);
    }

    private void fadeEnteredPipIfNeed(boolean z) {
        if (this.mPipTransitionState.hasEnteredPip()) {
            if (!z || !this.mHasFadeOut) {
                if (z || this.mHasFadeOut) {
                    return;
                }
                fadeExistingPip(false);
                return;
            }
            this.mfadeExistingPipIfNeed = false;
            PipTransition$$ExternalSyntheticLambda3 pipTransition$$ExternalSyntheticLambda3 = new PipTransition$$ExternalSyntheticLambda3();
            pipTransition$$ExternalSyntheticLambda3.f$0 = this;
            VarHandle.storeStoreFence();
            this.mTransitions.runOnIdle(pipTransition$$ExternalSyntheticLambda3);
            this.mTransitions.getMainExecutor().executeDelayed(pipTransition$$ExternalSyntheticLambda3, 500L);
        }
    }

    private void fadeExistingPip(final boolean z) {
        SurfaceControl surfaceControl = this.mPipOrganizer.getSurfaceControl();
        ActivityManager.RunningTaskInfo taskInfo = this.mPipOrganizer.getTaskInfo();
        if (surfaceControl == null || !surfaceControl.isValid() || taskInfo == null) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[3]) {
                ProtoLogImpl_938057023.w(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -7332491239584809957L, 0L, String.valueOf(TAG), String.valueOf(surfaceControl));
            }
        } else {
            this.mPipAnimationController.getAnimator(taskInfo, surfaceControl, this.mPipBoundsState.getBounds(), z ? 0.0f : 1.0f, z ? 1.0f : 0.0f).setTransitionDirection(1).setPipTransactionHandler(new PipAnimationController.PipTransactionHandler() { // from class: com.android.wm.shell.pip.PipTransition.3
                @Override // com.android.wm.shell.pip.PipAnimationController.PipTransactionHandler
                public boolean handlePipTransaction(SurfaceControl surfaceControl2, SurfaceControl.Transaction transaction, Rect rect, float f) {
                    if (f != 0.0f) {
                        return false;
                    }
                    if (z) {
                        transaction.setPosition(surfaceControl2, rect.left, rect.top);
                        return false;
                    }
                    Rect displayBounds = PipTransition.this.mPipDisplayLayoutState.getDisplayBounds();
                    float fMax = Math.max(displayBounds.width(), displayBounds.height());
                    transaction.setPosition(surfaceControl2, fMax, fMax);
                    return false;
                }
            }).setDuration(this.mEnterExitAnimationDuration).start();
            this.mHasFadeOut = !z;
        }
    }

    private TransitionInfo.Change findCurrentPipTaskChange(TransitionInfo transitionInfo) {
        if (this.mCurrentPipTaskToken == null) {
            return null;
        }
        for (int iM = DefaultTransitionHelper$$ExternalSyntheticOutline0.m(transitionInfo, 1); iM >= 0; iM--) {
            TransitionInfo.Change change = (TransitionInfo.Change) transitionInfo.getChanges().get(iM);
            if (this.mCurrentPipTaskToken.equals(change.getContainer())) {
                return change;
            }
        }
        return null;
    }

    private void finishResizeForMenu(Rect rect) {
        this.mPipMenuController.movePipMenu(null, null, rect, -1.0f);
        this.mPipMenuController.updateMenuBounds(rect);
    }

    private static TransitionInfo.Change getPipChange(TransitionInfo transitionInfo) {
        for (int iM = DefaultTransitionHelper$$ExternalSyntheticOutline0.m(transitionInfo, 1); iM >= 0; iM--) {
            TransitionInfo.Change change = (TransitionInfo.Change) transitionInfo.getChanges().get(iM);
            if (change.getTaskInfo() != null && change.getTaskInfo().getWindowingMode() == 2) {
                return change;
            }
        }
        return null;
    }

    private boolean handleEnteringPipWithDisplayChange(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback, boolean z) {
        boolean z2 = false;
        if (this.mFixedRotationState == 0 && TransitionUtil.hasDisplayChange(transitionInfo)) {
            TransitionInfo.Change pipChange = getPipChange(transitionInfo);
            if (pipChange == null) {
                return false;
            }
            z2 = true;
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -1382171360120524735L, 0L, String.valueOf(TAG));
            }
            this.mMixedHandler.animateEnteringPipWithDisplayChange(iBinder, transitionInfo, pipChange, transaction, transaction2, transitionFinishCallback, z);
        }
        return z2;
    }

    private void handleSwipePipToHomeTransition(SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, SurfaceControl surfaceControl, Rect rect, Rect rect2, ActivityManager.RunningTaskInfo runningTaskInfo) {
        if (this.mFixedRotationState == 2 && ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[3]) {
            ProtoLogImpl_938057023.w(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, -1139199614939219922L, 4L, String.valueOf(TAG), Long.valueOf(this.mEndFixedRotation));
        }
        SurfaceControl surfaceControl2 = this.mPipOrganizer.mPipOverlay;
        if (surfaceControl2 != null) {
            transaction.reparent(surfaceControl2, surfaceControl).setLayer(surfaceControl2, Integer.MAX_VALUE);
        }
        sendOnPipTransitionStarted(2);
        Rect bounds = surfaceControl2 == null ? runningTaskInfo.configuration.windowConfiguration.getBounds() : this.mPipOrganizer.mAppBounds;
        Rect rect3 = new Rect(runningTaskInfo.displayCutoutInsets);
        runningTaskInfo.displayCutoutInsets.setEmpty();
        PipAnimationController.PipTransitionAnimator transitionDirection = this.mPipAnimationController.getAnimator(runningTaskInfo, surfaceControl, bounds, bounds, rect2, rect, 2, 0.0f, 0, true).setPipTransactionHandler(this.mTransactionConsumer).setTransitionDirection(2);
        if (this.mMergeFinishTransition) {
            LogUtil.i(TAG, "handleSwipePipToHomeTransition merge finishTransaction to startTransaction.");
            transaction.merge(transaction2);
        } else {
            if (surfaceControl != null && surfaceControl.isValid()) {
                transaction.setAlpha(surfaceControl, 0.0f);
                transaction2.setAlpha(surfaceControl, 0.0f);
            }
            LogUtil.i(TAG, "handleSwipePipToHomeTransition don't merge finishTransaction to startTransaction");
        }
        transitionDirection.applySurfaceControlTransaction(surfaceControl, transaction, 1.0f);
        transaction.apply();
        runningTaskInfo.displayCutoutInsets.set(rect3);
        this.mPipBoundsState.setBounds(rect2);
        onFinishResize(runningTaskInfo, rect2, transitionDirection.getLeashOffset(), 2, new SurfaceControl.Transaction());
        sendOnPipTransitionFinished(2);
        if (surfaceControl2 != null) {
            this.mPipOrganizer.fadeOutAndRemoveOverlay(surfaceControl2, null, false);
        }
        this.mPipTransitionState.setInSwipePipToHomeTransition(false);
    }

    private boolean isAnimatingLocally() {
        return this.mFinishTransaction != null;
    }

    private boolean isCurrentPipActivityClosed(TransitionInfo transitionInfo) {
        int iM = DefaultTransitionHelper$$ExternalSyntheticOutline0.m(transitionInfo, 1);
        while (true) {
            boolean z = false;
            if (iM < 0) {
                return false;
            }
            TransitionInfo.Change change = (TransitionInfo.Change) transitionInfo.getChanges().get(iM);
            boolean z2 = change.getTaskInfo() != null;
            if (change.getActivityComponent() != null && change.getActivityComponent().equals(this.mPipBoundsState.getLastPipComponentName())) {
                z = true;
            }
            if (!z2 && change.getMode() == 2 && z) {
                return true;
            }
            iM--;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$fadeEnteredPipIfNeed$2() {
        if (!this.mfadeExistingPipIfNeed && this.mHasFadeOut && this.mPipTransitionState.hasEnteredPip()) {
            this.mfadeExistingPipIfNeed = true;
            fadeExistingPip(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onFinishResize$0() {
        fadeExistingPip(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onFinishResize$1(Rect rect, SurfaceControl.TransactionStats transactionStats) {
        this.mPipOrganizer.scheduleAnimateResizePip(new Rect(rect.left + 1, rect.top + 1, rect.right, rect.bottom), 0, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startExitAnimation$3(TaskInfo taskInfo) {
        this.mPipOrganizer.onExitPipFinished(taskInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startExitAnimation$4(TaskInfo taskInfo, boolean z, WindowContainerToken windowContainerToken, boolean z2, SurfaceControl.Transaction transaction, SurfaceControl surfaceControl, Transitions.TransitionFinishCallback transitionFinishCallback, WindowContainerTransaction windowContainerTransaction) {
        ShellExecutor mainExecutor = this.mTransitions.getMainExecutor();
        PipTransition$$ExternalSyntheticLambda0 pipTransition$$ExternalSyntheticLambda0 = new PipTransition$$ExternalSyntheticLambda0();
        pipTransition$$ExternalSyntheticLambda0.f$0 = this;
        pipTransition$$ExternalSyntheticLambda0.f$1 = taskInfo;
        VarHandle.storeStoreFence();
        mainExecutor.execute(pipTransition$$ExternalSyntheticLambda0);
        if (!Transitions.SHELL_TRANSITIONS_ROTATION) {
            if (!z && ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 6254160326658898692L, 0L, String.valueOf(TAG));
            }
            if (windowContainerTransaction == null) {
                windowContainerTransaction = new WindowContainerTransaction();
            }
            if (windowContainerToken != null) {
                windowContainerTransaction.setBounds(windowContainerToken, (Rect) null);
            }
            this.mPipOrganizer.applyWindowingModeChangeOnExit(windowContainerTransaction, 3);
        }
        if (z2) {
            if (this.mPipAnimationController.isAnimating()) {
                this.mPipAnimationController.getCurrentAnimator().end();
            }
            this.mPipAnimationController.resetAnimatorState();
            transaction.remove(surfaceControl);
        }
        if (this.mFixedRotationState == 2) {
            transitionFinishCallback.onTransitionFinished(windowContainerTransaction);
        } else {
            this.mCleanupTransition = this.mTransitions.startTransition(1019, windowContainerTransaction, this);
            transitionFinishCallback.onTransitionFinished(null);
        }
    }

    private void removePipImmediately(TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback, TaskInfo taskInfo) {
        transaction.apply();
        if (findCurrentPipTaskChange(transitionInfo) == null && ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[4]) {
            ProtoLogImpl_938057023.e(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 4544289263338730413L, 0L, null);
        }
        this.mPipOrganizer.onExitPipFinished(taskInfo);
        transitionFinishCallback.onTransitionFinished(null);
    }

    private void resetPrevPip(TransitionInfo.Change change, SurfaceControl.Transaction transaction) {
        SurfaceControl leash = change.getLeash();
        Rect endAbsBounds = change.getEndAbsBounds();
        Point endRelOffset = change.getEndRelOffset();
        endAbsBounds.offset(-endRelOffset.x, -endRelOffset.y);
        transaction.setWindowCrop(leash, null);
        transaction.setMatrix(leash, 1.0f, 0.0f, 0.0f, 1.0f);
        transaction.setCornerRadius(leash, 0.0f);
        transaction.setPosition(leash, endAbsBounds.left, endAbsBounds.top);
        if (this.mHasFadeOut && change.getTaskInfo().isVisible()) {
            if (this.mPipAnimationController.getCurrentAnimator() != null) {
                this.mPipAnimationController.getCurrentAnimator().cancel();
            }
            transaction.setAlpha(leash, 1.0f);
        }
        this.mHasFadeOut = false;
        this.mCurrentPipTaskToken = null;
        if (this.mPipOrganizer.getSurfaceControl() == leash) {
            this.mPipOrganizer.onExitPipFinished(change.getTaskInfo());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0092  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void startExitAnimation(android.window.TransitionInfo r17, android.view.SurfaceControl.Transaction r18, android.view.SurfaceControl.Transaction r19, com.android.wm.shell.transition.Transitions.TransitionFinishCallback r20, android.app.TaskInfo r21, android.window.TransitionInfo.Change r22) {
        /*
            Method dump skipped, instructions count: 484
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.pip.PipTransition.startExitAnimation(android.window.TransitionInfo, android.view.SurfaceControl$Transaction, android.view.SurfaceControl$Transaction, com.android.wm.shell.transition.Transitions$TransitionFinishCallback, android.app.TaskInfo, android.window.TransitionInfo$Change):void");
    }

    private void startExitToSplitAnimation(TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback, TaskInfo taskInfo) {
        for (int iM = DefaultTransitionHelper$$ExternalSyntheticOutline0.m(transitionInfo, 1); iM >= 0; iM--) {
            TransitionInfo.Change change = (TransitionInfo.Change) transitionInfo.getChanges().get(iM);
            int mode = change.getMode();
            if ((mode != 6 || change.getParent() == null) && TransitionUtil.isOpeningType(mode) && change.getParent() == null) {
                SurfaceControl leash = change.getLeash();
                Rect endAbsBounds = change.getEndAbsBounds();
                transaction.show(leash).setAlpha(leash, 1.0f).setPosition(leash, endAbsBounds.left, endAbsBounds.top).setWindowCrop(leash, endAbsBounds.width(), endAbsBounds.height());
            }
        }
        this.mSplitScreenOptional.get().finishEnterSplitScreen(transaction2);
        transaction.apply();
        this.mPipOrganizer.onExitPipFinished(taskInfo);
        transitionFinishCallback.onTransitionFinished(null);
    }

    private void startExpandAndRotationAnimation(TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, TransitionInfo.Change change, TaskInfo taskInfo, TransitionInfo.Change change2, Point point) {
        int i;
        int i2;
        int i3;
        int iDeltaRotation = RotationUtils.deltaRotation(change.getStartRotation(), change.getEndRotation());
        CounterRotatorHelper counterRotatorHelper = new CounterRotatorHelper();
        counterRotatorHelper.handleClosingChanges(transitionInfo, transaction, change);
        Rect rect = new Rect(change2.getStartAbsBounds());
        RotationUtils.rotateBounds(rect, change.getStartAbsBounds(), iDeltaRotation);
        Rect endAbsBounds = taskInfo.topActivityMainWindowFrame;
        if (endAbsBounds == null) {
            endAbsBounds = change2.getEndAbsBounds();
        }
        Rect rect2 = new Rect(endAbsBounds);
        rect.offset(-point.x, -point.y);
        rect2.offset(-point.x, -point.y);
        int iDeltaRotation2 = RotationUtils.deltaRotation(iDeltaRotation, 0);
        if (iDeltaRotation2 == 1) {
            i = rect.right;
            i2 = rect.top;
            i3 = 90;
        } else {
            i = rect.left;
            i2 = rect.bottom;
            i3 = -90;
        }
        this.mSurfaceTransactionHelper.rotateAndScaleWithCrop(transaction, change2.getLeash(), rect2, rect, new Rect(), i3, i, i2, true, iDeltaRotation2 == 3, null);
        transaction.apply();
        counterRotatorHelper.cleanUp(transaction2);
        this.mPipAnimationController.getAnimator(taskInfo, change2.getLeash(), rect, rect, rect2, null, 3, 0.0f, iDeltaRotation2, false).setTransitionDirection(3).setPipAnimationCallback(this.mPipAnimationCallback).setDuration(this.mEnterExitAnimationDuration).start();
    }

    private void startExpandAnimation(TaskInfo taskInfo, SurfaceControl surfaceControl, Rect rect, Rect rect2, Rect rect3, int i, SurfaceControl.Transaction transaction) {
        PipAnimationController.PipTransitionAnimator animator = this.mPipAnimationController.getAnimator(taskInfo, surfaceControl, rect, rect2, rect3, PipBoundsAlgorithm.getValidSourceHintRect(taskInfo.pictureInPictureParams, rect3), 3, 0.0f, i, false);
        animator.setTransitionDirection(3).setDuration(this.mEnterExitAnimationDuration);
        if (transaction != null) {
            animator.setPipTransactionHandler(this.mTransactionConsumer).applySurfaceControlTransaction(surfaceControl, transaction, 0.0f);
            transaction.apply();
        }
        animator.setPipAnimationCallback(this.mPipAnimationCallback).setPipTransactionHandler(this.mPipOrganizer.getPipTransactionHandler()).start();
    }

    private void updatePipForUnhandledTransition(TransitionInfo.Change change, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, boolean z) {
        ComponentName componentName;
        SurfaceControl leash = change.getLeash();
        Rect currentOrAnimatingBounds = this.mPipOrganizer.getCurrentOrAnimatingBounds();
        boolean zIsInPip = this.mPipTransitionState.isInPip();
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -5137264551179897407L, 192L, String.valueOf(TAG), String.valueOf(change), String.valueOf(currentOrAnimatingBounds), Boolean.valueOf(zIsInPip));
        }
        this.mSurfaceTransactionHelper.cropAndPosition(transaction, leash, currentOrAnimatingBounds).round(transaction, leash, zIsInPip).shadow(transaction, leash, zIsInPip);
        this.mSurfaceTransactionHelper.cropAndPosition(transaction2, leash, currentOrAnimatingBounds).round(transaction2, leash, zIsInPip).shadow(transaction2, leash, zIsInPip);
        ActivityManager.RunningTaskInfo taskInfo = change.getTaskInfo();
        if (zIsInPip && change.getMode() == 6 && taskInfo != null && (componentName = taskInfo.topActivity) != null && TENCENT_WMEET.equals(componentName.flattenToShortString())) {
            this.mInUnhandledTransition.set(true);
        }
        if (zIsInPip && this.mHasFadeOut) {
            transaction.setAlpha(leash, 0.0f);
            if (z) {
                return;
            }
            transaction2.setAlpha(leash, 0.0f);
        }
    }

    @Override // com.android.wm.shell.pip.PipTransitionController
    public void augmentRequest(IBinder iBinder, TransitionRequestInfo transitionRequestInfo, WindowContainerTransaction windowContainerTransaction) {
        if (!requestHasPipEnter(transitionRequestInfo)) {
            Path$$ExternalSyntheticBUOutline0.m$1("Called PiP augmentRequest when request has no PiP");
            return;
        }
        if (this.mEnterAnimationType != 1 || this.mPipTransitionState.getInSwipePipToHomeTransition()) {
            return;
        }
        this.mShouldFadeInAfterOnFinishResize = false;
        this.mRequestedEnterTransition = iBinder;
        this.mRequestedEnterTask = transitionRequestInfo.getTriggerTask().token;
        windowContainerTransaction.setActivityWindowingMode(transitionRequestInfo.getTriggerTask().token, 0);
        windowContainerTransaction.setBounds(transitionRequestInfo.getTriggerTask().token, this.mPipBoundsAlgorithm.getEntryDestinationBounds());
    }

    @Override // com.android.wm.shell.pip.PipTransitionController
    public void cleanUpState() {
        ActivityManager.RunningTaskInfo taskInfo = this.mPipOrganizer.getTaskInfo();
        if (taskInfo != null) {
            this.mPipOrganizer.onExitPipFinished(taskInfo);
            this.mPipBoundsState.setLastPipComponentName(null);
        }
    }

    @Override // com.android.wm.shell.pip.PipTransitionController
    public void dump(PrintWriter printWriter, String str) {
        String strM = Bundler$$ExternalSyntheticOutline0.m(str, "  ");
        StringBuilder sbM = ChangeList$$ExternalSyntheticOutline0.m(str);
        sbM.append(TAG);
        printWriter.println(sbM.toString());
        printWriter.println(strM + "mCurrentPipTaskToken=" + this.mCurrentPipTaskToken);
        printWriter.println(strM + "mFinishCallback=" + this.mFinishCallback);
    }

    @Override // com.android.wm.shell.pip.PipTransitionController
    public void end(Runnable runnable) {
        if (this.mPipAnimationController.isAnimating()) {
            this.mPipAnimationController.getCurrentAnimator().end();
        }
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override // com.android.wm.shell.pip.PipTransitionController
    public void forceFinishTransition() {
        this.mCurrentPipTaskToken = null;
        this.mFixedRotationState = 0;
        Transitions.TransitionFinishCallback transitionFinishCallback = this.mFinishCallback;
        if (transitionFinishCallback == null) {
            return;
        }
        transitionFinishCallback.onTransitionFinished(null);
        this.mFinishCallback = null;
        this.mFinishTransaction = null;
    }

    public PipTransitionState getPipTransitionState() {
        return this.mPipTransitionState;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public WindowContainerTransaction handleRequest(IBinder iBinder, TransitionRequestInfo transitionRequestInfo) {
        if (requestHasPipEnter(transitionRequestInfo)) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 407213498667646561L, 0L, String.valueOf(TAG));
            }
            WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
            augmentRequest(iBinder, transitionRequestInfo, windowContainerTransaction);
            return windowContainerTransaction;
        }
        if (transitionRequestInfo.getType() != 4 || transitionRequestInfo.getTriggerTask() == null || transitionRequestInfo.getTriggerTask().getWindowingMode() != 2) {
            return null;
        }
        this.mMoveToBackTransition = iBinder;
        this.mPipTransitionState.setTransitionState(5);
        return new WindowContainerTransaction();
    }

    @Override // com.android.wm.shell.pip.PipTransitionController
    public boolean handleRotateDisplay(int i, int i2, WindowContainerTransaction windowContainerTransaction) {
        if (this.mRequestedEnterTransition == null || this.mEnterAnimationType != 1 || RotationUtils.deltaRotation(i, i2) == 0) {
            return false;
        }
        this.mPipDisplayLayoutState.rotateTo(i2);
        windowContainerTransaction.setBounds(this.mRequestedEnterTask, this.mPipBoundsAlgorithm.getEntryDestinationBounds());
        return true;
    }

    @Override // com.android.wm.shell.pip.PipTransitionController
    public boolean isEnteringPip(TransitionInfo.Change change, int i) {
        if (change.getTaskInfo() == null || change.getTaskInfo().getWindowingMode() != 2 || change.getContainer().equals(this.mCurrentPipTaskToken)) {
            return false;
        }
        if (i == 10 || i == 1 || i == 3 || i == 6) {
            return true;
        }
        Slog.e(TAG, "Found new PIP in transition with mis-matched type=" + Transitions.transitTypeToString(i), new Throwable());
        return false;
    }

    @Override // com.android.wm.shell.pip.PipTransitionController
    public boolean isInPip() {
        return this.mPipOrganizer.isInPip();
    }

    @Override // com.android.wm.shell.pip.PipTransitionController
    public boolean isInSwipePipToHomeTransition() {
        return this.mPipTransitionState.getInSwipePipToHomeTransition();
    }

    @Override // com.android.wm.shell.pip.PipTransitionController
    public boolean isPackageActiveInPip(String str) {
        ActivityManager.RunningTaskInfo taskInfo = this.mPipOrganizer.getTaskInfo();
        return str != null && taskInfo != null && this.mPipOrganizer.isInPip() && str.equals(ComponentUtils.getPackageName(((TaskInfo) taskInfo).baseIntent));
    }

    @Override // com.android.wm.shell.pip.PipTransitionController
    public boolean isTaskActiveInPip(int i) {
        ActivityManager.RunningTaskInfo taskInfo = this.mPipOrganizer.getTaskInfo();
        return taskInfo != null && this.mPipOrganizer.isInPip() && i == ((TaskInfo) taskInfo).taskId;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public void mergeAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, IBinder iBinder2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        end();
    }

    @Override // com.android.wm.shell.pip.PipTransitionController
    public void onFinishResize(TaskInfo taskInfo, Rect rect, Point point, int i, SurfaceControl.Transaction transaction) {
        WindowContainerTransaction windowContainerTransaction;
        SurfaceControl.Transaction transaction2;
        boolean zIsInPipDirection = PipAnimationController.isInPipDirection(i);
        SurfaceControl surfaceControl = this.mPipOrganizer.getSurfaceControl();
        boolean z = surfaceControl != null && surfaceControl.isValid();
        if (zIsInPipDirection) {
            this.mPipTransitionState.setTransitionState(4);
            if (z) {
                if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
                    ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -6856865753728141834L, 1L, Long.valueOf(taskInfo.taskId));
                }
                transaction.setTrustedOverlay(surfaceControl, true);
            }
        }
        if ((this.mExitTransition == null || this.mMoveToBackTransition == null || isAnimatingLocally()) && this.mFinishCallback != null) {
            if (PipAnimationController.isOutPipDirection(i)) {
                if (this.mFixedRotationState != 2 && (transaction2 = this.mFinishTransaction) != null) {
                    transaction2.merge(transaction);
                    if (z) {
                        Rect rect2 = new Rect(rect);
                        rect2.offset(-point.x, -point.y);
                        this.mFinishTransaction.setCrop(surfaceControl, rect2).setPosition(surfaceControl, point.x, point.y);
                    }
                }
                windowContainerTransaction = null;
            } else {
                windowContainerTransaction = new WindowContainerTransaction();
                if (PipAnimationController.isInPipDirection(i)) {
                    if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
                        ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -1840401434891045034L, 0L, String.valueOf(TAG), String.valueOf(rect));
                    }
                    windowContainerTransaction.setActivityWindowingMode(taskInfo.token, 0);
                    windowContainerTransaction.setBounds(taskInfo.token, rect);
                    this.mPipOrganizer.setTaskBounds(rect);
                    PipAnimationController.PipTransitionAnimator currentAnimator = this.mPipAnimationController.getCurrentAnimator();
                    if (currentAnimator != null && currentAnimator.getEndValue().equals(Float.valueOf(0.0f))) {
                        Executor mainExecutor = this.mTransitions.getMainExecutor();
                        PipTransition$$ExternalSyntheticLambda1 pipTransition$$ExternalSyntheticLambda1 = new PipTransition$$ExternalSyntheticLambda1();
                        pipTransition$$ExternalSyntheticLambda1.f$0 = this;
                        VarHandle.storeStoreFence();
                        transaction.addTransactionCommittedListener(mainExecutor, pipTransition$$ExternalSyntheticLambda1);
                    }
                    WCTExtInfoReflectionHelper.setEnterPipToWctExtendInfo(windowContainerTransaction, true);
                    ComponentName componentName = taskInfo.topActivity;
                    if (componentName != null && JIOHOTSTAR.equals(componentName.flattenToShortString())) {
                        Executor mainExecutor2 = this.mTransitions.getMainExecutor();
                        PipTransition$$ExternalSyntheticLambda2 pipTransition$$ExternalSyntheticLambda2 = new PipTransition$$ExternalSyntheticLambda2();
                        pipTransition$$ExternalSyntheticLambda2.f$0 = this;
                        pipTransition$$ExternalSyntheticLambda2.f$1 = rect;
                        VarHandle.storeStoreFence();
                        transaction.addTransactionCompletedListener(mainExecutor2, pipTransition$$ExternalSyntheticLambda2);
                    }
                } else {
                    windowContainerTransaction.setBounds(taskInfo.token, (Rect) null);
                }
                this.mLeashEmpty = !z;
                if (z) {
                    this.mSurfaceTransactionHelper.cropAndPosition(transaction, surfaceControl, rect).resetScale(transaction, surfaceControl, rect).round(transaction, surfaceControl, true);
                    if (!this.mMergeFinishTransition) {
                        this.mSurfaceTransactionHelper.alpha(transaction, surfaceControl, 1.0f);
                    }
                    PipTaskOrganizer pipTaskOrganizer = this.mPipOrganizer;
                    Rect rect3 = pipTaskOrganizer.mAppBounds;
                    if (pipTaskOrganizer.mPipOverlay != null && !rect3.isEmpty()) {
                        Rect rect4 = new Rect(rect);
                        int overlaySize = PipContentOverlay.PipAppIconOverlay.getOverlaySize(rect3, rect);
                        rect4.offsetTo((rect.width() - overlaySize) / 2, (rect.height() - overlaySize) / 2);
                        this.mSurfaceTransactionHelper.resetScale(transaction, this.mPipOrganizer.mPipOverlay, rect4);
                    }
                }
                windowContainerTransaction.setBoundsChangeTransaction(taskInfo.token, transaction);
            }
            int displayRotation = taskInfo.getConfiguration().windowConfiguration.getDisplayRotation();
            if (zIsInPipDirection && this.mFixedRotationState == 2 && this.mEndFixedRotation != displayRotation && z) {
                PipAnimationController.PipTransitionAnimator currentAnimator2 = this.mPipAnimationController.getCurrentAnimator();
                Rect displayBounds = this.mPipDisplayLayoutState.getDisplayBounds();
                Rect rect5 = new Rect(rect);
                RotationUtils.rotateBounds(rect5, displayBounds, this.mEndFixedRotation, displayRotation);
                if (!rect5.equals(currentAnimator2.getEndValue())) {
                    if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[3]) {
                        ProtoLogImpl_938057023.w(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -2953606837466350454L, 0L, String.valueOf(TAG));
                    }
                    RotationUtils.rotateBounds(rect5, displayBounds, this.mEndFixedRotation, displayRotation);
                    this.mSurfaceTransactionHelper.cropAndPosition(this.mFinishTransaction, surfaceControl, rect5);
                }
            }
            this.mFinishTransaction = null;
            callFinishCallback(windowContainerTransaction);
        }
        this.mFixedRotationState = 0;
        finishResizeForMenu(rect);
    }

    @Override // com.android.wm.shell.pip.PipTransitionController
    public void onFixedRotationFinished() {
        fadeEnteredPipIfNeed(true);
    }

    @Override // com.android.wm.shell.pip.PipTransitionController
    public void onFixedRotationStarted() {
        if (this.mFixedRotationState == 0) {
            this.mFixedRotationState = 1;
        }
        fadeEnteredPipIfNeed(false);
    }

    @Override // com.android.wm.shell.pip.PipTransitionController
    public void onInit() {
        if (!PipFlags.isPip2ExperimentEnabled()) {
            this.mTransitions.addHandler(this);
        }
        this.mTransitions.registerObserver(new Transitions.TransitionObserver() { // from class: com.android.wm.shell.pip.PipTransition.2
            @Override // com.android.wm.shell.transition.Transitions.TransitionObserver
            public void onTransitionFinished(IBinder iBinder, boolean z) {
                if (PipTransition.this.mPipTransitionState.isInPip() && PipTransition.this.mInUnhandledTransition.get()) {
                    LogUtil.d(PipTransition.TAG, "onTransitionFinished: transition=" + iBinder);
                    PipTransition.this.mInUnhandledTransition.set(false);
                    PipTransition.this.mPipOrganizer.mPipTransitionCallback.onPipTransitionFinished(2);
                }
            }
        });
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public void onTransitionConsumed(IBinder iBinder, boolean z, SurfaceControl.Transaction transaction) {
        boolean z2;
        PipTransition pipTransition;
        this.mFixedRotationState = 0;
        if (iBinder == this.mExitTransition || iBinder == this.mMoveToBackTransition) {
            if (this.mPipAnimationController.getCurrentAnimator() != null) {
                this.mPipAnimationController.getCurrentAnimator().cancel();
                this.mPipAnimationController.resetAnimatorState();
                z2 = true;
            } else {
                z2 = false;
            }
            this.mExitTransition = null;
            this.mMoveToBackTransition = null;
            if (z2) {
                ActivityManager.RunningTaskInfo taskInfo = this.mPipOrganizer.getTaskInfo();
                if (taskInfo == null) {
                    pipTransition = this;
                } else if (z) {
                    sendOnPipTransitionFinished(3);
                    this.mPipOrganizer.onExitPipFinished(taskInfo);
                    WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
                    this.mPipOrganizer.applyWindowingModeChangeOnExit(windowContainerTransaction, 3);
                    windowContainerTransaction.setBounds(taskInfo.token, (Rect) null);
                    this.mPipOrganizer.applyFinishBoundsResize(windowContainerTransaction, 3, false);
                    pipTransition = this;
                } else {
                    pipTransition = this;
                    pipTransition.startExpandAnimation(taskInfo, this.mPipOrganizer.getSurfaceControl(), this.mPipBoundsState.getBounds(), this.mPipBoundsState.getBounds(), new Rect(this.mExitDestinationBounds), 0, null);
                }
                pipTransition.mExitDestinationBounds.setEmpty();
                pipTransition.mCurrentPipTaskToken = null;
            }
        }
    }

    @Override // com.android.wm.shell.pip.PipTransitionController
    public void setEnterAnimationType(int i) {
        this.mEnterAnimationType = i;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public boolean startAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        ActivityManager.RunningTaskInfo runningTaskInfo;
        SurfaceControl.Transaction transaction3;
        Transitions.TransitionFinishCallback transitionFinishCallback2;
        TransitionInfo transitionInfo2;
        SurfaceControl.Transaction transaction4;
        SurfaceControl leash;
        PipTransition pipTransition = this;
        TransitionInfo.Change changeFindCurrentPipTaskChange = pipTransition.findCurrentPipTaskChange(transitionInfo);
        if (changeFindCurrentPipTaskChange != null && ((leash = changeFindCurrentPipTaskChange.getLeash()) == null || !leash.isValid())) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[3]) {
                ProtoLogImpl_938057023.w(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -1380191390672734203L, 0L, String.valueOf(TAG), String.valueOf(leash));
            }
            pipTransition.mCurrentPipTaskToken = null;
            changeFindCurrentPipTaskChange = null;
        }
        TransitionInfo.Change changeFindFixedRotationChange = pipTransition.findFixedRotationChange(transitionInfo);
        boolean zHasFlexibleInSeamlessDisplayChangeTransition = FlexibleTaskTransitionUtils.hasFlexibleInSeamlessDisplayChangeTransition(transitionInfo);
        int i = pipTransition.mFixedRotationState;
        if (i == 2) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[3]) {
                ProtoLogImpl_938057023.w(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, 7307082344896149609L, 0L, String.valueOf(TAG));
            }
            pipTransition.mFixedRotationState = 0;
        } else if (i == 1 && zHasFlexibleInSeamlessDisplayChangeTransition) {
            LogUtil.d(TAG, "startAnimation() should start with clear fixed rotation state while flexible seamless anim.");
            pipTransition.mFixedRotationState = 0;
        }
        int i2 = changeFindFixedRotationChange != null ? 2 : pipTransition.mFixedRotationState;
        pipTransition.mFixedRotationState = i2;
        pipTransition.mEndFixedRotation = i2 == 2 ? changeFindFixedRotationChange.getEndFixedRotation() : -1;
        int type = transitionInfo.getType();
        if (!iBinder.equals(pipTransition.mExitTransition) && !iBinder.equals(pipTransition.mMoveToBackTransition) && !iBinder.equals(pipTransition.mCleanupTransition)) {
            if (iBinder == pipTransition.mRequestedEnterTransition) {
                pipTransition.mRequestedEnterTransition = null;
                pipTransition.mRequestedEnterTask = null;
            }
            if (changeFindCurrentPipTaskChange != null && changeFindCurrentPipTaskChange.getTaskInfo().getWindowingMode() != 2) {
                pipTransition.resetPrevPip(changeFindCurrentPipTaskChange, transaction);
            }
            if (!pipTransition.isEnteringPip(transitionInfo)) {
                if (changeFindCurrentPipTaskChange != null) {
                    pipTransition.updatePipForUnhandledTransition(changeFindCurrentPipTaskChange, transaction, transaction2, zHasFlexibleInSeamlessDisplayChangeTransition);
                }
                if (pipTransition.isCurrentPipActivityClosed(transitionInfo)) {
                    pipTransition.mPipBoundsState.setLastPipComponentName(null);
                }
                return false;
            }
            if (pipTransition.mCleanupTransition == null || !TransitionUtil.hasDisplayChange(transitionInfo)) {
                if (!pipTransition.mPipTransitionState.isInPip()) {
                    LogUtil.d(TAG, "startAnimation: PipTransitionState is not In-Pip, but mCleanupTransition is null, handle as EnterPip!");
                }
                if (pipTransition.handleEnteringPipWithDisplayChange(iBinder, transitionInfo, transaction, transaction2, transitionFinishCallback, zHasFlexibleInSeamlessDisplayChangeTransition)) {
                    return true;
                }
                pipTransition.startEnterAnimation(transitionInfo, transaction, transaction2, transitionFinishCallback);
                return true;
            }
            TransitionInfo.Change pipChange = getPipChange(transitionInfo);
            if (pipChange != null) {
                pipTransition.updatePipForUnhandledTransition(pipChange, transaction, transaction2);
            }
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -535753279885985137L, 0L, String.valueOf(TAG));
            }
            return false;
        }
        pipTransition.mExitDestinationBounds.setEmpty();
        pipTransition.mExitTransition = null;
        pipTransition.mMoveToBackTransition = null;
        pipTransition.mCleanupTransition = null;
        pipTransition.mHasFadeOut = false;
        if (pipTransition.mFinishCallback != null) {
            pipTransition.callFinishCallback(null);
            pipTransition.mFinishTransaction = null;
            a$$ExternalSyntheticBUOutline0.m("Previous callback not called, aborting exit PIP.");
            return false;
        }
        ActivityManager.RunningTaskInfo taskInfo = changeFindCurrentPipTaskChange != null ? changeFindCurrentPipTaskChange.getTaskInfo() : pipTransition.mPipOrganizer.getTaskInfo();
        if (taskInfo == null) {
            a$$ExternalSyntheticBUOutline0.m("Cannot find the pip task for exit-pip transition.");
            return false;
        }
        if (type != 1 && type != 4) {
            if (type != 1019) {
                switch (type) {
                    case 1001:
                        pipTransition.startExitAnimation(transitionInfo, transaction, transaction2, transitionFinishCallback, taskInfo, changeFindCurrentPipTaskChange);
                        break;
                    case 1002:
                        pipTransition.startExitToSplitAnimation(transitionInfo, transaction, transaction2, transitionFinishCallback, taskInfo);
                        pipTransition = this;
                        break;
                    case 1003:
                        runningTaskInfo = taskInfo;
                        transitionInfo2 = transitionInfo;
                        transaction3 = transaction;
                        transaction4 = transaction2;
                        transitionFinishCallback2 = transitionFinishCallback;
                        break;
                    default:
                        JsonUtil$$ExternalSyntheticBUOutline0.m(Transitions.transitTypeToString(type), "mExitTransition with unexpected transit type=");
                        return false;
                }
            } else {
                transaction.merge(transaction2);
                pipTransition.cleanupPipExitTransition(transaction, transitionFinishCallback);
            }
            pipTransition.mCurrentPipTaskToken = null;
            return true;
        }
        runningTaskInfo = taskInfo;
        transaction3 = transaction;
        transitionFinishCallback2 = transitionFinishCallback;
        transitionInfo2 = transitionInfo;
        transaction4 = transaction2;
        pipTransition.removePipImmediately(transitionInfo2, transaction3, transaction4, transitionFinishCallback2, runningTaskInfo);
        pipTransition.mCurrentPipTaskToken = null;
        return true;
    }

    @Override // com.android.wm.shell.pip.PipTransitionController
    public void startEnterAnimation(TransitionInfo.Change change, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        SurfaceControl surfaceControl;
        float f;
        int i;
        SurfaceControl.Transaction transaction3;
        PipAnimationController.PipTransitionAnimator animator;
        if (this.mFinishCallback != null) {
            callFinishCallback(null);
            this.mFinishTransaction = null;
            LogUtil.d(TAG, "Previous callback not called, aborting entering PIP.");
        }
        this.mCurrentPipTaskToken = change.getContainer();
        this.mHasFadeOut = false;
        this.mInUnhandledTransition.set(false);
        this.mPipTransitionState.setTransitionState(3);
        this.mFinishCallback = transitionFinishCallback;
        this.mFinishTransaction = transaction2;
        ActivityManager.RunningTaskInfo taskInfo = change.getTaskInfo();
        SurfaceControl leash = change.getLeash();
        int startRotation = change.getStartRotation();
        if (this.mFixedRotationState != 2) {
            int endFixedRotation = change.getEndFixedRotation();
            this.mEndFixedRotation = endFixedRotation;
            this.mFixedRotationState = endFixedRotation != -1 ? 2 : this.mFixedRotationState;
        }
        int endRotation = this.mFixedRotationState == 2 ? this.mEndFixedRotation : change.getEndRotation();
        setBoundsStateForEntry(taskInfo.topActivity, taskInfo.pictureInPictureParams, taskInfo.topActivityInfo);
        if (this.mPipOrganizer.shouldAttachMenuEarly()) {
            this.mPipMenuController.attach(leash);
        }
        this.mPipBoundsState.mayUseCachedLauncherShelfHeight();
        Rect entryDestinationBounds = this.mPipBoundsAlgorithm.getEntryDestinationBounds();
        Rect startAbsBounds = change.getStartAbsBounds();
        String str = TAG;
        LogUtil.d(str, "startEnterAnimation: destinationBounds=" + entryDestinationBounds + ", currentBounds =" + startAbsBounds);
        Rect rect = taskInfo.topActivityMainWindowFrame;
        if (rect == null) {
            rect = startAbsBounds;
        }
        Rect rect2 = new Rect(rect);
        rect2.offset(-startAbsBounds.left, -startAbsBounds.top);
        int iDeltaRotation = RotationUtils.deltaRotation(startRotation, endRotation);
        Rect rectTakeSwipeSourceRectHint = this.mPipOrganizer.takeSwipeSourceRectHint();
        if (rectTakeSwipeSourceRectHint == null) {
            rectTakeSwipeSourceRectHint = PipBoundsAlgorithm.getValidSourceHintRect(taskInfo.pictureInPictureParams, startAbsBounds, entryDestinationBounds);
        }
        Rect rect3 = rectTakeSwipeSourceRectHint;
        if (iDeltaRotation != 0 && endRotation != this.mPipDisplayLayoutState.getRotation()) {
            computeEnterPipRotatedBounds(iDeltaRotation, startRotation, endRotation, taskInfo, entryDestinationBounds, rect3);
        }
        if (!this.mPipOrganizer.shouldAttachMenuEarly()) {
            this.mPipMenuController.attach(leash);
        }
        ComponentName componentName = taskInfo.topActivity;
        boolean z = componentName != null && QQLIVE_VLIVE.equals(componentName.flattenToShortString());
        PictureInPictureParams pictureInPictureParams = taskInfo.pictureInPictureParams;
        if (pictureInPictureParams != null && ((pictureInPictureParams.isAutoEnterEnabled() || z) && this.mPipTransitionState.getInSwipePipToHomeTransition())) {
            handleSwipePipToHomeTransition(transaction, transaction2, leash, rect3, entryDestinationBounds, taskInfo);
            if (this.mEnterAnimationType == 1) {
                setEnterAnimationType(0);
                return;
            }
            return;
        }
        this.mPipTransitionState.setInSwipePipToHomeTransition(false);
        int i2 = this.mEnterAnimationType;
        if (i2 == 1) {
            transaction.setAlpha(leash, 0.0f);
        } else {
            transaction.setAlpha(leash, 1.0f);
        }
        transaction.apply();
        int i3 = this.mEnterExitAnimationDuration;
        if (i2 == 0) {
            PipAnimationController.PipTransitionAnimator animator2 = this.mPipAnimationController.getAnimator(taskInfo, leash, startAbsBounds, startAbsBounds, entryDestinationBounds, rect3, 2, 0.0f, iDeltaRotation, false);
            if (rect3 == null) {
                ActivityInfo activityInfo = taskInfo.topActivityInfo;
                if (activityInfo == null || this.mFixedRotationState == 2) {
                    rect2 = rect2;
                    if (ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[3]) {
                        ProtoLogImpl_938057023.w(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, -5093325440467976417L, 0L, String.valueOf(str));
                    }
                    animator2.setColorContentOverlay(this.mContext);
                } else {
                    rect2 = rect2;
                    animator2.setAppIconContentOverlay(this.mContext, rect2, entryDestinationBounds, activityInfo, this.mPipBoundsState.getLauncherState().getAppIconSizePx());
                }
            } else {
                rect2 = rect2;
                TaskSnapshot taskSnapshot = PipUtils.getTaskSnapshot(taskInfo.launchIntoPipHostTaskId, false);
                if (taskSnapshot != null) {
                    animator2.setSnapshotContentOverlay(taskSnapshot, rect3);
                }
            }
            transaction3 = transaction2;
            surfaceControl = leash;
            animator = animator2;
            f = 1.0f;
            i = 2;
        } else {
            if (i2 != 1) {
                a$$ExternalSyntheticBUOutline0.m(ListPopupWindow$$ExternalSyntheticOutline0.m(i2, "Unrecognized animation type: "));
                return;
            }
            boolean z2 = (iDeltaRotation != 0 && this.mFixedRotationState == 1) || this.mShouldFadeInAfterOnFinishResize;
            this.mShouldFadeInAfterOnFinishResize = true;
            surfaceControl = leash;
            f = 1.0f;
            i = 2;
            transaction3 = transaction2;
            animator = this.mPipAnimationController.getAnimator(taskInfo, surfaceControl, entryDestinationBounds, 0.0f, z2 ? 0.0f : 1.0f);
            i3 = z2 ? 0 : i3;
            this.mSurfaceTransactionHelper.cropAndPosition(transaction3, surfaceControl, entryDestinationBounds).round(transaction3, surfaceControl, true);
            setEnterAnimationType(0);
        }
        this.mPipOrganizer.setContentOverlay(animator.getContentOverlayLeash(), rect2);
        animator.setTransitionDirection(i).setPipAnimationCallback(this.mPipAnimationCallback).setDuration(i3);
        if (iDeltaRotation != 0 && this.mFixedRotationState == i) {
            animator.setDestinationBounds(this.mPipBoundsAlgorithm.getEntryDestinationBounds());
        }
        animator.setPipTransactionHandler(this.mTransactionConsumer).applySurfaceControlTransaction(surfaceControl, transaction3, f);
        animator.setPipTransactionHandler(this.mPipOrganizer.getPipTransactionHandler()).start();
    }

    @Override // com.android.wm.shell.pip.PipTransitionController
    public void startExitTransition(int i, WindowContainerTransaction windowContainerTransaction, Rect rect) {
        if (rect != null) {
            this.mExitDestinationBounds.set(rect);
        }
        PipAnimationController.PipTransitionAnimator currentAnimator = this.mPipAnimationController.getCurrentAnimator();
        if (currentAnimator != null && currentAnimator.isRunning()) {
            currentAnimator.cancel();
        }
        this.mExitTransition = this.mTransitions.startTransition(i, windowContainerTransaction, this);
    }

    @Override // com.android.wm.shell.pip.PipTransitionController
    public boolean syncPipSurfaceState(TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2) {
        TransitionInfo.Change changeFindCurrentPipTaskChange = findCurrentPipTaskChange(transitionInfo);
        if (changeFindCurrentPipTaskChange == null) {
            return false;
        }
        updatePipForUnhandledTransition(changeFindCurrentPipTaskChange, transaction, transaction2);
        return true;
    }

    @Override // com.android.wm.shell.pip.PipTransitionController
    public void end() {
        end(null);
    }

    private boolean isEnteringPip(TransitionInfo transitionInfo) {
        for (int iM = DefaultTransitionHelper$$ExternalSyntheticOutline0.m(transitionInfo, 1); iM >= 0; iM--) {
            if (isEnteringPip((TransitionInfo.Change) transitionInfo.getChanges().get(iM), transitionInfo.getType())) {
                return true;
            }
        }
        return false;
    }

    private void updatePipForUnhandledTransition(TransitionInfo.Change change, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2) {
        updatePipForUnhandledTransition(change, transaction, transaction2, false);
    }

    private void startEnterAnimation(TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        TransitionInfo.Change pipChange = getPipChange(transitionInfo);
        if (pipChange != null) {
            for (int iM = DefaultTransitionHelper$$ExternalSyntheticOutline0.m(transitionInfo, 1); iM >= 0; iM--) {
                TransitionInfo.Change change = (TransitionInfo.Change) transitionInfo.getChanges().get(iM);
                if (change != pipChange) {
                    if (TransitionUtil.isOpeningType(change.getMode())) {
                        SurfaceControl leash = change.getLeash();
                        transaction.show(leash).setAlpha(leash, 1.0f);
                    } else if (TransitionUtil.isClosingType(change.getMode())) {
                        transaction.hide(change.getLeash());
                    }
                    Bundle flexibleTaskBundleFromChange = FlexibleTaskTransitionUtils.getFlexibleTaskBundleFromChange(change);
                    if (FlexibleTaskTransitionUtils.isFlexibleTask(flexibleTaskBundleFromChange)) {
                        FlexibleTaskTransitionHandler.modifyLeashScale(transitionInfo, transaction, change, FlexibleTaskTransitionUtils.getFlexibleTaskScale(flexibleTaskBundleFromChange));
                        LogUtil.d(TAG, "Modify flexible task leash scale while start PiP animation");
                    }
                }
            }
            startEnterAnimation(pipChange, transaction, transaction2, transitionFinishCallback);
            return;
        }
        Path$$ExternalSyntheticBUOutline0.m$1("Trying to start PiP animation without a pipparticipant");
    }
}
