package com.coui.appcompat.tablayout;

import android.animation.Animator;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.util.Pools$SimplePool;
import androidx.core.util.Pools$SynchronizedPool;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.android.systemui.R;
import com.coui.appcompat.animation.COUIEaseInterpolator;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.appcompat.scrollview.COUIHorizontalScrollView;
import com.support.tablayout.R$styleable;
import io.grpc.Status$$ExternalSyntheticBUOutline0;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class COUITabLayout extends COUIHorizontalScrollView {
    public static final Pools$SynchronizedPool TAB_POOL = new Pools$SynchronizedPool(16);
    public AdapterChangeListener mAdapterChangeListener;
    public final boolean mBottomDividerEnabled;
    public final int mButtonMarginEnd;
    public final ArrayList mButtons;
    public ViewPagerOnTabSelectedListener mCurrentVpSelectedListener;
    public float mDefaultIndicatorRatio;
    public final int mDotHorizontalOffset;
    public final int mDotVerticalOffsetFromNumberRed;
    public final int mDotVerticalOffsetFromOnlyRed;
    public boolean mEnableVibrator;
    public final ArgbEvaluator mEvaluator;
    public int mIndicatorPadding;
    public boolean mIsUpdateindicatorposition;
    public float mLastOffset;
    public int mMode;
    public boolean mNeedAdjust;
    public int mNormalTextColor;
    public final Typeface mNormalTypeface;
    public int mOriginalRequestedTabMaxWidth;
    public TabLayoutOnPageChangeListener mPageChangeListener;
    public PagerAdapter mPagerAdapter;
    public PagerAdapterObserver mPagerAdapterObserver;
    public int mRequestedTabMaxWidth;
    public int mRequestedTabMinWidth;
    public ValueAnimator mScrollAnimator;
    public int mSelectedIndicatorColor;
    public final int mSelectedIndicatorDisableColor;
    public OnTabSelectedListener mSelectedListener;
    public final ArrayList mSelectedListeners;
    public int mSelectedPosition;
    public COUITab mSelectedTab;
    public int mSelectedTextColor;
    public final Typeface mSelectedTypeface;
    public boolean mSetupViewPagerImplicitly;
    public boolean mTabAlreadyMeasure;
    public final int mTabBackgroundResId;
    public final int mTabGravity;
    public int mTabMinDivider;
    public int mTabMinMargin;
    public int mTabPaddingBottom;
    public int mTabPaddingEnd;
    public int mTabPaddingStart;
    public int mTabPaddingTop;
    public final COUISlidingTabStrip mTabStrip;
    public ColorStateList mTabTextColors;
    public float mTabTextSize;
    public final Pools$SimplePool mTabViewPool;
    public final ArrayList mTabs;
    public ViewPager mViewPager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coui.appcompat.tablayout.COUITabLayout$1, reason: invalid class name */
    public final class AnonymousClass1 implements ValueAnimator.AnimatorUpdateListener {
        public /* synthetic */ COUITabLayout this$0;

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            this.this$0.scrollTo(((Integer) valueAnimator.getAnimatedValue()).intValue(), 0);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class AdapterChangeListener {
        public boolean mAutoRefresh;
        public /* synthetic */ COUITabLayout this$0;

        public void setAutoRefresh(boolean z) {
            this.mAutoRefresh = z;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface OnTabSelectedListener {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class PagerAdapterObserver extends DataSetObserver {
        public PagerAdapterObserver() {
        }

        @Override // android.database.DataSetObserver
        public final void onChanged() {
            COUITabLayout.this.populateFromPagerAdapter();
        }

        @Override // android.database.DataSetObserver
        public final void onInvalidated() {
            COUITabLayout.this.populateFromPagerAdapter();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class TabLayoutOnPageChangeListener implements ViewPager.OnPageChangeListener {
        public int mPreviousScrollState;
        public int mScrollState;
        public WeakReference mTabLayoutRef;

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public final void onPageScrollStateChanged(int i) {
            this.mPreviousScrollState = this.mScrollState;
            this.mScrollState = i;
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public final void onPageScrolled(int i, float f, int i2) {
            COUITabLayout cOUITabLayout = (COUITabLayout) this.mTabLayoutRef.get();
            if (cOUITabLayout != null) {
                int i3 = this.mScrollState;
                cOUITabLayout.setScrollPosition(f, i, i3 != 2 || this.mPreviousScrollState == 1, (i3 == 2 && this.mPreviousScrollState == 0) ? false : true);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public final void onPageSelected(int i) {
            COUITabLayout cOUITabLayout = (COUITabLayout) this.mTabLayoutRef.get();
            if (cOUITabLayout == null || cOUITabLayout.getSelectedTabPosition() == i || i >= cOUITabLayout.getTabCount()) {
                return;
            }
            int i2 = this.mScrollState;
            cOUITabLayout.selectTab(cOUITabLayout.getTabAt(i), i2 == 0 || (i2 == 2 && this.mPreviousScrollState == 0));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ViewPagerOnTabSelectedListener implements OnTabSelectedListener {
        public ViewPager mViewPager;
    }

    public COUITabLayout(Context context, AttributeSet attributeSet, int i, int i2) throws Resources.NotFoundException {
        super(context, attributeSet, i, i2);
        this.mTabs = new ArrayList();
        this.mSelectedListeners = new ArrayList();
        this.mTabViewPool = new Pools$SimplePool(12);
        this.mRequestedTabMaxWidth = -1;
        this.mSelectedPosition = 0;
        this.mLastOffset = 0.0f;
        this.mEvaluator = new ArgbEvaluator();
        this.mIsUpdateindicatorposition = false;
        this.mButtons = new ArrayList();
        if (attributeSet != null) {
            attributeSet.getStyleAttribute();
        }
        this.mSelectedTypeface = Typeface.create("sans-serif-medium", 0);
        this.mNormalTypeface = Typeface.create("sans-serif", 0);
        setHorizontalScrollBarEnabled(false);
        COUISlidingTabStrip cOUISlidingTabStrip = new COUISlidingTabStrip(context);
        cOUISlidingTabStrip.mSelectedPosition = -1;
        cOUISlidingTabStrip.mIndicatorLeft = -1;
        cOUISlidingTabStrip.mIndicatorRight = -1;
        cOUISlidingTabStrip.mLastPosition = 0;
        cOUISlidingTabStrip.mIndicatorAnimTime = -1;
        cOUISlidingTabStrip.mCOUITabLayout = this;
        cOUISlidingTabStrip.setWillNotDraw(false);
        cOUISlidingTabStrip.mSelectedIndicatorPaint = new Paint();
        cOUISlidingTabStrip.mBottomDividerPaint = new Paint();
        cOUISlidingTabStrip.mIndicatorBackgroundPaint = new Paint();
        cOUISlidingTabStrip.setGravity(17);
        cOUISlidingTabStrip.mHorizontalLargeMargin = cOUISlidingTabStrip.getResources().getDimensionPixelSize(R.dimen.coui_tab_layout_large_horizontal_margin);
        cOUISlidingTabStrip.mHorizontalMediumMargin = cOUISlidingTabStrip.getResources().getDimensionPixelSize(R.dimen.coui_tab_layout_medium_horizontal_margin);
        cOUISlidingTabStrip.mHorizontalSmallMargin = cOUISlidingTabStrip.getResources().getDimensionPixelSize(R.dimen.coui_tab_layout_small_horizontal_margin);
        cOUISlidingTabStrip.mTabSmallSpacing = cOUISlidingTabStrip.getResources().getDimensionPixelSize(R.dimen.coui_tab_layout_small_tab_spacing);
        cOUISlidingTabStrip.mTabMediumSpacing = cOUISlidingTabStrip.getResources().getDimensionPixelSize(R.dimen.coui_tab_layout_medium_tab_spacing);
        cOUISlidingTabStrip.mContentMinWidth = cOUISlidingTabStrip.getResources().getDimensionPixelSize(R.dimen.coui_tab_layout_content_min_width);
        VarHandle.storeStoreFence();
        this.mTabStrip = cOUISlidingTabStrip;
        super.addView(cOUISlidingTabStrip, 0, new FrameLayout.LayoutParams(-2, -1));
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUITabLayout, i, i2);
        cOUISlidingTabStrip.setSelectedIndicatorHeight(typedArrayObtainStyledAttributes.getDimensionPixelSize(15, 0));
        int color = typedArrayObtainStyledAttributes.getColor(13, 0);
        this.mSelectedIndicatorColor = color;
        cOUISlidingTabStrip.setSelectedIndicatorColor(color);
        int color2 = typedArrayObtainStyledAttributes.getColor(2, 0);
        this.mBottomDividerEnabled = typedArrayObtainStyledAttributes.getBoolean(3, false);
        cOUISlidingTabStrip.setBottomDividerColor(color2);
        setIndicatorBackgroundHeight(typedArrayObtainStyledAttributes.getDimensionPixelSize(10, 0));
        setIndicatorBackgroundColor(typedArrayObtainStyledAttributes.getColor(9, 0));
        setIndicatorBackgroundPaddingLeft(typedArrayObtainStyledAttributes.getDimensionPixelSize(11, 0));
        setIndicatorBackgroundPaddingRight(typedArrayObtainStyledAttributes.getDimensionPixelSize(12, 0));
        setIndicatorWidthRatio(typedArrayObtainStyledAttributes.getFloat(16, 0.0f));
        getResources().getDimensionPixelOffset(R.dimen.coui_tablayout_default_resize_height);
        getResources().getDimensionPixelOffset(R.dimen.tablayout_long_text_view_height);
        this.mTabMinDivider = typedArrayObtainStyledAttributes.getDimensionPixelOffset(18, -1);
        this.mTabMinMargin = typedArrayObtainStyledAttributes.getDimensionPixelOffset(19, -1);
        this.mIndicatorPadding = getResources().getDimensionPixelOffset(R.dimen.coui_tablayout_indicator_padding);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(22, -1);
        this.mTabPaddingStart = dimensionPixelSize;
        this.mTabPaddingTop = dimensionPixelSize;
        this.mTabPaddingEnd = dimensionPixelSize;
        this.mTabPaddingBottom = dimensionPixelSize;
        this.mTabPaddingStart = typedArrayObtainStyledAttributes.getDimensionPixelSize(25, dimensionPixelSize);
        this.mTabPaddingTop = typedArrayObtainStyledAttributes.getDimensionPixelSize(26, this.mTabPaddingTop);
        this.mTabPaddingEnd = typedArrayObtainStyledAttributes.getDimensionPixelSize(24, this.mTabPaddingEnd);
        this.mTabPaddingBottom = typedArrayObtainStyledAttributes.getDimensionPixelSize(23, this.mTabPaddingBottom);
        this.mTabPaddingStart = Math.max(0, this.mTabPaddingStart);
        this.mTabPaddingTop = Math.max(0, this.mTabPaddingTop);
        this.mTabPaddingEnd = Math.max(0, this.mTabPaddingEnd);
        this.mTabPaddingBottom = Math.max(0, this.mTabPaddingBottom);
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(typedArrayObtainStyledAttributes.getResourceId(30, R.style.TextAppearance_Design_COUITab), androidx.appcompat.R$styleable.TextAppearance);
        try {
            this.mTabTextSize = typedArrayObtainStyledAttributes2.getDimensionPixelSize(0, 0);
            this.mTabTextColors = typedArrayObtainStyledAttributes2.getColorStateList(3);
            typedArrayObtainStyledAttributes2.recycle();
            if (typedArrayObtainStyledAttributes.hasValue(31)) {
                this.mTabTextColors = typedArrayObtainStyledAttributes.getColorStateList(31);
            }
            int attrColor = COUIContextUtil.getAttrColor(R.attr.couiColorDisabledNeutral, 0, getContext());
            if (typedArrayObtainStyledAttributes.hasValue(29)) {
                this.mTabTextColors = new ColorStateList(new int[][]{new int[]{android.R.attr.state_selected, android.R.attr.state_enabled}, new int[]{-16842913, -16842910}, HorizontalScrollView.EMPTY_STATE_SET}, new int[]{typedArrayObtainStyledAttributes.getColor(29, 0), attrColor, this.mTabTextColors.getDefaultColor()});
            }
            this.mRequestedTabMinWidth = typedArrayObtainStyledAttributes.getDimensionPixelSize(20, -1);
            this.mTabBackgroundResId = typedArrayObtainStyledAttributes.getResourceId(1, 0);
            this.mMode = typedArrayObtainStyledAttributes.getInt(21, 1);
            this.mTabGravity = typedArrayObtainStyledAttributes.getInt(8, 0);
            this.mEnableVibrator = typedArrayObtainStyledAttributes.getBoolean(6, true);
            this.mSelectedIndicatorDisableColor = typedArrayObtainStyledAttributes.getColor(14, getResources().getColor(R.color.couiTabIndicatorDisableColor));
            if (typedArrayObtainStyledAttributes.hasValue(32)) {
                this.mTabTextSize = typedArrayObtainStyledAttributes.getDimension(32, 0.0f);
            }
            this.mOriginalRequestedTabMaxWidth = this.mRequestedTabMaxWidth;
            this.mButtonMarginEnd = typedArrayObtainStyledAttributes.getDimensionPixelOffset(4, -1);
            typedArrayObtainStyledAttributes.recycle();
            this.mDotHorizontalOffset = context.getResources().getDimensionPixelSize(R.dimen.coui_dot_horizontal_offset);
            this.mDotVerticalOffsetFromOnlyRed = context.getResources().getDimensionPixelSize(R.dimen.coui_dot_vertical_offset_only_red);
            this.mDotVerticalOffsetFromNumberRed = context.getResources().getDimensionPixelSize(R.dimen.coui_dot_vertical_offset_number_red);
            applyModeAndGravity();
            updateTextColor();
            setOverScrollMode(1);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes2.recycle();
            throw th;
        }
    }

    private int getDefaultHeight() {
        int size = this.mTabs.size();
        for (int i = 0; i < size; i++) {
            COUITab cOUITab = (COUITab) this.mTabs.get(i);
            if (cOUITab != null && cOUITab.getIcon() != null && !TextUtils.isEmpty(cOUITab.getText())) {
                return 72;
            }
        }
        return 48;
    }

    private float getScrollPosition() {
        return this.mTabStrip.getIndicatorPosition();
    }

    private int getTabMinWidth() {
        return 0;
    }

    private int getTabScrollRange() {
        return Math.max(0, ((this.mTabStrip.getWidth() - getWidth()) - getPaddingLeft()) - getPaddingRight());
    }

    private void setSelectedTabView(int i) {
        int childCount = this.mTabStrip.getChildCount();
        if (i < childCount) {
            int i2 = 0;
            while (i2 < childCount) {
                this.mTabStrip.getChildAt(i2).setSelected(i2 == i);
                i2++;
            }
        }
    }

    public final void addTab(COUITab cOUITab, boolean z) {
        int size = this.mTabs.size();
        if (cOUITab.mParent != this) {
            Path$$ExternalSyntheticBUOutline0.m("COUITab belongs to a different TabLayout.");
            return;
        }
        cOUITab.setPosition(size);
        this.mTabs.add(size, cOUITab);
        int size2 = this.mTabs.size();
        for (int i = size + 1; i < size2; i++) {
            ((COUITab) this.mTabs.get(i)).setPosition(i);
        }
        this.mTabStrip.addView(cOUITab.mView, cOUITab.getPosition(), new LinearLayout.LayoutParams(1, -1));
        if (z) {
            COUITabLayout cOUITabLayout = cOUITab.mParent;
            if (cOUITabLayout != null) {
                cOUITabLayout.selectTab(cOUITab, true);
            } else {
                Path$$ExternalSyntheticBUOutline0.m("Tab not attached to a COUITabLayout");
            }
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public final void addView(View view) {
        addViewInternal(view);
    }

    public final void addViewInternal(View view) {
        if (!(view instanceof COUITabItem)) {
            Path$$ExternalSyntheticBUOutline0.m("Only TabItem instances can be added to TabLayout");
            return;
        }
        COUITabItem cOUITabItem = (COUITabItem) view;
        COUITab cOUITabNewTab = newTab();
        CharSequence charSequence = cOUITabItem.mText;
        if (charSequence != null) {
            cOUITabNewTab.setText(charSequence);
        }
        Drawable drawable = cOUITabItem.mIcon;
        if (drawable != null) {
            cOUITabNewTab.setIcon(drawable);
        }
        int i = cOUITabItem.mCustomLayout;
        if (i != 0) {
            cOUITabNewTab.setCustomView(i);
        }
        if (!TextUtils.isEmpty(cOUITabItem.getContentDescription())) {
            cOUITabNewTab.setContentDescription(cOUITabItem.getContentDescription());
        }
        addTab(cOUITabNewTab, this.mTabs.isEmpty());
    }

    public final void applyModeAndGravity() {
        for (int i = 0; i < this.mTabStrip.getChildCount(); i++) {
            COUITabView cOUITabView = (COUITabView) this.mTabStrip.getChildAt(i);
            cOUITabView.setMinimumWidth(getTabMinWidth());
            if (cOUITabView.getTextView() != null) {
                TextView textView = cOUITabView.getTextView();
                int i2 = this.mTabPaddingStart;
                int i3 = this.mTabPaddingTop;
                int i4 = this.mTabPaddingEnd;
                int i5 = this.mTabPaddingBottom;
                WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
                textView.setPaddingRelative(i2, i3, i4, i5);
            }
            cOUITabView.requestLayout();
        }
    }

    public final int calculateScrollXForTab(float f, int i) {
        int width;
        int width2 = 0;
        if (getWidth() == 0) {
            return 0;
        }
        View childAt = this.mTabStrip.getChildAt(i);
        int i2 = i + 1;
        View childAt2 = i2 < this.mTabStrip.getChildCount() ? this.mTabStrip.getChildAt(i2) : null;
        if (childAt != null) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) childAt.getLayoutParams();
            width = childAt.getWidth() + layoutParams.leftMargin + layoutParams.rightMargin;
        } else {
            width = 0;
        }
        if (childAt2 != null) {
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) childAt2.getLayoutParams();
            width2 = layoutParams2.rightMargin + childAt2.getWidth() + layoutParams2.leftMargin;
        }
        int width3 = (width / 2) - (getWidth() / 2);
        if (childAt != null) {
            LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) childAt.getLayoutParams();
            WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
            width3 += getLayoutDirection() == 0 ? (getPaddingRight() / 2) + (getPaddingLeft() / 2) + (childAt.getLeft() - layoutParams3.leftMargin) : ((childAt.getRight() + layoutParams3.rightMargin) - (getPaddingLeft() / 2)) - (getPaddingRight() / 2);
        }
        int i3 = (int) ((width + width2) * 0.5f * f);
        WeakHashMap weakHashMap2 = ViewCompat.sViewPropertyAnimatorMap;
        return getLayoutDirection() == 0 ? width3 + i3 : width3 - i3;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) throws Resources.NotFoundException {
        super.dispatchDraw(canvas);
        COUISlidingTabStrip cOUISlidingTabStrip = this.mTabStrip;
        if (cOUISlidingTabStrip != null) {
            if (cOUISlidingTabStrip.getIndicatorBackgroundPaint() != null) {
                canvas.drawRect(getScrollX() + this.mTabStrip.getIndicatorBackgroundPaddingLeft(), getHeight() - this.mTabStrip.getIndicatorBackgroundHeight(), (getScrollX() + getWidth()) - this.mTabStrip.getIndicatorBackgroundPaddingRight(), getHeight(), this.mTabStrip.getIndicatorBackgroundPaint());
            }
            if (this.mTabStrip.getSelectedIndicatorPaint() != null) {
                canvas.drawText(" ", 0.0f, 0.0f, this.mTabStrip.getSelectedIndicatorPaint());
                if (this.mTabStrip.getIndicatorRight() > this.mTabStrip.getIndicatorLeft()) {
                    int indicatorLeft = this.mTabStrip.getIndicatorLeft() + getPaddingLeft();
                    int indicatorRight = this.mTabStrip.getIndicatorRight() + getPaddingLeft();
                    int paddingLeft = (getPaddingLeft() + getScrollX()) - this.mIndicatorPadding;
                    int width = ((getWidth() + getScrollX()) - getPaddingRight()) + this.mIndicatorPadding;
                    if (indicatorRight > paddingLeft && indicatorLeft < width) {
                        if (indicatorLeft < paddingLeft) {
                            indicatorLeft = paddingLeft;
                        }
                        if (indicatorRight > width) {
                            indicatorRight = width;
                        }
                        canvas.drawRect(indicatorLeft, getHeight() - this.mTabStrip.mSelectedIndicatorHeight, indicatorRight, getHeight(), this.mTabStrip.getSelectedIndicatorPaint());
                    }
                }
                if (this.mBottomDividerEnabled) {
                    canvas.drawRect(getLeft(), getHeight() - 1, getWidth() + getScrollX() + this.mIndicatorPadding, getHeight(), this.mTabStrip.getBottomDividerPaint());
                }
            }
        }
        getResources().getDimensionPixelSize(R.dimen.coui_tab_layout_button_width);
        int size = this.mButtons.size();
        ArrayList arrayList = this.mButtons;
        if (size == 1) {
            arrayList.get(0).getClass();
            Status$$ExternalSyntheticBUOutline0.m();
            return;
        }
        if (arrayList.size() < 2 || this.mButtons.size() <= 0) {
            return;
        }
        if (this.mButtonMarginEnd == -1) {
            getResources().getDimensionPixelSize(R.dimen.coui_tab_layout_multi_button_default_horizontal_margin);
        }
        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
        if (getLayoutDirection() == 1) {
            getResources().getDimensionPixelSize(R.dimen.coui_tab_layout_multi_button_default_padding);
            getScrollX();
        } else {
            getResources().getDimensionPixelSize(R.dimen.coui_tab_layout_multi_button_default_padding);
            getWidth();
            getScrollX();
        }
        this.mButtons.get(0).getClass();
        Status$$ExternalSyntheticBUOutline0.m();
    }

    public final void ensureScrollAnimator() {
        if (this.mScrollAnimator == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.mScrollAnimator = valueAnimator;
            valueAnimator.setInterpolator(new COUIEaseInterpolator());
            this.mScrollAnimator.setDuration(300L);
            ValueAnimator valueAnimator2 = this.mScrollAnimator;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = this;
            VarHandle.storeStoreFence();
            valueAnimator2.addUpdateListener(anonymousClass1);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return generateDefaultLayoutParams();
    }

    public float getDefaultIndicatoRatio() {
        return this.mDefaultIndicatorRatio;
    }

    public int getIndicatorBackgroundHeight() {
        COUISlidingTabStrip cOUISlidingTabStrip = this.mTabStrip;
        if (cOUISlidingTabStrip == null) {
            return -1;
        }
        return cOUISlidingTabStrip.getIndicatorBackgroundHeight();
    }

    public int getIndicatorBackgroundPaddingLeft() {
        COUISlidingTabStrip cOUISlidingTabStrip = this.mTabStrip;
        if (cOUISlidingTabStrip == null) {
            return -1;
        }
        return cOUISlidingTabStrip.getIndicatorBackgroundPaddingLeft();
    }

    public int getIndicatorBackgroundPaddingRight() {
        COUISlidingTabStrip cOUISlidingTabStrip = this.mTabStrip;
        if (cOUISlidingTabStrip == null) {
            return -1;
        }
        return cOUISlidingTabStrip.getIndicatorBackgroundPaddingRight();
    }

    public int getIndicatorBackgroundPaintColor() {
        COUISlidingTabStrip cOUISlidingTabStrip = this.mTabStrip;
        if (cOUISlidingTabStrip == null) {
            return -1;
        }
        return cOUISlidingTabStrip.getIndicatorBackgroundPaint().getColor();
    }

    public int getIndicatorPadding() {
        return this.mIndicatorPadding;
    }

    public float getIndicatorWidthRatio() {
        COUISlidingTabStrip cOUISlidingTabStrip = this.mTabStrip;
        if (cOUISlidingTabStrip == null) {
            return -1.0f;
        }
        return cOUISlidingTabStrip.getIndicatorWidthRatio();
    }

    public int getRequestedTabMaxWidth() {
        return this.mRequestedTabMaxWidth;
    }

    public int getRequestedTabMinWidth() {
        return this.mRequestedTabMinWidth;
    }

    public int getSelectedIndicatorColor() {
        return this.mSelectedIndicatorColor;
    }

    public int getSelectedTabPosition() {
        COUITab cOUITab = this.mSelectedTab;
        if (cOUITab != null) {
            return cOUITab.getPosition();
        }
        return -1;
    }

    public final COUITab getTabAt(int i) {
        if (i < 0 || i >= getTabCount()) {
            return null;
        }
        return (COUITab) this.mTabs.get(i);
    }

    public int getTabCount() {
        return this.mTabs.size();
    }

    public int getTabGravity() {
        return this.mTabGravity;
    }

    public int getTabMinDivider() {
        return this.mTabMinDivider;
    }

    public int getTabMinMargin() {
        return this.mTabMinMargin;
    }

    public int getTabMode() {
        return this.mMode;
    }

    public int getTabPaddingBottom() {
        return this.mTabPaddingBottom;
    }

    public int getTabPaddingEnd() {
        return this.mTabPaddingEnd;
    }

    public int getTabPaddingStart() {
        return this.mTabPaddingStart;
    }

    public int getTabPaddingTop() {
        return this.mTabPaddingTop;
    }

    public COUISlidingTabStrip getTabStrip() {
        return this.mTabStrip;
    }

    public ColorStateList getTabTextColors() {
        return this.mTabTextColors;
    }

    public float getTabTextSize() {
        return this.mTabTextSize;
    }

    public final COUITab newTab() {
        COUITab cOUITab = (COUITab) TAB_POOL.acquire();
        if (cOUITab == null) {
            cOUITab = new COUITab();
            cOUITab.mPosition = -1;
        }
        cOUITab.mParent = this;
        Pools$SimplePool pools$SimplePool = this.mTabViewPool;
        COUITabView cOUITabView = pools$SimplePool != null ? (COUITabView) pools$SimplePool.acquire() : null;
        if (cOUITabView == null) {
            cOUITabView = new COUITabView(getContext(), this);
        }
        cOUITabView.setTab(cOUITab);
        cOUITabView.setFocusable(true);
        cOUITabView.setMinimumWidth(getTabMinWidth());
        cOUITabView.setEnabled(isEnabled());
        cOUITab.mView = cOUITabView;
        return cOUITab;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.mViewPager == null) {
            ViewParent parent = getParent();
            if (parent instanceof ViewPager) {
                setupWithViewPager((ViewPager) parent, true);
            }
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.mTabAlreadyMeasure = false;
    }

    @Override // com.coui.appcompat.scrollview.COUIHorizontalScrollView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.mSetupViewPagerImplicitly) {
            setupWithViewPager(null);
            this.mSetupViewPagerImplicitly = false;
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        AccessibilityNodeInfoCompat.wrap(accessibilityNodeInfo).setCollectionInfo(AccessibilityNodeInfoCompat.CollectionInfoCompat.obtain(1, getTabCount(), 0, false));
    }

    @Override // com.coui.appcompat.scrollview.COUIHorizontalScrollView, android.widget.HorizontalScrollView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0 || this.mButtons.size() <= 0) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        this.mButtons.get(0).getClass();
        Status$$ExternalSyntheticBUOutline0.m();
        return false;
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        super.onLayout(z, i, i2, i3, i4);
        if (!this.mNeedAdjust || (i5 = this.mSelectedPosition) < 0 || i5 >= this.mTabStrip.getChildCount()) {
            return;
        }
        this.mNeedAdjust = false;
        scrollTo(calculateScrollXForTab(0.0f, this.mSelectedPosition), 0);
    }

    @Override // com.coui.appcompat.scrollview.COUIHorizontalScrollView, android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int paddingBottom = getPaddingBottom() + getPaddingTop() + Math.round(getResources().getDisplayMetrics().density * getDefaultHeight());
        int mode = View.MeasureSpec.getMode(i2);
        if (mode == Integer.MIN_VALUE) {
            i2 = View.MeasureSpec.makeMeasureSpec(Math.min(paddingBottom, View.MeasureSpec.getSize(i2)), 1073741824);
        } else if (mode == 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(paddingBottom, 1073741824);
        }
        int size = View.MeasureSpec.getSize(i);
        if (this.mOriginalRequestedTabMaxWidth == -1) {
            this.mRequestedTabMaxWidth = (int) (size * 0.7f);
        }
        if (View.MeasureSpec.getMode(i) != 1073741824) {
            setMeasuredDimension(0, 0);
            return;
        }
        int i3 = this.mMode;
        if (i3 == 0) {
            getChildAt(0).measure(View.MeasureSpec.makeMeasureSpec(536870911, Integer.MIN_VALUE), i2);
        } else if (i3 == 1) {
            getChildAt(0).measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), i2);
        }
        setMeasuredDimension(size, getChildAt(0).getMeasuredHeight());
    }

    @Override // com.coui.appcompat.scrollview.COUIHorizontalScrollView, android.widget.HorizontalScrollView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() != 1 || this.mButtons.size() <= 0) {
            return super.onTouchEvent(motionEvent);
        }
        this.mButtons.get(0).getClass();
        Status$$ExternalSyntheticBUOutline0.m();
        return false;
    }

    public final void populateFromPagerAdapter() {
        int currentItem;
        for (int childCount = this.mTabStrip.getChildCount() - 1; childCount >= 0; childCount--) {
            COUITabView cOUITabView = (COUITabView) this.mTabStrip.getChildAt(childCount);
            this.mTabStrip.removeViewAt(childCount);
            if (cOUITabView != null) {
                cOUITabView.setTab(null);
                cOUITabView.setSelected(false);
                this.mTabViewPool.release(cOUITabView);
            }
            requestLayout();
        }
        Iterator it = this.mTabs.iterator();
        while (it.hasNext()) {
            COUITab cOUITab = (COUITab) it.next();
            it.remove();
            cOUITab.mParent = null;
            cOUITab.mView = null;
            cOUITab.mTag = null;
            cOUITab.mIcon = null;
            cOUITab.mText = null;
            cOUITab.mContentDesc = null;
            cOUITab.mPosition = -1;
            cOUITab.mCustomView = null;
            TAB_POOL.release(cOUITab);
        }
        this.mSelectedTab = null;
        this.mTabAlreadyMeasure = false;
        PagerAdapter pagerAdapter = this.mPagerAdapter;
        if (pagerAdapter != null) {
            int count = pagerAdapter.getCount();
            for (int i = 0; i < count; i++) {
                COUITab cOUITabNewTab = newTab();
                this.mPagerAdapter.getClass();
                addTab(cOUITabNewTab.setText((CharSequence) null), false);
            }
            ViewPager viewPager = this.mViewPager;
            if (viewPager == null || count <= 0 || (currentItem = viewPager.getCurrentItem()) == getSelectedTabPosition() || currentItem >= getTabCount()) {
                return;
            }
            selectTab(getTabAt(currentItem), true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0083 A[EDGE_INSN: B:35:0x0083->B:36:0x0086 BREAK  A[LOOP:1: B:26:0x0050->B:30:0x005d]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void selectTab(com.coui.appcompat.tablayout.COUITab r9, boolean r10) {
        /*
            r8 = this;
            com.coui.appcompat.tablayout.COUITab r0 = r8.mSelectedTab
            r1 = 1
            if (r0 != r9) goto L1e
            if (r0 == 0) goto Ld9
            java.util.ArrayList r9 = r8.mSelectedListeners
            int r9 = r9.size()
            int r9 = r9 - r1
        Le:
            if (r9 < 0) goto Ld9
            java.util.ArrayList r10 = r8.mSelectedListeners
            java.lang.Object r10 = r10.get(r9)
            com.coui.appcompat.tablayout.COUITabLayout$OnTabSelectedListener r10 = (com.coui.appcompat.tablayout.COUITabLayout.OnTabSelectedListener) r10
            r10.getClass()
            int r9 = r9 + (-1)
            goto Le
        L1e:
            r2 = -1
            if (r9 == 0) goto L26
            int r3 = r9.getPosition()
            goto L27
        L26:
            r3 = r2
        L27:
            if (r10 == 0) goto L8e
            r10 = 0
            if (r0 == 0) goto L32
            int r4 = r0.getPosition()
            if (r4 != r2) goto L38
        L32:
            if (r3 == r2) goto L38
            r8.setScrollPosition(r10, r3, r1, r1)
            goto L86
        L38:
            if (r3 != r2) goto L3b
            goto L86
        L3b:
            android.os.IBinder r4 = r8.getWindowToken()
            if (r4 == 0) goto L83
            java.util.WeakHashMap r4 = androidx.core.view.ViewCompat.sViewPropertyAnimatorMap
            boolean r4 = r8.isLaidOut()
            if (r4 == 0) goto L83
            com.coui.appcompat.tablayout.COUISlidingTabStrip r4 = r8.mTabStrip
            int r5 = r4.getChildCount()
            r6 = 0
        L50:
            if (r6 >= r5) goto L60
            android.view.View r7 = r4.getChildAt(r6)
            int r7 = r7.getWidth()
            if (r7 > 0) goto L5d
            goto L83
        L5d:
            int r6 = r6 + 1
            goto L50
        L60:
            int r4 = r8.getScrollX()
            int r10 = r8.calculateScrollXForTab(r10, r3)
            if (r4 == r10) goto L7b
            r8.ensureScrollAnimator()
            android.animation.ValueAnimator r5 = r8.mScrollAnimator
            int[] r10 = new int[]{r4, r10}
            r5.setIntValues(r10)
            android.animation.ValueAnimator r10 = r8.mScrollAnimator
            r10.start()
        L7b:
            com.coui.appcompat.tablayout.COUISlidingTabStrip r10 = r8.mTabStrip
            r4 = 300(0x12c, float:4.2E-43)
            r10.animateIndicatorToPosition(r3, r4)
            goto L86
        L83:
            r8.setScrollPosition(r10, r3, r1, r1)
        L86:
            if (r3 == r2) goto L8b
            r8.setSelectedTabView(r3)
        L8b:
            r8.mSelectedPosition = r3
            goto L9d
        L8e:
            boolean r10 = r8.isEnabled()
            if (r10 == 0) goto L9d
            boolean r10 = r8.mEnableVibrator
            if (r10 == 0) goto L9d
            r10 = 302(0x12e, float:4.23E-43)
            r8.performHapticFeedback(r10)
        L9d:
            if (r0 == 0) goto Lb6
            java.util.ArrayList r10 = r8.mSelectedListeners
            int r10 = r10.size()
            int r10 = r10 - r1
        La6:
            if (r10 < 0) goto Lb6
            java.util.ArrayList r0 = r8.mSelectedListeners
            java.lang.Object r0 = r0.get(r10)
            com.coui.appcompat.tablayout.COUITabLayout$OnTabSelectedListener r0 = (com.coui.appcompat.tablayout.COUITabLayout.OnTabSelectedListener) r0
            r0.getClass()
            int r10 = r10 + (-1)
            goto La6
        Lb6:
            r8.mSelectedTab = r9
            if (r9 == 0) goto Ld9
            java.util.ArrayList r10 = r8.mSelectedListeners
            int r10 = r10.size()
            int r10 = r10 - r1
        Lc1:
            if (r10 < 0) goto Ld9
            java.util.ArrayList r0 = r8.mSelectedListeners
            java.lang.Object r0 = r0.get(r10)
            com.coui.appcompat.tablayout.COUITabLayout$OnTabSelectedListener r0 = (com.coui.appcompat.tablayout.COUITabLayout.OnTabSelectedListener) r0
            com.coui.appcompat.tablayout.COUITabLayout$ViewPagerOnTabSelectedListener r0 = (com.coui.appcompat.tablayout.COUITabLayout.ViewPagerOnTabSelectedListener) r0
            androidx.viewpager.widget.ViewPager r0 = r0.mViewPager
            int r1 = r9.getPosition()
            r0.setCurrentItem(r1)
            int r10 = r10 + (-1)
            goto Lc1
        Ld9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.tablayout.COUITabLayout.selectTab(com.coui.appcompat.tablayout.COUITab, boolean):void");
    }

    @Override // com.coui.appcompat.scrollview.COUIHorizontalScrollView
    public void setEnableVibrator(boolean z) {
        this.mEnableVibrator = z;
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        COUITabView cOUITabView;
        super.setEnabled(z);
        this.mTabStrip.setSelectedIndicatorColor(z ? this.mSelectedIndicatorColor : this.mSelectedIndicatorDisableColor);
        for (int i = 0; i < getTabCount(); i++) {
            COUITab tabAt = getTabAt(i);
            if (tabAt != null && (cOUITabView = tabAt.mView) != null) {
                cOUITabView.setEnabled(z);
            }
        }
    }

    public void setIndicatorAnimTime(int i) {
        COUISlidingTabStrip cOUISlidingTabStrip = this.mTabStrip;
        if (cOUISlidingTabStrip != null) {
            cOUISlidingTabStrip.setIndicatorAnimTime(i);
        }
    }

    public void setIndicatorBackgroundColor(int i) {
        COUISlidingTabStrip cOUISlidingTabStrip = this.mTabStrip;
        if (cOUISlidingTabStrip == null) {
            return;
        }
        cOUISlidingTabStrip.getIndicatorBackgroundPaint().setColor(i);
    }

    public void setIndicatorBackgroundHeight(int i) {
        COUISlidingTabStrip cOUISlidingTabStrip = this.mTabStrip;
        if (cOUISlidingTabStrip == null) {
            return;
        }
        cOUISlidingTabStrip.setIndicatorBackgroundHeight(i);
    }

    public void setIndicatorBackgroundPaddingLeft(int i) {
        COUISlidingTabStrip cOUISlidingTabStrip = this.mTabStrip;
        if (cOUISlidingTabStrip == null) {
            return;
        }
        cOUISlidingTabStrip.setIndicatorBackgroundPaddingLeft(i);
    }

    public void setIndicatorBackgroundPaddingRight(int i) {
        COUISlidingTabStrip cOUISlidingTabStrip = this.mTabStrip;
        if (cOUISlidingTabStrip == null) {
            return;
        }
        cOUISlidingTabStrip.setIndicatorBackgroundPaddingRight(i);
    }

    public void setIndicatorPadding(int i) {
        this.mIndicatorPadding = i;
        requestLayout();
    }

    public void setIndicatorWidthRatio(float f) {
        COUISlidingTabStrip cOUISlidingTabStrip = this.mTabStrip;
        if (cOUISlidingTabStrip == null) {
            return;
        }
        this.mDefaultIndicatorRatio = f;
        cOUISlidingTabStrip.setIndicatorWidthRatio(f);
    }

    @Deprecated
    public void setOnTabSelectedListener(OnTabSelectedListener onTabSelectedListener) {
        OnTabSelectedListener onTabSelectedListener2 = this.mSelectedListener;
        if (onTabSelectedListener2 != null) {
            this.mSelectedListeners.remove(onTabSelectedListener2);
        }
        this.mSelectedListener = onTabSelectedListener;
        if (onTabSelectedListener == null || this.mSelectedListeners.contains(onTabSelectedListener)) {
            return;
        }
        this.mSelectedListeners.add(onTabSelectedListener);
    }

    public final void setPagerAdapter(PagerAdapter pagerAdapter, boolean z) {
        PagerAdapterObserver pagerAdapterObserver;
        PagerAdapter pagerAdapter2 = this.mPagerAdapter;
        if (pagerAdapter2 != null && (pagerAdapterObserver = this.mPagerAdapterObserver) != null) {
            pagerAdapter2.mObservable.unregisterObserver(pagerAdapterObserver);
        }
        this.mPagerAdapter = pagerAdapter;
        if (z && pagerAdapter != null) {
            if (this.mPagerAdapterObserver == null) {
                this.mPagerAdapterObserver = new PagerAdapterObserver();
            }
            pagerAdapter.mObservable.registerObserver(this.mPagerAdapterObserver);
        }
        populateFromPagerAdapter();
    }

    public void setRequestedTabMaxWidth(int i) {
        this.mRequestedTabMaxWidth = i;
        this.mOriginalRequestedTabMaxWidth = i;
    }

    public void setRequestedTabMinWidth(int i) {
        this.mRequestedTabMinWidth = i;
    }

    public void setScrollAnimatorListener(Animator.AnimatorListener animatorListener) {
        ensureScrollAnimator();
        this.mScrollAnimator.addListener(animatorListener);
    }

    public final void setScrollPosition(float f, int i, boolean z, boolean z2) {
        COUITabView cOUITabView;
        float f2;
        int iRound = Math.round(i + f);
        if (iRound < 0 || iRound >= this.mTabStrip.getChildCount()) {
            return;
        }
        COUISlidingTabStrip cOUISlidingTabStrip = this.mTabStrip;
        if (z2) {
            ValueAnimator valueAnimator = cOUISlidingTabStrip.mIndicatorAnimator;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                cOUISlidingTabStrip.mIndicatorAnimator.cancel();
            }
            cOUISlidingTabStrip.mSelectedPosition = i;
            cOUISlidingTabStrip.mSelectionOffset = f;
            cOUISlidingTabStrip.updateIndicatorPosition();
        } else if (cOUISlidingTabStrip.mSelectedPosition != getSelectedTabPosition()) {
            this.mTabStrip.mSelectedPosition = getSelectedTabPosition();
            this.mTabStrip.updateIndicatorPosition();
        }
        ValueAnimator valueAnimator2 = this.mScrollAnimator;
        if (valueAnimator2 != null && valueAnimator2.isRunning()) {
            this.mScrollAnimator.cancel();
        }
        scrollTo(calculateScrollXForTab(f, i), 0);
        if (!z) {
            return;
        }
        if (Math.abs(f - this.mLastOffset) > 0.5f || f == 0.0f) {
            this.mSelectedPosition = iRound;
        }
        this.mLastOffset = f;
        if (iRound != this.mSelectedPosition && isEnabled()) {
            COUITabView cOUITabView2 = (COUITabView) this.mTabStrip.getChildAt(iRound);
            COUISlidingTabStrip cOUISlidingTabStrip2 = this.mTabStrip;
            if (f >= 0.5f) {
                cOUITabView = (COUITabView) cOUISlidingTabStrip2.getChildAt(iRound - 1);
                f2 = f - 0.5f;
            } else {
                cOUITabView = (COUITabView) cOUISlidingTabStrip2.getChildAt(iRound + 1);
                f2 = 0.5f - f;
            }
            float f3 = f2 / 0.5f;
            if (cOUITabView.getTextView() != null) {
                cOUITabView.getTextView().setTextColor(((Integer) this.mEvaluator.evaluate(f3, Integer.valueOf(this.mSelectedTextColor), Integer.valueOf(this.mNormalTextColor))).intValue());
            }
            if (cOUITabView2.getTextView() != null) {
                cOUITabView2.getTextView().setTextColor(((Integer) this.mEvaluator.evaluate(f3, Integer.valueOf(this.mNormalTextColor), Integer.valueOf(this.mSelectedTextColor))).intValue());
            }
        }
        if (f != 0.0f || iRound >= getTabCount()) {
            return;
        }
        int i2 = 0;
        while (true) {
            boolean z3 = true;
            if (i2 >= getTabCount()) {
                this.mNeedAdjust = true;
                return;
            }
            View childAt = this.mTabStrip.getChildAt(i2);
            COUITabView cOUITabView3 = (COUITabView) childAt;
            if (cOUITabView3.getTextView() != null) {
                cOUITabView3.getTextView().setTextColor(this.mTabTextColors);
            }
            if (i2 != iRound) {
                z3 = false;
            }
            childAt.setSelected(z3);
            i2++;
        }
    }

    public void setSelectedTabIndicatorColor(int i) {
        this.mTabStrip.setSelectedIndicatorColor(i);
        this.mSelectedIndicatorColor = i;
    }

    public void setSelectedTabIndicatorHeight(int i) {
        this.mTabStrip.setSelectedIndicatorHeight(i);
    }

    public void setTabGravity(int i) {
    }

    public void setTabMinDivider(int i) {
        this.mTabMinDivider = i;
        requestLayout();
    }

    public void setTabMinMargin(int i) {
        this.mTabMinMargin = i;
        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
        setPaddingRelative(i, 0, i, 0);
        requestLayout();
    }

    public void setTabMode(int i) {
        if (i != this.mMode) {
            this.mMode = i;
            applyModeAndGravity();
        }
    }

    public void setTabPaddingBottom(int i) {
        this.mTabPaddingBottom = i;
        requestLayout();
    }

    public void setTabPaddingEnd(int i) {
        this.mTabPaddingEnd = i;
        requestLayout();
    }

    public void setTabPaddingStart(int i) {
        this.mTabPaddingStart = i;
        requestLayout();
    }

    public void setTabPaddingTop(int i) {
        this.mTabPaddingTop = i;
        requestLayout();
    }

    public void setTabTextColors(ColorStateList colorStateList) {
        if (this.mTabTextColors != colorStateList) {
            this.mTabTextColors = colorStateList;
            updateTextColor();
            int size = this.mTabs.size();
            for (int i = 0; i < size; i++) {
                COUITabView cOUITabView = ((COUITab) this.mTabs.get(i)).mView;
                if (cOUITabView != null) {
                    cOUITabView.update();
                }
            }
        }
    }

    public void setTabTextSize(float f) {
        if (this.mTabStrip != null) {
            this.mTabTextSize = f;
        }
    }

    @Deprecated
    public void setTabsFromPagerAdapter(PagerAdapter pagerAdapter) {
        setPagerAdapter(pagerAdapter, false);
    }

    public void setUpdateindicatorposition(boolean z) {
        this.mIsUpdateindicatorposition = z;
    }

    public final void setupWithViewPager(ViewPager viewPager, boolean z) {
        List list;
        List list2;
        ViewPager viewPager2 = this.mViewPager;
        if (viewPager2 != null) {
            TabLayoutOnPageChangeListener tabLayoutOnPageChangeListener = this.mPageChangeListener;
            if (tabLayoutOnPageChangeListener != null && (list2 = viewPager2.mOnPageChangeListeners) != null) {
                list2.remove(tabLayoutOnPageChangeListener);
            }
            AdapterChangeListener adapterChangeListener = this.mAdapterChangeListener;
            if (adapterChangeListener != null && (list = this.mViewPager.mAdapterChangeListeners) != null) {
                list.remove(adapterChangeListener);
            }
        }
        ViewPagerOnTabSelectedListener viewPagerOnTabSelectedListener = this.mCurrentVpSelectedListener;
        if (viewPagerOnTabSelectedListener != null) {
            this.mSelectedListeners.remove(viewPagerOnTabSelectedListener);
            this.mCurrentVpSelectedListener = null;
        }
        if (viewPager != null) {
            this.mViewPager = viewPager;
            if (this.mPageChangeListener == null) {
                TabLayoutOnPageChangeListener tabLayoutOnPageChangeListener2 = new TabLayoutOnPageChangeListener();
                tabLayoutOnPageChangeListener2.mTabLayoutRef = new WeakReference(this);
                VarHandle.storeStoreFence();
                this.mPageChangeListener = tabLayoutOnPageChangeListener2;
            }
            TabLayoutOnPageChangeListener tabLayoutOnPageChangeListener3 = this.mPageChangeListener;
            tabLayoutOnPageChangeListener3.mPreviousScrollState = 0;
            tabLayoutOnPageChangeListener3.mScrollState = 0;
            if (viewPager.mOnPageChangeListeners == null) {
                viewPager.mOnPageChangeListeners = new ArrayList();
            }
            viewPager.mOnPageChangeListeners.add(tabLayoutOnPageChangeListener3);
            ViewPagerOnTabSelectedListener viewPagerOnTabSelectedListener2 = new ViewPagerOnTabSelectedListener();
            viewPagerOnTabSelectedListener2.mViewPager = viewPager;
            VarHandle.storeStoreFence();
            this.mCurrentVpSelectedListener = viewPagerOnTabSelectedListener2;
            if (!this.mSelectedListeners.contains(viewPagerOnTabSelectedListener2)) {
                this.mSelectedListeners.add(viewPagerOnTabSelectedListener2);
            }
            if (viewPager.getAdapter() != null) {
                setPagerAdapter(viewPager.getAdapter(), true);
            }
            if (this.mAdapterChangeListener == null) {
                AdapterChangeListener adapterChangeListener2 = new AdapterChangeListener();
                adapterChangeListener2.this$0 = this;
                VarHandle.storeStoreFence();
                this.mAdapterChangeListener = adapterChangeListener2;
            }
            this.mAdapterChangeListener.setAutoRefresh(true);
            AdapterChangeListener adapterChangeListener3 = this.mAdapterChangeListener;
            if (viewPager.mAdapterChangeListeners == null) {
                viewPager.mAdapterChangeListeners = new ArrayList();
            }
            viewPager.mAdapterChangeListeners.add(adapterChangeListener3);
            setScrollPosition(0.0f, viewPager.getCurrentItem(), true, true);
        } else {
            this.mViewPager = null;
            setPagerAdapter(null, false);
        }
        this.mSetupViewPagerImplicitly = z;
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return getTabScrollRange() > 0;
    }

    public final void updateTextColor() {
        this.mNormalTextColor = this.mTabTextColors.getDefaultColor();
        int colorForState = this.mTabTextColors.getColorForState(new int[]{android.R.attr.state_enabled, android.R.attr.state_selected}, COUIContextUtil.getAttrColor(R.attr.couiColorPrimaryText, 0, getContext()));
        this.mSelectedTextColor = colorForState;
        Math.abs(Color.red(colorForState) - Color.red(this.mNormalTextColor));
        Math.abs(Color.green(this.mSelectedTextColor) - Color.green(this.mNormalTextColor));
        Math.abs(Color.blue(this.mSelectedTextColor) - Color.blue(this.mNormalTextColor));
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public final void addView(View view, int i) {
        addViewInternal(view);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        addViewInternal(view);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return generateDefaultLayoutParams();
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        addViewInternal(view);
    }

    public void setupWithViewPager(ViewPager viewPager) {
        setupWithViewPager(viewPager, false);
    }

    public COUITabLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.couiTabLayoutStyle);
    }

    public COUITabLayout(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, R.style.COUITabLayoutBaseStyle);
    }

    public COUITabLayout(Context context) {
        this(context, null);
    }
}
