package com.android.systemui.qs.deprecated;

import com.android.systemui.qs.QSHost;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class QSPanelControllerBase$$ExternalSyntheticLambda0 implements QSHost.Callback {
    public /* synthetic */ QSPanelControllerBase f$0;

    @Override // com.android.systemui.qs.QSHost.Callback
    public final void onTilesChanged() {
        this.f$0.setTiles();
    }
}
