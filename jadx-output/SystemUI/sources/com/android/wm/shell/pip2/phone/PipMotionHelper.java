package com.android.wm.shell.pip2.phone;

import android.annotation.NonNull;
import android.annotation.Nullable;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.Debug;
import android.util.ArrayMap;
import android.util.Log;
import android.view.SurfaceControl;
import com.android.internal.protolog.ProtoLogImpl_938057023;
import com.android.internal.util.Preconditions;
import com.android.systemui.media.controls.domain.resume.MediaResumeListener$getResumeAction$1$$ExternalSyntheticOutline0;
import com.android.wm.shell.R;
import com.android.wm.shell.animation.FloatProperties;
import com.android.wm.shell.common.FloatingContentCoordinator;
import com.android.wm.shell.common.pip.PipAppOpsListener;
import com.android.wm.shell.common.pip.PipBoundsState;
import com.android.wm.shell.common.pip.PipDesktopState;
import com.android.wm.shell.common.pip.PipDisplayLayoutState;
import com.android.wm.shell.common.pip.PipPerfHintController;
import com.android.wm.shell.common.pip.PipSnapAlgorithm;
import com.android.wm.shell.common.pip.PipUiEventLogger;
import com.android.wm.shell.common.pip.PipUtils;
import com.android.wm.shell.pip2.PipSurfaceTransactionHelper;
import com.android.wm.shell.pip2.animation.PipResizeAnimator;
import com.android.wm.shell.pip2.phone.PipTransitionState;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.animation.PhysicsAnimator;
import com.android.wm.shell.shared.magnetictarget.MagnetizedObject;
import com.oplus.flexibletask.utils.FlexibleUtils;
import com.oplus.pip.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.Optional;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class PipMotionHelper implements PipAppOpsListener.Callback, FloatingContentCoordinator.FloatingContent, PipTransitionState.PipTransitionStateChangedListener, PipDisplayLayoutState.DisplayIdListener {
    private static final String ANIMATING_BOUNDS_CHANGE = "animating_bounds_change";
    private static final boolean DEBUG = true;
    private static final float DEFAULT_FRICTION = 1.9f;
    private static final float DISMISS_CIRCLE_PERCENT = 0.85f;
    private static final int EXPAND_STACK_TO_MENU_DURATION = 250;
    private static final String FLING_BOUNDS_CHANGE = "fling_bounds_change";
    private static final int LEAVE_PIP_DURATION = 300;
    private static final int SHIFT_DURATION = 300;
    private static final int SHRINK_STACK_FROM_MENU_DURATION = 250;
    private static final String TAG = "PipMotionHelper";
    private static final int UNSTASH_DURATION = 250;
    private Context mContext;
    private PhysicsAnimator.FlingConfig mFlingConfigX;
    private PhysicsAnimator.FlingConfig mFlingConfigY;
    private FloatingContentCoordinator mFloatingContentCoordinator;
    private MagnetizedObject<Rect> mMagnetizedPip;
    private final PhonePipMenuController mMenuController;

    @NonNull
    private final PipBoundsState mPipBoundsState;
    private final PipDesktopState mPipDesktopState;

    @NonNull
    private final PipDisplayLayoutState mPipDisplayLayoutState;

    @Nullable
    private PipPerfHintController.PipHighPerfSession mPipHighPerfSession;

    @NonNull
    private final PipInteractionHandler mPipInteractionHandler;

    @Nullable
    private final PipPerfHintController mPipPerfHintController;

    @NonNull
    private final PipScheduler mPipScheduler;

    @NonNull
    private final PipTransitionState mPipTransitionState;

    @NonNull
    private final PipUiEventLogger mPipUiEventLogger;
    private Runnable mPostPipTransitionCallback;
    private final PhysicsAnimator.UpdateListener<Rect> mResizePipUpdateListener;
    private final PipSnapAlgorithm mSnapAlgorithm;
    private PhysicsAnimator.FlingConfig mStashConfigX;

    @NonNull
    private final PipSurfaceTransactionHelper mSurfaceTransactionHelper;
    private PhysicsAnimator<Rect> mTemporaryBoundsPhysicsAnimator;
    private final Rect mFloatingAllowedArea = new Rect();
    private final PhysicsAnimator.SpringConfig mSpringConfig = new PhysicsAnimator.SpringConfig(300.0f, 0.75f);
    private final PhysicsAnimator.SpringConfig mAnimateToDismissSpringConfig = new PhysicsAnimator.SpringConfig(1500.0f, 1.0f);
    private final PhysicsAnimator.SpringConfig mCatchUpSpringConfig = new PhysicsAnimator.SpringConfig(5000.0f, 1.0f);
    private final PhysicsAnimator.SpringConfig mConflictResolutionSpringConfig = new PhysicsAnimator.SpringConfig(200.0f, 1.0f);
    private boolean mSpringingToTouch = false;
    private boolean mDismissalPending = false;
    private boolean mDismissFrameRateBoosted = false;
    private boolean mWaitingForFlingTransition = false;
    private boolean mWaitingToPlayBoundsChangeTransition = false;
    private boolean mWaitingForResizeGestureTransition = false;

    public PipMotionHelper(Context context, @NonNull PipBoundsState pipBoundsState, PhonePipMenuController phonePipMenuController, PipSnapAlgorithm pipSnapAlgorithm, FloatingContentCoordinator floatingContentCoordinator, PipScheduler pipScheduler, Optional<PipPerfHintController> optional, PipTransitionState pipTransitionState, PipSurfaceTransactionHelper pipSurfaceTransactionHelper, PipDesktopState pipDesktopState, PipUiEventLogger pipUiEventLogger, PipDisplayLayoutState pipDisplayLayoutState, PipInteractionHandler pipInteractionHandler) {
        this.mContext = context;
        this.mPipBoundsState = pipBoundsState;
        this.mPipScheduler = pipScheduler;
        this.mMenuController = phonePipMenuController;
        this.mSnapAlgorithm = pipSnapAlgorithm;
        this.mFloatingContentCoordinator = floatingContentCoordinator;
        this.mPipPerfHintController = optional.orElse(null);
        PipMotionHelper$$ExternalSyntheticLambda0 pipMotionHelper$$ExternalSyntheticLambda0 = new PipMotionHelper$$ExternalSyntheticLambda0();
        pipMotionHelper$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mResizePipUpdateListener = pipMotionHelper$$ExternalSyntheticLambda0;
        this.mPipTransitionState = pipTransitionState;
        pipTransitionState.addPipTransitionStateChangedListener(this);
        this.mPipUiEventLogger = pipUiEventLogger;
        this.mSurfaceTransactionHelper = pipSurfaceTransactionHelper;
        this.mPipDesktopState = pipDesktopState;
        this.mPipDisplayLayoutState = pipDisplayLayoutState;
        pipDisplayLayoutState.addDisplayIdListener(this);
        this.mPipInteractionHandler = pipInteractionHandler;
    }

    private void cancelPhysicsAnimation() {
        this.mTemporaryBoundsPhysicsAnimator.cancel();
        this.mPipBoundsState.getMotionBoundsState().onPhysicsAnimationEnded();
        this.mSpringingToTouch = false;
    }

    private void cleanUpHighPerfSessionMaybe() {
        PipPerfHintController.PipHighPerfSession pipHighPerfSession = this.mPipHighPerfSession;
        if (pipHighPerfSession != null) {
            pipHighPerfSession.close();
            this.mPipHighPerfSession = null;
        }
    }

    private void ensureBoundsInMotionHasSize() {
        Rect boundsInMotion = this.mPipBoundsState.getMotionBoundsState().getBoundsInMotion();
        if (boundsInMotion.width() <= 0 || boundsInMotion.height() <= 0) {
            Rect bounds = getBounds();
            if (bounds.width() <= 0 || bounds.height() <= 0) {
                return;
            }
            Rect rect = new Rect(bounds);
            int i = boundsInMotion.left;
            if (i != 0 || boundsInMotion.top != 0) {
                rect.offsetTo(i, boundsInMotion.top);
            }
            LogUtil.logD(TAG, "Restore zero-size motion bounds " + boundsInMotion + " -> " + rect);
            this.mPipBoundsState.getMotionBoundsState().setBoundsInMotion(rect);
        }
    }

    private void expandLeavePip(boolean z, boolean z2) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -1829929289040119313L, 12L, TAG, Boolean.valueOf(z), String.valueOf(Debug.getCallers(5, "    ")));
        }
        cancelPhysicsAnimation();
        this.mMenuController.hideMenu(0, false);
        boolean zIsContentPip = PipUtils.isContentPip(this.mPipTransitionState.getPipTaskInfo());
        PipScheduler pipScheduler = this.mPipScheduler;
        if (zIsContentPip) {
            pipScheduler.scheduleRemovePip(true);
        } else {
            pipScheduler.scheduleExitPipViaExpand(true, this.mPipDisplayLayoutState.getDisplayId());
        }
    }

    private Rect getBounds() {
        return this.mPipBoundsState.getBounds();
    }

    private void handleFlingTransition(SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Rect rect) {
        SurfaceControl pinnedTaskLeash = this.mPipTransitionState.getPinnedTaskLeash();
        transaction.merge(transaction2);
        if (PipBoundsState.isOversizedPipBounds(rect, this.mPipBoundsState.getDisplayBounds())) {
            LogUtil.logD(TAG, "Reject oversized fling dest " + rect + ", keep " + this.mPipBoundsState.getBounds());
            rect = new Rect(this.mPipBoundsState.getBounds());
            transaction.setWindowCrop(pinnedTaskLeash, rect.width(), rect.height());
        }
        transaction.setPosition(pinnedTaskLeash, rect.left, rect.top);
        this.mSurfaceTransactionHelper.round(transaction, pinnedTaskLeash, true);
        this.mSurfaceTransactionHelper.shadow(transaction, pinnedTaskLeash, true);
        transaction.apply();
        settlePipBoundsAfterPhysicsAnimation(false);
        cleanUpHighPerfSessionMaybe();
        this.mPipScheduler.scheduleFinishPipBoundsChange(rect);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$animateDismiss$2() {
        dismissPip(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$moveToBounds$1(Rect rect) {
        resizeAndAnimatePipUnchecked(rect, 300);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(Rect rect, ArrayMap arrayMap) {
        if (this.mPipBoundsState.getMotionBoundsState().isInMotion()) {
            this.mPipScheduler.scheduleUserResizePip(this.mPipBoundsState.getMotionBoundsState().getBoundsInMotion());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$settlePipBoundsAfterFling$3() {
        int i = this.mPipBoundsState.getMovementBounds().bottom - this.mPipBoundsState.getBounds().top;
        if (i < 0) {
            animateToOffset(this.mPipBoundsState.getBounds(), i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startResizeAnimation$4(Rect rect) {
        this.mPipBoundsState.getMotionBoundsState().setBoundsInMotion(rect);
        settlePipBoundsAfterPhysicsAnimation(false);
        cleanUpHighPerfSessionMaybe();
        this.mPipScheduler.scheduleFinishPipBoundsChange(rect);
    }

    private void movetoTarget(float f, float f2, @Nullable Runnable runnable, boolean z) {
        this.mSpringingToTouch = false;
        if (f == 0.0f) {
            f = this.mPipBoundsState.getMotionBoundsState().getBoundsInMotion().centerX() < this.mPipBoundsState.getDisplayBounds().centerX() ? -0.001f : 0.001f;
        }
        float f3 = f;
        Rect boundsInMotion = this.mPipBoundsState.getMotionBoundsState().getBoundsInMotion();
        boolean z2 = !this.mPipDesktopState.isFreeFloatingPipEnabled() || boundsInMotion.left < 0 || boundsInMotion.right > this.mPipBoundsState.getDisplayBounds().right;
        this.mTemporaryBoundsPhysicsAnimator.spring(FloatProperties.RECT_WIDTH, getBounds().width(), this.mSpringConfig).spring(FloatProperties.RECT_HEIGHT, getBounds().height(), this.mSpringConfig).flingThenSpring(FloatProperties.RECT_X, f3, z ? this.mStashConfigX : this.mFlingConfigX, this.mSpringConfig, z2).flingThenSpring(FloatProperties.RECT_Y, f2, this.mFlingConfigY, this.mSpringConfig);
        Rect rectStableInsets = this.mPipBoundsState.getDisplayLayout().stableInsets();
        PipBoundsState pipBoundsState = this.mPipBoundsState;
        float stashOffset = z ? (pipBoundsState.getStashOffset() - this.mPipBoundsState.getBounds().width()) + rectStableInsets.left : pipBoundsState.getMovementBounds().left;
        PipBoundsState pipBoundsState2 = this.mPipBoundsState;
        float stashOffset2 = z ? (pipBoundsState2.getDisplayBounds().right - this.mPipBoundsState.getStashOffset()) - rectStableInsets.right : pipBoundsState2.getMovementBounds().right;
        if (!z2) {
            stashOffset = boundsInMotion.left;
        } else if (f3 >= 0.0f) {
            stashOffset = stashOffset2;
        }
        startBoundsAnimator(stashOffset, PhysicsAnimator.estimateFlingEndValue(this.mPipBoundsState.getMotionBoundsState().getBoundsInMotion().top, f2, this.mFlingConfigY), runnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onBoundsPhysicsAnimationEnd() {
        if (this.mDismissalPending || this.mSpringingToTouch || this.mMagnetizedPip.getObjectStuckToTarget()) {
            settlePipBoundsAfterPhysicsAnimation(true);
            cleanUpHighPerfSessionMaybe();
        } else {
            ensureBoundsInMotionHasSize();
            setAnimatingToBounds(this.mPipBoundsState.getMotionBoundsState().getBoundsInMotion());
            this.mPipTransitionState.lambda$postState$0(5, MediaResumeListener$getResumeAction$1$$ExternalSyntheticOutline0.m(FLING_BOUNDS_CHANGE, true));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onBoundsPhysicsEndOrCancel() {
        this.mPipInteractionHandler.end();
        FlexibleUtils.setSystemUIThreadUx(false);
        FlexibleUtils.setFrameRateIfNeed(this.mPipTransitionState.getPinnedTaskLeash(), false);
        this.mDismissFrameRateBoosted = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onHighPerfSessionTimeout(PipPerfHintController.PipHighPerfSession pipHighPerfSession) {
    }

    private void rebuildFlingConfigs() {
        this.mFlingConfigX = new PhysicsAnimator.FlingConfig(DEFAULT_FRICTION, this.mPipBoundsState.getMovementBounds().left, this.mPipBoundsState.getMovementBounds().right);
        this.mFlingConfigY = new PhysicsAnimator.FlingConfig(DEFAULT_FRICTION, this.mPipBoundsState.getMovementBounds().top, this.mPipBoundsState.getMovementBounds().bottom);
        Rect rectStableInsets = this.mPipBoundsState.getDisplayLayout().stableInsets();
        this.mStashConfigX = new PhysicsAnimator.FlingConfig(DEFAULT_FRICTION, (this.mPipBoundsState.getStashOffset() - this.mPipBoundsState.getBounds().width()) + rectStableInsets.left, (this.mPipBoundsState.getDisplayBounds().right - this.mPipBoundsState.getStashOffset()) - rectStableInsets.right);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void releaseDismissFrameRateIfNeeded() {
        if (this.mDismissFrameRateBoosted) {
            this.mDismissFrameRateBoosted = false;
            FlexibleUtils.setFrameRateIfNeed(this.mPipTransitionState.getPinnedTaskLeash(), false);
        }
    }

    private void resizePipUnchecked(Rect rect) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 5907588920807603782L, 0L, TAG, String.valueOf(rect), String.valueOf(Debug.getCallers(5, "    ")));
        }
        if (rect.equals(getBounds())) {
            return;
        }
        this.mPipScheduler.scheduleAnimateResizePip(rect);
    }

    private void setAnimatingToBounds(Rect rect) {
        this.mPipBoundsState.getMotionBoundsState().setAnimatingToBounds(rect);
        this.mFloatingContentCoordinator.onContentMoved(this);
    }

    private void settlePipBoundsAfterFling() {
        PipTransitionState pipTransitionState = this.mPipTransitionState;
        PipMotionHelper$$ExternalSyntheticLambda2 pipMotionHelper$$ExternalSyntheticLambda2 = new PipMotionHelper$$ExternalSyntheticLambda2(0);
        pipMotionHelper$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        pipTransitionState.setOnIdlePipTransitionStateRunnable(pipMotionHelper$$ExternalSyntheticLambda2);
    }

    private void settlePipBoundsAfterPhysicsAnimation(boolean z) {
        if (!z && this.mPipBoundsState.getMotionBoundsState().isInMotion()) {
            this.mPipBoundsState.getMotionBoundsState().onAllAnimationsEnded();
        }
        this.mPipBoundsState.getMotionBoundsState().onPhysicsAnimationEnded();
        this.mSpringingToTouch = false;
        this.mDismissalPending = false;
    }

    private void startBoundsAnimator(float f, float f2, Runnable runnable) {
        if (!this.mSpringingToTouch) {
            cancelPhysicsAnimation();
        }
        int i = (int) f;
        int i2 = (int) f2;
        setAnimatingToBounds(new Rect(i, i2, getBounds().width() + i, getBounds().height() + i2));
        if (!this.mTemporaryBoundsPhysicsAnimator.isRunning()) {
            PipPerfHintController pipPerfHintController = this.mPipPerfHintController;
            if (pipPerfHintController != null) {
                PipMotionHelper$$ExternalSyntheticLambda4 pipMotionHelper$$ExternalSyntheticLambda4 = new PipMotionHelper$$ExternalSyntheticLambda4();
                pipMotionHelper$$ExternalSyntheticLambda4.f$0 = this;
                VarHandle.storeStoreFence();
                this.mPipHighPerfSession = pipPerfHintController.startSession(pipMotionHelper$$ExternalSyntheticLambda4, "startBoundsAnimator");
            }
            this.mPipInteractionHandler.begin(this.mPipTransitionState.getPinnedTaskLeash(), 7);
            int i3 = 1;
            FlexibleUtils.setSystemUIThreadUx(true);
            FlexibleUtils.setFrameRateIfNeed(this.mPipTransitionState.getPinnedTaskLeash(), true);
            PhysicsAnimator<Rect> physicsAnimator = this.mTemporaryBoundsPhysicsAnimator;
            int i4 = 2;
            if (runnable != null) {
                PhysicsAnimator<Rect> physicsAnimatorAddUpdateListener = physicsAnimator.addUpdateListener(this.mResizePipUpdateListener);
                PipMotionHelper$$ExternalSyntheticLambda2 pipMotionHelper$$ExternalSyntheticLambda2 = new PipMotionHelper$$ExternalSyntheticLambda2(i3);
                pipMotionHelper$$ExternalSyntheticLambda2.f$0 = this;
                VarHandle.storeStoreFence();
                PhysicsAnimator<Rect> physicsAnimatorWithEndActions = physicsAnimatorAddUpdateListener.withEndActions(pipMotionHelper$$ExternalSyntheticLambda2, runnable);
                PipMotionHelper$$ExternalSyntheticLambda2 pipMotionHelper$$ExternalSyntheticLambda22 = new PipMotionHelper$$ExternalSyntheticLambda2(i4);
                pipMotionHelper$$ExternalSyntheticLambda22.f$0 = this;
                VarHandle.storeStoreFence();
                physicsAnimatorWithEndActions.withEndOrCancelActions(pipMotionHelper$$ExternalSyntheticLambda22);
            } else {
                PhysicsAnimator<Rect> physicsAnimatorAddUpdateListener2 = physicsAnimator.addUpdateListener(this.mResizePipUpdateListener);
                PipMotionHelper$$ExternalSyntheticLambda2 pipMotionHelper$$ExternalSyntheticLambda23 = new PipMotionHelper$$ExternalSyntheticLambda2(i3);
                pipMotionHelper$$ExternalSyntheticLambda23.f$0 = this;
                VarHandle.storeStoreFence();
                PhysicsAnimator<Rect> physicsAnimatorWithEndActions2 = physicsAnimatorAddUpdateListener2.withEndActions(pipMotionHelper$$ExternalSyntheticLambda23);
                PipMotionHelper$$ExternalSyntheticLambda2 pipMotionHelper$$ExternalSyntheticLambda24 = new PipMotionHelper$$ExternalSyntheticLambda2(i4);
                pipMotionHelper$$ExternalSyntheticLambda24.f$0 = this;
                VarHandle.storeStoreFence();
                physicsAnimatorWithEndActions2.withEndOrCancelActions(pipMotionHelper$$ExternalSyntheticLambda24);
            }
        }
        this.mTemporaryBoundsPhysicsAnimator.start();
    }

    private void startResizeAnimation(SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Rect rect, int i) {
        SurfaceControl pinnedTaskLeash = this.mPipTransitionState.getPinnedTaskLeash();
        int i2 = 1;
        Preconditions.checkState(pinnedTaskLeash != null, "No leash cached by mPipTransitionState=" + this.mPipTransitionState);
        PipResizeAnimator pipResizeAnimator = new PipResizeAnimator(this.mContext, this.mSurfaceTransactionHelper, pinnedTaskLeash, transaction, transaction2, rect, this.mPipBoundsState.getBounds(), rect, i, 0.0f);
        PipMotionHelper$$ExternalSyntheticLambda1 pipMotionHelper$$ExternalSyntheticLambda1 = new PipMotionHelper$$ExternalSyntheticLambda1(i2);
        pipMotionHelper$$ExternalSyntheticLambda1.f$0 = this;
        pipMotionHelper$$ExternalSyntheticLambda1.f$1 = rect;
        VarHandle.storeStoreFence();
        pipResizeAnimator.setAnimationEndCallback(pipMotionHelper$$ExternalSyntheticLambda1);
        pipResizeAnimator.start();
    }

    private void stashEndActionIfNeeded() {
        if (!this.mPipTransitionState.isPipStateIdle()) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -1332670144671367758L, 0L, String.valueOf(this.mPipTransitionState));
                return;
            }
            return;
        }
        boolean zIsOversizedPipBounds = PipBoundsState.isOversizedPipBounds(this.mPipBoundsState.getBounds(), this.mPipBoundsState.getDisplayBounds());
        PipBoundsState pipBoundsState = this.mPipBoundsState;
        if (zIsOversizedPipBounds) {
            LogUtil.logD(TAG, "stashEndAction skipped for oversized bounds: " + pipBoundsState.getBounds());
        } else if (pipBoundsState.getBounds().right > this.mPipBoundsState.getDisplayBounds().width() || this.mPipBoundsState.getBounds().left < 0) {
            if (this.mPipBoundsState.getBounds().left < 0 && this.mPipBoundsState.getStashedState() != 1) {
                this.mPipBoundsState.setStashed(1);
                this.mPipUiEventLogger.log(PipUiEventLogger.PipUiEventEnum.PICTURE_IN_PICTURE_STASH_LEFT);
            } else if (this.mPipBoundsState.getBounds().left >= 0 && this.mPipBoundsState.getStashedState() != 2) {
                this.mPipBoundsState.setStashed(2);
                this.mPipUiEventLogger.log(PipUiEventLogger.PipUiEventEnum.PICTURE_IN_PICTURE_STASH_RIGHT);
            }
            this.mMenuController.hideMenu();
        }
    }

    public void animateDismiss() {
        FlexibleUtils.setFrameRateIfNeed(this.mPipTransitionState.getPinnedTaskLeash(), true);
        this.mDismissFrameRateBoosted = true;
        PhysicsAnimator<Rect> physicsAnimatorSpring = this.mTemporaryBoundsPhysicsAnimator.spring(FloatProperties.RECT_Y, getBounds().height() + this.mPipDisplayLayoutState.getDisplayBounds().bottom, 0.0f, this.mSpringConfig);
        PipMotionHelper$$ExternalSyntheticLambda2 pipMotionHelper$$ExternalSyntheticLambda2 = new PipMotionHelper$$ExternalSyntheticLambda2(3);
        pipMotionHelper$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        PhysicsAnimator<Rect> physicsAnimatorWithEndActions = physicsAnimatorSpring.withEndActions(pipMotionHelper$$ExternalSyntheticLambda2);
        PipMotionHelper$$ExternalSyntheticLambda2 pipMotionHelper$$ExternalSyntheticLambda22 = new PipMotionHelper$$ExternalSyntheticLambda2(4);
        pipMotionHelper$$ExternalSyntheticLambda22.f$0 = this;
        VarHandle.storeStoreFence();
        physicsAnimatorWithEndActions.withEndOrCancelActions(pipMotionHelper$$ExternalSyntheticLambda22);
        startBoundsAnimator(getBounds().left, getBounds().height() + getBounds().bottom);
        this.mDismissalPending = false;
    }

    public void animateIntoDismissTarget(MagnetizedObject.MagneticTarget magneticTarget, float f, float f2, boolean z, Function0 function0) {
        PointF centerOnScreen = magneticTarget.getCenterOnScreen();
        float dimensionPixelSize = this.mContext.getResources().getDimensionPixelSize(R.dimen.dismiss_circle_size) * 0.85f;
        float fWidth = dimensionPixelSize / (getBounds().width() / getBounds().height());
        float f3 = centerOnScreen.x - (dimensionPixelSize / 2.0f);
        float f4 = centerOnScreen.y - (fWidth / 2.0f);
        if (!this.mPipBoundsState.getMotionBoundsState().isInMotion()) {
            this.mPipBoundsState.getMotionBoundsState().setBoundsInMotion(getBounds());
        }
        this.mTemporaryBoundsPhysicsAnimator.spring(FloatProperties.RECT_X, f3, f, this.mAnimateToDismissSpringConfig).spring(FloatProperties.RECT_Y, f4, f2, this.mAnimateToDismissSpringConfig).spring(FloatProperties.RECT_WIDTH, dimensionPixelSize, this.mAnimateToDismissSpringConfig).spring(FloatProperties.RECT_HEIGHT, fWidth, this.mAnimateToDismissSpringConfig).withEndActions(function0);
        startBoundsAnimator(f3, f4);
    }

    public float animateToExpandedState(Rect rect, Rect rect2, Rect rect3, Runnable runnable) {
        float snapFraction = this.mSnapAlgorithm.getSnapFraction(new Rect(getBounds()), rect2);
        this.mSnapAlgorithm.applySnapFraction(rect, rect3, snapFraction);
        this.mPostPipTransitionCallback = runnable;
        resizeAndAnimatePipUnchecked(rect, 250);
        return snapFraction;
    }

    public void animateToOffset(Rect rect, int i) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 7591389492432943585L, 16L, TAG, String.valueOf(rect), Long.valueOf(i), String.valueOf(Debug.getCallers(5, "    ")));
        }
        if (i == 0) {
            return;
        }
        cancelPhysicsAnimation();
        Rect rect2 = new Rect(rect);
        rect2.offset(0, i);
        setAnimatingToBounds(rect2);
        Bundle bundle = new Bundle();
        bundle.putBoolean(ANIMATING_BOUNDS_CHANGE, true);
        bundle.putInt("animating_bounds_change_duration", 300);
        this.mPipTransitionState.lambda$postState$0(5, bundle);
    }

    public void animateToStashedClosestEdge() {
        Rect rect = new Rect();
        Rect rectStableInsets = this.mPipBoundsState.getDisplayLayout().stableInsets();
        int i = this.mPipBoundsState.getBounds().left == this.mPipBoundsState.getMovementBounds().left ? 1 : 2;
        PipBoundsState pipBoundsState = this.mPipBoundsState;
        float stashOffset = i == 1 ? (pipBoundsState.getStashOffset() - this.mPipBoundsState.getBounds().width()) + rectStableInsets.left : (pipBoundsState.getDisplayBounds().right - this.mPipBoundsState.getStashOffset()) - rectStableInsets.right;
        rect.set((int) stashOffset, this.mPipBoundsState.getBounds().top, (int) (stashOffset + this.mPipBoundsState.getBounds().width()), this.mPipBoundsState.getBounds().bottom);
        resizeAndAnimatePipUnchecked(rect, 250);
        this.mPipBoundsState.setStashed(i);
    }

    public void animateToUnStashedBounds(Rect rect) {
        resizeAndAnimatePipUnchecked(rect, 250);
    }

    public void animateToUnexpandedState(Rect rect, float f, Rect rect2, Rect rect3, boolean z) {
        if (f < 0.0f) {
            f = this.mSnapAlgorithm.getSnapFraction(new Rect(getBounds()), rect3, this.mPipBoundsState.getStashedState());
        }
        this.mSnapAlgorithm.applySnapFraction(rect, rect2, f, this.mPipBoundsState.getStashedState(), this.mPipBoundsState.getStashOffset(), this.mPipBoundsState.getDisplayBounds(), this.mPipBoundsState.getDisplayLayout().stableInsets());
        if (z) {
            movePip(rect);
        } else {
            resizeAndAnimatePipUnchecked(rect, 250);
        }
    }

    public void cancelPipDrag() {
        if (!this.mPipTransitionState.isPipStateIdle() || this.mDismissalPending || this.mMagnetizedPip.getObjectStuckToTarget()) {
            return;
        }
        Rect rect = new Rect(this.mPipBoundsState.getMotionBoundsState().getBoundsInMotion());
        if (rect.isEmpty()) {
            return;
        }
        cancelPhysicsAnimation();
        this.mPipBoundsState.getMotionBoundsState().setBoundsInMotion(rect);
        onBoundsPhysicsAnimationEnd();
        cleanUpHighPerfSessionMaybe();
    }

    public void dismissPip(boolean z) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 4256584831836567634L, 0L, TAG, String.valueOf(Debug.getCallers(5, "    ")));
        }
        cancelPhysicsAnimation();
        this.mMenuController.hideMenu(2, false);
        this.mPipScheduler.scheduleRemovePip(z);
    }

    public void expandIntoSplit() {
        expandLeavePip(false, true);
    }

    public void flingToSnapTarget(float f, float f2, @Nullable Runnable runnable) {
        movetoTarget(f, f2, runnable, false);
    }

    @Override // com.android.wm.shell.common.FloatingContentCoordinator.FloatingContent
    @NonNull
    public Rect getAllowedFloatingBoundsRegion() {
        return this.mFloatingAllowedArea;
    }

    @Override // com.android.wm.shell.common.FloatingContentCoordinator.FloatingContent
    @NonNull
    public Rect getFloatingBoundsOnScreen() {
        return !this.mPipBoundsState.getMotionBoundsState().getAnimatingToBounds().isEmpty() ? this.mPipBoundsState.getMotionBoundsState().getAnimatingToBounds() : getBounds();
    }

    public MagnetizedObject<Rect> getMagnetizedPip() {
        PipMotionHelper pipMotionHelper;
        if (this.mMagnetizedPip == null) {
            pipMotionHelper = this;
            MagnetizedObject<Rect> magnetizedObject = new MagnetizedObject<Rect>(pipMotionHelper, this.mContext, this.mPipBoundsState.getMotionBoundsState().getBoundsInMotion(), FloatProperties.RECT_X, FloatProperties.RECT_Y) { // from class: com.android.wm.shell.pip2.phone.PipMotionHelper.1
                @Override // com.android.wm.shell.shared.magnetictarget.MagnetizedObject
                public void getLocationOnScreen(@NonNull Rect rect, @NonNull int[] iArr) {
                    iArr[0] = rect.left;
                    iArr[1] = rect.top;
                }

                @Override // com.android.wm.shell.shared.magnetictarget.MagnetizedObject
                public float getHeight(@NonNull Rect rect) {
                    return rect.height();
                }

                @Override // com.android.wm.shell.shared.magnetictarget.MagnetizedObject
                public float getWidth(@NonNull Rect rect) {
                    return rect.width();
                }
            };
            pipMotionHelper.mMagnetizedPip = magnetizedObject;
            magnetizedObject.setFlingToTargetEnabled(false);
        } else {
            pipMotionHelper = this;
        }
        return pipMotionHelper.mMagnetizedPip;
    }

    public void init() {
        this.mTemporaryBoundsPhysicsAnimator = PhysicsAnimator.getInstance(this.mPipBoundsState.getMotionBoundsState().getBoundsInMotion());
    }

    public void movePip(Rect rect, boolean z, int i) {
        if (!z) {
            this.mFloatingContentCoordinator.onContentMoved(this);
        }
        if (this.mSpringingToTouch) {
            this.mTemporaryBoundsPhysicsAnimator.spring(FloatProperties.RECT_WIDTH, getBounds().width(), this.mCatchUpSpringConfig).spring(FloatProperties.RECT_HEIGHT, getBounds().height(), this.mCatchUpSpringConfig).spring(FloatProperties.RECT_X, rect.left, this.mCatchUpSpringConfig).spring(FloatProperties.RECT_Y, rect.top, this.mCatchUpSpringConfig);
            startBoundsAnimator(rect.left, rect.top);
            return;
        }
        cancelPhysicsAnimation();
        if (z) {
            this.mPipBoundsState.getMotionBoundsState().setBoundsInMotion(rect);
            this.mPipScheduler.scheduleUserResizePip(rect, i);
        } else {
            resizePipUnchecked(rect);
            this.mPipBoundsState.setBounds(rect);
        }
    }

    @Override // com.android.wm.shell.common.FloatingContentCoordinator.FloatingContent
    public void moveToBounds(@NonNull Rect rect) {
        PipTransitionState pipTransitionState = this.mPipTransitionState;
        PipMotionHelper$$ExternalSyntheticLambda1 pipMotionHelper$$ExternalSyntheticLambda1 = new PipMotionHelper$$ExternalSyntheticLambda1(0);
        pipMotionHelper$$ExternalSyntheticLambda1.f$0 = this;
        pipMotionHelper$$ExternalSyntheticLambda1.f$1 = rect;
        VarHandle.storeStoreFence();
        pipTransitionState.setOnIdlePipTransitionStateRunnable(pipMotionHelper$$ExternalSyntheticLambda1);
    }

    public void notifyDismissalPending() {
        this.mDismissalPending = true;
    }

    @Override // com.android.wm.shell.common.pip.PipDisplayLayoutState.DisplayIdListener
    public void onDisplayIdChanged(@NonNull Context context) {
        this.mContext = context;
    }

    public void onMovementBoundsChanged() {
        rebuildFlingConfigs();
        this.mFloatingAllowedArea.set(this.mPipBoundsState.getMovementBounds());
        Rect rect = this.mFloatingAllowedArea;
        rect.right = getBounds().width() + rect.right;
        Rect rect2 = this.mFloatingAllowedArea;
        rect2.bottom = getBounds().height() + rect2.bottom;
    }

    @Override // com.android.wm.shell.pip2.phone.PipTransitionState.PipTransitionStateChangedListener
    public void onPipTransitionStateChanged(int i, int i2, @Nullable Bundle bundle) {
        if (i2 == 5) {
            this.mWaitingForFlingTransition = bundle.getBoolean(FLING_BOUNDS_CHANGE);
            this.mWaitingToPlayBoundsChangeTransition = bundle.getBoolean(ANIMATING_BOUNDS_CHANGE);
            this.mWaitingForResizeGestureTransition = bundle.getBoolean("resize_bounds_change");
            if (this.mWaitingForFlingTransition || this.mWaitingToPlayBoundsChangeTransition) {
                if (!this.mPipBoundsState.getBounds().equals(this.mPipBoundsState.getMotionBoundsState().getBoundsInMotion())) {
                    this.mPipScheduler.scheduleAnimateResizePip(this.mPipBoundsState.getMotionBoundsState().getAnimatingToBounds(), this.mWaitingToPlayBoundsChangeTransition, bundle.getInt("animating_bounds_change_duration", 0));
                    return;
                }
                settlePipBoundsAfterPhysicsAnimation(false);
                cleanUpHighPerfSessionMaybe();
                this.mPipTransitionState.postState(7);
                return;
            }
            return;
        }
        if (i2 != 6) {
            if (i2 == 7) {
                stashEndActionIfNeeded();
                settlePipBoundsAfterPhysicsAnimation(false);
                return;
            } else {
                if (i2 != 8) {
                    return;
                }
                cancelPhysicsAnimation();
                settlePipBoundsAfterPhysicsAnimation(false);
                return;
            }
        }
        SurfaceControl.Transaction transaction = (SurfaceControl.Transaction) bundle.getParcelable("pip_start_tx", SurfaceControl.Transaction.class);
        SurfaceControl.Transaction transaction2 = (SurfaceControl.Transaction) bundle.getParcelable("pip_finish_tx", SurfaceControl.Transaction.class);
        Rect rect = (Rect) bundle.getParcelable("pip_dest_bounds", Rect.class);
        int i3 = bundle.getInt("animating_bounds_change_duration", 0);
        if (this.mWaitingForFlingTransition) {
            this.mWaitingForFlingTransition = false;
            handleFlingTransition(transaction, transaction2, rect);
            settlePipBoundsAfterFling();
            return;
        }
        if (this.mWaitingToPlayBoundsChangeTransition) {
            this.mWaitingToPlayBoundsChangeTransition = false;
            startResizeAnimation(transaction, transaction2, rect, i3);
            return;
        }
        if (this.mWaitingForResizeGestureTransition) {
            this.mWaitingForResizeGestureTransition = false;
            return;
        }
        if (this.mPipTransitionState.isInPip()) {
            if (Build.IS_USERDEBUG) {
                Log.d(TAG, "startTx = " + transaction + ", finishTx = " + transaction2 + ", destinationBounds = " + rect + ", duration = " + i3);
            }
            transaction.merge(transaction2);
            transaction.apply();
            this.mPipScheduler.forceFinishTransition();
        }
    }

    public void resizeAndAnimatePipUnchecked(Rect rect, int i) {
        if (this.mPipBoundsState.getMotionBoundsState().isInMotion()) {
            return;
        }
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -5333663274883270121L, 16L, TAG, String.valueOf(rect), Long.valueOf(i), String.valueOf(Debug.getCallers(5, "    ")));
        }
        setAnimatingToBounds(rect);
        Bundle bundle = new Bundle();
        bundle.putBoolean(ANIMATING_BOUNDS_CHANGE, true);
        bundle.putInt("animating_bounds_change_duration", i);
        this.mPipTransitionState.lambda$postState$0(5, bundle);
    }

    public void setSpringingToTouch(boolean z) {
        this.mSpringingToTouch = z;
    }

    public void stashToEdge(float f, float f2, @Nullable Runnable runnable) {
        if (this.mPipBoundsState.getStashedState() == 0) {
            f2 = 0.0f;
        }
        movetoTarget(f, f2, runnable, true);
    }

    public void synchronizePinnedStackBounds() {
        cancelPhysicsAnimation();
        this.mPipBoundsState.getMotionBoundsState().onAllAnimationsEnded();
    }

    @Override // com.android.wm.shell.common.pip.PipAppOpsListener.Callback
    public void dismissPip() {
        dismissPip(true);
    }

    public void expandLeavePip(boolean z) {
        expandLeavePip(z, false);
    }

    public void movePip(Rect rect, int i) {
        movePip(rect, false, i);
    }

    public void movePip(Rect rect) {
        movePip(rect, false, this.mPipDisplayLayoutState.getDisplayId());
    }

    private void startBoundsAnimator(float f, float f2) {
        startBoundsAnimator(f, f2, null);
    }
}
