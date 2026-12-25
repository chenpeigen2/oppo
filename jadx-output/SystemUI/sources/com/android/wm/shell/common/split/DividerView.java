package com.android.wm.shell.common.split;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Bundle;
import android.provider.DeviceConfig;
import android.util.AttributeSet;
import android.util.Property;
import android.view.GestureDetector;
import android.view.InsetsController;
import android.view.InsetsSource;
import android.view.InsetsState;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.SurfaceControlViewHost;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.protolog.ProtoLogImpl_938057023;
import com.android.mechanics.spec.InputDirection;
import com.android.mechanics.view.DistanceGestureContext;
import com.android.mechanics.view.ViewMotionValue;
import com.android.wm.shell.R;
import com.android.wm.shell.common.split.DividerSnapAlgorithm;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.animation.Interpolators;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.google.android.msdl.data.model.MSDLToken;
import com.oplus.flexibletask.utils.FlexibleUtils;
import java.lang.invoke.VarHandle;
import java.util.Objects;
import kotlin.Unit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class DividerView extends FrameLayout implements View.OnTouchListener {
    static final Property<DividerView, Integer> DIVIDER_HEIGHT_PROPERTY = new Property<DividerView, Integer>(Integer.class, "height") { // from class: com.android.wm.shell.common.split.DividerView.1
        @Override // android.util.Property
        public Integer get(DividerView dividerView) {
            return Integer.valueOf(dividerView.mDividerBar.getLayoutParams().height);
        }

        @Override // android.util.Property
        public void set(DividerView dividerView, Integer num) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) dividerView.mDividerBar.getLayoutParams();
            marginLayoutParams.height = num.intValue();
            dividerView.mDividerBar.setLayoutParams(marginLayoutParams);
        }
    };
    private static final boolean SHOW_DRAG_TOOLTIP = false;
    public static final long TOUCH_ANIMATION_DURATION = 150;
    public static final long TOUCH_RELEASE_ANIMATION_DURATION = 200;
    private AnimatorListenerAdapter mAnimatorListener;
    private final Rect mBackgroundRect;
    private DividerRoundedCorner mCorners;
    private DistanceGestureContext mDistanceGestureContext;
    private FrameLayout mDividerBar;
    private final Rect mDividerBounds;
    private GestureDetector mDoubleTapDetector;
    private Integer mDragStartingSnapPosition;
    private boolean mDraggedOutOfStartingRegion;
    private DividerHandleView mHandle;
    final View.AccessibilityDelegate mHandleDelegate;
    private int mHandleRegionHeight;
    private int mHandleRegionWidth;
    private boolean mHideHandle;
    private boolean mInteractive;
    private int mLastDraggingPosition;
    private Integer mLastHoveredOverSnapPosition;
    private boolean mMoving;
    private final Paint mPaint;
    private DividerResizeMenu mResizeMenu;
    private boolean mSetTouchRegion;
    private SplitLayout mSplitLayout;
    private SplitWindowManager mSplitWindowManager;
    private int mStartPos;
    private final Rect mTempRect;
    private DividerTooltip mTooltip;
    private int mTouchElevation;
    private final int mTouchSlop;
    private VelocityTracker mVelocityTracker;
    private SurfaceControlViewHost mViewHost;
    private ViewMotionValue mViewMotionValue;

    public DividerView(Context context) {
        super(context);
        this.mPaint = new Paint();
        this.mBackgroundRect = new Rect();
        this.mTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        this.mSetTouchRegion = true;
        this.mDraggedOutOfStartingRegion = false;
        this.mDividerBounds = new Rect();
        this.mTempRect = new Rect();
        this.mAnimatorListener = new AnimatorListenerAdapter() { // from class: com.android.wm.shell.common.split.DividerView.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                DividerView.this.mSetTouchRegion = true;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                DividerView.this.mSetTouchRegion = true;
            }
        };
        this.mHandleDelegate = new View.AccessibilityDelegate() { // from class: com.android.wm.shell.common.split.DividerView.3
            @Override // android.view.View.AccessibilityDelegate
            public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
                super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                DividerSnapAlgorithm dividerSnapAlgorithm = DividerView.this.mSplitLayout.mDividerSnapAlgorithm;
                boolean z = dividerSnapAlgorithm.areOffscreenRatiosSupported() && dividerSnapAlgorithm.getSnapMode() == 5;
                if (DividerView.this.mSplitLayout.isLeftRightSplit()) {
                    accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.action_move_tl_full, ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_left_full)));
                    if (dividerSnapAlgorithm.isFirstSplitTargetAvailable()) {
                        int i = z ? R.id.action_move_tl_90 : R.id.action_move_tl_70;
                        DividerView dividerView = DividerView.this;
                        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(i, z ? ((FrameLayout) dividerView).mContext.getString(R.string.accessibility_action_divider_left_90) : ((FrameLayout) dividerView).mContext.getString(R.string.accessibility_action_divider_left_70)));
                    }
                    if (z && dividerSnapAlgorithm.isSecondSplitTargetAvailable()) {
                        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.action_move_tl_70, ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_left_70)));
                    }
                    if (dividerSnapAlgorithm.showMiddleSplitTargetForAccessibility()) {
                        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.action_move_tl_50, ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_left_50)));
                    }
                    if (z && dividerSnapAlgorithm.isSecondLastSplitTargetAvailable()) {
                        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.action_move_tl_30, ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_left_30)));
                    }
                    if (dividerSnapAlgorithm.isLastSplitTargetAvailable()) {
                        int i2 = z ? R.id.action_move_tl_10 : R.id.action_move_tl_30;
                        DividerView dividerView2 = DividerView.this;
                        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(i2, z ? ((FrameLayout) dividerView2).mContext.getString(R.string.accessibility_action_divider_left_10) : ((FrameLayout) dividerView2).mContext.getString(R.string.accessibility_action_divider_left_30)));
                    }
                    accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.action_move_rb_full, ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_right_full)));
                    accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.action_swap_apps, ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_swap_horizontal)));
                    return;
                }
                accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.action_move_tl_full, ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_top_full)));
                if (dividerSnapAlgorithm.isFirstSplitTargetAvailable()) {
                    int i3 = z ? R.id.action_move_tl_90 : R.id.action_move_tl_70;
                    DividerView dividerView3 = DividerView.this;
                    accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(i3, z ? ((FrameLayout) dividerView3).mContext.getString(R.string.accessibility_action_divider_top_90) : ((FrameLayout) dividerView3).mContext.getString(R.string.accessibility_action_divider_top_70)));
                    accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.action_move_tl_70, ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_top_70)));
                }
                if (z && dividerSnapAlgorithm.isSecondSplitTargetAvailable()) {
                    accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.action_move_tl_70, ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_top_70)));
                }
                if (dividerSnapAlgorithm.showMiddleSplitTargetForAccessibility()) {
                    accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.action_move_tl_50, ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_top_50)));
                }
                if (z && dividerSnapAlgorithm.isSecondLastSplitTargetAvailable()) {
                    accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.action_move_tl_30, ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_top_30)));
                }
                if (dividerSnapAlgorithm.isLastSplitTargetAvailable()) {
                    int i4 = z ? R.id.action_move_tl_10 : R.id.action_move_tl_30;
                    DividerView dividerView4 = DividerView.this;
                    accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(i4, z ? ((FrameLayout) dividerView4).mContext.getString(R.string.accessibility_action_divider_top_10) : ((FrameLayout) dividerView4).mContext.getString(R.string.accessibility_action_divider_top_30)));
                }
                accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.action_move_rb_full, ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_bottom_full)));
                accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.action_swap_apps, ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_swap_vertical)));
            }

            @Override // android.view.View.AccessibilityDelegate
            public boolean performAccessibilityAction(View view, int i, Bundle bundle) {
                int i2 = R.id.action_swap_apps;
                DividerView dividerView = DividerView.this;
                if (i == i2) {
                    dividerView.mSplitLayout.onDoubleTappedDivider();
                    return true;
                }
                DividerSnapAlgorithm dividerSnapAlgorithm = dividerView.mSplitLayout.mDividerSnapAlgorithm;
                boolean z = dividerSnapAlgorithm.areOffscreenRatiosSupported() && dividerSnapAlgorithm.getSnapMode() == 5;
                DividerSnapAlgorithm.SnapTarget dismissEndTarget = i == R.id.action_move_tl_full ? dividerSnapAlgorithm.getDismissEndTarget() : i == R.id.action_move_tl_90 ? dividerSnapAlgorithm.getLastSplitTarget() : i == R.id.action_move_tl_70 ? z ? dividerSnapAlgorithm.getSecondLastSplitTarget() : dividerSnapAlgorithm.getLastSplitTarget() : i == R.id.action_move_tl_50 ? dividerSnapAlgorithm.getMiddleTarget() : i == R.id.action_move_tl_30 ? z ? dividerSnapAlgorithm.getSecondSplitTarget() : dividerSnapAlgorithm.getFirstSplitTarget() : i == R.id.action_move_tl_10 ? dividerSnapAlgorithm.getFirstSplitTarget() : i == R.id.action_move_rb_full ? dividerSnapAlgorithm.getDismissStartTarget() : null;
                if (dismissEndTarget == null) {
                    return super.performAccessibilityAction(view, i, bundle);
                }
                DividerView.this.mSplitLayout.snapToTarget(DividerView.this.mSplitLayout.getDividerPosition(), dismissEndTarget);
                return true;
            }
        };
    }

    private void cleanUpMagneticSnapFramework() {
        ViewMotionValue viewMotionValue = this.mViewMotionValue;
        if (viewMotionValue != null) {
            viewMotionValue.dispose();
        }
        this.mDistanceGestureContext = null;
        this.mViewMotionValue = null;
        this.mLastHoveredOverSnapPosition = null;
        this.mDragStartingSnapPosition = null;
        this.mDraggedOutOfStartingRegion = false;
        hideTooltip();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hideButtons() {
        DividerResizeMenu dividerResizeMenu = this.mResizeMenu;
        if (dividerResizeMenu != null) {
            dividerResizeMenu.hide();
        }
    }

    private void hideTooltip() {
        if (this.mTooltip.getVisibility() == 8) {
            return;
        }
        this.mTooltip.setAlpha(0.0f);
        this.mTooltip.setVisibility(8);
    }

    private void initSnapOnMove(int i, boolean z) {
        DistanceGestureContext distanceGestureContextCreate = DistanceGestureContext.create(((FrameLayout) this).mContext, this.mStartPos, i > 0 ? InputDirection.Max : InputDirection.Min);
        this.mDistanceGestureContext = distanceGestureContextCreate;
        this.mViewMotionValue = new ViewMotionValue(this.mStartPos, distanceGestureContextCreate, this.mSplitLayout.mDividerSnapAlgorithm.getMotionSpec(getResources()), "dividerView::pos");
        this.mLastHoveredOverSnapPosition = Integer.valueOf(this.mSplitLayout.calculateCurrentSnapPosition());
        this.mDragStartingSnapPosition = Integer.valueOf(this.mSplitLayout.calculateCurrentSnapPosition());
        ViewMotionValue viewMotionValue = this.mViewMotionValue;
        DividerView$$ExternalSyntheticLambda1 dividerView$$ExternalSyntheticLambda1 = new DividerView$$ExternalSyntheticLambda1();
        dividerView$$ExternalSyntheticLambda1.f$0 = this;
        dividerView$$ExternalSyntheticLambda1.f$1 = z;
        VarHandle.storeStoreFence();
        viewMotionValue.addUpdateCallback(dividerView$$ExternalSyntheticLambda1);
    }

    private boolean isTouchInView(View view, float f, float f2) {
        if (view == null || view.getVisibility() != 0) {
            return false;
        }
        view.getGlobalVisibleRect(this.mTempRect);
        return this.mTempRect.contains((int) f, (int) f2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initSnapOnMove$1(boolean z, ViewMotionValue viewMotionValue) {
        placeDivider((int) viewMotionValue.getOutput());
        Integer num = (Integer) viewMotionValue.get(MagneticDividerUtils.getSNAP_POSITION_KEY());
        boolean zEquals = Objects.equals(num, this.mLastHoveredOverSnapPosition);
        if (num != null && !zEquals) {
            playHapticClick();
        }
        this.mLastHoveredOverSnapPosition = num;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setInteractive$2(int i) {
        this.mSplitLayout.setDividerPosition(i, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$setup$0() {
        this.mSetTouchRegion = true;
        requestLayout();
        return null;
    }

    private void placeDivider(int i) {
        this.mSplitLayout.updateDividerBounds(i, true);
    }

    private void playHapticClick() {
        this.mSplitLayout.getHapticPlayer().playToken(MSDLToken.SWIPE_THRESHOLD_INDICATOR, null);
    }

    private void releaseTouching() {
        this.mHandle.setTouching(false, true);
        this.mHandle.animate().setInterpolator(Interpolators.FAST_OUT_SLOW_IN).setDuration(200L).translationZ(0.0f).start();
    }

    private void setTouching() {
        this.mHandle.setTouching(true, true);
        this.mHandle.animate().setInterpolator(Interpolators.TOUCH_RESPONSE).setDuration(150L).translationZ(this.mTouchElevation).start();
    }

    private void showTooltip(String str) {
        this.mTooltip.setText(str);
        if (this.mTooltip.getVisibility() == 0) {
            return;
        }
        this.mTooltip.setVisibility(0);
        this.mTooltip.setAlpha(1.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void toggleButtons() {
        DividerResizeMenu dividerResizeMenu = this.mResizeMenu;
        if (dividerResizeMenu != null) {
            boolean zIsShowing = dividerResizeMenu.isShowing();
            DividerResizeMenu dividerResizeMenu2 = this.mResizeMenu;
            if (zIsShowing) {
                dividerResizeMenu2.hide();
            } else {
                dividerResizeMenu2.show();
            }
        }
    }

    private void updateMagneticSnapCalculation(int i) {
        DistanceGestureContext distanceGestureContext = this.mDistanceGestureContext;
        if (distanceGestureContext != null) {
            distanceGestureContext.setDragOffset(i);
        }
        ViewMotionValue viewMotionValue = this.mViewMotionValue;
        if (viewMotionValue != null) {
            viewMotionValue.setInput(i);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() != 4) {
            return super.dispatchTouchEvent(motionEvent);
        }
        hideButtons();
        return true;
    }

    public boolean isHandleHidden() {
        return this.mHideHandle;
    }

    public boolean isInteractive() {
        return this.mInteractive;
    }

    public boolean isMoving() {
        return this.mMoving;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        canvas.drawRect(this.mBackgroundRect, this.mPaint);
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.mDividerBar = (FrameLayout) findViewById(R.id.divider_bar);
        this.mHandle = (DividerHandleView) findViewById(R.id.docked_divider_handle);
        this.mCorners = (DividerRoundedCorner) findViewById(R.id.docked_divider_rounded_corner);
        this.mTooltip = (DividerTooltip) findViewById(R.id.docked_divider_tooltip);
        setClipChildren(false);
        setClipToPadding(false);
        this.mDividerBar.setClipChildren(false);
        this.mDividerBar.setClipToPadding(false);
        DividerResizeMenu dividerResizeMenu = new DividerResizeMenu(getContext());
        this.mResizeMenu = dividerResizeMenu;
        this.mDividerBar.addView(dividerResizeMenu, new FrameLayout.LayoutParams(-1, -1));
        this.mTouchElevation = getResources().getDimensionPixelSize(R.dimen.docked_stack_divider_lift_elevation);
        this.mDoubleTapDetector = new GestureDetector(getContext(), new DoubleTapListener(this, 0));
        this.mInteractive = true;
        this.mHideHandle = false;
        setOnTouchListener(this);
        this.mHandle.setAccessibilityDelegate(this.mHandleDelegate);
        setWillNotDraw(false);
        this.mPaint.setColor(getResources().getColor(R.color.split_divider_background, null));
        this.mPaint.setAntiAlias(true);
        this.mPaint.setStyle(Paint.Style.FILL);
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        if (!DeviceConfig.getBoolean("systemui", "cursor_hover_states_enabled", false)) {
            return false;
        }
        if (motionEvent.getAction() == 9) {
            setHovering();
            return true;
        }
        if (motionEvent.getAction() != 10) {
            return false;
        }
        releaseHovering();
        return true;
    }

    public void onInsetsChanged(InsetsState insetsState, boolean z) {
        this.mSplitLayout.getDividerBounds(this.mTempRect);
        if (!insetsState.isSourceOrDefaultVisible(InsetsSource.ID_IME, WindowInsets.Type.ime())) {
            for (int iSourceSize = insetsState.sourceSize() - 1; iSourceSize >= 0; iSourceSize--) {
                InsetsSource insetsSourceSourceAt = insetsState.sourceAt(iSourceSize);
                if (insetsSourceSourceAt.getType() == WindowInsets.Type.navigationBars() && insetsSourceSourceAt.hasFlags(2)) {
                    Rect rect = this.mTempRect;
                    rect.inset(insetsSourceSourceAt.calculateVisibleInsets(rect, rect));
                }
            }
        }
        if (this.mTempRect.equals(this.mDividerBounds)) {
            return;
        }
        if (z) {
            ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(this, DIVIDER_HEIGHT_PROPERTY, this.mDividerBounds.height(), this.mTempRect.height());
            objectAnimatorOfInt.setInterpolator(InsetsController.RESIZE_INTERPOLATOR);
            objectAnimatorOfInt.setDuration(300L);
            objectAnimatorOfInt.addListener(this.mAnimatorListener);
            objectAnimatorOfInt.start();
        } else {
            DIVIDER_HEIGHT_PROPERTY.set(this, Integer.valueOf(this.mTempRect.height()));
            this.mSetTouchRegion = true;
        }
        this.mDividerBounds.set(this.mTempRect);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) throws Resources.NotFoundException {
        super.onLayout(z, i, i2, i3, i4);
        DividerResizeMenu dividerResizeMenu = this.mResizeMenu;
        if (dividerResizeMenu != null && dividerResizeMenu.isShowing()) {
            this.mResizeMenu.updateButtons();
        }
        Resources resources = getResources();
        if (this.mSetTouchRegion) {
            int iMax = this.mHandleRegionWidth;
            int iMax2 = this.mHandleRegionHeight;
            DividerResizeMenu dividerResizeMenu2 = this.mResizeMenu;
            if (dividerResizeMenu2 != null && dividerResizeMenu2.isShowing()) {
                int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.split_divider_button_size);
                int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.split_divider_button_margin);
                if (this.mSplitLayout.isLeftRightSplit()) {
                    iMax2 = Math.max(iMax2, dimensionPixelSize);
                    iMax += (dimensionPixelSize + dimensionPixelSize2) * 2;
                } else {
                    iMax = Math.max(iMax, dimensionPixelSize);
                    iMax2 += (dimensionPixelSize + dimensionPixelSize2) * 2;
                }
            }
            int width = (getWidth() - iMax) / 2;
            int height = (getHeight() - iMax2) / 2;
            this.mTempRect.set(width, height, iMax + width, iMax2 + height);
            this.mSplitWindowManager.setTouchRegion(this.mTempRect);
            this.mSetTouchRegion = false;
        }
        if (z) {
            boolean zIsLeftRightSplit = this.mSplitLayout.isLeftRightSplit();
            int dimensionPixelSize3 = resources.getDimensionPixelSize(R.dimen.split_divider_bar_width);
            int width2 = zIsLeftRightSplit ? (getWidth() - dimensionPixelSize3) / 2 : 0;
            int height2 = zIsLeftRightSplit ? 0 : (getHeight() - dimensionPixelSize3) / 2;
            this.mBackgroundRect.set(width2, height2, zIsLeftRightSplit ? width2 + dimensionPixelSize3 : getWidth(), zIsLeftRightSplit ? getHeight() : height2 + dimensionPixelSize3);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public PointerIcon onResolvePointerIcon(MotionEvent motionEvent, int i) {
        return PointerIcon.getSystemIcon(getContext(), this.mSplitLayout.isLeftRightSplit() ? FlexibleUtils.FLEXIBLE_SYSTEM_EVENT_THERMAL_LEVEL_14 : 1015);
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00bd  */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouch(android.view.View r8, android.view.MotionEvent r9) {
        /*
            Method dump skipped, instructions count: 287
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.common.split.DividerView.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }

    @VisibleForTesting
    public void releaseHovering() {
        this.mHandle.setHovering(false, true);
        this.mHandle.animate().setInterpolator(Interpolators.FAST_OUT_SLOW_IN).setDuration(200L).translationZ(0.0f).start();
    }

    @VisibleForTesting
    public void setHovering() {
        this.mHandle.setHovering(true, true);
        this.mHandle.animate().setInterpolator(Interpolators.TOUCH_RESPONSE).setDuration(150L).translationZ(this.mTouchElevation).start();
    }

    public void setInteractive(boolean z, boolean z2, String str) {
        if (z == this.mInteractive) {
            return;
        }
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 6072005070485667526L, 12L, z ? "interactive" : "non-interactive", Boolean.valueOf(z2), String.valueOf(str));
        }
        this.mInteractive = z;
        this.mHideHandle = z2;
        int i = 0;
        if (!z && z2 && this.mMoving) {
            int dividerPosition = this.mSplitLayout.getDividerPosition();
            SplitLayout splitLayout = this.mSplitLayout;
            int i2 = this.mLastDraggingPosition;
            Interpolator interpolator = Interpolators.FAST_OUT_SLOW_IN;
            DividerView$$ExternalSyntheticLambda0 dividerView$$ExternalSyntheticLambda0 = new DividerView$$ExternalSyntheticLambda0();
            dividerView$$ExternalSyntheticLambda0.f$0 = this;
            dividerView$$ExternalSyntheticLambda0.f$1 = dividerPosition;
            VarHandle.storeStoreFence();
            splitLayout.flingDividerPosition(i2, dividerPosition, 250, interpolator, dividerView$$ExternalSyntheticLambda0);
            this.mMoving = false;
        }
        releaseTouching();
        DividerHandleView dividerHandleView = this.mHandle;
        if (!this.mInteractive && z2) {
            i = 4;
        }
        dividerHandleView.setVisibility(i);
    }

    public void setup(SplitLayout splitLayout, SplitWindowManager splitWindowManager, SurfaceControlViewHost surfaceControlViewHost, InsetsState insetsState, DesktopState desktopState) throws Resources.NotFoundException {
        this.mSplitLayout = splitLayout;
        this.mSplitWindowManager = splitWindowManager;
        this.mViewHost = surfaceControlViewHost;
        splitLayout.getDividerBounds(this.mDividerBounds);
        onInsetsChanged(insetsState, false);
        boolean zIsLeftRightSplit = this.mSplitLayout.isLeftRightSplit();
        this.mHandle.setIsLeftRightSplit(zIsLeftRightSplit);
        this.mCorners.setIsLeftRightSplit(zIsLeftRightSplit);
        this.mTooltip.setIsLeftRightSplit(zIsLeftRightSplit);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.mDividerBar.getLayoutParams();
        layoutParams.gravity = zIsLeftRightSplit ? 48 : 17;
        this.mDividerBar.setLayoutParams(layoutParams);
        this.mHandleRegionWidth = getResources().getDimensionPixelSize(zIsLeftRightSplit ? R.dimen.split_divider_handle_region_height : R.dimen.split_divider_handle_region_width);
        this.mHandleRegionHeight = getResources().getDimensionPixelSize(zIsLeftRightSplit ? R.dimen.split_divider_handle_region_width : desktopState.canEnterDesktopMode() ? R.dimen.desktop_mode_portrait_split_divider_handle_region_height : R.dimen.split_divider_handle_region_height);
        DividerResizeMenu dividerResizeMenu = this.mResizeMenu;
        if (dividerResizeMenu != null) {
            SplitLayout splitLayout2 = this.mSplitLayout;
            DividerView$$ExternalSyntheticLambda2 dividerView$$ExternalSyntheticLambda2 = new DividerView$$ExternalSyntheticLambda2();
            dividerView$$ExternalSyntheticLambda2.f$0 = this;
            VarHandle.storeStoreFence();
            dividerResizeMenu.setup(splitLayout2, dividerView$$ExternalSyntheticLambda2);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class DoubleTapListener extends GestureDetector.SimpleOnGestureListener {
        private DoubleTapListener() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTapEvent(MotionEvent motionEvent) {
            if (DividerView.this.mMoving || motionEvent.getAction() != 1) {
                return false;
            }
            if (DividerView.this.mSplitLayout != null) {
                DividerView.this.hideButtons();
                DividerView.this.mSplitLayout.onDoubleTappedDivider();
            }
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
            if (DividerView.this.mMoving) {
                return true;
            }
            DividerView.this.toggleButtons();
            return true;
        }

        public /* synthetic */ DoubleTapListener(DividerView dividerView, int i) {
            this();
        }
    }

    public DividerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mPaint = new Paint();
        this.mBackgroundRect = new Rect();
        this.mTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        this.mSetTouchRegion = true;
        this.mDraggedOutOfStartingRegion = false;
        this.mDividerBounds = new Rect();
        this.mTempRect = new Rect();
        this.mAnimatorListener = new AnimatorListenerAdapter() { // from class: com.android.wm.shell.common.split.DividerView.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                DividerView.this.mSetTouchRegion = true;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                DividerView.this.mSetTouchRegion = true;
            }
        };
        this.mHandleDelegate = new View.AccessibilityDelegate() { // from class: com.android.wm.shell.common.split.DividerView.3
            @Override // android.view.View.AccessibilityDelegate
            public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
                super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                DividerSnapAlgorithm dividerSnapAlgorithm = DividerView.this.mSplitLayout.mDividerSnapAlgorithm;
                boolean z = dividerSnapAlgorithm.areOffscreenRatiosSupported() && dividerSnapAlgorithm.getSnapMode() == 5;
                if (DividerView.this.mSplitLayout.isLeftRightSplit()) {
                    accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.action_move_tl_full, ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_left_full)));
                    if (dividerSnapAlgorithm.isFirstSplitTargetAvailable()) {
                        int i = z ? R.id.action_move_tl_90 : R.id.action_move_tl_70;
                        DividerView dividerView = DividerView.this;
                        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(i, z ? ((FrameLayout) dividerView).mContext.getString(R.string.accessibility_action_divider_left_90) : ((FrameLayout) dividerView).mContext.getString(R.string.accessibility_action_divider_left_70)));
                    }
                    if (z && dividerSnapAlgorithm.isSecondSplitTargetAvailable()) {
                        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.action_move_tl_70, ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_left_70)));
                    }
                    if (dividerSnapAlgorithm.showMiddleSplitTargetForAccessibility()) {
                        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.action_move_tl_50, ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_left_50)));
                    }
                    if (z && dividerSnapAlgorithm.isSecondLastSplitTargetAvailable()) {
                        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.action_move_tl_30, ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_left_30)));
                    }
                    if (dividerSnapAlgorithm.isLastSplitTargetAvailable()) {
                        int i2 = z ? R.id.action_move_tl_10 : R.id.action_move_tl_30;
                        DividerView dividerView2 = DividerView.this;
                        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(i2, z ? ((FrameLayout) dividerView2).mContext.getString(R.string.accessibility_action_divider_left_10) : ((FrameLayout) dividerView2).mContext.getString(R.string.accessibility_action_divider_left_30)));
                    }
                    accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.action_move_rb_full, ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_right_full)));
                    accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.action_swap_apps, ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_swap_horizontal)));
                    return;
                }
                accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.action_move_tl_full, ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_top_full)));
                if (dividerSnapAlgorithm.isFirstSplitTargetAvailable()) {
                    int i3 = z ? R.id.action_move_tl_90 : R.id.action_move_tl_70;
                    DividerView dividerView3 = DividerView.this;
                    accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(i3, z ? ((FrameLayout) dividerView3).mContext.getString(R.string.accessibility_action_divider_top_90) : ((FrameLayout) dividerView3).mContext.getString(R.string.accessibility_action_divider_top_70)));
                    accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.action_move_tl_70, ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_top_70)));
                }
                if (z && dividerSnapAlgorithm.isSecondSplitTargetAvailable()) {
                    accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.action_move_tl_70, ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_top_70)));
                }
                if (dividerSnapAlgorithm.showMiddleSplitTargetForAccessibility()) {
                    accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.action_move_tl_50, ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_top_50)));
                }
                if (z && dividerSnapAlgorithm.isSecondLastSplitTargetAvailable()) {
                    accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.action_move_tl_30, ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_top_30)));
                }
                if (dividerSnapAlgorithm.isLastSplitTargetAvailable()) {
                    int i4 = z ? R.id.action_move_tl_10 : R.id.action_move_tl_30;
                    DividerView dividerView4 = DividerView.this;
                    accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(i4, z ? ((FrameLayout) dividerView4).mContext.getString(R.string.accessibility_action_divider_top_10) : ((FrameLayout) dividerView4).mContext.getString(R.string.accessibility_action_divider_top_30)));
                }
                accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.action_move_rb_full, ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_bottom_full)));
                accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.action_swap_apps, ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_swap_vertical)));
            }

            @Override // android.view.View.AccessibilityDelegate
            public boolean performAccessibilityAction(View view, int i, Bundle bundle) {
                int i2 = R.id.action_swap_apps;
                DividerView dividerView = DividerView.this;
                if (i == i2) {
                    dividerView.mSplitLayout.onDoubleTappedDivider();
                    return true;
                }
                DividerSnapAlgorithm dividerSnapAlgorithm = dividerView.mSplitLayout.mDividerSnapAlgorithm;
                boolean z = dividerSnapAlgorithm.areOffscreenRatiosSupported() && dividerSnapAlgorithm.getSnapMode() == 5;
                DividerSnapAlgorithm.SnapTarget dismissEndTarget = i == R.id.action_move_tl_full ? dividerSnapAlgorithm.getDismissEndTarget() : i == R.id.action_move_tl_90 ? dividerSnapAlgorithm.getLastSplitTarget() : i == R.id.action_move_tl_70 ? z ? dividerSnapAlgorithm.getSecondLastSplitTarget() : dividerSnapAlgorithm.getLastSplitTarget() : i == R.id.action_move_tl_50 ? dividerSnapAlgorithm.getMiddleTarget() : i == R.id.action_move_tl_30 ? z ? dividerSnapAlgorithm.getSecondSplitTarget() : dividerSnapAlgorithm.getFirstSplitTarget() : i == R.id.action_move_tl_10 ? dividerSnapAlgorithm.getFirstSplitTarget() : i == R.id.action_move_rb_full ? dividerSnapAlgorithm.getDismissStartTarget() : null;
                if (dismissEndTarget == null) {
                    return super.performAccessibilityAction(view, i, bundle);
                }
                DividerView.this.mSplitLayout.snapToTarget(DividerView.this.mSplitLayout.getDividerPosition(), dismissEndTarget);
                return true;
            }
        };
    }

    public DividerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mPaint = new Paint();
        this.mBackgroundRect = new Rect();
        this.mTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        this.mSetTouchRegion = true;
        this.mDraggedOutOfStartingRegion = false;
        this.mDividerBounds = new Rect();
        this.mTempRect = new Rect();
        this.mAnimatorListener = new AnimatorListenerAdapter() { // from class: com.android.wm.shell.common.split.DividerView.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                DividerView.this.mSetTouchRegion = true;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                DividerView.this.mSetTouchRegion = true;
            }
        };
        this.mHandleDelegate = new View.AccessibilityDelegate() { // from class: com.android.wm.shell.common.split.DividerView.3
            @Override // android.view.View.AccessibilityDelegate
            public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
                super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                DividerSnapAlgorithm dividerSnapAlgorithm = DividerView.this.mSplitLayout.mDividerSnapAlgorithm;
                boolean z = dividerSnapAlgorithm.areOffscreenRatiosSupported() && dividerSnapAlgorithm.getSnapMode() == 5;
                if (DividerView.this.mSplitLayout.isLeftRightSplit()) {
                    accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.action_move_tl_full, ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_left_full)));
                    if (dividerSnapAlgorithm.isFirstSplitTargetAvailable()) {
                        int i2 = z ? R.id.action_move_tl_90 : R.id.action_move_tl_70;
                        DividerView dividerView = DividerView.this;
                        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(i2, z ? ((FrameLayout) dividerView).mContext.getString(R.string.accessibility_action_divider_left_90) : ((FrameLayout) dividerView).mContext.getString(R.string.accessibility_action_divider_left_70)));
                    }
                    if (z && dividerSnapAlgorithm.isSecondSplitTargetAvailable()) {
                        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.action_move_tl_70, ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_left_70)));
                    }
                    if (dividerSnapAlgorithm.showMiddleSplitTargetForAccessibility()) {
                        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.action_move_tl_50, ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_left_50)));
                    }
                    if (z && dividerSnapAlgorithm.isSecondLastSplitTargetAvailable()) {
                        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.action_move_tl_30, ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_left_30)));
                    }
                    if (dividerSnapAlgorithm.isLastSplitTargetAvailable()) {
                        int i22 = z ? R.id.action_move_tl_10 : R.id.action_move_tl_30;
                        DividerView dividerView2 = DividerView.this;
                        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(i22, z ? ((FrameLayout) dividerView2).mContext.getString(R.string.accessibility_action_divider_left_10) : ((FrameLayout) dividerView2).mContext.getString(R.string.accessibility_action_divider_left_30)));
                    }
                    accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.action_move_rb_full, ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_right_full)));
                    accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.action_swap_apps, ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_swap_horizontal)));
                    return;
                }
                accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.action_move_tl_full, ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_top_full)));
                if (dividerSnapAlgorithm.isFirstSplitTargetAvailable()) {
                    int i3 = z ? R.id.action_move_tl_90 : R.id.action_move_tl_70;
                    DividerView dividerView3 = DividerView.this;
                    accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(i3, z ? ((FrameLayout) dividerView3).mContext.getString(R.string.accessibility_action_divider_top_90) : ((FrameLayout) dividerView3).mContext.getString(R.string.accessibility_action_divider_top_70)));
                    accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.action_move_tl_70, ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_top_70)));
                }
                if (z && dividerSnapAlgorithm.isSecondSplitTargetAvailable()) {
                    accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.action_move_tl_70, ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_top_70)));
                }
                if (dividerSnapAlgorithm.showMiddleSplitTargetForAccessibility()) {
                    accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.action_move_tl_50, ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_top_50)));
                }
                if (z && dividerSnapAlgorithm.isSecondLastSplitTargetAvailable()) {
                    accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.action_move_tl_30, ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_top_30)));
                }
                if (dividerSnapAlgorithm.isLastSplitTargetAvailable()) {
                    int i4 = z ? R.id.action_move_tl_10 : R.id.action_move_tl_30;
                    DividerView dividerView4 = DividerView.this;
                    accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(i4, z ? ((FrameLayout) dividerView4).mContext.getString(R.string.accessibility_action_divider_top_10) : ((FrameLayout) dividerView4).mContext.getString(R.string.accessibility_action_divider_top_30)));
                }
                accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.action_move_rb_full, ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_bottom_full)));
                accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.action_swap_apps, ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_swap_vertical)));
            }

            @Override // android.view.View.AccessibilityDelegate
            public boolean performAccessibilityAction(View view, int i2, Bundle bundle) {
                int i22 = R.id.action_swap_apps;
                DividerView dividerView = DividerView.this;
                if (i2 == i22) {
                    dividerView.mSplitLayout.onDoubleTappedDivider();
                    return true;
                }
                DividerSnapAlgorithm dividerSnapAlgorithm = dividerView.mSplitLayout.mDividerSnapAlgorithm;
                boolean z = dividerSnapAlgorithm.areOffscreenRatiosSupported() && dividerSnapAlgorithm.getSnapMode() == 5;
                DividerSnapAlgorithm.SnapTarget dismissEndTarget = i2 == R.id.action_move_tl_full ? dividerSnapAlgorithm.getDismissEndTarget() : i2 == R.id.action_move_tl_90 ? dividerSnapAlgorithm.getLastSplitTarget() : i2 == R.id.action_move_tl_70 ? z ? dividerSnapAlgorithm.getSecondLastSplitTarget() : dividerSnapAlgorithm.getLastSplitTarget() : i2 == R.id.action_move_tl_50 ? dividerSnapAlgorithm.getMiddleTarget() : i2 == R.id.action_move_tl_30 ? z ? dividerSnapAlgorithm.getSecondSplitTarget() : dividerSnapAlgorithm.getFirstSplitTarget() : i2 == R.id.action_move_tl_10 ? dividerSnapAlgorithm.getFirstSplitTarget() : i2 == R.id.action_move_rb_full ? dividerSnapAlgorithm.getDismissStartTarget() : null;
                if (dismissEndTarget == null) {
                    return super.performAccessibilityAction(view, i2, bundle);
                }
                DividerView.this.mSplitLayout.snapToTarget(DividerView.this.mSplitLayout.getDividerPosition(), dismissEndTarget);
                return true;
            }
        };
    }

    public DividerView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.mPaint = new Paint();
        this.mBackgroundRect = new Rect();
        this.mTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        this.mSetTouchRegion = true;
        this.mDraggedOutOfStartingRegion = false;
        this.mDividerBounds = new Rect();
        this.mTempRect = new Rect();
        this.mAnimatorListener = new AnimatorListenerAdapter() { // from class: com.android.wm.shell.common.split.DividerView.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                DividerView.this.mSetTouchRegion = true;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                DividerView.this.mSetTouchRegion = true;
            }
        };
        this.mHandleDelegate = new View.AccessibilityDelegate() { // from class: com.android.wm.shell.common.split.DividerView.3
            @Override // android.view.View.AccessibilityDelegate
            public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
                super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                DividerSnapAlgorithm dividerSnapAlgorithm = DividerView.this.mSplitLayout.mDividerSnapAlgorithm;
                boolean z = dividerSnapAlgorithm.areOffscreenRatiosSupported() && dividerSnapAlgorithm.getSnapMode() == 5;
                if (DividerView.this.mSplitLayout.isLeftRightSplit()) {
                    accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.action_move_tl_full, ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_left_full)));
                    if (dividerSnapAlgorithm.isFirstSplitTargetAvailable()) {
                        int i22 = z ? R.id.action_move_tl_90 : R.id.action_move_tl_70;
                        DividerView dividerView = DividerView.this;
                        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(i22, z ? ((FrameLayout) dividerView).mContext.getString(R.string.accessibility_action_divider_left_90) : ((FrameLayout) dividerView).mContext.getString(R.string.accessibility_action_divider_left_70)));
                    }
                    if (z && dividerSnapAlgorithm.isSecondSplitTargetAvailable()) {
                        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.action_move_tl_70, ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_left_70)));
                    }
                    if (dividerSnapAlgorithm.showMiddleSplitTargetForAccessibility()) {
                        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.action_move_tl_50, ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_left_50)));
                    }
                    if (z && dividerSnapAlgorithm.isSecondLastSplitTargetAvailable()) {
                        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.action_move_tl_30, ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_left_30)));
                    }
                    if (dividerSnapAlgorithm.isLastSplitTargetAvailable()) {
                        int i222 = z ? R.id.action_move_tl_10 : R.id.action_move_tl_30;
                        DividerView dividerView2 = DividerView.this;
                        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(i222, z ? ((FrameLayout) dividerView2).mContext.getString(R.string.accessibility_action_divider_left_10) : ((FrameLayout) dividerView2).mContext.getString(R.string.accessibility_action_divider_left_30)));
                    }
                    accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.action_move_rb_full, ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_right_full)));
                    accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.action_swap_apps, ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_swap_horizontal)));
                    return;
                }
                accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.action_move_tl_full, ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_top_full)));
                if (dividerSnapAlgorithm.isFirstSplitTargetAvailable()) {
                    int i3 = z ? R.id.action_move_tl_90 : R.id.action_move_tl_70;
                    DividerView dividerView3 = DividerView.this;
                    accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(i3, z ? ((FrameLayout) dividerView3).mContext.getString(R.string.accessibility_action_divider_top_90) : ((FrameLayout) dividerView3).mContext.getString(R.string.accessibility_action_divider_top_70)));
                    accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.action_move_tl_70, ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_top_70)));
                }
                if (z && dividerSnapAlgorithm.isSecondSplitTargetAvailable()) {
                    accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.action_move_tl_70, ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_top_70)));
                }
                if (dividerSnapAlgorithm.showMiddleSplitTargetForAccessibility()) {
                    accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.action_move_tl_50, ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_top_50)));
                }
                if (z && dividerSnapAlgorithm.isSecondLastSplitTargetAvailable()) {
                    accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.action_move_tl_30, ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_top_30)));
                }
                if (dividerSnapAlgorithm.isLastSplitTargetAvailable()) {
                    int i4 = z ? R.id.action_move_tl_10 : R.id.action_move_tl_30;
                    DividerView dividerView4 = DividerView.this;
                    accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(i4, z ? ((FrameLayout) dividerView4).mContext.getString(R.string.accessibility_action_divider_top_10) : ((FrameLayout) dividerView4).mContext.getString(R.string.accessibility_action_divider_top_30)));
                }
                accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.action_move_rb_full, ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_bottom_full)));
                accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.action_swap_apps, ((FrameLayout) DividerView.this).mContext.getString(R.string.accessibility_action_divider_swap_vertical)));
            }

            @Override // android.view.View.AccessibilityDelegate
            public boolean performAccessibilityAction(View view, int i22, Bundle bundle) {
                int i222 = R.id.action_swap_apps;
                DividerView dividerView = DividerView.this;
                if (i22 == i222) {
                    dividerView.mSplitLayout.onDoubleTappedDivider();
                    return true;
                }
                DividerSnapAlgorithm dividerSnapAlgorithm = dividerView.mSplitLayout.mDividerSnapAlgorithm;
                boolean z = dividerSnapAlgorithm.areOffscreenRatiosSupported() && dividerSnapAlgorithm.getSnapMode() == 5;
                DividerSnapAlgorithm.SnapTarget dismissEndTarget = i22 == R.id.action_move_tl_full ? dividerSnapAlgorithm.getDismissEndTarget() : i22 == R.id.action_move_tl_90 ? dividerSnapAlgorithm.getLastSplitTarget() : i22 == R.id.action_move_tl_70 ? z ? dividerSnapAlgorithm.getSecondLastSplitTarget() : dividerSnapAlgorithm.getLastSplitTarget() : i22 == R.id.action_move_tl_50 ? dividerSnapAlgorithm.getMiddleTarget() : i22 == R.id.action_move_tl_30 ? z ? dividerSnapAlgorithm.getSecondSplitTarget() : dividerSnapAlgorithm.getFirstSplitTarget() : i22 == R.id.action_move_tl_10 ? dividerSnapAlgorithm.getFirstSplitTarget() : i22 == R.id.action_move_rb_full ? dividerSnapAlgorithm.getDismissStartTarget() : null;
                if (dismissEndTarget == null) {
                    return super.performAccessibilityAction(view, i22, bundle);
                }
                DividerView.this.mSplitLayout.snapToTarget(DividerView.this.mSplitLayout.getDividerPosition(), dismissEndTarget);
                return true;
            }
        };
    }
}
