package com.android.systemui.qs.tiles;

import com.android.systemui.qs.tileimpl.QSTileImpl;
import com.android.systemui.statusbar.policy.DataSaverControllerImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class HotspotTile$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ HotspotTile f$0;

    @Override // java.lang.Runnable
    public final void run() {
        HotspotTile hotspotTile = this.f$0;
        if (((DataSaverControllerImpl) hotspotTile.mDataSaverController).mPolicyManager.getRestrictBackground()) {
            return;
        }
        hotspotTile.refreshState(QSTileImpl.ARG_SHOW_TRANSIENT_ENABLING);
        hotspotTile.mHotspotController.setHotspotEnabled(true);
    }
}
