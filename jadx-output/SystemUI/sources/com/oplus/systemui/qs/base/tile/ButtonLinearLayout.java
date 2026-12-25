package com.oplus.systemui.qs.base.tile;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class ButtonLinearLayout extends LinearLayout {
    private Function0 doOnMeasure;

    public ButtonLinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return "android.widget.Button";
    }

    public final Function0 getDoOnMeasure() {
        return this.doOnMeasure;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        Function0 function0 = this.doOnMeasure;
        if (function0 == null || !((Boolean) function0.invoke()).booleanValue()) {
            return;
        }
        super.onMeasure(i, i2);
    }

    public final void setDoOnMeasure(Function0 function0) {
        this.doOnMeasure = function0;
    }
}
