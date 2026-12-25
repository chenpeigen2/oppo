package com.oplus.systemui.plugins.qs.seamless;

import com.oplus.systemui.plugins.qs.animator.QSPanelExpandFraction;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class SeparateQSFakeStatusController$qsElementShowingChangeListener$1 implements QSPanelExpandFraction.ElementVisibleChangeListener {
    public /* synthetic */ SeparateQSFakeStatusController this$0;

    @Override // com.oplus.systemui.plugins.qs.animator.QSPanelExpandFraction.ElementVisibleChangeListener
    public final void onFirstElementVisibleChanged(boolean z, boolean z2) {
        SeparateQSFakeStatusController.access$showOrHideView(this.this$0, z, !z2);
    }

    @Override // com.oplus.systemui.plugins.qs.animator.QSPanelExpandFraction.ElementVisibleChangeListener
    public final void onFixedElementVisibleChanged(boolean z, boolean z2) {
        SeparateQSFakeStatusController.access$showOrHideFixedView(this.this$0, z, !z2);
    }

    @Override // com.oplus.systemui.plugins.qs.animator.QSPanelExpandFraction.ElementVisibleChangeListener
    public final void onSecondElementVisibleChanged(boolean z, boolean z2) {
    }
}
