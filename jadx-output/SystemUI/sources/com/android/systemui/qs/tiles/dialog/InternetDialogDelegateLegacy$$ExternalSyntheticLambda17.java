package com.android.systemui.qs.tiles.dialog;

import android.content.Context;
import android.content.DialogInterface;
import com.android.systemui.Prefs;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class InternetDialogDelegateLegacy$$ExternalSyntheticLambda17 implements DialogInterface.OnClickListener {
    public /* synthetic */ InternetDialogDelegateLegacy f$0;
    public /* synthetic */ Context f$1;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        InternetDialogDelegateLegacy internetDialogDelegateLegacy = this.f$0;
        Context context = this.f$1;
        internetDialogDelegateLegacy.mInternetDetailsContentController.setMobileDataEnabled(context, internetDialogDelegateLegacy.mDefaultDataSubId, false);
        internetDialogDelegateLegacy.mMobileDataToggle.setChecked(false);
        Prefs.putBoolean(context, "QsHasTurnedOffMobileData", true);
    }
}
