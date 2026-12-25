package com.coui.appcompat.scrollview;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.TypedValue;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import androidx.core.view.ViewCompat;
import androidx.core.widget.NestedScrollView;
import com.coui.appcompat.animation.COUIPhysicalAnimationUtil;
import com.coui.appcompat.scroll.SpringOverScroller;
import com.coui.appcompat.version.COUIVersionUtil;
import com.coui.appcompat.view.ViewNative;
import com.heytap.accessory.constant.AFConstants;
import com.oplus.transition.OplusAnimationController;
import com.support.scrollview.R$styleable;
import io.grpc.Status$$ExternalSyntheticBUOutline0;
import java.util.ArrayList;
import java.util.WeakHashMap;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class COUINestedScrollView extends NestedScrollView {
    public float mAbortVelocityY;
    public int mActivePointerId;
    public boolean mAvoidAccidentalTouch;
    public View mChildToScrollTo;
    public boolean mClampScrollRange;
    public int mDispatchEventVelocityThreshold;
    public boolean mEnableDispatchEventWhileOverScrolling;
    public boolean mEnableDispatchEventWhileScrolling;
    public boolean mEnableOptimizedScroll;
    public boolean mEnableVibrator;
    public float mEventFilterAngle;
    public float mFastFlingVelocity;
    public boolean mFlingStrictSpan;
    public float mFlingVelocityY;
    public int mInitialTouchX;
    public int mInitialTouchY;
    public boolean mIsBeingDragged;
    public Boolean mIsColorDevice;
    public boolean mIsLaidOut;
    public boolean mIsLayoutDirty;
    public boolean mIsTouchDownWhileOverScrolling;
    public boolean mIsTouchDownWhileSlowScrolling;
    public boolean mItemClickableWhileOverScrolling;
    public boolean mItemClickableWhileSlowScrolling;
    public int mLastMotionY;
    public int mLastScrollerY;
    public final int mMaximumVelocity;
    public final int mMinimumVelocity;
    public int mNestedYOffset;
    public final ArrayList mOnCOUIScrollChangeListener;
    public final SpringOverScroller mOverScroller;
    public final int mOverflingDistance;
    public final int mOverscrollDistance;
    public COUISavedState mSavedState;
    public int mScreenHeight;
    public final int[] mScrollConsumed;
    public final int[] mScrollOffset;
    public boolean mSmoothScrollingEnabled;
    public final SpringOverScroller mSpringOverScroller;
    public final Rect mTempRect;
    public final int mTouchSlop;
    public long mTouchTime;
    public VelocityTracker mVelocityTracker;
    public float mVerticalScrollFactor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class COUISavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<COUISavedState> CREATOR = new AnonymousClass1();
        public int scrollPosition;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.coui.appcompat.scrollview.COUINestedScrollView$COUISavedState$1, reason: invalid class name */
        public final class AnonymousClass1 implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                COUISavedState cOUISavedState = new COUISavedState(parcel, COUISavedState.class.getClassLoader());
                cOUISavedState.scrollPosition = parcel.readInt();
                return cOUISavedState;
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i) {
                return new COUISavedState[i];
            }
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("NestedScrollView.SavedState{");
            sb.append(Integer.toHexString(System.identityHashCode(this)));
            sb.append(" scrollPosition=");
            return SurfaceContainer$$ExternalSyntheticOutline0.m(this.scrollPosition, "}", sb);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.scrollPosition);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface OnScrollChangeListener {
    }

    public COUINestedScrollView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mScreenHeight = 0;
        this.mItemClickableWhileSlowScrolling = true;
        this.mItemClickableWhileOverScrolling = true;
        new Paint();
        this.mEnableDispatchEventWhileScrolling = false;
        this.mEnableDispatchEventWhileOverScrolling = false;
        this.mDispatchEventVelocityThreshold = 2500;
        this.mEventFilterAngle = 20.0f;
        this.mFastFlingVelocity = 1500.0f;
        this.mAvoidAccidentalTouch = true;
        this.mEnableOptimizedScroll = true;
        this.mOnCOUIScrollChangeListener = new ArrayList();
        this.mEnableVibrator = true;
        this.mClampScrollRange = true;
        this.mTempRect = new Rect();
        this.mOverScroller = null;
        this.mSpringOverScroller = null;
        this.mIsLayoutDirty = true;
        this.mIsLaidOut = false;
        this.mChildToScrollTo = null;
        this.mIsBeingDragged = false;
        this.mSmoothScrollingEnabled = true;
        this.mActivePointerId = -1;
        this.mScrollOffset = new int[2];
        this.mScrollConsumed = new int[2];
        this.mFlingStrictSpan = false;
        this.mIsColorDevice = null;
        SpringOverScroller springOverScroller = new SpringOverScroller(context);
        this.mSpringOverScroller = springOverScroller;
        springOverScroller.setSpringBackTensionMultiple(2.15f);
        this.mSpringOverScroller.setIsScrollView(true);
        this.mOverScroller = this.mSpringOverScroller;
        setEnableFlingSpeedIncrease(true);
        setFocusable(true);
        setDescendantFocusability(OplusAnimationController.FLAG_CANCEL_FIXED_ROTATION);
        setWillNotDraw(false);
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        this.mTouchSlop = viewConfiguration.getScaledTouchSlop();
        this.mMinimumVelocity = viewConfiguration.getScaledMinimumFlingVelocity();
        this.mMaximumVelocity = viewConfiguration.getScaledMaximumFlingVelocity();
        int i2 = displayMetrics.heightPixels;
        this.mOverscrollDistance = i2;
        this.mOverflingDistance = i2;
        this.mScreenHeight = i2;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUINestedScrollView, i, 0);
        this.mEnableVibrator = typedArrayObtainStyledAttributes.getBoolean(0, true);
        typedArrayObtainStyledAttributes.recycle();
    }

    private float getVelocityAlongScrollableDirection() {
        if (this.mOverScroller == null || (getNestedScrollAxes() & 2) != 0) {
            return 0.0f;
        }
        return this.mOverScroller.getCurrVelocityY();
    }

    private float getVerticalScrollFactorCompat() {
        if (this.mVerticalScrollFactor == 0.0f) {
            TypedValue typedValue = new TypedValue();
            Context context = getContext();
            if (!context.getTheme().resolveAttribute(R.attr.listPreferredItemHeight, typedValue, true)) {
                Path$$ExternalSyntheticBUOutline0.m$1("Expected theme to define listPreferredItemHeight.");
                return 0.0f;
            }
            this.mVerticalScrollFactor = typedValue.getDimension(context.getResources().getDisplayMetrics());
        }
        return this.mVerticalScrollFactor;
    }

    public static boolean isViewDescendantOf(View view, COUINestedScrollView cOUINestedScrollView) {
        if (view == cOUINestedScrollView) {
            return true;
        }
        Object parent = view.getParent();
        return (parent instanceof ViewGroup) && isViewDescendantOf((View) parent, cOUINestedScrollView);
    }

    @Override // androidx.core.widget.NestedScrollView
    public final boolean arrowScroll(int i) {
        View viewFindFocus = findFocus();
        if (viewFindFocus == this) {
            viewFindFocus = null;
        }
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, i);
        int maxScrollAmount = getMaxScrollAmount();
        if (viewFindNextFocus == null || !isWithinDeltaOfScreen(viewFindNextFocus, maxScrollAmount, getHeight())) {
            if (i == 33 && getScrollY() < maxScrollAmount) {
                maxScrollAmount = getScrollY();
            } else if (i == 130 && getChildCount() > 0) {
                View childAt = getChildAt(0);
                maxScrollAmount = Math.min((childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin) - ((getHeight() + getScrollY()) - getPaddingBottom()), maxScrollAmount);
            }
            if (maxScrollAmount == 0) {
                return false;
            }
            if (i != 130) {
                maxScrollAmount = -maxScrollAmount;
            }
            doScrollY(maxScrollAmount);
        } else {
            viewFindNextFocus.getDrawingRect(this.mTempRect);
            offsetDescendantRectToMyCoords(viewFindNextFocus, this.mTempRect);
            doScrollY(computeScrollDeltaToGetChildRectOnScreen(this.mTempRect));
            viewFindNextFocus.requestFocus(i);
        }
        if (viewFindFocus == null || !viewFindFocus.isFocused() || isWithinDeltaOfScreen(viewFindFocus, 0, getHeight())) {
            return true;
        }
        int descendantFocusability = getDescendantFocusability();
        setDescendantFocusability(131072);
        requestFocus();
        setDescendantFocusability(descendantFocusability);
        return true;
    }

    public final boolean canScroll() {
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            if (childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin > (getHeight() - getPaddingTop()) - getPaddingBottom()) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public final void computeScroll() {
        SpringOverScroller springOverScroller = this.mOverScroller;
        if (springOverScroller == null || !springOverScroller.computeScrollOffset()) {
            if (this.mFlingStrictSpan) {
                this.mFlingStrictSpan = false;
                return;
            }
            return;
        }
        int cOUICurrY = this.mOverScroller.getCOUICurrY();
        if (!canScroll() && getOverScrollMode() != 0 && (cOUICurrY < 0 || cOUICurrY > getScrollRange())) {
            SpringOverScroller springOverScroller2 = this.mOverScroller;
            if (springOverScroller2 != null) {
                springOverScroller2.abortAnimation();
            }
            super.stopNestedScroll(1);
            this.mOverScroller.abortAnimation();
            return;
        }
        int i = cOUICurrY - this.mLastScrollerY;
        this.mLastScrollerY = cOUICurrY;
        int[] iArr = this.mScrollConsumed;
        iArr[1] = 0;
        dispatchNestedPreScroll(0, i, iArr, null, 1);
        int i2 = i - this.mScrollConsumed[1];
        int scrollRange = getScrollRange();
        if (i2 != 0) {
            int scrollY = getScrollY();
            overScrollByCompat(i2, getScrollX(), scrollY, scrollRange, this.mOverflingDistance);
            int scrollY2 = getScrollY() - scrollY;
            int[] iArr2 = this.mScrollConsumed;
            iArr2[1] = 0;
            dispatchNestedScroll(0, scrollY2, 0, i2 - scrollY2, this.mScrollOffset, 1, iArr2);
            int i3 = this.mScrollConsumed[1];
        }
        if (this.mOverScroller.isCOUIFinished()) {
            this.mFlingStrictSpan = false;
            super.stopNestedScroll(1);
        } else {
            WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
            postInvalidateOnAnimation();
        }
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent) || executeKeyEvent(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        SpringOverScroller springOverScroller;
        if (this.mEnableDispatchEventWhileScrolling || (this.mEnableDispatchEventWhileOverScrolling && isOverScrolling())) {
            float velocityAlongScrollableDirection = getVelocityAlongScrollableDirection();
            Log.d("COUINestedScrollView", "dispatchTouchEvent: current velocity " + velocityAlongScrollableDirection + " threshold " + this.mDispatchEventVelocityThreshold);
            if (motionEvent.getActionMasked() == 0 && this.mDispatchEventVelocityThreshold >= Math.abs(velocityAlongScrollableDirection)) {
                SpringOverScroller springOverScroller2 = this.mOverScroller;
                float f = 0.0f;
                if (springOverScroller2 != null && springOverScroller2.getCurrVelocityY() != 0.0f) {
                    f = this.mFlingVelocityY;
                }
                this.mAbortVelocityY = f;
                SpringOverScroller springOverScroller3 = this.mOverScroller;
                if (springOverScroller3 != null) {
                    springOverScroller3.abortAnimation();
                }
                super.stopNestedScroll(0);
            }
            if ((motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3) && (springOverScroller = this.mOverScroller) != null && springOverScroller.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                postInvalidateOnAnimation();
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final void doScrollY(int i) {
        if (i != 0) {
            if (this.mSmoothScrollingEnabled) {
                smoothScrollBy(0, i, false);
            } else {
                scrollBy(0, i);
            }
        }
    }

    @Override // androidx.core.widget.NestedScrollView
    public final boolean executeKeyEvent(KeyEvent keyEvent) {
        this.mTempRect.setEmpty();
        boolean zCanScroll = canScroll();
        int i = AFConstants.DEVICE_BOND_STATE_NONE;
        if (zCanScroll) {
            if (keyEvent.getAction() == 0) {
                int keyCode = keyEvent.getKeyCode();
                if (keyCode == 19) {
                    return !keyEvent.isAltPressed() ? arrowScroll(33) : fullScroll(33);
                }
                if (keyCode == 20) {
                    return !keyEvent.isAltPressed() ? arrowScroll(AFConstants.DEVICE_BOND_STATE_NONE) : fullScroll(AFConstants.DEVICE_BOND_STATE_NONE);
                }
                if (keyCode == 62) {
                    if (keyEvent.isShiftPressed()) {
                        i = 33;
                    }
                    pageScroll(i);
                    return false;
                }
            }
        } else if (isFocused() && keyEvent.getKeyCode() != 4) {
            View viewFindFocus = findFocus();
            if (viewFindFocus == this) {
                viewFindFocus = null;
            }
            View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, AFConstants.DEVICE_BOND_STATE_NONE);
            if (viewFindNextFocus != null && viewFindNextFocus != this && viewFindNextFocus.requestFocus(AFConstants.DEVICE_BOND_STATE_NONE)) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.core.widget.NestedScrollView
    public final void fling(int i) {
        this.mFlingVelocityY = i;
        if (getChildCount() > 0) {
            SpringOverScroller springOverScroller = this.mOverScroller;
            if (springOverScroller != null) {
                springOverScroller.fling(getScrollX(), getScrollY(), 0, i);
            }
            startNestedScroll(2, 1);
            this.mLastScrollerY = getScrollY();
            WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
            postInvalidateOnAnimation();
            if (this.mFlingStrictSpan) {
                return;
            }
            this.mFlingStrictSpan = true;
        }
    }

    @Override // androidx.core.widget.NestedScrollView
    public final boolean fullScroll(int i) {
        int childCount;
        boolean z = i == 130;
        int height = getHeight();
        Rect rect = this.mTempRect;
        rect.top = 0;
        rect.bottom = height;
        if (z && (childCount = getChildCount()) > 0) {
            View childAt = getChildAt(childCount - 1);
            this.mTempRect.bottom = getPaddingBottom() + childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
            Rect rect2 = this.mTempRect;
            rect2.top = rect2.bottom - height;
        }
        Rect rect3 = this.mTempRect;
        return scrollAndFocus(i, rect3.top, rect3.bottom);
    }

    public int getCOUIScrollRange() {
        if (getChildCount() <= 0) {
            return 0;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        return Math.max(0, ((childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin) - ((getHeight() - getPaddingTop()) - getPaddingBottom()));
    }

    public int getScrollRange() {
        if (getChildCount() <= 0) {
            return 0;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        return Math.max(0, ((childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin) - ((getHeight() - getPaddingTop()) - getPaddingBottom()));
    }

    public int getScrollableRange() {
        return (getHeight() - getPaddingTop()) - getPaddingBottom();
    }

    public final void invalidateParentIfNeeded() {
        if (isHardwareAccelerated() && (getParent() instanceof View)) {
            ((View) getParent()).invalidate();
        }
    }

    public final boolean isOverScrolling() {
        return getScrollY() < 0 || getScrollY() > getScrollRange();
    }

    public final boolean isWithinDeltaOfScreen(View view, int i, int i2) {
        view.getDrawingRect(this.mTempRect);
        offsetDescendantRectToMyCoords(view, this.mTempRect);
        return this.mTempRect.bottom + i >= getScrollY() && this.mTempRect.top - i <= getScrollY() + i2;
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.mIsLaidOut = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        SpringOverScroller springOverScroller = this.mSpringOverScroller;
        if (springOverScroller != null) {
            springOverScroller.mCancelCallback = true;
        }
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public final boolean onGenericMotionEvent(MotionEvent motionEvent) {
        if ((motionEvent.getSource() & 2) != 0 && motionEvent.getAction() == 8 && !this.mIsBeingDragged) {
            float axisValue = motionEvent.getAxisValue(9);
            if (axisValue != 0.0f) {
                int verticalScrollFactorCompat = (int) (axisValue * getVerticalScrollFactorCompat());
                int scrollRange = getScrollRange();
                int scrollY = getScrollY();
                int i = scrollY - verticalScrollFactorCompat;
                if (i < 0) {
                    scrollRange = 0;
                } else if (i <= scrollRange) {
                    scrollRange = i;
                }
                if (scrollRange != scrollY) {
                    scrollTo(getScrollX(), scrollRange);
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00cf  */
    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onInterceptTouchEvent(android.view.MotionEvent r15) {
        /*
            Method dump skipped, instructions count: 561
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.scrollview.COUINestedScrollView.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // androidx.core.widget.NestedScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        COUISavedState cOUISavedState;
        int scrollY = getScrollY();
        super.onLayout(z, i, i2, i3, i4);
        int i5 = 0;
        this.mIsLayoutDirty = false;
        View view = this.mChildToScrollTo;
        if (view != null && isViewDescendantOf(view, this)) {
            View view2 = this.mChildToScrollTo;
            view2.getDrawingRect(this.mTempRect);
            offsetDescendantRectToMyCoords(view2, this.mTempRect);
            int iComputeScrollDeltaToGetChildRectOnScreen = computeScrollDeltaToGetChildRectOnScreen(this.mTempRect);
            if (iComputeScrollDeltaToGetChildRectOnScreen != 0) {
                scrollBy(0, iComputeScrollDeltaToGetChildRectOnScreen);
            }
        }
        this.mChildToScrollTo = null;
        if (!this.mIsLaidOut && (cOUISavedState = this.mSavedState) != null) {
            scrollY = cOUISavedState.scrollPosition;
            this.mSavedState = null;
        }
        ViewNative.setScrollY(scrollY, this);
        if (this.mClampScrollRange) {
            int scrollX = getScrollX();
            int scrollY2 = getScrollY();
            if (getChildCount() > 0) {
                View childAt = getChildAt(0);
                int width = (getWidth() - getPaddingRight()) - getPaddingLeft();
                int width2 = childAt.getWidth();
                if (width >= width2 || scrollX < 0) {
                    scrollX = 0;
                } else if (width + scrollX > width2) {
                    scrollX = width2 - width;
                }
                int height = (getHeight() - getPaddingBottom()) - getPaddingTop();
                int height2 = childAt.getHeight();
                if (height < height2 && scrollY2 >= 0) {
                    i5 = height + scrollY2 > height2 ? height2 - height : scrollY2;
                }
                if (scrollX != getScrollX() || i5 != getScrollY()) {
                    scrollTo(scrollX, i5);
                }
            }
        } else {
            scrollTo(getScrollX(), getScrollY());
        }
        this.mIsLaidOut = true;
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        onNestedScrollInternal(i4, 0, null);
        this.mLastScrollerY += i4;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onNestedScrollInternal(int r9, int r10, int[] r11) {
        /*
            r8 = this;
            int r1 = r8.getScrollY()
            int r2 = r8.getOverScrollMode()
            r3 = 2
            r4 = 0
            r5 = 1
            if (r2 == r3) goto L21
            int r2 = r8.getOverScrollMode()
            if (r2 != r5) goto L43
            android.view.View r2 = r8.getChildAt(r4)
            int r2 = r2.getHeight()
            int r3 = r8.getHeight()
            if (r2 > r3) goto L43
        L21:
            int r2 = r8.getScrollY()
            int r2 = r2 + r9
            if (r2 >= 0) goto L2e
            int r2 = r8.getScrollY()
            int r2 = -r2
            goto L44
        L2e:
            int r2 = r8.getScrollY()
            int r2 = r2 + r9
            int r3 = r8.getScrollRange()
            if (r2 <= r3) goto L43
            int r2 = r8.getScrollRange()
            int r3 = r8.getScrollY()
            int r2 = r2 - r3
            goto L44
        L43:
            r2 = r9
        L44:
            r8.scrollBy(r4, r2)
            int r3 = r8.getScrollY()
            int r3 = r3 - r1
            if (r11 == 0) goto L53
            r1 = r11[r5]
            int r1 = r1 + r3
            r11[r5] = r1
        L53:
            int r4 = r2 - r3
            r2 = r3
            r3 = 0
            r5 = 0
            r1 = 0
            r0 = r8
            r6 = r10
            r7 = r11
            r0.dispatchNestedScroll(r1, r2, r3, r4, r5, r6, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.scrollview.COUINestedScrollView.onNestedScrollInternal(int, int, int[]):void");
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public final void onOverScrolled(int i, int i2, boolean z, boolean z2) {
        if (getScrollY() == i2 && getScrollX() == i) {
            return;
        }
        if ((i2 < 0 || i2 > getScrollRange()) && this.mFlingStrictSpan) {
            int scrollRange = i2 >= getScrollRange() ? getScrollRange() : 0;
            i2 = COUIPhysicalAnimationUtil.calcOverFlingDecelerateDist(scrollRange, i2 - scrollRange, this.mScreenHeight);
        }
        if (getOverScrollMode() == 2 || (getOverScrollMode() == 1 && getChildAt(0).getHeight() <= getScrollableRange())) {
            i2 = Math.min(Math.max(i2, 0), getScrollRange());
        }
        if (getScrollY() >= 0 && i2 < 0 && this.mFlingStrictSpan) {
            if (this.mEnableVibrator) {
                performHapticFeedback(307);
            }
            SpringOverScroller springOverScroller = this.mSpringOverScroller;
            if (springOverScroller != null) {
                springOverScroller.notifyVerticalEdgeReached(i2, 0, this.mOverflingDistance);
            }
        }
        if (getScrollY() <= getScrollRange() && i2 > getScrollRange() && this.mFlingStrictSpan) {
            if (this.mEnableVibrator) {
                performHapticFeedback(307);
            }
            SpringOverScroller springOverScroller2 = this.mSpringOverScroller;
            if (springOverScroller2 != null) {
                springOverScroller2.notifyVerticalEdgeReached(i2, getScrollRange(), this.mOverflingDistance);
            }
        }
        this.mLastScrollerY = i2;
        scrollTo(i, i2);
        invalidateParentIfNeeded();
        awakenScrollBars();
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup
    public final boolean onRequestFocusInDescendants(int i, Rect rect) {
        if (i == 2) {
            i = AFConstants.DEVICE_BOND_STATE_NONE;
        } else if (i == 1) {
            i = 33;
        }
        View viewFindNextFocus = rect == null ? FocusFinder.getInstance().findNextFocus(this, null, i) : FocusFinder.getInstance().findNextFocusFromRect(this, rect, i);
        if (viewFindNextFocus != null && isWithinDeltaOfScreen(viewFindNextFocus, 0, getHeight())) {
            return viewFindNextFocus.requestFocus(i, rect);
        }
        return false;
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof COUISavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        COUISavedState cOUISavedState = (COUISavedState) parcelable;
        super.onRestoreInstanceState(cOUISavedState.getSuperState());
        this.mSavedState = cOUISavedState;
        requestLayout();
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public final Parcelable onSaveInstanceState() {
        COUISavedState cOUISavedState = new COUISavedState(super.onSaveInstanceState());
        cOUISavedState.scrollPosition = getScrollY();
        return cOUISavedState;
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        if (this.mOnCOUIScrollChangeListener.size() <= 0) {
            return;
        }
        this.mOnCOUIScrollChangeListener.get(0).getClass();
        Status$$ExternalSyntheticBUOutline0.m();
    }

    public final void onSecondaryPointerUp(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.mActivePointerId) {
            int i = actionIndex == 0 ? 1 : 0;
            this.mInitialTouchX = (int) motionEvent.getX(i);
            int y = (int) motionEvent.getY(i);
            this.mLastMotionY = y;
            this.mInitialTouchY = y;
            this.mActivePointerId = motionEvent.getPointerId(i);
            VelocityTracker velocityTracker = this.mVelocityTracker;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.mScreenHeight = getContext().getResources().getDisplayMetrics().heightPixels;
        if (getScrollY() > getScrollRange()) {
            ViewNative.setScrollY(getScrollRange(), this);
            scrollTo(getScrollX(), getScrollY());
        }
        SpringOverScroller springOverScroller = this.mOverScroller;
        if (springOverScroller != null) {
            springOverScroller.abortAnimation();
        }
        View viewFindFocus = findFocus();
        if (viewFindFocus == null || this == viewFindFocus || !isWithinDeltaOfScreen(viewFindFocus, 0, i4)) {
            return;
        }
        viewFindFocus.getDrawingRect(this.mTempRect);
        offsetDescendantRectToMyCoords(viewFindFocus, this.mTempRect);
        doScrollY(computeScrollDeltaToGetChildRectOnScreen(this.mTempRect));
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ViewParent parent;
        SpringOverScroller springOverScroller;
        if (this.mVelocityTracker == null) {
            this.mVelocityTracker = VelocityTracker.obtain();
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.mNestedYOffset = 0;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        motionEventObtain.offsetLocation(0.0f, this.mNestedYOffset);
        int i = 2;
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                boolean zIsOverScrolling = isOverScrolling();
                boolean z = this.mItemClickableWhileSlowScrolling && this.mIsTouchDownWhileSlowScrolling;
                boolean z2 = this.mItemClickableWhileOverScrolling && this.mIsTouchDownWhileOverScrolling && zIsOverScrolling;
                if (z || z2) {
                    int y = (int) (motionEvent.getY() - this.mInitialTouchY);
                    int iSqrt = (int) Math.sqrt(y * y);
                    if (System.currentTimeMillis() - this.mTouchTime < 100 && iSqrt < 10) {
                        Rect rect = new Rect();
                        int childCount = getChildCount() - 1;
                        View view = null;
                        while (childCount >= 0) {
                            View childAt = getChildAt(childCount);
                            if (childAt.getVisibility() == 0 || childAt.getAnimation() != null) {
                                childAt.getHitRect(rect);
                                boolean zContains = rect.contains(getScrollX() + ((int) motionEvent.getX()), getScrollY() + ((int) motionEvent.getY()));
                                MotionEvent motionEventObtain2 = MotionEvent.obtain(motionEvent);
                                motionEventObtain2.offsetLocation(getScrollX() - childAt.getLeft(), getScrollY() - childAt.getTop());
                                if (zContains) {
                                    int[] iArr = {0, 1};
                                    int i2 = 0;
                                    boolean zDispatchTouchEvent = true;
                                    while (i2 < i) {
                                        motionEventObtain2.setAction(iArr[i2]);
                                        zDispatchTouchEvent &= childAt.dispatchTouchEvent(motionEventObtain2);
                                        i2++;
                                        i = 2;
                                    }
                                    if (zDispatchTouchEvent) {
                                        view = childAt;
                                    }
                                }
                                motionEventObtain2.recycle();
                            }
                            childCount--;
                            i = 2;
                        }
                        Log.d("COUINestedScrollView", "findViewToDispatchClickEvent: target: " + view);
                    }
                }
                if (this.mIsBeingDragged) {
                    if (this.mVelocityTracker == null) {
                        this.mVelocityTracker = VelocityTracker.obtain();
                    }
                    VelocityTracker velocityTracker = this.mVelocityTracker;
                    velocityTracker.computeCurrentVelocity(1000, this.mMaximumVelocity);
                    int yVelocity = (int) velocityTracker.getYVelocity(this.mActivePointerId);
                    if (Math.abs(yVelocity) <= this.mMinimumVelocity) {
                        SpringOverScroller springOverScroller2 = this.mOverScroller;
                        if (springOverScroller2 != null && springOverScroller2.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                            WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
                            postInvalidateOnAnimation();
                        }
                    } else if (getScrollY() < 0) {
                        if (yVelocity > -1500) {
                            SpringOverScroller springOverScroller3 = this.mOverScroller;
                            if (springOverScroller3 != null) {
                                springOverScroller3.setCurrVelocityY(-yVelocity);
                            }
                            SpringOverScroller springOverScroller4 = this.mOverScroller;
                            if (springOverScroller4 != null && springOverScroller4.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                                WeakHashMap weakHashMap2 = ViewCompat.sViewPropertyAnimatorMap;
                                postInvalidateOnAnimation();
                            }
                        } else {
                            int i3 = -yVelocity;
                            float f = i3;
                            if (!this.mChildHelper.dispatchNestedPreFling(0.0f, f)) {
                                dispatchNestedFling(0.0f, f, true);
                                fling(i3);
                            }
                        }
                    } else if (getScrollY() <= getScrollRange()) {
                        int i4 = -yVelocity;
                        float f2 = i4;
                        if (!this.mChildHelper.dispatchNestedPreFling(0.0f, f2)) {
                            dispatchNestedFling(0.0f, f2, true);
                            fling(i4);
                        }
                    } else if (yVelocity < 1500) {
                        SpringOverScroller springOverScroller5 = this.mOverScroller;
                        if (springOverScroller5 != null) {
                            springOverScroller5.setCurrVelocityY(-yVelocity);
                        }
                        SpringOverScroller springOverScroller6 = this.mOverScroller;
                        if (springOverScroller6 != null && springOverScroller6.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                            WeakHashMap weakHashMap3 = ViewCompat.sViewPropertyAnimatorMap;
                            postInvalidateOnAnimation();
                        }
                    } else {
                        int i5 = -yVelocity;
                        float f3 = i5;
                        if (!this.mChildHelper.dispatchNestedPreFling(0.0f, f3)) {
                            dispatchNestedFling(0.0f, f3, true);
                            fling(i5);
                        }
                    }
                    if ((getScrollY() < 0 || getScrollY() > getScrollRange()) && this.mEnableVibrator) {
                        performHapticFeedback(307);
                    }
                    this.mActivePointerId = -1;
                    this.mIsBeingDragged = false;
                    VelocityTracker velocityTracker2 = this.mVelocityTracker;
                    if (velocityTracker2 != null) {
                        velocityTracker2.recycle();
                        this.mVelocityTracker = null;
                    }
                    super.stopNestedScroll(0);
                }
            } else if (actionMasked == 2) {
                SpringOverScroller springOverScroller7 = this.mOverScroller;
                if (springOverScroller7 != null && this.mEnableOptimizedScroll) {
                    springOverScroller7.triggerCallback();
                }
                int iFindPointerIndex = motionEvent.findPointerIndex(this.mActivePointerId);
                if (iFindPointerIndex == -1) {
                    Log.e("COUINestedScrollView", "Invalid pointerId=" + this.mActivePointerId + " in onTouchEvent");
                } else {
                    int y2 = (int) motionEvent.getY(iFindPointerIndex);
                    int i6 = this.mLastMotionY - y2;
                    if (!this.mIsBeingDragged && Math.abs(i6) > this.mTouchSlop) {
                        ViewParent parent2 = getParent();
                        if (parent2 != null) {
                            parent2.requestDisallowInterceptTouchEvent(true);
                        }
                        this.mIsBeingDragged = true;
                        int i7 = this.mTouchSlop;
                        i6 = i6 > 0 ? i6 - i7 : i6 + i7;
                    }
                    int iCalcRealOverScrollDist = i6;
                    if (this.mIsBeingDragged) {
                        if (this.mChildHelper.dispatchNestedPreScroll(0, iCalcRealOverScrollDist, this.mScrollConsumed, this.mScrollOffset, 0)) {
                            iCalcRealOverScrollDist -= this.mScrollConsumed[1];
                            this.mNestedYOffset += this.mScrollOffset[1];
                        }
                        this.mLastMotionY = y2 - this.mScrollOffset[1];
                        int scrollY = getScrollY();
                        int scrollRange = getScrollRange();
                        if (getScrollY() < 0) {
                            iCalcRealOverScrollDist = COUIPhysicalAnimationUtil.calcRealOverScrollDist(iCalcRealOverScrollDist, getScrollY(), this.mOverscrollDistance);
                        } else if (getScrollY() > getScrollRange()) {
                            iCalcRealOverScrollDist = COUIPhysicalAnimationUtil.calcRealOverScrollDist(iCalcRealOverScrollDist, getScrollY() - getScrollRange(), this.mOverscrollDistance);
                        }
                        int i8 = iCalcRealOverScrollDist;
                        if (overScrollByCompat(i8, 0, getScrollY(), scrollRange, this.mOverflingDistance) && !this.mChildHelper.hasNestedScrollingParent(0)) {
                            this.mVelocityTracker.clear();
                        }
                        int scrollY2 = getScrollY() - scrollY;
                        int[] iArr2 = this.mScrollConsumed;
                        iArr2[1] = 0;
                        dispatchNestedScroll(0, scrollY2, 0, i8 - scrollY2, this.mScrollOffset, 0, iArr2);
                        int i9 = this.mLastMotionY;
                        int i10 = this.mScrollOffset[1];
                        this.mLastMotionY = i9 - i10;
                        this.mNestedYOffset += i10;
                    }
                }
            } else if (actionMasked == 3) {
                if (this.mIsBeingDragged && getChildCount() > 0 && (springOverScroller = this.mOverScroller) != null && springOverScroller.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                    WeakHashMap weakHashMap4 = ViewCompat.sViewPropertyAnimatorMap;
                    postInvalidateOnAnimation();
                }
                this.mActivePointerId = -1;
                this.mIsBeingDragged = false;
                VelocityTracker velocityTracker3 = this.mVelocityTracker;
                if (velocityTracker3 != null) {
                    velocityTracker3.recycle();
                    this.mVelocityTracker = null;
                }
                super.stopNestedScroll(0);
            } else if (actionMasked == 5) {
                int actionIndex = motionEvent.getActionIndex();
                this.mInitialTouchX = (int) motionEvent.getX(actionIndex);
                int y3 = (int) motionEvent.getY(actionIndex);
                this.mLastMotionY = y3;
                this.mInitialTouchY = y3;
                this.mActivePointerId = motionEvent.getPointerId(actionIndex);
            } else if (actionMasked == 6) {
                onSecondaryPointerUp(motionEvent);
                int iFindPointerIndex2 = motionEvent.findPointerIndex(this.mActivePointerId);
                if (iFindPointerIndex2 == -1) {
                    Log.e("COUINestedScrollView", "Invalid pointerId=" + this.mActivePointerId + " in onTouchEvent ACTION_POINTER_UP");
                } else {
                    this.mLastMotionY = (int) motionEvent.getY(iFindPointerIndex2);
                }
            }
        } else {
            if (getChildCount() == 0) {
                motionEventObtain.recycle();
                return false;
            }
            SpringOverScroller springOverScroller8 = this.mOverScroller;
            boolean z3 = (springOverScroller8 == null || springOverScroller8.isCOUIFinished()) ? false : true;
            this.mIsBeingDragged = z3;
            if (z3 && (parent = getParent()) != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
            SpringOverScroller springOverScroller9 = this.mOverScroller;
            if (springOverScroller9 != null && !springOverScroller9.isCOUIFinished()) {
                this.mAbortVelocityY = this.mOverScroller.getCurrVelocityY() != 0.0f ? this.mFlingVelocityY : 0.0f;
                this.mOverScroller.abortAnimation();
                if (this.mFlingStrictSpan) {
                    this.mFlingStrictSpan = false;
                }
            }
            this.mInitialTouchX = (int) motionEvent.getX();
            int y4 = (int) motionEvent.getY();
            this.mLastMotionY = y4;
            this.mInitialTouchY = y4;
            this.mActivePointerId = motionEvent.getPointerId(0);
            startNestedScroll(2, 0);
        }
        VelocityTracker velocityTracker4 = this.mVelocityTracker;
        if (velocityTracker4 != null) {
            velocityTracker4.addMovement(motionEventObtain);
        }
        motionEventObtain.recycle();
        return true;
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i) {
        SpringOverScroller springOverScroller;
        super.onVisibilityChanged(view, i);
        if (i == 0 || (springOverScroller = this.mSpringOverScroller) == null) {
            return;
        }
        springOverScroller.abortAnimation();
        this.mSpringOverScroller.mCancelCallback = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x006b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean overScrollByCompat(int r14, int r15, int r16, int r17, int r18) {
        /*
            r13 = this;
            int r0 = r13.getOverScrollMode()
            int r1 = r13.computeHorizontalScrollRange()
            int r2 = r13.computeHorizontalScrollExtent()
            int r3 = r13.getPaddingLeft()
            int r2 = r2 - r3
            int r3 = r13.getPaddingRight()
            int r2 = r2 - r3
            r3 = 0
            r4 = 1
            if (r1 <= r2) goto L1c
            r1 = r4
            goto L1d
        L1c:
            r1 = r3
        L1d:
            int r2 = r13.computeVerticalScrollRange()
            int r5 = r13.computeVerticalScrollExtent()
            int r6 = r13.getPaddingTop()
            int r5 = r5 - r6
            int r6 = r13.getPaddingBottom()
            int r5 = r5 - r6
            if (r2 <= r5) goto L33
            r2 = r4
            goto L34
        L33:
            r2 = r3
        L34:
            if (r0 == 0) goto L3d
            if (r0 != r4) goto L3b
            if (r1 == 0) goto L3b
            goto L3d
        L3b:
            r1 = r3
            goto L3e
        L3d:
            r1 = r4
        L3e:
            if (r0 == 0) goto L47
            if (r0 != r4) goto L45
            if (r2 == 0) goto L45
            goto L47
        L45:
            r0 = r3
            goto L48
        L47:
            r0 = r4
        L48:
            int r14 = r16 + r14
            if (r0 != 0) goto L4e
            r2 = r3
            goto L50
        L4e:
            r2 = r18
        L50:
            int r5 = -r2
            int r2 = r2 + r17
            if (r1 != 0) goto L5d
            if (r15 <= 0) goto L5a
        L57:
            r7 = r3
            r1 = r4
            goto L5f
        L5a:
            if (r15 >= 0) goto L5d
            goto L57
        L5d:
            r7 = r15
            r1 = r3
        L5f:
            if (r0 != 0) goto L6b
            if (r14 <= r2) goto L66
            r8 = r2
            r14 = r4
            goto L6d
        L66:
            if (r14 >= r5) goto L6b
            r14 = r4
            r8 = r5
            goto L6d
        L6b:
            r8 = r14
            r14 = r3
        L6d:
            com.coui.appcompat.scroll.SpringOverScroller r0 = r13.mOverScroller
            if (r0 == 0) goto L87
            if (r14 == 0) goto L87
            androidx.core.view.NestedScrollingChildHelper r0 = r13.mChildHelper
            boolean r0 = r0.hasNestedScrollingParent(r4)
            if (r0 != 0) goto L87
            com.coui.appcompat.scroll.SpringOverScroller r6 = r13.mOverScroller
            r11 = 0
            int r12 = r13.getScrollRange()
            r9 = 0
            r10 = 0
            r6.springBack(r7, r8, r9, r10, r11, r12)
        L87:
            r13.onOverScrolled(r7, r8, r1, r14)
            if (r1 != 0) goto L90
            if (r14 == 0) goto L8f
            goto L90
        L8f:
            return r3
        L90:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.scrollview.COUINestedScrollView.overScrollByCompat(int, int, int, int, int):boolean");
    }

    @Override // androidx.core.widget.NestedScrollView
    public final void pageScroll(int i) {
        boolean z = i == 130;
        int height = getHeight();
        Rect rect = this.mTempRect;
        if (z) {
            rect.top = getScrollY() + height;
            int childCount = getChildCount();
            if (childCount > 0) {
                View childAt = getChildAt(childCount - 1);
                int paddingBottom = getPaddingBottom() + childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
                Rect rect2 = this.mTempRect;
                if (rect2.top + height > paddingBottom) {
                    rect2.top = paddingBottom - height;
                }
            }
        } else {
            rect.top = getScrollY() - height;
            Rect rect3 = this.mTempRect;
            if (rect3.top < 0) {
                rect3.top = 0;
            }
        }
        Rect rect4 = this.mTempRect;
        int i2 = rect4.top;
        int i3 = height + i2;
        rect4.bottom = i3;
        scrollAndFocus(i, i2, i3);
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup, android.view.ViewParent
    public final void requestChildFocus(View view, View view2) {
        if (this.mIsLayoutDirty) {
            this.mChildToScrollTo = view2;
        } else {
            view2.getDrawingRect(this.mTempRect);
            offsetDescendantRectToMyCoords(view2, this.mTempRect);
            int iComputeScrollDeltaToGetChildRectOnScreen = computeScrollDeltaToGetChildRectOnScreen(this.mTempRect);
            if (iComputeScrollDeltaToGetChildRectOnScreen != 0) {
                scrollBy(0, iComputeScrollDeltaToGetChildRectOnScreen);
            }
        }
        super.requestChildFocus(view, view2);
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        VelocityTracker velocityTracker;
        if (z && (velocityTracker = this.mVelocityTracker) != null) {
            velocityTracker.recycle();
            this.mVelocityTracker = null;
        }
        super.requestDisallowInterceptTouchEvent(z);
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        this.mIsLayoutDirty = true;
        super.requestLayout();
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean scrollAndFocus(int r18, int r19, int r20) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            r2 = r19
            r3 = r20
            int r4 = r0.getHeight()
            int r5 = r0.getScrollY()
            int r4 = r4 + r5
            r6 = 33
            if (r1 != r6) goto L17
            r6 = 1
            goto L18
        L17:
            r6 = 0
        L18:
            r9 = 2
            java.util.ArrayList r9 = r0.getFocusables(r9)
            int r10 = r9.size()
            r11 = 0
            r12 = 0
            r13 = 0
        L24:
            if (r12 >= r10) goto L6c
            java.lang.Object r14 = r9.get(r12)
            android.view.View r14 = (android.view.View) r14
            int r15 = r14.getTop()
            int r7 = r14.getBottom()
            if (r2 >= r7) goto L69
            if (r15 >= r3) goto L69
            if (r2 >= r15) goto L3f
            if (r7 >= r3) goto L3f
            r16 = 1
            goto L41
        L3f:
            r16 = 0
        L41:
            if (r11 != 0) goto L47
            r11 = r14
            r13 = r16
            goto L69
        L47:
            if (r6 == 0) goto L4f
            int r8 = r11.getTop()
            if (r15 < r8) goto L57
        L4f:
            if (r6 != 0) goto L59
            int r8 = r11.getBottom()
            if (r7 <= r8) goto L59
        L57:
            r7 = 1
            goto L5a
        L59:
            r7 = 0
        L5a:
            if (r13 == 0) goto L61
            if (r16 == 0) goto L69
            if (r7 == 0) goto L69
            goto L68
        L61:
            if (r16 == 0) goto L66
            r11 = r14
            r13 = 1
            goto L69
        L66:
            if (r7 == 0) goto L69
        L68:
            r11 = r14
        L69:
            int r12 = r12 + 1
            goto L24
        L6c:
            if (r11 != 0) goto L6f
            r11 = r0
        L6f:
            if (r2 < r5) goto L75
            if (r3 > r4) goto L75
            r7 = 0
            goto L7f
        L75:
            if (r6 == 0) goto L79
            int r2 = r2 - r5
            goto L7b
        L79:
            int r2 = r3 - r4
        L7b:
            r0.doScrollY(r2)
            r7 = 1
        L7f:
            android.view.View r0 = r0.findFocus()
            if (r11 == r0) goto L88
            r11.requestFocus(r1)
        L88:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.scrollview.COUINestedScrollView.scrollAndFocus(int, int, int):boolean");
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public final void scrollTo(int i, int i2) {
        if (getChildCount() > 0) {
            if (getScrollX() == i && getScrollY() == i2) {
                return;
            }
            int scrollX = getScrollX();
            int scrollY = getScrollY();
            if (this.mIsColorDevice == null) {
                this.mIsColorDevice = Boolean.valueOf(COUIVersionUtil.getOSVersionCode() != 0);
            }
            if (this.mIsColorDevice.booleanValue()) {
                ViewNative.setScrollX(i, this);
                ViewNative.setScrollY(i2, this);
                onScrollChanged(i, i2, scrollX, scrollY);
            } else {
                super.scrollTo(i, i2);
            }
            if (awakenScrollBars()) {
                return;
            }
            postInvalidateOnAnimation();
        }
    }

    public void setAvoidAccidentalTouch(boolean z) {
        this.mAvoidAccidentalTouch = z;
    }

    public void setClampScrollRange(boolean z) {
        this.mClampScrollRange = z;
    }

    public void setDispatchEventWhileOverScrolling(boolean z) {
        this.mEnableDispatchEventWhileOverScrolling = z;
    }

    public void setDispatchEventWhileScrolling(boolean z) {
        this.mEnableDispatchEventWhileScrolling = z;
    }

    public void setDispatchEventWhileScrollingThreshold(int i) {
        this.mDispatchEventVelocityThreshold = i;
    }

    public void setEnableFlingSpeedIncrease(boolean z) {
        SpringOverScroller springOverScroller = this.mSpringOverScroller;
        if (springOverScroller != null) {
            springOverScroller.setEnableFlingSpeedIncrease(z);
        }
    }

    public void setEnableVibrator(boolean z) {
        this.mEnableVibrator = z;
    }

    public void setEventFilterTangent(float f) {
        this.mEventFilterAngle = f;
    }

    public void setFastFlingThreshold(float f) {
        this.mFastFlingVelocity = Math.max(f, 0.0f);
    }

    public void setIsUseOptimizedScroll(boolean z) {
        this.mEnableOptimizedScroll = z;
    }

    public void setItemClickableWhileOverScrolling(boolean z) {
        this.mItemClickableWhileOverScrolling = z;
    }

    public void setItemClickableWhileSlowScrolling(boolean z) {
        this.mItemClickableWhileSlowScrolling = z;
    }

    public void setOnScrollChangeListener(OnScrollChangeListener onScrollChangeListener) {
    }

    @Override // androidx.core.widget.NestedScrollView
    public void setSmoothScrollingEnabled(boolean z) {
        this.mSmoothScrollingEnabled = z;
    }

    public void setSpringOverScrollerDebug(boolean z) {
        SpringOverScroller springOverScroller = this.mSpringOverScroller;
        if (springOverScroller != null) {
            springOverScroller.setDebug(z);
        }
    }

    @Override // androidx.core.widget.NestedScrollView, androidx.core.view.NestedScrollingParent2
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4, int i5) {
        onNestedScrollInternal(i4, i5, null);
    }

    @Override // androidx.core.widget.NestedScrollView, androidx.core.view.NestedScrollingParent3
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        onNestedScrollInternal(i4, i5, iArr);
    }

    public COUINestedScrollView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public COUINestedScrollView(Context context) {
        this(context, null);
    }
}
