package com.oplus.bubbles;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class InvisibleView extends View {
    public InvisibleView(Context context) {
        super(context);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(8);
    }

    public InvisibleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public InvisibleView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public InvisibleView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }
}
