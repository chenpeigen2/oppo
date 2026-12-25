package com.oplus.systemui.usb;

import android.content.DialogInterface;
import androidx.appcompat.app.AlertDialog;
import com.android.systemui.usb.OplusUsbDialogCallback;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusUsbExImpl$showDialog$2$1$1 implements DialogInterface.OnClickListener {
    public /* synthetic */ OplusUsbDialogCallback $callback;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusUsbExImpl this$0;

    public /* synthetic */ OplusUsbExImpl$showDialog$2$1$1(int i) {
        this.$r8$classId = i;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.$r8$classId) {
            case 0:
                AlertDialog alertDialog = this.this$0.mAlertDialog;
                if (alertDialog != null) {
                    alertDialog.setOnDismissListener(null);
                }
                OplusUsbExImpl.access$onConfirm(this.this$0, this.$callback);
                break;
            default:
                AlertDialog alertDialog2 = this.this$0.mAlertDialog;
                if (alertDialog2 != null) {
                    alertDialog2.setOnDismissListener(null);
                }
                this.this$0.onCancel(this.$callback);
                break;
        }
    }
}
