package com.oplus.systemui.plugins.qs.seamless;

import android.view.View;
import android.view.ViewGroup;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SeparateQSFakeStatusController$statusIconsLayoutListener$1 implements View.OnLayoutChangeListener {
    public /* synthetic */ SeparateQSFakeStatusController this$0;

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        ViewGroup qsStatusIconsView = this.this$0.statusBarHeader.getQsStatusIconsView();
        if (qsStatusIconsView != null) {
            qsStatusIconsView.setPivotX(qsStatusIconsView.isLayoutRtl() ? 0.0f : qsStatusIconsView.getWidth());
            qsStatusIconsView.setPivotY(qsStatusIconsView.getHeight() / 2.0f);
        }
    }
}
