package com.android.systemui.statusbar.policy;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.StaticLayout;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import com.android.systemui.R;
import com.android.systemui.res.R$styleable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class VariableDateView extends TextView {
    public boolean freezeSwitching;
    private final String longerPattern;
    private OnMeasureListener onMeasureListener;
    private final String shorterPattern;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface OnMeasureListener {
    }

    public VariableDateView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R$styleable.VariableDateView, 0, 0);
        String string = typedArrayObtainStyledAttributes.getString(0);
        this.longerPattern = string == null ? context.getString(R.string.system_ui_date_pattern) : string;
        String string2 = typedArrayObtainStyledAttributes.getString(1);
        this.shorterPattern = string2 == null ? context.getString(R.string.abbrev_month_day_no_year) : string2;
        typedArrayObtainStyledAttributes.recycle();
    }

    public final float getDesiredWidthForText(CharSequence charSequence) {
        return StaticLayout.getDesiredWidth(charSequence, getPaint());
    }

    public final boolean getFreezeSwitching() {
        return this.freezeSwitching;
    }

    public final String getLongerPattern() {
        return this.longerPattern;
    }

    public final String getShorterPattern() {
        return this.shorterPattern;
    }

    public final void onAttach(OnMeasureListener onMeasureListener) {
        this.onMeasureListener = onMeasureListener;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        OnMeasureListener onMeasureListener;
        int size = (View.MeasureSpec.getSize(i) - getPaddingStart()) - getPaddingEnd();
        if (View.MeasureSpec.getMode(i) != 0 && !this.freezeSwitching && (onMeasureListener = this.onMeasureListener) != null) {
            VariableDateViewController variableDateViewController = ((VariableDateViewController$onMeasureListener$1) onMeasureListener).this$0;
            if ((variableDateViewController.isQsExpanded || View.MeasureSpec.getMode(i) != Integer.MIN_VALUE || (variableDateViewController.lastWidth == 0 && ((Boolean) variableDateViewController.shadeInteractor.isAnyExpanded().getValue()).booleanValue())) && size != variableDateViewController.lastWidth) {
                VariableDateViewController.access$maybeChangeFormat(variableDateViewController, size);
                variableDateViewController.lastWidth = size;
            }
        }
        super.onMeasure(i, i2);
    }

    public final void setFreezeSwitching(boolean z) {
        this.freezeSwitching = z;
    }
}
