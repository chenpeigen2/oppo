package com.oplus.systemui.plugins.qs;

import com.oplus.systemui.plugins.qs.OplusQSRootViewComponent;
import com.oplus.systemui.plugins.qs.animator.QSPanelExpandFraction;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusQSRootViewComponent$qsElementShowingChangeListener$1 implements QSPanelExpandFraction.ElementVisibleChangeListener {
    public /* synthetic */ OplusQSRootViewComponent this$0;

    @Override // com.oplus.systemui.plugins.qs.animator.QSPanelExpandFraction.ElementVisibleChangeListener
    public final void onFirstElementVisibleChanged(boolean z, boolean z2) {
    }

    @Override // com.oplus.systemui.plugins.qs.animator.QSPanelExpandFraction.ElementVisibleChangeListener
    public final void onFixedElementVisibleChanged(boolean z, boolean z2) {
    }

    @Override // com.oplus.systemui.plugins.qs.animator.QSPanelExpandFraction.ElementVisibleChangeListener
    public final void onSecondElementVisibleChanged(boolean z, boolean z2) {
        OplusQSRootViewComponent oplusQSRootViewComponent = this.this$0;
        OplusQSRootViewComponent.Companion companion = OplusQSRootViewComponent.Companion;
        oplusQSRootViewComponent.doTileZoneScale(z, !z2);
        if (z) {
            return;
        }
        oplusQSRootViewComponent.qsOtherTilesComponent.enableRecyclerViewHeightAnimation();
        if (((OplusQSRootView) oplusQSRootViewComponent.mView).getTranslationX() == 0.0f) {
            oplusQSRootViewComponent.stub.stopHorizontalSlideSwitchOnCollapse();
        }
    }
}
