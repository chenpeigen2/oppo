package com.oplus.systemui.keyguard.wallpaper.pictorial.tips;

import android.content.DialogInterface;
import com.android.systemui.statusbar.policy.ConfigurationController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class PictorialOpenAlertDialog$show$2 implements DialogInterface.OnDismissListener {
    public /* synthetic */ PictorialOpenAlertDialog$show$configurationCallback$1 $configurationCallback;
    public /* synthetic */ ConfigurationController $configurationController;

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        this.$configurationController.removeCallback(this.$configurationCallback);
    }
}
