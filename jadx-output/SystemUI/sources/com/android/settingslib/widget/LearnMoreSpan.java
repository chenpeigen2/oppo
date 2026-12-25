package com.android.settingslib.widget;

import android.text.style.URLSpan;
import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class LearnMoreSpan extends URLSpan {
    private final View.OnClickListener clickListener;

    public LearnMoreSpan(String str, View.OnClickListener onClickListener) {
        super(str);
        this.clickListener = onClickListener;
    }

    public final View.OnClickListener getClickListener() {
        return this.clickListener;
    }

    @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
    public void onClick(View view) {
        this.clickListener.onClick(view);
    }
}
