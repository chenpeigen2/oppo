package com.oplus.systemui.qs.tiles;

import android.content.DialogInterface;
import com.android.systemui.Prefs;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class CellularTile$$ExternalSyntheticLambda0 implements DialogInterface.OnClickListener {
    public /* synthetic */ CellularTile f$0;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        CellularTile cellularTile = this.f$0;
        cellularTile.mDataController.setMobileDataEnabled(false);
        Prefs.putBoolean(cellularTile.mContext, "QsHasTurnedOffMobileData", true);
    }
}
