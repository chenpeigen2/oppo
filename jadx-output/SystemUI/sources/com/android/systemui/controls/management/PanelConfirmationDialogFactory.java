package com.android.systemui.controls.management;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import androidx.appcompat.app.AlertDialog;
import com.android.systemui.R;
import com.android.systemui.qs.ISysUiCustom;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import java.lang.invoke.VarHandle;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class PanelConfirmationDialogFactory {
    private final SystemUIDialog.Factory dialogFactory;
    private final ISysUiCustom sysUiCustom;

    public PanelConfirmationDialogFactory(ISysUiCustom iSysUiCustom, SystemUIDialog.Factory factory) {
        this.sysUiCustom = iSysUiCustom;
        this.dialogFactory = factory;
    }

    public final Dialog createConfirmationDialog(Context context, CharSequence charSequence, Consumer<Boolean> consumer) {
        if (!this.sysUiCustom.usingSysUiCustom()) {
            PanelConfirmationDialogFactory$createConfirmationDialog$listener$1 panelConfirmationDialogFactory$createConfirmationDialog$listener$1 = new PanelConfirmationDialogFactory$createConfirmationDialog$listener$1(0);
            panelConfirmationDialogFactory$createConfirmationDialog$listener$1.$response = consumer;
            VarHandle.storeStoreFence();
            SystemUIDialog systemUIDialogCreate = this.dialogFactory.create(context);
            systemUIDialogCreate.setTitle(systemUIDialogCreate.getContext().getString(R.string.controls_panel_authorization_title, charSequence));
            systemUIDialogCreate.setMessage(systemUIDialogCreate.getContext().getString(R.string.controls_panel_authorization, charSequence));
            systemUIDialogCreate.setCanceledOnTouchOutside(true);
            PanelConfirmationDialogFactory$createConfirmationDialog$1$1 panelConfirmationDialogFactory$createConfirmationDialog$1$1 = new PanelConfirmationDialogFactory$createConfirmationDialog$1$1(0);
            panelConfirmationDialogFactory$createConfirmationDialog$1$1.$response = consumer;
            VarHandle.storeStoreFence();
            systemUIDialogCreate.setOnCancelListener(panelConfirmationDialogFactory$createConfirmationDialog$1$1);
            systemUIDialogCreate.setPositiveButton(R.string.controls_dialog_ok, panelConfirmationDialogFactory$createConfirmationDialog$listener$1);
            systemUIDialogCreate.setNeutralButton(R.string.cancel, panelConfirmationDialogFactory$createConfirmationDialog$listener$1, true);
            return systemUIDialogCreate;
        }
        PanelConfirmationDialogFactory$createConfirmationDialog$listener$1 panelConfirmationDialogFactory$createConfirmationDialog$listener$12 = new PanelConfirmationDialogFactory$createConfirmationDialog$listener$1(1);
        panelConfirmationDialogFactory$createConfirmationDialog$listener$12.$response = consumer;
        VarHandle.storeStoreFence();
        COUIAlertDialogBuilder cOUIAlertDialogBuilder = new COUIAlertDialogBuilder(context.getApplicationContext());
        cOUIAlertDialogBuilder.setTitle((CharSequence) context.getString(R.string.controls_panel_authorization_title, charSequence));
        cOUIAlertDialogBuilder.setMessage((CharSequence) context.getString(R.string.controls_panel_authorization, charSequence));
        PanelConfirmationDialogFactory$createConfirmationDialog$1$1 panelConfirmationDialogFactory$createConfirmationDialog$1$12 = new PanelConfirmationDialogFactory$createConfirmationDialog$1$1(1);
        panelConfirmationDialogFactory$createConfirmationDialog$1$12.$response = consumer;
        VarHandle.storeStoreFence();
        cOUIAlertDialogBuilder.setOnCancelListener(panelConfirmationDialogFactory$createConfirmationDialog$1$12);
        cOUIAlertDialogBuilder.m8901setPositiveButton(R.string.controls_dialog_ok, (DialogInterface.OnClickListener) panelConfirmationDialogFactory$createConfirmationDialog$listener$12);
        cOUIAlertDialogBuilder.m8899setNeutralButton(R.string.cancel, (DialogInterface.OnClickListener) panelConfirmationDialogFactory$createConfirmationDialog$listener$12);
        AlertDialog alertDialogCreate = cOUIAlertDialogBuilder.create();
        alertDialogCreate.setCanceledOnTouchOutside(true);
        SystemUIDialog.applyFlags(alertDialogCreate, true);
        SystemUIDialog.registerDismissListener(alertDialogCreate, null);
        return alertDialogCreate;
    }
}
