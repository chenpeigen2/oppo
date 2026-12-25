package com.oplus.systemui.qs.tiles;

import android.content.DialogInterface;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusCellularTile$$ExternalSyntheticLambda7 implements DialogInterface.OnClickListener {
    public /* synthetic */ OplusCellularTile f$0;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        this.f$0.mDataController.setMobileDataEnabled(true);
    }
}
