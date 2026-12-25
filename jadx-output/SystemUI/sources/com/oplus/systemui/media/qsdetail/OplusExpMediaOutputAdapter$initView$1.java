package com.oplus.systemui.media.qsdetail;

import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.LinearLayout;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusExpMediaOutputAdapter$initView$1 implements View.OnAttachStateChangeListener {
    public /* synthetic */ OplusExpMediaOutputAdapter this$0;

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        ViewTreeObserver viewTreeObserver;
        LinearLayout linearLayout = this.this$0.mDeviceListLayout;
        if (linearLayout == null || (viewTreeObserver = linearLayout.getViewTreeObserver()) == null) {
            return;
        }
        viewTreeObserver.addOnGlobalLayoutListener(this.this$0.mDeviceListLayoutListener);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        ViewTreeObserver viewTreeObserver;
        LinearLayout linearLayout = this.this$0.mDeviceListLayout;
        if (linearLayout != null && (viewTreeObserver = linearLayout.getViewTreeObserver()) != null) {
            viewTreeObserver.removeOnGlobalLayoutListener(this.this$0.mDeviceListLayoutListener);
        }
        LinearLayout linearLayout2 = this.this$0.mDeviceListLayout;
        if (linearLayout2 != null) {
            linearLayout2.removeOnAttachStateChangeListener(this);
        }
        this.this$0.onStop();
    }
}
