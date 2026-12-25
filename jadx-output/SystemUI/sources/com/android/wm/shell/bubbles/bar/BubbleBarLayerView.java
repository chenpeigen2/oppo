package com.android.wm.shell.bubbles.bar;

import android.R;
import android.annotation.Nullable;
import android.content.Context;
import android.graphics.Insets;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.ColorDrawable;
import android.util.Log;
import android.view.SurfaceControl;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.window.WindowAnimationState;
import com.android.internal.protolog.ProtoLogImpl_938057023;
import com.android.wm.shell.bubbles.Bubble;
import com.android.wm.shell.bubbles.BubbleController;
import com.android.wm.shell.bubbles.BubbleData;
import com.android.wm.shell.bubbles.BubbleExpandedViewTransitionAnimator;
import com.android.wm.shell.bubbles.BubbleOverflow;
import com.android.wm.shell.bubbles.BubblePositioner;
import com.android.wm.shell.bubbles.BubbleViewProvider;
import com.android.wm.shell.bubbles.DismissViewUtils;
import com.android.wm.shell.bubbles.bar.BubbleBarExpandedView;
import com.android.wm.shell.bubbles.gesture.BubbleBarGestureNavSwipeController;
import com.android.wm.shell.bubbles.logging.BubbleLogger;
import com.android.wm.shell.bubbles.util.ReferenceCounter;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.animation.Interpolators;
import com.android.wm.shell.shared.bubbles.BubbleBarLocation;
import com.android.wm.shell.shared.bubbles.BubbleConstants;
import com.android.wm.shell.shared.bubbles.BubbleFeatureConfig;
import com.android.wm.shell.shared.bubbles.ContextUtils;
import com.android.wm.shell.shared.bubbles.DeviceConfig;
import com.android.wm.shell.shared.bubbles.DismissView;
import com.android.wm.shell.shared.bubbles.DragZone;
import com.android.wm.shell.shared.bubbles.DragZoneFactory;
import com.android.wm.shell.shared.bubbles.DraggedObject;
import com.android.wm.shell.shared.bubbles.DropTargetManager;
import com.android.wm.shell.shared.bubbles.logging.BubbleLog;
import java.lang.invoke.VarHandle;
import java.util.Objects;
import java.util.function.Consumer;
import kotlin.Unit;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class BubbleBarLayerView extends FrameLayout implements ViewTreeObserver.OnComputeInternalInsetsListener, BubbleExpandedViewTransitionAnimator {
    private static final String TAG = "BubbleBarLayerView";
    private final ReferenceCounter<BubbleViewProvider> mAnimatingBubbleTracker;
    private final BubbleBarAnimationHelper mAnimationHelper;
    private final BubbleBarGestureNavSwipeController mBubbleBarGestureNavSwipeController;
    private final BubbleController mBubbleController;
    private final BubbleData mBubbleData;
    private final BubbleLogger mBubbleLogger;
    private DismissView mDismissView;

    @Nullable
    private BubbleBarExpandedViewDragController mDragController;
    private DragZoneFactory mDragZoneFactory;
    private DropTargetManager mDropTargetManager;
    private final BubbleEducationViewController mEducationViewController;

    @Nullable
    private BubbleViewProvider mExpandedBubble;

    @Nullable
    private BubbleBarExpandedView mExpandedView;
    private final BubbleFeatureConfig mFeatureConfig;
    private final Rect mHandleTouchBounds;
    private TouchDelegate mHandleTouchDelegate;
    private Insets mInsets;
    private boolean mIsExpanded;
    private final BubblePositioner mPositioner;
    private final View mScrimView;
    private final Rect mTempRect;
    private final Region mTouchableRegion;

    @Nullable
    private Consumer<String> mUnBubbleConversationCallback;

    public BubbleBarLayerView(Context context, BubbleController bubbleController, BubbleData bubbleData, BubbleFeatureConfig bubbleFeatureConfig, BubbleLogger bubbleLogger, ShellExecutor shellExecutor) {
        super(context);
        this.mIsExpanded = false;
        this.mTouchableRegion = new Region();
        this.mTempRect = new Rect();
        this.mHandleTouchBounds = new Rect();
        this.mAnimatingBubbleTracker = new ReferenceCounter<>();
        this.mBubbleController = bubbleController;
        this.mBubbleData = bubbleData;
        BubblePositioner positioner = bubbleController.getPositioner();
        this.mPositioner = positioner;
        this.mFeatureConfig = bubbleFeatureConfig;
        this.mBubbleLogger = bubbleLogger;
        this.mAnimationHelper = new BubbleBarAnimationHelper(context, positioner, shellExecutor);
        BubbleBarLayerView$$ExternalSyntheticLambda7 bubbleBarLayerView$$ExternalSyntheticLambda7 = new BubbleBarLayerView$$ExternalSyntheticLambda7();
        bubbleBarLayerView$$ExternalSyntheticLambda7.f$0 = this;
        VarHandle.storeStoreFence();
        this.mEducationViewController = new BubbleEducationViewController(context, bubbleBarLayerView$$ExternalSyntheticLambda7);
        View view = new View(getContext());
        this.mScrimView = view;
        view.setImportantForAccessibility(2);
        view.setBackgroundDrawable(new ColorDrawable(getResources().getColor(R.color.system_neutral1_1000)));
        addView(view);
        view.setAlpha(0.0f);
        view.setBackgroundDrawable(new ColorDrawable(getResources().getColor(R.color.system_neutral1_1000)));
        setUpDismissView();
        setupDropTargetManager();
        setupDragZoneFactory();
        BubbleBarLayerView$$ExternalSyntheticLambda9 bubbleBarLayerView$$ExternalSyntheticLambda9 = new BubbleBarLayerView$$ExternalSyntheticLambda9();
        bubbleBarLayerView$$ExternalSyntheticLambda9.f$0 = this;
        VarHandle.storeStoreFence();
        setOnClickListener(bubbleBarLayerView$$ExternalSyntheticLambda9);
        this.mBubbleBarGestureNavSwipeController = new BubbleBarGestureNavSwipeController(((FrameLayout) this).mContext, bubbleData, positioner);
    }

    private void ensureAnimationEndingState() {
        if (this.mAnimatingBubbleTracker.hasReferences()) {
            return;
        }
        ReferenceCounter<BubbleViewProvider> referenceCounter = this.mAnimatingBubbleTracker;
        BubbleBarLayerView$$ExternalSyntheticLambda10 bubbleBarLayerView$$ExternalSyntheticLambda10 = new BubbleBarLayerView$$ExternalSyntheticLambda10();
        bubbleBarLayerView$$ExternalSyntheticLambda10.f$0 = this;
        VarHandle.storeStoreFence();
        referenceCounter.forEach(bubbleBarLayerView$$ExternalSyntheticLambda10);
        this.mAnimatingBubbleTracker.clear();
    }

    private void getTouchableRegion(Region region) {
        this.mTempRect.setEmpty();
        if (this.mIsExpanded || this.mEducationViewController.isEducationVisible()) {
            getBoundsOnScreen(this.mTempRect);
            region.op(this.mTempRect, Region.Op.UNION);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hideModalOrCollapse() {
        BubbleBarExpandedView bubbleBarExpandedView;
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
            BubbleViewProvider bubbleViewProvider = this.mExpandedBubble;
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, 7392957887136544093L, 0L, String.valueOf(bubbleViewProvider != null ? bubbleViewProvider.getKey() : "null"));
        }
        if (this.mEducationViewController.isEducationVisible()) {
            this.mEducationViewController.hideEducation(true);
        } else {
            if (isExpanded() && (bubbleBarExpandedView = this.mExpandedView) != null && (bubbleBarExpandedView.hideMenuIfVisible() || this.mExpandedView.hideImeIfVisible())) {
                return;
            }
            this.mBubbleController.collapseStack();
        }
    }

    private boolean isScrimEnabled() {
        if (this.mFeatureConfig.isScrimEnabled(((FrameLayout) this).mContext.getDisplayId())) {
            return true;
        }
        if (!ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_enabled[1]) {
            return false;
        }
        ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BUBBLES, -8428493744808378770L, 0L, null);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$animateConvert$5(BubbleViewProvider bubbleViewProvider, Runnable runnable) {
        this.mAnimatingBubbleTracker.decrement(bubbleViewProvider);
        ensureAnimationEndingState();
        runnable.run();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$animateExpand$4(BubbleViewProvider bubbleViewProvider, BubbleViewProvider bubbleViewProvider2, Runnable runnable) {
        this.mAnimatingBubbleTracker.decrement(bubbleViewProvider, bubbleViewProvider2);
        ensureAnimationEndingState();
        BubbleBarExpandedView bubbleBarExpandedView = this.mExpandedView;
        if (bubbleBarExpandedView == null) {
            return;
        }
        bubbleBarExpandedView.getHandleView().getBoundsOnScreen(this.mHandleTouchBounds);
        this.mHandleTouchBounds.top -= this.mPositioner.getBubblePaddingTop();
        TouchDelegate touchDelegate = new TouchDelegate(this.mHandleTouchBounds, this.mExpandedView.getHandleView());
        this.mHandleTouchDelegate = touchDelegate;
        setTouchDelegate(touchDelegate);
        if (runnable != null) {
            runnable.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$collapse$7(BubbleViewProvider bubbleViewProvider, Runnable runnable) {
        this.mAnimatingBubbleTracker.decrement(bubbleViewProvider);
        ensureAnimationEndingState();
        if (runnable != null) {
            runnable.run();
        }
        if (this.mBubbleData.getBubbles().isEmpty()) {
            this.mBubbleController.onAllBubblesAnimatedOut();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$ensureAnimationEndingState$10(BubbleViewProvider bubbleViewProvider) {
        if (bubbleViewProvider != this.mExpandedBubble) {
            removeView(bubbleViewProvider.getBubbleBarExpandedView());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(boolean z) {
        BubbleBarExpandedView bubbleBarExpandedView = this.mExpandedView;
        if (bubbleBarExpandedView == null) {
            return;
        }
        bubbleBarExpandedView.setObscured(z, BubbleBarExpandedView.ObscuredFlag.USER_EDUCATION_VISIBLE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$1(View view) {
        BubbleLog.d("BubbleBarLayerView.onClick() CLICK outside of bubbles");
        hideModalOrCollapse();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Rect lambda$prepareExpandedView$2() {
        return new Rect(0, 0, getWidth(), getHeight());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$prepareExpandedView$3(boolean z) {
        BubbleViewProvider bubbleViewProvider;
        if (!z || (bubbleViewProvider = this.mExpandedBubble) == null) {
            return;
        }
        this.mBubbleController.dismissBubble(bubbleViewProvider.getKey(), 1);
        logBubbleEvent(BubbleLogger.Event.BUBBLE_BAR_BUBBLE_DISMISSED_DRAG_EXP_VIEW);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$removeBubble$6(Bubble bubble, boolean z, Runnable runnable) {
        bubble.cleanupViews(!z);
        runnable.run();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$showUserEducation$8() {
        this.mBubbleController.expandStackWithSelectedBubble();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$showUserEducation$9() {
        BubbleEducationViewController bubbleEducationViewController = this.mEducationViewController;
        BubbleBarLayerView$$ExternalSyntheticLambda1 bubbleBarLayerView$$ExternalSyntheticLambda1 = new BubbleBarLayerView$$ExternalSyntheticLambda1(1);
        bubbleBarLayerView$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        bubbleEducationViewController.hideEducation(true, bubbleBarLayerView$$ExternalSyntheticLambda1);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void logBubbleEvent(BubbleLogger.Event event) {
        BubbleViewProvider bubbleViewProvider = this.mExpandedBubble;
        if (bubbleViewProvider == null || !(bubbleViewProvider instanceof Bubble)) {
            return;
        }
        this.mBubbleLogger.log((Bubble) bubbleViewProvider, event);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x008f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private com.android.wm.shell.bubbles.BubbleViewProvider prepareExpandedView(final com.android.wm.shell.bubbles.BubbleViewProvider r20) {
        /*
            Method dump skipped, instructions count: 365
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.bubbles.bar.BubbleBarLayerView.prepareExpandedView(com.android.wm.shell.bubbles.BubbleViewProvider):com.android.wm.shell.bubbles.BubbleViewProvider");
    }

    private void setUpDismissView() {
        DismissView dismissView = this.mDismissView;
        if (dismissView != null) {
            removeView(dismissView);
        }
        DismissView dismissView2 = new DismissView(getContext());
        this.mDismissView = dismissView2;
        DismissViewUtils.setupWithMarginIgnoringNavBarInset(dismissView2, com.android.wm.shell.R.dimen.bubble_bar_dismiss_view_bottom_margin);
        addView(this.mDismissView);
    }

    private void setupDragZoneFactory() {
        this.mDragZoneFactory = new DragZoneFactory(getContext(), this.mPositioner.getCurrentConfig(), new DragZoneFactory.SplitScreenModeChecker(this) { // from class: com.android.wm.shell.bubbles.bar.BubbleBarLayerView.2
            @Override // com.android.wm.shell.shared.bubbles.DragZoneFactory.SplitScreenModeChecker
            public DragZoneFactory.SplitScreenModeChecker.SplitScreenMode getSplitScreenMode() {
                return DragZoneFactory.SplitScreenModeChecker.SplitScreenMode.UNSUPPORTED;
            }
        }, new DragZoneFactory.DesktopWindowModeChecker(this) { // from class: com.android.wm.shell.bubbles.bar.BubbleBarLayerView.3
            @Override // com.android.wm.shell.shared.bubbles.DragZoneFactory.DesktopWindowModeChecker
            public boolean isSupported() {
                return false;
            }
        }, new DragZoneFactory.BubbleBarPropertiesProvider() { // from class: com.android.wm.shell.bubbles.bar.BubbleBarLayerView.4
            @Override // com.android.wm.shell.shared.bubbles.DragZoneFactory.BubbleBarPropertiesProvider
            public int getBubbleBarTopFromScreenBottom() {
                return BubbleBarLayerView.this.mPositioner.getBubbleBarTopFromScreenBottom();
            }
        });
    }

    private void setupDropTargetManager() {
        this.mDropTargetManager = new DropTargetManager(getContext(), this, new DropTargetManager.DragZoneChangedListener() { // from class: com.android.wm.shell.bubbles.bar.BubbleBarLayerView.1
            private BubbleBarLocation mBubbleBarLocation = BubbleBarLocation.DEFAULT;
            private BubbleBarLocation mInitialLocation = null;

            private void onRelease(BubbleBarLocation bubbleBarLocation) {
                BubbleBarLayerView.this.mBubbleController.setBubbleBarLocation(bubbleBarLocation, 3);
                if (bubbleBarLocation != this.mInitialLocation) {
                    BubbleBarLayerView.this.logBubbleEvent(bubbleBarLocation.isOnLeft(BubbleBarLayerView.this.isLayoutRtl()) ? BubbleLogger.Event.BUBBLE_BAR_MOVED_LEFT_DRAG_EXP_VIEW : BubbleLogger.Event.BUBBLE_BAR_MOVED_RIGHT_DRAG_EXP_VIEW);
                }
            }

            @Override // com.android.wm.shell.shared.bubbles.DropTargetManager.DragZoneChangedListener
            public void onDragEnded(@Nullable DragZone dragZone) {
                if (BubbleBarLayerView.this.mExpandedBubble == null || !(BubbleBarLayerView.this.mExpandedBubble instanceof Bubble)) {
                    Log.w(BubbleBarLayerView.TAG, "dropped invalid bubble: " + BubbleBarLayerView.this.mExpandedBubble);
                    return;
                }
                if (dragZone instanceof DragZone.FullScreen) {
                    ((Bubble) BubbleBarLayerView.this.mExpandedBubble).getTaskView().moveToFullscreen();
                    return;
                }
                if (dragZone instanceof DragZone.Dismiss) {
                    BubbleBarLayerView.this.mExpandedView.setContentVisibility(false);
                } else if (dragZone instanceof DragZone.Bubble.Left) {
                    onRelease(BubbleBarLocation.LEFT);
                } else if (dragZone instanceof DragZone.Bubble.Right) {
                    onRelease(BubbleBarLocation.RIGHT);
                }
            }

            @Override // com.android.wm.shell.shared.bubbles.DropTargetManager.DragZoneChangedListener
            public void onDragZoneChanged(DraggedObject draggedObject, @Nullable DragZone dragZone, @Nullable DragZone dragZone2) {
                boolean z = dragZone2 instanceof DragZone.Bubble.Left;
                boolean z2 = dragZone2 instanceof DragZone.Bubble.Right;
                boolean z3 = dragZone2 instanceof DragZone.Dismiss;
                if (z) {
                    BubbleBarLocation bubbleBarLocation = this.mBubbleBarLocation;
                    BubbleBarLocation bubbleBarLocation2 = BubbleBarLocation.LEFT;
                    if (bubbleBarLocation != bubbleBarLocation2) {
                        this.mBubbleBarLocation = bubbleBarLocation2;
                        BubbleBarLayerView.this.mBubbleController.animateBubbleBarLocation(bubbleBarLocation2);
                        return;
                    }
                }
                if (z2) {
                    BubbleBarLocation bubbleBarLocation3 = this.mBubbleBarLocation;
                    BubbleBarLocation bubbleBarLocation4 = BubbleBarLocation.RIGHT;
                    if (bubbleBarLocation3 != bubbleBarLocation4) {
                        this.mBubbleBarLocation = bubbleBarLocation4;
                        BubbleBarLayerView.this.mBubbleController.animateBubbleBarLocation(bubbleBarLocation4);
                        return;
                    }
                }
                if (z3 && BubbleBarLocation.isDifferentSides(this.mBubbleBarLocation, this.mInitialLocation, ContextUtils.isRtl(BubbleBarLayerView.this.getContext()))) {
                    this.mBubbleBarLocation = this.mInitialLocation;
                    BubbleBarLayerView.this.mBubbleController.animateBubbleBarLocation(this.mInitialLocation);
                }
            }

            @Override // com.android.wm.shell.shared.bubbles.DropTargetManager.DragZoneChangedListener
            public void onInitialDragZoneSet(@Nullable DragZone dragZone) {
                BubbleBarLocation bubbleBarLocation = dragZone instanceof DragZone.Bubble.Left ? BubbleBarLocation.LEFT : BubbleBarLocation.RIGHT;
                this.mInitialLocation = bubbleBarLocation;
                this.mBubbleBarLocation = bubbleBarLocation;
            }
        });
    }

    private void showScrim(boolean z) {
        View view = this.mScrimView;
        if (z) {
            view.animate().setInterpolator(Interpolators.ALPHA_IN).alpha(BubbleConstants.BUBBLE_BAR_EXPANDED_SCRIM_ALPHA).start();
        } else {
            view.animate().alpha(0.0f).setInterpolator(Interpolators.ALPHA_OUT).start();
        }
    }

    @Override // com.android.wm.shell.bubbles.BubbleExpandedViewTransitionAnimator
    public void animateConvert(SurfaceControl.Transaction transaction, Rect rect, float f, SurfaceControl surfaceControl, SurfaceControl surfaceControl2, Runnable runnable) {
        BubbleViewProvider bubbleViewProvider;
        if (!this.mIsExpanded || (bubbleViewProvider = this.mExpandedBubble) == null) {
            Path$$ExternalSyntheticBUOutline0.m$1("Can't animateExpand without expanded state");
            return;
        }
        this.mAnimatingBubbleTracker.increment(bubbleViewProvider);
        BubbleBarLayerView$$ExternalSyntheticLambda0 bubbleBarLayerView$$ExternalSyntheticLambda0 = new BubbleBarLayerView$$ExternalSyntheticLambda0(1);
        bubbleBarLayerView$$ExternalSyntheticLambda0.f$0 = this;
        bubbleBarLayerView$$ExternalSyntheticLambda0.f$1 = bubbleViewProvider;
        bubbleBarLayerView$$ExternalSyntheticLambda0.f$2 = runnable;
        VarHandle.storeStoreFence();
        this.mAnimationHelper.animateConvert(this.mExpandedBubble, transaction, rect, f, surfaceControl, surfaceControl2, bubbleBarLayerView$$ExternalSyntheticLambda0);
    }

    @Override // com.android.wm.shell.bubbles.BubbleExpandedViewTransitionAnimator
    public void animateExpand(BubbleViewProvider bubbleViewProvider, @Nullable Runnable runnable) {
        BubbleViewProvider bubbleViewProvider2;
        if (!this.mIsExpanded || (bubbleViewProvider2 = this.mExpandedBubble) == null) {
            Path$$ExternalSyntheticBUOutline0.m$1("Can't animateExpand without expanded state");
            return;
        }
        this.mAnimatingBubbleTracker.increment(bubbleViewProvider, bubbleViewProvider2);
        BubbleBarLayerView$$ExternalSyntheticLambda3 bubbleBarLayerView$$ExternalSyntheticLambda3 = new BubbleBarLayerView$$ExternalSyntheticLambda3();
        bubbleBarLayerView$$ExternalSyntheticLambda3.f$0 = this;
        bubbleBarLayerView$$ExternalSyntheticLambda3.f$1 = bubbleViewProvider;
        bubbleBarLayerView$$ExternalSyntheticLambda3.f$2 = bubbleViewProvider2;
        bubbleBarLayerView$$ExternalSyntheticLambda3.f$3 = runnable;
        VarHandle.storeStoreFence();
        if (bubbleViewProvider != null) {
            this.mAnimationHelper.animateSwitch(bubbleViewProvider, bubbleViewProvider2, (bubbleViewProvider2 instanceof Bubble) && ((Bubble) bubbleViewProvider2).isJumpcutBubbleSwitching(), bubbleBarLayerView$$ExternalSyntheticLambda3);
        } else {
            this.mAnimationHelper.animateExpansion(bubbleViewProvider2, bubbleBarLayerView$$ExternalSyntheticLambda3);
        }
        startMonitoringSwipeUpGesture();
    }

    @Override // com.android.wm.shell.bubbles.BubbleExpandedViewTransitionAnimator
    public boolean canExpandView(BubbleViewProvider bubbleViewProvider) {
        if (bubbleViewProvider.getBubbleBarExpandedView() == null) {
            return false;
        }
        return (this.mExpandedBubble != null && this.mIsExpanded && bubbleViewProvider.getKey().equals(this.mExpandedBubble.getKey())) ? false : true;
    }

    @Override // com.android.wm.shell.bubbles.BubbleExpandedViewTransitionAnimator
    @Nullable
    public WindowAnimationState cancelAnimation() {
        return this.mAnimationHelper.cancelAnimationsAndReturnState();
    }

    public void collapse(@Nullable Runnable runnable) {
        stopMonitoringSwipeUpGesture();
        if (!this.mIsExpanded) {
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        this.mIsExpanded = false;
        BubbleViewProvider bubbleViewProvider = this.mExpandedBubble;
        this.mEducationViewController.hideEducation(true);
        this.mAnimatingBubbleTracker.increment(bubbleViewProvider);
        BubbleBarLayerView$$ExternalSyntheticLambda0 bubbleBarLayerView$$ExternalSyntheticLambda0 = new BubbleBarLayerView$$ExternalSyntheticLambda0(0);
        bubbleBarLayerView$$ExternalSyntheticLambda0.f$0 = this;
        bubbleBarLayerView$$ExternalSyntheticLambda0.f$1 = bubbleViewProvider;
        bubbleBarLayerView$$ExternalSyntheticLambda0.f$2 = runnable;
        VarHandle.storeStoreFence();
        BubbleBarExpandedViewDragController bubbleBarExpandedViewDragController = this.mDragController;
        if (bubbleBarExpandedViewDragController == null || !bubbleBarExpandedViewDragController.isStuckToDismiss()) {
            this.mAnimationHelper.animateCollapse(bubbleBarLayerView$$ExternalSyntheticLambda0);
        } else {
            this.mAnimationHelper.animateDismiss(bubbleBarLayerView$$ExternalSyntheticLambda0);
        }
        this.mBubbleController.getSysuiProxy().onStackExpandChanged(false);
        this.mExpandedView = null;
        this.mExpandedBubble = null;
        this.mDragController = null;
        setTouchDelegate(null);
        if (isScrimEnabled()) {
            showScrim(false);
        }
    }

    @Nullable
    public BubbleBarExpandedViewDragController getDragController() {
        return this.mDragController;
    }

    public boolean isAnimatingBubbleTracked(BubbleViewProvider bubbleViewProvider) {
        return this.mAnimatingBubbleTracker.isTracked(bubbleViewProvider);
    }

    @Override // com.android.wm.shell.bubbles.BubbleExpandedViewTransitionAnimator
    public boolean isExpanded() {
        return this.mIsExpanded;
    }

    public boolean isExpandedViewDragged() {
        BubbleBarExpandedViewDragController bubbleBarExpandedViewDragController = this.mDragController;
        return bubbleBarExpandedViewDragController != null && bubbleBarExpandedViewDragController.isDragged();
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
    }

    public void onComputeInternalInsets(ViewTreeObserver.InternalInsetsInfo internalInsetsInfo) {
        internalInsetsInfo.setTouchableInsets(3);
        this.mTouchableRegion.setEmpty();
        getTouchableRegion(this.mTouchableRegion);
        internalInsetsInfo.touchableRegion.set(this.mTouchableRegion);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnComputeInternalInsetsListener(this);
        stopMonitoringSwipeUpGesture();
        if (this.mExpandedView != null) {
            this.mEducationViewController.hideEducation(false);
            removeView(this.mExpandedView);
            this.mExpandedView = null;
        }
    }

    public void onDisplaySizeChanged() {
        if (!this.mIsExpanded || this.mExpandedView == null) {
            return;
        }
        updateExpandedView();
    }

    public void onImeTopChanged(int i) {
        if (this.mIsExpanded) {
            this.mAnimationHelper.onImeTopChanged(i);
        }
    }

    @Override // com.android.wm.shell.bubbles.BubbleExpandedViewTransitionAnimator
    public BubbleViewProvider prepareConvertedView(BubbleViewProvider bubbleViewProvider) {
        BubbleViewProvider bubbleViewProviderPrepareExpandedView = prepareExpandedView(bubbleViewProvider);
        BubbleBarExpandedView bubbleBarExpandedView = this.mExpandedBubble.getBubbleBarExpandedView();
        if (bubbleBarExpandedView != null) {
            updateExpandedView();
            bubbleBarExpandedView.setAnimating(true);
            bubbleBarExpandedView.setContentVisibility(true);
            bubbleBarExpandedView.setSurfaceZOrderedOnTop(true);
            bubbleBarExpandedView.setTaskViewAlpha(0.0f);
            bubbleBarExpandedView.setVisibility(0);
        }
        return bubbleViewProviderPrepareExpandedView;
    }

    public void removeBubble(Bubble bubble, Runnable runnable) {
        boolean z = bubble.getCurrentTransition() != null;
        BubbleLog.d("BubbleBarLayerView.removeBubble(): bubble=%s hasBubbles=%b inTransition=%b", bubble, Boolean.valueOf(!this.mBubbleData.getBubbles().isEmpty()), Boolean.valueOf(z));
        BubbleBarLayerView$$ExternalSyntheticLambda2 bubbleBarLayerView$$ExternalSyntheticLambda2 = new BubbleBarLayerView$$ExternalSyntheticLambda2();
        bubbleBarLayerView$$ExternalSyntheticLambda2.f$0 = bubble;
        bubbleBarLayerView$$ExternalSyntheticLambda2.f$1 = z;
        bubbleBarLayerView$$ExternalSyntheticLambda2.f$2 = runnable;
        VarHandle.storeStoreFence();
        if (!this.mBubbleData.getBubbles().isEmpty() && !z) {
            bubbleBarLayerView$$ExternalSyntheticLambda2.run();
            return;
        }
        BubbleViewProvider bubbleViewProvider = this.mExpandedBubble;
        if (bubbleViewProvider != null && bubbleViewProvider.getKey().equals(bubble.getKey())) {
            collapse(bubbleBarLayerView$$ExternalSyntheticLambda2);
            return;
        }
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, -4174153502726605490L, 0L, null);
        }
        bubbleBarLayerView$$ExternalSyntheticLambda2.run();
    }

    @Override // com.android.wm.shell.bubbles.BubbleExpandedViewTransitionAnimator
    public void removeViewFromTransition(View view) {
        removeView(view);
    }

    public void setUnBubbleConversationCallback(@Nullable Consumer<String> consumer) {
        this.mUnBubbleConversationCallback = consumer;
    }

    public void showExpandedView(BubbleViewProvider bubbleViewProvider) {
        if (canExpandView(bubbleViewProvider)) {
            animateExpand(prepareExpandedView(bubbleViewProvider));
        }
    }

    public void showUserEducation(Point point) {
        BubbleEducationViewController bubbleEducationViewController = this.mEducationViewController;
        BubbleBarLayerView$$ExternalSyntheticLambda1 bubbleBarLayerView$$ExternalSyntheticLambda1 = new BubbleBarLayerView$$ExternalSyntheticLambda1(0);
        bubbleBarLayerView$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        bubbleEducationViewController.showStackEducation(point, this, bubbleBarLayerView$$ExternalSyntheticLambda1);
    }

    public void startMonitoringSwipeUpGesture() {
        if (ContextUtils.isGestureNavigationMode(((FrameLayout) this).mContext)) {
            this.mBubbleBarGestureNavSwipeController.startMonitoring();
        }
    }

    public void stopMonitoringSwipeUpGesture() {
        if (ContextUtils.isGestureNavigationMode(((FrameLayout) this).mContext)) {
            this.mBubbleBarGestureNavSwipeController.stopMonitoring();
        }
    }

    public void update(DeviceConfig deviceConfig) {
        Insets insets = deviceConfig.getInsets();
        if (!insets.equals(this.mInsets)) {
            this.mInsets = insets;
            updateExpandedView();
        }
        setupDragZoneFactory();
        BubbleBarExpandedViewDragController bubbleBarExpandedViewDragController = this.mDragController;
        if (bubbleBarExpandedViewDragController != null) {
            bubbleBarExpandedViewDragController.setDragZoneFactory(this.mDragZoneFactory);
        }
    }

    public void updateExpandedView() {
        BubbleBarExpandedView bubbleBarExpandedView = this.mExpandedView;
        if (bubbleBarExpandedView == null || this.mExpandedBubble == null || bubbleBarExpandedView.isAnimating()) {
            return;
        }
        boolean zEquals = this.mExpandedBubble.getKey().equals(BubbleOverflow.KEY);
        BubblePositioner bubblePositioner = this.mPositioner;
        bubblePositioner.getBubbleBarExpandedViewBounds(bubblePositioner.isBubbleBarOnLeft(), zEquals, this.mTempRect);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.mExpandedView.getLayoutParams();
        layoutParams.width = this.mTempRect.width();
        layoutParams.height = this.mTempRect.height();
        this.mExpandedView.setLayoutParams(layoutParams);
        this.mExpandedView.setX(this.mTempRect.left);
        this.mExpandedView.setY(this.mTempRect.top);
        this.mExpandedView.updateBottomClip();
    }

    public void animateExpand(BubbleViewProvider bubbleViewProvider) {
        animateExpand(bubbleViewProvider, null);
    }

    public void collapse() {
        collapse(null);
    }
}
