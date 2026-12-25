package com.oplus.systemui.clipboardoverlay;

import android.content.DialogInterface;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusEditTextActivity$dialogClickListener$1 implements DialogInterface.OnClickListener {
    public /* synthetic */ OplusEditTextActivity this$0;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        OplusEditTextActivity oplusEditTextActivity = this.this$0;
        if (i == -3) {
            OplusEditTextActivity.access$unSaveToClipboard(oplusEditTextActivity);
        } else {
            OplusEditTextActivity.access$dismissDialog(oplusEditTextActivity);
        }
    }
}
