package com.android.systemui.statusbar.phone;

import android.content.DialogInterface;
import com.android.systemui.statusbar.phone.SystemUIDialog;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class SystemUIDialog$$ExternalSyntheticLambda0 implements DialogInterface.OnDismissListener {
    public /* synthetic */ SystemUIDialog.DismissReceiver f$0;
    public /* synthetic */ Runnable f$1;

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        SystemUIDialog.DismissReceiver dismissReceiver = this.f$0;
        Runnable runnable = this.f$1;
        int i = SystemUIDialog.$r8$clinit;
        dismissReceiver.unregister();
        if (runnable != null) {
            runnable.run();
        }
    }
}
