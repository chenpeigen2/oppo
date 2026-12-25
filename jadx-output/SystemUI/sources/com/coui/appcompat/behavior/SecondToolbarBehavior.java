package com.coui.appcompat.behavior;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.android.systemui.R;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class SecondToolbarBehavior extends CoordinatorLayout.Behavior implements AbsListView.OnScrollListener {
    public View mChild;
    public final int mCountOffset;
    public View mDivider;
    public int mDividerAlphaChangeEndY;
    public final int mDividerAlphaChangeOffset;
    public float mDividerAlphaRange;
    public ViewGroup.LayoutParams mDividerParams;
    public int mDividerWidthChangeEndY;
    public int mDividerWidthChangeInitY;
    public final int mDividerWidthChangeOffset;
    public final boolean mIsImmerSiveTheme;
    public int mListFirstChildInitY;
    public final int[] mLocation;
    public final int mMarginLeftRight;
    public int mNewOffset;
    public final Resources mResources;
    public View mScrollView;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coui.appcompat.behavior.SecondToolbarBehavior$1, reason: invalid class name */
    public final class AnonymousClass1 implements View.OnScrollChangeListener {
        public /* synthetic */ SecondToolbarBehavior this$0;

        @Override // android.view.View.OnScrollChangeListener
        public final void onScrollChange(View view, int i, int i2, int i3, int i4) {
            this.this$0.onListScroll();
        }
    }

    public SecondToolbarBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mLocation = new int[2];
        Resources resources = context.getResources();
        this.mResources = resources;
        this.mMarginLeftRight = resources.getDimensionPixelOffset(R.dimen.preference_divider_margin_horizontal);
        this.mDividerAlphaChangeOffset = this.mResources.getDimensionPixelOffset(R.dimen.preference_line_alpha_range_change_offset);
        this.mDividerWidthChangeOffset = this.mResources.getDimensionPixelOffset(R.dimen.preference_divider_width_change_offset);
        this.mCountOffset = this.mResources.getDimensionPixelOffset(R.dimen.preference_divider_width_start_count_offset);
        this.mIsImmerSiveTheme = this.mResources.getBoolean(R.bool.is_dialog_preference_immersive);
    }

    public final void onListScroll() {
        this.mChild = null;
        View view = this.mScrollView;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (viewGroup.getChildCount() > 0) {
                int i = 0;
                while (true) {
                    if (i >= viewGroup.getChildCount()) {
                        break;
                    }
                    if (viewGroup.getChildAt(i).getVisibility() == 0) {
                        this.mChild = viewGroup.getChildAt(i);
                        break;
                    }
                    i++;
                }
            }
        }
        if (this.mChild == null) {
            this.mChild = this.mScrollView;
        }
        this.mChild.getLocationOnScreen(this.mLocation);
        int i2 = this.mLocation[1];
        int[] iArr = new int[2];
        this.mScrollView.getRootView().getLocationOnScreen(iArr);
        int i3 = iArr[1];
        if (i3 != 0) {
            i2 -= i3;
        }
        this.mNewOffset = 0;
        if (i2 < this.mDividerAlphaChangeEndY) {
            this.mNewOffset = this.mDividerAlphaChangeOffset;
        } else {
            int i4 = this.mListFirstChildInitY;
            if (i2 > i4) {
                this.mNewOffset = 0;
            } else {
                this.mNewOffset = i4 - i2;
            }
        }
        int i5 = this.mNewOffset;
        if (this.mDividerAlphaRange <= 1.0f) {
            float fAbs = Math.abs(i5) / this.mDividerAlphaChangeOffset;
            this.mDividerAlphaRange = fAbs;
            this.mDivider.setAlpha(fAbs);
        }
        if (i2 < this.mDividerWidthChangeEndY) {
            this.mNewOffset = this.mDividerWidthChangeOffset;
        } else {
            int i6 = this.mDividerWidthChangeInitY;
            if (i2 > i6) {
                this.mNewOffset = 0;
            } else {
                this.mNewOffset = i6 - i2;
            }
        }
        float fAbs2 = Math.abs(this.mNewOffset) / this.mDividerWidthChangeOffset;
        ViewGroup.LayoutParams layoutParams = this.mDividerParams;
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            int i7 = (int) ((1.0f - fAbs2) * this.mMarginLeftRight);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.leftMargin = i7;
            marginLayoutParams.rightMargin = i7;
        }
        this.mDivider.setLayoutParams(layoutParams);
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScroll(AbsListView absListView, int i, int i2, int i3) {
        onListScroll();
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScrollStateChanged(AbsListView absListView, int i) {
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i, int i2) {
        ViewGroup viewGroup = (ViewGroup) view;
        boolean z = (i & 2) != 0 && coordinatorLayout.getHeight() - view2.getHeight() <= viewGroup.getHeight();
        if (!this.mIsImmerSiveTheme && z) {
            if (this.mListFirstChildInitY <= 0) {
                this.mScrollView = view3;
                this.mDivider = viewGroup.findViewById(R.id.divider_line);
            }
            int measuredHeight = viewGroup.getMeasuredHeight();
            this.mListFirstChildInitY = measuredHeight;
            this.mDividerAlphaChangeEndY = measuredHeight - this.mDividerAlphaChangeOffset;
            int i3 = measuredHeight - this.mCountOffset;
            this.mDividerWidthChangeInitY = i3;
            this.mDividerWidthChangeEndY = i3 - this.mDividerWidthChangeOffset;
            this.mDivider.getWidth();
            this.mDividerParams = this.mDivider.getLayoutParams();
            viewGroup.getMeasuredWidth();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = this;
            VarHandle.storeStoreFence();
            view3.setOnScrollChangeListener(anonymousClass1);
        }
        return false;
    }

    public SecondToolbarBehavior() {
        this.mLocation = new int[2];
    }
}
