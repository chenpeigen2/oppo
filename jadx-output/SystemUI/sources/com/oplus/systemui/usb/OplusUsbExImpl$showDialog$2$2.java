package com.oplus.systemui.usb;

import android.app.Activity;
import android.content.DialogInterface;
import android.util.Log;
import androidx.appcompat.app.AlertDialog;
import com.android.systemui.usb.OplusUsbDialogCallback;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusUsbExImpl$showDialog$2$2 implements DialogInterface.OnDismissListener {
    public /* synthetic */ Activity $activity;
    public /* synthetic */ OplusUsbDialogCallback $callback;
    public /* synthetic */ AlertDialog $dialog;
    public /* synthetic */ OplusUsbExImpl this$0;

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        Activity activity = this.$activity;
        AlertDialog alertDialog = this.$dialog;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_USB_DIALOG)) {
            Log.d("SystemUi--UsbDialog", "OplusUsbExImpl-->".concat("setOnDismissListener activity=" + activity + " ,mAlertDialog:" + alertDialog));
        }
        this.this$0.onCancel(this.$callback);
    }
}
