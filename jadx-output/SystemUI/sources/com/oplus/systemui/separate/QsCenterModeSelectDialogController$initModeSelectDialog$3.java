package com.oplus.systemui.separate;

import android.view.ViewTreeObserver;
import android.widget.TextView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class QsCenterModeSelectDialogController$initModeSelectDialog$3 implements ViewTreeObserver.OnGlobalLayoutListener {
    public /* synthetic */ QsCenterModeSelectDialogController this$0;

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        ViewTreeObserver viewTreeObserver;
        TextView textView = this.this$0.descriptionText;
        if (textView != null) {
            TextView textView2 = this.this$0.descriptionText;
            textView.setGravity((textView2 == null || textView2.getLineCount() != 1) ? 8388611 : 17);
        }
        TextView textView3 = this.this$0.descriptionText;
        if (textView3 == null || (viewTreeObserver = textView3.getViewTreeObserver()) == null) {
            return;
        }
        viewTreeObserver.removeOnGlobalLayoutListener(this);
    }
}
