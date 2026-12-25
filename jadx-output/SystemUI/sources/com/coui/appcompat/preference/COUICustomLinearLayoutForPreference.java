package com.coui.appcompat.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.android.systemui.R;
import com.support.preference.R$styleable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class COUICustomLinearLayoutForPreference extends LinearLayout {
    public final boolean mAHavePriority;
    public final boolean mBStickToC;
    public final int mDefaultMarginEnd;
    public final int mMessageLayoutMarginEndInRight;
    public final int mReddotMarginEndInRightHasAssignment;
    public final int mReddotMarginEndInRightNoAssignment;
    public final boolean mSetMessageLayoutMarginEnd;
    public final int mViewLowPriorityMinWidth;
    public View viewA;
    public View viewB;
    public View viewC;

    public COUICustomLinearLayoutForPreference(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mBStickToC = true;
        this.mAHavePriority = true;
        this.mSetMessageLayoutMarginEnd = true;
        setOrientation(0);
        this.mReddotMarginEndInRightNoAssignment = getContext().getResources().getDimensionPixelSize(R.dimen.support_preference_reddot_margin_end_in_right_noassignment);
        this.mReddotMarginEndInRightHasAssignment = getContext().getResources().getDimensionPixelSize(R.dimen.support_preference_reddot_margin_end_in_right_hasassignment);
        this.mMessageLayoutMarginEndInRight = getContext().getResources().getDimensionPixelSize(R.dimen.support_preference_title_margin_end_in_right);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUICustomLinearLayoutForPreference, i, 0);
        this.mDefaultMarginEnd = typedArrayObtainStyledAttributes.getDimensionPixelOffset(3, 0);
        this.mBStickToC = typedArrayObtainStyledAttributes.getBoolean(1, this.mBStickToC);
        this.mAHavePriority = typedArrayObtainStyledAttributes.getBoolean(0, this.mAHavePriority);
        this.mSetMessageLayoutMarginEnd = typedArrayObtainStyledAttributes.getBoolean(2, this.mSetMessageLayoutMarginEnd);
        typedArrayObtainStyledAttributes.recycle();
        this.mViewLowPriorityMinWidth = context.getResources().getDimensionPixelSize(R.dimen.assignment_in_right_low_priority_min_width);
    }

    public static int getMarginHeight(View view) {
        if (view.getVisibility() != 8) {
            return ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).topMargin + ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).bottomMargin;
        }
        return 0;
    }

    public static int getMarginLeft(View view) {
        if (view.getVisibility() != 8) {
            return ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).leftMargin;
        }
        return 0;
    }

    public static int getMarginTop(View view) {
        if (view.getVisibility() != 8) {
            return ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).topMargin;
        }
        return 0;
    }

    public static int getMarginWidth(View view) {
        if (view.getVisibility() != 8) {
            return ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).leftMargin + ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).rightMargin;
        }
        return 0;
    }

    public static int getRealHeight(View view) {
        if (view.getVisibility() != 8) {
            return view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).topMargin + ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).bottomMargin;
        }
        return 0;
    }

    public static int getRealWidthWithMargin(View view) {
        if (view.getVisibility() != 8) {
            return view.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).leftMargin + ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).rightMargin;
        }
        return 0;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int realWidthWithMargin;
        int realWidthWithMargin2;
        int paddingLeft = getPaddingLeft();
        int measuredWidth = getMeasuredWidth() - getPaddingRight();
        int paddingTop = getPaddingTop();
        int measuredHeight = (getMeasuredHeight() - getPaddingBottom()) - paddingTop;
        int realHeight = ((measuredHeight - getRealHeight(this.viewA)) / 2) + paddingTop;
        int realHeight2 = ((measuredHeight - getRealHeight(this.viewC)) / 2) + paddingTop;
        int realHeight3 = ((measuredHeight - getRealHeight(this.viewB)) / 2) + paddingTop;
        if (getLayoutDirection() == 1) {
            int realWidthWithMargin3 = measuredWidth - getRealWidthWithMargin(this.viewA);
            realWidthWithMargin2 = this.mBStickToC ? getRealWidthWithMargin(this.viewC) + paddingLeft : realWidthWithMargin3 - getRealWidthWithMargin(this.viewB);
            realWidthWithMargin = paddingLeft;
            paddingLeft = realWidthWithMargin3;
        } else {
            realWidthWithMargin = measuredWidth - getRealWidthWithMargin(this.viewC);
            realWidthWithMargin2 = this.mBStickToC ? realWidthWithMargin - getRealWidthWithMargin(this.viewB) : getRealWidthWithMargin(this.viewA) + paddingLeft;
        }
        View view = this.viewA;
        view.layout(getMarginLeft(view) + paddingLeft, getMarginTop(this.viewA) + realHeight, (getRealWidthWithMargin(this.viewA) + (getMarginLeft(this.viewA) + paddingLeft)) - getMarginWidth(this.viewA), (getRealHeight(this.viewA) + (getMarginTop(this.viewA) + realHeight)) - getMarginHeight(this.viewA));
        View view2 = this.viewC;
        view2.layout(getMarginLeft(view2) + realWidthWithMargin, getMarginTop(this.viewC) + realHeight2, (getRealWidthWithMargin(this.viewC) + (getMarginLeft(this.viewC) + realWidthWithMargin)) - getMarginWidth(this.viewC), (getRealHeight(this.viewC) + (getMarginTop(this.viewC) + realHeight2)) - getMarginHeight(this.viewC));
        View view3 = this.viewB;
        view3.layout(getMarginLeft(view3) + realWidthWithMargin2, getMarginTop(this.viewB) + realHeight3, (getRealWidthWithMargin(this.viewB) + (getMarginLeft(this.viewB) + realWidthWithMargin2)) - getMarginWidth(this.viewB), (getRealHeight(this.viewB) + (getMarginTop(this.viewB) + realHeight3)) - getMarginHeight(this.viewB));
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00ae  */
    @Override // android.widget.LinearLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMeasure(int r11, int r12) {
        /*
            Method dump skipped, instructions count: 651
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.preference.COUICustomLinearLayoutForPreference.onMeasure(int, int):void");
    }

    public COUICustomLinearLayoutForPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public COUICustomLinearLayoutForPreference(Context context) {
        this(context, null);
    }
}
