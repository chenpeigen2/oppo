package com.oplus.systemui.qs.tiles;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class WifiTile$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ WifiTile f$0;

    @Override // java.lang.Runnable
    public final void run() {
        WifiTile wifiTile = this.f$0;
        if (wifiTile.mExpectDisabled) {
            wifiTile.mExpectDisabled = false;
            wifiTile.refreshState(null);
        }
    }
}
