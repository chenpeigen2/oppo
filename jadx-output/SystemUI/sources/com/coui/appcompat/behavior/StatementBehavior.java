package com.coui.appcompat.behavior;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.android.systemui.R;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class StatementBehavior extends CoordinatorLayout.Behavior {
    public View mChild;
    public View mDivider;
    public int mDividerAlphaChangeEndY;
    public final int mDividerAlphaChangeOffset;
    public float mDividerAlphaRange;
    public int mDividerInitWidth;
    public ViewGroup.LayoutParams mDividerParams;
    public int mDividerWidthChangeEndY;
    public int mDividerWidthChangeInitY;
    public final int mDividerWidthChangeOffset;
    public int mListFirstChildInitY;
    public final int[] mLocation;
    public int mLocationY;
    public final int mMarginLeftRight;
    public int mNewOffset;
    public final Resources mResources;
    public View mScrollView;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coui.appcompat.behavior.StatementBehavior$1, reason: invalid class name */
    public final class AnonymousClass1 implements View.OnScrollChangeListener {
        public /* synthetic */ StatementBehavior this$0;

        @Override // android.view.View.OnScrollChangeListener
        public final void onScrollChange(View view, int i, int i2, int i3, int i4) {
            StatementBehavior statementBehavior = this.this$0;
            int[] iArr = statementBehavior.mLocation;
            statementBehavior.mChild = null;
            View view2 = statementBehavior.mScrollView;
            if (view2 instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view2;
                if (viewGroup.getChildCount() > 0) {
                    int i5 = 0;
                    while (true) {
                        if (i5 >= viewGroup.getChildCount()) {
                            break;
                        }
                        if (viewGroup.getChildAt(i5).getVisibility() == 0) {
                            statementBehavior.mChild = viewGroup.getChildAt(i5);
                            break;
                        }
                        i5++;
                    }
                }
            }
            if (statementBehavior.mChild == null) {
                statementBehavior.mChild = statementBehavior.mScrollView;
            }
            statementBehavior.mChild.getLocationOnScreen(iArr);
            int i6 = iArr[1];
            statementBehavior.mLocationY = i6;
            statementBehavior.mNewOffset = 0;
            if (i6 < statementBehavior.mDividerAlphaChangeEndY) {
                statementBehavior.mNewOffset = statementBehavior.mDividerAlphaChangeOffset;
            } else {
                int i7 = statementBehavior.mListFirstChildInitY;
                if (i6 > i7) {
                    statementBehavior.mNewOffset = 0;
                } else {
                    statementBehavior.mNewOffset = i7 - i6;
                }
            }
            int i8 = statementBehavior.mNewOffset;
            if (statementBehavior.mDividerAlphaRange <= 1.0f) {
                float fAbs = Math.abs(i8) / statementBehavior.mDividerAlphaChangeOffset;
                statementBehavior.mDividerAlphaRange = fAbs;
                statementBehavior.mDivider.setAlpha(fAbs);
            }
            int i9 = statementBehavior.mLocationY;
            if (i9 < statementBehavior.mDividerWidthChangeEndY) {
                statementBehavior.mNewOffset = statementBehavior.mDividerWidthChangeOffset;
            } else {
                int i10 = statementBehavior.mDividerWidthChangeInitY;
                if (i9 > i10) {
                    statementBehavior.mNewOffset = 0;
                } else {
                    statementBehavior.mNewOffset = i10 - i9;
                }
            }
            ViewGroup.LayoutParams layoutParams = statementBehavior.mDividerParams;
            layoutParams.width = (int) MonoSpline$$ExternalSyntheticOutline0.m(1.0f, Math.abs(statementBehavior.mNewOffset) / statementBehavior.mDividerWidthChangeOffset, statementBehavior.mMarginLeftRight, statementBehavior.mDividerInitWidth);
            statementBehavior.mDivider.setLayoutParams(layoutParams);
        }
    }

    public StatementBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mLocation = new int[2];
        Resources resources = context.getResources();
        this.mResources = resources;
        this.mMarginLeftRight = resources.getDimensionPixelOffset(R.dimen.preference_divider_margin_horizontal) * 2;
        this.mDividerAlphaChangeOffset = this.mResources.getDimensionPixelOffset(R.dimen.preference_line_alpha_range_change_offset);
        this.mDividerWidthChangeOffset = this.mResources.getDimensionPixelOffset(R.dimen.preference_divider_width_change_offset);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i, int i2) {
        if (this.mListFirstChildInitY <= 0) {
            int[] iArr = this.mLocation;
            view.getLocationOnScreen(iArr);
            this.mListFirstChildInitY = iArr[1];
            this.mScrollView = view3;
            View viewFindViewById = view.findViewById(R.id.divider_line);
            this.mDivider = viewFindViewById;
            this.mDividerInitWidth = viewFindViewById.getWidth();
            this.mDividerParams = this.mDivider.getLayoutParams();
            int i3 = this.mListFirstChildInitY;
            this.mDividerAlphaChangeEndY = i3 - this.mDividerAlphaChangeOffset;
            int dimensionPixelOffset = i3 - this.mResources.getDimensionPixelOffset(R.dimen.preference_divider_width_start_count_offset);
            this.mDividerWidthChangeInitY = dimensionPixelOffset;
            this.mDividerWidthChangeEndY = dimensionPixelOffset - this.mDividerWidthChangeOffset;
        }
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        view3.setOnScrollChangeListener(anonymousClass1);
        return false;
    }

    public StatementBehavior() {
        this.mLocation = new int[2];
    }
}
