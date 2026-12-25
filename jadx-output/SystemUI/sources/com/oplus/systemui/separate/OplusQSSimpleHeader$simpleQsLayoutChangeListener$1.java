package com.oplus.systemui.separate;

import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusQSSimpleHeader$simpleQsLayoutChangeListener$1 implements View.OnLayoutChangeListener {
    public /* synthetic */ OplusQSSimpleHeader this$0;

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        if (i2 == i6 && i4 == i8) {
            return;
        }
        OplusQSSimpleHeader.access$updateTiltShiftBlurHeight(this.this$0);
    }
}
