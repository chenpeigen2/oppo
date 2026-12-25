package com.android.systemui.statusbar.notification.promoted;

import android.content.Context;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import androidx.tracing.Trace;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class FrameLayoutWithMaxHeight extends FrameLayout {
    public int maxHeight;

    public FrameLayoutWithMaxHeight(int i, Context context) {
        super(context);
        this.maxHeight = i;
    }

    public final int getMaxHeight() {
        return this.maxHeight;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int iMakeMeasureSpec;
        Trace.beginSection("AODPromotedNotif#onMeasure");
        try {
            if (getChildCount() != 1) {
                Log.wtf("AODPromotedNotification", "Should contain exactly one child.");
                super.onMeasure(i, i2);
                return;
            }
            int paddingStart = getPaddingStart() + getPaddingEnd();
            int paddingTop = getPaddingTop() + getPaddingBottom();
            int size = View.MeasureSpec.getSize(i);
            int mode = View.MeasureSpec.getMode(i2);
            int size2 = View.MeasureSpec.getSize(i2);
            int i3 = this.maxHeight;
            if (mode != 0 && i3 > size2) {
                i3 = size2;
            }
            View childAt = getChildAt(0);
            int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
            Integer numValueOf = Integer.valueOf(childAt.getLayoutParams().height);
            if (numValueOf.intValue() < 0) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                int iIntValue = numValueOf.intValue();
                if (i3 > iIntValue) {
                    i3 = iIntValue;
                }
                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i3, 1073741824);
            } else {
                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i3, Integer.MIN_VALUE);
            }
            measureChildWithMargins(childAt, iMakeMeasureSpec2, paddingStart, iMakeMeasureSpec, paddingTop);
            int measuredHeight = childAt.getMeasuredHeight();
            int size3 = View.MeasureSpec.getSize(i);
            if (mode != 0) {
                if (measuredHeight <= size2) {
                    size2 = measuredHeight;
                }
                measuredHeight = size2;
            }
            setMeasuredDimension(size3, measuredHeight);
        } finally {
            android.os.Trace.endSection();
        }
    }

    public final void setMaxHeight(int i) {
        if (this.maxHeight != i) {
            this.maxHeight = i;
            requestLayout();
        }
    }
}
