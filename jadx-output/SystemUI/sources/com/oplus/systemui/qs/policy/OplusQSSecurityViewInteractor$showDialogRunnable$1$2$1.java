package com.oplus.systemui.qs.policy;

import android.content.DialogInterface;
import androidx.appcompat.app.AlertDialog;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusQSSecurityViewInteractor$showDialogRunnable$1$2$1 implements DialogInterface.OnDismissListener {
    public /* synthetic */ AlertDialog $newDialog;
    public /* synthetic */ OplusQSSecurityViewInteractor this$0;

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        if (this.this$0.dialog == this.$newDialog) {
            this.this$0.dialog = null;
        }
    }
}
