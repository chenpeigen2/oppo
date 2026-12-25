package com.oplus.systemui.qs;

import com.android.systemui.qs.PageIndicator;
import com.android.systemui.qs.deprecated.PagedTileLayout;
import com.android.systemui.qs.deprecated.QSPanel;
import com.oplusos.systemui.common.observer.IObserverListener;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusQSContainerImplController$mObserverListener$1 implements IObserverListener {
    public /* synthetic */ OplusQSContainerImplController this$0;

    @Override // com.oplusos.systemui.common.observer.IObserverListener
    public final void onChange(boolean z) {
        PageIndicator pageIndicator;
        QSPanel qSPanel = (QSPanel) this.this$0.mQsPanelController.mView;
        qSPanel.updatePadding();
        if ((qSPanel.mTileLayout instanceof PagedTileLayout) && (pageIndicator = qSPanel.mFooterPageIndicator) != null) {
            pageIndicator.setVisibility(8);
        }
        QSPanel.QSTileLayout qSTileLayout = qSPanel.mTileLayout;
        if (qSTileLayout != null) {
            qSTileLayout.updateResources();
        }
    }
}
