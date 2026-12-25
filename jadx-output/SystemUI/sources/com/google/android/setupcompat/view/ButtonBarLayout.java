package com.google.android.setupcompat.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import com.android.systemui.R;
import com.google.android.setupcompat.partnerconfig.PartnerConfigHelper;
import com.google.android.setupcompat.template.FooterActionButton;
import com.google.android.setupcompat.template.FooterBarMixin;
import com.google.android.setupcompat.template.FooterBarMixin$$ExternalSyntheticLambda5;
import com.google.android.setupcompat.template.FooterBarMixin$$ExternalSyntheticLambda9;
import com.google.android.setupcompat.util.Logger;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collections;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class ButtonBarLayout extends LinearLayout {
    public static final Logger LOG = new Logger("ButtonBarLayout");
    public OnVisibilityChangeListener onVisibilityChangeListener;
    public int originalPaddingLeft;
    public int originalPaddingRight;
    public boolean stacked;
    public boolean stackedButtonForExpressiveStyle;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface OnVisibilityChangeListener {
    }

    public ButtonBarLayout(Context context) {
        super(context);
        this.stacked = false;
    }

    private void setStacked(boolean z) {
        if (this.stacked == z) {
            return;
        }
        this.stacked = z;
        int childCount = getChildCount();
        int i = 0;
        boolean z2 = false;
        int i2 = 0;
        while (i < childCount) {
            View childAt = getChildAt(i);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) childAt.getLayoutParams();
            if (z) {
                childAt.setTag(R.id.suc_customization_original_weight, Float.valueOf(layoutParams.weight));
                layoutParams.weight = 0.0f;
                layoutParams.leftMargin = 0;
            } else {
                Float f = (Float) childAt.getTag(R.id.suc_customization_original_weight);
                if (f != null) {
                    layoutParams.weight = f.floatValue();
                    z2 = z2;
                } else {
                    z2 = true;
                }
                if ((childAt instanceof FooterActionButton) && ((FooterActionButton) childAt).isPrimaryButtonStyle) {
                    i2++;
                }
            }
            childAt.setLayoutParams(layoutParams);
            i++;
            z2 = z2;
        }
        setOrientation(z ? 1 : 0);
        if (z2) {
            LOG.w("Reorder the FooterActionButtons in the container");
            boolean z3 = i2 <= 1;
            ArrayList arrayList = new ArrayList();
            if (z3) {
                arrayList.addAll(Collections.nCopies(3, null));
            }
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt2 = getChildAt(i3);
                if (z3) {
                    boolean z4 = childAt2 instanceof FooterActionButton;
                    if (z4 && ((FooterActionButton) childAt2).isPrimaryButtonStyle) {
                        arrayList.set(2, childAt2);
                    } else if (z4) {
                        arrayList.set(0, childAt2);
                    } else {
                        arrayList.set(1, childAt2);
                    }
                } else if (childAt2 instanceof FooterActionButton) {
                    arrayList.add(getChildAt(i3));
                } else {
                    arrayList.add(1, childAt2);
                }
            }
            for (int i4 = 0; i4 < childCount; i4++) {
                View view = (View) arrayList.get(i4);
                if (view != null) {
                    bringChildToFront(view);
                }
            }
        } else {
            for (int i5 = childCount - 1; i5 >= 0; i5--) {
                bringChildToFront(getChildAt(i5));
            }
        }
        if (!z) {
            if (PartnerConfigHelper.isGlifExpressiveEnabled(getContext())) {
                this.originalPaddingLeft = getPaddingLeft();
                this.originalPaddingRight = getPaddingRight();
            }
            setPadding(this.originalPaddingLeft, getPaddingTop(), this.originalPaddingRight, getPaddingBottom());
            return;
        }
        if (getContext().getResources().getBoolean(R.bool.sucTwoPaneLayoutStyle) && PartnerConfigHelper.isGlifExpressiveEnabled(getContext())) {
            setHorizontalGravity(8388613);
        } else {
            setHorizontalGravity(17);
        }
        this.originalPaddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        this.originalPaddingRight = paddingRight;
        int iMax = Math.max(this.originalPaddingLeft, paddingRight);
        setPadding(iMax, getPaddingTop(), iMax, getPaddingBottom());
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int iMakeMeasureSpec;
        boolean z;
        int size = View.MeasureSpec.getSize(i);
        setStacked(false);
        boolean z2 = true;
        if (View.MeasureSpec.getMode(i) == 1073741824) {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
            z = true;
        } else {
            iMakeMeasureSpec = i;
            z = false;
        }
        super.onMeasure(iMakeMeasureSpec, i2);
        boolean z3 = (size > 0 && getMeasuredWidth() > size) || this.stackedButtonForExpressiveStyle;
        Context context = getContext();
        int childCount = getChildCount();
        int i3 = 0;
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            if ((childAt instanceof FooterActionButton) && ((FooterActionButton) childAt).isPrimaryButtonStyle) {
                i3++;
            }
        }
        if ((i3 == 2 && context.getResources().getConfiguration().smallestScreenWidthDp >= 600 && PartnerConfigHelper.shouldApplyExtendedPartnerConfig(context)) || !z3) {
            z2 = z;
        } else {
            setStacked(true);
        }
        if (z2) {
            super.onMeasure(i, i2);
        }
    }

    public void setOnVisibilityChangeListener(OnVisibilityChangeListener onVisibilityChangeListener) {
        this.onVisibilityChangeListener = onVisibilityChangeListener;
    }

    public void setStackedButtonForExpressiveStyle(boolean z) {
        if (PartnerConfigHelper.isGlifExpressiveEnabled(getContext())) {
            this.stackedButtonForExpressiveStyle = z;
        } else {
            this.stackedButtonForExpressiveStyle = false;
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        if (getVisibility() == i) {
            return;
        }
        super.setVisibility(i);
        OnVisibilityChangeListener onVisibilityChangeListener = this.onVisibilityChangeListener;
        if (onVisibilityChangeListener != null) {
            FooterBarMixin footerBarMixin = ((FooterBarMixin$$ExternalSyntheticLambda5) onVisibilityChangeListener).f$0;
            LinearLayout linearLayout = footerBarMixin.buttonContainer;
            FooterBarMixin$$ExternalSyntheticLambda9 footerBarMixin$$ExternalSyntheticLambda9 = new FooterBarMixin$$ExternalSyntheticLambda9();
            footerBarMixin$$ExternalSyntheticLambda9.f$0 = footerBarMixin;
            footerBarMixin$$ExternalSyntheticLambda9.f$1 = i;
            VarHandle.storeStoreFence();
            linearLayout.post(footerBarMixin$$ExternalSyntheticLambda9);
        }
    }

    public ButtonBarLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.stacked = false;
    }
}
