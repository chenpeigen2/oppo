package com.android.systemui.shared.regionsampling;

import android.graphics.Rect;
import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class RegionSampler$layoutChangedListener$1 implements View.OnLayoutChangeListener {
    public /* synthetic */ RegionSampler this$0;

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        if (this.this$0.getSampledView().getLocationOnScreen()[0] < 0 || this.this$0.getSampledView().getLocationOnScreen()[1] < 0 || new Rect(i, i2, i3, i4).equals(new Rect(i5, i6, i7, i8))) {
            return;
        }
        this.this$0.stopRegionSampler();
        this.this$0.startRegionSampler();
    }
}
