package com.oplus.systemui.qs.tiles;

import com.oplus.systemui.qs.tiles.OplusWifiTile;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusWifiTile$ColorWifiDetailAdapter$$ExternalSyntheticLambda4 implements Runnable {
    public /* synthetic */ OplusWifiTile.ColorWifiDetailAdapter f$0;
    public /* synthetic */ List f$1;
    public /* synthetic */ int f$2;

    @Override // java.lang.Runnable
    public final void run() {
        OplusWifiTile.ColorWifiDetailAdapter colorWifiDetailAdapter = this.f$0;
        List list = this.f$1;
        int i = this.f$2;
        if (colorWifiDetailAdapter.mIsScanning || colorWifiDetailAdapter.mItemCount > 0) {
            return;
        }
        colorWifiDetailAdapter.mItems.fireScanStateChanged(false);
        colorWifiDetailAdapter.mItems.setListItems(i, list, true);
    }
}
