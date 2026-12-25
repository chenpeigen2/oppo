package com.android.systemui.statusbar.phone;

import android.content.DialogInterface;
import android.widget.Button;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class SystemUIDialog$$ExternalSyntheticLambda1 implements Runnable {
    public /* synthetic */ SystemUIDialog f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ DialogInterface.OnClickListener f$2;

    @Override // java.lang.Runnable
    public final void run() {
        SystemUIDialog systemUIDialog = this.f$0;
        int i = this.f$1;
        DialogInterface.OnClickListener onClickListener = this.f$2;
        int i2 = SystemUIDialog.$r8$clinit;
        Button button = systemUIDialog.getButton(i);
        SystemUIDialog$$ExternalSyntheticLambda5 systemUIDialog$$ExternalSyntheticLambda5 = new SystemUIDialog$$ExternalSyntheticLambda5();
        systemUIDialog$$ExternalSyntheticLambda5.f$0 = systemUIDialog;
        systemUIDialog$$ExternalSyntheticLambda5.f$1 = onClickListener;
        systemUIDialog$$ExternalSyntheticLambda5.f$2 = i;
        VarHandle.storeStoreFence();
        button.setOnClickListener(systemUIDialog$$ExternalSyntheticLambda5);
    }
}
