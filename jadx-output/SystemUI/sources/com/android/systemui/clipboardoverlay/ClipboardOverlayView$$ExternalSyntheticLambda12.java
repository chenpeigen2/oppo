package com.android.systemui.clipboardoverlay;

import android.view.View;
import android.widget.TextView;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ClipboardOverlayView$$ExternalSyntheticLambda12 implements View.OnLayoutChangeListener {
    public /* synthetic */ CharSequence f$0;
    public /* synthetic */ TextView f$1;

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        CharSequence charSequence = this.f$0;
        TextView textView = this.f$1;
        int i9 = ClipboardOverlayView.$r8$clinit;
        if (i3 - i != i7 - i5) {
            LogUtil.i(LogUtil.TAG_COMMON, "ClipboardView", "addOnLayoutChangeListener");
            ClipboardOverlayView.updateTextSize(textView, charSequence);
        }
    }
}
