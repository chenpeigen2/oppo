package com.oplus.systemui.qs.customize;

import android.content.res.Resources;
import android.view.View;
import com.coui.appcompat.poplist.COUIPopupListWindow;
import com.oplus.systemui.qs.base.spotlight.SpotLightFrameLayout;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusQSCustomizerToolbar$setupButtonInteractions$1$1 implements View.OnClickListener {
    public /* synthetic */ SpotLightFrameLayout $button;
    public /* synthetic */ OplusQSCustomizerToolbar this$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        COUIPopupListWindow cOUIPopupListWindowAccess$createPopupWindow = OplusQSCustomizerToolbar.access$createPopupWindow(this.this$0);
        if (cOUIPopupListWindowAccess$createPopupWindow != null) {
            cOUIPopupListWindowAccess$createPopupWindow.show(this.$button, false);
        }
    }
}
