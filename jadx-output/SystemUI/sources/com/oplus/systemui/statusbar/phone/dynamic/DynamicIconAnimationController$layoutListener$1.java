package com.oplus.systemui.statusbar.phone.dynamic;

import android.view.View;
import com.android.systemui.R;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class DynamicIconAnimationController$layoutListener$1 implements View.OnLayoutChangeListener {
    public /* synthetic */ DynamicIconAnimationController this$0;

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        DynamicContentLayout dynamicContentLayout;
        int width = view.getWidth() - this.this$0.getContext().getResources().getDimensionPixelSize(R.dimen.ongoing_appops_chip_icon_size);
        DynamicContentLayout dynamicContentLayout2 = this.this$0.dynamicIconContent;
        if ((dynamicContentLayout2 == null || width != dynamicContentLayout2.getMaxWidth()) && (dynamicContentLayout = this.this$0.dynamicIconContent) != null) {
            dynamicContentLayout.setMaxWidth(width);
        }
    }
}
