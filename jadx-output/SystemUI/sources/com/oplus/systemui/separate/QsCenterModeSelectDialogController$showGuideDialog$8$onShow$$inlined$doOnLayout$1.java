package com.oplus.systemui.separate;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class QsCenterModeSelectDialogController$showGuideDialog$8$onShow$$inlined$doOnLayout$1 implements View.OnLayoutChangeListener {
    public /* synthetic */ QsCenterModeSelectDialogController this$0;

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        ViewGroup.LayoutParams layoutParams;
        view.removeOnLayoutChangeListener(this);
        TextView textView = this.this$0.separateText;
        if (textView != null) {
            int height = textView.getHeight();
            TextView textView2 = this.this$0.meldText;
            if (textView2 != null && (layoutParams = textView2.getLayoutParams()) != null) {
                layoutParams.height = height;
            }
            TextView textView3 = this.this$0.meldText;
            if (textView3 != null) {
                TextView textView4 = this.this$0.meldText;
                textView3.setLayoutParams(textView4 != null ? textView4.getLayoutParams() : null);
            }
        }
        TextView textView5 = this.this$0.separateText;
        Integer numValueOf = textView5 != null ? Integer.valueOf(textView5.getHeight()) : null;
        TextView textView6 = this.this$0.meldText;
        LogUtil.i$default(LogUtil.TAG_QS, "QsCenterModeSelectDialogController", "separateTextHeight:" + numValueOf + " meldTextHeight:" + (textView6 != null ? Integer.valueOf(textView6.getHeight()) : null), null, 8);
    }
}
