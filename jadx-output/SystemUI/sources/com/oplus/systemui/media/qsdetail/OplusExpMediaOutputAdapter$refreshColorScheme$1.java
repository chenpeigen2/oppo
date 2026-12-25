package com.oplus.systemui.media.qsdetail;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusExpMediaOutputAdapter$refreshColorScheme$1 implements Runnable {
    public /* synthetic */ OplusExpMediaOutputAdapter this$0;

    @Override // java.lang.Runnable
    public final void run() {
        OplusExpMediaOutputAdapterLegacy oplusExpMediaOutputAdapterLegacy = this.this$0.mAdapter;
        if (oplusExpMediaOutputAdapterLegacy != null) {
            oplusExpMediaOutputAdapterLegacy.updateItems();
        }
    }
}
