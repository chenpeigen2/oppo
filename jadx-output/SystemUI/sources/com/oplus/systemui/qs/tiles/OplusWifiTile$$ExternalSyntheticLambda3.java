package com.oplus.systemui.qs.tiles;

import android.net.NetworkRequest;
import android.os.Handler;
import com.android.systemui.animation.Expandable;
import com.android.systemui.qs.pipeline.domain.interactor.PanelInteractorImpl;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class OplusWifiTile$$ExternalSyntheticLambda3 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusWifiTile f$0;
    public /* synthetic */ Expandable f$1;

    public /* synthetic */ OplusWifiTile$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                OplusWifiTile oplusWifiTile = this.f$0;
                Expandable expandable = this.f$1;
                NetworkRequest networkRequest = OplusWifiTile.REQUEST;
                Handler handler = oplusWifiTile.mUiHandler;
                OplusWifiTile$$ExternalSyntheticLambda3 oplusWifiTile$$ExternalSyntheticLambda3 = new OplusWifiTile$$ExternalSyntheticLambda3(1);
                oplusWifiTile$$ExternalSyntheticLambda3.f$0 = oplusWifiTile;
                oplusWifiTile$$ExternalSyntheticLambda3.f$1 = expandable;
                VarHandle.storeStoreFence();
                handler.postDelayed(oplusWifiTile$$ExternalSyntheticLambda3, 650L);
                break;
            default:
                OplusWifiTile oplusWifiTile2 = this.f$0;
                Expandable expandable2 = this.f$1;
                ((PanelInteractorImpl) oplusWifiTile2.mPanelInteractor).openPanels();
                oplusWifiTile2.showOplusQSDetailDialogProvider(expandable2);
                break;
        }
    }
}
