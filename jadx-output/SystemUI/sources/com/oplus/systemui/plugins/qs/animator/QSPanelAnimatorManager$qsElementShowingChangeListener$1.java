package com.oplus.systemui.plugins.qs.animator;

import com.android.systemui.util.JankUtils;
import com.oplus.systemui.plugins.qs.animator.QSPanelExpandFraction;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class QSPanelAnimatorManager$qsElementShowingChangeListener$1 implements QSPanelExpandFraction.ElementVisibleChangeListener {
    public /* synthetic */ QSPanelAnimatorManager this$0;

    @Override // com.oplus.systemui.plugins.qs.animator.QSPanelExpandFraction.ElementVisibleChangeListener
    public final void onFirstElementVisibleChanged(boolean z, boolean z2) {
    }

    @Override // com.oplus.systemui.plugins.qs.animator.QSPanelExpandFraction.ElementVisibleChangeListener
    public final void onFixedElementVisibleChanged(boolean z, boolean z2) {
    }

    @Override // com.oplus.systemui.plugins.qs.animator.QSPanelExpandFraction.ElementVisibleChangeListener
    public final void onSecondElementVisibleChanged(boolean z, boolean z2) {
        QSPanelAnimatorManager qSPanelAnimatorManager = this.this$0;
        if (z && !z2) {
            JankUtils.gfxSceneBegin(qSPanelAnimatorManager.qsRootView.getContext(), 7, JankUtils.QS_PULL_DESC, 0L, 4L, false);
        }
        boolean z3 = qSPanelAnimatorManager.isLowGaussianLevel;
        if (!z3 || z) {
            boolean z4 = (z3 || z2) ? false : true;
            qSPanelAnimatorManager.setFirstElementVisible(z, z4);
            qSPanelAnimatorManager.updatePivotXY(false);
            qSPanelAnimatorManager.setSecondElementVisible(z, z4);
        }
    }
}
