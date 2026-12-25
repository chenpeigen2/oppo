package com.oplus.bubbles;

import android.content.Context;
import android.util.AttributeSet;
import com.android.wm.shell.common.AlphaOptimizedButton;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class InvisibleAlphaOptimizedButton extends AlphaOptimizedButton {
    public InvisibleAlphaOptimizedButton(Context context) {
        super(context);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(8);
    }

    public InvisibleAlphaOptimizedButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public InvisibleAlphaOptimizedButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public InvisibleAlphaOptimizedButton(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }
}
