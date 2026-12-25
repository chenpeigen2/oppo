package com.android.systemui.qs.tiles;

import android.content.DialogInterface;
import com.android.systemui.Prefs;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class DataSaverTile$$ExternalSyntheticLambda1 implements DialogInterface.OnClickListener {
    public /* synthetic */ DataSaverTile f$0;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        DataSaverTile dataSaverTile = this.f$0;
        dataSaverTile.toggleDataSaver();
        Prefs.putBoolean(dataSaverTile.mContext, "QsDataSaverDialogShown", true);
    }
}
