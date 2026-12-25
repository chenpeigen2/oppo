package com.coui.appcompat.grid;

import android.content.Context;
import android.content.res.Configuration;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentContainerView;
import com.android.systemui.R;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.component.responsiveui.unit.Dp;
import com.coui.component.responsiveui.window.WindowSizeClass;
import com.coui.component.responsiveui.window.WindowTotalSizeClass;
import java.util.WeakHashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class COUIListDetailView extends FrameLayout {
    private static final float DEFAULT_MAIN_WIDTH_PERCENT = 0.4f;
    private View mDivider;
    private int mDividerColor;
    private FragmentContainerView mEmptyPageFragment;
    private int mGapWidth;
    private FragmentContainerView mMainFragment;
    private float mMainFragmentPercent;
    private int mMaxMainFragmentWidth;
    private int mMinMainFragmentWidth;
    private FragmentContainerView mSubFragment;

    public COUIListDetailView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mMainFragmentPercent = 0.4f;
        init(context);
    }

    private void init(Context context) {
        this.mMainFragment = new FragmentContainerView(context);
        this.mSubFragment = new FragmentContainerView(context);
        this.mEmptyPageFragment = new FragmentContainerView(context);
        this.mDivider = new View(context);
        addView(this.mEmptyPageFragment);
        addView(this.mMainFragment);
        addView(this.mDivider);
        addView(this.mSubFragment);
        this.mEmptyPageFragment.setId(FrameLayout.generateViewId());
        this.mMainFragment.setId(FrameLayout.generateViewId());
        this.mSubFragment.setId(FrameLayout.generateViewId());
        int attrColor = COUIContextUtil.getAttrColor(getContext(), R.attr.couiColorDivider);
        this.mDividerColor = attrColor;
        setDividerColor(attrColor);
        this.mDivider.setForceDarkAllowed(false);
        this.mMaxMainFragmentWidth = context.getResources().getDimensionPixelSize(R.dimen.coui_main_fragment_max_width);
        this.mMinMainFragmentWidth = context.getResources().getDimensionPixelSize(R.dimen.coui_main_fragment_min_width);
        this.mGapWidth = context.getResources().getDimensionPixelSize(R.dimen.coui_fragment_gap_width);
    }

    public FrameLayout getEmptyPageFragmentContainer() {
        return this.mEmptyPageFragment;
    }

    public FrameLayout getMainFragmentContainer() {
        return this.mMainFragment;
    }

    public FrameLayout getSubFragmentContainer() {
        return this.mSubFragment;
    }

    public boolean isInSplitMode() {
        WindowSizeClass.Companion companion = WindowSizeClass.Companion;
        Dp.Companion companion2 = Dp.Companion;
        return companion.calculateFromSize(companion2.pixel2Dp(getContext(), Math.abs(getWidth())), companion2.pixel2Dp(getContext(), Math.abs(getWidth()))).getWindowTotalSizeClass() != WindowTotalSizeClass.Compact;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        int attrColor = COUIContextUtil.getAttrColor(getContext(), R.attr.couiColorDivider);
        this.mDividerColor = attrColor;
        setDividerColor(attrColor);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
        boolean z2 = getLayoutDirection() == 1;
        WindowSizeClass.Companion companion = WindowSizeClass.Companion;
        Dp.Companion companion2 = Dp.Companion;
        WindowTotalSizeClass windowTotalSizeClass = companion.calculateFromSize(companion2.pixel2Dp(getContext(), Math.abs(getWidth())), companion2.pixel2Dp(getContext(), Math.abs(getWidth()))).getWindowTotalSizeClass();
        if (z2) {
            WindowTotalSizeClass windowTotalSizeClass2 = WindowTotalSizeClass.Compact;
            FragmentContainerView fragmentContainerView = this.mEmptyPageFragment;
            if (windowTotalSizeClass == windowTotalSizeClass2) {
                fragmentContainerView.setVisibility(8);
                FragmentContainerView fragmentContainerView2 = this.mMainFragment;
                fragmentContainerView2.layout(0, 0, fragmentContainerView2.getWidth(), this.mMainFragment.getHeight());
                FragmentContainerView fragmentContainerView3 = this.mSubFragment;
                fragmentContainerView3.layout(0, 0, fragmentContainerView3.getWidth(), this.mSubFragment.getHeight());
                return;
            }
            fragmentContainerView.setVisibility(0);
            this.mEmptyPageFragment.layout(0, 0, this.mSubFragment.getWidth(), this.mSubFragment.getHeight());
            FragmentContainerView fragmentContainerView4 = this.mSubFragment;
            fragmentContainerView4.layout(0, 0, fragmentContainerView4.getWidth(), this.mSubFragment.getHeight());
            this.mDivider.layout(this.mSubFragment.getWidth(), 0, this.mDivider.getWidth() + this.mSubFragment.getWidth(), this.mDivider.getHeight());
            this.mMainFragment.layout(this.mDivider.getWidth() + this.mSubFragment.getWidth(), 0, this.mMainFragment.getWidth() + this.mDivider.getWidth() + this.mSubFragment.getWidth(), this.mMainFragment.getHeight());
            return;
        }
        WindowTotalSizeClass windowTotalSizeClass3 = WindowTotalSizeClass.Compact;
        FragmentContainerView fragmentContainerView5 = this.mEmptyPageFragment;
        if (windowTotalSizeClass == windowTotalSizeClass3) {
            fragmentContainerView5.setVisibility(8);
            FragmentContainerView fragmentContainerView6 = this.mMainFragment;
            fragmentContainerView6.layout(0, 0, fragmentContainerView6.getWidth(), this.mMainFragment.getHeight());
            FragmentContainerView fragmentContainerView7 = this.mSubFragment;
            fragmentContainerView7.layout(0, 0, fragmentContainerView7.getWidth(), this.mSubFragment.getHeight());
            return;
        }
        fragmentContainerView5.setVisibility(0);
        this.mEmptyPageFragment.layout(this.mDivider.getWidth() + this.mMainFragment.getWidth(), 0, this.mSubFragment.getWidth() + this.mDivider.getWidth() + this.mMainFragment.getWidth(), this.mSubFragment.getHeight());
        FragmentContainerView fragmentContainerView8 = this.mMainFragment;
        fragmentContainerView8.layout(0, 0, fragmentContainerView8.getWidth(), this.mMainFragment.getHeight());
        this.mDivider.layout(this.mMainFragment.getWidth(), 0, this.mDivider.getWidth() + this.mMainFragment.getWidth(), this.mDivider.getHeight());
        this.mSubFragment.layout(this.mDivider.getWidth() + this.mMainFragment.getWidth(), 0, this.mSubFragment.getWidth() + this.mDivider.getWidth() + this.mMainFragment.getWidth(), this.mSubFragment.getHeight());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        int iMin;
        int i3;
        int i4;
        super.onMeasure(i, i2);
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        WindowSizeClass.Companion companion = WindowSizeClass.Companion;
        Dp.Companion companion2 = Dp.Companion;
        WindowTotalSizeClass windowTotalSizeClass = companion.calculateFromSize(companion2.pixel2Dp(getContext(), Math.abs(measuredWidth)), companion2.pixel2Dp(getContext(), Math.abs(measuredHeight))).getWindowTotalSizeClass();
        int iMax = (int) Math.max(Math.min(measuredWidth * this.mMainFragmentPercent, this.mMaxMainFragmentWidth), this.mMinMainFragmentWidth);
        if (windowTotalSizeClass == WindowTotalSizeClass.Compact) {
            iMin = measuredWidth;
            i3 = iMin;
            i4 = 0;
        } else {
            iMin = Math.min(Math.max(iMax, this.mMinMainFragmentWidth), this.mMaxMainFragmentWidth);
            i3 = measuredWidth - iMin;
            i4 = this.mGapWidth;
        }
        measureChild(this.mMainFragment, FrameLayout.getChildMeasureSpec(i, 0, Math.min(measuredWidth, iMin)), i2);
        int childMeasureSpec = FrameLayout.getChildMeasureSpec(i, 0, i3);
        measureChild(this.mSubFragment, childMeasureSpec, i2);
        measureChild(this.mEmptyPageFragment, childMeasureSpec, i2);
        measureChild(this.mDivider, FrameLayout.getChildMeasureSpec(i, 0, i4), i2);
    }

    public void setDividerColor(int i) {
        this.mDividerColor = i;
        this.mDivider.setBackgroundColor(i);
    }

    public void setMainFragmentPercent(float f) {
        this.mMainFragmentPercent = f;
        requestLayout();
    }

    public COUIListDetailView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public COUIListDetailView(Context context) {
        this(context, null);
    }
}
