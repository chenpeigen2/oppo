package com.android.systemui.statusbar.chips.ui.view;

import android.content.Context;
import android.content.res.Configuration;
import android.util.AttributeSet;
import android.widget.DateTimeView;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ChipDateTimeView extends DateTimeView {
    private final ChipTextTruncationHelper textTruncationHelper;

    /* JADX WARN: Multi-variable type inference failed */
    public ChipDateTimeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.textTruncationHelper = new ChipTextTruncationHelper(this);
    }

    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.textTruncationHelper.onConfigurationChanged();
    }

    public final void onMeasure(int i, int i2) {
        super.onMeasure(this.textTruncationHelper.getUnlimitedWidthMeasureSpec().getSpecInt(), i2);
        if (this.textTruncationHelper.shouldShowText(getMeasuredWidth(), new SysuiMeasureSpec(i))) {
            super.onMeasure(this.textTruncationHelper.getWidthMeasureSpec().getSpecInt(), i2);
        } else {
            setVisibility(8);
            setMeasuredDimension(0, 0);
        }
    }

    public /* synthetic */ ChipDateTimeView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ChipDateTimeView(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
    }
}
