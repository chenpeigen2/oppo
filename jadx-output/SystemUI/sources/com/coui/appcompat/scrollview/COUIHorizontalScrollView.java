package com.coui.appcompat.scrollview;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import com.coui.appcompat.animation.COUIPhysicalAnimationUtil;
import com.coui.appcompat.scroll.SpringOverScroller;
import com.coui.appcompat.version.COUIVersionUtil;
import com.coui.appcompat.view.ViewNative;
import com.support.scrollview.R$styleable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class COUIHorizontalScrollView extends HorizontalScrollView {
    public int mActivePointerId;
    public int mDispatchEventVelocityThreshold;
    public boolean mEnableDispatchEventWhileOverScrolling;
    public boolean mEnableDispatchEventWhileScrolling;
    public boolean mEnableOptimizedScroll;
    public boolean mEnableVibrator;
    public float mEventFilterAngle;
    public boolean mFillViewport;
    public boolean mFlingStrictSpan;
    public float mFlingVelocityX;
    public float mHorizontalScrollFactor;
    public int mInitialTouchX;
    public int mInitialTouchY;
    public boolean mIsBeingDragged;
    public Boolean mIsColorDevice;
    public boolean mIsLayoutDirty;
    public boolean mIsTouchDownWhileOverScrolling;
    public boolean mIsTouchDownWhileSlowScrolling;
    public boolean mItemClickableWhileOverScrolling;
    public boolean mItemClickableWhileSlowScrolling;
    public int mLastMotionX;
    public long mLastScroll;
    public int mMaximumVelocity;
    public int mMinimumVelocity;
    public SpringOverScroller mOverScroller;
    public int mOverflingDistance;
    public int mOverscrollDistance;
    public int mScreenWidth;
    public boolean mSmoothScrollingEnabled;
    public SpringOverScroller mSpringOverScroller;
    public final Rect mTempRect;
    public int mTouchSlop;
    public long mTouchTime;
    public VelocityTracker mVelocityTracker;

    public COUIHorizontalScrollView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mScreenWidth = 0;
        this.mTempRect = new Rect();
        this.mOverScroller = null;
        this.mSpringOverScroller = null;
        this.mIsLayoutDirty = true;
        this.mIsBeingDragged = false;
        this.mSmoothScrollingEnabled = true;
        this.mActivePointerId = -1;
        this.mItemClickableWhileSlowScrolling = true;
        this.mItemClickableWhileOverScrolling = true;
        this.mEnableDispatchEventWhileScrolling = false;
        this.mEnableDispatchEventWhileOverScrolling = false;
        this.mDispatchEventVelocityThreshold = 2500;
        this.mEventFilterAngle = 20.0f;
        this.mFlingStrictSpan = false;
        this.mEnableOptimizedScroll = true;
        this.mEnableVibrator = true;
        this.mIsColorDevice = null;
        initCOUIHorizontalScrollView(context);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIHorizontalScrollView, i, 0);
        this.mEnableVibrator = typedArrayObtainStyledAttributes.getBoolean(0, true);
        typedArrayObtainStyledAttributes.recycle();
    }

    private int getScrollRange() {
        if (getChildCount() > 0) {
            return Math.max(0, getChildAt(0).getWidth() - ((getWidth() - getPaddingLeft()) - getPaddingRight()));
        }
        return 0;
    }

    private float getVelocityAlongScrollableDirection() {
        if (this.mOverScroller == null || (getNestedScrollAxes() & 2) != 0) {
            return 0.0f;
        }
        return this.mOverScroller.getCurrVelocityX();
    }

    @Override // android.widget.HorizontalScrollView
    public final boolean arrowScroll(int i) {
        View viewFindFocus = findFocus();
        if (viewFindFocus == this) {
            viewFindFocus = null;
        }
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, i);
        int maxScrollAmount = getMaxScrollAmount();
        if (viewFindNextFocus == null || !isWithinDeltaOfScreen(maxScrollAmount, viewFindNextFocus)) {
            if (i == 17 && getScrollX() < maxScrollAmount) {
                maxScrollAmount = getScrollX();
            } else if (i == 66 && getChildCount() > 0) {
                int right = getChildAt(0).getRight() - (getWidth() + getScrollX());
                if (right < maxScrollAmount) {
                    maxScrollAmount = right;
                }
            }
            if (maxScrollAmount == 0) {
                return false;
            }
            if (i != 66) {
                maxScrollAmount = -maxScrollAmount;
            }
            doScrollX(maxScrollAmount);
        } else {
            viewFindNextFocus.getDrawingRect(this.mTempRect);
            offsetDescendantRectToMyCoords(viewFindNextFocus, this.mTempRect);
            doScrollX(computeScrollDeltaToGetChildRectOnScreen(this.mTempRect));
            viewFindNextFocus.requestFocus(i);
        }
        if (viewFindFocus == null || !viewFindFocus.isFocused() || isWithinDeltaOfScreen(0, viewFindFocus)) {
            return true;
        }
        int descendantFocusability = getDescendantFocusability();
        setDescendantFocusability(131072);
        requestFocus();
        setDescendantFocusability(descendantFocusability);
        return true;
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public final void computeScroll() {
        COUIHorizontalScrollView cOUIHorizontalScrollView;
        SpringOverScroller springOverScroller = this.mOverScroller;
        if (springOverScroller == null || !springOverScroller.computeScrollOffset()) {
            if (this.mFlingStrictSpan) {
                this.mFlingStrictSpan = false;
                return;
            }
            return;
        }
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        int cOUICurrX = this.mOverScroller.getCOUICurrX();
        int cOUICurrY = this.mOverScroller.getCOUICurrY();
        if (scrollX == cOUICurrX && scrollY == cOUICurrY) {
            cOUIHorizontalScrollView = this;
        } else {
            int i = cOUICurrY - scrollY;
            cOUIHorizontalScrollView = this;
            cOUIHorizontalScrollView.overScrollBy(cOUICurrX - scrollX, i, scrollX, scrollY, getScrollRange(), 0, this.mOverflingDistance, 0, false);
            cOUIHorizontalScrollView.onScrollChanged(cOUIHorizontalScrollView.getScrollX(), cOUIHorizontalScrollView.getScrollY(), scrollX, scrollY);
        }
        if (cOUIHorizontalScrollView.awakenScrollBars()) {
            return;
        }
        cOUIHorizontalScrollView.postInvalidateOnAnimation();
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent) || executeKeyEvent(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        SpringOverScroller springOverScroller;
        if (this.mEnableDispatchEventWhileScrolling || (this.mEnableDispatchEventWhileOverScrolling && isOverScrolling())) {
            float velocityAlongScrollableDirection = getVelocityAlongScrollableDirection();
            if (motionEvent.getActionMasked() == 0 && this.mDispatchEventVelocityThreshold >= Math.abs(velocityAlongScrollableDirection)) {
                SpringOverScroller springOverScroller2 = this.mOverScroller;
                if (springOverScroller2 != null) {
                    int i = (springOverScroller2.getCurrVelocityX() > 0.0f ? 1 : (springOverScroller2.getCurrVelocityX() == 0.0f ? 0 : -1));
                }
                SpringOverScroller springOverScroller3 = this.mOverScroller;
                if (springOverScroller3 != null) {
                    springOverScroller3.abortAnimation();
                }
                stopNestedScroll();
            }
            if ((motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3) && (springOverScroller = this.mOverScroller) != null && springOverScroller.springBack(getScrollX(), getScrollY(), 0, getScrollRange(), 0, 0)) {
                postInvalidateOnAnimation();
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final void doScrollX(int i) {
        if (i != 0) {
            if (this.mSmoothScrollingEnabled) {
                smoothCOUIScrollBy(i);
            } else {
                scrollBy(i, 0);
            }
        }
    }

    @Override // android.widget.HorizontalScrollView
    public final boolean executeKeyEvent(KeyEvent keyEvent) {
        this.mTempRect.setEmpty();
        View childAt = getChildAt(0);
        if (childAt != null) {
            if (getWidth() < getPaddingRight() + getPaddingLeft() + childAt.getWidth()) {
                if (keyEvent.getAction() == 0) {
                    int keyCode = keyEvent.getKeyCode();
                    if (keyCode == 21) {
                        return !keyEvent.isAltPressed() ? arrowScroll(17) : fullScroll(17);
                    }
                    if (keyCode == 22) {
                        return !keyEvent.isAltPressed() ? arrowScroll(66) : fullScroll(66);
                    }
                    if (keyCode == 62) {
                        pageScroll(keyEvent.isShiftPressed() ? 17 : 66);
                        return false;
                    }
                }
                return false;
            }
        }
        if (isFocused()) {
            View viewFindFocus = findFocus();
            if (viewFindFocus == this) {
                viewFindFocus = null;
            }
            View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, 66);
            if (viewFindNextFocus != null && viewFindNextFocus != this && viewFindNextFocus.requestFocus(66)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View findFocusableViewInBounds(int r12, int r13, boolean r14) {
        /*
            r11 = this;
            r0 = 2
            java.util.ArrayList r11 = r11.getFocusables(r0)
            int r0 = r11.size()
            r1 = 0
            r2 = 0
            r3 = r2
            r4 = r3
        Ld:
            if (r3 >= r0) goto L53
            java.lang.Object r5 = r11.get(r3)
            android.view.View r5 = (android.view.View) r5
            int r6 = r5.getLeft()
            int r7 = r5.getRight()
            if (r12 >= r7) goto L50
            if (r6 >= r13) goto L50
            r8 = 1
            if (r12 >= r6) goto L28
            if (r7 >= r13) goto L28
            r9 = r8
            goto L29
        L28:
            r9 = r2
        L29:
            if (r1 != 0) goto L2e
            r1 = r5
            r4 = r9
            goto L50
        L2e:
            if (r14 == 0) goto L36
            int r10 = r1.getLeft()
            if (r6 < r10) goto L3e
        L36:
            if (r14 != 0) goto L40
            int r6 = r1.getRight()
            if (r7 <= r6) goto L40
        L3e:
            r6 = r8
            goto L41
        L40:
            r6 = r2
        L41:
            if (r4 == 0) goto L48
            if (r9 == 0) goto L50
            if (r6 == 0) goto L50
            goto L4f
        L48:
            if (r9 == 0) goto L4d
            r1 = r5
            r4 = r8
            goto L50
        L4d:
            if (r6 == 0) goto L50
        L4f:
            r1 = r5
        L50:
            int r3 = r3 + 1
            goto Ld
        L53:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.scrollview.COUIHorizontalScrollView.findFocusableViewInBounds(int, int, boolean):android.view.View");
    }

    @Override // android.widget.HorizontalScrollView
    public final void fling(int i) {
        this.mFlingVelocityX = i;
        if (getChildCount() > 0) {
            Math.max(0, (getChildAt(0).getRight() - getPaddingLeft()) - ((getWidth() - getPaddingRight()) - getPaddingLeft()));
            SpringOverScroller springOverScroller = this.mOverScroller;
            if (springOverScroller != null) {
                springOverScroller.fling(getScrollX(), getScrollY(), i, 0);
            }
            if (!this.mFlingStrictSpan) {
                this.mFlingStrictSpan = true;
            }
            boolean z = i > 0;
            View viewFindFocus = findFocus();
            SpringOverScroller springOverScroller2 = this.mOverScroller;
            int cOUIFinalX = springOverScroller2 != null ? springOverScroller2.getCOUIFinalX() : 0;
            int horizontalFadingEdgeLength = getHorizontalFadingEdgeLength() / 2;
            int i2 = cOUIFinalX + horizontalFadingEdgeLength;
            int width = (getWidth() + cOUIFinalX) - horizontalFadingEdgeLength;
            View viewFindFocusableViewInBounds = (viewFindFocus == null || viewFindFocus.getLeft() >= width || viewFindFocus.getRight() <= i2) ? findFocusableViewInBounds(i2, width, z) : viewFindFocus;
            if (viewFindFocusableViewInBounds == null) {
                viewFindFocusableViewInBounds = this;
            }
            if (viewFindFocusableViewInBounds != viewFindFocus) {
                viewFindFocusableViewInBounds.requestFocus(z ? 66 : 17);
            }
            postInvalidateOnAnimation();
        }
    }

    @Override // android.widget.HorizontalScrollView
    public final boolean fullScroll(int i) {
        boolean z = i == 66;
        int width = getWidth();
        Rect rect = this.mTempRect;
        rect.left = 0;
        rect.right = width;
        if (z && getChildCount() > 0) {
            this.mTempRect.right = getChildAt(0).getRight();
            Rect rect2 = this.mTempRect;
            rect2.left = rect2.right - width;
        }
        Rect rect3 = this.mTempRect;
        return scrollAndFocus(i, rect3.left, rect3.right);
    }

    public int getScrollableRange() {
        return (getWidth() - getPaddingLeft()) - getPaddingRight();
    }

    public final void initCOUIHorizontalScrollView(Context context) {
        if (this.mOverScroller == null) {
            SpringOverScroller springOverScroller = new SpringOverScroller(context);
            this.mSpringOverScroller = springOverScroller;
            springOverScroller.setSpringBackTensionMultiple(3.2f);
            this.mSpringOverScroller.setIsScrollView(true);
            this.mOverScroller = this.mSpringOverScroller;
            setEnableFlingSpeedIncrease(true);
        }
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.mTouchSlop = viewConfiguration.getScaledTouchSlop();
        this.mMinimumVelocity = viewConfiguration.getScaledMinimumFlingVelocity();
        this.mMaximumVelocity = viewConfiguration.getScaledMaximumFlingVelocity();
        int i = displayMetrics.widthPixels;
        this.mOverscrollDistance = i;
        this.mOverflingDistance = i;
        this.mScreenWidth = i;
        this.mHorizontalScrollFactor = viewConfiguration.getScaledHorizontalScrollFactor();
        setOverScrollMode(0);
    }

    public final void invalidateParentIfNeeded() {
        if (isHardwareAccelerated() && (getParent() instanceof View)) {
            ((View) getParent()).invalidate();
        }
    }

    @Override // android.widget.HorizontalScrollView
    public final boolean isFillViewport() {
        return this.mFillViewport;
    }

    public final boolean isOverScrolling() {
        return getScrollX() < 0 || getScrollX() > getScrollRange();
    }

    @Override // android.widget.HorizontalScrollView
    public final boolean isSmoothScrollingEnabled() {
        return this.mSmoothScrollingEnabled;
    }

    public final boolean isWithinDeltaOfScreen(int i, View view) {
        view.getDrawingRect(this.mTempRect);
        offsetDescendantRectToMyCoords(view, this.mTempRect);
        if (this.mTempRect.right + i >= getScrollX()) {
            return this.mTempRect.left - i <= getWidth() + getScrollX();
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.mFlingStrictSpan) {
            this.mFlingStrictSpan = false;
        }
        SpringOverScroller springOverScroller = this.mSpringOverScroller;
        if (springOverScroller != null) {
            springOverScroller.mCancelCallback = true;
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public final boolean onGenericMotionEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 8 && !this.mIsBeingDragged) {
            int iRound = Math.round((motionEvent.isFromSource(2) ? (motionEvent.getMetaState() & 1) != 0 ? -motionEvent.getAxisValue(9) : motionEvent.getAxisValue(10) : motionEvent.isFromSource(4194304) ? motionEvent.getAxisValue(26) : 0.0f) * this.mHorizontalScrollFactor);
            if (iRound != 0) {
                int scrollRange = getScrollRange();
                int scrollX = getScrollX();
                int i = iRound + scrollX;
                if (i < 0) {
                    scrollRange = 0;
                } else if (i <= scrollRange) {
                    scrollRange = i;
                }
                if (scrollRange != scrollX) {
                    super.scrollTo(scrollRange, getScrollY());
                    return true;
                }
            }
        }
        return super.onGenericMotionEvent(motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01ce  */
    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onInterceptTouchEvent(android.view.MotionEvent r10) {
        /*
            Method dump skipped, instructions count: 477
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.scrollview.COUIHorizontalScrollView.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.mFillViewport && View.MeasureSpec.getMode(i) != 0 && getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int paddingRight = getPaddingRight() + getPaddingLeft() + layoutParams.leftMargin + layoutParams.rightMargin;
            int paddingBottom = getPaddingBottom() + getPaddingTop() + layoutParams.topMargin + layoutParams.bottomMargin;
            int measuredWidth = getMeasuredWidth() - paddingRight;
            if (childAt.getMeasuredWidth() < measuredWidth) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), HorizontalScrollView.getChildMeasureSpec(i2, paddingBottom, layoutParams.height));
            }
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public final void onOverScrolled(int i, int i2, boolean z, boolean z2) {
        if (getScrollY() == i2 && getScrollX() == i) {
            return;
        }
        if ((i < 0 || i > getScrollRange()) && this.mFlingStrictSpan) {
            int scrollRange = i >= getScrollRange() ? getScrollRange() : 0;
            i = COUIPhysicalAnimationUtil.calcOverFlingDecelerateDist(scrollRange, i - scrollRange, this.mScreenWidth);
        }
        if (getOverScrollMode() == 2 || (getOverScrollMode() == 1 && getChildAt(0).getWidth() <= getScrollableRange())) {
            i = Math.min(Math.max(i, 0), getScrollRange());
        }
        if (getScrollX() >= 0 && i < 0 && this.mFlingStrictSpan) {
            if (this.mEnableVibrator) {
                performHapticFeedback(307);
            }
            SpringOverScroller springOverScroller = this.mSpringOverScroller;
            if (springOverScroller != null) {
                springOverScroller.notifyHorizontalEdgeReached(i, 0, this.mOverflingDistance);
            }
        }
        if (getScrollX() <= getScrollRange() && i > getScrollRange() && this.mFlingStrictSpan) {
            if (this.mEnableVibrator) {
                performHapticFeedback(307);
            }
            SpringOverScroller springOverScroller2 = this.mSpringOverScroller;
            if (springOverScroller2 != null) {
                springOverScroller2.notifyHorizontalEdgeReached(i, getScrollRange(), this.mOverflingDistance);
            }
        }
        if (this.mIsColorDevice == null) {
            this.mIsColorDevice = Boolean.valueOf(COUIVersionUtil.getOSVersionCode() != 0);
        }
        if (this.mIsColorDevice.booleanValue()) {
            ViewNative.setScrollX(i, this);
            ViewNative.setScrollY(i2, this);
        } else {
            super.scrollTo(i, i2);
        }
        invalidateParentIfNeeded();
        awakenScrollBars();
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public final boolean onRequestFocusInDescendants(int i, Rect rect) {
        if (i == 2) {
            i = 66;
        } else if (i == 1) {
            i = 17;
        }
        View viewFindNextFocus = rect == null ? FocusFinder.getInstance().findNextFocus(this, null, i) : FocusFinder.getInstance().findNextFocusFromRect(this, rect, i);
        if (viewFindNextFocus != null && isWithinDeltaOfScreen(0, viewFindNextFocus)) {
            return viewFindNextFocus.requestFocus(i, rect);
        }
        return false;
    }

    public final void onSecondaryPointerUp(MotionEvent motionEvent) {
        int action = (motionEvent.getAction() & 65280) >> 8;
        if (motionEvent.getPointerId(action) == this.mActivePointerId) {
            int i = action == 0 ? 1 : 0;
            int x = (int) motionEvent.getX(i);
            this.mLastMotionX = x;
            this.mInitialTouchX = x;
            this.mInitialTouchY = (int) motionEvent.getY(i);
            this.mActivePointerId = motionEvent.getPointerId(i);
            VelocityTracker velocityTracker = this.mVelocityTracker;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        int i5 = getContext().getResources().getDisplayMetrics().widthPixels;
        this.mOverscrollDistance = i5;
        this.mOverflingDistance = i5;
        this.mScreenWidth = i5;
        View viewFindFocus = findFocus();
        if (viewFindFocus == null || this == viewFindFocus || !isWithinDeltaOfScreen(getRight() - getLeft(), viewFindFocus)) {
            return;
        }
        viewFindFocus.getDrawingRect(this.mTempRect);
        offsetDescendantRectToMyCoords(viewFindFocus, this.mTempRect);
        doScrollX(computeScrollDeltaToGetChildRectOnScreen(this.mTempRect));
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        ViewParent parent;
        if (this.mVelocityTracker == null) {
            this.mVelocityTracker = VelocityTracker.obtain();
        }
        this.mVelocityTracker.addMovement(motionEvent);
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            if (getChildCount() == 0) {
                return false;
            }
            SpringOverScroller springOverScroller = this.mOverScroller;
            if (springOverScroller != null && !springOverScroller.isCOUIFinished() && (parent = getParent()) != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
            SpringOverScroller springOverScroller2 = this.mOverScroller;
            if (springOverScroller2 != null && !springOverScroller2.isCOUIFinished()) {
                this.mOverScroller.getCurrVelocityX();
                this.mOverScroller.abortAnimation();
                if (this.mFlingStrictSpan) {
                    this.mFlingStrictSpan = false;
                }
            }
            int x = (int) motionEvent.getX();
            this.mLastMotionX = x;
            this.mInitialTouchX = x;
            this.mInitialTouchY = (int) motionEvent.getY();
            this.mActivePointerId = motionEvent.getPointerId(0);
            return true;
        }
        if (action == 1) {
            boolean zIsOverScrolling = isOverScrolling();
            boolean z = this.mItemClickableWhileSlowScrolling && this.mIsTouchDownWhileSlowScrolling;
            boolean z2 = this.mItemClickableWhileOverScrolling && this.mIsTouchDownWhileOverScrolling && zIsOverScrolling;
            if (z || z2) {
                int x2 = (int) (motionEvent.getX() - this.mInitialTouchX);
                int iSqrt = (int) Math.sqrt(x2 * x2);
                if (System.currentTimeMillis() - this.mTouchTime < 100 && iSqrt < 10) {
                    Rect rect = new Rect();
                    for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
                        View childAt = getChildAt(childCount);
                        if (childAt.getVisibility() == 0 || childAt.getAnimation() != null) {
                            childAt.getHitRect(rect);
                            boolean zContains = rect.contains(getScrollX() + ((int) motionEvent.getX()), getScrollY() + ((int) motionEvent.getY()));
                            MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                            motionEventObtain.offsetLocation(getScrollX() - childAt.getLeft(), getScrollY() - childAt.getTop());
                            if (zContains) {
                                int[] iArr = {0, 1};
                                boolean zDispatchTouchEvent = true;
                                for (int i = 0; i < 2; i++) {
                                    motionEventObtain.setAction(iArr[i]);
                                    zDispatchTouchEvent &= childAt.dispatchTouchEvent(motionEventObtain);
                                }
                            }
                            motionEventObtain.recycle();
                        }
                    }
                }
            }
            if (this.mIsBeingDragged) {
                if (this.mVelocityTracker == null) {
                    this.mVelocityTracker = VelocityTracker.obtain();
                }
                VelocityTracker velocityTracker = this.mVelocityTracker;
                velocityTracker.computeCurrentVelocity(1000, this.mMaximumVelocity);
                int xVelocity = (int) velocityTracker.getXVelocity(this.mActivePointerId);
                if (Math.abs(xVelocity) <= this.mMinimumVelocity) {
                    SpringOverScroller springOverScroller3 = this.mOverScroller;
                    if (springOverScroller3 != null && springOverScroller3.springBack(getScrollX(), getScrollY(), 0, getScrollRange(), 0, 0)) {
                        postInvalidateOnAnimation();
                    }
                } else if (getScrollX() < 0) {
                    if (xVelocity > -1500) {
                        SpringOverScroller springOverScroller4 = this.mOverScroller;
                        if (springOverScroller4 != null) {
                            springOverScroller4.setCurrVelocityX(-xVelocity);
                        }
                        SpringOverScroller springOverScroller5 = this.mOverScroller;
                        if (springOverScroller5 != null && springOverScroller5.springBack(getScrollX(), getScrollY(), 0, getScrollRange(), 0, 0)) {
                            postInvalidateOnAnimation();
                        }
                    } else {
                        fling(-xVelocity);
                    }
                } else if (getScrollX() > getScrollRange()) {
                    if (xVelocity < 1500) {
                        SpringOverScroller springOverScroller6 = this.mOverScroller;
                        if (springOverScroller6 != null) {
                            springOverScroller6.setCurrVelocityX(-xVelocity);
                        }
                        SpringOverScroller springOverScroller7 = this.mOverScroller;
                        if (springOverScroller7 != null && springOverScroller7.springBack(getScrollX(), getScrollY(), 0, getScrollRange(), 0, 0)) {
                            postInvalidateOnAnimation();
                        }
                    } else {
                        fling(-xVelocity);
                    }
                } else if (getScrollX() > 0 && getScrollX() < getScrollRange()) {
                    fling(-xVelocity);
                }
                if ((getScrollX() < 0 || getScrollX() > getScrollRange()) && this.mEnableVibrator) {
                    performHapticFeedback(307);
                }
                this.mActivePointerId = -1;
                this.mIsBeingDragged = false;
                VelocityTracker velocityTracker2 = this.mVelocityTracker;
                if (velocityTracker2 != null) {
                    velocityTracker2.recycle();
                    this.mVelocityTracker = null;
                    return true;
                }
            } else {
                SpringOverScroller springOverScroller8 = this.mOverScroller;
                if (springOverScroller8 != null && springOverScroller8.springBack(getScrollX(), getScrollY(), 0, getScrollRange(), 0, 0)) {
                    postInvalidateOnAnimation();
                }
            }
        } else if (action == 2) {
            SpringOverScroller springOverScroller9 = this.mOverScroller;
            if (springOverScroller9 != null && this.mEnableOptimizedScroll) {
                springOverScroller9.triggerCallback();
            }
            int iFindPointerIndex = motionEvent.findPointerIndex(this.mActivePointerId);
            if (iFindPointerIndex == -1) {
                Log.e("COUIHorScrollView", "Invalid pointerId=" + this.mActivePointerId + " in onTouchEvent");
                return true;
            }
            int x3 = (int) motionEvent.getX(iFindPointerIndex);
            int iCalcRealOverScrollDist = this.mLastMotionX - x3;
            if (!this.mIsBeingDragged && Math.abs(iCalcRealOverScrollDist) > this.mTouchSlop) {
                ViewParent parent2 = getParent();
                if (parent2 != null) {
                    parent2.requestDisallowInterceptTouchEvent(true);
                }
                this.mIsBeingDragged = true;
                int i2 = this.mTouchSlop;
                iCalcRealOverScrollDist = iCalcRealOverScrollDist > 0 ? iCalcRealOverScrollDist - i2 : iCalcRealOverScrollDist + i2;
            }
            if (this.mIsBeingDragged) {
                this.mLastMotionX = x3;
                int scrollRange = getScrollRange();
                if (getScrollX() < 0) {
                    iCalcRealOverScrollDist = COUIPhysicalAnimationUtil.calcRealOverScrollDist(iCalcRealOverScrollDist, getScrollX(), this.mOverscrollDistance);
                } else if (getScrollX() > getScrollRange()) {
                    iCalcRealOverScrollDist = COUIPhysicalAnimationUtil.calcRealOverScrollDist(iCalcRealOverScrollDist, getScrollX() - getScrollRange(), this.mOverscrollDistance);
                }
                overScrollBy(iCalcRealOverScrollDist, 0, getScrollX(), 0, scrollRange, 0, this.mOverscrollDistance, 0, true);
                return true;
            }
        } else if (action != 3) {
            if (action == 6) {
                onSecondaryPointerUp(motionEvent);
                return true;
            }
        } else if (this.mIsBeingDragged && getChildCount() > 0) {
            SpringOverScroller springOverScroller10 = this.mOverScroller;
            if (springOverScroller10 != null && springOverScroller10.springBack(getScrollX(), getScrollY(), 0, getScrollRange(), 0, 0)) {
                postInvalidateOnAnimation();
            }
            this.mActivePointerId = -1;
            this.mIsBeingDragged = false;
            VelocityTracker velocityTracker3 = this.mVelocityTracker;
            if (velocityTracker3 != null) {
                velocityTracker3.recycle();
                this.mVelocityTracker = null;
                return true;
            }
        }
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

    @Override // android.view.View
    public final boolean overScrollBy(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z) {
        onOverScrolled(i3 + i, i4 + i2, false, false);
        return false;
    }

    @Override // android.widget.HorizontalScrollView
    public final boolean pageScroll(int i) {
        boolean z = i == 66;
        int width = getWidth();
        Rect rect = this.mTempRect;
        if (z) {
            rect.left = getScrollX() + width;
            if (getChildCount() > 0) {
                View childAt = getChildAt(0);
                if (this.mTempRect.left + width > childAt.getRight()) {
                    this.mTempRect.left = childAt.getRight() - width;
                }
            }
        } else {
            rect.left = getScrollX() - width;
            Rect rect2 = this.mTempRect;
            if (rect2.left < 0) {
                rect2.left = 0;
            }
        }
        Rect rect3 = this.mTempRect;
        int i2 = rect3.left;
        int i3 = width + i2;
        rect3.right = i3;
        return scrollAndFocus(i, i2, i3);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup, android.view.ViewParent
    public final void requestChildFocus(View view, View view2) {
        if (view2 != null && view2.getRevealOnFocusHint() && !this.mIsLayoutDirty) {
            view2.getDrawingRect(this.mTempRect);
            offsetDescendantRectToMyCoords(view2, this.mTempRect);
            int iComputeScrollDeltaToGetChildRectOnScreen = computeScrollDeltaToGetChildRectOnScreen(this.mTempRect);
            if (iComputeScrollDeltaToGetChildRectOnScreen != 0) {
                scrollBy(iComputeScrollDeltaToGetChildRectOnScreen, 0);
            }
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        rect.offset(view.getLeft() - view.getScrollX(), view.getTop() - view.getScrollY());
        int iComputeScrollDeltaToGetChildRectOnScreen = computeScrollDeltaToGetChildRectOnScreen(rect);
        boolean z2 = iComputeScrollDeltaToGetChildRectOnScreen != 0;
        if (z2) {
            if (z) {
                scrollBy(iComputeScrollDeltaToGetChildRectOnScreen, 0);
                return z2;
            }
            smoothCOUIScrollBy(iComputeScrollDeltaToGetChildRectOnScreen);
        }
        return z2;
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        VelocityTracker velocityTracker;
        if (z && (velocityTracker = this.mVelocityTracker) != null) {
            velocityTracker.recycle();
            this.mVelocityTracker = null;
        }
        super.requestDisallowInterceptTouchEvent(z);
    }

    @Override // android.widget.HorizontalScrollView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        this.mIsLayoutDirty = true;
        super.requestLayout();
    }

    public final boolean scrollAndFocus(int i, int i2, int i3) {
        int width = getWidth();
        int scrollX = getScrollX();
        int i4 = width + scrollX;
        boolean z = false;
        boolean z2 = i == 17;
        View viewFindFocusableViewInBounds = findFocusableViewInBounds(i2, i3, z2);
        if (viewFindFocusableViewInBounds == null) {
            viewFindFocusableViewInBounds = this;
        }
        if (i2 < scrollX || i3 > i4) {
            doScrollX(z2 ? i2 - scrollX : i3 - i4);
            z = true;
        }
        if (viewFindFocusableViewInBounds != findFocus()) {
            viewFindFocusableViewInBounds.requestFocus(i);
        }
        return z;
    }

    public void setAvoidAccidentalTouch(boolean z) {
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
        Math.max(f, 0.0f);
    }

    @Override // android.widget.HorizontalScrollView
    public void setFillViewport(boolean z) {
        if (z != this.mFillViewport) {
            this.mFillViewport = z;
            requestLayout();
        }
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

    @Override // android.widget.HorizontalScrollView
    public void setSmoothScrollingEnabled(boolean z) {
        this.mSmoothScrollingEnabled = z;
    }

    public void setSpringOverScrollerDebug(boolean z) {
        SpringOverScroller springOverScroller = this.mSpringOverScroller;
        if (springOverScroller != null) {
            springOverScroller.setDebug(z);
        }
    }

    public final void smoothCOUIScrollBy(int i) {
        if (getChildCount() == 0) {
            return;
        }
        if (AnimationUtils.currentAnimationTimeMillis() - this.mLastScroll > 250) {
            int iMax = Math.max(0, getChildAt(0).getWidth() - ((getWidth() - getPaddingRight()) - getPaddingLeft()));
            int scrollX = getScrollX();
            int iMax2 = Math.max(0, Math.min(i + scrollX, iMax)) - scrollX;
            SpringOverScroller springOverScroller = this.mOverScroller;
            if (springOverScroller != null) {
                springOverScroller.startScroll(scrollX, getScrollY(), iMax2, 0);
            }
            postInvalidateOnAnimation();
        } else {
            SpringOverScroller springOverScroller2 = this.mOverScroller;
            if (springOverScroller2 != null && !springOverScroller2.isCOUIFinished()) {
                this.mOverScroller.getCurrVelocityX();
                this.mOverScroller.abortAnimation();
                if (this.mFlingStrictSpan) {
                    this.mFlingStrictSpan = false;
                }
            }
            scrollBy(i, 0);
        }
        this.mLastScroll = AnimationUtils.currentAnimationTimeMillis();
    }

    public COUIHorizontalScrollView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public COUIHorizontalScrollView(Context context) {
        this(context, null);
    }

    public COUIHorizontalScrollView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.mScreenWidth = 0;
        this.mTempRect = new Rect();
        this.mOverScroller = null;
        this.mSpringOverScroller = null;
        this.mIsLayoutDirty = true;
        this.mIsBeingDragged = false;
        this.mSmoothScrollingEnabled = true;
        this.mActivePointerId = -1;
        this.mItemClickableWhileSlowScrolling = true;
        this.mItemClickableWhileOverScrolling = true;
        this.mEnableDispatchEventWhileScrolling = false;
        this.mEnableDispatchEventWhileOverScrolling = false;
        this.mDispatchEventVelocityThreshold = 2500;
        this.mEventFilterAngle = 20.0f;
        this.mFlingStrictSpan = false;
        this.mEnableOptimizedScroll = true;
        this.mEnableVibrator = true;
        this.mIsColorDevice = null;
        initCOUIHorizontalScrollView(context);
    }
}
