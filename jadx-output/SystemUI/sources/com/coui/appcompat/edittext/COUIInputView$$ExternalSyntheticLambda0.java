package com.coui.appcompat.edittext;

import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class COUIInputView$$ExternalSyntheticLambda0 implements View.OnLayoutChangeListener {
    public /* synthetic */ COUIInputView f$0;

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        COUIInputView cOUIInputView = this.f$0;
        int i9 = COUIInputView.$r8$clinit;
        if (i7 - i5 != i3 - i) {
            cOUIInputView.updatePadding$1(true);
        }
    }
}
