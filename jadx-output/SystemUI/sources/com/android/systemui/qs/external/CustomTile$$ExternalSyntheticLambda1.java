package com.android.systemui.qs.external;

import android.service.quicksettings.Tile;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class CustomTile$$ExternalSyntheticLambda1 implements Runnable {
    public /* synthetic */ CustomTile f$0;
    public /* synthetic */ Tile f$1;

    @Override // java.lang.Runnable
    public final void run() {
        CustomTile customTile = this.f$0;
        Tile tile = this.f$1;
        customTile.applyTileState(tile, true);
        customTile.mTileServices.updateCurrentStateIsNotDirty(customTile.getComponent());
        if (customTile.mServiceManager.mStateManager.isActiveTile()) {
            customTile.mCustomTileStatePersister.persistState(customTile.mKey, tile);
        }
    }
}
