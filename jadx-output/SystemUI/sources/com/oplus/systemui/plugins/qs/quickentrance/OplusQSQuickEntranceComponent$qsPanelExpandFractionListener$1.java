package com.oplus.systemui.plugins.qs.quickentrance;

import com.oplus.systemui.plugins.qs.animator.QSPanelExpandFraction;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusQSQuickEntranceComponent$qsPanelExpandFractionListener$1 implements QSPanelExpandFraction.ExpandedFractionChangeListener {
    public /* synthetic */ OplusQSQuickEntranceComponent this$0;

    @Override // com.oplus.systemui.plugins.qs.animator.QSPanelExpandFraction.ExpandedFractionChangeListener
    public final void onBlurFractionChange(float f) {
    }

    @Override // com.oplus.systemui.plugins.qs.animator.QSPanelExpandFraction.ExpandedFractionChangeListener
    public final void onBlurFractionEnd(boolean z) {
    }

    @Override // com.oplus.systemui.plugins.qs.animator.QSPanelExpandFraction.ExpandedFractionChangeListener
    public final void onFractionChanged(float f) {
        OplusQSQuickEntranceComponent oplusQSQuickEntranceComponent = this.this$0;
        if (oplusQSQuickEntranceComponent.mIsExpanded && f < 1.0f) {
            oplusQSQuickEntranceComponent.mIsExpanded = false;
            if (oplusQSQuickEntranceComponent.canCancelShowPullDownTextView) {
                OplusQSQuickEntranceComponent.access$cancelShowOrHideScenarioPreview(oplusQSQuickEntranceComponent);
            }
        }
        if (f == 1.0f) {
            oplusQSQuickEntranceComponent.mIsExpanded = true;
        }
    }

    @Override // com.oplus.systemui.plugins.qs.animator.QSPanelExpandFraction.ExpandedFractionChangeListener
    public final void onFractionEnd(boolean z) {
        OplusQSQuickEntranceComponent oplusQSQuickEntranceComponent = this.this$0;
        oplusQSQuickEntranceComponent.mIsExpanded = z;
        if (z) {
            OplusQSQuickEntranceComponent.access$handleScenarioPreviewFirstShow(oplusQSQuickEntranceComponent);
        }
    }
}
