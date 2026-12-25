package com.android.systemui.qs.tiles.dialog;

import android.content.Context;
import android.content.DialogInterface;
import android.widget.CompoundButton;
import com.android.systemui.Prefs;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class InternetDetailsContentManager$showTurnOffMobileDialog$2 implements DialogInterface.OnClickListener {
    public /* synthetic */ InternetDetailsContentManager this$0;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        InternetDetailsContentController internetDetailsContentController = this.this$0.internetDetailsContentController;
        InternetDetailsContentManager internetDetailsContentManager = this.this$0;
        Context context = internetDetailsContentManager.context;
        if (context == null) {
            context = null;
        }
        internetDetailsContentController.setMobileDataEnabled(context, internetDetailsContentManager.defaultDataSubId, false);
        CompoundButton compoundButton = this.this$0.mobileDataToggle;
        if (compoundButton == null) {
            compoundButton = null;
        }
        compoundButton.setChecked(false);
        Context context2 = this.this$0.context;
        Prefs.putBoolean(context2 != null ? context2 : null, "QsHasTurnedOffMobileData", true);
    }
}
