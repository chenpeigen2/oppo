package com.oplus.systemui.qs.tiles;

import android.net.Network;
import android.net.NetworkCapabilities;
import com.android.systemui.qs.pipeline.domain.interactor.PanelInteractor;
import com.android.systemui.qs.pipeline.domain.interactor.PanelInteractorImpl;
import com.oplus.systemui.qs.tiles.OplusWifiTile;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusWifiTile$2$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ OplusWifiTile.AnonymousClass2 f$0;
    public /* synthetic */ Network f$1;
    public /* synthetic */ NetworkCapabilities f$2;

    @Override // java.lang.Runnable
    public final void run() {
        OplusWifiTile.AnonymousClass2 anonymousClass2 = this.f$0;
        Network network = this.f$1;
        NetworkCapabilities networkCapabilities = this.f$2;
        OplusWifiTile oplusWifiTile = OplusWifiTile.this;
        oplusWifiTile.mTempNetWork = oplusWifiTile.mWifiManager.getCurrentNetwork();
        if (network != null) {
            OplusWifiTile oplusWifiTile2 = OplusWifiTile.this;
            if (oplusWifiTile2.mTempNetWork != null && networkCapabilities != null && oplusWifiTile2.mIsCaptivePortal && network.getNetId() == OplusWifiTile.this.mTempNetWork.getNetId() && networkCapabilities.hasCapability(17)) {
                PanelInteractor panelInteractor = OplusWifiTile.this.mPanelInteractor;
                if (panelInteractor != null) {
                    ((PanelInteractorImpl) panelInteractor).collapsePanels();
                }
                OplusWifiTile.this.mDetailInteractor.dismiss(true);
                OplusWifiTile.this.mConnectivityManager.startCaptivePortalApp(network);
                OplusWifiTile.this.mIsCaptivePortal = false;
                if (LogUtil.getNormalDebug()) {
                    LogUtil.d(LogUtil.TAG_QS, OplusWifiTile.this.TAG, "onCapabilitiesChanged startCaptivePortalApp!");
                }
            }
        }
    }
}
