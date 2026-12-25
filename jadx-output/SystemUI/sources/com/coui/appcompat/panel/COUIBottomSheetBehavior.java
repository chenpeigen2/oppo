package com.coui.appcompat.panel;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import android.view.animation.PathInterpolator;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.accessibility.AccessibilityViewCommand;
import androidx.customview.view.AbsSavedState;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import androidx.recyclerview.widget.ChildHelper$$ExternalSyntheticOutline0;
import com.android.launcher3.icons.IconProvider$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.coui.appcompat.animation.COUIOutEaseInterpolator;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringForce;
import com.coui.appcompat.log.COUILog;
import com.coui.appcompat.panel.COUIViewDragHelper;
import com.coui.appcompat.uiutil.UIUtil;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.heytap.accessory.constant.AFConstants;
import com.oplus.physicsengine.engine.AnimationListener;
import com.oplus.physicsengine.engine.AnimationUpdateListener;
import com.oplus.physicsengine.engine.BaseBehavior;
import com.oplus.physicsengine.engine.DragBehavior;
import com.oplus.physicsengine.engine.FloatValueHolder;
import com.oplus.physicsengine.engine.PhysicalAnimator;
import com.oplus.transition.OplusAnimationController;
import com.oplus.transition.ShellContinuousTransitionController;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class COUIBottomSheetBehavior<V extends View> extends BottomSheetBehavior<V> implements AnimationListener, AnimationUpdateListener {
    private static final int BOTTOM_DISPLAY_VIEW_HEIGHT_LONG_TO_SHORT = 1;
    private static final int BOTTOM_DISPLAY_VIEW_HEIGHT_SHORT_TO_LONG = 2;
    private static final int CENTER_DISPLAY_VIEW_HEIGHT_LONG_TO_SHORT = 3;
    private static final int CENTER_DISPLAY_VIEW_HEIGHT_SHORT_TO_LONG = 4;
    private static final int CORNER_ANIMATION_DURATION = 500;
    private static boolean DEBUG = false;
    private static final int DEFAULT_DISPLAY = 0;
    private static final float DEFAULT_PHYSICS_DAMPING_RATIO = 0.6f;
    private static final float DEFAULT_PHYSICS_FREQUENCY = 16.0f;
    private static final float DEFAULT_TRANSLATE_HIDING_ANIMATOR_DURATION = 333.0f;
    private static final int DEF_STYLE_RES;
    private static final int DRAG_TO_HIDDEN_SPEED_THRESHOLD = 5000;
    private static final float HIDE_FRICTION = 0.1f;
    private static final float HIDE_THRESHOLD = 0.5f;
    public static final int PEEK_HEIGHT_AUTO = -1;
    private static final float PHYSICS_UNSET = Float.MIN_VALUE;
    private static final String PROPERTY_OFFSET_TOP_AND_BOTTOM = "offsetTopAndBottom";
    private static final int PULL_UP_DY_THRESHOLD = -100;
    private static final float PULL_UP_FRICTION = 0.5f;
    private static final int PULL_UP_SPEED_THRESHOLD = 10000;
    public static final int SAVE_ALL = -1;
    public static final int SAVE_FIT_TO_CONTENTS = 2;
    public static final int SAVE_HIDEABLE = 4;
    public static final int SAVE_NONE = 0;
    public static final int SAVE_PEEK_HEIGHT = 1;
    public static final int SAVE_SKIP_COLLAPSED = 8;
    private static final float SETTLE_ANIM_SPRING_BOUNCE = 0.0f;
    private static final float SETTLE_ANIM_SPRING_RESPONSE = 0.4f;
    private static final int SHAKE_HAND_MOVING_BASE_DOWN_VELOCITY = 100;
    private static final int SHAKE_HAND_MOVING_BASE_UP_VELOCITY = -100;
    private static final int SHAKE_HAND_MOVING_DIRECTION_DEFAULT = 0;
    private static final int SHAKE_HAND_MOVING_DIRECTION_DOWN = 2;
    private static final int SHAKE_HAND_MOVING_DIRECTION_UP = 1;
    private static final float SHAKE_HAND_MOVING_FACTOR = 0.4f;
    private static final int SIGNIFICANT_VEL_THRESHOLD = 500;
    public static final int STATE_COLLAPSED = 4;
    public static final int STATE_DRAGGING = 1;
    public static final int STATE_EXPANDED = 3;
    public static final int STATE_HALF_EXPANDED = 6;
    public static final int STATE_HIDDEN = 5;
    public static final int STATE_SETTLING = 2;
    private static final String TAG = "BottomSheetBehavior";
    private static final int VERTICAL_SLIDING_PARAMETER_THRESHOLD = 2;
    int activePointerId;
    private float alphaRadio;
    private final ArrayList<COUIBottomSheetCallback> callbacks;
    int collapsedOffset;
    private final COUIViewDragHelper.Callback dragCallback;
    private boolean draggable;
    float elevation;
    int expandedOffset;
    private boolean fitToContents;
    int fitToContentsOffset;
    private boolean gestureInsetBottomIgnored;
    int halfExpandedOffset;
    float halfExpandedRatio;
    boolean hideable;
    private boolean ignoreEvents;
    private Map<View, Integer> importantForAccessibilityMap;
    private int initialX;
    private int initialY;
    private ValueAnimator interpolatorAnimator;
    private boolean isShapeExpanded;
    private int lastNestedScrollDy;
    private Rect mBarRect;
    COUIPanelDragListener mCOUIPanelDragListener;
    private boolean mCanHideKeyboard;
    private Context mContext;
    private int mCurTop;
    private int mCurrentHeightChangeAnimToken;
    private int mDialogMaxHeight;
    private DragBehavior mDragBehavior;
    private View mDragChild;
    private float mDragCurrentValue;
    private float mDragDampingRatio;
    private float mDragFrequency;
    private FloatValueHolder mDragValueHolder;
    private boolean mGlobalDrag;
    boolean mHalfExpandOffsetUseParentRootViewHeight;
    private boolean mIsHandlePanel;
    private boolean mIsIgnoreExpandedOffsetChange;
    private boolean mIsInTinyScreen;
    private boolean mIsNestedScrollingCheckEnabled;
    private int mLastMeasureHeight;
    private int mLastOffsetInFling;
    private int mLastOrientation;
    private boolean mLayoutAtMaxHeight;
    private int mLayoutBottom;
    private Rect mLayoutRect;
    private OnNestedScrollingChild mOnNestedScrollingChild;
    private COUISpringAnimation mPanelHeightChangeAnim;
    private OnPanelHeightChangeAnimListener mPanelHeightChangeAnimListener;
    private COUISpringForce mPanelHeightSpringForce;
    private int mPanelPaddingBottom;
    private Rect mParentRect;
    private PhysicalAnimator mPhysicalAnimator;
    private boolean mPhysicsEnable;
    int mPressDownState;
    private COUIPanelPullUpListener mPullUpListener;
    private PullUpToDismissPanelListener mPullUpToDismissPanelListener;
    private int mRunningHeightChangeAnimToken;
    private int mSettleTargetState;
    private int mShakeHandMovingDirection;
    private boolean mStartHeightChangeAnim;
    private int mStartTopValue;
    private int mTargetState;
    private int mViewHeightType;
    private int mWantTop;
    private float mYVelocity;
    private MaterialShapeDrawable materialShapeDrawable;
    private float maximumVelocity;
    private boolean nestedScrolled;
    WeakReference<View> nestedScrollingChildRef;
    int parentHeight;
    int parentMarginTop;
    int parentRootViewHeight;
    int parentWidth;
    private int peekHeight;
    private boolean peekHeightAuto;
    private int peekHeightMin;
    private int saveFlags;
    private ShapeAppearanceModel shapeAppearanceModelDefault;
    private boolean shapeThemingEnabled;
    private boolean skipCollapsed;
    int state;
    boolean touchingScrollingChild;
    private boolean updateImportantForAccessibilityOnSiblings;
    private VelocityTracker velocityTracker;
    COUIViewDragHelper viewDragHelper;
    WeakReference<V> viewRef;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class COUIBottomSheetCallback {
        public abstract void onSlide(View view, float f);

        public abstract void onStateChanged(View view, int i);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface OnNestedScrollingChild {
        View getNestedScrollingChild();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface OnPanelHeightChangeAnimListener {
        default void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f) {
        }

        default void onAnimationStart() {
        }

        default void onAnimationUpdate(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    interface PullUpToDismissPanelListener {
        void onPullUpDismiss();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @Retention(RetentionPolicy.SOURCE)
    public @interface SaveFlags {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @Retention(RetentionPolicy.SOURCE)
    public @interface State {
    }

    static {
        DEBUG = COUILog.LOG_DEBUG || Log.isLoggable(TAG, 3);
        DEF_STYLE_RES = R.style.Widget_Design_BottomSheet_Modal;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x009d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public COUIBottomSheetBehavior(android.content.Context r13, android.util.AttributeSet r14) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 304
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.panel.COUIBottomSheetBehavior.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    private void addAccessibilityActionForState(V v, AccessibilityNodeInfoCompat.AccessibilityActionCompat accessibilityActionCompat, final int i) {
        ViewCompat.replaceAccessibilityAction(v, accessibilityActionCompat, null, new AccessibilityViewCommand() { // from class: com.coui.appcompat.panel.COUIBottomSheetBehavior.8
            @Override // androidx.core.view.accessibility.AccessibilityViewCommand
            public boolean perform(View view, AccessibilityViewCommand.CommandArguments commandArguments) {
                COUIBottomSheetBehavior.this.setPanelState(i);
                return true;
            }
        });
    }

    private void calculateCollapsedOffset() {
        int iCalculatePeekHeight = calculatePeekHeight();
        boolean z = this.fitToContents;
        int i = this.parentHeight;
        if (z) {
            this.collapsedOffset = Math.max(i - iCalculatePeekHeight, this.fitToContentsOffset);
        } else {
            this.collapsedOffset = i - iCalculatePeekHeight;
        }
    }

    private void calculateHalfExpandedOffset() {
        this.halfExpandedOffset = (int) ((1.0f - this.halfExpandedRatio) * this.parentHeight);
        if (DEBUG) {
            StringBuilder sb = new StringBuilder("calculateHalfExpandedOffset: halfExpandedRatio=");
            sb.append(this.halfExpandedRatio);
            sb.append(" halfExpandedOffset=");
            Fragment$5$$ExternalSyntheticOutline0.m(this.halfExpandedOffset, TAG, sb);
        }
        if (this.mHalfExpandOffsetUseParentRootViewHeight && this.mIsHandlePanel && this.halfExpandedRatio == 0.5f) {
            this.halfExpandedOffset = (this.parentRootViewHeight / 2) - this.parentMarginTop;
            if (DEBUG) {
                Fragment$5$$ExternalSyntheticOutline0.m(this.halfExpandedOffset, TAG, new StringBuilder("calculateHalfExpandedOffset: modified halfExpandedOffset="));
            }
        }
        if (this.mIsHandlePanel) {
            this.halfExpandedOffset = Math.max(this.halfExpandedOffset, getExpandedOffset());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void calculatePanelOutsideAlpha(View view) {
        float top = 1.0f - ((view.getTop() - getExpandedOffset()) / this.parentHeight);
        this.alphaRadio = top;
        COUIPanelPullUpListener cOUIPanelPullUpListener = this.mPullUpListener;
        if (cOUIPanelPullUpListener != null) {
            cOUIPanelPullUpListener.onOffsetChanged(top);
        }
    }

    private int calculatePeekHeight() {
        return this.peekHeightAuto ? Math.max(this.peekHeightMin, this.parentHeight - ((this.parentWidth * 9) / 16)) : this.peekHeight;
    }

    private void checkOrientationChange() {
        int i = this.mContext.getResources().getConfiguration().orientation;
        int i2 = this.mLastOrientation;
        if (i2 != -1 && i2 != i && this.mStartHeightChangeAnim) {
            this.mStartHeightChangeAnim = false;
        }
        this.mLastOrientation = i;
    }

    private void createMaterialShapeDrawable(Context context, AttributeSet attributeSet, boolean z, ColorStateList colorStateList) {
        if (this.shapeThemingEnabled) {
            this.shapeAppearanceModelDefault = ShapeAppearanceModel.builder(context, attributeSet, R.attr.bottomSheetStyle, DEF_STYLE_RES).build();
            MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable(this.shapeAppearanceModelDefault);
            this.materialShapeDrawable = materialShapeDrawable;
            materialShapeDrawable.initializeElevationOverlay(context);
            if (z && colorStateList != null) {
                this.materialShapeDrawable.setFillColor(colorStateList);
                return;
            }
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(android.R.attr.colorBackground, typedValue, true);
            this.materialShapeDrawable.setTint(typedValue.data);
        }
    }

    private void createPanelHeightChangeAnim() {
        androidx.dynamicanimation.animation.FloatValueHolder floatValueHolder = new androidx.dynamicanimation.animation.FloatValueHolder(0.0f);
        COUISpringForce cOUISpringForce = new COUISpringForce();
        this.mPanelHeightSpringForce = cOUISpringForce;
        cOUISpringForce.setBounce(0.0f);
        COUISpringAnimation spring = new COUISpringAnimation(floatValueHolder).setSpring(this.mPanelHeightSpringForce);
        this.mPanelHeightChangeAnim = spring;
        spring.addUpdateListener(new COUIDynamicAnimation.OnAnimationUpdateListener() { // from class: com.coui.appcompat.panel.COUIBottomSheetBehavior.1
            @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationUpdateListener
            public void onAnimationUpdate(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
                int i = COUIBottomSheetBehavior.this.mViewHeightType;
                COUIBottomSheetBehavior cOUIBottomSheetBehavior = COUIBottomSheetBehavior.this;
                if (i == 0) {
                    cOUIBottomSheetBehavior.panelHeightVerticalMoving(f);
                } else {
                    cOUIBottomSheetBehavior.panelHeightAdaptive(cOUIDynamicAnimation, f, f2);
                }
            }
        });
        this.mPanelHeightChangeAnim.addEndListener(new COUIDynamicAnimation.OnAnimationEndListener() { // from class: com.coui.appcompat.panel.COUIBottomSheetBehavior.2
            @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
            public void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
                int i = COUIBottomSheetBehavior.this.mViewHeightType;
                COUIBottomSheetBehavior cOUIBottomSheetBehavior = COUIBottomSheetBehavior.this;
                if (i == 0) {
                    cOUIBottomSheetBehavior.setStateInternal(cOUIBottomSheetBehavior.mSettleTargetState);
                    COUIBottomSheetBehavior.this.viewDragHelper.setDragState(0);
                    return;
                }
                if (cOUIBottomSheetBehavior.mPanelHeightChangeAnimListener != null) {
                    COUIBottomSheetBehavior.this.mPanelHeightChangeAnimListener.onAnimationEnd(cOUIDynamicAnimation, z, f2);
                }
                COUIBottomSheetBehavior.this.mViewHeightType = 0;
                if (COUIBottomSheetBehavior.this.mRunningHeightChangeAnimToken == COUIBottomSheetBehavior.this.mCurrentHeightChangeAnimToken) {
                    COUIBottomSheetBehavior.this.mStartHeightChangeAnim = false;
                }
                WeakReference<V> weakReference = COUIBottomSheetBehavior.this.viewRef;
                if (weakReference == null || weakReference.get() == null) {
                    return;
                }
                COUIBottomSheetBehavior.this.setOutlineBottomOffset(0);
                COUIBottomSheetBehavior.this.viewRef.get().requestLayout();
            }
        });
    }

    private void createShapeValueAnimator() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.interpolatorAnimator = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(500L);
        this.interpolatorAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.coui.appcompat.panel.COUIBottomSheetBehavior.4
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (COUIBottomSheetBehavior.this.materialShapeDrawable != null) {
                    COUIBottomSheetBehavior.this.materialShapeDrawable.setInterpolation(fFloatValue);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dragToNewTop(View view, float f) {
        DragBehavior dragBehavior = this.mDragBehavior;
        if (dragBehavior.mIsDragging) {
            dragBehavior.dragTo(f, 0.0f);
            return;
        }
        this.mDragChild = view;
        float top = view.getTop();
        this.mDragValueHolder.setStartValue(top);
        this.mDragBehavior.beginDrag(top, 0.0f, top, 0.0f);
        this.mDragCurrentValue = top;
    }

    public static <V extends View> COUIBottomSheetBehavior<V> from(V v) {
        ViewGroup.LayoutParams layoutParams = v.getLayoutParams();
        if (!(layoutParams instanceof CoordinatorLayout.LayoutParams)) {
            Path$$ExternalSyntheticBUOutline0.m("The view is not a child of CoordinatorLayout");
            return null;
        }
        CoordinatorLayout.Behavior behavior = ((CoordinatorLayout.LayoutParams) layoutParams).getBehavior();
        if (behavior instanceof COUIBottomSheetBehavior) {
            return (COUIBottomSheetBehavior) behavior;
        }
        Path$$ExternalSyntheticBUOutline0.m("The view is not associated with COUIBottomSheetBehavior");
        return null;
    }

    private Rect getLayoutRect(CoordinatorLayout coordinatorLayout, View view, int i) {
        CoordinatorLayout.LayoutParams layoutParams = (CoordinatorLayout.LayoutParams) view.getLayoutParams();
        this.mParentRect.set(coordinatorLayout.getPaddingLeft() + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin, coordinatorLayout.getPaddingTop() + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin, (coordinatorLayout.getWidth() - coordinatorLayout.getPaddingRight()) - ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin, (coordinatorLayout.getHeight() - coordinatorLayout.getPaddingBottom()) - ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin);
        WindowInsetsCompat lastWindowInsets = coordinatorLayout.getLastWindowInsets();
        if (lastWindowInsets != null) {
            WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
            if (coordinatorLayout.getFitsSystemWindows() && !view.getFitsSystemWindows()) {
                Rect rect = this.mParentRect;
                rect.left = lastWindowInsets.getSystemWindowInsetLeft() + rect.left;
                Rect rect2 = this.mParentRect;
                rect2.top = lastWindowInsets.getSystemWindowInsetTop() + rect2.top;
                this.mParentRect.right -= lastWindowInsets.getSystemWindowInsetRight();
                this.mParentRect.bottom -= lastWindowInsets.getSystemWindowInsetBottom();
            }
        }
        Gravity.apply(resolveGravity(layoutParams.gravity), view.getMeasuredWidth(), view.getMeasuredHeight(), this.mParentRect, this.mLayoutRect, i);
        return this.mLayoutRect;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getMarginBottom(View view) {
        if (view == null) {
            return 0;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
        }
        return 0;
    }

    private int getTargetTopForState(int i) {
        if (i == 3) {
            return getExpandedOffset();
        }
        if (i == 4) {
            return this.collapsedOffset;
        }
        if (i == 5) {
            return this.parentRootViewHeight;
        }
        if (i != 6) {
            return -1;
        }
        return this.halfExpandedOffset;
    }

    private View getVisiblePanelContentLayout(ViewGroup viewGroup) {
        if (viewGroup == null) {
            return null;
        }
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View childAt = viewGroup.getChildAt(i);
            if ((childAt instanceof COUIPanelContentLayout) && childAt.getVisibility() == 0) {
                return childAt;
            }
        }
        return null;
    }

    private int getWantTop(V v, int i) {
        float ratio;
        boolean hasAnchor;
        if (v instanceof COUIPanelPercentFrameLayout) {
            COUIPanelPercentFrameLayout cOUIPanelPercentFrameLayout = (COUIPanelPercentFrameLayout) v;
            ratio = cOUIPanelPercentFrameLayout.getRatio();
            hasAnchor = cOUIPanelPercentFrameLayout.getHasAnchor();
        } else {
            ratio = 1.0f;
            hasAnchor = false;
        }
        if (!this.mIsIgnoreExpandedOffsetChange) {
            int marginBottom = getMarginBottom(v);
            if (hasAnchor) {
                this.fitToContentsOffset = 0;
            } else {
                this.fitToContentsOffset = (int) Math.max(0.0f, ((this.parentHeight - marginBottom) / ratio) - ((i - this.mPanelPaddingBottom) / ratio));
            }
            if (this.mIsHandlePanel) {
                this.expandedOffset = this.fitToContentsOffset;
            }
        }
        return getExpandedOffset();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getYVelocity() {
        VelocityTracker velocityTracker = this.velocityTracker;
        if (velocityTracker == null) {
            return 0.0f;
        }
        velocityTracker.computeCurrentVelocity(1000, this.maximumVelocity);
        return this.velocityTracker.getYVelocity(this.activePointerId);
    }

    private boolean ifInTopOfMultiWindowMode() {
        Activity activityContextToActivity = UIUtil.contextToActivity(this.mContext);
        if (activityContextToActivity == null) {
            return false;
        }
        View decorView = activityContextToActivity.getWindow().getDecorView();
        int[] iArr = new int[2];
        decorView.getLocationInWindow(iArr);
        int i = iArr[1];
        decorView.getLocationOnScreen(iArr);
        return activityContextToActivity.isInMultiWindowMode() && iArr[1] == i;
    }

    private boolean isClickedOnBar(View view, int i, int i2) {
        View viewFindViewById;
        if (!(view instanceof COUIPanelPercentFrameLayout) || (viewFindViewById = view.findViewById(R.id.panel_drag_bar)) == null) {
            return false;
        }
        viewFindViewById.getHitRect(this.mBarRect);
        return this.mBarRect.contains(i, i2);
    }

    private boolean isImeVisible(View view) {
        try {
            WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
            WindowInsetsCompat rootWindowInsets = ViewCompat.Api23Impl.getRootWindowInsets(view);
            if (rootWindowInsets != null) {
                if (rootWindowInsets.mImpl.isVisible(8)) {
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            IconProvider$$ExternalSyntheticOutline0.m(e, new StringBuilder("isImeVisible exception: "), TAG);
            return false;
        }
    }

    private boolean isPanelCenterDisplay() {
        return (COUIPanelMultiWindowUtils.isSmallScreen(this.mContext, null) || this.mIsHandlePanel) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void panelHeightAdaptive(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
        WeakReference<V> weakReference = this.viewRef;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        float fAbs = Math.abs((f - this.mCurTop) / (this.mCurTop - this.mWantTop == 0 ? 1 : Math.abs(r0 - r1)));
        OnPanelHeightChangeAnimListener onPanelHeightChangeAnimListener = this.mPanelHeightChangeAnimListener;
        if (onPanelHeightChangeAnimListener != null) {
            onPanelHeightChangeAnimListener.onAnimationUpdate(cOUIDynamicAnimation, fAbs, f2);
        }
        int i = (int) f;
        int top = i - this.viewRef.get().getTop();
        if (top != 0) {
            V v = this.viewRef.get();
            WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
            v.offsetTopAndBottom(top);
            if (isPanelCenterDisplay()) {
                int i2 = this.mViewHeightType;
                if (i2 == 3) {
                    setOutlineBottomOffset(Math.abs(getExpandedOffset() - i) * (-2));
                    this.viewRef.get().invalidateOutline();
                } else if (i2 == 4) {
                    setOutlineBottomOffset(Math.abs(i - this.mWantTop) * (-2));
                    this.viewRef.get().invalidateOutline();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:27:0x003a A[PHI: r0
  0x003a: PHI (r0v14 int) = (r0v13 int), (r0v16 int) binds: [B:33:0x004b, B:26:0x0038] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void panelHeightVerticalMoving(float r7) {
        /*
            r6 = this;
            com.coui.appcompat.panel.COUIViewDragHelper r0 = r6.viewDragHelper
            if (r0 == 0) goto L99
            android.view.View r0 = r0.getCapturedView()
            if (r0 == 0) goto L99
            int r7 = (int) r7
            int r0 = r6.mSettleTargetState
            r1 = 3
            r2 = 1
            r3 = 1053609165(0x3ecccccd, float:0.4)
            if (r0 == r1) goto L4e
            r1 = 4
            r4 = 2
            if (r0 == r1) goto L41
            r1 = 6
            if (r0 == r1) goto L1c
            goto L2e
        L1c:
            int r0 = r6.mShakeHandMovingDirection
            if (r0 != r2) goto L30
            int r1 = r6.halfExpandedOffset
            if (r7 >= r1) goto L30
            int r2 = r6.mStartTopValue
            if (r2 <= r1) goto L30
            float r0 = (float) r1
        L29:
            int r1 = r1 - r7
            float r7 = (float) r1
            float r7 = r7 * r3
            float r0 = r0 - r7
            int r7 = (int) r0
        L2e:
            r3 = r7
            goto L6a
        L30:
            if (r0 != r4) goto L2e
            int r0 = r6.halfExpandedOffset
            if (r7 <= r0) goto L2e
            int r1 = r6.mStartTopValue
            if (r1 >= r0) goto L2e
        L3a:
            float r1 = (float) r0
            int r7 = r7 - r0
            float r7 = (float) r7
            float r7 = r7 * r3
            float r7 = r7 + r1
            int r7 = (int) r7
            goto L2e
        L41:
            int r0 = r6.mShakeHandMovingDirection
            if (r0 != r4) goto L2e
            int r0 = r6.collapsedOffset
            if (r7 <= r0) goto L2e
            int r1 = r6.mStartTopValue
            if (r1 >= r0) goto L2e
            goto L3a
        L4e:
            int r0 = r6.mShakeHandMovingDirection
            if (r0 != r2) goto L2e
            int r0 = r6.getExpandedOffset()
            if (r7 >= r0) goto L2e
            int r0 = r6.mStartTopValue
            int r1 = r6.getExpandedOffset()
            if (r0 <= r1) goto L2e
            int r0 = r6.getExpandedOffset()
            float r0 = (float) r0
            int r1 = r6.getExpandedOffset()
            goto L29
        L6a:
            com.coui.appcompat.panel.COUIViewDragHelper r7 = r6.viewDragHelper
            android.view.View r7 = r7.getCapturedView()
            r6.calculatePanelOutsideAlpha(r7)
            com.coui.appcompat.panel.COUIViewDragHelper r7 = r6.viewDragHelper
            android.view.View r7 = r7.getCapturedView()
            int r7 = r7.getTop()
            int r5 = r3 - r7
            if (r5 == 0) goto L99
            com.coui.appcompat.panel.COUIViewDragHelper r7 = r6.viewDragHelper
            android.view.View r7 = r7.getCapturedView()
            java.util.WeakHashMap r0 = androidx.core.view.ViewCompat.sViewPropertyAnimatorMap
            r7.offsetTopAndBottom(r5)
            com.coui.appcompat.panel.COUIViewDragHelper$Callback r0 = r6.dragCallback
            com.coui.appcompat.panel.COUIViewDragHelper r6 = r6.viewDragHelper
            android.view.View r1 = r6.getCapturedView()
            r2 = 0
            r4 = 0
            r0.onViewPositionChanged(r1, r2, r3, r4, r5)
        L99:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.panel.COUIBottomSheetBehavior.panelHeightVerticalMoving(float):void");
    }

    private void reset() {
        this.activePointerId = -1;
        VelocityTracker velocityTracker = this.velocityTracker;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.velocityTracker = null;
        }
    }

    private int resolveGravity(int i) {
        if ((i & 7) == 0) {
            i |= 8388611;
        }
        return (i & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) == 0 ? i | 48 : i;
    }

    private void restoreOptionalState(SavedState savedState) {
        int i = this.saveFlags;
        if (i == 0) {
            return;
        }
        if (i == -1 || (i & 1) == 1) {
            this.peekHeight = savedState.peekHeight;
        }
        if (i == -1 || (i & 2) == 2) {
            this.fitToContents = savedState.fitToContents;
        }
        if (i == -1 || (i & 4) == 4) {
            this.hideable = savedState.hideable;
        }
        if (i == -1 || (i & 8) == 8) {
            this.skipCollapsed = savedState.skipCollapsed;
        }
    }

    private void setFragmentPanelViewBottom(View view) {
        View viewFindViewById = view.findViewById(R.id.bottom_sheet_dialog);
        if (viewFindViewById == null) {
            return;
        }
        viewFindViewById.setBottom(view.getHeight() - view.getPaddingBottom());
        View viewFindViewById2 = viewFindViewById.findViewById(R.id.first_panel_container);
        if (viewFindViewById2 == null || !(viewFindViewById2 instanceof ViewGroup)) {
            return;
        }
        viewFindViewById2.setBottom(viewFindViewById.getHeight());
        View visiblePanelContentLayout = getVisiblePanelContentLayout((ViewGroup) viewFindViewById2);
        if (visiblePanelContentLayout != null) {
            visiblePanelContentLayout.setBottom(viewFindViewById2.getHeight());
        }
    }

    private void setNormalPanelViewBottom(View view, View view2) {
        view2.setBottom(view.getHeight() - view.getPaddingBottom());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setOutlineBottomOffset(int i) {
        WeakReference<V> weakReference = this.viewRef;
        if (weakReference == null || !(weakReference.get() instanceof COUIPanelPercentFrameLayout)) {
            return;
        }
        ((COUIPanelPercentFrameLayout) this.viewRef.get()).setOutlineBottomOffset(i);
    }

    private void setPanelPeekHeight(int i, boolean z) {
        V v;
        boolean z2 = this.peekHeightAuto;
        if (i == -1) {
            if (z2) {
                return;
            } else {
                this.peekHeightAuto = true;
            }
        } else {
            if (!z2 && this.peekHeight == i) {
                return;
            }
            this.peekHeightAuto = false;
            this.peekHeight = Math.max(0, i);
        }
        if (this.viewRef != null) {
            calculateCollapsedOffset();
            if (this.state != 4 || (v = this.viewRef.get()) == null) {
                return;
            }
            if (z) {
                settleToStatePendingLayout(this.state);
            } else {
                v.requestLayout();
            }
        }
    }

    private void setShakeHandMovingDirection(float f) {
        if (f > 100.0f) {
            this.mShakeHandMovingDirection = 2;
        } else if (f < -100.0f) {
            this.mShakeHandMovingDirection = 1;
        } else {
            this.mShakeHandMovingDirection = 0;
        }
    }

    private void setSystemGestureInsets(CoordinatorLayout coordinatorLayout) {
        WindowInsets rootWindowInsets;
        if (isGestureInsetBottomIgnored() || (rootWindowInsets = coordinatorLayout.getRootWindowInsets()) == null) {
            return;
        }
        this.peekHeight += rootWindowInsets.getSystemGestureInsets().bottom;
    }

    private void settleToStatePendingLayout(final int i) {
        final V v = this.viewRef.get();
        if (v == null) {
            return;
        }
        ViewParent parent = v.getParent();
        if (parent != null && parent.isLayoutRequested()) {
            WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
            if (v.isAttachedToWindow()) {
                v.post(new Runnable() { // from class: com.coui.appcompat.panel.COUIBottomSheetBehavior.3
                    @Override // java.lang.Runnable
                    public void run() {
                        COUIBottomSheetBehavior.this.settleToState(v, i);
                    }
                });
                return;
            }
        }
        settleToState(v, i);
    }

    private void startHeightChangeAnimation(int i, int i2) {
        OnPanelHeightChangeAnimListener onPanelHeightChangeAnimListener = this.mPanelHeightChangeAnimListener;
        if (onPanelHeightChangeAnimListener != null) {
            onPanelHeightChangeAnimListener.onAnimationStart();
        }
        this.mRunningHeightChangeAnimToken = this.mCurrentHeightChangeAnimToken;
        this.mPanelHeightChangeAnim.setStartValue(i);
        this.mPanelHeightChangeAnim.animateToFinalPosition(i2);
    }

    private void startPanelTranslateAnimation(final View view, int i, int i2, float f, PathInterpolator pathInterpolator) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(i, i2);
        valueAnimatorOfFloat.setDuration((long) f);
        valueAnimatorOfFloat.setInterpolator(pathInterpolator);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.coui.appcompat.panel.COUIBottomSheetBehavior.5
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                int iFloatValue = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                view.offsetTopAndBottom(iFloatValue - COUIBottomSheetBehavior.this.mLastOffsetInFling);
                COUIBottomSheetBehavior.this.dispatchOnSlide(view.getTop());
                COUIBottomSheetBehavior.this.mLastOffsetInFling = iFloatValue;
                if (COUIBottomSheetBehavior.this.mPullUpListener != null) {
                    COUIBottomSheetBehavior.this.calculatePanelOutsideAlpha(view);
                }
            }
        });
        valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.coui.appcompat.panel.COUIBottomSheetBehavior.6
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                COUIBottomSheetBehavior.this.setStateInternal(5);
            }
        });
        this.mLastOffsetInFling = view.getTop();
        view.offsetTopAndBottom(view.getTop());
        valueAnimatorOfFloat.start();
    }

    private void updateAccessibilityActions() {
        V v;
        WeakReference<V> weakReference = this.viewRef;
        if (weakReference == null || (v = weakReference.get()) == null) {
            return;
        }
        ViewCompat.removeActionWithId(OplusAnimationController.FLAG_ROOT_LEASH_PARENT_HAS_SCALE, v);
        ViewCompat.notifyViewAccessibilityStateChangedIfNeeded(0, v);
        ViewCompat.removeActionWithId(OplusAnimationController.FLAG_CANCEL_FIXED_ROTATION, v);
        ViewCompat.notifyViewAccessibilityStateChangedIfNeeded(0, v);
        ViewCompat.removeActionWithId(ShellContinuousTransitionController.TRANSIT_FLAG_VIEW_SEAMLESS_REMOTE, v);
        ViewCompat.notifyViewAccessibilityStateChangedIfNeeded(0, v);
        if (this.hideable && this.state != 5) {
            addAccessibilityActionForState((COUIBottomSheetBehavior<V>) v, AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_DISMISS, 5);
        }
        int i = this.state;
        if (i == 3) {
            addAccessibilityActionForState((COUIBottomSheetBehavior<V>) v, AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_COLLAPSE, this.fitToContents ? 4 : 6);
            return;
        }
        if (i == 4) {
            addAccessibilityActionForState((COUIBottomSheetBehavior<V>) v, AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_EXPAND, this.fitToContents ? 3 : 6);
        } else {
            if (i != 6) {
                return;
            }
            addAccessibilityActionForState((COUIBottomSheetBehavior<V>) v, AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_COLLAPSE, 4);
            addAccessibilityActionForState((COUIBottomSheetBehavior<V>) v, AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_EXPAND, 3);
        }
    }

    private void updateDrawableForTargetState(int i) {
        ValueAnimator valueAnimator;
        if (i == 2) {
            return;
        }
        boolean z = i == 3;
        if (this.isShapeExpanded != z) {
            this.isShapeExpanded = z;
            if (this.materialShapeDrawable == null || (valueAnimator = this.interpolatorAnimator) == null) {
                return;
            }
            if (valueAnimator.isRunning()) {
                this.interpolatorAnimator.reverse();
                return;
            }
            float f = z ? 0.0f : 1.0f;
            this.interpolatorAnimator.setFloatValues(1.0f - f, f);
            this.interpolatorAnimator.start();
        }
    }

    private void updateImportantForAccessibility(boolean z) {
        Map<View, Integer> map;
        WeakReference<V> weakReference = this.viewRef;
        if (weakReference == null) {
            return;
        }
        ViewParent parent = weakReference.get().getParent();
        if (parent instanceof CoordinatorLayout) {
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) parent;
            int childCount = coordinatorLayout.getChildCount();
            if (z) {
                if (this.importantForAccessibilityMap != null) {
                    return;
                } else {
                    this.importantForAccessibilityMap = new HashMap(childCount);
                }
            }
            for (int i = 0; i < childCount; i++) {
                View childAt = coordinatorLayout.getChildAt(i);
                if (childAt != this.viewRef.get()) {
                    if (z) {
                        this.importantForAccessibilityMap.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                        if (this.updateImportantForAccessibilityOnSiblings) {
                            WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
                            childAt.setImportantForAccessibility(4);
                        }
                    } else if (this.updateImportantForAccessibilityOnSiblings && (map = this.importantForAccessibilityMap) != null && map.containsKey(childAt)) {
                        int iIntValue = this.importantForAccessibilityMap.get(childAt).intValue();
                        WeakHashMap weakHashMap2 = ViewCompat.sViewPropertyAnimatorMap;
                        childAt.setImportantForAccessibility(iIntValue);
                    }
                }
            }
            if (z) {
                return;
            }
            this.importantForAccessibilityMap = null;
        }
    }

    public void addBottomSheetCallback(COUIBottomSheetCallback cOUIBottomSheetCallback) {
        if (this.callbacks.contains(cOUIBottomSheetCallback)) {
            return;
        }
        this.callbacks.add(cOUIBottomSheetCallback);
    }

    public void applyPhysics(float f, float f2) {
        if (f == PHYSICS_UNSET || f2 == PHYSICS_UNSET) {
            this.mPhysicsEnable = false;
            return;
        }
        this.mPhysicsEnable = true;
        this.mDragFrequency = f;
        this.mDragDampingRatio = f2;
        this.mPhysicalAnimator = PhysicalAnimator.create(this.mContext);
        this.mDragValueHolder = new FloatValueHolder();
        DragBehavior dragBehavior = new DragBehavior();
        dragBehavior.withProperty(this.mDragValueHolder);
        dragBehavior.setSpringProperty(this.mDragFrequency, this.mDragDampingRatio);
        dragBehavior.mTarget = null;
        dragBehavior.verifyBodyProperty();
        this.mDragBehavior = dragBehavior;
        this.mPhysicalAnimator.addBehavior(dragBehavior);
        this.mPhysicalAnimator.addAnimationListener(this.mDragBehavior, this);
        this.mPhysicalAnimator.addAnimationUpdateListener(this.mDragBehavior, this);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior
    public void disableShapeAnimations() {
        this.interpolatorAnimator = null;
    }

    public void dispatchOnSlide(int i) {
        float f;
        float expandedOffset;
        V v = this.viewRef.get();
        if (v == null || this.callbacks.isEmpty()) {
            return;
        }
        int i2 = this.collapsedOffset;
        if (i > i2 || i2 == getExpandedOffset()) {
            int i3 = this.collapsedOffset;
            f = i3 - i;
            expandedOffset = this.parentHeight - i3;
        } else {
            int i4 = this.collapsedOffset;
            f = i4 - i;
            expandedOffset = i4 - getExpandedOffset();
        }
        float f2 = f / expandedOffset;
        for (int i5 = 0; i5 < this.callbacks.size(); i5++) {
            this.callbacks.get(i5).onSlide(v, f2);
        }
    }

    public View findScrollingChild(View view) {
        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
        if (view.isNestedScrollingEnabled() && view.getVisibility() == 0) {
            return view;
        }
        if (!(view instanceof ViewGroup) || view.getVisibility() != 0) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View viewFindScrollingChild = findScrollingChild(viewGroup.getChildAt(i));
            if (viewFindScrollingChild != null) {
                return viewFindScrollingChild;
            }
        }
        return null;
    }

    public void forceSetPanelState(int i) {
        WeakReference<V> weakReference;
        int targetTopForState;
        if (isPanelHeightChangeAnimRunning() && this.mPanelHeightChangeAnim != null && (targetTopForState = getTargetTopForState(i)) != -1) {
            this.mSettleTargetState = i;
            this.mPanelHeightChangeAnim.animateToFinalPosition(targetTopForState);
            this.mTargetState = i;
            updateDrawableForTargetState(i);
            return;
        }
        if (this.state == 2 && (weakReference = this.viewRef) != null && weakReference.get() != null) {
            int top = this.viewRef.get().getTop();
            if (top <= getExpandedOffset()) {
                this.state = 3;
            } else if (top >= this.collapsedOffset) {
                this.state = 4;
            } else if (Math.abs(top - this.halfExpandedOffset) < Math.abs(top - getExpandedOffset())) {
                this.state = 6;
            } else {
                this.state = 3;
            }
        }
        setPanelState(i);
    }

    public COUIPanelDragListener getCOUIPanelDragListener() {
        return this.mCOUIPanelDragListener;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior
    public int getExpandedOffset() {
        return this.fitToContents ? this.fitToContentsOffset : this.expandedOffset;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior
    public float getHalfExpandedRatio() {
        return this.halfExpandedRatio;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior
    public int getPeekHeight() {
        if (this.peekHeightAuto) {
            return -1;
        }
        return this.peekHeight;
    }

    public int getPeekHeightMin() {
        return this.peekHeightMin;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior
    public int getSaveFlags() {
        return this.saveFlags;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior
    public boolean getSkipCollapsed() {
        return this.skipCollapsed;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior
    @SuppressLint({"WrongConstant"})
    public int getState() {
        return this.state;
    }

    public int getTargetState() {
        return (this.state == 2 || isPanelHeightChangeAnimRunning()) ? this.mSettleTargetState : this.state;
    }

    public boolean isCanHideKeyboard() {
        return this.mCanHideKeyboard;
    }

    public boolean isDraggable() {
        return this.draggable;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior
    public boolean isFitToContents() {
        return this.fitToContents;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior
    public boolean isGestureInsetBottomIgnored() {
        return this.gestureInsetBottomIgnored;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior
    public boolean isHideable() {
        return this.hideable;
    }

    public boolean isPanelHeightChangeAnimRunning() {
        COUISpringAnimation cOUISpringAnimation = this.mPanelHeightChangeAnim;
        if (cOUISpringAnimation != null) {
            return cOUISpringAnimation.mRunning;
        }
        return false;
    }

    @Override // com.oplus.physicsengine.engine.AnimationListener
    public void onAnimationCancel(BaseBehavior baseBehavior) {
    }

    @Override // com.oplus.physicsengine.engine.AnimationListener
    public void onAnimationEnd(BaseBehavior baseBehavior) {
    }

    @Override // com.oplus.physicsengine.engine.AnimationListener
    public void onAnimationStart(BaseBehavior baseBehavior) {
    }

    @Override // com.oplus.physicsengine.engine.AnimationUpdateListener
    public void onAnimationUpdate(BaseBehavior baseBehavior) {
        if (baseBehavior.getAnimatedValue() != null) {
            this.mDragCurrentValue = ((Float) baseBehavior.getAnimatedValue()).floatValue();
        }
        if (this.mDragChild != null) {
            int top = (int) (r3.getTop() - this.mDragCurrentValue);
            WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
            this.mDragChild.offsetTopAndBottom(-top);
            dispatchOnSlide(this.mDragChild.getTop());
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public void onAttachedToLayoutParams(CoordinatorLayout.LayoutParams layoutParams) {
        super.onAttachedToLayoutParams(layoutParams);
        this.viewRef = null;
        this.viewDragHelper = null;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public void onDetachedFromLayoutParams() {
        super.onDetachedFromLayoutParams();
        this.viewRef = null;
        this.viewDragHelper = null;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onInterceptTouchEvent(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        COUIViewDragHelper cOUIViewDragHelper;
        if (!v.isShown() || !this.draggable) {
            this.ignoreEvents = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            COUISpringAnimation cOUISpringAnimation = this.mPanelHeightChangeAnim;
            this.mPressDownState = (cOUISpringAnimation == null || !cOUISpringAnimation.mRunning) ? getState() : this.mSettleTargetState;
            reset();
        }
        if (this.velocityTracker == null) {
            this.velocityTracker = VelocityTracker.obtain();
        }
        this.velocityTracker.addMovement(motionEvent);
        if (actionMasked == 0) {
            this.initialX = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            this.initialY = y;
            if (!this.mGlobalDrag && !isClickedOnBar(v, this.initialX, y)) {
                this.ignoreEvents = true;
                return false;
            }
            this.ignoreEvents = false;
            if (this.state != 2) {
                OnNestedScrollingChild onNestedScrollingChild = this.mOnNestedScrollingChild;
                if (onNestedScrollingChild != null && (this.nestedScrollingChildRef == null || onNestedScrollingChild.getNestedScrollingChild() != this.nestedScrollingChildRef.get())) {
                    this.nestedScrollingChildRef = new WeakReference<>(this.mOnNestedScrollingChild.getNestedScrollingChild());
                }
                WeakReference<View> weakReference = this.nestedScrollingChildRef;
                View view = weakReference != null ? weakReference.get() : null;
                if (view != null && coordinatorLayout.isPointInChildBounds(view, this.initialX, this.initialY)) {
                    this.activePointerId = motionEvent.getPointerId(UIUtil.getAdjustmentPointerIndex(motionEvent, motionEvent.getActionIndex()));
                    this.touchingScrollingChild = true;
                }
            }
            this.ignoreEvents = this.activePointerId == -1 && !coordinatorLayout.isPointInChildBounds(v, this.initialX, this.initialY);
        } else if (actionMasked == 1) {
            COUIPanelPullUpListener cOUIPanelPullUpListener = this.mPullUpListener;
            if (cOUIPanelPullUpListener != null) {
                cOUIPanelPullUpListener.onCancel();
            }
        } else if (actionMasked == 3) {
            this.touchingScrollingChild = false;
            this.activePointerId = -1;
            if (this.ignoreEvents) {
                this.ignoreEvents = false;
                return false;
            }
        }
        if (this.ignoreEvents || (cOUIViewDragHelper = this.viewDragHelper) == null || !cOUIViewDragHelper.shouldInterceptTouchEvent(motionEvent)) {
            WeakReference<View> weakReference2 = this.nestedScrollingChildRef;
            View view2 = weakReference2 != null ? weakReference2.get() : null;
            if (view2 == null ? actionMasked != 2 || this.ignoreEvents || this.state == 1 || this.viewDragHelper == null || Math.abs(this.initialY - motionEvent.getY()) <= this.viewDragHelper.getTouchSlop() : actionMasked != 2 || this.ignoreEvents || this.state == 1 || coordinatorLayout.isPointInChildBounds(view2, this.initialX, this.initialY) || this.viewDragHelper == null || Math.abs(this.initialY - motionEvent.getY()) <= this.viewDragHelper.getTouchSlop()) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onLayoutChild(CoordinatorLayout coordinatorLayout, V v, int i) {
        boolean hasAnchor;
        MaterialShapeDrawable materialShapeDrawable;
        COUISpringAnimation cOUISpringAnimation;
        if (this.mTargetState == 5 && (cOUISpringAnimation = this.mPanelHeightChangeAnim) != null && cOUISpringAnimation.mRunning) {
            Log.w(TAG, "onLayoutChild，mTargetState == STATE_HIDDEN return!");
            return true;
        }
        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
        if (coordinatorLayout.getFitsSystemWindows() && !v.getFitsSystemWindows()) {
            v.setFitsSystemWindows(true);
        }
        float ratio = 1.0f;
        if (this.viewRef == null) {
            this.peekHeightMin = coordinatorLayout.getResources().getDimensionPixelSize(R.dimen.design_bottom_sheet_peek_height_min);
            this.mDialogMaxHeight = this.mContext.getResources().getDimensionPixelOffset(R.dimen.coui_panel_max_height);
            setSystemGestureInsets(coordinatorLayout);
            this.viewRef = new WeakReference<>(v);
            if (this.shapeThemingEnabled && (materialShapeDrawable = this.materialShapeDrawable) != null) {
                v.setBackground(materialShapeDrawable);
            }
            MaterialShapeDrawable materialShapeDrawable2 = this.materialShapeDrawable;
            if (materialShapeDrawable2 != null) {
                float elevation = this.elevation;
                if (elevation == -1.0f) {
                    elevation = v.getElevation();
                }
                materialShapeDrawable2.setElevation(elevation);
                boolean z = this.state == 3;
                this.isShapeExpanded = z;
                this.materialShapeDrawable.setInterpolation(z ? 0.0f : 1.0f);
            }
            updateAccessibilityActions();
            if (v.getImportantForAccessibility() == 0) {
                v.setImportantForAccessibility(1);
            }
        }
        if (this.viewDragHelper == null) {
            this.viewDragHelper = COUIViewDragHelper.create(coordinatorLayout, this.dragCallback);
        }
        int top = v.getTop();
        int i2 = this.mViewHeightType;
        if (i2 == 1 || i2 == 3) {
            getLayoutRect(coordinatorLayout, v, i);
            Rect rect = this.mLayoutRect;
            v.layout(rect.left, rect.top, rect.right, this.mLayoutBottom);
            View viewFindViewById = v.findViewById(R.id.coui_panel_content_layout);
            if (viewFindViewById != null) {
                if (viewFindViewById.getParent() == v) {
                    setNormalPanelViewBottom(v, viewFindViewById);
                } else {
                    setFragmentPanelViewBottom(v);
                }
            }
        } else {
            coordinatorLayout.onLayoutChild(i, v);
        }
        this.parentWidth = coordinatorLayout.getWidth();
        this.parentHeight = coordinatorLayout.getHeight();
        if (ifInTopOfMultiWindowMode() && isImeVisible(v)) {
            this.parentRootViewHeight = Math.max(this.parentRootViewHeight, UIUtil.getScreenHeightMetrics(this.mContext));
        } else {
            this.parentRootViewHeight = coordinatorLayout.getRootView().getHeight();
        }
        this.parentMarginTop = COUIViewMarginUtil.getMargin(coordinatorLayout, 1);
        if (DEBUG) {
            StringBuilder sb = new StringBuilder("onLayoutChild: parentHeight=");
            sb.append(this.parentHeight);
            sb.append(" parentRootViewHeight=");
            sb.append(this.parentRootViewHeight);
            sb.append(" marginTop=");
            Fragment$5$$ExternalSyntheticOutline0.m(this.parentMarginTop, TAG, sb);
        }
        if (v instanceof COUIPanelPercentFrameLayout) {
            COUIPanelPercentFrameLayout cOUIPanelPercentFrameLayout = (COUIPanelPercentFrameLayout) v;
            ratio = cOUIPanelPercentFrameLayout.getRatio();
            hasAnchor = cOUIPanelPercentFrameLayout.getHasAnchor();
        } else {
            hasAnchor = false;
        }
        if (!this.mIsIgnoreExpandedOffsetChange) {
            int marginBottom = getMarginBottom(v);
            if (hasAnchor) {
                this.fitToContentsOffset = 0;
            } else {
                this.fitToContentsOffset = (int) Math.max(0.0f, ((this.parentHeight - marginBottom) / ratio) - ((v.getHeight() - this.mPanelPaddingBottom) / ratio));
            }
            if (this.mIsHandlePanel) {
                this.expandedOffset = this.fitToContentsOffset;
            }
        }
        if (DEBUG) {
            StringBuilder sb2 = new StringBuilder("updateFollowHandPanelLocation fitToContentsOffset:");
            sb2.append(this.fitToContentsOffset);
            sb2.append(" expandOffset=");
            sb2.append(this.expandedOffset);
            sb2.append(" mIsHandlePanel=");
            ChildHelper$$ExternalSyntheticOutline0.m(TAG, sb2, this.mIsHandlePanel);
        }
        this.mIsIgnoreExpandedOffsetChange = false;
        calculateHalfExpandedOffset();
        calculateCollapsedOffset();
        int i3 = this.state;
        if (i3 == 3) {
            int i4 = this.mViewHeightType;
            if (i4 == 1) {
                v.offsetTopAndBottom(isPanelHeightChangeAnimRunning() ? this.mCurTop : getExpandedOffset());
            } else if (i4 == 2) {
                v.offsetTopAndBottom(this.mCurTop);
            } else if (i4 == 3) {
                v.offsetTopAndBottom(isPanelHeightChangeAnimRunning() ? this.mCurTop : getExpandedOffset());
                if (isPanelHeightChangeAnimRunning()) {
                    setOutlineBottomOffset(Math.abs(getExpandedOffset() - this.mCurTop) * (-2));
                    v.invalidateOutline();
                }
            } else if (i4 != 4) {
                v.offsetTopAndBottom(getExpandedOffset());
            } else {
                v.offsetTopAndBottom(this.mCurTop);
                setOutlineBottomOffset(Math.abs(this.mWantTop - this.mCurTop) * (-2));
                v.invalidateOutline();
            }
        } else if (i3 == 6) {
            v.offsetTopAndBottom(this.halfExpandedOffset);
        } else if (this.hideable && i3 == 5) {
            v.offsetTopAndBottom(this.parentHeight);
        } else if (i3 == 4) {
            v.offsetTopAndBottom(this.collapsedOffset);
        } else if (i3 == 1 || i3 == 2) {
            v.offsetTopAndBottom(top - v.getTop());
        }
        if (DEBUG) {
            StringBuilder sb3 = new StringBuilder("behavior parentHeight: ");
            sb3.append(this.parentHeight);
            sb3.append(" marginBottom: ");
            IconProvider$$ExternalSyntheticOutline0.m(ratio, getMarginBottom(v), "\n mDesignBottomSheetFrameLayout.getRatio()", " fitToContentsOffset: ", sb3);
            sb3.append(this.fitToContentsOffset);
            sb3.append(" H: ");
            sb3.append(v.getMeasuredHeight());
            sb3.append("\n Y: ");
            sb3.append(v.getY());
            sb3.append(" getExpandedOffset");
            sb3.append(getExpandedOffset());
            Log.e(TAG, sb3.toString());
        }
        this.nestedScrollingChildRef = new WeakReference<>(findScrollingChild(v));
        return true;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onMeasureChild(CoordinatorLayout coordinatorLayout, V v, int i, int i2, int i3, int i4) {
        checkOrientationChange();
        boolean zOnMeasureChild = super.onMeasureChild(coordinatorLayout, v, i, i2, View.MeasureSpec.makeMeasureSpec(v.getPaddingBottom() + View.MeasureSpec.getSize(i3), View.MeasureSpec.getMode(i3)), i4);
        int measuredHeight = v.getMeasuredHeight();
        this.mCurTop = v.getTop();
        if (this.mStartHeightChangeAnim && getState() == 3 && !this.mLayoutAtMaxHeight && measuredHeight != this.mLastMeasureHeight) {
            if (this.mPanelHeightChangeAnim == null) {
                createPanelHeightChangeAnim();
            }
            this.mPanelHeightSpringForce.setResponse(0.4f);
            if (!isPanelHeightChangeAnimRunning()) {
                setOutlineBottomOffset(0);
            }
            this.mWantTop = getWantTop(v, measuredHeight);
            int i5 = this.mLastMeasureHeight;
            if (measuredHeight < i5) {
                this.mLayoutBottom = i5;
                if (isPanelCenterDisplay()) {
                    this.mViewHeightType = 3;
                } else {
                    this.mViewHeightType = 1;
                }
                startHeightChangeAnimation(this.mCurTop, this.mWantTop);
            } else if (measuredHeight > i5) {
                if (isPanelCenterDisplay()) {
                    this.mViewHeightType = 4;
                } else {
                    this.mViewHeightType = 2;
                }
                startHeightChangeAnimation(this.mCurTop, this.mWantTop);
            }
        }
        this.mLastMeasureHeight = measuredHeight;
        return zOnMeasureChild;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onNestedPreFling(CoordinatorLayout coordinatorLayout, V v, View view, float f, float f2) {
        WeakReference<View> weakReference;
        this.mYVelocity = -f2;
        return !this.mIsNestedScrollingCheckEnabled && (weakReference = this.nestedScrollingChildRef) != null && view == weakReference.get() && (this.state != 3 || super.onNestedPreFling(coordinatorLayout, v, view, f, f2));
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public void onNestedPreScroll(CoordinatorLayout coordinatorLayout, V v, View view, int i, int i2, int[] iArr, int i3) {
        if (i3 == 1 || isPanelHeightChangeAnimRunning() || this.mIsNestedScrollingCheckEnabled) {
            return;
        }
        WeakReference<View> weakReference = this.nestedScrollingChildRef;
        if (view != (weakReference != null ? weakReference.get() : null)) {
            return;
        }
        int top = v.getTop();
        int i4 = top - i2;
        if (i2 > 0) {
            if (i4 < getExpandedOffset()) {
                iArr[1] = top - getExpandedOffset();
                calculatePanelOutsideAlpha(v);
                if (this.mPhysicsEnable) {
                    dragToNewTop(v, getExpandedOffset());
                } else {
                    int i5 = -iArr[1];
                    WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
                    v.offsetTopAndBottom(i5);
                }
                setStateInternal(3);
            } else {
                if (!this.draggable) {
                    return;
                }
                calculatePanelOutsideAlpha(v);
                iArr[1] = i2;
                if (this.mPhysicsEnable) {
                    dragToNewTop(v, i4);
                } else {
                    WeakHashMap weakHashMap2 = ViewCompat.sViewPropertyAnimatorMap;
                    v.offsetTopAndBottom(-i2);
                }
                setStateInternal(1);
            }
        } else if (i2 < 0 && !view.canScrollVertically(-1)) {
            if (i4 > this.collapsedOffset && !this.hideable) {
                calculatePanelOutsideAlpha(v);
                int i6 = this.collapsedOffset;
                int i7 = top - i6;
                iArr[1] = i7;
                if (this.mPhysicsEnable) {
                    dragToNewTop(v, i6);
                } else {
                    int i8 = -i7;
                    WeakHashMap weakHashMap3 = ViewCompat.sViewPropertyAnimatorMap;
                    v.offsetTopAndBottom(i8);
                }
                setStateInternal(4);
            } else {
                if (!this.draggable) {
                    return;
                }
                iArr[1] = i2;
                if (i2 < -100) {
                    i2 = (int) (i2 * 0.5f);
                }
                calculatePanelOutsideAlpha(v);
                if (this.mPhysicsEnable) {
                    dragToNewTop(v, i4);
                } else {
                    WeakHashMap weakHashMap4 = ViewCompat.sViewPropertyAnimatorMap;
                    v.offsetTopAndBottom(-i2);
                }
                setStateInternal(1);
            }
        }
        if (!this.mPhysicsEnable) {
            dispatchOnSlide(v.getTop());
        }
        this.lastNestedScrollDy = i2;
        this.nestedScrolled = true;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public void onNestedScroll(CoordinatorLayout coordinatorLayout, V v, View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public void onRestoreInstanceState(CoordinatorLayout coordinatorLayout, V v, Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(coordinatorLayout, v, savedState.getSuperState());
        restoreOptionalState(savedState);
        int i = savedState.state;
        if (i == 1 || i == 2) {
            this.state = 4;
        } else {
            this.state = i;
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public Parcelable onSaveInstanceState(CoordinatorLayout coordinatorLayout, V v) {
        return new SavedState(super.onSaveInstanceState(coordinatorLayout, v), (COUIBottomSheetBehavior<?>) this);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout, V v, View view, View view2, int i, int i2) {
        this.lastNestedScrollDy = 0;
        this.nestedScrolled = false;
        return (i & 2) != 0;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public void onStopNestedScroll(CoordinatorLayout coordinatorLayout, V v, View view, int i) {
        int i2;
        if (this.mPhysicsEnable) {
            DragBehavior dragBehavior = this.mDragBehavior;
            if (dragBehavior.mIsDragging) {
                dragBehavior.endDrag(0.0f, 0.0f);
                this.mDragChild = null;
            }
        }
        int i3 = 3;
        if (v.getTop() == getExpandedOffset()) {
            setStateInternal(3);
            return;
        }
        WeakReference<View> weakReference = this.nestedScrollingChildRef;
        if (weakReference != null && view == weakReference.get() && this.nestedScrolled) {
            if (this.lastNestedScrollDy <= 0) {
                if (this.hideable && shouldHide(v, getYVelocity())) {
                    COUIPanelDragListener cOUIPanelDragListener = this.mCOUIPanelDragListener;
                    if (cOUIPanelDragListener == null || !cOUIPanelDragListener.onDragWhileEditing()) {
                        i2 = this.parentRootViewHeight;
                        this.mCanHideKeyboard = true;
                        i3 = 5;
                    } else {
                        i2 = this.fitToContentsOffset;
                        this.mCanHideKeyboard = false;
                    }
                } else if (this.lastNestedScrollDy == 0) {
                    int top = v.getTop();
                    if (!this.fitToContents) {
                        int i4 = this.halfExpandedOffset;
                        if (top < i4) {
                            if (top < Math.abs(top - this.collapsedOffset)) {
                                i2 = this.expandedOffset;
                            } else {
                                i2 = this.halfExpandedOffset;
                            }
                        } else if (Math.abs(top - i4) < Math.abs(top - this.collapsedOffset)) {
                            i2 = this.halfExpandedOffset;
                        } else {
                            i2 = this.collapsedOffset;
                            i3 = 4;
                        }
                        i3 = 6;
                    } else if (Math.abs(top - this.fitToContentsOffset) < Math.abs(top - this.collapsedOffset)) {
                        i2 = this.fitToContentsOffset;
                    } else {
                        i2 = this.collapsedOffset;
                        i3 = 4;
                    }
                } else {
                    if (this.fitToContents) {
                        COUIPanelDragListener cOUIPanelDragListener2 = this.mCOUIPanelDragListener;
                        if (cOUIPanelDragListener2 == null) {
                            i2 = this.collapsedOffset;
                        } else if (cOUIPanelDragListener2.onDragWhileEditing()) {
                            i2 = this.fitToContentsOffset;
                        } else {
                            i2 = this.parentRootViewHeight;
                            i3 = 5;
                        }
                    } else {
                        int top2 = v.getTop();
                        int i5 = this.halfExpandedOffset;
                        boolean z = top2 > i5 && top2 < this.collapsedOffset;
                        if (!(this.mPressDownState == 6 && z) && Math.abs(top2 - i5) < Math.abs(top2 - this.collapsedOffset)) {
                            i2 = this.halfExpandedOffset;
                            i3 = 6;
                        } else {
                            i2 = this.collapsedOffset;
                        }
                    }
                    i3 = 4;
                }
            } else if (this.fitToContents) {
                i2 = this.fitToContentsOffset;
            } else {
                int top3 = v.getTop();
                int i6 = this.halfExpandedOffset;
                if (top3 > i6) {
                    i3 = 6;
                    i2 = i6;
                } else {
                    i2 = this.expandedOffset;
                }
            }
            startSettlingAnimation(v, i3, i2, false);
            this.nestedScrolled = false;
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onTouchEvent(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        if (!v.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.state == 1 && actionMasked == 0) {
            return true;
        }
        COUIViewDragHelper cOUIViewDragHelper = this.viewDragHelper;
        if (cOUIViewDragHelper != null) {
            try {
                cOUIViewDragHelper.processTouchEvent(motionEvent);
            } catch (Exception e) {
                e.printStackTrace();
                return true;
            }
        }
        if (actionMasked == 0) {
            reset();
        }
        if (this.velocityTracker == null) {
            this.velocityTracker = VelocityTracker.obtain();
        }
        this.velocityTracker.addMovement(motionEvent);
        this.mYVelocity = getYVelocity();
        if (actionMasked == 2 && !this.ignoreEvents && this.viewDragHelper != null && Math.abs(this.initialY - motionEvent.getY()) > this.viewDragHelper.getTouchSlop()) {
            this.viewDragHelper.captureChildView(v, motionEvent.getPointerId(UIUtil.getAdjustmentPointerIndex(motionEvent, motionEvent.getActionIndex())));
        }
        return !this.ignoreEvents;
    }

    public void removeBottomSheetCallback(COUIBottomSheetCallback cOUIBottomSheetCallback) {
        this.callbacks.remove(cOUIBottomSheetCallback);
    }

    @Deprecated
    public void setBottomSheetCallback(COUIBottomSheetCallback cOUIBottomSheetCallback) {
        if (DEBUG) {
            Log.w(TAG, "BottomSheetBehavior now supports multiple callbacks. `setBottomSheetCallback()` removes all existing callbacks, including ones set internally by library authors, which may result in unintended behavior. This may change in the future. Please use `addBottomSheetCallback()` and `removeBottomSheetCallback()` instead to set your own callbacks.");
        }
        this.callbacks.clear();
        if (cOUIBottomSheetCallback != null) {
            this.callbacks.add(cOUIBottomSheetCallback);
        }
    }

    public void setCanHideKeyboard(boolean z) {
        this.mCanHideKeyboard = z;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior
    public void setDraggable(boolean z) {
        this.draggable = z;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior
    public void setExpandedOffset(int i) {
        if (i >= 0) {
            this.expandedOffset = i;
        } else {
            Path$$ExternalSyntheticBUOutline0.m("offset must be greater than or equal to 0");
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior
    public void setFitToContents(boolean z) {
        if (this.fitToContents == z) {
            return;
        }
        this.fitToContents = z;
        if (this.viewRef != null) {
            calculateCollapsedOffset();
        }
        setStateInternal((this.fitToContents && this.state == 6) ? 3 : this.state);
        updateAccessibilityActions();
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior
    public void setGestureInsetBottomIgnored(boolean z) {
        this.gestureInsetBottomIgnored = z;
    }

    public void setGlobalDrag(boolean z) {
        this.mGlobalDrag = z;
    }

    public void setHalfExpandOffsetUseParentRootViewHeight(boolean z) {
        this.mHalfExpandOffsetUseParentRootViewHeight = z;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior
    public void setHalfExpandedRatio(float f) {
        if (f <= 0.0f || f >= 1.0f) {
            Path$$ExternalSyntheticBUOutline0.m("ratio must be a float value between 0 and 1");
            return;
        }
        this.halfExpandedRatio = f;
        if (this.viewRef != null) {
            calculateHalfExpandedOffset();
        }
    }

    public void setHeightChangeAnim(boolean z) {
        WeakReference<V> weakReference;
        this.mStartHeightChangeAnim = z;
        if (z) {
            if (this.mCurrentHeightChangeAnimToken == Integer.MAX_VALUE) {
                this.mCurrentHeightChangeAnimToken = 0;
                this.mRunningHeightChangeAnimToken = -1;
            }
            this.mCurrentHeightChangeAnimToken++;
        }
        if (z && isPanelCenterDisplay() && (weakReference = this.viewRef) != null && (weakReference.get() instanceof COUIPanelPercentFrameLayout)) {
            ((COUIPanelPercentFrameLayout) this.viewRef.get()).updateClipToOutline(true);
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior
    @SuppressLint({"WrongConstant"})
    public void setHideable(boolean z) {
        if (this.hideable != z) {
            this.hideable = z;
            if (!z && this.state == 5) {
                setPanelState(4);
            }
            updateAccessibilityActions();
        }
    }

    public void setIsHandlePanel(boolean z) {
        this.mIsHandlePanel = z;
    }

    public void setIsInTinyScreen(boolean z) {
        this.mIsInTinyScreen = z;
    }

    public void setIsNestedScrollingCheckEnabled(boolean z) {
        this.mIsNestedScrollingCheckEnabled = z;
    }

    public void setLayoutAtMaxHeight(boolean z) {
        this.mLayoutAtMaxHeight = z;
    }

    public void setOnNestedScrollingChild(OnNestedScrollingChild onNestedScrollingChild) {
        this.mOnNestedScrollingChild = onNestedScrollingChild;
    }

    public void setOnPanelHeightChangeAnimListener(OnPanelHeightChangeAnimListener onPanelHeightChangeAnimListener) {
        this.mPanelHeightChangeAnimListener = onPanelHeightChangeAnimListener;
    }

    public void setPanelDragListener(COUIPanelDragListener cOUIPanelDragListener) {
        this.mCOUIPanelDragListener = cOUIPanelDragListener;
    }

    public void setPanelPaddingBottom(int i) {
        this.mPanelPaddingBottom = i;
    }

    public void setPanelSkipCollapsed(boolean z) {
        this.skipCollapsed = z;
    }

    public void setPanelState(int i) {
        if (i == this.state) {
            return;
        }
        if (this.viewRef != null) {
            settleToStatePendingLayout(i);
            return;
        }
        if (i == 4 || i == 3 || i == 6 || (this.hideable && i == 5)) {
            this.state = i;
        }
    }

    public void setPullUpListener(COUIPanelPullUpListener cOUIPanelPullUpListener) {
        this.mPullUpListener = cOUIPanelPullUpListener;
    }

    public void setPullUpToDismissPanelListener(PullUpToDismissPanelListener pullUpToDismissPanelListener) {
        this.mPullUpToDismissPanelListener = pullUpToDismissPanelListener;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior
    public void setSaveFlags(int i) {
        this.saveFlags = i;
    }

    public void setStateInternal(int i) {
        V v;
        if (this.state == i) {
            return;
        }
        this.state = i;
        WeakReference<V> weakReference = this.viewRef;
        if (weakReference == null || (v = weakReference.get()) == null) {
            return;
        }
        if (i == 3) {
            updateImportantForAccessibility(true);
        } else if (i == 6 || i == 5 || i == 4) {
            updateImportantForAccessibility(false);
        }
        updateDrawableForTargetState(i);
        for (int i2 = 0; i2 < this.callbacks.size(); i2++) {
            this.callbacks.get(i2).onStateChanged(v, i);
        }
        updateAccessibilityActions();
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior
    public void setUpdateImportantForAccessibilityOnSiblings(boolean z) {
        this.updateImportantForAccessibilityOnSiblings = z;
    }

    public void settleToState(View view, int i) {
        int expandedOffset;
        int i2;
        if (i == 4) {
            expandedOffset = this.collapsedOffset;
        } else if (i == 6) {
            expandedOffset = this.halfExpandedOffset;
            if (this.fitToContents && expandedOffset <= (i2 = this.fitToContentsOffset)) {
                i = 3;
                expandedOffset = i2;
            }
        } else if (i == 3) {
            expandedOffset = getExpandedOffset();
        } else {
            if (!this.hideable || i != 5) {
                Path$$ExternalSyntheticBUOutline0.m(ListPopupWindow$$ExternalSyntheticOutline0.m(i, "Illegal state argument: "));
                return;
            }
            expandedOffset = this.parentRootViewHeight;
        }
        startSettlingAnimation(view, i, expandedOffset, false);
    }

    public boolean shouldHide(View view, float f) {
        if (this.skipCollapsed) {
            return true;
        }
        if (view.getTop() < this.collapsedOffset) {
            return false;
        }
        return Math.abs(((f * 0.1f) + ((float) view.getTop())) - ((float) this.collapsedOffset)) / ((float) calculatePeekHeight()) > 0.5f;
    }

    public void startSettleRunnable(View view, int i, int i2) {
        if (this.mPanelHeightChangeAnim == null) {
            createPanelHeightChangeAnim();
        }
        if (i == 5) {
            float top = this.parentHeight - view.getTop();
            float f = this.parentHeight;
            float f2 = 0.0f;
            if (top > 0.0f && f != 0.0f) {
                f2 = top / f;
            }
            this.mPanelHeightSpringForce.setResponse((0.19f * f2) + 0.18f);
        } else {
            this.mPanelHeightSpringForce.setResponse(0.4f);
        }
        if (this.mPanelHeightChangeAnim.mRunning) {
            this.mSettleTargetState = i;
            return;
        }
        this.mSettleTargetState = i;
        COUIViewDragHelper cOUIViewDragHelper = this.viewDragHelper;
        if (cOUIViewDragHelper == null || cOUIViewDragHelper.getCapturedView() == null || this.viewDragHelper.getViewDragState() != 2) {
            setStateInternal(this.mSettleTargetState);
            return;
        }
        setShakeHandMovingDirection(this.mYVelocity);
        int top2 = this.viewDragHelper.getCapturedView().getTop();
        this.mStartTopValue = top2;
        this.mPanelHeightChangeAnim.setStartValue(top2);
        this.mPanelHeightChangeAnim.setStartVelocity(this.mYVelocity);
        this.mPanelHeightChangeAnim.animateToFinalPosition(i2);
    }

    public void startSettlingAnimation(View view, int i, int i2, boolean z) {
        COUIBottomSheetBehavior<V> cOUIBottomSheetBehavior;
        if ((z && getState() == 1) ? this.viewDragHelper.settleCapturedViewAt(view.getLeft(), i2) : this.viewDragHelper.smoothSlideViewTo(view, view.getLeft(), i2)) {
            setStateInternal(2);
            updateDrawableForTargetState(i);
            getYVelocity();
            if (!this.mIsInTinyScreen) {
                cOUIBottomSheetBehavior = this;
                if (i == 5 && cOUIBottomSheetBehavior.isImeVisible(view) && UIUtil.isInFreeFormModeWindowMode(cOUIBottomSheetBehavior.mContext)) {
                    i2 += UIUtil.getScreenHeightMetrics(cOUIBottomSheetBehavior.mContext);
                }
                cOUIBottomSheetBehavior.startSettleRunnable(view, i, i2);
            } else if (i == 5) {
                cOUIBottomSheetBehavior = this;
                cOUIBottomSheetBehavior.startPanelTranslateAnimation(view, 0, this.mContext.getResources().getDimensionPixelOffset(R.dimen.coui_panel_max_height_tiny_screen), DEFAULT_TRANSLATE_HIDING_ANIMATOR_DURATION, new COUIOutEaseInterpolator());
            } else {
                cOUIBottomSheetBehavior = this;
                cOUIBottomSheetBehavior.startSettleRunnable(view, i, i2);
            }
            cOUIBottomSheetBehavior.mTargetState = i;
        } else {
            cOUIBottomSheetBehavior = this;
            cOUIBottomSheetBehavior.setStateInternal(i);
        }
        PullUpToDismissPanelListener pullUpToDismissPanelListener = cOUIBottomSheetBehavior.mPullUpToDismissPanelListener;
        if (pullUpToDismissPanelListener == null || i != 5) {
            return;
        }
        pullUpToDismissPanelListener.onPullUpDismiss();
    }

    public void stopSettlingAnimationIfRunning() {
        COUISpringAnimation cOUISpringAnimation = this.mPanelHeightChangeAnim;
        if (cOUISpringAnimation == null || !cOUISpringAnimation.mRunning) {
            return;
        }
        cOUISpringAnimation.cancel();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() { // from class: com.coui.appcompat.panel.COUIBottomSheetBehavior.SavedState.1
            @Override // android.os.Parcelable.Creator
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, (ClassLoader) null);
            }

            @Override // android.os.Parcelable.Creator
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.ClassLoaderCreator
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }
        };
        boolean fitToContents;
        boolean hideable;
        int peekHeight;
        boolean skipCollapsed;
        final int state;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.state = parcel.readInt();
            this.peekHeight = parcel.readInt();
            this.fitToContents = parcel.readInt() == 1;
            this.hideable = parcel.readInt() == 1;
            this.skipCollapsed = parcel.readInt() == 1;
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.state);
            parcel.writeInt(this.peekHeight);
            parcel.writeInt(this.fitToContents ? 1 : 0);
            parcel.writeInt(this.hideable ? 1 : 0);
            parcel.writeInt(this.skipCollapsed ? 1 : 0);
        }

        public SavedState(Parcel parcel) {
            this(parcel, (ClassLoader) null);
        }

        public SavedState(Parcelable parcelable, COUIBottomSheetBehavior<?> cOUIBottomSheetBehavior) {
            super(parcelable);
            this.state = cOUIBottomSheetBehavior.state;
            this.peekHeight = ((COUIBottomSheetBehavior) cOUIBottomSheetBehavior).peekHeight;
            this.fitToContents = ((COUIBottomSheetBehavior) cOUIBottomSheetBehavior).fitToContents;
            this.hideable = cOUIBottomSheetBehavior.hideable;
            this.skipCollapsed = ((COUIBottomSheetBehavior) cOUIBottomSheetBehavior).skipCollapsed;
        }

        @Deprecated
        public SavedState(Parcelable parcelable, int i) {
            super(parcelable);
            this.state = i;
        }
    }

    public void setPanelPeekHeight(int i) {
        setPanelPeekHeight(i, false);
    }

    private void createMaterialShapeDrawable(Context context, AttributeSet attributeSet, boolean z) {
        createMaterialShapeDrawable(context, attributeSet, z, null);
    }
}
