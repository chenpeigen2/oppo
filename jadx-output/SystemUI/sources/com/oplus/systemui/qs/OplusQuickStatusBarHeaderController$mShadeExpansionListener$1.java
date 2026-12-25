package com.oplus.systemui.qs;

import com.android.systemui.shade.ShadeExpansionChangeEvent;
import com.android.systemui.shade.ShadeExpansionListener;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusQuickStatusBarHeaderController$mShadeExpansionListener$1 implements ShadeExpansionListener {
    public /* synthetic */ OplusQuickStatusBarHeaderController this$0;

    @Override // com.android.systemui.shade.ShadeExpansionListener
    public final void onPanelExpansionChanged(ShadeExpansionChangeEvent shadeExpansionChangeEvent) {
        OplusQuickStatusBarHeaderController oplusQuickStatusBarHeaderController = this.this$0;
        oplusQuickStatusBarHeaderController.mPanelTracking = shadeExpansionChangeEvent.getTracking();
        oplusQuickStatusBarHeaderController.mPanelFraction = shadeExpansionChangeEvent.getFraction();
        oplusQuickStatusBarHeaderController.mPanelExpanded = shadeExpansionChangeEvent.getExpanded();
        oplusQuickStatusBarHeaderController.updateCarrierMarqueeByPanelState();
    }
}
