package com.android.wm.shell.bubbles;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Outline;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.provider.Settings;
import android.util.ArrayMap;
import android.util.Log;
import android.util.Property;
import android.view.Choreographer;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.SurfaceControl;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.ViewPropertyAnimator;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import android.window.ScreenCaptureInternal;
import android.window.WindowAnimationState;
import androidx.dynamicanimation.animation.DynamicAnimation;
import androidx.dynamicanimation.animation.FloatPropertyCompat;
import androidx.dynamicanimation.animation.SpringAnimation;
import androidx.dynamicanimation.animation.SpringForce;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.policy.ScreenDecorationsUtils;
import com.android.internal.protolog.ProtoLogImpl_938057023;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.launcher3.icons.BitmapInfo;
import com.android.wm.shell.R;
import com.android.wm.shell.animation.SizeChangeAnimation;
import com.android.wm.shell.bubbles.BadgedImageView;
import com.android.wm.shell.bubbles.Bubble;
import com.android.wm.shell.bubbles.BubblePositioner;
import com.android.wm.shell.bubbles.Bubbles;
import com.android.wm.shell.bubbles.BubblesNavBarMotionEventHandler;
import com.android.wm.shell.bubbles.StackEducationView;
import com.android.wm.shell.bubbles.animation.AnimatableScaleMatrix;
import com.android.wm.shell.bubbles.animation.ExpandedAnimationController;
import com.android.wm.shell.bubbles.animation.ExpandedViewAnimationController;
import com.android.wm.shell.bubbles.animation.ExpandedViewAnimationControllerImpl;
import com.android.wm.shell.bubbles.animation.PhysicsAnimationLayout;
import com.android.wm.shell.bubbles.animation.StackAnimationController;
import com.android.wm.shell.bubbles.logging.BubbleSessionTracker;
import com.android.wm.shell.bubbles.transitions.BubbleTransitions;
import com.android.wm.shell.common.FloatingContentCoordinator;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.TypefaceUtils;
import com.android.wm.shell.shared.animation.Interpolators;
import com.android.wm.shell.shared.animation.PhysicsAnimator;
import com.android.wm.shell.shared.bubbles.BubbleConstants;
import com.android.wm.shell.shared.bubbles.BubbleFlagHelper;
import com.android.wm.shell.shared.bubbles.DeviceConfig;
import com.android.wm.shell.shared.bubbles.DismissView;
import com.android.wm.shell.shared.bubbles.RelativeTouchListener;
import com.android.wm.shell.shared.bubbles.logging.BubbleLog;
import com.android.wm.shell.shared.magnetictarget.MagnetizedObject;
import com.android.wm.shell.taskview.TaskView;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class BubbleStackView extends FrameLayout implements ViewTreeObserver.OnComputeInternalInsetsListener, BubbleExpandedViewTransitionAnimator {
    private static final int ANIMATE_STASH_DELAY = 700;
    private static final int ANIMATE_TEMPORARILY_INVISIBLE_DELAY = 1000;
    private static final int EXPANDED_VIEW_ALPHA_ANIMATION_DURATION = 150;
    private static final float EXPANDED_VIEW_ANIMATE_SCALE_AMOUNT = 0.1f;
    private static final int EXPANDED_VIEW_CONVERSION_ANIMATION_DURATION = 400;
    private static final int FADE_IN_DURATION = 320;
    private static final float FLYOUT_DISMISS_VELOCITY = 2000.0f;
    static final float FLYOUT_DRAG_PERCENT_DISMISS = 0.25f;

    @VisibleForTesting
    static final int FLYOUT_HIDE_AFTER = 5000;
    private static final float FLYOUT_OVERSCROLL_ATTENUATION_FACTOR = 8.0f;
    private static final float MIN_SCRIM_ALPHA_FOR_DRAG = 0.2f;
    private static final float OPEN_OVERFLOW_ANIMATE_SCALE_AMOUNT = 0.5f;
    private static final float PERCENT_HIDDEN_WHEN_STASHED = 0.55f;
    private static final String TAG = "Bubbles";
    private Runnable mAfterFlyoutHidden;
    private final DynamicAnimation.OnAnimationEndListener mAfterFlyoutTransitionSpring;
    private Runnable mAfterTransitionRunnable;
    private Runnable mAnimateInFlyout;
    private final Runnable mAnimateStashedState;
    private final Runnable mAnimateTemporarilyInvisibleImmediate;
    private ScreenCaptureInternal.ScreenshotHardwareBuffer mAnimatingOutBubbleBuffer;
    private final ValueAnimator mAnimatingOutSurfaceAlphaAnimator;
    private FrameLayout mAnimatingOutSurfaceContainer;
    private boolean mAnimatingOutSurfaceReady;
    private SurfaceView mAnimatingOutSurfaceView;
    private View.OnClickListener mBubbleClickListener;
    private PhysicsAnimationLayout mBubbleContainer;
    private final BubbleData mBubbleData;
    private int mBubbleElevation;
    private BubbleOverflow mBubbleOverflow;
    private int mBubbleSize;
    private BubbleViewProvider mBubbleToExpandAfterFlyoutCollapse;
    private RelativeTouchListener mBubbleTouchListener;
    private int mBubbleTouchPadding;
    private BubblesNavBarGestureTracker mBubblesNavBarGestureTracker;
    private final RelativeTouchListener mContainerSwipeListener;
    private Animator mConvertAnimator;
    private int mCornerRadius;
    private Runnable mDelayedAnimation;
    private final ValueAnimator mDismissBubbleAnimator;
    private DismissView mDismissView;
    private Bubbles.BubbleExpandListener mExpandListener;
    private ExpandedAnimationController mExpandedAnimationController;
    private BubbleViewProvider mExpandedBubble;
    private final ValueAnimator mExpandedViewAlphaAnimator;
    private ExpandedViewAnimationController mExpandedViewAnimationController;
    private FrameLayout mExpandedViewContainer;
    private final AnimatableScaleMatrix mExpandedViewContainerMatrix;
    private int mExpandedViewPadding;
    private boolean mExpandedViewTemporarilyHidden;
    private BubbleFlyoutView mFlyout;
    private View.OnClickListener mFlyoutClickListener;
    private final FloatPropertyCompat mFlyoutCollapseProperty;
    private float mFlyoutDragDeltaX;
    private RelativeTouchListener mFlyoutTouchListener;
    private final SpringAnimation mFlyoutTransitionSpring;
    private Runnable mHideFlyout;
    private final MagnetizedObject.MagnetListener mIndividualBubbleMagnetListener;
    private boolean mIsBubbleSwitchAnimating;
    private boolean mIsDraggingStack;
    private boolean mIsExpanded;
    private boolean mIsExpansionAnimating;
    private boolean mIsGestureInProgress;
    private boolean mIsImeVisible;
    private MagnetizedObject.MagneticTarget mMagneticTarget;
    private MagnetizedObject<?> mMagnetizedObject;
    private final ShellExecutor mMainExecutor;
    private ViewGroup mManageDontBubbleView;
    private ManageEducationView mManageEduView;
    private ViewGroup mManageMenu;
    private View mManageMenuScrim;
    private ImageView mManageSettingsIcon;
    private TextView mManageSettingsText;
    private ViewGroup mManageSettingsView;
    private PhysicsAnimator.SpringConfig mManageSpringConfig;
    private final BubbleStackViewManager mManager;
    private View.OnLayoutChangeListener mOrientationChangedListener;
    private int mPointerIndexDown;
    private BubblePositioner mPositioner;
    private RelativeStackPosition mRelativeStackPositionBeforeRotation;
    private boolean mRemovingLastBubbleWhileExpanded;
    private volatile boolean mRotationInProgress;
    private final PhysicsAnimator.SpringConfig mScaleInSpringConfig;
    private final PhysicsAnimator.SpringConfig mScaleOutSpringConfig;
    private View mScrim;
    private ViewPropertyAnimator mScrimAnimation;
    private boolean mSensitiveNotificationProtectionActive;
    private final BubbleSessionTracker mSessionTracker;
    private boolean mShouldReorderBubblesAfterGestureCompletes;
    private boolean mShowedUserEducationInTouchListenerActive;
    private boolean mShowingManage;
    private boolean mShowingOverflow;
    private StackAnimationController mStackAnimationController;
    private StackEducationView mStackEduView;
    private StackEducationView.Manager mStackEducationViewManager;
    private final MagnetizedObject.MagnetListener mStackMagnetListener;
    private boolean mStackOnLeftOrWillBe;
    private StackViewState mStackViewState;
    private final SurfaceSynchronizer mSurfaceSynchronizer;
    private final BubblesNavBarMotionEventHandler.MotionEventListener mSwipeUpListener;
    private ViewTreeObserver.OnDrawListener mSystemGestureExcludeUpdater;
    private final List<Rect> mSystemGestureExclusionRects;
    private final Bubbles.SysuiProxy.Provider mSysuiProxyProvider;
    private Rect mTempRect;
    private boolean mTemporarilyInvisible;
    private final PhysicsAnimator.SpringConfig mTranslateSpringConfig;
    private Consumer<String> mUnbubbleConversationCallback;
    private View mViewBeingDismissed;
    private boolean mViewUpdatedRequested;
    private ViewTreeObserver.OnPreDrawListener mViewUpdater;
    private static final PhysicsAnimator.SpringConfig FLYOUT_IME_ANIMATION_SPRING_CONFIG = new PhysicsAnimator.SpringConfig(200.0f, 0.9f);
    private static final SurfaceSynchronizer DEFAULT_SURFACE_SYNCHRONIZER = new SurfaceSynchronizer() { // from class: com.android.wm.shell.bubbles.BubbleStackView.1
        @Override // com.android.wm.shell.bubbles.BubbleStackView.SurfaceSynchronizer
        public void syncSurfaceAndRun(final Runnable runnable) {
            Choreographer.getInstance().postFrameCallback(new Choreographer.FrameCallback(this) { // from class: com.android.wm.shell.bubbles.BubbleStackView.1.1
                private int mFrameWait = 2;

                @Override // android.view.Choreographer.FrameCallback
                public void doFrame(long j) {
                    int i = this.mFrameWait - 1;
                    this.mFrameWait = i;
                    if (i > 0) {
                        Choreographer.getInstance().postFrameCallback(this);
                    } else {
                        runnable.run();
                    }
                }
            });
        }
    };

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.bubbles.BubbleStackView$4, reason: invalid class name */
    class AnonymousClass4 implements MagnetizedObject.MagnetListener {
        public AnonymousClass4() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onReleasedInTarget$0(View view) {
            Bubble bubbleInStackWithView = BubbleStackView.this.mBubbleData.getBubbleInStackWithView(view);
            BubbleLog.d("BubbleStackView.onReleasedInTarget() DROP bubble=%s to dismiss", bubbleInStackWithView == null ? "null" : bubbleInStackWithView.getKey());
            BubbleExpandedView expandedView = bubbleInStackWithView == null ? null : bubbleInStackWithView.getExpandedView();
            if (expandedView != null) {
                expandedView.setContentVisibility(false);
            }
            BubbleStackView.this.dismissBubbleIfExists(bubbleInStackWithView);
        }

        @Override // com.android.wm.shell.shared.magnetictarget.MagnetizedObject.MagnetListener
        public void onReleasedInTarget(MagnetizedObject.MagneticTarget magneticTarget, MagnetizedObject<?> magnetizedObject) {
            Object underlyingObject = magnetizedObject.getUnderlyingObject();
            if (underlyingObject instanceof View) {
                View view = (View) underlyingObject;
                ExpandedAnimationController expandedAnimationController = BubbleStackView.this.mExpandedAnimationController;
                float height = BubbleStackView.this.mDismissView.getHeight();
                BubbleStackView$$ExternalSyntheticLambda13 bubbleStackView$$ExternalSyntheticLambda13 = new BubbleStackView$$ExternalSyntheticLambda13(1);
                bubbleStackView$$ExternalSyntheticLambda13.f$0 = this;
                bubbleStackView$$ExternalSyntheticLambda13.f$1 = view;
                VarHandle.storeStoreFence();
                expandedAnimationController.dismissDraggedOutBubble(view, height, bubbleStackView$$ExternalSyntheticLambda13);
            }
            BubbleStackView.this.mDismissView.hide();
        }

        @Override // com.android.wm.shell.shared.magnetictarget.MagnetizedObject.MagnetListener
        public void onStuckToTarget(MagnetizedObject.MagneticTarget magneticTarget, MagnetizedObject<?> magnetizedObject) {
            Object underlyingObject = magnetizedObject.getUnderlyingObject();
            if (underlyingObject instanceof View) {
                BubbleStackView.this.animateDismissBubble((View) underlyingObject, true);
            }
        }

        @Override // com.android.wm.shell.shared.magnetictarget.MagnetizedObject.MagnetListener
        public void onUnstuckFromTarget(MagnetizedObject.MagneticTarget magneticTarget, MagnetizedObject<?> magnetizedObject, float f, float f2, boolean z) {
            Object underlyingObject = magnetizedObject.getUnderlyingObject();
            if (underlyingObject instanceof View) {
                View view = (View) underlyingObject;
                BubbleStackView.this.animateDismissBubble(view, false);
                BubbleStackView bubbleStackView = BubbleStackView.this;
                if (!z) {
                    bubbleStackView.mExpandedAnimationController.onUnstuckFromTarget();
                } else {
                    bubbleStackView.mExpandedAnimationController.snapBubbleBack(view, f, f2);
                    BubbleStackView.this.mDismissView.hide();
                }
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.bubbles.BubbleStackView$5, reason: invalid class name */
    class AnonymousClass5 implements MagnetizedObject.MagnetListener {
        public AnonymousClass5() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onReleasedInTarget$0() {
            BubbleStackView.this.mBubbleData.dismissAll(1);
            BubbleStackView.this.resetDismissAnimator();
        }

        @Override // com.android.wm.shell.shared.magnetictarget.MagnetizedObject.MagnetListener
        public void onReleasedInTarget(MagnetizedObject.MagneticTarget magneticTarget, MagnetizedObject<?> magnetizedObject) {
            BubbleLog.d("BubbleStackView.onReleasedInTarget() DROP stack to dismiss");
            StackAnimationController stackAnimationController = BubbleStackView.this.mStackAnimationController;
            float height = BubbleStackView.this.mDismissView.getHeight();
            BubbleStackView$$ExternalSyntheticLambda16 bubbleStackView$$ExternalSyntheticLambda16 = new BubbleStackView$$ExternalSyntheticLambda16(1);
            bubbleStackView$$ExternalSyntheticLambda16.f$0 = this;
            VarHandle.storeStoreFence();
            stackAnimationController.animateStackDismissal(height, bubbleStackView$$ExternalSyntheticLambda16);
            BubbleStackView.this.mDismissView.hide();
        }

        @Override // com.android.wm.shell.shared.magnetictarget.MagnetizedObject.MagnetListener
        public void onStuckToTarget(MagnetizedObject.MagneticTarget magneticTarget, MagnetizedObject<?> magnetizedObject) {
            BubbleStackView bubbleStackView = BubbleStackView.this;
            bubbleStackView.animateDismissBubble(bubbleStackView.mBubbleContainer, true);
        }

        @Override // com.android.wm.shell.shared.magnetictarget.MagnetizedObject.MagnetListener
        public void onUnstuckFromTarget(MagnetizedObject.MagneticTarget magneticTarget, MagnetizedObject<?> magnetizedObject, float f, float f2, boolean z) {
            BubbleStackView bubbleStackView = BubbleStackView.this;
            bubbleStackView.animateDismissBubble(bubbleStackView.mBubbleContainer, false);
            BubbleStackView bubbleStackView2 = BubbleStackView.this;
            if (!z) {
                bubbleStackView2.mStackAnimationController.onUnstuckFromTarget();
            } else {
                bubbleStackView2.mStackAnimationController.flingStackThenSpringToEdge(BubbleStackView.this.mStackAnimationController.getStackPosition().x, f, f2);
                BubbleStackView.this.mDismissView.hide();
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.bubbles.BubbleStackView$7, reason: invalid class name */
    class AnonymousClass7 extends RelativeTouchListener {
        public AnonymousClass7() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onCancel$0() {
            BubbleStackView.this.mBubbleData.dismissAll(1);
            BubbleStackView.this.resetDismissAnimator();
        }

        @Override // com.android.wm.shell.shared.bubbles.RelativeTouchListener
        public void onCancel(View view, MotionEvent motionEvent, float f, float f2) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled[0]) {
                ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, 6971915623770043566L, 0L, null);
            }
            if (BubbleStackView.this.passEventToMagnetizedObject(motionEvent)) {
                StackAnimationController stackAnimationController = BubbleStackView.this.mStackAnimationController;
                BubbleStackView$$ExternalSyntheticLambda16 bubbleStackView$$ExternalSyntheticLambda16 = new BubbleStackView$$ExternalSyntheticLambda16(2);
                bubbleStackView$$ExternalSyntheticLambda16.f$0 = this;
                VarHandle.storeStoreFence();
                stackAnimationController.animateStackDismissal(0.0f, bubbleStackView$$ExternalSyntheticLambda16);
            }
            BubbleStackView.this.mDismissView.hide();
            BubbleStackView.this.animateStashedState(false);
        }

        @Override // com.android.wm.shell.shared.bubbles.RelativeTouchListener
        public boolean onDown(View view, MotionEvent motionEvent) throws Resources.NotFoundException {
            if (BubbleStackView.this.mIsExpansionAnimating) {
                return true;
            }
            BubbleStackView.this.mShowedUserEducationInTouchListenerActive = false;
            boolean zMaybeShowStackEdu = BubbleStackView.this.maybeShowStackEdu();
            BubbleStackView bubbleStackView = BubbleStackView.this;
            if (zMaybeShowStackEdu) {
                bubbleStackView.mShowedUserEducationInTouchListenerActive = true;
                return true;
            }
            if (bubbleStackView.isStackEduVisible()) {
                BubbleStackView.this.mStackEduView.hide(false);
            }
            if (BubbleStackView.this.mShowingManage) {
                BubbleStackView.this.showManageMenu(false);
            }
            if (BubbleStackView.this.mBubbleData.isExpanded()) {
                if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled[0]) {
                    ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, -216302795581672107L, 0L, null);
                }
                if (BubbleStackView.this.mManageEduView != null) {
                    BubbleStackView.this.mManageEduView.hide();
                }
                BubbleStackView.this.mExpandedAnimationController.prepareForBubbleDrag(view, BubbleStackView.this.mMagneticTarget, BubbleStackView.this.mIndividualBubbleMagnetListener);
                BubbleStackView bubbleStackView2 = BubbleStackView.this;
                bubbleStackView2.mMagnetizedObject = bubbleStackView2.mExpandedAnimationController.getMagnetizedBubbleDraggingOut();
            } else {
                if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled[0]) {
                    ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, 8348728189388009481L, 1L, Long.valueOf(BubbleStackView.this.mMagneticTarget != null ? BubbleStackView.this.mMagneticTarget.hashCode() : -1));
                }
                BubbleStackView.this.mStackAnimationController.cancelStackPositionAnimations();
                BubbleStackView.this.mBubbleContainer.setActiveController(BubbleStackView.this.mStackAnimationController);
                BubbleStackView.this.hideFlyoutImmediate();
                BubbleStackView bubbleStackView3 = BubbleStackView.this;
                bubbleStackView3.mMagnetizedObject = bubbleStackView3.mStackAnimationController.getMagnetizedStack();
                BubbleStackView.this.mMagnetizedObject.clearAllTargets();
                BubbleStackView.this.mMagnetizedObject.addTarget(BubbleStackView.this.mMagneticTarget);
                BubbleStackView.this.mMagnetizedObject.setMagnetListener(BubbleStackView.this.mStackMagnetListener);
                BubbleStackView.this.mIsDraggingStack = true;
                BubbleStackView.this.updateTemporarilyInvisibleAnimation(false);
            }
            BubbleStackView.this.passEventToMagnetizedObject(motionEvent);
            return true;
        }

        @Override // com.android.wm.shell.shared.bubbles.RelativeTouchListener
        public void onMove(View view, MotionEvent motionEvent, float f, float f2, float f3, float f4) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled[0]) {
                ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, 3281108413513809449L, 10L, Double.valueOf(f3), Double.valueOf(f4));
            }
            if (BubbleStackView.this.mIsExpansionAnimating || BubbleStackView.this.mShowedUserEducationInTouchListenerActive) {
                if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled[0]) {
                    ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, 7248482209789262868L, 15L, Boolean.valueOf(BubbleStackView.this.mIsExpansionAnimating), Boolean.valueOf(BubbleStackView.this.mShowedUserEducationInTouchListenerActive));
                    return;
                }
                return;
            }
            if (BubbleStackView.this.mIsExpanded && BubbleStackView.this.mPositioner.isImeVisible()) {
                BubbleStackView.this.hideCurrentInputMethod();
            }
            boolean zShow = BubbleStackView.this.mDismissView.show();
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled[0]) {
                ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, -2008712086985688540L, 13L, Long.valueOf(BubbleStackView.this.mDismissView.hashCode()), Boolean.valueOf(zShow));
            }
            if (BubbleStackView.this.mIsExpanded && BubbleStackView.this.mExpandedBubble != null && view.equals(BubbleStackView.this.mExpandedBubble.getIconView())) {
                BubbleStackView.this.hideExpandedViewIfNeeded();
            }
            if (BubbleStackView.this.passEventToMagnetizedObject(motionEvent)) {
                return;
            }
            BubbleStackView.this.updateBubbleShadows(true);
            boolean zIsExpanded = BubbleStackView.this.mBubbleData.isExpanded();
            BubbleStackView bubbleStackView = BubbleStackView.this;
            if (zIsExpanded) {
                bubbleStackView.mExpandedAnimationController.dragBubbleOut(view, f + f3, f2 + f4);
                return;
            }
            if (bubbleStackView.isStackEduVisible()) {
                BubbleStackView.this.mStackEduView.hide(false);
            }
            BubbleStackView.this.mStackAnimationController.moveStackFromTouch(f + f3, f2 + f4);
        }

        @Override // com.android.wm.shell.shared.bubbles.RelativeTouchListener
        public void onUp(View view, MotionEvent motionEvent, float f, float f2, float f3, float f4, float f5, float f6) {
            if (BubbleStackView.this.mIsExpansionAnimating) {
                if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled[0]) {
                    ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, 545527648741503170L, 0L, null);
                    return;
                }
                return;
            }
            boolean z = BubbleStackView.this.mShowedUserEducationInTouchListenerActive;
            BubbleStackView bubbleStackView = BubbleStackView.this;
            if (z) {
                bubbleStackView.mShowedUserEducationInTouchListenerActive = false;
                if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled[0]) {
                    ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, -6587278216959805434L, 0L, null);
                    return;
                }
                return;
            }
            if (!bubbleStackView.passEventToMagnetizedObject(motionEvent)) {
                if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled[0]) {
                    ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, 8891424721749816778L, 1L, Long.valueOf(BubbleStackView.this.mMagneticTarget != null ? BubbleStackView.this.mMagneticTarget.hashCode() : -1));
                }
                boolean zIsExpanded = BubbleStackView.this.mBubbleData.isExpanded();
                BubbleStackView bubbleStackView2 = BubbleStackView.this;
                if (zIsExpanded) {
                    bubbleStackView2.mExpandedAnimationController.snapBubbleBack(view, f5, f6);
                    BubbleStackView.this.showExpandedViewIfNeeded();
                } else {
                    boolean z2 = bubbleStackView2.mStackOnLeftOrWillBe;
                    BubbleStackView bubbleStackView3 = BubbleStackView.this;
                    bubbleStackView3.mStackOnLeftOrWillBe = bubbleStackView3.mStackAnimationController.flingStackThenSpringToEdge(f + f3, f5, f6) <= 0.0f;
                    BubbleStackView.this.updateBadges(z2 != BubbleStackView.this.mStackOnLeftOrWillBe);
                    BubbleStackView.this.logBubbleEvent(null, 7);
                }
                if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled[0]) {
                    ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, 1719257201164892544L, 1L, Long.valueOf(BubbleStackView.this.mDismissView.hashCode()));
                }
                BubbleStackView.this.mDismissView.hide();
            } else if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled[0]) {
                ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, 5985231492793775543L, 1L, Long.valueOf(BubbleStackView.this.mMagneticTarget != null ? BubbleStackView.this.mMagneticTarget.hashCode() : -1));
            }
            BubbleStackView.this.onDraggingEnded();
            BubbleStackView.this.updateTemporarilyInvisibleAnimation(false);
            BubbleStackView.this.animateStashedState(false);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class StackViewState {
        public int numberOfBubbles;
        public boolean onLeft;
        public int selectedIndex;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface SurfaceSynchronizer {
        void syncSurfaceAndRun(Runnable runnable);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public BubbleStackView(Context context, BubbleStackViewManager bubbleStackViewManager, BubblePositioner bubblePositioner, BubbleData bubbleData, SurfaceSynchronizer surfaceSynchronizer, FloatingContentCoordinator floatingContentCoordinator, Bubbles.SysuiProxy.Provider provider, ShellExecutor shellExecutor, BubbleSessionTracker bubbleSessionTracker) {
        super(context);
        this.mScaleInSpringConfig = new PhysicsAnimator.SpringConfig(300.0f, 0.9f);
        this.mScaleOutSpringConfig = new PhysicsAnimator.SpringConfig(900.0f, 1.0f);
        this.mTranslateSpringConfig = new PhysicsAnimator.SpringConfig(50.0f, 1.0f);
        this.mAfterTransitionRunnable = null;
        this.mStackViewState = new StackViewState();
        this.mExpandedViewContainerMatrix = new AnimatableScaleMatrix();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        this.mAnimatingOutSurfaceAlphaAnimator = valueAnimatorOfFloat;
        int i = 1;
        BubbleStackView$$ExternalSyntheticLambda0 bubbleStackView$$ExternalSyntheticLambda0 = new BubbleStackView$$ExternalSyntheticLambda0(i);
        bubbleStackView$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mHideFlyout = bubbleStackView$$ExternalSyntheticLambda0;
        this.mBubbleToExpandAfterFlyoutCollapse = null;
        int i2 = 0;
        this.mIsImeVisible = false;
        this.mStackOnLeftOrWillBe = true;
        this.mIsGestureInProgress = false;
        this.mTemporarilyInvisible = false;
        this.mIsDraggingStack = false;
        this.mExpandedViewTemporarilyHidden = false;
        this.mRemovingLastBubbleWhileExpanded = false;
        this.mSensitiveNotificationProtectionActive = false;
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.mExpandedViewAlphaAnimator = valueAnimatorOfFloat2;
        this.mPointerIndexDown = -1;
        this.mShouldReorderBubblesAfterGestureCompletes = false;
        this.mViewUpdatedRequested = false;
        this.mIsExpansionAnimating = false;
        this.mIsBubbleSwitchAnimating = false;
        this.mTempRect = new Rect();
        this.mSystemGestureExclusionRects = Collections.singletonList(new Rect());
        this.mViewUpdater = new ViewTreeObserver.OnPreDrawListener() { // from class: com.android.wm.shell.bubbles.BubbleStackView.2
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                BubbleStackView.this.getViewTreeObserver().removeOnPreDrawListener(BubbleStackView.this.mViewUpdater);
                BubbleStackView.this.updateExpandedView();
                BubbleStackView.this.mViewUpdatedRequested = false;
                return true;
            }
        };
        BubbleStackView$$ExternalSyntheticLambda27 bubbleStackView$$ExternalSyntheticLambda27 = new BubbleStackView$$ExternalSyntheticLambda27();
        bubbleStackView$$ExternalSyntheticLambda27.f$0 = this;
        VarHandle.storeStoreFence();
        this.mSystemGestureExcludeUpdater = bubbleStackView$$ExternalSyntheticLambda27;
        FloatPropertyCompat floatPropertyCompat = new FloatPropertyCompat("FlyoutCollapseSpring") { // from class: com.android.wm.shell.bubbles.BubbleStackView.3
            @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
            public float getValue(Object obj) {
                return BubbleStackView.this.mFlyoutDragDeltaX;
            }

            @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
            public void setValue(Object obj, float f) {
                BubbleStackView.this.setFlyoutStateForDragLength(f);
            }
        };
        this.mFlyoutCollapseProperty = floatPropertyCompat;
        SpringAnimation springAnimation = new SpringAnimation(floatPropertyCompat, this);
        this.mFlyoutTransitionSpring = springAnimation;
        this.mFlyoutDragDeltaX = 0.0f;
        BubbleStackView$$ExternalSyntheticLambda28 bubbleStackView$$ExternalSyntheticLambda28 = new BubbleStackView$$ExternalSyntheticLambda28();
        bubbleStackView$$ExternalSyntheticLambda28.f$0 = this;
        VarHandle.storeStoreFence();
        this.mAfterFlyoutTransitionSpring = bubbleStackView$$ExternalSyntheticLambda28;
        this.mIndividualBubbleMagnetListener = new AnonymousClass4();
        this.mStackMagnetListener = new AnonymousClass5();
        this.mBubbleClickListener = new View.OnClickListener() { // from class: com.android.wm.shell.bubbles.BubbleStackView.6
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Bubble bubbleInStackWithView;
                BubbleStackView.this.onDraggingEnded();
                if (BubbleStackView.this.mIsExpansionAnimating || BubbleStackView.this.mIsBubbleSwitchAnimating || (bubbleInStackWithView = BubbleStackView.this.mBubbleData.getBubbleInStackWithView(view)) == null) {
                    return;
                }
                BubbleLog.d("BubbleStackView.onBubbleClick() CLICK on bubble=%s, expanded=%s", bubbleInStackWithView.getKey(), BubbleStackView.this.mExpandedBubble == null ? "null" : BubbleStackView.this.mExpandedBubble.getKey());
                boolean z = BubbleStackView.this.mExpandedBubble != null && bubbleInStackWithView.getKey().equals(BubbleStackView.this.mExpandedBubble.getKey());
                if (BubbleStackView.this.isExpanded()) {
                    BubbleStackView.this.mExpandedAnimationController.onGestureFinished();
                }
                if (BubbleStackView.this.isExpanded() && !z) {
                    BubbleViewProvider selectedBubble = BubbleStackView.this.mBubbleData.getSelectedBubble();
                    BubbleStackView bubbleStackView = BubbleStackView.this;
                    if (bubbleInStackWithView != selectedBubble) {
                        bubbleStackView.mBubbleData.setSelectedBubble(bubbleInStackWithView);
                        return;
                    } else {
                        bubbleStackView.setSelectedBubble(bubbleInStackWithView);
                        return;
                    }
                }
                if (!BubbleStackView.this.maybeShowStackEdu() && !BubbleStackView.this.mShowedUserEducationInTouchListenerActive) {
                    if (BubbleStackView.this.mBubbleData.isExpanded()) {
                        BubbleStackView.this.mBubbleData.setExpanded(false);
                    } else if (bubbleInStackWithView.isTaskValidToBubbleOnSmallScreen()) {
                        BubbleStackView.this.mBubbleData.setExpanded(true);
                    } else {
                        bubbleInStackWithView.getTaskView().moveToFullscreen();
                    }
                }
                BubbleStackView.this.mShowedUserEducationInTouchListenerActive = false;
            }
        };
        this.mBubbleTouchListener = new AnonymousClass7();
        this.mContainerSwipeListener = new RelativeTouchListener() { // from class: com.android.wm.shell.bubbles.BubbleStackView.8
            @Override // com.android.wm.shell.shared.bubbles.RelativeTouchListener
            public boolean onDown(View view, MotionEvent motionEvent) {
                BubbleStackView.this.mSwipeUpListener.onDown(motionEvent.getX(), motionEvent.getY());
                return true;
            }

            @Override // com.android.wm.shell.shared.bubbles.RelativeTouchListener
            public void onMove(View view, MotionEvent motionEvent, float f, float f2, float f3, float f4) {
                BubbleStackView.this.mSwipeUpListener.onMove(f3, f4);
            }

            @Override // com.android.wm.shell.shared.bubbles.RelativeTouchListener
            public void onUp(View view, MotionEvent motionEvent, float f, float f2, float f3, float f4, float f5, float f6) {
                BubbleStackView.this.mSwipeUpListener.onUp(f5, f6);
            }
        };
        this.mSwipeUpListener = new BubblesNavBarMotionEventHandler.MotionEventListener() { // from class: com.android.wm.shell.bubbles.BubbleStackView.9
            private float getScrimAlphaForDrag(float f) {
                if (BubbleStackView.this.getExpandedView() == null) {
                    return BubbleConstants.FLOATING_BUBBLE_EXPANDED_SCRIM_ALPHA;
                }
                return Math.max(BubbleConstants.FLOATING_BUBBLE_EXPANDED_SCRIM_ALPHA - ((BubbleConstants.FLOATING_BUBBLE_EXPANDED_SCRIM_ALPHA - 0.2f) * (f / r2.getContentHeight())), 0.2f);
            }

            @Override // com.android.wm.shell.bubbles.BubblesNavBarMotionEventHandler.MotionEventListener
            public void onCancel() {
                BubbleStackView.this.mExpandedViewAnimationController.animateBackToExpanded();
            }

            @Override // com.android.wm.shell.bubbles.BubblesNavBarMotionEventHandler.MotionEventListener
            public void onDown(float f, float f2) {
            }

            @Override // com.android.wm.shell.bubbles.BubblesNavBarMotionEventHandler.MotionEventListener
            public void onMove(float f, float f2) throws Resources.NotFoundException {
                boolean zIsExpanded = BubbleStackView.this.mBubbleData.isExpanded();
                BubbleStackView bubbleStackView = BubbleStackView.this;
                if (!zIsExpanded) {
                    BubbleLog.e("BubbleStackView.swipeUpListener - gesture monitor (%s) is registered while we're collapsed", bubbleStackView.mBubblesNavBarGestureTracker);
                    BubbleStackView.this.stopMonitoringSwipeUpGesture();
                } else {
                    if (bubbleStackView.isManageEduVisible() || BubbleStackView.this.isStackEduVisible()) {
                        return;
                    }
                    if (BubbleStackView.this.mShowingManage) {
                        BubbleStackView.this.showManageMenu(false);
                    }
                    float f3 = -Math.min(f2, 0.0f);
                    BubbleStackView.this.mExpandedViewAnimationController.updateDrag((int) f3);
                    if (BubbleStackView.this.mScrimAnimation == null) {
                        BubbleStackView.this.mScrim.setAlpha(getScrimAlphaForDrag(f3));
                    }
                }
            }

            @Override // com.android.wm.shell.bubbles.BubblesNavBarMotionEventHandler.MotionEventListener
            public void onUp(float f, float f2) {
                BubbleStackView.this.mExpandedViewAnimationController.setSwipeVelocity(f2);
                boolean zShouldCollapse = BubbleStackView.this.mExpandedViewAnimationController.shouldCollapse();
                BubbleStackView bubbleStackView = BubbleStackView.this;
                if (zShouldCollapse) {
                    bubbleStackView.mBubbleData.setExpanded(false);
                    return;
                }
                bubbleStackView.mExpandedViewAnimationController.animateBackToExpanded();
                if (BubbleStackView.this.mScrimAnimation == null) {
                    BubbleStackView.this.showScrim(true, null);
                }
            }
        };
        this.mFlyoutClickListener = new View.OnClickListener() { // from class: com.android.wm.shell.bubbles.BubbleStackView.10
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                boolean zMaybeShowStackEdu = BubbleStackView.this.maybeShowStackEdu();
                BubbleStackView bubbleStackView = BubbleStackView.this;
                if (zMaybeShowStackEdu) {
                    bubbleStackView.mBubbleToExpandAfterFlyoutCollapse = null;
                } else {
                    bubbleStackView.mBubbleToExpandAfterFlyoutCollapse = bubbleStackView.mBubbleData.getSelectedBubble();
                }
                BubbleStackView.this.mFlyout.removeCallbacks(BubbleStackView.this.mHideFlyout);
                BubbleStackView.this.mHideFlyout.run();
            }
        };
        this.mFlyoutTouchListener = new RelativeTouchListener() { // from class: com.android.wm.shell.bubbles.BubbleStackView.11
            @Override // com.android.wm.shell.shared.bubbles.RelativeTouchListener
            public boolean onDown(View view, MotionEvent motionEvent) {
                BubbleStackView.this.mFlyout.removeCallbacks(BubbleStackView.this.mHideFlyout);
                return true;
            }

            @Override // com.android.wm.shell.shared.bubbles.RelativeTouchListener
            public void onMove(View view, MotionEvent motionEvent, float f, float f2, float f3, float f4) {
                BubbleStackView.this.setFlyoutStateForDragLength(f3);
            }

            @Override // com.android.wm.shell.shared.bubbles.RelativeTouchListener
            public void onUp(View view, MotionEvent motionEvent, float f, float f2, float f3, float f4, float f5, float f6) {
                boolean zIsStackOnLeftSide = BubbleStackView.this.mStackAnimationController.isStackOnLeftSide();
                boolean z = false;
                boolean z2 = !zIsStackOnLeftSide ? f5 <= BubbleStackView.FLYOUT_DISMISS_VELOCITY : f5 >= -2000.0f;
                BubbleStackView bubbleStackView = BubbleStackView.this;
                boolean z3 = !zIsStackOnLeftSide ? f3 <= ((float) bubbleStackView.mFlyout.getWidth()) * 0.25f : f3 >= ((float) (-bubbleStackView.mFlyout.getWidth())) * 0.25f;
                boolean z4 = !zIsStackOnLeftSide ? f5 >= 0.0f : f5 <= 0.0f;
                if (z2 || (z3 && !z4)) {
                    z = true;
                }
                BubbleStackView.this.mFlyout.removeCallbacks(BubbleStackView.this.mHideFlyout);
                BubbleStackView.this.animateFlyoutCollapsed(z, f5);
                BubbleStackView.this.maybeShowStackEdu();
            }
        };
        this.mShowingManage = false;
        this.mShowedUserEducationInTouchListenerActive = false;
        this.mManageSpringConfig = new PhysicsAnimator.SpringConfig(1500.0f, 0.75f);
        BubbleStackView$$ExternalSyntheticLambda0 bubbleStackView$$ExternalSyntheticLambda02 = new BubbleStackView$$ExternalSyntheticLambda0(2);
        bubbleStackView$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.mAnimateTemporarilyInvisibleImmediate = bubbleStackView$$ExternalSyntheticLambda02;
        BubbleStackView$$ExternalSyntheticLambda0 bubbleStackView$$ExternalSyntheticLambda03 = new BubbleStackView$$ExternalSyntheticLambda0(4);
        bubbleStackView$$ExternalSyntheticLambda03.f$0 = this;
        VarHandle.storeStoreFence();
        this.mAnimateStashedState = bubbleStackView$$ExternalSyntheticLambda03;
        this.mMainExecutor = shellExecutor;
        this.mManager = bubbleStackViewManager;
        this.mPositioner = bubblePositioner;
        this.mBubbleData = bubbleData;
        this.mSysuiProxyProvider = provider;
        this.mSessionTracker = bubbleSessionTracker;
        Resources resources = getResources();
        this.mBubbleSize = resources.getDimensionPixelSize(R.dimen.bubble_size);
        this.mBubbleElevation = this.mPositioner.getBubbleElevation();
        this.mBubbleTouchPadding = resources.getDimensionPixelSize(R.dimen.bubble_touch_padding);
        this.mExpandedViewPadding = resources.getDimensionPixelSize(R.dimen.bubble_expanded_view_padding);
        TypedArray typedArrayObtainStyledAttributes = ((FrameLayout) this).mContext.obtainStyledAttributes(new int[]{android.R.attr.dialogCornerRadius});
        this.mCornerRadius = getResources().getDimensionPixelOffset(R.dimen.bubble_task_view_corner_radius);
        typedArrayObtainStyledAttributes.recycle();
        BubbleStackView$$ExternalSyntheticLambda0 bubbleStackView$$ExternalSyntheticLambda04 = new BubbleStackView$$ExternalSyntheticLambda0(5);
        bubbleStackView$$ExternalSyntheticLambda04.f$0 = this;
        VarHandle.storeStoreFence();
        BubbleStackView$$ExternalSyntheticLambda32 bubbleStackView$$ExternalSyntheticLambda32 = new BubbleStackView$$ExternalSyntheticLambda32();
        bubbleStackView$$ExternalSyntheticLambda32.f$0 = this;
        VarHandle.storeStoreFence();
        BubbleStackView$$ExternalSyntheticLambda0 bubbleStackView$$ExternalSyntheticLambda05 = new BubbleStackView$$ExternalSyntheticLambda0(6);
        bubbleStackView$$ExternalSyntheticLambda05.f$0 = this;
        VarHandle.storeStoreFence();
        this.mStackAnimationController = new StackAnimationController(floatingContentCoordinator, bubbleStackView$$ExternalSyntheticLambda32, bubbleStackView$$ExternalSyntheticLambda04, bubbleStackView$$ExternalSyntheticLambda05, this.mPositioner);
        this.mExpandedAnimationController = new ExpandedAnimationController(this.mPositioner, bubbleStackView$$ExternalSyntheticLambda04, this);
        this.mExpandedViewAnimationController = new ExpandedViewAnimationControllerImpl(context, this.mPositioner);
        this.mSurfaceSynchronizer = surfaceSynchronizer != null ? surfaceSynchronizer : DEFAULT_SURFACE_SYNCHRONIZER;
        setLayoutDirection(0);
        PhysicsAnimationLayout physicsAnimationLayout = new PhysicsAnimationLayout(context);
        this.mBubbleContainer = physicsAnimationLayout;
        physicsAnimationLayout.setActiveController(this.mStackAnimationController);
        this.mBubbleContainer.setElevation(this.mBubbleElevation);
        this.mBubbleContainer.setClipChildren(false);
        addView(this.mBubbleContainer, new FrameLayout.LayoutParams(-1, -1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.mExpandedViewContainer = frameLayout;
        frameLayout.setElevation(this.mBubbleElevation);
        this.mExpandedViewContainer.setClipChildren(false);
        addView(this.mExpandedViewContainer);
        FrameLayout frameLayout2 = new FrameLayout(getContext());
        this.mAnimatingOutSurfaceContainer = frameLayout2;
        frameLayout2.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        addView(this.mAnimatingOutSurfaceContainer);
        SurfaceView surfaceView = new SurfaceView(getContext());
        this.mAnimatingOutSurfaceView = surfaceView;
        surfaceView.setOverrideName("BubbleTaskSnapshot");
        this.mAnimatingOutSurfaceView.setZOrderOnTop(true);
        this.mAnimatingOutSurfaceView.setCornerRadius(ScreenDecorationsUtils.supportsRoundedCornersOnWindows(((FrameLayout) this).mContext.getResources()) ? this.mCornerRadius : 0.0f);
        this.mAnimatingOutSurfaceView.setLayoutParams(new ViewGroup.LayoutParams(0, 0));
        this.mAnimatingOutSurfaceView.getHolder().addCallback(new SurfaceHolder.Callback() { // from class: com.android.wm.shell.bubbles.BubbleStackView.12
            @Override // android.view.SurfaceHolder.Callback
            public void surfaceChanged(SurfaceHolder surfaceHolder, int i3, int i4, int i5) {
            }

            @Override // android.view.SurfaceHolder.Callback
            public void surfaceCreated(SurfaceHolder surfaceHolder) {
                BubbleStackView.this.mAnimatingOutSurfaceReady = true;
            }

            @Override // android.view.SurfaceHolder.Callback
            public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
                BubbleStackView.this.mAnimatingOutSurfaceReady = false;
            }
        });
        this.mAnimatingOutSurfaceContainer.addView(this.mAnimatingOutSurfaceView);
        this.mAnimatingOutSurfaceContainer.setPadding(this.mExpandedViewContainer.getPaddingLeft(), this.mExpandedViewContainer.getPaddingTop(), this.mExpandedViewContainer.getPaddingRight(), this.mExpandedViewContainer.getPaddingBottom());
        setUpManageMenu();
        setUpFlyout();
        springAnimation.setSpring(new SpringForce().setStiffness(200.0f).setDampingRatio(0.75f));
        springAnimation.addEndListener(bubbleStackView$$ExternalSyntheticLambda28);
        setUpDismissView();
        setClipChildren(false);
        setFocusable(true);
        this.mBubbleContainer.bringToFront();
        this.mBubbleOverflow = bubbleData.getOverflow();
        this.mShowingOverflow = true;
        setUpOverflow();
        View view = new View(getContext());
        this.mScrim = view;
        view.setImportantForAccessibility(2);
        this.mScrim.setBackgroundDrawable(new ColorDrawable(getResources().getColor(android.R.color.system_neutral1_1000)));
        addView(this.mScrim);
        this.mScrim.setAlpha(0.0f);
        View view2 = new View(getContext());
        this.mManageMenuScrim = view2;
        view2.setImportantForAccessibility(2);
        this.mManageMenuScrim.setBackgroundDrawable(new ColorDrawable(getResources().getColor(android.R.color.system_neutral1_1000)));
        addView(this.mManageMenuScrim, new FrameLayout.LayoutParams(-1, -1));
        this.mManageMenuScrim.setAlpha(0.0f);
        this.mManageMenuScrim.setVisibility(4);
        BubbleStackView$$ExternalSyntheticLambda34 bubbleStackView$$ExternalSyntheticLambda34 = new BubbleStackView$$ExternalSyntheticLambda34();
        bubbleStackView$$ExternalSyntheticLambda34.f$0 = this;
        VarHandle.storeStoreFence();
        this.mOrientationChangedListener = bubbleStackView$$ExternalSyntheticLambda34;
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(1.0f, 0.0f);
        this.mDismissBubbleAnimator = valueAnimatorOfFloat3;
        BubbleStackView$$ExternalSyntheticLambda35 bubbleStackView$$ExternalSyntheticLambda35 = new BubbleStackView$$ExternalSyntheticLambda35();
        bubbleStackView$$ExternalSyntheticLambda35.f$0 = this;
        bubbleStackView$$ExternalSyntheticLambda35.f$1 = getResources().getDimensionPixelSize(R.dimen.dismiss_circle_small) / getResources().getDimensionPixelSize(R.dimen.dismiss_circle_size);
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat3.addUpdateListener(bubbleStackView$$ExternalSyntheticLambda35);
        BubbleStackView$$ExternalSyntheticLambda24 bubbleStackView$$ExternalSyntheticLambda24 = new BubbleStackView$$ExternalSyntheticLambda24(i2);
        bubbleStackView$$ExternalSyntheticLambda24.f$0 = this;
        VarHandle.storeStoreFence();
        setOnClickListener(bubbleStackView$$ExternalSyntheticLambda24);
        ViewPropertyAnimator viewPropertyAnimatorAnimate = animate();
        TimeInterpolator timeInterpolator = Interpolators.PANEL_CLOSE_ACCELERATED;
        viewPropertyAnimatorAnimate.setInterpolator(timeInterpolator).setDuration(320L);
        valueAnimatorOfFloat2.setDuration(150L);
        valueAnimatorOfFloat2.setInterpolator(timeInterpolator);
        valueAnimatorOfFloat2.addListener(new AnimatorListenerAdapter() { // from class: com.android.wm.shell.bubbles.BubbleStackView.13
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                BubbleExpandedView expandedView = BubbleStackView.this.getExpandedView();
                if (expandedView == null || BubbleStackView.this.mExpandedViewTemporarilyHidden) {
                    return;
                }
                expandedView.setSurfaceZOrderedOnTop(false);
                BubbleLog.d("BubbleStackView.onAnimationEnd() expandedViewAlphaAnimation - bubble=%s", expandedView.getBubbleKey());
                expandedView.setAnimating(false);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                BubbleExpandedView expandedView = BubbleStackView.this.getExpandedView();
                if (expandedView != null) {
                    expandedView.setSurfaceZOrderedOnTop(true);
                    BubbleLog.d("BubbleStackView.onAnimationStart() expandedViewAlphaAnimation - bubble=%s", expandedView.getBubbleKey());
                    expandedView.setAnimating(true);
                    BubbleStackView.this.mExpandedViewContainer.setVisibility(0);
                }
            }
        });
        BubbleStackView$$ExternalSyntheticLambda25 bubbleStackView$$ExternalSyntheticLambda25 = new BubbleStackView$$ExternalSyntheticLambda25(i2);
        bubbleStackView$$ExternalSyntheticLambda25.f$0 = this;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat2.addUpdateListener(bubbleStackView$$ExternalSyntheticLambda25);
        valueAnimatorOfFloat.setDuration(150L);
        valueAnimatorOfFloat.setInterpolator(timeInterpolator);
        BubbleStackView$$ExternalSyntheticLambda25 bubbleStackView$$ExternalSyntheticLambda252 = new BubbleStackView$$ExternalSyntheticLambda25(i);
        bubbleStackView$$ExternalSyntheticLambda252.f$0 = this;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(bubbleStackView$$ExternalSyntheticLambda252);
        valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.android.wm.shell.bubbles.BubbleStackView.14
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                BubbleStackView.this.releaseAnimatingOutBubbleBuffer();
            }
        });
    }

    private void afterExpandedViewAnimation() {
        this.mIsExpansionAnimating = false;
        updateExpandedView();
        requestUpdate();
    }

    private void animateCollapse() {
        cancelDelayedExpandCollapseSwitchAnimations();
        BubbleLog.d("BubbleStackView.animateCollapse()");
        if (isManageEduVisible()) {
            this.mManageEduView.hide();
        }
        this.mIsExpanded = false;
        this.mIsExpansionAnimating = true;
        if (!this.mRemovingLastBubbleWhileExpanded) {
            showScrim(false, null);
        }
        this.mBubbleContainer.cancelAllAnimations();
        PhysicsAnimator.getInstance(this.mAnimatingOutSurfaceContainer).cancel();
        this.mAnimatingOutSurfaceContainer.setScaleX(0.0f);
        this.mAnimatingOutSurfaceContainer.setScaleY(0.0f);
        this.mExpandedAnimationController.notifyPreparingToCollapse();
        PointF stackPositionAlongNearestHorizontalEdge = this.mStackAnimationController.getStackPositionAlongNearestHorizontalEdge();
        updateOverflowDotVisibility(false);
        BubbleStackView$$ExternalSyntheticLambda13 bubbleStackView$$ExternalSyntheticLambda13 = new BubbleStackView$$ExternalSyntheticLambda13(2);
        bubbleStackView$$ExternalSyntheticLambda13.f$0 = this;
        bubbleStackView$$ExternalSyntheticLambda13.f$1 = stackPositionAlongNearestHorizontalEdge;
        VarHandle.storeStoreFence();
        BubbleStackView$$ExternalSyntheticLambda0 bubbleStackView$$ExternalSyntheticLambda0 = new BubbleStackView$$ExternalSyntheticLambda0(12);
        bubbleStackView$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mExpandedViewAnimationController.animateCollapse(bubbleStackView$$ExternalSyntheticLambda13, bubbleStackView$$ExternalSyntheticLambda0, stackPositionAlongNearestHorizontalEdge);
        BubbleExpandedView expandedView = getExpandedView();
        if (expandedView != null) {
            expandedView.setContentVisibility(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void animateDismissBubble(View view, boolean z) {
        this.mViewBeingDismissed = view;
        if (view == null) {
            return;
        }
        ValueAnimator valueAnimator = this.mDismissBubbleAnimator;
        if (z) {
            valueAnimator.removeAllListeners();
            this.mDismissBubbleAnimator.start();
        } else {
            valueAnimator.removeAllListeners();
            this.mDismissBubbleAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.android.wm.shell.bubbles.BubbleStackView.17
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animator) {
                    super.onAnimationCancel(animator);
                    BubbleStackView.this.resetDismissAnimator();
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    super.onAnimationEnd(animator);
                    BubbleStackView.this.resetDismissAnimator();
                }
            });
            this.mDismissBubbleAnimator.reverse();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void animateFlyoutCollapsed(boolean z, float f) {
        float f2;
        boolean zIsStackOnLeftSide = this.mStackAnimationController.isStackOnLeftSide();
        this.mFlyoutTransitionSpring.getSpring().setStiffness(this.mBubbleToExpandAfterFlyoutCollapse != null ? 1500.0f : 200.0f);
        SpringAnimation springAnimation = (SpringAnimation) ((SpringAnimation) this.mFlyoutTransitionSpring.setStartValue(this.mFlyoutDragDeltaX)).setStartVelocity(f);
        if (z) {
            int width = this.mFlyout.getWidth();
            if (zIsStackOnLeftSide) {
                width = -width;
            }
            f2 = width;
        } else {
            f2 = 0.0f;
        }
        springAnimation.animateToFinalPosition(f2);
    }

    private void animateOverflowExpansion() {
        PointF expandedBubbleXY = this.mPositioner.getExpandedBubbleXY(0, getState());
        BubblePositioner bubblePositioner = this.mPositioner;
        float expandedViewY = bubblePositioner.getExpandedViewY(this.mExpandedBubble, bubblePositioner.showBubblesVertically() ? expandedBubbleXY.y : expandedBubbleXY.x);
        this.mExpandedViewContainer.setTranslationX(0.0f);
        this.mExpandedViewContainer.setTranslationY(expandedViewY);
        this.mExpandedViewContainer.setAlpha(1.0f);
        this.mExpandedViewContainerMatrix.setScale(0.5f, 0.5f, this.mPositioner.getTaskViewContentWidth(this.mPositioner.isStackOnLeft(getStackPosition())) / 2.0f, this.mPositioner.getExpandedViewHeight(this.mExpandedBubble) / 2.0f);
        this.mExpandedViewContainer.setAnimationMatrix(this.mExpandedViewContainerMatrix);
        this.mExpandedViewAlphaAnimator.start();
        PhysicsAnimator.getInstance(this.mExpandedViewContainerMatrix).cancel();
        PhysicsAnimator physicsAnimatorSpring = PhysicsAnimator.getInstance(this.mExpandedViewContainerMatrix).spring(AnimatableScaleMatrix.SCALE_X, AnimatableScaleMatrix.getAnimatableValueForScaleFactor(1.0f), this.mScaleInSpringConfig).spring(AnimatableScaleMatrix.SCALE_Y, AnimatableScaleMatrix.getAnimatableValueForScaleFactor(1.0f), this.mScaleInSpringConfig);
        BubbleStackView$$ExternalSyntheticLambda10 bubbleStackView$$ExternalSyntheticLambda10 = new BubbleStackView$$ExternalSyntheticLambda10(1);
        bubbleStackView$$ExternalSyntheticLambda10.f$0 = this;
        VarHandle.storeStoreFence();
        PhysicsAnimator physicsAnimatorAddUpdateListener = physicsAnimatorSpring.addUpdateListener(bubbleStackView$$ExternalSyntheticLambda10);
        BubbleStackView$$ExternalSyntheticLambda0 bubbleStackView$$ExternalSyntheticLambda0 = new BubbleStackView$$ExternalSyntheticLambda0(14);
        bubbleStackView$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        physicsAnimatorAddUpdateListener.withEndActions(bubbleStackView$$ExternalSyntheticLambda0).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void animateShadows() {
        int bubbleCount = getBubbleCount();
        for (int i = 0; i < bubbleCount; i++) {
            BadgedImageView badgedImageView = (BadgedImageView) this.mBubbleContainer.getChildAt(i);
            if (i >= 2) {
                badgedImageView.animate().translationZ(0.0f).start();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void animateStashedState(boolean z) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: animateSwitchBubbles, reason: merged with bridge method [inline-methods] */
    public void lambda$updateExpandedBubble$56(boolean z, Runnable runnable) throws Resources.NotFoundException, PackageManager.NameNotFoundException {
        int i = 0;
        if (!this.mIsExpanded) {
            this.mIsBubbleSwitchAnimating = false;
            return;
        }
        PhysicsAnimator.getInstance(this.mAnimatingOutSurfaceContainer).cancel();
        this.mAnimatingOutSurfaceAlphaAnimator.start();
        this.mExpandedViewAlphaAnimator.start();
        if (this.mExpandedBubble != null) {
            BubbleLog.d("BubbleStackView.animateSwitchBubbles() switchingTo b=%s", this.mExpandedBubble.getKey() + " isJumpcut=" + z);
        }
        if (z) {
            this.mAnimatingOutSurfaceAlphaAnimator.end();
            this.mExpandedViewAlphaAnimator.end();
        } else if (this.mPositioner.showBubblesVertically()) {
            boolean zIsStackOnLeftSide = this.mStackAnimationController.isStackOnLeftSide();
            FrameLayout frameLayout = this.mAnimatingOutSurfaceContainer;
            PhysicsAnimator.getInstance(this.mAnimatingOutSurfaceContainer).spring(DynamicAnimation.TRANSLATION_X, zIsStackOnLeftSide ? frameLayout.getTranslationX() + (this.mBubbleSize * 2) : frameLayout.getTranslationX(), this.mTranslateSpringConfig).start();
        } else {
            PhysicsAnimator.getInstance(this.mAnimatingOutSurfaceContainer).spring(DynamicAnimation.TRANSLATION_Y, this.mAnimatingOutSurfaceContainer.getTranslationY() - this.mBubbleSize, this.mTranslateSpringConfig).start();
        }
        BubbleViewProvider bubbleViewProvider = this.mExpandedBubble;
        PointF expandedBubbleXY = this.mPositioner.getExpandedBubbleXY(bubbleViewProvider != null && bubbleViewProvider.getKey().equals(BubbleOverflow.KEY) ? this.mBubbleContainer.getChildCount() - 1 : this.mBubbleData.getBubbles().indexOf(this.mExpandedBubble), getState());
        this.mExpandedViewContainer.setAlpha(1.0f);
        this.mExpandedViewContainer.setVisibility(0);
        BubbleStackView$$ExternalSyntheticLambda0 bubbleStackView$$ExternalSyntheticLambda0 = new BubbleStackView$$ExternalSyntheticLambda0(18);
        bubbleStackView$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        BubbleStackView$$ExternalSyntheticLambda8 bubbleStackView$$ExternalSyntheticLambda8 = new BubbleStackView$$ExternalSyntheticLambda8(i);
        bubbleStackView$$ExternalSyntheticLambda8.f$0 = this;
        bubbleStackView$$ExternalSyntheticLambda8.f$1 = runnable;
        VarHandle.storeStoreFence();
        if (z) {
            bubbleStackView$$ExternalSyntheticLambda0.run();
            bubbleStackView$$ExternalSyntheticLambda8.run();
            return;
        }
        if (this.mPositioner.showBubblesVertically()) {
            float f = expandedBubbleXY.y;
            float f2 = this.mBubbleSize;
            float f3 = (f2 / 2.0f) + f;
            boolean z2 = this.mStackOnLeftOrWillBe;
            float f4 = expandedBubbleXY.x;
            int i2 = this.mExpandedViewPadding;
            this.mExpandedViewContainerMatrix.setScale(0.9f, 0.9f, z2 ? f4 + f2 + i2 : f4 - i2, f3);
        } else {
            AnimatableScaleMatrix animatableScaleMatrix = this.mExpandedViewContainerMatrix;
            float f5 = expandedBubbleXY.x;
            float f6 = this.mBubbleSize;
            animatableScaleMatrix.setScale(0.9f, 0.9f, (f6 / 2.0f) + f5, expandedBubbleXY.y + f6 + this.mExpandedViewPadding);
        }
        this.mExpandedViewContainer.setAnimationMatrix(this.mExpandedViewContainerMatrix);
        ShellExecutor shellExecutor = this.mMainExecutor;
        BubbleStackView$$ExternalSyntheticLambda9 bubbleStackView$$ExternalSyntheticLambda9 = new BubbleStackView$$ExternalSyntheticLambda9();
        bubbleStackView$$ExternalSyntheticLambda9.f$0 = this;
        bubbleStackView$$ExternalSyntheticLambda9.f$1 = bubbleStackView$$ExternalSyntheticLambda0;
        bubbleStackView$$ExternalSyntheticLambda9.f$2 = bubbleStackView$$ExternalSyntheticLambda8;
        VarHandle.storeStoreFence();
        shellExecutor.executeDelayed(bubbleStackView$$ExternalSyntheticLambda9, 25L);
    }

    private void applyExpandedContentAfterAnimation(BubbleExpandedView bubbleExpandedView, String str) throws PackageManager.NameNotFoundException {
        if (bubbleExpandedView == null) {
            return;
        }
        if (BubbleOverflow.KEY.equals(bubbleExpandedView.getBubbleKey()) || bubbleExpandedView.getContentVisibility() || bubbleExpandedView.getTaskId() != -1 || !isExpandedBubblePackageStopped(bubbleExpandedView)) {
            if (bubbleExpandedView.getContentVisibility()) {
                return;
            }
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_enabled[3]) {
                ProtoLogImpl_938057023.w(ShellProtoLogGroup.WM_SHELL_BUBBLES, 8762989709099088208L, 0L, String.valueOf(str), String.valueOf(bubbleExpandedView.getBubbleKey()));
            }
            bubbleExpandedView.setContentVisibility(true);
            return;
        }
        String bubbleKey = bubbleExpandedView.getBubbleKey();
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_enabled[3]) {
            ProtoLogImpl_938057023.w(ShellProtoLogGroup.WM_SHELL_BUBBLES, 472079899431745930L, 0L, String.valueOf(str), String.valueOf(bubbleKey));
        }
        if (bubbleKey != null) {
            this.mBubbleData.dismissBubbleWithKey(bubbleKey, 10);
        }
    }

    private void beforeExpandedViewAnimation() {
        this.mIsExpansionAnimating = true;
        hideFlyoutImmediate();
        updateExpandedBubble(null);
        updateExpandedView();
    }

    private void cancelAllExpandCollapseSwitchAnimations() {
        cancelDelayedExpandCollapseSwitchAnimations();
        this.mExpandedViewAlphaAnimator.cancel();
        PhysicsAnimator.getInstance(this.mAnimatingOutSurfaceView).cancel();
        PhysicsAnimator.getInstance(this.mExpandedViewContainerMatrix).cancel();
        this.mExpandedViewContainer.setAnimationMatrix(null);
    }

    private void cancelDelayedExpandCollapseSwitchAnimations() {
        Runnable runnable = this.mDelayedAnimation;
        if (runnable != null) {
            this.mMainExecutor.removeCallbacks(runnable);
        }
        this.mIsExpansionAnimating = false;
        this.mIsBubbleSwitchAnimating = false;
    }

    private void clearFlyoutOnHide() {
        this.mFlyout.removeCallbacks(this.mAnimateInFlyout);
        Runnable runnable = this.mAfterFlyoutHidden;
        if (runnable == null) {
            return;
        }
        runnable.run();
        this.mAfterFlyoutHidden = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dismissBubbleIfExists(BubbleViewProvider bubbleViewProvider) {
        if (bubbleViewProvider == null || !this.mBubbleData.hasBubbleInStackWithKey(bubbleViewProvider.getKey())) {
            return;
        }
        if (this.mIsExpanded && this.mBubbleData.getBubbles().size() > 1 && bubbleViewProvider.equals(this.mExpandedBubble)) {
            this.mIsBubbleSwitchAnimating = true;
            if (bubbleViewProvider instanceof Bubble) {
                Bubble bubble = (Bubble) bubbleViewProvider;
                bubble.setIsCleanupDeferred(true);
                this.mManager.hideBubbleTaskView(bubble);
            }
        }
        this.mBubbleData.dismissBubbleWithKey(bubbleViewProvider.getKey(), 1);
    }

    private void expand(boolean z) throws Resources.NotFoundException, PackageManager.NameNotFoundException {
        Boolean boolValueOf = Boolean.valueOf(z);
        BubbleViewProvider bubbleViewProvider = this.mExpandedBubble;
        BubbleLog.d("BubbleStackView.expand() animate=%b, expandedBubble=%s", boolValueOf, bubbleViewProvider != null ? bubbleViewProvider.getKey() : "null");
        cancelDelayedExpandCollapseSwitchAnimations();
        this.mIsExpanded = true;
        if (isStackEduVisible()) {
            this.mStackEduView.hide(true);
        }
        beforeExpandedViewAnimation();
        showScrim(true, null);
        updateBubbleShadows(this.mIsExpanded);
        this.mBubbleContainer.setActiveController(this.mExpandedAnimationController);
        updateOverflowVisibility();
        expandBubble(z);
    }

    private void expandBubble(boolean z) throws Resources.NotFoundException, PackageManager.NameNotFoundException {
        updateBadges(false);
        updatePointerPosition(false);
        BubbleStackView$$ExternalSyntheticLambda0 bubbleStackView$$ExternalSyntheticLambda0 = new BubbleStackView$$ExternalSyntheticLambda0(11);
        bubbleStackView$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        ExpandedAnimationController expandedAnimationController = this.mExpandedAnimationController;
        if (z) {
            expandedAnimationController.expandFromStack(bubbleStackView$$ExternalSyntheticLambda0);
        } else {
            expandedAnimationController.snapToExpandedState();
            bubbleStackView$$ExternalSyntheticLambda0.run();
        }
        BubbleViewProvider bubbleViewProvider = this.mExpandedBubble;
        PointF expandedBubbleXY = this.mPositioner.getExpandedBubbleXY((bubbleViewProvider == null || !BubbleOverflow.KEY.equals(bubbleViewProvider.getKey())) ? getBubbleIndex(this.mExpandedBubble) : this.mBubbleData.getBubbles().size(), getState());
        BubblePositioner bubblePositioner = this.mPositioner;
        float expandedViewY = bubblePositioner.getExpandedViewY(this.mExpandedBubble, bubblePositioner.showBubblesVertically() ? expandedBubbleXY.y : expandedBubbleXY.x);
        this.mExpandedViewContainer.setTranslationX(0.0f);
        this.mExpandedViewContainer.setTranslationY(expandedViewY);
        if (!z) {
            this.mExpandedViewContainer.setAlpha(1.0f);
            BubbleExpandedView expandedView = getExpandedView();
            if (expandedView == null) {
                return;
            }
            expandedView.setContentAlpha(1.0f);
            expandedView.setBackgroundAlpha(1.0f);
            this.mExpandedViewContainer.setVisibility(0);
            afterExpandedViewAnimation();
            return;
        }
        boolean zShowBubblesVertically = this.mPositioner.showBubblesVertically();
        StackAnimationController stackAnimationController = this.mStackAnimationController;
        float f = zShowBubblesVertically ? stackAnimationController.getStackPosition().y : stackAnimationController.getStackPosition().x;
        float f2 = zShowBubblesVertically ? expandedBubbleXY.y : expandedBubbleXY.x;
        long jAbs = getWidth() > 0 ? (long) (((Math.abs(f2 - f) / getWidth()) * 30.0f) + 210.00002f) : 0L;
        if (zShowBubblesVertically) {
            this.mExpandedViewContainerMatrix.setScale(0.9f, 0.9f, this.mStackOnLeftOrWillBe ? expandedBubbleXY.x + this.mBubbleSize + this.mExpandedViewPadding : expandedBubbleXY.x - this.mExpandedViewPadding, (this.mBubbleSize / 2.0f) + expandedBubbleXY.y);
        } else {
            AnimatableScaleMatrix animatableScaleMatrix = this.mExpandedViewContainerMatrix;
            float f3 = expandedBubbleXY.x;
            float f4 = this.mBubbleSize;
            animatableScaleMatrix.setScale(0.9f, 0.9f, (f4 / 2.0f) + f3, expandedBubbleXY.y + f4 + this.mExpandedViewPadding);
        }
        this.mExpandedViewContainer.setAnimationMatrix(this.mExpandedViewContainerMatrix);
        BubbleExpandedView expandedView2 = getExpandedView();
        if (expandedView2 != null) {
            expandedView2.setSurfaceZOrderedOnTop(true);
            expandedView2.setContentAlpha(0.0f);
            expandedView2.setBackgroundAlpha(0.0f);
            this.mExpandedViewContainer.setAlpha(1.0f);
            BubbleLog.d("BubbleStackView.expand() setAnimating true for bubble=%s", expandedView2.getBubbleKey());
            expandedView2.setAnimating(true);
        }
        BubbleStackView$$ExternalSyntheticLambda44 bubbleStackView$$ExternalSyntheticLambda44 = new BubbleStackView$$ExternalSyntheticLambda44();
        bubbleStackView$$ExternalSyntheticLambda44.f$0 = this;
        bubbleStackView$$ExternalSyntheticLambda44.f$1 = zShowBubblesVertically;
        bubbleStackView$$ExternalSyntheticLambda44.f$2 = f2;
        VarHandle.storeStoreFence();
        this.mDelayedAnimation = bubbleStackView$$ExternalSyntheticLambda44;
        this.mMainExecutor.executeDelayed(bubbleStackView$$ExternalSyntheticLambda44, jAbs);
    }

    private Runnable getExpandedBubbleCleanupRunnable(BubbleViewProvider bubbleViewProvider) {
        if (!(bubbleViewProvider instanceof Bubble)) {
            return null;
        }
        Bubble bubble = (Bubble) bubbleViewProvider;
        if (!bubble.isCleanupDeferred()) {
            return null;
        }
        BubbleStackView$$ExternalSyntheticLambda11 bubbleStackView$$ExternalSyntheticLambda11 = new BubbleStackView$$ExternalSyntheticLambda11(0);
        bubbleStackView$$ExternalSyntheticLambda11.f$0 = this;
        bubbleStackView$$ExternalSyntheticLambda11.f$1 = bubble;
        VarHandle.storeStoreFence();
        return bubbleStackView$$ExternalSyntheticLambda11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public BubbleExpandedView getExpandedView() {
        BubbleViewProvider bubbleViewProvider = this.mExpandedBubble;
        if (bubbleViewProvider != null) {
            return bubbleViewProvider.getExpandedView();
        }
        return null;
    }

    private boolean getPrefBoolean(String str) {
        Context context = ((FrameLayout) this).mContext;
        return context.getSharedPreferences(context.getPackageName(), 0).getBoolean(str, false);
    }

    private float getVisibleManageMenuHeight() {
        float height = 0.0f;
        for (int i = 0; i < this.mManageMenu.getChildCount(); i++) {
            if (this.mManageMenu.getChildAt(i).getVisibility() == 0) {
                height += r2.getHeight();
            }
        }
        return height;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hideExpandedViewIfNeeded() {
        BubbleViewProvider bubbleViewProvider;
        if (this.mExpandedViewTemporarilyHidden || (bubbleViewProvider = this.mExpandedBubble) == null || bubbleViewProvider.getExpandedView() == null) {
            return;
        }
        this.mExpandedViewTemporarilyHidden = true;
        PhysicsAnimator physicsAnimatorSpring = PhysicsAnimator.getInstance(this.mExpandedViewContainerMatrix).spring(AnimatableScaleMatrix.SCALE_X, AnimatableScaleMatrix.getAnimatableValueForScaleFactor(0.9f), this.mScaleOutSpringConfig).spring(AnimatableScaleMatrix.SCALE_Y, AnimatableScaleMatrix.getAnimatableValueForScaleFactor(0.9f), this.mScaleOutSpringConfig);
        BubbleStackView$$ExternalSyntheticLambda10 bubbleStackView$$ExternalSyntheticLambda10 = new BubbleStackView$$ExternalSyntheticLambda10(3);
        bubbleStackView$$ExternalSyntheticLambda10.f$0 = this;
        VarHandle.storeStoreFence();
        physicsAnimatorSpring.addUpdateListener(bubbleStackView$$ExternalSyntheticLambda10).start();
        this.mExpandedViewAlphaAnimator.reverse();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hideFlyoutImmediate() {
        clearFlyoutOnHide();
        this.mFlyout.removeCallbacks(this.mAnimateInFlyout);
        this.mFlyout.removeCallbacks(this.mHideFlyout);
        this.mFlyout.hideFlyout();
    }

    private boolean isChat() {
        BubbleViewProvider selectedBubble = this.mBubbleData.getSelectedBubble();
        return (selectedBubble instanceof Bubble) && ((Bubble) selectedBubble).isChat();
    }

    private boolean isExpandedBubblePackageStopped(BubbleExpandedView bubbleExpandedView) throws PackageManager.NameNotFoundException {
        Bubble bubbleInStackWithKey;
        String bubbleKey = bubbleExpandedView.getBubbleKey();
        if (bubbleKey == null || (bubbleInStackWithKey = this.mBubbleData.getBubbleInStackWithKey(bubbleKey)) == null) {
            return false;
        }
        try {
            return (getContext().getPackageManager().getApplicationInfo(bubbleInStackWithKey.getPackageName(), 0).flags & 2097152) != 0;
        } catch (PackageManager.NameNotFoundException unused) {
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$animateCollapse$40() {
        this.mBubbleContainer.setActiveController(this.mStackAnimationController);
        updateOverflowVisibility();
        animateShadows();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$animateCollapse$41(PointF pointF) {
        ExpandedAnimationController expandedAnimationController = this.mExpandedAnimationController;
        boolean z = this.mRemovingLastBubbleWhileExpanded;
        BubbleStackView$$ExternalSyntheticLambda0 bubbleStackView$$ExternalSyntheticLambda0 = new BubbleStackView$$ExternalSyntheticLambda0(7);
        bubbleStackView$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        expandedAnimationController.collapseBackToStack(pointF, z, bubbleStackView$$ExternalSyntheticLambda0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$animateCollapse$42() {
        BubbleViewProvider bubbleViewProvider = this.mExpandedBubble;
        beforeExpandedViewAnimation();
        ManageEducationView manageEducationView = this.mManageEduView;
        if (manageEducationView != null) {
            manageEducationView.hide();
        }
        updateBadges(true);
        afterExpandedViewAnimation();
        if (bubbleViewProvider != null) {
            bubbleViewProvider.setTaskViewVisibility(false);
        }
        this.mExpandedViewAnimationController.reset();
        animateStashedState(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$animateConvert$10(SurfaceControl surfaceControl, BubbleExpandedView bubbleExpandedView, Runnable runnable, Animator animator) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, -1168642399161533708L, 0L, null);
        }
        this.mIsBubbleSwitchAnimating = false;
        surfaceControl.release();
        bubbleExpandedView.setSurfaceZOrderedOnTop(false);
        bubbleExpandedView.setAnimating(false);
        this.mConvertAnimator = null;
        if (!bubbleExpandedView.getContentVisibility()) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_enabled[3]) {
                ProtoLogImpl_938057023.w(ShellProtoLogGroup.WM_SHELL_BUBBLES, 7276702465326202302L, 0L, String.valueOf(bubbleExpandedView.getBubbleKey()));
            }
            bubbleExpandedView.setContentVisibility(true);
        }
        if (runnable != null) {
            runnable.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$animateConvert$9(Runnable runnable) {
        afterExpandedViewAnimation();
        if (runnable != null) {
            runnable.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$animateInFlyoutForBubble$48(Bubble bubble) {
        this.mAfterFlyoutHidden = null;
        BubbleViewProvider bubbleViewProvider = this.mBubbleToExpandAfterFlyoutCollapse;
        if (bubbleViewProvider != null) {
            this.mBubbleData.setSelectedBubble(bubbleViewProvider);
            this.mBubbleData.setExpanded(true);
            this.mBubbleToExpandAfterFlyoutCollapse = null;
        }
        if (bubble.getIconView() != null) {
            bubble.getIconView().removeDotSuppressionFlag(BadgedImageView.SuppressionFlag.FLYOUT_VISIBLE);
        }
        updateTemporarilyInvisibleAnimation(false);
        animateStashedState(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$animateInFlyoutForBubble$49() {
        this.mFlyout.setVisibility(0);
        updateTemporarilyInvisibleAnimation(false);
        boolean zIsStackOnLeftSide = this.mStackAnimationController.isStackOnLeftSide();
        BubbleFlyoutView bubbleFlyoutView = this.mFlyout;
        this.mFlyoutDragDeltaX = zIsStackOnLeftSide ? -bubbleFlyoutView.getWidth() : bubbleFlyoutView.getWidth();
        animateFlyoutCollapsed(false, 0.0f);
        this.mFlyout.postDelayed(this.mHideFlyout, 5000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$animateInFlyoutForBubble$50() {
        BubbleStackView$$ExternalSyntheticLambda0 bubbleStackView$$ExternalSyntheticLambda0 = new BubbleStackView$$ExternalSyntheticLambda0(8);
        bubbleStackView$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mAnimateInFlyout = bubbleStackView$$ExternalSyntheticLambda0;
        this.mFlyout.postDelayed(bubbleStackView$$ExternalSyntheticLambda0, 200L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$animateInFlyoutForBubble$51(Bubble bubble) {
        if (isExpanded() || bubble.getIconView() == null) {
            return;
        }
        BubbleStackView$$ExternalSyntheticLambda0 bubbleStackView$$ExternalSyntheticLambda0 = new BubbleStackView$$ExternalSyntheticLambda0(13);
        bubbleStackView$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        int visibility = this.mFlyout.getVisibility();
        BubbleFlyoutView bubbleFlyoutView = this.mFlyout;
        if (visibility == 0) {
            bubbleFlyoutView.animateUpdate(bubble.getFlyoutMessage(), this.mStackAnimationController.getStackPosition(), !bubble.showDot(), bubble.getIconView().getDotCenter(), this.mAfterFlyoutHidden);
        } else {
            bubbleFlyoutView.setVisibility(4);
            this.mFlyout.setupFlyoutStartingAsDot(bubble.getFlyoutMessage(), this.mStackAnimationController.getStackPosition(), this.mStackAnimationController.isStackOnLeftSide(), bubble.getIconView().getDotColor(), bubbleStackView$$ExternalSyntheticLambda0, this.mAfterFlyoutHidden, bubble.getIconView().getDotCenter(), !bubble.showDot());
        }
        this.mFlyout.bringToFront();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$animateOverflowExpansion$38(AnimatableScaleMatrix animatableScaleMatrix, ArrayMap arrayMap) {
        this.mExpandedViewContainer.setAnimationMatrix(this.mExpandedViewContainerMatrix);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$animateOverflowExpansion$39() {
        this.mExpandedViewContainer.setAnimationMatrix(null);
        afterExpandedViewAnimation();
        BubbleExpandedView expandedView = getExpandedView();
        if (expandedView != null) {
            expandedView.setSurfaceZOrderedOnTop(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$animateSwitchBubbles$43() throws PackageManager.NameNotFoundException {
        this.mExpandedViewTemporarilyHidden = false;
        this.mIsBubbleSwitchAnimating = false;
        this.mExpandedViewContainer.setAnimationMatrix(null);
        BubbleExpandedView expandedView = getExpandedView();
        if (expandedView != null) {
            expandedView.setSurfaceZOrderedOnTop(false);
            expandedView.setAnimating(false);
            applyExpandedContentAfterAnimation(expandedView, "animateSwitchBubbles");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$animateSwitchBubbles$44(Runnable runnable) {
        Runnable runnable2 = this.mAfterTransitionRunnable;
        if (runnable2 != null) {
            runnable2.run();
            this.mAfterTransitionRunnable = null;
        }
        if (runnable != null) {
            runnable.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$animateSwitchBubbles$45(AnimatableScaleMatrix animatableScaleMatrix, ArrayMap arrayMap) {
        this.mExpandedViewContainer.setAnimationMatrix(this.mExpandedViewContainerMatrix);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$animateSwitchBubbles$46(Runnable runnable, Runnable runnable2) {
        if (!this.mIsExpanded) {
            this.mIsBubbleSwitchAnimating = false;
            return;
        }
        PhysicsAnimator.getInstance(this.mExpandedViewContainerMatrix).cancel();
        PhysicsAnimator physicsAnimatorSpring = PhysicsAnimator.getInstance(this.mExpandedViewContainerMatrix).spring(AnimatableScaleMatrix.SCALE_X, AnimatableScaleMatrix.getAnimatableValueForScaleFactor(1.0f), this.mScaleInSpringConfig).spring(AnimatableScaleMatrix.SCALE_Y, AnimatableScaleMatrix.getAnimatableValueForScaleFactor(1.0f), this.mScaleInSpringConfig);
        BubbleStackView$$ExternalSyntheticLambda10 bubbleStackView$$ExternalSyntheticLambda10 = new BubbleStackView$$ExternalSyntheticLambda10(2);
        bubbleStackView$$ExternalSyntheticLambda10.f$0 = this;
        VarHandle.storeStoreFence();
        PhysicsAnimator physicsAnimatorAddUpdateListener = physicsAnimatorSpring.addUpdateListener(bubbleStackView$$ExternalSyntheticLambda10);
        Objects.requireNonNull(runnable);
        int i = 3;
        BubbleStackView$$ExternalSyntheticLambda16 bubbleStackView$$ExternalSyntheticLambda16 = new BubbleStackView$$ExternalSyntheticLambda16(i);
        bubbleStackView$$ExternalSyntheticLambda16.f$0 = runnable;
        VarHandle.storeStoreFence();
        PhysicsAnimator physicsAnimatorWithEndActions = physicsAnimatorAddUpdateListener.withEndActions(bubbleStackView$$ExternalSyntheticLambda16);
        Objects.requireNonNull(runnable2);
        BubbleStackView$$ExternalSyntheticLambda16 bubbleStackView$$ExternalSyntheticLambda162 = new BubbleStackView$$ExternalSyntheticLambda16(i);
        bubbleStackView$$ExternalSyntheticLambda162.f$0 = runnable2;
        VarHandle.storeStoreFence();
        physicsAnimatorWithEndActions.withEndOrCancelActions(bubbleStackView$$ExternalSyntheticLambda162).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$expandBubble$33() {
        if (this.mIsExpanded && getExpandedView() != null) {
            maybeShowManageEdu();
        }
        updateOverflowDotVisibility(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$expandBubble$34(boolean z, float f, AnimatableScaleMatrix animatableScaleMatrix, ArrayMap arrayMap) {
        BubbleViewProvider bubbleViewProvider = this.mExpandedBubble;
        if (bubbleViewProvider == null || bubbleViewProvider.getIconView() == null) {
            return;
        }
        BubbleViewProvider bubbleViewProvider2 = this.mExpandedBubble;
        this.mExpandedViewContainerMatrix.postTranslate((z ? bubbleViewProvider2.getIconView().getTranslationY() : bubbleViewProvider2.getIconView().getTranslationX()) - f, 0.0f);
        this.mExpandedViewContainer.setAnimationMatrix(this.mExpandedViewContainerMatrix);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$expandBubble$35() throws PackageManager.NameNotFoundException {
        this.mExpandedViewContainer.setAnimationMatrix(null);
        afterExpandedViewAnimation();
        BubbleExpandedView expandedView = getExpandedView();
        if (expandedView != null) {
            expandedView.setSurfaceZOrderedOnTop(false);
            applyExpandedContentAfterAnimation(expandedView, "expandBubble");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$expandBubble$36() {
        Runnable runnable = this.mAfterTransitionRunnable;
        if (runnable != null) {
            runnable.run();
            this.mAfterTransitionRunnable = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$expandBubble$37(boolean z, float f) {
        this.mExpandedViewAlphaAnimator.start();
        PhysicsAnimator.getInstance(this.mExpandedViewContainerMatrix).cancel();
        PhysicsAnimator physicsAnimatorSpring = PhysicsAnimator.getInstance(this.mExpandedViewContainerMatrix).spring(AnimatableScaleMatrix.SCALE_X, AnimatableScaleMatrix.getAnimatableValueForScaleFactor(1.0f), this.mScaleInSpringConfig).spring(AnimatableScaleMatrix.SCALE_Y, AnimatableScaleMatrix.getAnimatableValueForScaleFactor(1.0f), this.mScaleInSpringConfig);
        BubbleStackView$$ExternalSyntheticLambda1 bubbleStackView$$ExternalSyntheticLambda1 = new BubbleStackView$$ExternalSyntheticLambda1();
        bubbleStackView$$ExternalSyntheticLambda1.f$0 = this;
        bubbleStackView$$ExternalSyntheticLambda1.f$1 = z;
        bubbleStackView$$ExternalSyntheticLambda1.f$2 = f;
        VarHandle.storeStoreFence();
        PhysicsAnimator physicsAnimatorAddUpdateListener = physicsAnimatorSpring.addUpdateListener(bubbleStackView$$ExternalSyntheticLambda1);
        BubbleStackView$$ExternalSyntheticLambda0 bubbleStackView$$ExternalSyntheticLambda0 = new BubbleStackView$$ExternalSyntheticLambda0(3);
        bubbleStackView$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        PhysicsAnimator physicsAnimatorWithEndActions = physicsAnimatorAddUpdateListener.withEndActions(bubbleStackView$$ExternalSyntheticLambda0);
        BubbleStackView$$ExternalSyntheticLambda0 bubbleStackView$$ExternalSyntheticLambda02 = new BubbleStackView$$ExternalSyntheticLambda0(9);
        bubbleStackView$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        physicsAnimatorWithEndActions.withEndOrCancelActions(bubbleStackView$$ExternalSyntheticLambda02).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getExpandedBubbleCleanupRunnable$55(Bubble bubble) {
        if (this.mBubbleData.hasOverflowBubbleWithKey(bubble.getKey())) {
            bubble.cleanupExpandedView();
        } else {
            bubble.cleanupViews();
        }
        bubble.setIsCleanupDeferred(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$hideExpandedViewIfNeeded$31(AnimatableScaleMatrix animatableScaleMatrix, ArrayMap arrayMap) {
        this.mExpandedViewContainer.setAnimationMatrix(this.mExpandedViewContainerMatrix);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0() {
        animateFlyoutCollapsed(true, 0.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$1(DynamicAnimation dynamicAnimation, boolean z, float f, float f2) {
        float f3 = this.mFlyoutDragDeltaX;
        BubbleFlyoutView bubbleFlyoutView = this.mFlyout;
        if (f3 == 0.0f) {
            bubbleFlyoutView.postDelayed(this.mHideFlyout, 5000L);
        } else {
            bubbleFlyoutView.hideFlyout();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$11() {
        if (!this.mTemporarilyInvisible || this.mFlyout.getVisibility() == 0) {
            this.mBubbleContainer.animate().translationX(0.0f).start();
            return;
        }
        boolean zIsStackOnLeftSide = this.mStackAnimationController.isStackOnLeftSide();
        BubblePositioner bubblePositioner = this.mPositioner;
        if (zIsStackOnLeftSide) {
            this.mBubbleContainer.animate().translationX(-(this.mBubbleSize + (bubblePositioner.getAvailableRect().left - this.mPositioner.getScreenRect().left))).start();
        } else {
            this.mBubbleContainer.animate().translationX(this.mBubbleSize - (bubblePositioner.getAvailableRect().right - this.mPositioner.getScreenRect().right)).start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$12() {
        if (this.mFlyout.getVisibility() == 0 || this.mIsDraggingStack || isExpansionAnimating() || isExpanded() || isStackEduVisible()) {
            return;
        }
        int i = this.mBubbleSize;
        float f = i - (i * PERCENT_HIDDEN_WHEN_STASHED);
        boolean zIsStackOnLeftSide = this.mStackAnimationController.isStackOnLeftSide();
        BubblePositioner bubblePositioner = this.mPositioner;
        if (zIsStackOnLeftSide) {
            this.mBubbleContainer.animate().translationX(-(f + (bubblePositioner.getAvailableRect().left - this.mPositioner.getScreenRect().left))).start();
        } else {
            this.mBubbleContainer.animate().translationX(f - (bubblePositioner.getAvailableRect().right - this.mPositioner.getScreenRect().right)).start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$2() {
        if (getBubbleCount() == 0) {
            this.mExpandedViewTemporarilyHidden = false;
            this.mManager.onAllBubblesAnimatedOut();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$3() throws Resources.NotFoundException {
        showManageMenu(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$4(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) throws Resources.NotFoundException {
        RelativeStackPosition relativeStackPosition;
        if (shouldDeferDisplaySizeChanged()) {
            return;
        }
        BubbleLog.d("Apply bubble display size: view=%dx%d target=%dx%d", Integer.valueOf(getWidth()), Integer.valueOf(getHeight()), Integer.valueOf(this.mPositioner.getScreenRect().width()), Integer.valueOf(this.mPositioner.getScreenRect().height()));
        onDisplaySizeChanged();
        this.mExpandedAnimationController.updateResources();
        if (!this.mIsExpanded) {
            this.mExpandedAnimationController.onOrientationChanged();
        }
        this.mStackAnimationController.updateResources();
        this.mBubbleOverflow.updateResources();
        if (!isStackEduVisible() && (relativeStackPosition = this.mRelativeStackPositionBeforeRotation) != null) {
            this.mStackAnimationController.setStackPosition(relativeStackPosition);
            this.mRelativeStackPositionBeforeRotation = null;
        }
        if (this.mIsExpanded) {
            hideFlyoutImmediate();
            this.mExpandedViewContainer.setAlpha(0.0f);
            updateExpandedView();
            updateOverflowVisibility();
            updatePointerPosition(false);
            requestUpdate();
            if (this.mShowingManage) {
                BubbleStackView$$ExternalSyntheticLambda0 bubbleStackView$$ExternalSyntheticLambda0 = new BubbleStackView$$ExternalSyntheticLambda0(15);
                bubbleStackView$$ExternalSyntheticLambda0.f$0 = this;
                VarHandle.storeStoreFence();
                post(bubbleStackView$$ExternalSyntheticLambda0);
            } else {
                showManageMenu(false);
            }
            PointF expandedBubbleXY = this.mPositioner.getExpandedBubbleXY(getBubbleIndex(this.mExpandedBubble), getState());
            BubblePositioner bubblePositioner = this.mPositioner;
            float expandedViewY = bubblePositioner.getExpandedViewY(this.mExpandedBubble, bubblePositioner.showBubblesVertically() ? expandedBubbleXY.y : expandedBubbleXY.x);
            this.mExpandedViewContainer.setTranslationX(0.0f);
            this.mExpandedViewContainer.setTranslationY(expandedViewY);
            this.mExpandedViewContainer.setAlpha(1.0f);
            for (int i9 = 0; i9 < this.mBubbleContainer.getChildCount(); i9++) {
                View childAt = this.mBubbleContainer.getChildAt(i9);
                PointF expandedBubbleXY2 = this.mPositioner.getExpandedBubbleXY(i9, getState());
                childAt.setTranslationX(expandedBubbleXY2.x);
                childAt.setTranslationY(expandedBubbleXY2.y);
            }
            updatePointerPosition(this.mPositioner.isImeVisible());
        }
        this.mRotationInProgress = false;
        removeOnLayoutChangeListener(this.mOrientationChangedListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$5(float f, ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        DismissView dismissView = this.mDismissView;
        if (dismissView != null) {
            dismissView.setPivotX((dismissView.getRight() - this.mDismissView.getLeft()) / 2.0f);
            this.mDismissView.setPivotY((r0.getBottom() - this.mDismissView.getTop()) / 2.0f);
            float fMax = Math.max(fFloatValue, f);
            this.mDismissView.getCircle().setScaleX(fMax);
            this.mDismissView.getCircle().setScaleY(fMax);
        }
        View view = this.mViewBeingDismissed;
        if (view != null) {
            view.setAlpha(Math.max(fFloatValue, 0.7f));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$6(View view) throws Resources.NotFoundException {
        if (this.mShowingManage) {
            showManageMenu(false);
        } else if (isManageEduVisible()) {
            this.mManageEduView.hide();
        } else if (isStackEduVisible()) {
            this.mStackEduView.hide(false);
        } else if (this.mBubbleData.isExpanded()) {
            this.mBubbleData.setExpanded(false);
        } else {
            maybeShowStackEdu();
        }
        onDraggingEnded();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$7(ValueAnimator valueAnimator) {
        BubbleExpandedView expandedView = getExpandedView();
        if (expandedView != null) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            expandedView.setContentAlpha(fFloatValue);
            expandedView.setBackgroundAlpha(fFloatValue);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$8(ValueAnimator valueAnimator) {
        if (this.mExpandedViewTemporarilyHidden) {
            return;
        }
        this.mAnimatingOutSurfaceView.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onDisplaySizeChanged$20() throws Resources.NotFoundException {
        showManageMenu(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onThemeChanged$19() throws Resources.NotFoundException {
        showManageMenu(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$removeBubble$23(Bubble bubble, BadgedImageView badgedImageView, BubbleExpandedView bubbleExpandedView, BubbleViewProvider bubbleViewProvider) {
        this.mRemovingLastBubbleWhileExpanded = false;
        boolean zHasBubbleInStackWithKey = this.mBubbleData.hasBubbleInStackWithKey(bubble.getKey());
        Bubble bubbleInStackWithKey = this.mBubbleData.getBubbleInStackWithKey(bubble.getKey());
        boolean z = true;
        boolean z2 = (badgedImageView == null || badgedImageView.getParent() == null || (bubbleInStackWithKey != null && bubbleInStackWithKey.getIconView() == badgedImageView)) ? false : true;
        boolean z3 = bubbleExpandedView != null && (bubbleInStackWithKey == null || bubbleInStackWithKey.getExpandedView() != bubbleExpandedView);
        if (zHasBubbleInStackWithKey && !z2) {
            z = false;
        }
        if (z) {
            if (badgedImageView != null) {
                this.mBubbleContainer.removeView(badgedImageView);
            }
            if (z3) {
                this.mExpandedViewContainer.removeView(bubbleExpandedView);
            }
        } else if (bubbleExpandedView != null) {
            bubbleExpandedView.setContentAlpha(1.0f);
            bubbleExpandedView.setBackgroundAlpha(1.0f);
        }
        this.mExpandedViewContainer.setAnimationMatrix(null);
        this.mExpandedViewTemporarilyHidden = false;
        if (z) {
            bubble.cleanupViews();
        }
        if (bubbleViewProvider != this.mExpandedBubble || zHasBubbleInStackWithKey) {
            return;
        }
        this.mExpandedBubble = null;
        updateExpandedView();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$screenshotAnimatingOutBubbleIntoSurface$58(Consumer consumer) {
        consumer.accept(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$screenshotAnimatingOutBubbleIntoSurface$59(Consumer consumer) {
        BubbleStackView$$ExternalSyntheticLambda16 bubbleStackView$$ExternalSyntheticLambda16 = new BubbleStackView$$ExternalSyntheticLambda16(0);
        bubbleStackView$$ExternalSyntheticLambda16.f$0 = consumer;
        VarHandle.storeStoreFence();
        post(bubbleStackView$$ExternalSyntheticLambda16);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$screenshotAnimatingOutBubbleIntoSurface$60(Consumer consumer) {
        ScreenCaptureInternal.ScreenshotHardwareBuffer screenshotHardwareBuffer = this.mAnimatingOutBubbleBuffer;
        if (screenshotHardwareBuffer == null || screenshotHardwareBuffer.getHardwareBuffer() == null || this.mAnimatingOutBubbleBuffer.getHardwareBuffer().isClosed()) {
            consumer.accept(Boolean.FALSE);
            return;
        }
        if (!this.mIsExpanded || !this.mAnimatingOutSurfaceReady) {
            consumer.accept(Boolean.FALSE);
            return;
        }
        this.mAnimatingOutSurfaceView.getHolder().getSurface().attachAndQueueBufferWithColorSpace(this.mAnimatingOutBubbleBuffer.getHardwareBuffer(), this.mAnimatingOutBubbleBuffer.getColorSpace());
        this.mAnimatingOutSurfaceView.setAlpha(1.0f);
        if (!isJumpcutBubbleSwitching()) {
            this.mExpandedViewContainer.setVisibility(4);
        }
        SurfaceSynchronizer surfaceSynchronizer = this.mSurfaceSynchronizer;
        BubbleStackView$$ExternalSyntheticLambda39 bubbleStackView$$ExternalSyntheticLambda39 = new BubbleStackView$$ExternalSyntheticLambda39(1);
        bubbleStackView$$ExternalSyntheticLambda39.f$0 = this;
        bubbleStackView$$ExternalSyntheticLambda39.f$1 = consumer;
        VarHandle.storeStoreFence();
        surfaceSynchronizer.syncSurfaceAndRun(bubbleStackView$$ExternalSyntheticLambda39);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setExpanded$29(Boolean bool) {
        if (bool.booleanValue() || !this.mIsExpanded) {
            return;
        }
        startMonitoringSwipeUpGesture();
    }

    private /* synthetic */ void lambda$setExpanded$30(boolean z, boolean z2) throws Resources.NotFoundException, PackageManager.NameNotFoundException {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BUBBLES, -8723217789550772871L, 0L, null);
        }
        if (!isAttachedToWindow()) {
            Log.w("Bubbles", "onImeHidden runnable running but we're not attached.");
        }
        if (z) {
            animateCollapse();
            showManageMenu(false);
            logBubbleEvent(this.mExpandedBubble, 4);
            this.mSessionTracker.log(BubbleSessionTracker.SessionEvent.Ended.forFloatingBubble());
        } else if (this.mBubbleData.isExpanded()) {
            expand(z2);
            logBubbleEvent(this.mExpandedBubble, 3);
            logBubbleEvent(this.mExpandedBubble, 15);
            this.mSessionTracker.log(BubbleSessionTracker.SessionEvent.Started.forFloatingBubble(BubbleSessionTracker.getBubblePackageForLogging(this.mExpandedBubble)));
            BubbleStackViewManager bubbleStackViewManager = this.mManager;
            BubbleStackView$$ExternalSyntheticLambda18 bubbleStackView$$ExternalSyntheticLambda18 = new BubbleStackView$$ExternalSyntheticLambda18();
            bubbleStackView$$ExternalSyntheticLambda18.f$0 = this;
            VarHandle.storeStoreFence();
            bubbleStackViewManager.checkNotificationPanelExpandedState(bubbleStackView$$ExternalSyntheticLambda18);
        } else {
            BubbleLog.d("BubbleStackView onImeHidden runnable running. Wanted to animate expand but we are collapsed");
        }
        notifyExpansionChanged(this.mExpandedBubble, this.mIsExpanded);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setImeVisible$47(boolean z) {
        updatePointerPosition(false);
        afterExpandedViewAnimation();
        this.mExpandedViewContainer.setVisibility(0);
        this.mExpandedViewAnimationController.animateForImeVisibilityChange(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setSelectedBubble$26(BubbleViewProvider bubbleViewProvider, Boolean bool) {
        this.mAnimatingOutSurfaceContainer.setVisibility(bool.booleanValue() ? 0 : 4);
        showNewlySelectedBubble(bubbleViewProvider);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setUpManageMenu$14(View view) throws Resources.NotFoundException {
        BubbleLog.d("BubbleStackView.onDismissBubbleMenuClicked() CLICK");
        showManageMenu(false);
        dismissBubbleIfExists(this.mBubbleData.getSelectedBubble());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setUpManageMenu$15(View view) throws Resources.NotFoundException {
        showManageMenu(false);
        this.mUnbubbleConversationCallback.accept(this.mBubbleData.getSelectedBubble().getKey());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setUpManageMenu$16(View view) throws Resources.NotFoundException {
        showManageMenu(false);
        BubbleViewProvider selectedBubble = this.mBubbleData.getSelectedBubble();
        if (selectedBubble == null || !this.mBubbleData.hasBubbleInStackWithKey(selectedBubble.getKey())) {
            return;
        }
        Bubble bubble = (Bubble) selectedBubble;
        Intent settingsIntent = bubble.getSettingsIntent(((FrameLayout) this).mContext);
        this.mBubbleData.setExpanded(false);
        ((FrameLayout) this).mContext.startActivityAsUser(settingsIntent, bubble.getUser());
        logBubbleEvent(selectedBubble, 9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setUpManageMenu$17(View view) throws Resources.NotFoundException {
        BubbleLog.d("BubbleStackView.onMoveToFullScreenClicked() CLICK");
        showManageMenu(false);
        BubbleExpandedView expandedView = getExpandedView();
        if (expandedView == null || expandedView.getTaskView() == null) {
            return;
        }
        expandedView.getTaskView().moveToFullscreen();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setUpOverflow$13(View view) {
        this.mBubbleData.setShowingOverflow(true);
        this.mBubbleData.setSelectedBubble(this.mBubbleOverflow);
        this.mBubbleData.setExpanded(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showExpandedViewIfNeeded$32(AnimatableScaleMatrix animatableScaleMatrix, ArrayMap arrayMap) {
        this.mExpandedViewContainer.setAnimationMatrix(this.mExpandedViewContainerMatrix);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showManageMenu$52(boolean z) {
        if (z) {
            return;
        }
        this.mManageMenuScrim.setVisibility(4);
        this.mManageMenuScrim.setTranslationZ(0.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showManageMenu$53() {
        this.mManageMenu.getChildAt(0).requestAccessibilityFocus();
        BubbleExpandedView expandedView = getExpandedView();
        if (expandedView != null) {
            expandedView.updateObscuredTouchableRegion();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showManageMenu$54() {
        this.mManageMenu.setVisibility(4);
        BubbleExpandedView expandedView = getExpandedView();
        if (expandedView != null) {
            expandedView.updateObscuredTouchableRegion();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showNewlySelectedBubble$27(BubbleViewProvider bubbleViewProvider, boolean z, BubbleViewProvider bubbleViewProvider2) {
        if (bubbleViewProvider != null && !z) {
            bubbleViewProvider.setTaskViewVisibility(false);
        }
        updateExpandedBubble(bubbleViewProvider, getExpandedBubbleCleanupRunnable(bubbleViewProvider));
        requestUpdate();
        logBubbleEvent(bubbleViewProvider, 4);
        logBubbleEvent(bubbleViewProvider2, 3);
        this.mSessionTracker.log(BubbleSessionTracker.SessionEvent.SwitchedBubble.forFloatingBubble(BubbleSessionTracker.getBubblePackageForLogging(bubbleViewProvider2)));
        notifyExpansionChanged(bubbleViewProvider, false);
        notifyExpansionChanged(bubbleViewProvider2, true);
    }

    private /* synthetic */ void lambda$showNewlySelectedBubble$28(boolean z, BubbleViewProvider bubbleViewProvider, BubbleViewProvider bubbleViewProvider2) {
        if (!z) {
            this.mExpandedViewContainer.setAlpha(0.0f);
        }
        SurfaceSynchronizer surfaceSynchronizer = this.mSurfaceSynchronizer;
        BubbleStackView$$ExternalSyntheticLambda63 bubbleStackView$$ExternalSyntheticLambda63 = new BubbleStackView$$ExternalSyntheticLambda63();
        bubbleStackView$$ExternalSyntheticLambda63.f$0 = this;
        bubbleStackView$$ExternalSyntheticLambda63.f$1 = bubbleViewProvider;
        bubbleStackView$$ExternalSyntheticLambda63.f$2 = z;
        bubbleStackView$$ExternalSyntheticLambda63.f$3 = bubbleViewProvider2;
        VarHandle.storeStoreFence();
        surfaceSynchronizer.syncSurfaceAndRun(bubbleStackView$$ExternalSyntheticLambda63);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateBubbleOrderInternal$24(List list) {
        int i = 0;
        for (int i2 = 0; i2 < list.size(); i2++) {
            Bubble bubble = (Bubble) list.get(i2);
            if (getBubbleIndex(bubble) >= 0) {
                this.mBubbleContainer.reorderView(bubble.getIconView(), i);
                i++;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$updateBubbleOrderInternal$25(Bubble bubble) {
        return getBubbleIndex(bubble) >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateExpandedBubble$57(boolean z, Runnable runnable) {
        int i = 1;
        if (this.mExpandedViewContainer.getChildCount() > 1) {
            FrameLayout frameLayout = this.mExpandedViewContainer;
            frameLayout.removeViews(0, frameLayout.getChildCount() - 1);
        }
        ShellExecutor shellExecutor = this.mMainExecutor;
        BubbleStackView$$ExternalSyntheticLambda17 bubbleStackView$$ExternalSyntheticLambda17 = new BubbleStackView$$ExternalSyntheticLambda17(i);
        bubbleStackView$$ExternalSyntheticLambda17.f$0 = this;
        bubbleStackView$$ExternalSyntheticLambda17.f$1 = z;
        bubbleStackView$$ExternalSyntheticLambda17.f$2 = runnable;
        VarHandle.storeStoreFence();
        shellExecutor.execute(bubbleStackView$$ExternalSyntheticLambda17);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$updateExpandedViewDirection$22(int i, Bubble bubble) {
        if (bubble.getExpandedView() != null) {
            bubble.getExpandedView().setLayoutDirection(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$updateExpandedViewTheme$21(Bubble bubble) {
        if (bubble.getExpandedView() != null) {
            bubble.getExpandedView().applyThemeAttrs();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateOverflowDotVisibility$18(boolean z) {
        this.mBubbleOverflow.setVisible(z ? 0 : 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void logBubbleEvent(BubbleViewProvider bubbleViewProvider, int i) {
        this.mBubbleData.logBubbleEvent(bubbleViewProvider, i, (bubbleViewProvider == null || !(bubbleViewProvider instanceof Bubble)) ? "null" : ((Bubble) bubbleViewProvider).getPackageName(), getBubbleCount(), getBubbleIndex(bubbleViewProvider), getNormalizedXPosition(), getNormalizedYPosition());
    }

    private void maybeShowManageEdu() {
        if (shouldShowManageEdu()) {
            if (this.mManageEduView == null) {
                ManageEducationView manageEducationView = new ManageEducationView(((FrameLayout) this).mContext, this.mPositioner);
                this.mManageEduView = manageEducationView;
                addView(manageEducationView);
            }
            showManageEdu();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean maybeShowStackEdu() {
        if (!shouldShowStackEdu() || isExpanded()) {
            return false;
        }
        if (this.mStackEduView == null) {
            BubbleStackViewManager bubbleStackViewManager = this.mManager;
            Objects.requireNonNull(bubbleStackViewManager);
            BubbleStackView$$ExternalSyntheticLambda4 bubbleStackView$$ExternalSyntheticLambda4 = new BubbleStackView$$ExternalSyntheticLambda4();
            bubbleStackView$$ExternalSyntheticLambda4.f$0 = bubbleStackViewManager;
            VarHandle.storeStoreFence();
            this.mStackEducationViewManager = bubbleStackView$$ExternalSyntheticLambda4;
            StackEducationView stackEducationView = new StackEducationView(((FrameLayout) this).mContext, this.mPositioner, this.mStackEducationViewManager);
            this.mStackEduView = stackEducationView;
            addView(stackEducationView);
        }
        return showStackEdu();
    }

    private void moveStackToPosition(float f, float f2) {
        boolean zIsExpanded = isExpanded();
        StackAnimationController stackAnimationController = this.mStackAnimationController;
        if (zIsExpanded) {
            stackAnimationController.setStackPosition(new PointF(f, f2));
        } else {
            stackAnimationController.springStackAfterFling(f, f2);
        }
    }

    private void notifyExpansionChanged(BubbleViewProvider bubbleViewProvider, boolean z) {
        Bubbles.BubbleExpandListener bubbleExpandListener = this.mExpandListener;
        if (bubbleExpandListener == null || bubbleViewProvider == null) {
            return;
        }
        bubbleExpandListener.onBubbleExpandChanged(z, bubbleViewProvider.getKey());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onDraggingEnded() {
        this.mIsDraggingStack = false;
        this.mMagnetizedObject = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean passEventToMagnetizedObject(MotionEvent motionEvent) {
        MagnetizedObject<?> magnetizedObject = this.mMagnetizedObject;
        return magnetizedObject != null && magnetizedObject.maybeConsumeMotionEvent(motionEvent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void releaseAnimatingOutBubbleBuffer() {
        ScreenCaptureInternal.ScreenshotHardwareBuffer screenshotHardwareBuffer = this.mAnimatingOutBubbleBuffer;
        if (screenshotHardwareBuffer == null || screenshotHardwareBuffer.getHardwareBuffer().isClosed()) {
            return;
        }
        this.mAnimatingOutBubbleBuffer.getHardwareBuffer().close();
    }

    private void requestUpdate() {
        if (this.mViewUpdatedRequested || this.mIsExpansionAnimating) {
            return;
        }
        this.mViewUpdatedRequested = true;
        getViewTreeObserver().addOnPreDrawListener(this.mViewUpdater);
        invalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void resetDismissAnimator() {
        this.mDismissBubbleAnimator.removeAllListeners();
        this.mDismissBubbleAnimator.cancel();
        View view = this.mViewBeingDismissed;
        if (view != null) {
            view.setAlpha(1.0f);
            this.mViewBeingDismissed = null;
        }
        DismissView dismissView = this.mDismissView;
        if (dismissView != null) {
            dismissView.getCircle().setScaleX(1.0f);
            this.mDismissView.getCircle().setScaleY(1.0f);
        }
    }

    private void screenshotAnimatingOutBubbleIntoSurface(Consumer<Boolean> consumer) {
        float paddingLeft;
        BubbleExpandedView expandedView = getExpandedView();
        if (!this.mIsExpanded || expandedView == null) {
            consumer.accept(Boolean.FALSE);
            return;
        }
        if (this.mAnimatingOutBubbleBuffer != null) {
            releaseAnimatingOutBubbleBuffer();
        }
        try {
            this.mAnimatingOutBubbleBuffer = expandedView.snapshotActivitySurface();
        } catch (Exception e) {
            Log.wtf("Bubbles", e);
            consumer.accept(Boolean.FALSE);
        }
        ScreenCaptureInternal.ScreenshotHardwareBuffer screenshotHardwareBuffer = this.mAnimatingOutBubbleBuffer;
        if (screenshotHardwareBuffer == null || screenshotHardwareBuffer.getHardwareBuffer() == null) {
            consumer.accept(Boolean.FALSE);
            return;
        }
        PhysicsAnimator.getInstance(this.mAnimatingOutSurfaceContainer).cancel();
        this.mAnimatingOutSurfaceContainer.setScaleX(1.0f);
        this.mAnimatingOutSurfaceContainer.setScaleY(1.0f);
        if (this.mPositioner.showBubblesVertically() && this.mStackOnLeftOrWillBe) {
            paddingLeft = this.mPositioner.getPointerSize() + this.mExpandedViewContainer.getPaddingLeft();
        } else {
            paddingLeft = this.mExpandedViewContainer.getPaddingLeft();
        }
        this.mAnimatingOutSurfaceContainer.setTranslationX(paddingLeft);
        this.mAnimatingOutSurfaceContainer.setTranslationY(0.0f);
        this.mAnimatingOutSurfaceContainer.setTranslationY(expandedView.getTaskViewLocationOnScreen()[1] - this.mAnimatingOutSurfaceView.getLocationOnScreen()[1]);
        this.mAnimatingOutSurfaceView.getLayoutParams().width = this.mAnimatingOutBubbleBuffer.getHardwareBuffer().getWidth();
        this.mAnimatingOutSurfaceView.getLayoutParams().height = this.mAnimatingOutBubbleBuffer.getHardwareBuffer().getHeight();
        this.mAnimatingOutSurfaceView.requestLayout();
        BubbleStackView$$ExternalSyntheticLambda39 bubbleStackView$$ExternalSyntheticLambda39 = new BubbleStackView$$ExternalSyntheticLambda39(0);
        bubbleStackView$$ExternalSyntheticLambda39.f$0 = this;
        bubbleStackView$$ExternalSyntheticLambda39.f$1 = consumer;
        VarHandle.storeStoreFence();
        post(bubbleStackView$$ExternalSyntheticLambda39);
    }

    private void setExpanded(boolean z, boolean z2) throws Resources.NotFoundException, PackageManager.NameNotFoundException {
        if (!z) {
            releaseAnimatingOutBubbleBuffer();
            stopMonitoringSwipeUpGesture();
        }
        this.mSysuiProxyProvider.getSysuiProxy().onStackExpandChanged(z);
        boolean z3 = this.mIsExpanded;
        if (z == z3) {
            return;
        }
        if (this.mPositioner.isImeVisible()) {
            hideCurrentInputMethod();
            lambda$setExpanded$30(z3, z2);
        } else {
            this.mManager.clearImeHiddenRunnable();
            lambda$setExpanded$30(z3, z2);
        }
    }

    private void setUpDismissView() throws Resources.NotFoundException {
        if (this.mDismissView != null) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled[0]) {
                ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, -2967535126400715584L, 0L, null);
            }
            removeView(this.mDismissView);
        }
        DismissView dismissView = new DismissView(getContext());
        this.mDismissView = dismissView;
        DismissViewUtils.setup(dismissView);
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.bubble_elevation);
        addView(this.mDismissView);
        this.mDismissView.setElevation(dimensionPixelSize);
        this.mMagneticTarget = new MagnetizedObject.MagneticTarget(this.mDismissView.getCircle(), Settings.Secure.getInt(getContext().getContentResolver(), "bubble_dismiss_radius", this.mBubbleSize * 2));
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, -2417714293875984264L, 5L, Long.valueOf(this.mDismissView.hashCode()), Long.valueOf(this.mMagneticTarget.hashCode()));
        }
        this.mBubbleContainer.bringToFront();
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private void setUpFlyout() {
        BubbleFlyoutView bubbleFlyoutView = this.mFlyout;
        if (bubbleFlyoutView != null) {
            removeView(bubbleFlyoutView);
        }
        BubbleFlyoutView bubbleFlyoutView2 = new BubbleFlyoutView(getContext(), this.mPositioner);
        this.mFlyout = bubbleFlyoutView2;
        bubbleFlyoutView2.setVisibility(8);
        this.mFlyout.setOnClickListener(this.mFlyoutClickListener);
        this.mFlyout.setOnTouchListener(this.mFlyoutTouchListener);
        addView(this.mFlyout, new FrameLayout.LayoutParams(-2, -2));
    }

    private void setUpManageMenu() {
        ViewGroup viewGroup = this.mManageMenu;
        if (viewGroup != null) {
            removeView(viewGroup);
        }
        ViewGroup viewGroup2 = (ViewGroup) LayoutInflater.from(getContext()).inflate(R.layout.bubble_manage_menu, (ViewGroup) this, false);
        this.mManageMenu = viewGroup2;
        viewGroup2.setVisibility(4);
        this.mManageMenu.getBackground().setColorFilter(((FrameLayout) this).mContext.getColor(android.R.color.ripple_material_dark), PorterDuff.Mode.SRC_IN);
        PhysicsAnimator.getInstance(this.mManageMenu).setDefaultSpringConfig(this.mManageSpringConfig);
        this.mManageMenu.setOutlineProvider(new ViewOutlineProvider() { // from class: com.android.wm.shell.bubbles.BubbleStackView.15
            @Override // android.view.ViewOutlineProvider
            public void getOutline(View view, Outline outline) {
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), BubbleStackView.this.mCornerRadius);
            }
        });
        this.mManageMenu.setClipToOutline(true);
        View viewFindViewById = this.mManageMenu.findViewById(R.id.bubble_manage_menu_dismiss_container);
        BubbleStackView$$ExternalSyntheticLambda24 bubbleStackView$$ExternalSyntheticLambda24 = new BubbleStackView$$ExternalSyntheticLambda24(2);
        bubbleStackView$$ExternalSyntheticLambda24.f$0 = this;
        VarHandle.storeStoreFence();
        viewFindViewById.setOnClickListener(bubbleStackView$$ExternalSyntheticLambda24);
        View viewFindViewById2 = this.mManageMenu.findViewById(R.id.bubble_manage_menu_dont_bubble_container);
        BubbleStackView$$ExternalSyntheticLambda24 bubbleStackView$$ExternalSyntheticLambda242 = new BubbleStackView$$ExternalSyntheticLambda24(3);
        bubbleStackView$$ExternalSyntheticLambda242.f$0 = this;
        VarHandle.storeStoreFence();
        viewFindViewById2.setOnClickListener(bubbleStackView$$ExternalSyntheticLambda242);
        this.mManageDontBubbleView = (ViewGroup) this.mManageMenu.findViewById(R.id.bubble_manage_menu_dont_bubble_container);
        ViewGroup viewGroup3 = (ViewGroup) this.mManageMenu.findViewById(R.id.bubble_manage_menu_settings_container);
        this.mManageSettingsView = viewGroup3;
        BubbleStackView$$ExternalSyntheticLambda24 bubbleStackView$$ExternalSyntheticLambda243 = new BubbleStackView$$ExternalSyntheticLambda24(4);
        bubbleStackView$$ExternalSyntheticLambda243.f$0 = this;
        VarHandle.storeStoreFence();
        viewGroup3.setOnClickListener(bubbleStackView$$ExternalSyntheticLambda243);
        this.mManageSettingsIcon = (ImageView) this.mManageMenu.findViewById(R.id.bubble_manage_menu_settings_icon);
        this.mManageSettingsText = (TextView) this.mManageMenu.findViewById(R.id.bubble_manage_menu_settings_name);
        View viewFindViewById3 = this.mManageMenu.findViewById(R.id.bubble_manage_menu_fullscreen_container);
        if (BubbleFlagHelper.enableBubbleToFullscreen()) {
            viewFindViewById3.setVisibility(0);
            BubbleStackView$$ExternalSyntheticLambda24 bubbleStackView$$ExternalSyntheticLambda244 = new BubbleStackView$$ExternalSyntheticLambda24(5);
            bubbleStackView$$ExternalSyntheticLambda244.f$0 = this;
            VarHandle.storeStoreFence();
            viewFindViewById3.setOnClickListener(bubbleStackView$$ExternalSyntheticLambda244);
        } else {
            viewFindViewById3.setVisibility(8);
        }
        this.mManageMenu.setLayoutDirection(3);
        addView(this.mManageMenu);
        TextView textView = (TextView) findViewById(R.id.manage_dismiss);
        TypefaceUtils.FontFamily fontFamily = TypefaceUtils.FontFamily.GSF_LABEL_LARGE;
        TypefaceUtils.setTypeface(textView, fontFamily);
        TypefaceUtils.setTypeface((TextView) findViewById(R.id.manage_dont_bubble), fontFamily);
        TypefaceUtils.setTypeface(this.mManageSettingsText, fontFamily);
        TypefaceUtils.setTypeface((TextView) findViewById(R.id.bubble_manage_menu_fullscreen_title), fontFamily);
    }

    private void setUpOverflow() {
        resetOverflowView();
        PhysicsAnimationLayout physicsAnimationLayout = this.mBubbleContainer;
        BadgedImageView iconView = this.mBubbleOverflow.getIconView();
        int childCount = this.mBubbleContainer.getChildCount();
        int i = this.mBubbleSize;
        physicsAnimationLayout.addView(iconView, childCount, new FrameLayout.LayoutParams(i, i));
        updateOverflow();
        BadgedImageView iconView2 = this.mBubbleOverflow.getIconView();
        BubbleStackView$$ExternalSyntheticLambda24 bubbleStackView$$ExternalSyntheticLambda24 = new BubbleStackView$$ExternalSyntheticLambda24(1);
        bubbleStackView$$ExternalSyntheticLambda24.f$0 = this;
        VarHandle.storeStoreFence();
        iconView2.setOnClickListener(bubbleStackView$$ExternalSyntheticLambda24);
    }

    private boolean shouldDeferDisplaySizeChanged() {
        Rect screenRect = this.mPositioner.getScreenRect();
        if (this.mIsExpanded || !isLaidOut()) {
            return false;
        }
        return (getWidth() == screenRect.width() && getHeight() == screenRect.height()) ? false : true;
    }

    private boolean shouldShowFlyout(Bubble bubble) {
        Bubble.FlyoutMessage flyoutMessage = bubble.getFlyoutMessage();
        BadgedImageView iconView = bubble.getIconView();
        if (flyoutMessage != null && flyoutMessage.message != null && bubble.showFlyout() && !isStackEduVisible() && !isExpanded() && !this.mIsExpansionAnimating && !this.mIsGestureInProgress && this.mBubbleToExpandAfterFlyoutCollapse == null && iconView != null) {
            return true;
        }
        if (iconView == null || this.mFlyout.getVisibility() == 0) {
            return false;
        }
        iconView.removeDotSuppressionFlag(BadgedImageView.SuppressionFlag.FLYOUT_VISIBLE);
        return false;
    }

    private boolean shouldShowManageEdu() {
        if (!isChat()) {
            return false;
        }
        boolean z = (!getPrefBoolean("HasSeenBubblesManageOnboarding") || BubbleDebugConfig.forceShowUserEducation(((FrameLayout) this).mContext)) && getExpandedView() != null;
        if (!z || !BubbleDebugConfig.neverShowUserEducation(((FrameLayout) this).mContext)) {
            BubbleLog.d("BubbleStackView.shouldShowManageEdu() shouldShow=%b", Boolean.valueOf(z));
            return z;
        }
        Log.w("Bubbles", "Want to show manage edu, but it is forced hidden");
        BubbleLog.d("BubbleStackView.shouldShowManageEdu() Want to show manage edu, but it is forced hidden");
        return false;
    }

    private boolean shouldShowStackEdu() {
        if (!isChat()) {
            return false;
        }
        boolean z = !getPrefBoolean("HasSeenBubblesOnboarding") || BubbleDebugConfig.forceShowUserEducation(((FrameLayout) this).mContext);
        BubbleLog.d("BubbleStackView.shouldShowStackEdu() Show stack edu=%b", Boolean.valueOf(z));
        if (!z || !BubbleDebugConfig.neverShowUserEducation(((FrameLayout) this).mContext)) {
            return z;
        }
        Log.w("Bubbles", "Want to show stack edu, but it is forced hidden");
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showExpandedViewIfNeeded() {
        if (this.mExpandedViewTemporarilyHidden) {
            this.mExpandedViewTemporarilyHidden = false;
            PhysicsAnimator physicsAnimatorSpring = PhysicsAnimator.getInstance(this.mExpandedViewContainerMatrix).spring(AnimatableScaleMatrix.SCALE_X, AnimatableScaleMatrix.getAnimatableValueForScaleFactor(1.0f), this.mScaleOutSpringConfig).spring(AnimatableScaleMatrix.SCALE_Y, AnimatableScaleMatrix.getAnimatableValueForScaleFactor(1.0f), this.mScaleOutSpringConfig);
            BubbleStackView$$ExternalSyntheticLambda10 bubbleStackView$$ExternalSyntheticLambda10 = new BubbleStackView$$ExternalSyntheticLambda10(0);
            bubbleStackView$$ExternalSyntheticLambda10.f$0 = this;
            VarHandle.storeStoreFence();
            physicsAnimatorSpring.addUpdateListener(bubbleStackView$$ExternalSyntheticLambda10).start();
            this.mExpandedViewAlphaAnimator.start();
        }
    }

    private void showManageEdu() {
        BubbleExpandedView expandedView = getExpandedView();
        if (expandedView == null) {
            return;
        }
        this.mManageEduView.show(expandedView, this.mStackAnimationController.isStackOnLeftSide());
    }

    private void showNewlySelectedBubble(BubbleViewProvider bubbleViewProvider) {
        if (BubbleFlagHelper.enableCreateAnyBubble() && this.mExpandedBubble != null && bubbleViewProvider.getKey().equals(this.mExpandedBubble.getKey())) {
            return;
        }
        BubbleViewProvider bubbleViewProvider2 = this.mExpandedBubble;
        this.mExpandedBubble = bubbleViewProvider;
        this.mExpandedViewAnimationController.setExpandedView(getExpandedView());
        String key = bubbleViewProvider2 != null ? bubbleViewProvider2.getKey() : "null";
        BubbleViewProvider bubbleViewProvider3 = this.mExpandedBubble;
        BubbleLog.d("BubbleStackView.showNewlySelectedBubble() b=%s, previouslySelected=%s, mIsExpanded=%b", bubbleViewProvider3 != null ? bubbleViewProvider3.getKey() : "null", key, Boolean.valueOf(this.mIsExpanded));
        if (this.mIsExpanded) {
            boolean zIsJumpcutBubbleSwitching = isJumpcutBubbleSwitching();
            if (this.mPositioner.isImeVisible()) {
                hideCurrentInputMethod();
            }
            lambda$showNewlySelectedBubble$28(zIsJumpcutBubbleSwitching, bubbleViewProvider2, bubbleViewProvider);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showScrim(boolean z, final Runnable runnable) {
        AnimatorListenerAdapter animatorListenerAdapter = new AnimatorListenerAdapter() { // from class: com.android.wm.shell.bubbles.BubbleStackView.16
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                BubbleStackView.this.mScrimAnimation = null;
                Runnable runnable2 = runnable;
                if (runnable2 != null) {
                    runnable2.run();
                }
            }
        };
        ViewPropertyAnimator viewPropertyAnimator = this.mScrimAnimation;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
        View view = this.mScrim;
        if (z) {
            ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
            this.mScrimAnimation = viewPropertyAnimatorAnimate;
            viewPropertyAnimatorAnimate.setInterpolator(Interpolators.ALPHA_IN).alpha(BubbleConstants.FLOATING_BUBBLE_EXPANDED_SCRIM_ALPHA).setListener(animatorListenerAdapter).start();
        } else {
            ViewPropertyAnimator viewPropertyAnimatorAnimate2 = view.animate();
            this.mScrimAnimation = viewPropertyAnimatorAnimate2;
            viewPropertyAnimatorAnimate2.alpha(0.0f).setInterpolator(Interpolators.ALPHA_OUT).setListener(animatorListenerAdapter).start();
        }
    }

    private boolean showStackEdu() {
        this.mBubbleContainer.bringToFront();
        PointF startPosition = this.mPositioner.getStartPosition(this.mStackAnimationController.isStackOnLeftSide() ? BubblePositioner.StackPinnedEdge.LEFT : BubblePositioner.StackPinnedEdge.RIGHT);
        this.mStackAnimationController.springStackAfterFling(startPosition.x, startPosition.y);
        return this.mStackEduView.show(startPosition);
    }

    private void stopMonitoringSwipeUpGestureInternal() {
        BubblesNavBarGestureTracker bubblesNavBarGestureTracker = this.mBubblesNavBarGestureTracker;
        if (bubblesNavBarGestureTracker != null) {
            this.mBubblesNavBarGestureTracker = null;
            bubblesNavBarGestureTracker.stop();
            setOnTouchListener(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateBadges(boolean z) {
        int bubbleCount = getBubbleCount();
        for (int i = 0; i < bubbleCount; i++) {
            BadgedImageView badgedImageView = (BadgedImageView) this.mBubbleContainer.getChildAt(i);
            if (this.mIsExpanded) {
                badgedImageView.showDotAndBadge(this.mPositioner.showBubblesVertically() && !this.mStackOnLeftOrWillBe);
            } else if (z) {
                boolean z2 = this.mStackOnLeftOrWillBe;
                if (i == 0) {
                    badgedImageView.showDotAndBadge(!z2);
                } else {
                    badgedImageView.hideDotAndBadge(!z2);
                }
            }
        }
    }

    private void updateBubbleOrderInternal(List<Bubble> list, boolean z) {
        BubbleStackView$$ExternalSyntheticLambda13 bubbleStackView$$ExternalSyntheticLambda13 = new BubbleStackView$$ExternalSyntheticLambda13(0);
        bubbleStackView$$ExternalSyntheticLambda13.f$0 = this;
        bubbleStackView$$ExternalSyntheticLambda13.f$1 = list;
        VarHandle.storeStoreFence();
        if (this.mIsExpanded || isExpansionAnimating()) {
            bubbleStackView$$ExternalSyntheticLambda13.run();
            updateBadges(false);
            updateBubbleShadows(true);
        } else {
            Stream<Bubble> stream = list.stream();
            BubbleStackView$$ExternalSyntheticLambda14 bubbleStackView$$ExternalSyntheticLambda14 = new BubbleStackView$$ExternalSyntheticLambda14();
            bubbleStackView$$ExternalSyntheticLambda14.f$0 = this;
            VarHandle.storeStoreFence();
            this.mStackAnimationController.animateReorder((List) stream.filter(bubbleStackView$$ExternalSyntheticLambda14).map(new BubbleStackView$$ExternalSyntheticLambda15()).collect(Collectors.toList()), bubbleStackView$$ExternalSyntheticLambda13);
        }
        if (z) {
            updatePointerPosition(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateBubbleShadows(boolean z) {
        int childCount = this.mBubbleContainer.getChildCount();
        for (int i = 0; i < childCount; i++) {
            BadgedImageView badgedImageView = (BadgedImageView) this.mBubbleContainer.getChildAt(i);
            boolean zEquals = BubbleOverflow.KEY.equals(badgedImageView.getKey());
            MagnetizedObject<?> magnetizedObject = this.mMagnetizedObject;
            if (magnetizedObject == null || !magnetizedObject.getUnderlyingObject().equals(badgedImageView)) {
                badgedImageView.setZ(this.mPositioner.getZTranslation(i, zEquals, z));
            } else {
                badgedImageView.setZ((this.mPositioner.getMaxBubbles() * this.mBubbleElevation) + 1);
            }
        }
    }

    private void updateExpandedBubble(BubbleViewProvider bubbleViewProvider, Runnable runnable) {
        BubbleExpandedView expandedView = getExpandedView();
        if (!this.mIsExpanded || expandedView == null) {
            this.mExpandedViewContainer.removeAllViews();
            return;
        }
        if (expandedView.getParent() == this.mExpandedViewContainer) {
            return;
        }
        int i = 0;
        boolean z = !this.mIsExpansionAnimating && isJumpcutBubbleSwitching();
        expandedView.setContentVisibility(z);
        expandedView.setAnimating(!this.mIsExpansionAnimating);
        this.mExpandedViewContainerMatrix.setScaleX(0.0f);
        this.mExpandedViewContainerMatrix.setScaleY(0.0f);
        this.mExpandedViewContainerMatrix.setTranslate(0.0f, 0.0f);
        if (z) {
            this.mExpandedViewContainer.addView(expandedView);
            updateExpandedView();
        } else {
            if (bubbleViewProvider == null || !BubbleOverflow.KEY.equals(bubbleViewProvider.getKey())) {
                this.mExpandedViewContainer.setVisibility(4);
                this.mExpandedViewContainer.setAlpha(0.0f);
            }
            this.mExpandedViewContainer.addView(expandedView);
        }
        if (this.mIsExpansionAnimating) {
            FrameLayout frameLayout = this.mExpandedViewContainer;
            frameLayout.removeViews(0, frameLayout.getChildCount() - 1);
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        this.mIsBubbleSwitchAnimating = true;
        SurfaceSynchronizer surfaceSynchronizer = this.mSurfaceSynchronizer;
        BubbleStackView$$ExternalSyntheticLambda17 bubbleStackView$$ExternalSyntheticLambda17 = new BubbleStackView$$ExternalSyntheticLambda17(i);
        bubbleStackView$$ExternalSyntheticLambda17.f$0 = this;
        bubbleStackView$$ExternalSyntheticLambda17.f$1 = z;
        bubbleStackView$$ExternalSyntheticLambda17.f$2 = runnable;
        VarHandle.storeStoreFence();
        surfaceSynchronizer.syncSurfaceAndRun(bubbleStackView$$ExternalSyntheticLambda17);
    }

    private void updateExpandedStackForIme(boolean z) {
        this.mExpandedViewAnimationController.animateForImeVisibilityChange(z);
        BubbleExpandedView expandedView = getExpandedView();
        if (expandedView != null) {
            expandedView.setImeVisible(z);
        }
        if (!this.mPositioner.showBubblesVertically() || expandedView == null) {
            return;
        }
        float expandedViewY = this.mPositioner.getExpandedViewY(this.mExpandedBubble, this.mPositioner.getExpandedBubbleXY(getState().selectedIndex, getState()).y);
        if (!expandedView.isUsingMaxHeight()) {
            this.mExpandedViewContainer.animate().translationY(expandedViewY);
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < this.mBubbleContainer.getChildCount(); i++) {
            arrayList.add(ObjectAnimator.ofFloat(this.mBubbleContainer.getChildAt(i), (Property<View, Float>) FrameLayout.TRANSLATION_Y, this.mPositioner.getExpandedBubbleXY(i, getState()).y));
        }
        updatePointerPosition(true);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(arrayList);
        animatorSet.start();
    }

    private void updateOverflow() {
        BadgedImageView iconView;
        this.mBubbleOverflow.update();
        if (this.mShowingOverflow && (iconView = this.mBubbleOverflow.getIconView()) != null) {
            ViewGroup viewGroup = (ViewGroup) iconView.getParent();
            if (viewGroup != null && viewGroup != this.mBubbleContainer) {
                Log.w("Bubbles", "Found an unexpected parent for the overflow icon before reordering. Removing it directly. Parent = " + viewGroup);
                if (viewGroup instanceof PhysicsAnimationLayout) {
                    ((PhysicsAnimationLayout) viewGroup).removeViewNoAnimation(iconView);
                } else {
                    viewGroup.removeView(iconView);
                }
            }
            this.mBubbleContainer.reorderView(iconView, r1.getChildCount() - 1);
        }
        updateOverflowVisibility();
    }

    private void updateOverflowDotVisibility(boolean z) {
        if (this.mShowingOverflow && this.mBubbleOverflow.showDot()) {
            BadgedImageView iconView = this.mBubbleOverflow.getIconView();
            float f = z ? 1.0f : 0.0f;
            BubbleStackView$$ExternalSyntheticLambda6 bubbleStackView$$ExternalSyntheticLambda6 = new BubbleStackView$$ExternalSyntheticLambda6(1);
            bubbleStackView$$ExternalSyntheticLambda6.f$0 = this;
            bubbleStackView$$ExternalSyntheticLambda6.f$1 = z;
            VarHandle.storeStoreFence();
            iconView.animateDotScale(f, bubbleStackView$$ExternalSyntheticLambda6);
        }
    }

    private void updateOverflowVisibility() {
        this.mBubbleOverflow.setVisible((this.mShowingOverflow && (this.mIsExpanded || this.mBubbleData.isShowingOverflow())) ? 0 : 8);
    }

    private void updatePointerPosition(boolean z) {
        int bubbleIndex;
        BubbleExpandedView expandedView = getExpandedView();
        BubbleViewProvider bubbleViewProvider = this.mExpandedBubble;
        if (bubbleViewProvider == null || expandedView == null || (bubbleIndex = getBubbleIndex(bubbleViewProvider)) == -1) {
            return;
        }
        PointF expandedBubbleXY = this.mPositioner.getExpandedBubbleXY(bubbleIndex, getState());
        expandedView.setPointerPosition(this.mPositioner.showBubblesVertically() ? expandedBubbleXY.y : expandedBubbleXY.x, this.mStackOnLeftOrWillBe, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateSystemGestureExcludeRects() {
        Rect rect = this.mSystemGestureExclusionRects.get(0);
        if (getBubbleCount() <= 0) {
            rect.setEmpty();
            this.mBubbleContainer.setSystemGestureExclusionRects(Collections.EMPTY_LIST);
        } else {
            View childAt = this.mBubbleContainer.getChildAt(0);
            rect.set(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom());
            rect.offset((int) (childAt.getTranslationX() + 0.5f), (int) (childAt.getTranslationY() + 0.5f));
            this.mBubbleContainer.setSystemGestureExclusionRects(this.mSystemGestureExclusionRects);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateTemporarilyInvisibleAnimation(boolean z) {
        removeCallbacks(this.mAnimateTemporarilyInvisibleImmediate);
        if (this.mIsDraggingStack) {
            return;
        }
        postDelayed(this.mAnimateTemporarilyInvisibleImmediate, (!(this.mTemporarilyInvisible && this.mFlyout.getVisibility() != 0) || z) ? 0L : 1000L);
    }

    private void updateUserEdu() {
        if (isStackEduVisible() && !this.mStackEduView.isHiding()) {
            removeView(this.mStackEduView);
            BubbleStackViewManager bubbleStackViewManager = this.mManager;
            Objects.requireNonNull(bubbleStackViewManager);
            BubbleStackView$$ExternalSyntheticLambda4 bubbleStackView$$ExternalSyntheticLambda4 = new BubbleStackView$$ExternalSyntheticLambda4();
            bubbleStackView$$ExternalSyntheticLambda4.f$0 = bubbleStackViewManager;
            VarHandle.storeStoreFence();
            this.mStackEducationViewManager = bubbleStackView$$ExternalSyntheticLambda4;
            StackEducationView stackEducationView = new StackEducationView(((FrameLayout) this).mContext, this.mPositioner, this.mStackEducationViewManager);
            this.mStackEduView = stackEducationView;
            addView(stackEducationView);
            showStackEdu();
        }
        if (isManageEduVisible()) {
            removeView(this.mManageEduView);
            ManageEducationView manageEducationView = new ManageEducationView(((FrameLayout) this).mContext, this.mPositioner);
            this.mManageEduView = manageEducationView;
            addView(manageEducationView);
            showManageEdu();
        }
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public void addBubble(Bubble bubble) {
        boolean z = getBubbleCount() == 0;
        if (z && shouldShowStackEdu()) {
            this.mStackAnimationController.setStackPosition(this.mPositioner.getDefaultStartPosition());
        }
        if (bubble.getIconView() == null) {
            return;
        }
        if (z && bubble.isNote() && !this.mPositioner.hasUserModifiedDefaultPosition()) {
            PointF defaultStartPosition = this.mPositioner.getDefaultStartPosition(true);
            this.mStackOnLeftOrWillBe = this.mPositioner.isStackOnLeft(defaultStartPosition);
            this.mStackAnimationController.setStackPosition(defaultStartPosition);
            this.mExpandedAnimationController.setCollapsePoint(defaultStartPosition);
        } else if (z) {
            this.mStackOnLeftOrWillBe = this.mStackAnimationController.isStackOnLeftSide();
        }
        bubble.getIconView().setTranslationX(this.mStackAnimationController.getStackPosition().x);
        if (bubble.getIconView().getParent() != null) {
            this.mBubbleContainer.removeViewNoAnimation(bubble.getIconView());
            bubble.getIconView().setAlpha(1.0f);
            bubble.getIconView().setVisibility(0);
            bubble.getIconView().setScaleX(1.0f);
            bubble.getIconView().setScaleY(1.0f);
        }
        this.mBubbleContainer.addView(bubble.getIconView(), 0, new FrameLayout.LayoutParams(this.mPositioner.getBubbleSize(), this.mPositioner.getBubbleSize()));
        bubble.getIconView().setDotBadgeOnLeft(!this.mStackOnLeftOrWillBe);
        bubble.getIconView().setOnClickListener(this.mBubbleClickListener);
        bubble.getIconView().setOnTouchListener(this.mBubbleTouchListener);
        updateBubbleShadows(this.mIsExpanded);
        animateInFlyoutForBubble(bubble);
        requestUpdate();
        logBubbleEvent(bubble, 1);
    }

    @Override // com.android.wm.shell.bubbles.BubbleExpandedViewTransitionAnimator
    public void animateConvert(SurfaceControl.Transaction transaction, Rect rect, float f, SurfaceControl surfaceControl, SurfaceControl surfaceControl2, Runnable runnable) {
        Runnable runnable2;
        BubbleViewProvider bubbleViewProvider = this.mExpandedBubble;
        int i = 1;
        if (bubbleViewProvider == null) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, 6874488538396176994L, 0L, null);
                return;
            }
            return;
        }
        BubbleExpandedView expandedView = bubbleViewProvider.getExpandedView();
        if (expandedView == null) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, -4853393481667627937L, 0L, null);
                return;
            }
            return;
        }
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, -6894818063807465705L, 0L, null);
        }
        if (this.mIsExpansionAnimating) {
            BubbleStackView$$ExternalSyntheticLambda8 bubbleStackView$$ExternalSyntheticLambda8 = new BubbleStackView$$ExternalSyntheticLambda8(i);
            bubbleStackView$$ExternalSyntheticLambda8.f$0 = this;
            bubbleStackView$$ExternalSyntheticLambda8.f$1 = runnable;
            VarHandle.storeStoreFence();
            cancelAllExpandCollapseSwitchAnimations();
            this.mExpandedViewContainer.setVisibility(0);
            runnable2 = bubbleStackView$$ExternalSyntheticLambda8;
        } else {
            runnable2 = runnable;
        }
        this.mIsBubbleSwitchAnimating = true;
        expandedView.setSurfaceZOrderedOnTop(true);
        expandedView.setContentAlpha(1.0f);
        expandedView.setBackgroundAlpha(1.0f);
        SurfaceControl surfaceControl3 = ((Bubble) this.mExpandedBubble).getTaskView().getSurfaceControl();
        Rect rect2 = new Rect();
        this.mPositioner.getTaskViewRestBounds(rect2);
        int i2 = rect.left;
        int i3 = rect2.left;
        int i4 = rect.top;
        int i5 = rect2.top;
        SizeChangeAnimation sizeChangeAnimation = new SizeChangeAnimation(new Rect(i2 - i3, i4 - i5, rect.right - i3, rect.bottom - i5), new Rect(0, 0, rect2.width(), rect2.height()), f, 1.0f);
        sizeChangeAnimation.initialize(expandedView, surfaceControl2, surfaceControl, transaction);
        BubbleStackView$$ExternalSyntheticLambda20 bubbleStackView$$ExternalSyntheticLambda20 = new BubbleStackView$$ExternalSyntheticLambda20();
        bubbleStackView$$ExternalSyntheticLambda20.f$0 = this;
        bubbleStackView$$ExternalSyntheticLambda20.f$1 = surfaceControl;
        bubbleStackView$$ExternalSyntheticLambda20.f$2 = expandedView;
        bubbleStackView$$ExternalSyntheticLambda20.f$3 = runnable2;
        VarHandle.storeStoreFence();
        ValueAnimator valueAnimatorBuildViewAnimator = sizeChangeAnimation.buildViewAnimator(expandedView, surfaceControl3, surfaceControl, bubbleStackView$$ExternalSyntheticLambda20);
        valueAnimatorBuildViewAnimator.setDuration(400L);
        valueAnimatorBuildViewAnimator.setInterpolator(Interpolators.EMPHASIZED);
        valueAnimatorBuildViewAnimator.start();
    }

    @Override // com.android.wm.shell.bubbles.BubbleExpandedViewTransitionAnimator
    public void animateExpand(BubbleViewProvider bubbleViewProvider, Runnable runnable) {
        if (!this.mIsExpanded || this.mIsExpansionAnimating) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, -6297452626749409262L, 0L, null);
            }
            this.mAfterTransitionRunnable = runnable;
        } else {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, 7875429602803332909L, 0L, null);
            }
            this.mAfterTransitionRunnable = null;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    @VisibleForTesting
    public void animateInFlyoutForBubble(Bubble bubble) {
        if (shouldShowFlyout(bubble)) {
            BubbleLog.d("BubbleStackView.animateFlyoutForBubble() %s", bubble.getKey());
            this.mFlyoutDragDeltaX = 0.0f;
            clearFlyoutOnHide();
            BubbleStackView$$ExternalSyntheticLambda11 bubbleStackView$$ExternalSyntheticLambda11 = new BubbleStackView$$ExternalSyntheticLambda11(1);
            bubbleStackView$$ExternalSyntheticLambda11.f$0 = this;
            bubbleStackView$$ExternalSyntheticLambda11.f$1 = bubble;
            VarHandle.storeStoreFence();
            this.mAfterFlyoutHidden = bubbleStackView$$ExternalSyntheticLambda11;
            bubble.getIconView().addDotSuppressionFlag(BadgedImageView.SuppressionFlag.FLYOUT_VISIBLE);
            BubbleStackView$$ExternalSyntheticLambda11 bubbleStackView$$ExternalSyntheticLambda112 = new BubbleStackView$$ExternalSyntheticLambda11(2);
            bubbleStackView$$ExternalSyntheticLambda112.f$0 = this;
            bubbleStackView$$ExternalSyntheticLambda112.f$1 = bubble;
            VarHandle.storeStoreFence();
            post(bubbleStackView$$ExternalSyntheticLambda112);
            this.mFlyout.removeCallbacks(this.mHideFlyout);
            this.mFlyout.postDelayed(this.mHideFlyout, 5000L);
            logBubbleEvent(bubble, 16);
        }
    }

    @Override // com.android.wm.shell.bubbles.BubbleExpandedViewTransitionAnimator
    public boolean canExpandView(BubbleViewProvider bubbleViewProvider) {
        BubbleTransitions.BubbleTransition currentTransition;
        if (this.mExpandedBubble != null && this.mIsExpanded && bubbleViewProvider.getKey().equals(this.mExpandedBubble.getKey())) {
            if (!ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
                return false;
            }
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, -2248925438865428374L, 0L, String.valueOf(bubbleViewProvider.getKey()));
            return false;
        }
        if ((bubbleViewProvider instanceof Bubble) && (currentTransition = ((Bubble) bubbleViewProvider).getCurrentTransition()) != null) {
            currentTransition.continueExpand();
        }
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, 1723399342912058334L, 0L, null);
        }
        return true;
    }

    @Override // com.android.wm.shell.bubbles.BubbleExpandedViewTransitionAnimator
    public WindowAnimationState cancelAnimation() {
        throw new IllegalStateException("cancelAnimation() should not be called if guarding flag is disabled");
    }

    public void cancelClipAnimation() {
        this.mExpandedViewAnimationController.cancelClipAnimation();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0 && motionEvent.getActionIndex() != this.mPointerIndexDown) {
            return false;
        }
        if (motionEvent.getAction() == 0) {
            this.mPointerIndexDown = motionEvent.getActionIndex();
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            this.mPointerIndexDown = -1;
        }
        boolean zDispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
        if (!zDispatchTouchEvent && !this.mIsExpanded && this.mIsGestureInProgress) {
            zDispatchTouchEvent = this.mBubbleTouchListener.onTouch(this, motionEvent);
        }
        boolean z = (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) ? false : true;
        this.mIsGestureInProgress = z;
        if (this.mShouldReorderBubblesAfterGestureCompletes && !z) {
            this.mShouldReorderBubblesAfterGestureCompletes = false;
            updateBubbleOrderInternal(this.mBubbleData.getBubbles(), false);
        }
        return zDispatchTouchEvent;
    }

    public void dump(PrintWriter printWriter) {
        printWriter.println("Stack view state:");
        String bubblesString = BubbleDebugConfig.formatBubblesString(getBubblesOnScreen(), getExpandedBubble());
        printWriter.println("  bubbles on screen:       ");
        printWriter.println(bubblesString);
        printWriter.print("  gestureInProgress:       ");
        printWriter.println(this.mIsGestureInProgress);
        printWriter.print("  showingDismiss:          ");
        printWriter.println(this.mDismissView.isShowing());
        printWriter.print("  isExpansionAnimating:    ");
        printWriter.println(this.mIsExpansionAnimating);
        printWriter.print("  expandedContainerVis:    ");
        printWriter.println(this.mExpandedViewContainer.getVisibility());
        printWriter.print("  expandedContainerAlpha:  ");
        printWriter.println(this.mExpandedViewContainer.getAlpha());
        printWriter.print("  expandedContainerMatrix: ");
        printWriter.println(this.mExpandedViewContainer.getAnimationMatrix());
        printWriter.print("  stack visibility :       ");
        printWriter.println(getVisibility());
        printWriter.print("  temporarilyInvisible:    ");
        printWriter.println(this.mTemporarilyInvisible);
        printWriter.print("  expandedViewTemporarilyHidden: ");
        printWriter.println(this.mExpandedViewTemporarilyHidden);
        printWriter.print("  imeVisible:              ");
        printWriter.println(this.mIsImeVisible);
        printWriter.print("  gesture tracker:         ");
        printWriter.println(this.mBubblesNavBarGestureTracker);
        printWriter.print("  is showing overflow:     ");
        printWriter.println(this.mShowingOverflow);
        this.mStackAnimationController.dump(printWriter);
        this.mExpandedAnimationController.dump(printWriter);
        this.mExpandedViewAnimationController.dump(printWriter);
        if (this.mExpandedBubble == null) {
            printWriter.println("Expanded bubble state: expanded bubble is null");
            return;
        }
        StringBuilder sbM = OplusLockIconView$$ExternalSyntheticOutline0.m("Expanded bubble state:", "  expandedBubbleKey: ", printWriter);
        sbM.append(this.mExpandedBubble.getKey());
        printWriter.println(sbM.toString());
        BubbleExpandedView expandedView = getExpandedView();
        if (expandedView == null) {
            printWriter.println("Expanded bubble view state: expanded bubble view is null");
            return;
        }
        printWriter.println("  expandedViewVis:    " + expandedView.getVisibility());
        printWriter.println("  expandedViewAlpha:  " + expandedView.getAlpha());
        printWriter.println("  expandedViewTaskId: " + expandedView.getTaskId());
        TaskView taskView = expandedView.getTaskView();
        if (taskView == null) {
            printWriter.println("  activityView is null");
            return;
        }
        printWriter.println("  activityViewVis:    " + taskView.getVisibility());
        printWriter.println("  activityViewAlpha:  " + taskView.getAlpha());
    }

    public int getBubbleCount() {
        int childCount = this.mBubbleContainer.getChildCount();
        return this.mShowingOverflow ? childCount - 1 : childCount;
    }

    public int getBubbleIndex(BubbleViewProvider bubbleViewProvider) {
        if (bubbleViewProvider == null) {
            return -1;
        }
        return this.mBubbleContainer.indexOfChild(bubbleViewProvider.getIconView());
    }

    public List<Bubble> getBubblesOnScreen() {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < getBubbleCount(); i++) {
            View childAt = this.mBubbleContainer.getChildAt(i);
            if (childAt instanceof BadgedImageView) {
                arrayList.add(this.mBubbleData.getBubbleInStackWithKey(((BadgedImageView) childAt).getKey()));
            }
        }
        return arrayList;
    }

    @VisibleForTesting
    public BubbleViewProvider getExpandedBubble() {
        return this.mExpandedBubble;
    }

    public float getNormalizedXPosition() {
        BigDecimal bigDecimal = new BigDecimal(this.mPositioner.getAvailableRect().width() > 0 ? getStackPosition().x / r0 : 0.0f);
        RoundingMode roundingMode = RoundingMode.CEILING;
        return bigDecimal.setScale(4, RoundingMode.HALF_UP).floatValue();
    }

    public float getNormalizedYPosition() {
        int iHeight = this.mPositioner.getAvailableRect().height();
        float f = 0.0f;
        float f2 = iHeight > 0 ? getStackPosition().y / iHeight : 0.0f;
        if (Float.isFinite(f2)) {
            f = f2;
        } else {
            Log.e("Bubbles", "Bubbles--> getNormalizedYPosition non-finite stackPosition=" + f2 + " y=" + getStackPosition().y + " height=" + iHeight + " bug:11954728");
        }
        BigDecimal bigDecimal = new BigDecimal(f);
        RoundingMode roundingMode = RoundingMode.CEILING;
        return bigDecimal.setScale(4, RoundingMode.HALF_UP).floatValue();
    }

    public PointF getStackPosition() {
        return this.mStackAnimationController.getStackPosition();
    }

    public StackViewState getState() {
        this.mStackViewState.numberOfBubbles = this.mBubbleContainer.getChildCount();
        this.mStackViewState.selectedIndex = getBubbleIndex(this.mExpandedBubble);
        StackViewState stackViewState = this.mStackViewState;
        stackViewState.onLeft = this.mStackOnLeftOrWillBe;
        return stackViewState;
    }

    public void getTouchableRegion(Rect rect) {
        if (isStackEduVisible()) {
            rect.set(0, 0, getWidth(), getHeight());
            return;
        }
        if (this.mIsExpanded) {
            this.mBubbleContainer.getBoundsOnScreen(rect);
            rect.bottom -= this.mPositioner.getImeHeight();
        } else if (getBubbleCount() > 0 || this.mBubbleData.isShowingOverflow()) {
            this.mBubbleContainer.getChildAt(0).getBoundsOnScreen(rect);
            int i = rect.top;
            int i2 = this.mBubbleTouchPadding;
            rect.top = i - i2;
            rect.left -= i2;
            rect.right += i2;
            rect.bottom += i2;
        }
        if (this.mFlyout.getVisibility() == 0) {
            Rect rect2 = new Rect();
            this.mFlyout.getBoundsOnScreen(rect2);
            rect.union(rect2);
        }
    }

    public void hideCurrentInputMethod() {
        this.mManager.hideCurrentInputMethod(null);
    }

    public void hideJumpcutClosingBubble(Bubble bubble) {
        if (bubble.getIconView() != null) {
            bubble.markAsPendingRemoval();
            this.mBubbleContainer.removeView(bubble.getIconView());
        }
    }

    @Override // com.android.wm.shell.bubbles.BubbleExpandedViewTransitionAnimator
    public boolean isExpanded() {
        return this.mIsExpanded;
    }

    public boolean isExpansionAnimating() {
        return this.mIsExpansionAnimating;
    }

    public boolean isJumpcutBubbleSwitching() {
        BubbleViewProvider bubbleViewProvider = this.mExpandedBubble;
        return (bubbleViewProvider instanceof Bubble) && ((Bubble) bubbleViewProvider).isJumpcutBubbleSwitching();
    }

    @VisibleForTesting
    public boolean isManageEduVisible() {
        ManageEducationView manageEducationView = this.mManageEduView;
        return manageEducationView != null && manageEducationView.getVisibility() == 0;
    }

    @VisibleForTesting
    public boolean isManageMenuDontBubbleVisible() {
        ViewGroup viewGroup = this.mManageDontBubbleView;
        return viewGroup != null && viewGroup.getVisibility() == 0;
    }

    @VisibleForTesting
    public boolean isManageMenuSettingsVisible() {
        ViewGroup viewGroup = this.mManageSettingsView;
        return viewGroup != null && viewGroup.getVisibility() == 0;
    }

    public boolean isRotationInProgress() {
        return this.mRotationInProgress;
    }

    @VisibleForTesting
    public boolean isStackEduVisible() {
        StackEducationView stackEducationView = this.mStackEduView;
        return stackEducationView != null && stackEducationView.getVisibility() == 0;
    }

    public boolean isSwitchAnimating() {
        return this.mIsBubbleSwitchAnimating;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        WindowManager windowManager = (WindowManager) ((FrameLayout) this).mContext.getSystemService(WindowManager.class);
        BubblePositioner bubblePositioner = this.mPositioner;
        Context context = ((FrameLayout) this).mContext;
        Objects.requireNonNull(windowManager);
        bubblePositioner.update(DeviceConfig.create(context, windowManager));
        getViewTreeObserver().addOnComputeInternalInsetsListener(this);
        getViewTreeObserver().addOnDrawListener(this.mSystemGestureExcludeUpdater);
    }

    public void onBackPressed() {
        if (this.mIsExpanded) {
            if (this.mShowingManage) {
                showManageMenu(false);
            } else if (isManageEduVisible()) {
                this.mManageEduView.hide();
            } else {
                this.mBubbleData.setExpanded(false);
            }
        }
    }

    public void onComputeInternalInsets(ViewTreeObserver.InternalInsetsInfo internalInsetsInfo) {
        internalInsetsInfo.setTouchableInsets(3);
        this.mTempRect.setEmpty();
        getTouchableRegion(this.mTempRect);
        internalInsetsInfo.touchableRegion.set(this.mTempRect);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnPreDrawListener(this.mViewUpdater);
        getViewTreeObserver().removeOnDrawListener(this.mSystemGestureExcludeUpdater);
        getViewTreeObserver().removeOnComputeInternalInsetsListener(this);
        stopMonitoringSwipeUpGesture();
    }

    public void onDisplaySizeChanged() {
        if (shouldDeferDisplaySizeChanged()) {
            addOnLayoutChangeListener(this.mOrientationChangedListener);
            BubbleLog.d("Defer bubble display size: view=%dx%d target=%dx%d", Integer.valueOf(getWidth()), Integer.valueOf(getHeight()), Integer.valueOf(this.mPositioner.getScreenRect().width()), Integer.valueOf(this.mPositioner.getScreenRect().height()));
            return;
        }
        updateOverflow();
        setUpFlyout();
        setUpDismissView();
        updateUserEdu();
        this.mBubbleSize = this.mPositioner.getBubbleSize();
        for (Bubble bubble : this.mBubbleData.getBubbles()) {
            if (bubble.getIconView() == null) {
                Log.w("Bubbles", "Display size changed. Icon null: " + bubble);
            } else {
                BadgedImageView iconView = bubble.getIconView();
                int i = this.mBubbleSize;
                iconView.setLayoutParams(new FrameLayout.LayoutParams(i, i));
                if (bubble.getExpandedView() != null) {
                    bubble.getExpandedView().updateDimensions();
                }
            }
        }
        if (this.mShowingOverflow) {
            BadgedImageView iconView2 = this.mBubbleOverflow.getIconView();
            int i2 = this.mBubbleSize;
            iconView2.setLayoutParams(new FrameLayout.LayoutParams(i2, i2));
        }
        this.mExpandedAnimationController.updateResources();
        this.mStackAnimationController.updateResources();
        this.mDismissView.updateResources();
        this.mMagneticTarget.setMagneticFieldRadiusPx(this.mBubbleSize * 2);
        if (!isStackEduVisible()) {
            this.mStackAnimationController.setStackPosition(new RelativeStackPosition(this.mPositioner.getRestingPosition(), this.mPositioner.getAllowableStackPositionRegion(getBubbleCount())));
        }
        if (this.mIsExpanded) {
            BubbleViewProvider bubbleViewProvider = this.mExpandedBubble;
            if (bubbleViewProvider instanceof Bubble) {
                Bubble bubble2 = (Bubble) bubbleViewProvider;
                if (bubble2.getTaskView() != null) {
                    Rect rect = new Rect();
                    this.mPositioner.getTaskViewRestBounds(rect);
                    bubble2.getTaskView().onLocationChanged(rect);
                }
            }
            updateExpandedView(true);
        }
        setUpManageMenu();
        if (this.mShowingManage) {
            BubbleStackView$$ExternalSyntheticLambda0 bubbleStackView$$ExternalSyntheticLambda0 = new BubbleStackView$$ExternalSyntheticLambda0(0);
            bubbleStackView$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            post(bubbleStackView$$ExternalSyntheticLambda0);
        }
    }

    public void onInitializeAccessibilityNodeInfoInternal(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfoInternal(accessibilityNodeInfo);
        setupLocalMenu(accessibilityNodeInfo);
    }

    public void onLayoutDirectionChanged(int i) {
        this.mManageMenu.setLayoutDirection(i);
        this.mFlyout.setLayoutDirection(i);
        StackEducationView stackEducationView = this.mStackEduView;
        if (stackEducationView != null) {
            stackEducationView.setLayoutDirection(i);
        }
        ManageEducationView manageEducationView = this.mManageEduView;
        if (manageEducationView != null) {
            manageEducationView.setLayoutDirection(i);
        }
        updateExpandedViewDirection(i);
    }

    public void onManageBubbleClicked() {
        showManageMenu(true);
    }

    public void onOrientationChanged() {
        this.mRelativeStackPositionBeforeRotation = new RelativeStackPosition(this.mPositioner.getRestingPosition(), this.mPositioner.getAllowableStackPositionRegion(getBubbleCount()));
        addOnLayoutChangeListener(this.mOrientationChangedListener);
        hideFlyoutImmediate();
    }

    public void onThemeChanged() {
        setUpFlyout();
        setUpManageMenu();
        setUpDismissView();
        updateOverflow();
        updateUserEdu();
        updateExpandedViewTheme();
        this.mScrim.setBackgroundDrawable(new ColorDrawable(getResources().getColor(android.R.color.system_neutral1_1000)));
        this.mManageMenuScrim.setBackgroundDrawable(new ColorDrawable(getResources().getColor(android.R.color.system_neutral1_1000)));
        if (this.mShowingManage) {
            BubbleStackView$$ExternalSyntheticLambda0 bubbleStackView$$ExternalSyntheticLambda0 = new BubbleStackView$$ExternalSyntheticLambda0(10);
            bubbleStackView$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            post(bubbleStackView$$ExternalSyntheticLambda0);
        }
    }

    public void onVerticalOffsetChanged(int i) {
        ViewGroup.LayoutParams layoutParams = this.mDismissView.getLayoutParams();
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            layoutParams2.bottomMargin = i;
            this.mDismissView.setLayoutParams(layoutParams2);
        }
        this.mMagneticTarget.setScreenVerticalOffset(i);
        this.mMagneticTarget.updateLocationOnScreen();
    }

    public void overrideCollapsed() {
        this.mIsExpanded = false;
    }

    public boolean performAccessibilityActionInternal(int i, Bundle bundle) {
        if (super.performAccessibilityActionInternal(i, bundle)) {
            return true;
        }
        RectF allowableStackPositionRegion = this.mPositioner.getAllowableStackPositionRegion(getBubbleCount());
        if (i == 1048576) {
            this.mBubbleData.dismissAll(6);
            return true;
        }
        if (i == 524288) {
            this.mBubbleData.setExpanded(false);
            return true;
        }
        if (i == 262144) {
            this.mBubbleData.setExpanded(true);
            return true;
        }
        if (i == R.id.action_move_top_left) {
            moveStackToPosition(allowableStackPositionRegion.left, allowableStackPositionRegion.top);
            return true;
        }
        if (i == R.id.action_move_top_right) {
            moveStackToPosition(allowableStackPositionRegion.right, allowableStackPositionRegion.top);
            return true;
        }
        if (i == R.id.action_move_bottom_left) {
            moveStackToPosition(allowableStackPositionRegion.left, allowableStackPositionRegion.bottom);
            return true;
        }
        if (i != R.id.action_move_bottom_right) {
            return false;
        }
        moveStackToPosition(allowableStackPositionRegion.right, allowableStackPositionRegion.bottom);
        return true;
    }

    @Override // com.android.wm.shell.bubbles.BubbleExpandedViewTransitionAnimator
    public BubbleViewProvider prepareConvertedView(BubbleViewProvider bubbleViewProvider) {
        BubbleViewProvider bubbleViewProvider2;
        if (!isExpanded() || (bubbleViewProvider2 = this.mExpandedBubble) == null || !bubbleViewProvider2.getKey().equals(BubbleOverflow.KEY)) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, 6697609237804628237L, 0L, null);
            }
            return null;
        }
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, -7756658014162567322L, 0L, null);
        }
        BubbleViewProvider bubbleViewProvider3 = this.mExpandedBubble;
        this.mExpandedBubble = bubbleViewProvider;
        BubbleExpandedView expandedView = bubbleViewProvider.getExpandedView();
        if (expandedView == null) {
            Path$$ExternalSyntheticBUOutline0.m$1("Can't animate bubble without an expanded view");
            return null;
        }
        this.mExpandedViewAnimationController.setExpandedView(expandedView);
        updateExpandedBubble(bubbleViewProvider3);
        updateExpandedView();
        expandedView.setAnimating(true);
        expandedView.setContentVisibility(true);
        expandedView.setSurfaceZOrderedOnTop(true);
        expandedView.setContentAlpha(0.0f);
        expandedView.setBackgroundAlpha(0.0f);
        expandedView.setVisibility(0);
        return bubbleViewProvider3;
    }

    public void removeBubble(Bubble bubble) {
        int bubbleIndex = getBubbleIndex(bubble);
        boolean z = getBubbleCount() == 1 && bubbleIndex >= 0;
        if (z && isExpanded()) {
            this.mRemovingLastBubbleWhileExpanded = true;
            BadgedImageView iconView = bubble.getIconView();
            BubbleExpandedView expandedView = bubble.getExpandedView();
            BubbleViewProvider bubbleViewProvider = this.mExpandedBubble;
            this.mStackAnimationController.onLastBubbleRemoved();
            BubbleStackView$$ExternalSyntheticLambda37 bubbleStackView$$ExternalSyntheticLambda37 = new BubbleStackView$$ExternalSyntheticLambda37();
            bubbleStackView$$ExternalSyntheticLambda37.f$0 = this;
            bubbleStackView$$ExternalSyntheticLambda37.f$1 = bubble;
            bubbleStackView$$ExternalSyntheticLambda37.f$2 = iconView;
            bubbleStackView$$ExternalSyntheticLambda37.f$3 = expandedView;
            bubbleStackView$$ExternalSyntheticLambda37.f$4 = bubbleViewProvider;
            VarHandle.storeStoreFence();
            showScrim(false, bubbleStackView$$ExternalSyntheticLambda37);
            logBubbleEvent(bubble, 5);
            return;
        }
        if (z) {
            this.mExpandedBubble = null;
            this.mStackAnimationController.onLastBubbleRemoved();
        }
        if (bubbleIndex < 0) {
            if (bubble.isSuppressed() || bubble.isPendingRemoval()) {
                bubble.cleanupViews();
                logBubbleEvent(bubble, 5);
                return;
            } else {
                Log.w("Bubbles", "was asked to remove Bubble, but didn't find the view! " + bubble);
                return;
            }
        }
        this.mBubbleContainer.removeViewAt(bubbleIndex);
        if (!bubble.isCleanupDeferred()) {
            if (z || !this.mBubbleData.hasOverflowBubbleWithKey(bubble.getKey())) {
                bubble.cleanupViews();
            } else {
                bubble.cleanupExpandedView();
            }
        }
        updateExpandedView();
        if (z && !isExpanded()) {
            updateStackPosition();
        }
        logBubbleEvent(bubble, 5);
    }

    @Override // com.android.wm.shell.bubbles.BubbleExpandedViewTransitionAnimator
    public void removeViewFromTransition(View view) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, -3169035151148761679L, 0L, null);
        }
    }

    public void resetOverflowView() {
        PhysicsAnimationLayout physicsAnimationLayout;
        BadgedImageView iconView = this.mBubbleOverflow.getIconView();
        if (iconView == null || (physicsAnimationLayout = (PhysicsAnimationLayout) iconView.getParent()) == null) {
            return;
        }
        physicsAnimationLayout.removeViewNoAnimation(iconView);
    }

    public void setBubbleSuppressed(Bubble bubble, boolean z) {
        if (z) {
            this.mBubbleContainer.removeViewAt(getBubbleIndex(bubble));
            updateExpandedView();
        } else {
            if (bubble.getIconView() == null) {
                return;
            }
            if (bubble.getIconView().getParent() != null) {
                Log.e("Bubbles", "Bubble is already added to parent. Can't unsuppress: " + bubble);
            } else {
                this.mBubbleContainer.addView(bubble.getIconView(), this.mBubbleData.getBubbles().indexOf(bubble), new FrameLayout.LayoutParams(this.mPositioner.getBubbleSize(), this.mPositioner.getBubbleSize()));
                updateBubbleShadows(this.mIsExpanded);
                requestUpdate();
            }
        }
    }

    public void setExpandListener(Bubbles.BubbleExpandListener bubbleExpandListener) {
        this.mExpandListener = bubbleExpandListener;
    }

    public void setFlyoutStateForDragLength(float f) {
        if (this.mFlyout.getWidth() <= 0) {
            return;
        }
        boolean zIsStackOnLeftSide = this.mStackAnimationController.isStackOnLeftSide();
        this.mFlyoutDragDeltaX = f;
        BubbleFlyoutView bubbleFlyoutView = this.mFlyout;
        if (zIsStackOnLeftSide) {
            f = -f;
        }
        float width = f / bubbleFlyoutView.getWidth();
        float width2 = 0.0f;
        this.mFlyout.setCollapsePercent(Math.min(1.0f, Math.max(0.0f, width)));
        if (width < 0.0f || width > 1.0f) {
            boolean z = false;
            boolean z2 = width > 1.0f;
            if ((zIsStackOnLeftSide && width > 1.0f) || (!zIsStackOnLeftSide && width < 0.0f)) {
                z = true;
            }
            width2 = (this.mFlyout.getWidth() / (FLYOUT_OVERSCROLL_ATTENUATION_FACTOR / (z2 ? 2 : 1))) * (z2 ? width - 1.0f : width * (-1.0f)) * (z ? -1 : 1);
        }
        BubbleFlyoutView bubbleFlyoutView2 = this.mFlyout;
        bubbleFlyoutView2.setTranslationX(bubbleFlyoutView2.getRestingTranslationX() + width2);
    }

    public void setImeVisible(boolean z, boolean z2) {
        if (this.mIsImeVisible == z) {
            if (this.mIsExpanded && z2) {
                updateExpandedStackForIme(z);
                return;
            }
            return;
        }
        this.mIsImeVisible = z;
        if ((this.mIsExpansionAnimating || this.mIsBubbleSwitchAnimating) && this.mIsExpanded) {
            ExpandedAnimationController expandedAnimationController = this.mExpandedAnimationController;
            BubbleStackView$$ExternalSyntheticLambda6 bubbleStackView$$ExternalSyntheticLambda6 = new BubbleStackView$$ExternalSyntheticLambda6(0);
            bubbleStackView$$ExternalSyntheticLambda6.f$0 = this;
            bubbleStackView$$ExternalSyntheticLambda6.f$1 = z;
            VarHandle.storeStoreFence();
            expandedAnimationController.expandFromStack(bubbleStackView$$ExternalSyntheticLambda6);
            return;
        }
        if (!this.mIsExpanded && getBubbleCount() > 0) {
            float fAnimateForImeVisibility = this.mStackAnimationController.animateForImeVisibility(z) - this.mStackAnimationController.getStackPosition().y;
            if (this.mFlyout.getVisibility() == 0) {
                PhysicsAnimator.getInstance(this.mFlyout).spring(DynamicAnimation.TRANSLATION_Y, this.mFlyout.getTranslationY() + fAnimateForImeVisibility, FLYOUT_IME_ANIMATION_SPRING_CONFIG).start();
            }
        }
        if (this.mIsExpanded) {
            updateExpandedStackForIme(z);
        }
    }

    public void setRotationInProgress(boolean z) {
        this.mRotationInProgress = z;
    }

    public void setSelectedBubble(BubbleViewProvider bubbleViewProvider) {
        if (bubbleViewProvider == null) {
            this.mBubbleData.setShowingOverflow(false);
            return;
        }
        if (this.mExpandedBubble == bubbleViewProvider) {
            return;
        }
        boolean zEquals = bubbleViewProvider.getKey().equals(BubbleOverflow.KEY);
        BubbleData bubbleData = this.mBubbleData;
        if (zEquals) {
            bubbleData.setShowingOverflow(true);
        } else {
            bubbleData.setShowingOverflow(false);
        }
        if (this.mIsExpanded && this.mIsExpansionAnimating) {
            cancelAllExpandCollapseSwitchAnimations();
        }
        showManageMenu(false);
        BubbleExpandedView expandedView = getExpandedView();
        if (!this.mIsExpanded || expandedView == null || this.mExpandedViewTemporarilyHidden) {
            showNewlySelectedBubble(bubbleViewProvider);
            return;
        }
        expandedView.setSurfaceZOrderedOnTop(true);
        try {
            BubbleStackView$$ExternalSyntheticLambda5 bubbleStackView$$ExternalSyntheticLambda5 = new BubbleStackView$$ExternalSyntheticLambda5();
            bubbleStackView$$ExternalSyntheticLambda5.f$0 = this;
            bubbleStackView$$ExternalSyntheticLambda5.f$1 = bubbleViewProvider;
            VarHandle.storeStoreFence();
            screenshotAnimatingOutBubbleIntoSurface(bubbleStackView$$ExternalSyntheticLambda5);
        } catch (Exception e) {
            showNewlySelectedBubble(bubbleViewProvider);
            Log.e("Bubbles", "setSelectedBubble screenshot failed", e);
        }
    }

    public void setTemporarilyInvisible(boolean z) {
        this.mTemporarilyInvisible = z;
        updateTemporarilyInvisibleAnimation(z);
    }

    public void setUnbubbleConversationCallback(Consumer<String> consumer) {
        this.mUnbubbleConversationCallback = consumer;
    }

    public void setupLocalMenu(AccessibilityNodeInfo accessibilityNodeInfo) {
        Resources resources = ((FrameLayout) this).mContext.getResources();
        if (!this.mIsExpanded) {
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.action_move_top_left, resources.getString(R.string.bubble_accessibility_action_move_top_left)));
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.action_move_top_right, resources.getString(R.string.bubble_accessibility_action_move_top_right)));
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.action_move_bottom_left, resources.getString(R.string.bubble_accessibility_action_move_bottom_left)));
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.action_move_bottom_right, resources.getString(R.string.bubble_accessibility_action_move_bottom_right)));
        }
        accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_DISMISS);
        if (this.mIsExpanded) {
            accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_COLLAPSE);
        } else {
            accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_EXPAND);
        }
    }

    @VisibleForTesting
    public void showManageMenu(boolean z) throws Resources.NotFoundException {
        float f;
        if ((this.mManageMenu.getVisibility() == 0) == z) {
            return;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        BubbleViewProvider bubbleViewProvider = this.mExpandedBubble;
        BubbleLog.d("BubbleStackView.showManageMenu() show=%b for bubble=%s", boolValueOf, bubbleViewProvider != null ? bubbleViewProvider.getKey() : "null");
        this.mShowingManage = z;
        BubbleExpandedView expandedView = getExpandedView();
        if (expandedView == null) {
            this.mManageMenu.setVisibility(4);
            this.mManageMenuScrim.setVisibility(4);
            this.mSysuiProxyProvider.getSysuiProxy().onManageMenuExpandChanged(false);
            return;
        }
        if (z) {
            this.mManageMenuScrim.setVisibility(0);
            this.mManageMenuScrim.setTranslationZ(this.mManageMenu.getElevation() - 1.0f);
        }
        BubbleStackView$$ExternalSyntheticLambda6 bubbleStackView$$ExternalSyntheticLambda6 = new BubbleStackView$$ExternalSyntheticLambda6(2);
        bubbleStackView$$ExternalSyntheticLambda6.f$0 = this;
        bubbleStackView$$ExternalSyntheticLambda6.f$1 = z;
        VarHandle.storeStoreFence();
        this.mSysuiProxyProvider.getSysuiProxy().onManageMenuExpandChanged(z);
        this.mManageMenuScrim.animate().setInterpolator(z ? Interpolators.ALPHA_IN : Interpolators.ALPHA_OUT).alpha(z ? BubbleConstants.FLOATING_BUBBLE_EXPANDED_SCRIM_ALPHA : 0.0f).withEndAction(bubbleStackView$$ExternalSyntheticLambda6).start();
        if (z) {
            Bubble bubbleInStackWithKey = this.mBubbleData.getBubbleInStackWithKey(this.mExpandedBubble.getKey());
            if (bubbleInStackWithKey == null || !bubbleInStackWithKey.isChat()) {
                this.mManageDontBubbleView.setVisibility(8);
                this.mManageSettingsView.setVisibility(8);
            } else {
                this.mManageDontBubbleView.setVisibility(0);
                BitmapInfo rawAppBadge = bubbleInStackWithKey.getRawAppBadge();
                this.mManageSettingsIcon.setImageDrawable(rawAppBadge == null ? null : rawAppBadge.newIcon(getContext()));
                this.mManageSettingsText.setText(getResources().getString(R.string.bubbles_app_settings, bubbleInStackWithKey.getAppName()));
                this.mManageSettingsView.setVisibility(0);
            }
        }
        if (expandedView.getTaskView() != null) {
            expandedView.getTaskView().setObscuredTouchRect(this.mShowingManage ? new Rect(0, 0, getWidth(), getHeight()) : null);
        }
        boolean z2 = getResources().getConfiguration().getLayoutDirection() == 0;
        expandedView.getManageButtonBoundsOnScreen(this.mTempRect);
        float manageButtonMargin = expandedView.getManageButtonMargin();
        Rect rect = this.mTempRect;
        if (z2) {
            f = rect.left;
        } else {
            f = rect.right + manageButtonMargin;
            manageButtonMargin = this.mManageMenu.getWidth();
        }
        float f2 = f - manageButtonMargin;
        float visibleManageMenuHeight = getVisibleManageMenuHeight();
        float f3 = this.mTempRect.bottom - visibleManageMenuHeight;
        float width = (this.mManageMenu.getWidth() * (z2 ? 1 : -1)) / 4.0f;
        ViewGroup viewGroup = this.mManageMenu;
        DynamicAnimation.AnonymousClass1 anonymousClass1 = DynamicAnimation.TRANSLATION_Y;
        DynamicAnimation.AnonymousClass1 anonymousClass12 = DynamicAnimation.TRANSLATION_X;
        DynamicAnimation.AnonymousClass1 anonymousClass13 = DynamicAnimation.SCALE_Y;
        DynamicAnimation.AnonymousClass1 anonymousClass14 = DynamicAnimation.SCALE_X;
        DynamicAnimation.AnonymousClass1 anonymousClass15 = DynamicAnimation.ALPHA;
        if (!z) {
            PhysicsAnimator physicsAnimatorSpring = PhysicsAnimator.getInstance(viewGroup).spring(anonymousClass15, 0.0f).spring(anonymousClass14, 0.5f).spring(anonymousClass13, 0.5f).spring(anonymousClass12, f2 - width).spring(anonymousClass1, (visibleManageMenuHeight / 4.0f) + f3);
            BubbleStackView$$ExternalSyntheticLambda0 bubbleStackView$$ExternalSyntheticLambda0 = new BubbleStackView$$ExternalSyntheticLambda0(17);
            bubbleStackView$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            physicsAnimatorSpring.withEndActions(bubbleStackView$$ExternalSyntheticLambda0).start();
            return;
        }
        viewGroup.setScaleX(0.5f);
        this.mManageMenu.setScaleY(0.5f);
        this.mManageMenu.setTranslationX(f2 - width);
        this.mManageMenu.setTranslationY((visibleManageMenuHeight / 4.0f) + f3);
        this.mManageMenu.setAlpha(0.0f);
        PhysicsAnimator physicsAnimatorSpring2 = PhysicsAnimator.getInstance(this.mManageMenu).spring(anonymousClass15, 1.0f).spring(anonymousClass14, 1.0f).spring(anonymousClass13, 1.0f).spring(anonymousClass12, f2).spring(anonymousClass1, f3);
        BubbleStackView$$ExternalSyntheticLambda0 bubbleStackView$$ExternalSyntheticLambda02 = new BubbleStackView$$ExternalSyntheticLambda0(16);
        bubbleStackView$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        physicsAnimatorSpring2.withEndActions(bubbleStackView$$ExternalSyntheticLambda02).start();
        this.mManageMenu.setVisibility(0);
    }

    public void showOverflow(boolean z) {
    }

    public void snapToExpanded() {
        setExpanded(true, false);
    }

    public void startMonitoringSwipeUpGesture() {
        stopMonitoringSwipeUpGestureInternal();
        if (this.mManager.isGestureNavigationMode()) {
            BubblesNavBarGestureTracker bubblesNavBarGestureTracker = new BubblesNavBarGestureTracker(((FrameLayout) this).mContext, this.mPositioner);
            this.mBubblesNavBarGestureTracker = bubblesNavBarGestureTracker;
            bubblesNavBarGestureTracker.start(this.mSwipeUpListener);
            setOnTouchListener(this.mContainerSwipeListener);
        }
    }

    @VisibleForTesting
    public void stopMonitoringSwipeUpGesture() {
        stopMonitoringSwipeUpGestureInternal();
    }

    public void updateBubble(Bubble bubble) {
        animateInFlyoutForBubble(bubble);
        requestUpdate();
        logBubbleEvent(bubble, 2);
    }

    public void updateBubbleOrder(List<Bubble> list, boolean z) {
        if (this.mIsGestureInProgress) {
            this.mShouldReorderBubblesAfterGestureCompletes = true;
        } else {
            updateBubbleOrderInternal(list, z);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void updateBubblesAccessibilityStates() {
        BadgedImageView iconView;
        int i = 0;
        Object[] objArr = 0;
        int i2 = 0;
        while (true) {
            boolean z = true;
            if (i2 >= this.mBubbleData.getBubbles().size()) {
                break;
            }
            Bubble bubble = i2 > 0 ? this.mBubbleData.getBubbles().get(i2 - 1) : null;
            BadgedImageView iconView2 = this.mBubbleData.getBubbles().get(i2).getIconView();
            if (iconView2 != null) {
                if (this.mIsExpanded) {
                    iconView2.setImportantForAccessibility(1);
                    iconView2.setAccessibilityDelegate(new BubbleIconAccessibilityDelegate(this, z, bubble != null ? bubble.getIconView() : null));
                } else if (i2 == 0) {
                    iconView2.setImportantForAccessibility(1);
                    iconView2.setAccessibilityDelegate(new BubbleStackAccessibilityDelegate(this, i));
                } else {
                    iconView2.setImportantForAccessibility(2);
                    iconView2.setAccessibilityDelegate(null);
                }
            }
            i2++;
        }
        if (this.mIsExpanded) {
            BubbleOverflow bubbleOverflow = this.mBubbleOverflow;
            BadgedImageView iconView3 = bubbleOverflow != null ? bubbleOverflow.getIconView() : null;
            if (!this.mShowingOverflow || iconView3 == null || this.mBubbleData.getBubbles().isEmpty() || (iconView = this.mBubbleData.getBubbles().get(this.mBubbleData.getBubbles().size() - 1).getIconView()) == null) {
                return;
            }
            iconView3.setAccessibilityDelegate(new BubbleIconAccessibilityDelegate(this, (boolean) (objArr == true ? 1 : 0), iconView));
        }
    }

    public void updateContentDescription() {
        if (this.mBubbleData.getBubbles().isEmpty()) {
            return;
        }
        for (int i = 0; i < this.mBubbleData.getBubbles().size(); i++) {
            Bubble bubble = this.mBubbleData.getBubbles().get(i);
            String appName = bubble.getAppName();
            String title = bubble.getTitle();
            if (title == null) {
                title = getResources().getString(R.string.notification_bubble_title);
            }
            if (bubble.getIconView() != null) {
                if (!this.mIsExpanded && i <= 0) {
                    appName = getResources().getString(R.string.bubble_content_description_stack, title, appName, Integer.valueOf(getBubbleCount()));
                } else if (bubble.isChat()) {
                    appName = getResources().getString(R.string.bubble_content_description_single, title, appName);
                }
                bubble.getIconView().setContentDescription(appName);
            }
        }
    }

    public void updateExpandedView(boolean z) {
        BubbleViewProvider bubbleViewProvider = this.mExpandedBubble;
        boolean z2 = false;
        int[] expandedViewContainerPadding = this.mPositioner.getExpandedViewContainerPadding(this.mStackAnimationController.isStackOnLeftSide(), bubbleViewProvider != null && BubbleOverflow.KEY.equals(bubbleViewProvider.getKey()));
        this.mExpandedViewContainer.setPadding(expandedViewContainerPadding[0], expandedViewContainerPadding[1], expandedViewContainerPadding[2], expandedViewContainerPadding[3]);
        BubbleExpandedView expandedView = getExpandedView();
        if (expandedView != null) {
            PointF expandedBubbleXY = this.mPositioner.getExpandedBubbleXY(getBubbleIndex(this.mExpandedBubble), getState());
            FrameLayout frameLayout = this.mExpandedViewContainer;
            BubblePositioner bubblePositioner = this.mPositioner;
            frameLayout.setTranslationY(bubblePositioner.getExpandedViewY(this.mExpandedBubble, bubblePositioner.showBubblesVertically() ? expandedBubbleXY.y : expandedBubbleXY.x));
            this.mExpandedViewContainer.setTranslationX(0.0f);
            boolean zUpdateView = expandedView.updateView(this.mExpandedViewContainer.getLocationOnScreen(), z) | expandedView.updateTaskViewContentWidth();
            updatePointerPosition(false);
            z2 = zUpdateView;
        }
        this.mStackOnLeftOrWillBe = this.mStackAnimationController.isStackOnLeftSide();
        if (z2) {
            BubbleViewProvider bubbleViewProvider2 = this.mExpandedBubble;
            if (bubbleViewProvider2 instanceof Bubble) {
                Bubble bubble = (Bubble) bubbleViewProvider2;
                if (bubble.getCurrentTransition() != null) {
                    bubble.getCurrentTransition().onTaskViewBoundsChanged(bubble);
                }
            }
        }
    }

    public void updateExpandedViewDirection(int i) {
        List<Bubble> bubbles = this.mBubbleData.getBubbles();
        if (bubbles.isEmpty()) {
            return;
        }
        BubbleStackView$$ExternalSyntheticLambda12 bubbleStackView$$ExternalSyntheticLambda12 = new BubbleStackView$$ExternalSyntheticLambda12();
        bubbleStackView$$ExternalSyntheticLambda12.f$0 = i;
        VarHandle.storeStoreFence();
        bubbles.forEach(bubbleStackView$$ExternalSyntheticLambda12);
    }

    public void updateExpandedViewTheme() {
        List<Bubble> bubbles = this.mBubbleData.getBubbles();
        if (bubbles.isEmpty()) {
            return;
        }
        bubbles.forEach(new BubbleStackView$$ExternalSyntheticLambda51());
    }

    public void updateFontScale() {
        setUpManageMenu();
        this.mFlyout.updateFontSize();
        for (Bubble bubble : this.mBubbleData.getBubbles()) {
            if (bubble.getExpandedView() != null) {
                bubble.getExpandedView().updateFontSize();
            }
        }
    }

    public void updateStackPosition() {
        this.mStackAnimationController.setStackPosition(this.mPositioner.getRestingPosition());
        this.mDismissView.hide();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class BubbleStackAccessibilityDelegate extends View.AccessibilityDelegate {
        private BubbleStackAccessibilityDelegate() {
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            BubbleStackView.this.setupLocalMenu(accessibilityNodeInfo);
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean performAccessibilityAction(View view, int i, Bundle bundle) {
            if (super.performAccessibilityAction(view, i, bundle)) {
                return true;
            }
            return BubbleStackView.this.performAccessibilityAction(i, bundle);
        }

        public /* synthetic */ BubbleStackAccessibilityDelegate(BubbleStackView bubbleStackView, int i) {
            this();
        }
    }

    public void hideCurrentInputMethod(Runnable runnable) {
        this.mManager.hideCurrentInputMethod(runnable);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class BubbleIconAccessibilityDelegate extends View.AccessibilityDelegate {
        private final boolean mAllowDismiss;
        private final View mPreviousBubbleIcon;

        private BubbleIconAccessibilityDelegate(boolean z, View view) {
            this.mAllowDismiss = z;
            this.mPreviousBubbleIcon = view;
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            View view2 = this.mPreviousBubbleIcon;
            if (view2 != null) {
                accessibilityNodeInfo.setTraversalAfter(view2);
            }
            if (this.mAllowDismiss) {
                accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_DISMISS);
            }
            if (BubbleStackView.this.mExpandedBubble == null || BubbleStackView.this.mExpandedBubble.getIconView() != view) {
                accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_EXPAND);
            } else {
                accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_COLLAPSE);
            }
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean performAccessibilityAction(View view, int i, Bundle bundle) {
            if (super.performAccessibilityAction(view, i, bundle)) {
                return true;
            }
            if (i == 262144) {
                view.callOnClick();
                return true;
            }
            if (i == 524288) {
                BubbleStackView.this.mBubbleData.setExpanded(false);
                return true;
            }
            if (i != 1048576) {
                return false;
            }
            BubbleStackView bubbleStackView = BubbleStackView.this;
            bubbleStackView.dismissBubbleIfExists(bubbleStackView.mBubbleData.getBubbleInStackWithView(view));
            return true;
        }

        public /* synthetic */ BubbleIconAccessibilityDelegate(BubbleStackView bubbleStackView, boolean z, BadgedImageView badgedImageView) {
            this(z, (View) badgedImageView);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class RelativeStackPosition {
        private boolean mOnLeft;
        private float mVerticalOffsetPercent;

        public RelativeStackPosition(PointF pointF, RectF rectF) {
            this.mOnLeft = pointF.x < rectF.width() / 2.0f;
            this.mVerticalOffsetPercent = clampVerticalOffsetPercent((pointF.y - rectF.top) / rectF.height());
        }

        private float clampVerticalOffsetPercent(float f) {
            return Math.max(0.0f, Math.min(1.0f, f));
        }

        public PointF getAbsolutePositionInRegion(RectF rectF) {
            return new PointF(this.mOnLeft ? rectF.left : rectF.right, (rectF.height() * this.mVerticalOffsetPercent) + rectF.top);
        }

        public RelativeStackPosition(boolean z, float f) {
            this.mOnLeft = z;
            this.mVerticalOffsetPercent = clampVerticalOffsetPercent(f);
        }
    }

    public void setExpanded(boolean z) {
        setExpanded(z, true);
    }

    private void updateExpandedBubble(BubbleViewProvider bubbleViewProvider) {
        updateExpandedBubble(bubbleViewProvider, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateExpandedView() {
        updateExpandedView(false);
    }
}
