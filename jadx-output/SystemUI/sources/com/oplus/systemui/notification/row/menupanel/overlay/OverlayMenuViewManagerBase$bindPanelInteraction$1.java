package com.oplus.systemui.notification.row.menupanel.overlay;

import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OverlayMenuViewManagerBase$bindPanelInteraction$1 implements View.OnClickListener {
    public /* synthetic */ OverlayMenuShowRequest $request;
    public /* synthetic */ OverlayMenuViewManagerBase this$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        this.$request.getOnOutsideClick().invoke();
        this.this$0.requestSessionHide(OverlayMenuShowRequest.CAUSE_CLICK_OUTSIDE, true);
    }
}
