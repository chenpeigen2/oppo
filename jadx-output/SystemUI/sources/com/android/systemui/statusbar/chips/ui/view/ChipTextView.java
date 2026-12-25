package com.android.systemui.statusbar.chips.ui.view;

import android.content.Context;
import android.content.res.Configuration;
import android.util.AttributeSet;
import android.widget.TextView;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class ChipTextView extends TextView {
    private final ChipTextTruncationHelper textTruncationHelper;

    public /* synthetic */ ChipTextView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    @Override // android.widget.TextView, android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.textTruncationHelper.onConfigurationChanged();
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(this.textTruncationHelper.getUnlimitedWidthMeasureSpec().getSpecInt(), i2);
        if (this.textTruncationHelper.shouldShowText(getMeasuredWidth(), new SysuiMeasureSpec(i))) {
            super.onMeasure(this.textTruncationHelper.getWidthMeasureSpec().getSpecInt(), i2);
        } else {
            setVisibility(8);
            setMeasuredDimension(0, 0);
        }
    }

    public ChipTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    public ChipTextView(Context context) {
        this(context, null, 0, 6, null);
    }

    public ChipTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.textTruncationHelper = new ChipTextTruncationHelper(this);
    }
}
