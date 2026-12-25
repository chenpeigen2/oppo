package com.coui.appcompat.card;

import android.widget.TextView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class COUICardButtonPreference$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ COUICardButtonPreference f$0;
    public /* synthetic */ TextView f$1;

    @Override // java.lang.Runnable
    public final void run() {
        TextView textView = this.f$1;
        if (textView.getPaint().measureText(textView.getText().toString()) > (textView.getWidth() - textView.getPaddingLeft()) - textView.getPaddingRight()) {
            textView.setTextSize(10.0f);
        } else {
            textView.setTextSize(12.0f);
        }
    }
}
