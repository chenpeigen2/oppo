package com.oplus.systemui.usb;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.util.Log;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.appcompat.app.AlertDialog;
import com.android.systemui.R;
import com.android.systemui.usb.OplusUsbDialogCallback;
import com.android.systemui.usb.OplusUsbEx;
import com.android.systemui.usb.UsbDialogActivity;
import com.coui.appcompat.checkbox.COUICheckBox;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.theme.COUIThemeOverlay;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusUsbExImpl extends OplusUsbEx {
    private static final Companion Companion = new Companion();
    private static final String TAG = "OplusUsbExImpl";
    private AlertDialog mAlertDialog;
    private COUIAlertDialogBuilder mAlertDialogBuilder;
    private COUICheckBox mCheckbox;
    private View mCheckboxView;
    private View mPendingShowDecorView;
    private Runnable mShowRunnable;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public OplusUsbExImpl(Context context) {
    }

    public static final void access$onConfirm(OplusUsbExImpl oplusUsbExImpl, OplusUsbDialogCallback oplusUsbDialogCallback) {
        if (oplusUsbDialogCallback != null) {
            COUICheckBox cOUICheckBox = oplusUsbExImpl.mCheckbox;
            boolean z = false;
            if (cOUICheckBox != null && cOUICheckBox.isChecked()) {
                z = true;
            }
            UsbDialogActivity usbDialogActivity = ((UsbDialogActivity.AnonymousClass1) oplusUsbDialogCallback).this$0;
            usbDialogActivity.mOplusAlwaysUseChecked = z;
            usbDialogActivity.onConfirm();
        }
        oplusUsbExImpl.cancelPendingShow();
        oplusUsbExImpl.mAlertDialog = null;
        oplusUsbExImpl.mAlertDialogBuilder = null;
        oplusUsbExImpl.mCheckboxView = null;
        oplusUsbExImpl.mCheckbox = null;
    }

    public final void cancelPendingShow() {
        Runnable runnable;
        View view = this.mPendingShowDecorView;
        if (view != null && (runnable = this.mShowRunnable) != null) {
            view.removeCallbacks(runnable);
        }
        this.mShowRunnable = null;
        this.mPendingShowDecorView = null;
    }

    public final void dismissDialog() {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_USB_DIALOG)) {
            Log.d("SystemUi--UsbDialog", "OplusUsbExImpl-->dismissDialog");
        }
        AlertDialog alertDialog = this.mAlertDialog;
        if (alertDialog != null) {
            alertDialog.setOnDismissListener(null);
        }
        AlertDialog alertDialog2 = this.mAlertDialog;
        if (alertDialog2 != null) {
            alertDialog2.dismiss();
        }
        cancelPendingShow();
        this.mAlertDialog = null;
        this.mAlertDialogBuilder = null;
        this.mCheckboxView = null;
        this.mCheckbox = null;
    }

    public final void onCancel(OplusUsbDialogCallback oplusUsbDialogCallback) {
        if (oplusUsbDialogCallback != null) {
            ((UsbDialogActivity.AnonymousClass1) oplusUsbDialogCallback).this$0.finish();
        }
        cancelPendingShow();
        this.mAlertDialog = null;
        this.mAlertDialogBuilder = null;
        this.mCheckboxView = null;
        this.mCheckbox = null;
    }

    @Override // com.android.systemui.usb.OplusUsbEx
    public void setupActivityWindow(Activity activity) {
        Window window = activity.getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.clearFlags(2);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.dimAmount = 0.0f;
            window.setAttributes(attributes);
        }
    }

    @Override // com.android.systemui.usb.OplusUsbEx
    public void showDialog(Activity activity, CharSequence charSequence, CharSequence charSequence2, boolean z, CharSequence charSequence3, OplusUsbDialogCallback oplusUsbDialogCallback) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_USB_DIALOG)) {
            Log.d("SystemUi--UsbDialog", "OplusUsbExImpl-->".concat("showDialog showAlwaysUseCheckBox=" + z + ", activity=" + activity + ", OplusUsbExImpl=" + this));
        }
        AlertDialog alertDialog = this.mAlertDialog;
        int i = 1;
        if (alertDialog != null && alertDialog.isShowing()) {
            LogUtil.i$default(LogUtil.TAG_USB_DIALOG, TAG, "dialog is showing", null, 8);
            return;
        }
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(activity, R.style.Theme_COUI_Main);
        COUIThemeOverlay.getInstance().applyThemeOverlays(contextThemeWrapper);
        if (z) {
            View viewInflate = LayoutInflater.from(contextThemeWrapper).inflate(R.layout.oplus_usb_permission_checkbox, (ViewGroup) null);
            this.mCheckboxView = viewInflate;
            COUICheckBox cOUICheckBox = viewInflate != null ? (COUICheckBox) viewInflate.findViewById(R.id.opus_usb_permission_dialog_checkbox) : null;
            this.mCheckbox = cOUICheckBox;
            if (cOUICheckBox != null) {
                cOUICheckBox.setText(charSequence3);
            }
        }
        COUIAlertDialogBuilder cOUIAlertDialogBuilder = new COUIAlertDialogBuilder(contextThemeWrapper, R.style.COUIAlertDialog_BottomAssignment);
        cOUIAlertDialogBuilder.setTitle(charSequence);
        cOUIAlertDialogBuilder.setMessage(charSequence2);
        if (z) {
            cOUIAlertDialogBuilder.setView(this.mCheckboxView);
        }
        OplusUsbExImpl$showDialog$2$1$1 oplusUsbExImpl$showDialog$2$1$1 = new OplusUsbExImpl$showDialog$2$1$1(0);
        oplusUsbExImpl$showDialog$2$1$1.this$0 = this;
        oplusUsbExImpl$showDialog$2$1$1.$callback = oplusUsbDialogCallback;
        VarHandle.storeStoreFence();
        cOUIAlertDialogBuilder.setPositiveButton$1(android.R.string.ok, oplusUsbExImpl$showDialog$2$1$1);
        OplusUsbExImpl$showDialog$2$1$1 oplusUsbExImpl$showDialog$2$1$12 = new OplusUsbExImpl$showDialog$2$1$1(i);
        oplusUsbExImpl$showDialog$2$1$12.this$0 = this;
        oplusUsbExImpl$showDialog$2$1$12.$callback = oplusUsbDialogCallback;
        VarHandle.storeStoreFence();
        cOUIAlertDialogBuilder.m8897setNegativeButton(android.R.string.cancel, (DialogInterface.OnClickListener) oplusUsbExImpl$showDialog$2$1$12);
        cOUIAlertDialogBuilder.setBlurBackgroundDrawable(false);
        this.mAlertDialogBuilder = cOUIAlertDialogBuilder;
        AlertDialog alertDialogCreate = cOUIAlertDialogBuilder.create();
        if (alertDialogCreate == null) {
            LogUtil.e$default(LogUtil.TAG_USB_DIALOG, TAG, "dialog is null", null, 8);
            onCancel(oplusUsbDialogCallback);
            return;
        }
        this.mAlertDialog = alertDialogCreate;
        OplusUsbExImpl$showDialog$2$2 oplusUsbExImpl$showDialog$2$2 = new OplusUsbExImpl$showDialog$2$2();
        oplusUsbExImpl$showDialog$2$2.this$0 = this;
        oplusUsbExImpl$showDialog$2$2.$callback = oplusUsbDialogCallback;
        oplusUsbExImpl$showDialog$2$2.$activity = activity;
        oplusUsbExImpl$showDialog$2$2.$dialog = alertDialogCreate;
        VarHandle.storeStoreFence();
        alertDialogCreate.setOnDismissListener(oplusUsbExImpl$showDialog$2$2);
        COUIAlertDialogBuilder cOUIAlertDialogBuilder2 = this.mAlertDialogBuilder;
        Window window = activity.getWindow();
        View decorView = window != null ? window.getDecorView() : null;
        if (decorView == null) {
            LogUtil.e$default(LogUtil.TAG_USB_DIALOG, TAG, "decorView is null", null, 8);
            cancelPendingShow();
            dismissDialog();
            onCancel(oplusUsbDialogCallback);
            return;
        }
        cancelPendingShow();
        OplusUsbExImpl$scheduleShow$showRunnable$1 oplusUsbExImpl$scheduleShow$showRunnable$1 = new OplusUsbExImpl$scheduleShow$showRunnable$1();
        oplusUsbExImpl$scheduleShow$showRunnable$1.this$0 = this;
        oplusUsbExImpl$scheduleShow$showRunnable$1.$activity = activity;
        oplusUsbExImpl$scheduleShow$showRunnable$1.$dialog = alertDialogCreate;
        oplusUsbExImpl$scheduleShow$showRunnable$1.$builder = cOUIAlertDialogBuilder2;
        oplusUsbExImpl$scheduleShow$showRunnable$1.$callback = oplusUsbDialogCallback;
        VarHandle.storeStoreFence();
        this.mShowRunnable = oplusUsbExImpl$scheduleShow$showRunnable$1;
        this.mPendingShowDecorView = decorView;
        decorView.post(oplusUsbExImpl$scheduleShow$showRunnable$1);
    }
}
