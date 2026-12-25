package com.android.systemui.statusbar.chips.ui.view;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import com.android.systemui.animation.view.LaunchableLinearLayout;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ChipBackgroundContainer extends LaunchableLinearLayout {
    private Function0 maxHeightFetcher;

    public ChipBackgroundContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public final Function0 getMaxHeightFetcher() {
        return this.maxHeightFetcher;
    }

    @Override // com.android.systemui.animation.view.LaunchableLinearLayout, com.android.systemui.animation.LaunchableView
    public /* bridge */ /* synthetic */ Rect getPaddingForLaunchAnimation() {
        return super.getPaddingForLaunchAnimation();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int measuredHeight;
        super.onMeasure(i, i2);
        Function0 function0 = this.maxHeightFetcher;
        Integer num = function0 != null ? (Integer) function0.invoke() : null;
        if (num != null) {
            measuredHeight = getMeasuredHeight();
            int iIntValue = num.intValue() - 1;
            if (measuredHeight > iIntValue) {
                measuredHeight = iIntValue;
            }
        } else {
            measuredHeight = getMeasuredHeight();
        }
        setMeasuredDimension(getMeasuredWidth(), measuredHeight);
    }

    public final void setMaxHeightFetcher(Function0 function0) {
        this.maxHeightFetcher = function0;
    }
}
