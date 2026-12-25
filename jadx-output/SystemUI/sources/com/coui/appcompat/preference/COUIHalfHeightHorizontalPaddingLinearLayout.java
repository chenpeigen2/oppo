package com.coui.appcompat.preference;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import com.android.systemui.R;
import com.support.preference.R$styleable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class COUIHalfHeightHorizontalPaddingLinearLayout extends LinearLayout {
    public View mEndView;
    public final int mFixPaddingEnd;
    public View mStartView;

    public COUIHalfHeightHorizontalPaddingLinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mFixPaddingEnd = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIHalfHeightHorizontalPaddingLinearLayout);
        this.mFixPaddingEnd = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) throws Resources.NotFoundException {
        super.onMeasure(i, i2);
        if (getChildCount() == 2) {
            this.mStartView = getChildAt(0);
            this.mEndView = getChildAt(1);
            if (this.mStartView.getMeasuredHeight() < this.mEndView.getMeasuredHeight()) {
                setPadding(getPaddingStart(), 0, getPaddingEnd(), 0);
            }
            int measuredHeight = getMeasuredHeight() / 2;
            if (measuredHeight >= this.mFixPaddingEnd) {
                return;
            }
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) getLayoutParams();
            int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.support_preference_category_layout_title_margin_end_large);
            if (measuredHeight != getPaddingStart() || measuredHeight != getPaddingEnd() || layoutParams.getMarginEnd() == dimensionPixelSize || layoutParams.getMarginEnd() == 0) {
                setPadding(measuredHeight, getPaddingTop(), measuredHeight, getPaddingBottom());
                if (measuredHeight < this.mFixPaddingEnd) {
                    layoutParams.setMarginEnd((layoutParams.getMarginEnd() + this.mFixPaddingEnd) - measuredHeight);
                    setLayoutParams(layoutParams);
                }
                super.onMeasure(i, i2);
            }
        }
    }

    public COUIHalfHeightHorizontalPaddingLinearLayout(Context context) {
        super(context);
        this.mFixPaddingEnd = 0;
    }
}
