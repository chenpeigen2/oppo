package com.google.android.setupdesign.template;

import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class FloatingBackButtonMixin$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public /* synthetic */ FloatingBackButtonMixin f$0;
    public /* synthetic */ View.OnClickListener f$1;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        FloatingBackButtonMixin floatingBackButtonMixin = this.f$0;
        View.OnClickListener onClickListener = this.f$1;
        if (onClickListener != null) {
            onClickListener.onClick(view);
            floatingBackButtonMixin.clickCount++;
        }
    }
}
