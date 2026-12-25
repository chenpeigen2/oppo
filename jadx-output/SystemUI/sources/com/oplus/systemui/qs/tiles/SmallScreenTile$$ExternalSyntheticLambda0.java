package com.oplus.systemui.qs.tiles;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class SmallScreenTile$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ SmallScreenTile f$0;

    @Override // java.lang.Runnable
    public final void run() {
        SmallScreenTile smallScreenTile = this.f$0;
        if (smallScreenTile.mClickSuccessed) {
            return;
        }
        smallScreenTile.mClickSuccessed = true;
        smallScreenTile.refreshState(null);
    }
}
