package com.oplus.systemui.statusbar.notification.power.supersave;

import android.content.Context;
import android.content.DialogInterface;
import android.view.Window;
import android.view.WindowManager;
import androidx.appcompat.app.AlertDialog;
import com.android.systemui.R;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.oplus.systemui.subdisplay.OplusSubDisplayUtils;
import com.oplus.systemui.utils.OplusThemeApplyUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusSubDisplaySuperSaveCountDownDialog {
    private final OplusSuperSaveNoticeCallback callback;
    private final Context context;
    private AlertDialog dialog;
    private Context windowContext;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.notification.power.supersave.OplusSubDisplaySuperSaveCountDownDialog$show$2, reason: invalid class name */
    public final class AnonymousClass2 implements DialogInterface.OnDismissListener {
        public /* synthetic */ OplusSubDisplaySuperSaveCountDownDialog this$0;

        @Override // android.content.DialogInterface.OnDismissListener
        public final void onDismiss(DialogInterface dialogInterface) {
            this.this$0.callback.onDismiss();
        }
    }

    public OplusSubDisplaySuperSaveCountDownDialog(Context context, OplusSuperSaveNoticeCallback oplusSuperSaveNoticeCallback) {
        this.context = context;
        this.callback = oplusSuperSaveNoticeCallback;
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

    public final void onTimerChange(int i) {
        String quantityString = this.context.getResources().getQuantityString(R.plurals.oplus_super_save_enter_unlock_des, i, Integer.valueOf(i));
        AlertDialog alertDialog = this.dialog;
        if (alertDialog != null) {
            alertDialog.setMessage(quantityString);
        }
    }

    public final void show(int i) {
        WindowManager.LayoutParams attributes;
        Context context = this.context;
        OplusSubDisplayUtils.Companion companion = OplusSubDisplayUtils.Companion;
        if (companion.getInstance(context).getSupportSubDisplay()) {
            AlertDialog alertDialog = this.dialog;
            if (alertDialog == null || !alertDialog.isShowing()) {
                String string = this.context.getString(R.string.oplus_super_save_enter_unlock_title);
                String quantityString = this.context.getResources().getQuantityString(R.plurals.oplus_super_save_enter_unlock_des, i, Integer.valueOf(i));
                Context subDisplayContext = companion.getInstance(this.context).getSubDisplayContext();
                this.windowContext = subDisplayContext;
                COUIAlertDialogBuilder cOUIAlertDialogBuilder = new COUIAlertDialogBuilder(OplusThemeApplyUtil.toAppContextTheme(subDisplayContext), R.style.COUIAlertDialog_BottomWarning);
                cOUIAlertDialogBuilder.setTitle((CharSequence) string);
                cOUIAlertDialogBuilder.setMessage((CharSequence) quantityString);
                AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                anonymousClass2.this$0 = this;
                VarHandle.storeStoreFence();
                cOUIAlertDialogBuilder.setOnDismissListener(anonymousClass2);
                cOUIAlertDialogBuilder.m8901setPositiveButton(R.string.button_confirm, (DialogInterface.OnClickListener) null);
                cOUIAlertDialogBuilder.setBlurBackgroundDrawable(true);
                AlertDialog alertDialogCreate = cOUIAlertDialogBuilder.create();
                this.dialog = alertDialogCreate;
                if (alertDialogCreate != null) {
                    Window window = alertDialogCreate.getWindow();
                    if (window != null) {
                        window.setType(2038);
                    }
                    alertDialogCreate.getDelegate().setLocalNightMode(1);
                    Window window2 = alertDialogCreate.getWindow();
                    if (window2 != null && (attributes = window2.getAttributes()) != null) {
                        attributes.privateFlags |= 16;
                    }
                    alertDialogCreate.setCancelable(false);
                    alertDialogCreate.show();
                    cOUIAlertDialogBuilder.updateViewAfterShown();
                }
            }
        }
    }
}
