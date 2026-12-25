package com.oplus.systemui.statusbar.notification.power;

import android.view.Window;
import androidx.appcompat.app.AlertDialog;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class LowBatteryDialog {
    private final COUIAlertDialogBuilder builder;
    private final AlertDialog dialog;

    public LowBatteryDialog(AlertDialog alertDialog, COUIAlertDialogBuilder cOUIAlertDialogBuilder) {
        this.dialog = alertDialog;
        this.builder = cOUIAlertDialogBuilder;
    }

    public final void dismiss() {
        this.dialog.dismiss();
    }

    public final COUIAlertDialogBuilder getBuilder() {
        return this.builder;
    }

    public final AlertDialog getDialog() {
        return this.dialog;
    }

    public final Window getWindow() {
        return this.dialog.getWindow();
    }

    public final boolean isShowing() {
        return this.dialog.isShowing();
    }

    public final void show() {
        this.dialog.show();
        this.builder.updateViewAfterShown();
    }
}
