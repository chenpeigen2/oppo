package com.android.wm.shell.pip.phone;

import android.annotation.NonNull;
import android.annotation.Nullable;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Debug;
import android.util.ArrayMap;
import com.android.internal.protolog.ProtoLogImpl_938057023;
import com.android.wm.shell.R;
import com.android.wm.shell.animation.FloatProperties;
import com.android.wm.shell.common.FloatingContentCoordinator;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.pip.PipAppOpsListener;
import com.android.wm.shell.common.pip.PipBoundsState;
import com.android.wm.shell.common.pip.PipPerfHintController;
import com.android.wm.shell.common.pip.PipSnapAlgorithm;
import com.android.wm.shell.pip.PipTaskOrganizer;
import com.android.wm.shell.pip.PipTransitionController;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.animation.PhysicsAnimator;
import com.android.wm.shell.shared.annotations.ShellMainThread;
import com.android.wm.shell.shared.magnetictarget.MagnetizedObject;
import com.oplus.pip.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.Optional;
import java.util.function.Consumer;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class PipMotionHelper implements PipAppOpsListener.Callback, FloatingContentCoordinator.FloatingContent {
    private static final boolean DEBUG = LogUtil.DEBUG;
    private static final float DEFAULT_FRICTION = 1.9f;
    private static final float DISMISS_CIRCLE_PERCENT = 0.85f;
    private static final int EXPAND_STACK_TO_MENU_DURATION = 250;
    private static final int LEAVE_PIP_DURATION = 300;
    private static final int SHIFT_DURATION = 300;
    private static final int SHRINK_STACK_FROM_MENU_DURATION = 250;
    private static final String TAG = "PipMotionHelper";
    private static final int UNSTASH_DURATION = 250;
    private final Context mContext;
    private boolean mDismissalPending;
    private PhysicsAnimator.FlingConfig mFlingConfigX;
    private PhysicsAnimator.FlingConfig mFlingConfigY;
    private FloatingContentCoordinator mFloatingContentCoordinator;
    private MagnetizedObject<Rect> mMagnetizedPip;
    private PhonePipMenuController mMenuController;

    @NonNull
    private PipBoundsState mPipBoundsState;

    @Nullable
    private PipPerfHintController.PipHighPerfSession mPipHighPerfSession;

    @Nullable
    private final PipPerfHintController mPipPerfHintController;
    private final PipTaskOrganizer mPipTaskOrganizer;
    private final PipTransitionController.PipTransitionCallback mPipTransitionCallback;
    private Runnable mPostPipTransitionCallback;
    private final PhysicsAnimator.UpdateListener<Rect> mResizePipUpdateListener;
    private PipSnapAlgorithm mSnapAlgorithm;
    private boolean mSpringingToTouch;
    private PhysicsAnimator.FlingConfig mStashConfigX;
    private PhysicsAnimator<Rect> mTemporaryBoundsPhysicsAnimator;
    private final Consumer<Rect> mUpdateBoundsCallback;
    private final Rect mFloatingAllowedArea = new Rect();
    private final PhysicsAnimator.SpringConfig mSpringConfig = new PhysicsAnimator.SpringConfig(700.0f, 1.0f);
    private final PhysicsAnimator.SpringConfig mAnimateToDismissSpringConfig = new PhysicsAnimator.SpringConfig(1500.0f, 1.0f);
    private final PhysicsAnimator.SpringConfig mCatchUpSpringConfig = new PhysicsAnimator.SpringConfig(5000.0f, 1.0f);
    private final PhysicsAnimator.SpringConfig mConflictResolutionSpringConfig = new PhysicsAnimator.SpringConfig(200.0f, 1.0f);

    public PipMotionHelper(Context context, @ShellMainThread ShellExecutor shellExecutor, @NonNull PipBoundsState pipBoundsState, PipTaskOrganizer pipTaskOrganizer, PhonePipMenuController phonePipMenuController, PipSnapAlgorithm pipSnapAlgorithm, PipTransitionController pipTransitionController, FloatingContentCoordinator floatingContentCoordinator, Optional<PipPerfHintController> optional) {
        PipMotionHelper$$ExternalSyntheticLambda0 pipMotionHelper$$ExternalSyntheticLambda0 = new PipMotionHelper$$ExternalSyntheticLambda0(1);
        pipMotionHelper$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mUpdateBoundsCallback = pipMotionHelper$$ExternalSyntheticLambda0;
        this.mSpringingToTouch = false;
        this.mDismissalPending = false;
        PipTransitionController.PipTransitionCallback pipTransitionCallback = new PipTransitionController.PipTransitionCallback() { // from class: com.android.wm.shell.pip.phone.PipMotionHelper.1
            @Override // com.android.wm.shell.pip.PipTransitionController.PipTransitionCallback
            public void onPipTransitionCanceled(int i) {
            }

            @Override // com.android.wm.shell.pip.PipTransitionController.PipTransitionCallback
            public void onPipTransitionFinished(int i) {
                if (PipMotionHelper.this.mPostPipTransitionCallback != null) {
                    PipMotionHelper.this.mPostPipTransitionCallback.run();
                    PipMotionHelper.this.mPostPipTransitionCallback = null;
                }
            }

            @Override // com.android.wm.shell.pip.PipTransitionController.PipTransitionCallback
            public void onPipTransitionStarted(int i, Rect rect) {
            }
        };
        this.mPipTransitionCallback = pipTransitionCallback;
        this.mContext = context;
        this.mPipTaskOrganizer = pipTaskOrganizer;
        this.mPipBoundsState = pipBoundsState;
        this.mMenuController = phonePipMenuController;
        this.mSnapAlgorithm = pipSnapAlgorithm;
        this.mFloatingContentCoordinator = floatingContentCoordinator;
        this.mPipPerfHintController = optional.orElse(null);
        pipTransitionController.registerPipTransitionCallback(pipTransitionCallback, shellExecutor);
        PipMotionHelper$$ExternalSyntheticLambda3 pipMotionHelper$$ExternalSyntheticLambda3 = new PipMotionHelper$$ExternalSyntheticLambda3();
        pipMotionHelper$$ExternalSyntheticLambda3.f$0 = this;
        VarHandle.storeStoreFence();
        this.mResizePipUpdateListener = pipMotionHelper$$ExternalSyntheticLambda3;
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

    private void expandLeavePip(boolean z, boolean z2) {
        if (DEBUG && ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -4927834375055920906L, 12L, TAG, Boolean.valueOf(z), String.valueOf(Debug.getCallers(5, "    ")));
        }
        cancelPhysicsAnimation();
        this.mMenuController.hideMenu(0, false);
        this.mPipTaskOrganizer.exitPip(z ? 0 : 300, z2);
    }

    private Rect getBounds() {
        return this.mPipBoundsState.getBounds();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(Rect rect) {
        if (this.mPipBoundsState.getBounds().equals(rect)) {
            return;
        }
        this.mPipBoundsState.setBounds(rect);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$1(Rect rect, ArrayMap arrayMap) {
        if (this.mPipBoundsState.getMotionBoundsState().isInMotion()) {
            this.mPipTaskOrganizer.scheduleUserResizePip(getBounds(), this.mPipBoundsState.getMotionBoundsState().getBoundsInMotion(), null);
        }
    }

    private void movetoTarget(float f, float f2, @Nullable Runnable runnable, boolean z) {
        this.mSpringingToTouch = false;
        if (f == 0.0f) {
            f = this.mPipBoundsState.getMotionBoundsState().getBoundsInMotion().centerX() < this.mPipBoundsState.getDisplayBounds().centerX() ? -0.001f : 0.001f;
        }
        float f3 = f;
        this.mTemporaryBoundsPhysicsAnimator.spring(FloatProperties.RECT_WIDTH, getBounds().width(), this.mSpringConfig).spring(FloatProperties.RECT_HEIGHT, getBounds().height(), this.mSpringConfig).flingThenSpring(FloatProperties.RECT_X, f3, z ? this.mStashConfigX : this.mFlingConfigX, this.mSpringConfig, true).flingThenSpring(FloatProperties.RECT_Y, f2, this.mFlingConfigY, this.mSpringConfig);
        Rect rectStableInsets = this.mPipBoundsState.getDisplayLayout().stableInsets();
        PipBoundsState pipBoundsState = this.mPipBoundsState;
        float stashOffset = z ? (pipBoundsState.getStashOffset() - this.mPipBoundsState.getBounds().width()) + rectStableInsets.left : pipBoundsState.getMovementBounds().left;
        PipBoundsState pipBoundsState2 = this.mPipBoundsState;
        float stashOffset2 = z ? (pipBoundsState2.getDisplayBounds().right - this.mPipBoundsState.getStashOffset()) - rectStableInsets.right : pipBoundsState2.getMovementBounds().right;
        if (f3 >= 0.0f) {
            stashOffset = stashOffset2;
        }
        startBoundsAnimator(stashOffset, PhysicsAnimator.estimateFlingEndValue(this.mPipBoundsState.getMotionBoundsState().getBoundsInMotion().top, f2, this.mFlingConfigY), runnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onBoundsPhysicsAnimationEnd() {
        if (!this.mDismissalPending && !this.mSpringingToTouch && !this.mMagnetizedPip.getObjectStuckToTarget()) {
            PipBoundsState pipBoundsState = this.mPipBoundsState;
            pipBoundsState.setBounds(pipBoundsState.getMotionBoundsState().getBoundsInMotion());
            this.mFloatingContentCoordinator.onContentMoved(this);
            this.mPipBoundsState.getMotionBoundsState().onAllAnimationsEnded();
            if (!this.mDismissalPending) {
                this.mPipTaskOrganizer.scheduleFinishResizePip(getBounds());
            }
        }
        this.mPipBoundsState.getMotionBoundsState().onPhysicsAnimationEnded();
        this.mSpringingToTouch = false;
        this.mDismissalPending = false;
        cleanUpHighPerfSessionMaybe();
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

    private void resizeAndAnimatePipUnchecked(Rect rect, int i) {
        if (DEBUG && ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -5865376826954466523L, 16L, TAG, String.valueOf(rect), Long.valueOf(i), String.valueOf(Debug.getCallers(5, "    ")));
        }
        this.mPipTaskOrganizer.scheduleAnimateResizePip(rect, i, 8, null);
        this.mPipBoundsState.getMotionBoundsState().setAnimatingToBounds(rect);
    }

    private void resizePipUnchecked(Rect rect) {
        if (DEBUG && ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -8148763854361119707L, 0L, TAG, String.valueOf(rect), String.valueOf(Debug.getCallers(5, "    ")));
        }
        if (rect.equals(getBounds())) {
            return;
        }
        this.mPipTaskOrganizer.scheduleResizePip(rect, this.mUpdateBoundsCallback);
    }

    private void startBoundsAnimator(float f, float f2, Runnable runnable) {
        if (!this.mSpringingToTouch) {
            cancelPhysicsAnimation();
        }
        int i = (int) f;
        int i2 = (int) f2;
        this.mPipBoundsState.getMotionBoundsState().setAnimatingToBounds(new Rect(i, i2, getBounds().width() + i, getBounds().height() + i2));
        if (!this.mTemporaryBoundsPhysicsAnimator.isRunning()) {
            PipPerfHintController pipPerfHintController = this.mPipPerfHintController;
            int i3 = 0;
            if (pipPerfHintController != null) {
                PipMotionHelper$$ExternalSyntheticLambda0 pipMotionHelper$$ExternalSyntheticLambda0 = new PipMotionHelper$$ExternalSyntheticLambda0(i3);
                pipMotionHelper$$ExternalSyntheticLambda0.f$0 = this;
                VarHandle.storeStoreFence();
                this.mPipHighPerfSession = pipPerfHintController.startSession(pipMotionHelper$$ExternalSyntheticLambda0, "startBoundsAnimator");
            }
            PhysicsAnimator<Rect> physicsAnimator = this.mTemporaryBoundsPhysicsAnimator;
            if (runnable != null) {
                PhysicsAnimator<Rect> physicsAnimatorAddUpdateListener = physicsAnimator.addUpdateListener(this.mResizePipUpdateListener);
                PipMotionHelper$$ExternalSyntheticLambda1 pipMotionHelper$$ExternalSyntheticLambda1 = new PipMotionHelper$$ExternalSyntheticLambda1(i3);
                pipMotionHelper$$ExternalSyntheticLambda1.f$0 = this;
                VarHandle.storeStoreFence();
                physicsAnimatorAddUpdateListener.withEndActions(pipMotionHelper$$ExternalSyntheticLambda1, runnable);
            } else {
                PhysicsAnimator<Rect> physicsAnimatorAddUpdateListener2 = physicsAnimator.addUpdateListener(this.mResizePipUpdateListener);
                PipMotionHelper$$ExternalSyntheticLambda1 pipMotionHelper$$ExternalSyntheticLambda12 = new PipMotionHelper$$ExternalSyntheticLambda1(i3);
                pipMotionHelper$$ExternalSyntheticLambda12.f$0 = this;
                VarHandle.storeStoreFence();
                physicsAnimatorAddUpdateListener2.withEndActions(pipMotionHelper$$ExternalSyntheticLambda12);
            }
        }
        try {
            this.mTemporaryBoundsPhysicsAnimator.start();
        } catch (IndexOutOfBoundsException | UnsupportedOperationException unused) {
            LogUtil.d(TAG, "Final position of the spring is not equal to the value.");
        }
    }

    public void animateDismiss() {
        PhysicsAnimator<Rect> physicsAnimatorSpring = this.mTemporaryBoundsPhysicsAnimator.spring(FloatProperties.RECT_Y, (getBounds().height() * 2) + this.mPipBoundsState.getMovementBounds().bottom, 0.0f, this.mSpringConfig);
        PipMotionHelper$$ExternalSyntheticLambda1 pipMotionHelper$$ExternalSyntheticLambda1 = new PipMotionHelper$$ExternalSyntheticLambda1(1);
        pipMotionHelper$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        physicsAnimatorSpring.withEndActions(pipMotionHelper$$ExternalSyntheticLambda1);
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

    public void animateToBounds(Rect rect, PhysicsAnimator.SpringConfig springConfig) {
        if (!this.mTemporaryBoundsPhysicsAnimator.isRunning()) {
            this.mPipBoundsState.getMotionBoundsState().setBoundsInMotion(getBounds());
        }
        this.mTemporaryBoundsPhysicsAnimator.spring(FloatProperties.RECT_X, rect.left, springConfig).spring(FloatProperties.RECT_Y, rect.top, springConfig);
        startBoundsAnimator(rect.left, rect.top);
    }

    public float animateToExpandedState(Rect rect, Rect rect2, Rect rect3, Runnable runnable) {
        float snapFraction = this.mSnapAlgorithm.getSnapFraction(new Rect(getBounds()), rect2);
        this.mSnapAlgorithm.applySnapFraction(rect, rect3, snapFraction);
        this.mPostPipTransitionCallback = runnable;
        resizeAndAnimatePipUnchecked(rect, 250);
        return snapFraction;
    }

    public void animateToOffset(Rect rect, int i) {
        if (DEBUG && ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -2550852789582285154L, 16L, TAG, String.valueOf(rect), Long.valueOf(i), String.valueOf(Debug.getCallers(5, "    ")));
        }
        cancelPhysicsAnimation();
        this.mPipTaskOrganizer.scheduleOffsetPip(rect, i, 300, this.mUpdateBoundsCallback);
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

    @Override // com.android.wm.shell.common.pip.PipAppOpsListener.Callback
    public void dismissPip() {
        if (DEBUG && ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -6558744023433135048L, 0L, TAG, String.valueOf(Debug.getCallers(5, "    ")));
        }
        cancelPhysicsAnimation();
        this.mMenuController.hideMenu(2, false);
        this.mPipTaskOrganizer.removePip();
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
        return getBounds();
    }

    public MagnetizedObject<Rect> getMagnetizedPip() {
        PipMotionHelper pipMotionHelper;
        if (this.mMagnetizedPip == null) {
            pipMotionHelper = this;
            MagnetizedObject<Rect> magnetizedObject = new MagnetizedObject<Rect>(pipMotionHelper, this.mContext, this.mPipBoundsState.getMotionBoundsState().getBoundsInMotion(), FloatProperties.RECT_X, FloatProperties.RECT_Y) { // from class: com.android.wm.shell.pip.phone.PipMotionHelper.2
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

    public void movePip(Rect rect, boolean z) {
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
            this.mPipTaskOrganizer.scheduleUserResizePip(getBounds(), rect, null);
        } else {
            resizePipUnchecked(rect);
            this.mPipBoundsState.setBounds(rect);
        }
    }

    @Override // com.android.wm.shell.common.FloatingContentCoordinator.FloatingContent
    public void moveToBounds(@NonNull Rect rect) {
        animateToBounds(rect, this.mConflictResolutionSpringConfig);
    }

    public void notifyDismissalPending() {
        this.mDismissalPending = true;
    }

    public void onMovementBoundsChanged() {
        rebuildFlingConfigs();
        this.mFloatingAllowedArea.set(this.mPipBoundsState.getMovementBounds());
        Rect rect = this.mFloatingAllowedArea;
        rect.right = getBounds().width() + rect.right;
        Rect rect2 = this.mFloatingAllowedArea;
        rect2.bottom = getBounds().height() + rect2.bottom;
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
        if (this.mPipTaskOrganizer.isInPip()) {
            this.mFloatingContentCoordinator.onContentMoved(this);
        }
    }

    public void expandLeavePip(boolean z) {
        expandLeavePip(z, false);
    }

    public void movePip(Rect rect) {
        movePip(rect, false);
    }

    private void startBoundsAnimator(float f, float f2) {
        startBoundsAnimator(f, f2, null);
    }
}
