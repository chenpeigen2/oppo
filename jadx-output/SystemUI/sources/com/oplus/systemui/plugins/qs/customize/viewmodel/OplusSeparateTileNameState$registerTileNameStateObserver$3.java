package com.oplus.systemui.plugins.qs.customize.viewmodel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusSeparateTileNameState$registerTileNameStateObserver$3 implements Runnable {
    public /* synthetic */ OplusSeparateTileNameState this$0;

    @Override // java.lang.Runnable
    public final void run() {
        this.this$0._enableShowTileName.setValue(Boolean.valueOf(this.this$0.getTileNameStateBySettings()));
    }
}
