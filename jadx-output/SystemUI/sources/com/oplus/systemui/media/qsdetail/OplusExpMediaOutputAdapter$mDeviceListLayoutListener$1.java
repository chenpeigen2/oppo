package com.oplus.systemui.media.qsdetail;

import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.LinearLayout;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusExpMediaOutputAdapter$mDeviceListLayoutListener$1 implements ViewTreeObserver.OnGlobalLayoutListener {
    public /* synthetic */ OplusExpMediaOutputAdapter this$0;

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        if (this.this$0.mAdapter != null) {
            LinearLayout linearLayout = this.this$0.mDeviceListLayout;
            if (linearLayout != null) {
                ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
                int iMin = (int) Math.min((r0.getItemCount() * r7.mItemHeight) + r7.mListPaddingTop, r7.mListMaxHeight);
                if (iMin != layoutParams.height) {
                    layoutParams.height = iMin;
                    linearLayout.setLayoutParams(layoutParams);
                }
            }
        }
    }
}
