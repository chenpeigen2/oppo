package com.oplus.systemui.plugins.qs;

import androidx.recyclerview.widget.COUIRecyclerView;
import com.oplus.keyguard.KeyguardVFXController$$ExternalSyntheticOutline0;
import com.oplus.systemui.plugins.qs.OplusQSRootViewComponent;
import com.oplus.systemui.plugins.qs.animator.QSPanelExpandFraction;
import com.oplus.systemui.qs.base.widget.recyclerview.ParallelCOUIRecyclerView;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusQSRootViewComponent$qsElementEndListener$1 implements QSPanelExpandFraction.ElementEndListener {
    public /* synthetic */ OplusQSRootViewComponent this$0;

    public final void elementAnimatorEnd() {
        OplusQSRootViewComponent oplusQSRootViewComponent = this.this$0;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            OplusQSRootViewComponent.Companion companion = OplusQSRootViewComponent.Companion;
            float translationX = ((OplusQSRootView) oplusQSRootViewComponent.mView).getTranslationX();
            boolean z = oplusQSRootViewComponent.isExpanded;
            float rawFraction = oplusQSRootViewComponent.getQsPanelAnimatorManager().getRawFraction();
            StringBuilder sb = new StringBuilder("elementAnimatorEnd translationX=");
            sb.append(translationX);
            sb.append(" isExpanded=");
            sb.append(z);
            sb.append(" rawFraction=");
            KeyguardVFXController$$ExternalSyntheticOutline0.m(sb, rawFraction, "OplusQSRootViewComponent-->", "SystemUi--QuickSettings");
        }
        ParallelCOUIRecyclerView.Companion companion2 = ParallelCOUIRecyclerView.Companion;
        COUIRecyclerView cOUIRecyclerView = oplusQSRootViewComponent.otherTilesContainerView;
        if (cOUIRecyclerView == null) {
            cOUIRecyclerView = null;
        }
        if (companion2.shouldIgnoreParentBoundsForScroll(cOUIRecyclerView)) {
            return;
        }
        oplusQSRootViewComponent.tryStopGfx();
    }
}
