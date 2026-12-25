package com.oplus.systemui.keyguard.wallpaper.pictorial.tips;

import androidx.appcompat.app.AlertDialog;
import com.android.systemui.statusbar.policy.ConfigurationController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class PictorialOpenAlertDialog$show$configurationCallback$1 implements ConfigurationController.ConfigurationListener {
    public /* synthetic */ AlertDialog $dialog;

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onUiModeChanged() {
        AlertDialog alertDialog = this.$dialog;
        if (alertDialog.isShowing()) {
            alertDialog.dismiss();
        }
    }
}
