package com.oplus.systemui.qs.tiles;

import android.os.Handler;
import com.android.systemui.animation.Expandable;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusCellularTile$$ExternalSyntheticLambda3 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusCellularTile f$0;
    public /* synthetic */ Expandable f$1;

    public /* synthetic */ OplusCellularTile$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                OplusCellularTile oplusCellularTile = this.f$0;
                Expandable expandable = this.f$1;
                Handler handler = oplusCellularTile.mUiHandler;
                OplusCellularTile$$ExternalSyntheticLambda3 oplusCellularTile$$ExternalSyntheticLambda3 = new OplusCellularTile$$ExternalSyntheticLambda3(1);
                oplusCellularTile$$ExternalSyntheticLambda3.f$0 = oplusCellularTile;
                oplusCellularTile$$ExternalSyntheticLambda3.f$1 = expandable;
                VarHandle.storeStoreFence();
                handler.postDelayed(oplusCellularTile$$ExternalSyntheticLambda3, 650L);
                break;
            default:
                this.f$0.showDetail(this.f$1);
                break;
        }
    }
}
