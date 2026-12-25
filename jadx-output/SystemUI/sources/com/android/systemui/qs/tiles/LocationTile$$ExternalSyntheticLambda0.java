package com.android.systemui.qs.tiles;

import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.qs.pipeline.domain.interactor.PanelInteractorImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class LocationTile$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ LocationTile f$0;

    @Override // java.lang.Runnable
    public final void run() {
        LocationTile locationTile = this.f$0;
        boolean z = ((QSTile.BooleanState) locationTile.mState).value;
        ((PanelInteractorImpl) locationTile.mPanelInteractor).openPanels();
        locationTile.mController.setLocationEnabled(!z);
    }
}
