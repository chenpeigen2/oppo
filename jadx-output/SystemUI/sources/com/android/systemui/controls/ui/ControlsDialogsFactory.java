package com.android.systemui.controls.ui;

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
/* loaded from: classes3.dex */
public final class ControlsDialogsFactory {
    private final SystemUIDialog.Factory dialogFactory;
    private final ISysUiCustom sysUiCustom;

    public ControlsDialogsFactory(ISysUiCustom iSysUiCustom, SystemUIDialog.Factory factory) {
        this.sysUiCustom = iSysUiCustom;
        this.dialogFactory = factory;
    }

    public final Dialog createRemoveAppDialog(Context context, CharSequence charSequence, Consumer<Boolean> consumer) {
        if (!this.sysUiCustom.usingSysUiCustom()) {
            ControlsDialogsFactory$createRemoveAppDialog$listener$1 controlsDialogsFactory$createRemoveAppDialog$listener$1 = new ControlsDialogsFactory$createRemoveAppDialog$listener$1(0);
            controlsDialogsFactory$createRemoveAppDialog$listener$1.$response = consumer;
            VarHandle.storeStoreFence();
            SystemUIDialog systemUIDialogCreate = this.dialogFactory.create(context);
            systemUIDialogCreate.setTitle(context.getString(R.string.controls_panel_remove_app_authorization, charSequence));
            systemUIDialogCreate.setCanceledOnTouchOutside(true);
            ControlsDialogsFactory$createRemoveAppDialog$1$1 controlsDialogsFactory$createRemoveAppDialog$1$1 = new ControlsDialogsFactory$createRemoveAppDialog$1$1(0);
            controlsDialogsFactory$createRemoveAppDialog$1$1.$response = consumer;
            VarHandle.storeStoreFence();
            systemUIDialogCreate.setOnCancelListener(controlsDialogsFactory$createRemoveAppDialog$1$1);
            systemUIDialogCreate.setPositiveButton(R.string.controls_dialog_remove, controlsDialogsFactory$createRemoveAppDialog$listener$1);
            systemUIDialogCreate.setNeutralButton(R.string.cancel, controlsDialogsFactory$createRemoveAppDialog$listener$1, true);
            return systemUIDialogCreate;
        }
        ControlsDialogsFactory$createRemoveAppDialog$listener$1 controlsDialogsFactory$createRemoveAppDialog$listener$12 = new ControlsDialogsFactory$createRemoveAppDialog$listener$1(1);
        controlsDialogsFactory$createRemoveAppDialog$listener$12.$response = consumer;
        VarHandle.storeStoreFence();
        COUIAlertDialogBuilder cOUIAlertDialogBuilder = new COUIAlertDialogBuilder(context.getApplicationContext());
        cOUIAlertDialogBuilder.setTitle((CharSequence) context.getString(R.string.controls_panel_remove_app_authorization, charSequence));
        ControlsDialogsFactory$createRemoveAppDialog$1$1 controlsDialogsFactory$createRemoveAppDialog$1$12 = new ControlsDialogsFactory$createRemoveAppDialog$1$1(1);
        controlsDialogsFactory$createRemoveAppDialog$1$12.$response = consumer;
        VarHandle.storeStoreFence();
        cOUIAlertDialogBuilder.setOnCancelListener(controlsDialogsFactory$createRemoveAppDialog$1$12);
        cOUIAlertDialogBuilder.m8901setPositiveButton(R.string.controls_dialog_remove, (DialogInterface.OnClickListener) controlsDialogsFactory$createRemoveAppDialog$listener$12);
        cOUIAlertDialogBuilder.m8899setNeutralButton(R.string.cancel, (DialogInterface.OnClickListener) controlsDialogsFactory$createRemoveAppDialog$listener$12);
        AlertDialog alertDialogCreate = cOUIAlertDialogBuilder.create();
        alertDialogCreate.setCanceledOnTouchOutside(true);
        SystemUIDialog.applyFlags(alertDialogCreate, true);
        SystemUIDialog.registerDismissListener(alertDialogCreate, null);
        return alertDialogCreate;
    }
}
