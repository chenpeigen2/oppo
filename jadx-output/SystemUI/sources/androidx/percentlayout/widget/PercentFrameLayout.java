package androidx.percentlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.percentlayout.R$styleable;
import androidx.percentlayout.widget.PercentLayoutHelper;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public class PercentFrameLayout extends FrameLayout {
    public final PercentLayoutHelper mHelper;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class LayoutParams extends FrameLayout.LayoutParams implements PercentLayoutHelper.PercentLayoutParams {
        public PercentLayoutHelper.PercentLayoutInfo mPercentLayoutInfo;

        public LayoutParams(Context context, AttributeSet attributeSet) {
            PercentLayoutHelper.PercentLayoutInfo percentLayoutInfo;
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.PercentLayout_Layout);
            float fraction = typedArrayObtainStyledAttributes.getFraction(9, 1, 1, -1.0f);
            if (fraction != -1.0f) {
                percentLayoutInfo = new PercentLayoutHelper.PercentLayoutInfo();
                percentLayoutInfo.widthPercent = fraction;
            } else {
                percentLayoutInfo = null;
            }
            float fraction2 = typedArrayObtainStyledAttributes.getFraction(1, 1, 1, -1.0f);
            if (fraction2 != -1.0f) {
                percentLayoutInfo = percentLayoutInfo == null ? new PercentLayoutHelper.PercentLayoutInfo() : percentLayoutInfo;
                percentLayoutInfo.heightPercent = fraction2;
            }
            float fraction3 = typedArrayObtainStyledAttributes.getFraction(5, 1, 1, -1.0f);
            if (fraction3 != -1.0f) {
                percentLayoutInfo = percentLayoutInfo == null ? new PercentLayoutHelper.PercentLayoutInfo() : percentLayoutInfo;
                percentLayoutInfo.leftMarginPercent = fraction3;
                percentLayoutInfo.topMarginPercent = fraction3;
                percentLayoutInfo.rightMarginPercent = fraction3;
                percentLayoutInfo.bottomMarginPercent = fraction3;
            }
            float fraction4 = typedArrayObtainStyledAttributes.getFraction(4, 1, 1, -1.0f);
            if (fraction4 != -1.0f) {
                percentLayoutInfo = percentLayoutInfo == null ? new PercentLayoutHelper.PercentLayoutInfo() : percentLayoutInfo;
                percentLayoutInfo.leftMarginPercent = fraction4;
            }
            float fraction5 = typedArrayObtainStyledAttributes.getFraction(8, 1, 1, -1.0f);
            if (fraction5 != -1.0f) {
                percentLayoutInfo = percentLayoutInfo == null ? new PercentLayoutHelper.PercentLayoutInfo() : percentLayoutInfo;
                percentLayoutInfo.topMarginPercent = fraction5;
            }
            float fraction6 = typedArrayObtainStyledAttributes.getFraction(6, 1, 1, -1.0f);
            if (fraction6 != -1.0f) {
                percentLayoutInfo = percentLayoutInfo == null ? new PercentLayoutHelper.PercentLayoutInfo() : percentLayoutInfo;
                percentLayoutInfo.rightMarginPercent = fraction6;
            }
            float fraction7 = typedArrayObtainStyledAttributes.getFraction(2, 1, 1, -1.0f);
            if (fraction7 != -1.0f) {
                percentLayoutInfo = percentLayoutInfo == null ? new PercentLayoutHelper.PercentLayoutInfo() : percentLayoutInfo;
                percentLayoutInfo.bottomMarginPercent = fraction7;
            }
            float fraction8 = typedArrayObtainStyledAttributes.getFraction(7, 1, 1, -1.0f);
            if (fraction8 != -1.0f) {
                percentLayoutInfo = percentLayoutInfo == null ? new PercentLayoutHelper.PercentLayoutInfo() : percentLayoutInfo;
                percentLayoutInfo.startMarginPercent = fraction8;
            }
            float fraction9 = typedArrayObtainStyledAttributes.getFraction(3, 1, 1, -1.0f);
            if (fraction9 != -1.0f) {
                percentLayoutInfo = percentLayoutInfo == null ? new PercentLayoutHelper.PercentLayoutInfo() : percentLayoutInfo;
                percentLayoutInfo.endMarginPercent = fraction9;
            }
            float fraction10 = typedArrayObtainStyledAttributes.getFraction(0, 1, 1, -1.0f);
            if (fraction10 != -1.0f) {
                percentLayoutInfo = percentLayoutInfo == null ? new PercentLayoutHelper.PercentLayoutInfo() : percentLayoutInfo;
                percentLayoutInfo.aspectRatio = fraction10;
            }
            typedArrayObtainStyledAttributes.recycle();
            this.mPercentLayoutInfo = percentLayoutInfo;
        }

        @Override // androidx.percentlayout.widget.PercentLayoutHelper.PercentLayoutParams
        public PercentLayoutHelper.PercentLayoutInfo getPercentLayoutInfo() {
            if (this.mPercentLayoutInfo == null) {
                this.mPercentLayoutInfo = new PercentLayoutHelper.PercentLayoutInfo();
            }
            return this.mPercentLayoutInfo;
        }

        @Override // android.view.ViewGroup.LayoutParams
        public final void setBaseAttributes(TypedArray typedArray, int i, int i2) {
            ((ViewGroup.LayoutParams) this).width = typedArray.getLayoutDimension(i, 0);
            ((ViewGroup.LayoutParams) this).height = typedArray.getLayoutDimension(i2, 0);
        }
    }

    public PercentFrameLayout(Context context) {
        super(context);
        this.mHelper = new PercentLayoutHelper(this);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-1, -1);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        PercentLayoutHelper.PercentLayoutInfo percentLayoutInfo;
        super.onLayout(z, i, i2, i3, i4);
        PercentLayoutHelper percentLayoutHelper = this.mHelper;
        int childCount = percentLayoutHelper.mHost.getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            ViewGroup.LayoutParams layoutParams = percentLayoutHelper.mHost.getChildAt(i5).getLayoutParams();
            if ((layoutParams instanceof PercentLayoutHelper.PercentLayoutParams) && (percentLayoutInfo = ((PercentLayoutHelper.PercentLayoutParams) layoutParams).getPercentLayoutInfo()) != null) {
                PercentLayoutHelper.PercentMarginLayoutParams percentMarginLayoutParams = percentLayoutInfo.mPreservedParams;
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    if (!percentMarginLayoutParams.mIsWidthComputedFromAspectRatio) {
                        ((ViewGroup.LayoutParams) marginLayoutParams).width = ((ViewGroup.MarginLayoutParams) percentMarginLayoutParams).width;
                    }
                    if (!percentMarginLayoutParams.mIsHeightComputedFromAspectRatio) {
                        ((ViewGroup.LayoutParams) marginLayoutParams).height = ((ViewGroup.MarginLayoutParams) percentMarginLayoutParams).height;
                    }
                    percentMarginLayoutParams.mIsWidthComputedFromAspectRatio = false;
                    percentMarginLayoutParams.mIsHeightComputedFromAspectRatio = false;
                    marginLayoutParams.leftMargin = ((ViewGroup.MarginLayoutParams) percentMarginLayoutParams).leftMargin;
                    marginLayoutParams.topMargin = ((ViewGroup.MarginLayoutParams) percentMarginLayoutParams).topMargin;
                    marginLayoutParams.rightMargin = ((ViewGroup.MarginLayoutParams) percentMarginLayoutParams).rightMargin;
                    marginLayoutParams.bottomMargin = ((ViewGroup.MarginLayoutParams) percentMarginLayoutParams).bottomMargin;
                    marginLayoutParams.setMarginStart(percentMarginLayoutParams.getMarginStart());
                    marginLayoutParams.setMarginEnd(percentMarginLayoutParams.getMarginEnd());
                } else {
                    if (!percentMarginLayoutParams.mIsWidthComputedFromAspectRatio) {
                        layoutParams.width = ((ViewGroup.MarginLayoutParams) percentMarginLayoutParams).width;
                    }
                    if (!percentMarginLayoutParams.mIsHeightComputedFromAspectRatio) {
                        layoutParams.height = ((ViewGroup.MarginLayoutParams) percentMarginLayoutParams).height;
                    }
                    percentMarginLayoutParams.mIsWidthComputedFromAspectRatio = false;
                    percentMarginLayoutParams.mIsHeightComputedFromAspectRatio = false;
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        PercentLayoutHelper.PercentLayoutInfo percentLayoutInfo;
        PercentLayoutHelper.PercentLayoutInfo percentLayoutInfo2;
        boolean z;
        PercentLayoutHelper percentLayoutHelper = this.mHelper;
        percentLayoutHelper.getClass();
        int size = View.MeasureSpec.getSize(i);
        PercentFrameLayout percentFrameLayout = percentLayoutHelper.mHost;
        int paddingLeft = (size - percentFrameLayout.getPaddingLeft()) - percentFrameLayout.getPaddingRight();
        int size2 = (View.MeasureSpec.getSize(i2) - percentFrameLayout.getPaddingTop()) - percentFrameLayout.getPaddingBottom();
        int childCount = percentFrameLayout.getChildCount();
        int i3 = 0;
        while (true) {
            boolean z2 = true;
            if (i3 >= childCount) {
                break;
            }
            View childAt = percentFrameLayout.getChildAt(i3);
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            if ((layoutParams instanceof PercentLayoutHelper.PercentLayoutParams) && (percentLayoutInfo2 = ((PercentLayoutHelper.PercentLayoutParams) layoutParams).getPercentLayoutInfo()) != null) {
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    percentLayoutInfo2.fillLayoutParams(marginLayoutParams, paddingLeft, size2);
                    PercentLayoutHelper.PercentMarginLayoutParams percentMarginLayoutParams = percentLayoutInfo2.mPreservedParams;
                    ((ViewGroup.MarginLayoutParams) percentMarginLayoutParams).leftMargin = marginLayoutParams.leftMargin;
                    ((ViewGroup.MarginLayoutParams) percentMarginLayoutParams).topMargin = marginLayoutParams.topMargin;
                    ((ViewGroup.MarginLayoutParams) percentMarginLayoutParams).rightMargin = marginLayoutParams.rightMargin;
                    ((ViewGroup.MarginLayoutParams) percentMarginLayoutParams).bottomMargin = marginLayoutParams.bottomMargin;
                    percentMarginLayoutParams.setMarginStart(marginLayoutParams.getMarginStart());
                    percentMarginLayoutParams.setMarginEnd(marginLayoutParams.getMarginEnd());
                    float f = percentLayoutInfo2.leftMarginPercent;
                    if (f >= 0.0f) {
                        marginLayoutParams.leftMargin = Math.round(paddingLeft * f);
                    }
                    float f2 = percentLayoutInfo2.topMarginPercent;
                    if (f2 >= 0.0f) {
                        marginLayoutParams.topMargin = Math.round(size2 * f2);
                    }
                    float f3 = percentLayoutInfo2.rightMarginPercent;
                    if (f3 >= 0.0f) {
                        marginLayoutParams.rightMargin = Math.round(paddingLeft * f3);
                    }
                    float f4 = percentLayoutInfo2.bottomMarginPercent;
                    if (f4 >= 0.0f) {
                        marginLayoutParams.bottomMargin = Math.round(size2 * f4);
                    }
                    float f5 = percentLayoutInfo2.startMarginPercent;
                    if (f5 >= 0.0f) {
                        marginLayoutParams.setMarginStart(Math.round(paddingLeft * f5));
                        z = true;
                    } else {
                        z = false;
                    }
                    float f6 = percentLayoutInfo2.endMarginPercent;
                    if (f6 >= 0.0f) {
                        marginLayoutParams.setMarginEnd(Math.round(paddingLeft * f6));
                    } else {
                        z2 = z;
                    }
                    if (z2) {
                        marginLayoutParams.resolveLayoutDirection(childAt.getLayoutDirection());
                    }
                } else {
                    percentLayoutInfo2.fillLayoutParams(layoutParams, paddingLeft, size2);
                }
            }
            i3++;
        }
        super.onMeasure(i, i2);
        PercentLayoutHelper percentLayoutHelper2 = this.mHelper;
        int childCount2 = percentLayoutHelper2.mHost.getChildCount();
        boolean z3 = false;
        for (int i4 = 0; i4 < childCount2; i4++) {
            View childAt2 = percentLayoutHelper2.mHost.getChildAt(i4);
            ViewGroup.LayoutParams layoutParams2 = childAt2.getLayoutParams();
            if ((layoutParams2 instanceof PercentLayoutHelper.PercentLayoutParams) && (percentLayoutInfo = ((PercentLayoutHelper.PercentLayoutParams) layoutParams2).getPercentLayoutInfo()) != null) {
                PercentLayoutHelper.PercentMarginLayoutParams percentMarginLayoutParams2 = percentLayoutInfo.mPreservedParams;
                if ((childAt2.getMeasuredWidthAndState() & (-16777216)) == 16777216 && percentLayoutInfo.widthPercent >= 0.0f && ((ViewGroup.MarginLayoutParams) percentMarginLayoutParams2).width == -2) {
                    layoutParams2.width = -2;
                    z3 = true;
                }
                if ((childAt2.getMeasuredHeightAndState() & (-16777216)) == 16777216 && percentLayoutInfo.heightPercent >= 0.0f && ((ViewGroup.MarginLayoutParams) percentMarginLayoutParams2).height == -2) {
                    layoutParams2.height = -2;
                    z3 = true;
                }
            }
        }
        if (z3) {
            super.onMeasure(i, i2);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final FrameLayout.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-1, -1);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    public PercentFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mHelper = new PercentLayoutHelper(this);
    }

    public PercentFrameLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mHelper = new PercentLayoutHelper(this);
    }
}
