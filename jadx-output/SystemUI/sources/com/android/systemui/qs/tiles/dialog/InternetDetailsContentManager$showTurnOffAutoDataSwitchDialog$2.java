package com.android.systemui.qs.tiles.dialog;

import android.content.DialogInterface;
import android.widget.LinearLayout;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class InternetDetailsContentManager$showTurnOffAutoDataSwitchDialog$2 implements DialogInterface.OnClickListener {
    public /* synthetic */ int $subId;
    public /* synthetic */ InternetDetailsContentManager this$0;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        this.this$0.internetDetailsContentController.setAutoDataSwitchMobileDataPolicy(this.$subId);
        LinearLayout linearLayout = this.this$0.secondaryMobileNetworkLayout;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
    }
}
