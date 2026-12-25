package com.oplus.systemui.plugins.qs.quickentrance;

import android.graphics.Rect;
import android.view.TouchDelegate;
import android.view.View;
import com.android.systemui.R;
import com.oplus.systemui.plugins.qs.quickentrance.OplusQSQuickEntranceComponent;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusQSQuickEntranceComponent$expandTouchArea$$inlined$doOnLayout$1 implements View.OnLayoutChangeListener {
    public /* synthetic */ View $parentView$inlined;
    public /* synthetic */ View $targetView$inlined;
    public /* synthetic */ OplusQSQuickEntranceComponent this$0;

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        view.removeOnLayoutChangeListener(this);
        OplusQSQuickEntranceComponent oplusQSQuickEntranceComponent = this.this$0;
        OplusQSQuickEntranceComponent.Companion companion = OplusQSQuickEntranceComponent.Companion;
        int dimension = (int) oplusQSQuickEntranceComponent.getContext().getResources().getDimension(R.dimen.qs_edit_tile_label_container_touch_expand_size);
        Rect rect = new Rect();
        this.$targetView$inlined.getHitRect(rect);
        rect.left -= dimension;
        rect.right += dimension;
        rect.top -= dimension;
        rect.bottom += dimension;
        this.$parentView$inlined.setTouchDelegate(new TouchDelegate(rect, this.$targetView$inlined));
    }
}
