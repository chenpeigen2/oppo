package com.oplus.systemui.qs.tiles;

import com.android.systemui.plugins.qs.DetailAdapter;
import com.oplus.systemui.qs.tiles.OplusCellularTile;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class OplusCellularTile$2$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusCellularTile.AnonymousClass2 f$0;

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        OplusCellularTile.AnonymousClass2 anonymousClass2 = this.f$0;
        switch (i) {
            case 0:
                OplusCellularTile oplusCellularTile = anonymousClass2.this$0;
                oplusCellularTile.updateCarrierText$1(false);
                oplusCellularTile.updateLockSimState();
                break;
            default:
                DetailAdapter detailAdapter = anonymousClass2.this$0.mDetailAdapter;
                if (detailAdapter instanceof OplusCellularTile.CellularDetailAdapter) {
                    ((OplusCellularTile.CellularDetailAdapter) detailAdapter).updateItem$1();
                    break;
                }
                break;
        }
    }
}
