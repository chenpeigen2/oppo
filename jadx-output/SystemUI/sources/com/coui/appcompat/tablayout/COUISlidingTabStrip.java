package com.coui.appcompat.tablayout;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.graphics.Paint;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import com.coui.appcompat.animation.COUIEaseInterpolator;
import com.coui.appcompat.grid.COUIResponsiveUtils;
import com.coui.appcompat.uiutil.UIUtil;
import java.lang.invoke.VarHandle;
import java.util.WeakHashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class COUISlidingTabStrip extends LinearLayout {
    public Paint mBottomDividerPaint;
    public COUITabLayout mCOUITabLayout;
    public int mContentMinWidth;
    public int mHorizontalLargeMargin;
    public int mHorizontalMediumMargin;
    public int mHorizontalSmallMargin;
    public int mIndicatorAnimTime;
    public ValueAnimator mIndicatorAnimator;
    public int mIndicatorBackgroundHeight;
    public int mIndicatorBackgroundPaddingLeft;
    public int mIndicatorBackgroundPaddingRight;
    public Paint mIndicatorBackgroundPaint;
    public int mIndicatorLeft;
    public int mIndicatorRight;
    public float mIndicatorWidthRatio;
    public float mLastOffset;
    public int mLastPosition;
    public float mLastSelectionOffset;
    public int mSelectedIndicatorHeight;
    public Paint mSelectedIndicatorPaint;
    public int mSelectedPosition;
    public float mSelectionOffset;
    public int mTabMediumSpacing;
    public int mTabSmallSpacing;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coui.appcompat.tablayout.COUISlidingTabStrip$1, reason: invalid class name */
    public final class AnonymousClass1 implements ValueAnimator.AnimatorUpdateListener {
        public /* synthetic */ COUISlidingTabStrip this$0;
        public /* synthetic */ int val$curStartColor;
        public /* synthetic */ COUITabView val$curTabView;
        public /* synthetic */ ArgbEvaluator val$evaluator;
        public /* synthetic */ int val$leftDiff;
        public /* synthetic */ int val$nextStartColor;
        public /* synthetic */ TextView val$nextView;
        public /* synthetic */ int val$startLeft;
        public /* synthetic */ int val$startRight;
        public /* synthetic */ int val$targetLeft;
        public /* synthetic */ int val$targetRight;
        public /* synthetic */ int val$widthDiff;

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            int i;
            int i2;
            float animatedFraction = valueAnimator.getAnimatedFraction();
            this.val$nextView.setTextColor(((Integer) this.val$evaluator.evaluate(animatedFraction, Integer.valueOf(this.val$nextStartColor), Integer.valueOf(this.this$0.mCOUITabLayout.mSelectedTextColor))).intValue());
            COUITabView cOUITabView = this.val$curTabView;
            if (cOUITabView != null && cOUITabView.getTextView() != null) {
                this.val$curTabView.getTextView().setTextColor(((Integer) this.val$evaluator.evaluate(animatedFraction, Integer.valueOf(this.val$curStartColor), Integer.valueOf(this.this$0.mCOUITabLayout.mNormalTextColor))).intValue());
            }
            COUISlidingTabStrip cOUISlidingTabStrip = this.this$0;
            if (cOUISlidingTabStrip.mLastOffset == 0.0f) {
                cOUISlidingTabStrip.mLastOffset = animatedFraction;
            }
            if (animatedFraction - cOUISlidingTabStrip.mLastOffset > 0.0f) {
                int i3 = this.val$startRight;
                i = (int) ((this.val$widthDiff * animatedFraction) + (i3 - r2));
                i2 = (int) ((this.val$leftDiff * animatedFraction) + this.val$startLeft);
            } else {
                int i4 = this.val$targetRight;
                float f = 1.0f - animatedFraction;
                i = (int) ((i4 - r2) - (this.val$widthDiff * f));
                i2 = (int) (this.val$targetLeft - (this.val$leftDiff * f));
            }
            cOUISlidingTabStrip.setIndicatorPosition(i2, i + i2);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coui.appcompat.tablayout.COUISlidingTabStrip$3, reason: invalid class name */
    public final class AnonymousClass3 implements ValueAnimator.AnimatorUpdateListener {
        public /* synthetic */ COUISlidingTabStrip this$0;
        public /* synthetic */ int val$startLeft;
        public /* synthetic */ int val$startRight;
        public /* synthetic */ int val$targetLeft;
        public /* synthetic */ int val$targetRight;

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            float animatedFraction = valueAnimator.getAnimatedFraction();
            COUISlidingTabStrip cOUISlidingTabStrip = this.this$0;
            int i = this.val$startLeft;
            int i2 = this.val$targetLeft;
            FastOutSlowInInterpolator fastOutSlowInInterpolator = COUIAnimationUtils.FAST_OUT_SLOW_IN_INTERPOLATOR;
            cOUISlidingTabStrip.setIndicatorPosition(Math.round((i2 - i) * animatedFraction) + i, Math.round(animatedFraction * (this.val$targetRight - r1)) + this.val$startRight);
        }
    }

    public static void setMargin(View view, int i, int i2, int i3) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view.getLayoutParams();
        layoutParams.width = i3 + i2 + i;
        view.setPaddingRelative(i, view.getPaddingTop(), i2, view.getPaddingBottom());
        view.measure(View.MeasureSpec.makeMeasureSpec(layoutParams.width, 1073741824), View.MeasureSpec.makeMeasureSpec(view.getMeasuredHeight(), 1073741824));
    }

    public final void animateIndicatorToPosition(final int i, int i2) {
        boolean z;
        int i3;
        int i4;
        ValueAnimator valueAnimator = this.mIndicatorAnimator;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            z = false;
        } else {
            int i5 = this.mLastPosition;
            ValueAnimator valueAnimator2 = this.mIndicatorAnimator;
            if (i != i5) {
                valueAnimator2.end();
                z = false;
            } else {
                valueAnimator2.cancel();
                z = true;
            }
        }
        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
        boolean z2 = getLayoutDirection() == 1;
        View childAt = getChildAt(i);
        if (childAt == null) {
            updateIndicatorPosition();
            return;
        }
        final COUITabView cOUITabView = (COUITabView) childAt;
        final COUITabView cOUITabView2 = (COUITabView) getChildAt(this.mCOUITabLayout.getSelectedTabPosition());
        if (cOUITabView.getTextView() == null || cOUITabView.mCustomView != null) {
            int indicatorLeft = getIndicatorLeft(cOUITabView.mCustomView.getLeft() + cOUITabView.getLeft());
            int indicatorRight = getIndicatorRight(cOUITabView.mCustomView.getRight() + cOUITabView.getLeft());
            if (Math.abs(i - this.mSelectedPosition) <= 1) {
                i3 = this.mIndicatorLeft;
                i4 = this.mIndicatorRight;
            } else {
                int iRound = Math.round(getResources().getDisplayMetrics().density * 24.0f);
                i3 = (i >= this.mSelectedPosition ? !z2 : z2) ? indicatorLeft - iRound : iRound + indicatorRight;
                i4 = i3;
            }
            if (i3 != indicatorLeft || i4 != indicatorRight) {
                ValueAnimator valueAnimator3 = new ValueAnimator();
                this.mIndicatorAnimator = valueAnimator3;
                valueAnimator3.setInterpolator(COUIAnimationUtils.FAST_OUT_SLOW_IN_INTERPOLATOR);
                valueAnimator3.setDuration(i2);
                valueAnimator3.setFloatValues(0.0f, 1.0f);
                AnonymousClass3 anonymousClass3 = new AnonymousClass3();
                anonymousClass3.this$0 = this;
                anonymousClass3.val$startLeft = i3;
                anonymousClass3.val$targetLeft = indicatorLeft;
                anonymousClass3.val$startRight = i4;
                anonymousClass3.val$targetRight = indicatorRight;
                VarHandle.storeStoreFence();
                valueAnimator3.addUpdateListener(anonymousClass3);
                valueAnimator3.addListener(new AnimatorListenerAdapter() { // from class: com.coui.appcompat.tablayout.COUISlidingTabStrip.4
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        COUISlidingTabStrip cOUISlidingTabStrip = COUISlidingTabStrip.this;
                        cOUISlidingTabStrip.mSelectedPosition = i;
                        cOUISlidingTabStrip.mSelectionOffset = 0.0f;
                        if (cOUITabView.getTextView() != null) {
                            cOUITabView.getTextView().setTextColor(COUISlidingTabStrip.this.mCOUITabLayout.mSelectedTextColor);
                        }
                        if (cOUITabView2.getTextView() != null) {
                            cOUITabView2.getTextView().setTextColor(COUISlidingTabStrip.this.mCOUITabLayout.mNormalTextColor);
                        }
                    }
                });
                valueAnimator3.start();
            }
        } else {
            TextView textView = cOUITabView.getTextView();
            int i6 = this.mIndicatorLeft;
            int i7 = this.mIndicatorRight;
            int indicatorPadding = this.mCOUITabLayout.getIndicatorPadding();
            int indicatorLeft2 = getIndicatorLeft((textView.getLeft() + cOUITabView.getLeft()) - indicatorPadding);
            int indicatorRight2 = getIndicatorRight(textView.getRight() + cOUITabView.getLeft() + indicatorPadding);
            int i8 = (indicatorRight2 - indicatorLeft2) - (i7 - i6);
            int i9 = indicatorLeft2 - i6;
            COUITabLayout cOUITabLayout = this.mCOUITabLayout;
            int i10 = this.mSelectedPosition;
            cOUITabLayout.getClass();
            int iMin = Math.min(300, (Math.abs(i - i10) * 50) + 150);
            int i11 = this.mIndicatorAnimTime;
            if (i11 != -1) {
                iMin = i11;
            }
            ValueAnimator valueAnimator4 = new ValueAnimator();
            this.mIndicatorAnimator = valueAnimator4;
            valueAnimator4.setDuration(iMin);
            valueAnimator4.setInterpolator(new COUIEaseInterpolator());
            valueAnimator4.setIntValues(0, 1);
            ArgbEvaluator argbEvaluator = new ArgbEvaluator();
            int currentTextColor = z ? textView.getCurrentTextColor() : this.mCOUITabLayout.mNormalTextColor;
            int currentTextColor2 = z ? cOUITabView2.getTextView().getCurrentTextColor() : this.mCOUITabLayout.mSelectedTextColor;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = this;
            anonymousClass1.val$nextView = textView;
            anonymousClass1.val$evaluator = argbEvaluator;
            anonymousClass1.val$nextStartColor = currentTextColor;
            anonymousClass1.val$curTabView = cOUITabView2;
            anonymousClass1.val$curStartColor = currentTextColor2;
            anonymousClass1.val$startRight = i7;
            anonymousClass1.val$startLeft = i6;
            anonymousClass1.val$widthDiff = i8;
            anonymousClass1.val$leftDiff = i9;
            anonymousClass1.val$targetRight = indicatorRight2;
            anonymousClass1.val$targetLeft = indicatorLeft2;
            VarHandle.storeStoreFence();
            valueAnimator4.addUpdateListener(anonymousClass1);
            valueAnimator4.addListener(new AnimatorListenerAdapter() { // from class: com.coui.appcompat.tablayout.COUISlidingTabStrip.2
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    COUISlidingTabStrip cOUISlidingTabStrip = COUISlidingTabStrip.this;
                    cOUISlidingTabStrip.mSelectedPosition = i;
                    cOUISlidingTabStrip.mSelectionOffset = 0.0f;
                    cOUISlidingTabStrip.updateIndicatorPosition();
                    COUITabLayout cOUITabLayout2 = COUISlidingTabStrip.this.mCOUITabLayout;
                    int childCount = cOUITabLayout2.mTabStrip.getChildCount();
                    for (int i12 = 0; i12 < childCount; i12++) {
                        View childAt2 = cOUITabLayout2.mTabStrip.getChildAt(i12);
                        if (childAt2 instanceof COUITabView) {
                            ((COUITabView) childAt2).getTextView().setTextColor(cOUITabLayout2.mTabTextColors);
                        }
                    }
                }
            });
            valueAnimator4.start();
        }
        this.mLastPosition = this.mCOUITabLayout.getSelectedTabPosition();
    }

    public Paint getBottomDividerPaint() {
        return this.mBottomDividerPaint;
    }

    public int getIndicatorAnimTime() {
        return this.mIndicatorAnimTime;
    }

    public int getIndicatorBackgroundHeight() {
        return this.mIndicatorBackgroundHeight;
    }

    public int getIndicatorBackgroundPaddingLeft() {
        return this.mIndicatorBackgroundPaddingLeft;
    }

    public int getIndicatorBackgroundPaddingRight() {
        return this.mIndicatorBackgroundPaddingRight;
    }

    public Paint getIndicatorBackgroundPaint() {
        return this.mIndicatorBackgroundPaint;
    }

    public final int getIndicatorLeft(int i) {
        int width = ((this.mCOUITabLayout.getWidth() - this.mCOUITabLayout.getPaddingLeft()) - this.mCOUITabLayout.getPaddingRight()) - getWidth();
        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
        return (getLayoutDirection() != 1 || width <= 0) ? i : i + width;
    }

    public float getIndicatorPosition() {
        return this.mSelectedPosition + this.mSelectionOffset;
    }

    public final int getIndicatorRight(int i) {
        int width = ((this.mCOUITabLayout.getWidth() - this.mCOUITabLayout.getPaddingLeft()) - this.mCOUITabLayout.getPaddingRight()) - getWidth();
        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
        return (getLayoutDirection() != 1 || width <= 0) ? i : i + width;
    }

    public float getIndicatorWidthRatio() {
        return this.mIndicatorWidthRatio;
    }

    public Paint getSelectedIndicatorPaint() {
        return this.mSelectedIndicatorPaint;
    }

    public final void measureChildWithRedDot(COUITabView cOUITabView, int i, int i2) {
        if (cOUITabView.getTextView() != null) {
            cOUITabView.getTextView().getLayoutParams().width = -2;
        }
        if (cOUITabView.getTextView() == null || cOUITabView.getHintRedDot() == null || cOUITabView.getHintRedDot().getVisibility() == 8) {
            cOUITabView.measure(i, i2);
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) cOUITabView.getHintRedDot().getLayoutParams();
        layoutParams.gravity = 48;
        if (cOUITabView.getHintRedDot().getPointMode() == 0) {
            layoutParams.leftMargin = 0;
            layoutParams.rightMargin = 0;
            cOUITabView.measure(i, i2);
            return;
        }
        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
        boolean z = getLayoutDirection() == 1;
        COUITabLayout cOUITabLayout = this.mCOUITabLayout;
        if (z) {
            layoutParams.rightMargin = cOUITabLayout.mDotHorizontalOffset;
        } else {
            layoutParams.leftMargin = cOUITabLayout.mDotHorizontalOffset;
        }
        int pointMode = cOUITabView.getHintRedDot().getPointMode();
        COUITabLayout cOUITabLayout2 = this.mCOUITabLayout;
        if (pointMode == 2) {
            layoutParams.topMargin = cOUITabLayout2.mDotVerticalOffsetFromNumberRed;
        } else {
            layoutParams.topMargin = cOUITabLayout2.mDotVerticalOffsetFromOnlyRed;
        }
        cOUITabView.measure(View.MeasureSpec.makeMeasureSpec(0, 0), i2);
        if (cOUITabView.getMeasuredWidth() > this.mCOUITabLayout.mRequestedTabMaxWidth) {
            cOUITabView.getTextView().getLayoutParams().width = layoutParams.getMarginEnd() + ((this.mCOUITabLayout.mRequestedTabMaxWidth - cOUITabView.getHintRedDot().getMeasuredWidth()) - layoutParams.getMarginStart());
            cOUITabView.measure(i, i2);
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.mCOUITabLayout.mIsUpdateindicatorposition) {
            updateIndicatorPosition();
        }
        if (this.mCOUITabLayout.mTabAlreadyMeasure) {
            return;
        }
        ValueAnimator valueAnimator = this.mIndicatorAnimator;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.mIndicatorAnimator.cancel();
            animateIndicatorToPosition(this.mSelectedPosition, Math.round((1.0f - this.mIndicatorAnimator.getAnimatedFraction()) * this.mIndicatorAnimator.getDuration()));
        }
        COUITabLayout cOUITabLayout = this.mCOUITabLayout;
        cOUITabLayout.mTabAlreadyMeasure = true;
        cOUITabLayout.setScrollPosition(0.0f, this.mSelectedPosition, true, true);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int iMax;
        int i3;
        if (View.MeasureSpec.getMode(i) == 0) {
            return;
        }
        int size = View.MeasureSpec.getSize(i);
        int childCount = getChildCount();
        if (childCount == 0) {
            super.onMeasure(i, i2);
            return;
        }
        int tabMinMargin = this.mCOUITabLayout.getTabMinMargin();
        if (tabMinMargin == -1) {
            int measuredWidth = ((COUITabLayout) getParent()).getMeasuredWidth();
            tabMinMargin = COUIResponsiveUtils.isLargeScreen(getContext(), measuredWidth, UIUtil.getScreenHeightMetrics(getContext())) ? this.mHorizontalLargeMargin : COUIResponsiveUtils.isMediumScreen(getContext(), measuredWidth, UIUtil.getScreenHeightMetrics(getContext())) ? this.mHorizontalMediumMargin : this.mHorizontalSmallMargin;
        }
        int tabMinDivider = this.mCOUITabLayout.getTabMinDivider();
        if (tabMinDivider == -1) {
            int measuredWidth2 = ((COUITabLayout) getParent()).getMeasuredWidth();
            int measuredHeight = ((COUITabLayout) getParent()).getMeasuredHeight();
            tabMinDivider = (COUIResponsiveUtils.isMediumScreen(getContext(), measuredWidth2, measuredHeight) || COUIResponsiveUtils.isLargeScreen(getContext(), measuredWidth2, measuredHeight)) ? this.mTabMediumSpacing : this.mTabSmallSpacing;
        }
        int tabMode = this.mCOUITabLayout.getTabMode();
        COUITabLayout cOUITabLayout = this.mCOUITabLayout;
        if (tabMode == 1) {
            this.mIndicatorWidthRatio = cOUITabLayout.getDefaultIndicatoRatio();
            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.mCOUITabLayout.mRequestedTabMaxWidth, Integer.MIN_VALUE);
            int measuredWidth3 = 0;
            for (int i4 = 0; i4 < childCount; i4++) {
                COUITabView cOUITabView = (COUITabView) getChildAt(i4);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) cOUITabView.getLayoutParams();
                int paddingTop = cOUITabView.getPaddingTop();
                int paddingBottom = cOUITabView.getPaddingBottom();
                WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
                cOUITabView.setPaddingRelative(0, paddingTop, 0, paddingBottom);
                layoutParams.setMarginStart(0);
                layoutParams.setMarginEnd(0);
                measureChildWithRedDot(cOUITabView, iMakeMeasureSpec, i2);
                measuredWidth3 += cOUITabView.getMeasuredWidth();
            }
            int i5 = ((childCount - 1) * tabMinDivider) + (tabMinMargin * 2) + measuredWidth3;
            if (i5 <= this.mContentMinWidth) {
                int childCount2 = getChildCount();
                int i6 = this.mContentMinWidth;
                if (size >= i6) {
                    iMax = Math.max((i6 - measuredWidth3) / (childCount2 + 1), tabMinDivider);
                    i3 = ((size - this.mContentMinWidth) + iMax) / 2;
                } else {
                    iMax = Math.max((size - measuredWidth3) / (childCount2 + 1), tabMinDivider);
                    i3 = iMax / 2;
                }
                int i7 = iMax / 2;
                setLayoutPadding(i3, i3);
                for (int i8 = 0; i8 < childCount2; i8++) {
                    View childAt = getChildAt(i8);
                    setMargin(childAt, i7, i7, childAt.getMeasuredWidth());
                }
            } else if (i5 <= size) {
                int childCount3 = getChildCount();
                int i9 = ((size - measuredWidth3) - (tabMinDivider * childCount3)) / 2;
                int i10 = tabMinDivider / 2;
                setLayoutPadding(i9, i9);
                for (int i11 = 0; i11 < childCount3; i11++) {
                    View childAt2 = getChildAt(i11);
                    setMargin(childAt2, i10, i10, childAt2.getMeasuredWidth());
                }
            } else {
                int i12 = tabMinDivider / 2;
                int i13 = tabMinMargin - i12;
                setLayoutPadding(i13, i13);
                for (int i14 = 0; i14 < childCount; i14++) {
                    View childAt3 = getChildAt(i14);
                    setMargin(childAt3, i12, i12, childAt3.getMeasuredWidth());
                }
            }
        } else {
            int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(cOUITabLayout.mRequestedTabMaxWidth, Integer.MIN_VALUE);
            int i15 = tabMinDivider / 2;
            int i16 = tabMinMargin - i15;
            setLayoutPadding(i16, i16);
            for (int i17 = 0; i17 < childCount; i17++) {
                View childAt4 = getChildAt(i17);
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) childAt4.getLayoutParams();
                int paddingTop2 = childAt4.getPaddingTop();
                int paddingBottom2 = childAt4.getPaddingBottom();
                WeakHashMap weakHashMap2 = ViewCompat.sViewPropertyAnimatorMap;
                childAt4.setPaddingRelative(0, paddingTop2, 0, paddingBottom2);
                layoutParams2.setMarginStart(0);
                layoutParams2.setMarginEnd(0);
                measureChildWithRedDot((COUITabView) childAt4, iMakeMeasureSpec2, i2);
                setMargin(childAt4, i15, i15, childAt4.getMeasuredWidth());
            }
        }
        int measuredWidth4 = 0;
        for (int i18 = 0; i18 < childCount; i18++) {
            measuredWidth4 += getChildAt(i18).getMeasuredWidth();
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(measuredWidth4, 1073741824), i2);
    }

    public void setBottomDividerColor(int i) {
        this.mBottomDividerPaint.setColor(i);
        COUITabLayout cOUITabLayout = this.mCOUITabLayout;
        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
        cOUITabLayout.postInvalidateOnAnimation();
    }

    public void setIndicatorAnimTime(int i) {
        this.mIndicatorAnimTime = i;
    }

    public void setIndicatorBackgroundHeight(int i) {
        this.mIndicatorBackgroundHeight = i;
    }

    public void setIndicatorBackgroundPaddingLeft(int i) {
        this.mIndicatorBackgroundPaddingLeft = i;
    }

    public void setIndicatorBackgroundPaddingRight(int i) {
        this.mIndicatorBackgroundPaddingRight = i;
    }

    public void setIndicatorLeft(int i) {
        this.mIndicatorLeft = i;
    }

    public final void setIndicatorPosition(int i, int i2) {
        int i3 = (i + i2) / 2;
        int iMax = Math.max(i2 - i, Math.round(getResources().getDisplayMetrics().density * 32.0f)) / 2;
        int i4 = i3 - iMax;
        int i5 = i3 + iMax;
        if (i4 == this.mIndicatorLeft && i5 == this.mIndicatorRight) {
            return;
        }
        this.mIndicatorLeft = i4;
        this.mIndicatorRight = i5;
        COUITabLayout cOUITabLayout = this.mCOUITabLayout;
        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
        cOUITabLayout.postInvalidateOnAnimation();
    }

    public void setIndicatorRight(int i) {
        this.mIndicatorRight = i;
    }

    public void setIndicatorWidthRatio(float f) {
        this.mIndicatorWidthRatio = f;
    }

    public final void setLayoutPadding(int i, int i2) {
        if (getParent() == null || !(getParent() instanceof COUITabLayout)) {
            return;
        }
        COUITabLayout cOUITabLayout = (COUITabLayout) getParent();
        cOUITabLayout.getClass();
        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
        cOUITabLayout.setPaddingRelative(i, 0, i2, 0);
    }

    public void setSelectedIndicatorColor(int i) {
        this.mSelectedIndicatorPaint.setColor(i);
        COUITabLayout cOUITabLayout = this.mCOUITabLayout;
        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
        cOUITabLayout.postInvalidateOnAnimation();
    }

    public void setSelectedIndicatorHeight(int i) {
        if (this.mSelectedIndicatorHeight != i) {
            this.mSelectedIndicatorHeight = i;
            COUITabLayout cOUITabLayout = this.mCOUITabLayout;
            WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
            cOUITabLayout.postInvalidateOnAnimation();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x01e1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updateIndicatorPosition() {
        /*
            Method dump skipped, instructions count: 486
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.tablayout.COUISlidingTabStrip.updateIndicatorPosition():void");
    }

    public int getIndicatorLeft() {
        return this.mIndicatorLeft;
    }

    public int getIndicatorRight() {
        return this.mIndicatorRight;
    }
}
