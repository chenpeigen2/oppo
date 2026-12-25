package com.oplus.sysuiinlineview.host.view;

import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class SysUiInlineHostView$$ExternalSyntheticLambda0 implements View.OnLayoutChangeListener {
    public /* synthetic */ SysUiInlineHostView f$0;

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        SysUiInlineHostView sysUiInlineHostView = this.f$0;
        int i9 = SysUiInlineHostView.$r8$clinit;
        if (i == i5 && i2 == i6 && i3 == i7 && i4 == i8) {
            return;
        }
        sysUiInlineHostView.onHostViewLayout();
    }
}
