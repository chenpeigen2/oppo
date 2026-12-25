package com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.utils;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.android.systemui.R;
import com.coui.appcompat.tablayout.COUITabLayout;
import com.coui.appcompat.viewpager.COUIViewPager2;
import com.google.android.material.appbar.AppBarLayout;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SmallTabBehavior extends CoordinatorLayout.Behavior implements AbsListView.OnScrollListener {
    public static final Companion Companion = new Companion();
    private static final String TAG = "SmallTabBehavior";
    private View mChild;
    private View mDivider;
    public final int mDividerAlphaChangeOffset;
    private FrameLayout.LayoutParams mDividerParams;
    public final int mDividerWidthChangeOffset;
    private final int[] mLocation;
    private RecyclerView.LayoutManager mManager;
    public final int mMarginLeftRight;
    private final Resources mResources;
    private View mScrollView;
    private COUITabLayout mTabLayout;
    private COUIViewPager2 mViewPager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public SmallTabBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mLocation = new int[2];
        Resources resources = context.getResources();
        this.mDividerAlphaChangeOffset = resources.getDimensionPixelOffset(R.dimen.line_alpha_range_change_offset);
        this.mDividerWidthChangeOffset = resources.getDimensionPixelOffset(R.dimen.divider_width_change_offset);
        this.mMarginLeftRight = resources.getDimensionPixelOffset(R.dimen.common_margin);
        this.mResources = resources;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView absListView, int i, int i2, int i3) {
        if (this.mDivider == null) {
            return;
        }
        FrameLayout.LayoutParams layoutParams = null;
        this.mChild = null;
        View view = this.mScrollView;
        int i4 = 0;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (viewGroup.getChildCount() > 0) {
                int childCount = viewGroup.getChildCount();
                int i5 = 0;
                while (true) {
                    if (i5 >= childCount) {
                        break;
                    }
                    if (viewGroup.getChildAt(i5).getVisibility() == 0) {
                        this.mChild = viewGroup.getChildAt(i5);
                        break;
                    }
                    i5++;
                }
            }
        }
        if (this.mChild == null) {
            this.mChild = this.mScrollView;
        }
        View view2 = this.mChild;
        if (view2 != null) {
            view2.getLocationOnScreen(this.mLocation);
        }
        int i6 = this.mLocation[1];
        int i7 = i6 < 0 ? this.mDividerAlphaChangeOffset : i6 > 0 ? 0 : 0 - i6;
        if (i6 > 0) {
            float fAbs = Math.abs(i7) / this.mDividerAlphaChangeOffset;
            View view3 = this.mDivider;
            if (view3 != null) {
                view3.setAlpha(fAbs);
            }
        } else {
            View view4 = this.mDivider;
            if (view4 != null) {
                view4.setAlpha(1.0f);
            }
        }
        if (i6 < 0) {
            i4 = this.mDividerWidthChangeOffset;
        } else if (i6 <= 0) {
            i4 = 0 - i6;
        }
        if (i6 > 0) {
            FrameLayout.LayoutParams layoutParams2 = this.mDividerParams;
            if (layoutParams2 != null) {
                int i8 = this.mMarginLeftRight;
                layoutParams2.setMargins(i8, layoutParams2.topMargin, i8, layoutParams2.bottomMargin);
                layoutParams = layoutParams2;
            }
            View view5 = this.mDivider;
            if (view5 != null) {
                view5.setLayoutParams(layoutParams);
                return;
            }
            return;
        }
        float fAbs2 = Math.abs(i4) / this.mDividerWidthChangeOffset;
        FrameLayout.LayoutParams layoutParams3 = this.mDividerParams;
        if (layoutParams3 != null) {
            int i9 = (int) ((1.0f - fAbs2) * this.mMarginLeftRight);
            layoutParams3.setMargins(i9, layoutParams3.topMargin, i9, layoutParams3.bottomMargin);
            layoutParams = layoutParams3;
        }
        View view6 = this.mDivider;
        if (view6 != null) {
            view6.setLayoutParams(layoutParams);
        }
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i) {
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, View view2, int i, int i2) {
        return false;
    }
}
