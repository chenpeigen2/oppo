package com.oplus.systemui.qs.base.springtransition;

import android.widget.TextView;
import java.lang.ref.WeakReference;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class TextViewColorTarget implements IIntTarget {
    private final WeakReference<TextView> textViewWeakRef;

    public TextViewColorTarget(TextView textView) {
        this.textViewWeakRef = new WeakReference<>(textView);
    }

    @Override // com.oplus.systemui.qs.base.springtransition.IIntTarget
    public int get() {
        TextView textView = this.textViewWeakRef.get();
        if (textView != null) {
            return textView.getCurrentTextColor();
        }
        return 0;
    }

    @Override // com.oplus.systemui.qs.base.springtransition.IIntTarget
    public void set(int i) {
        TextView textView = this.textViewWeakRef.get();
        if (textView != null) {
            textView.setTextColor(i);
        }
    }
}
