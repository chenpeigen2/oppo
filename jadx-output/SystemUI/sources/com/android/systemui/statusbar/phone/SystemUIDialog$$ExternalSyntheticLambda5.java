package com.android.systemui.statusbar.phone;

import android.content.DialogInterface;
import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class SystemUIDialog$$ExternalSyntheticLambda5 implements View.OnClickListener {
    public /* synthetic */ SystemUIDialog f$0;
    public /* synthetic */ DialogInterface.OnClickListener f$1;
    public /* synthetic */ int f$2;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        SystemUIDialog systemUIDialog = this.f$0;
        DialogInterface.OnClickListener onClickListener = this.f$1;
        int i = this.f$2;
        int i2 = SystemUIDialog.$r8$clinit;
        onClickListener.onClick(systemUIDialog, i);
    }
}
