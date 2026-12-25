package com.android.systemui.qs.tiles.dialog;

import android.content.DialogInterface;
import android.widget.LinearLayout;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class InternetDialogDelegateLegacy$$ExternalSyntheticLambda18 implements DialogInterface.OnClickListener {
    public /* synthetic */ InternetDialogDelegateLegacy f$0;
    public /* synthetic */ int f$1;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        InternetDialogDelegateLegacy internetDialogDelegateLegacy = this.f$0;
        internetDialogDelegateLegacy.mInternetDetailsContentController.setAutoDataSwitchMobileDataPolicy(this.f$1);
        LinearLayout linearLayout = internetDialogDelegateLegacy.mSecondaryMobileNetworkLayout;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
    }
}
