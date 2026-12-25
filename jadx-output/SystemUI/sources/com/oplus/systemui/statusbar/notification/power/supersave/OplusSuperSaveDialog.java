package com.oplus.systemui.statusbar.notification.power.supersave;

import android.content.Context;
import android.content.DialogInterface;
import android.view.Window;
import android.view.WindowManager;
import androidx.appcompat.app.AlertDialog;
import com.android.systemui.R;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.oplus.flexibletask.utils.FlexibleUtils;
import com.oplus.systemui.utils.OplusThemeApplyUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class OplusSuperSaveDialog {
    private final OplusSuperSaveNoticeCallback callback;
    private final Context context;
    private AlertDialog dialog;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.notification.power.supersave.OplusSuperSaveDialog$show$2, reason: invalid class name */
    public final class AnonymousClass2 implements DialogInterface.OnDismissListener {
        public /* synthetic */ OplusSuperSaveDialog this$0;

        @Override // android.content.DialogInterface.OnDismissListener
        public final void onDismiss(DialogInterface dialogInterface) {
            this.this$0.getCallback().onDismiss();
        }
    }

    public OplusSuperSaveDialog(Context context, OplusSuperSaveNoticeCallback oplusSuperSaveNoticeCallback) {
        this.context = context;
        this.callback = oplusSuperSaveNoticeCallback;
    }

    public final OplusSuperSaveNoticeCallback getCallback() {
        return this.callback;
    }

    public final Context getContext() {
        return this.context;
    }

    public final AlertDialog getDialog() {
        return this.dialog;
    }

    public final void hide() {
        AlertDialog alertDialog = this.dialog;
        if (alertDialog != null && alertDialog.isShowing()) {
            alertDialog.dismiss();
            this.dialog = null;
        }
        this.callback.onDismiss();
    }

    public final boolean isShowing() {
        AlertDialog alertDialog = this.dialog;
        if (alertDialog != null) {
            return alertDialog.isShowing();
        }
        return false;
    }

    public final void setDialog(AlertDialog alertDialog) {
        this.dialog = alertDialog;
    }

    public void show(String str, String str2) {
        WindowManager.LayoutParams attributes;
        AlertDialog alertDialog = this.dialog;
        if (alertDialog == null || !alertDialog.isShowing()) {
            COUIAlertDialogBuilder cOUIAlertDialogBuilder = new COUIAlertDialogBuilder(OplusThemeApplyUtil.toAppContextTheme(this.context), R.style.COUIAlertDialog_BottomWarning);
            cOUIAlertDialogBuilder.setTitle((CharSequence) str);
            if (str2.length() > 0) {
                cOUIAlertDialogBuilder.setMessage((CharSequence) str2);
            }
            cOUIAlertDialogBuilder.setBlurBackgroundDrawable(true);
            cOUIAlertDialogBuilder.m8901setPositiveButton(R.string.button_confirm, (DialogInterface.OnClickListener) null);
            AnonymousClass2 anonymousClass2 = new AnonymousClass2();
            anonymousClass2.this$0 = this;
            VarHandle.storeStoreFence();
            cOUIAlertDialogBuilder.setOnDismissListener(anonymousClass2);
            AlertDialog alertDialogCreate = cOUIAlertDialogBuilder.create();
            this.dialog = alertDialogCreate;
            if (alertDialogCreate != null) {
                Window window = alertDialogCreate.getWindow();
                if (window != null) {
                    window.setType(FlexibleUtils.FLEXIBLE_TASK_CLOSE_EVENT);
                }
                Window window2 = alertDialogCreate.getWindow();
                if (window2 != null) {
                    window2.addFlags(2621440);
                }
                Window window3 = alertDialogCreate.getWindow();
                if (window3 != null && (attributes = window3.getAttributes()) != null) {
                    attributes.privateFlags |= 16;
                }
                alertDialogCreate.setCancelable(false);
                alertDialogCreate.show();
                cOUIAlertDialogBuilder.updateViewAfterShown();
            }
        }
    }
}
