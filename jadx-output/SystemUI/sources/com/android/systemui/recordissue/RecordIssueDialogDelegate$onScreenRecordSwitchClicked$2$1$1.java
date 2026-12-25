package com.android.systemui.recordissue;

import android.content.DialogInterface;
import android.widget.Switch;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class RecordIssueDialogDelegate$onScreenRecordSwitchClicked$2$1$1 implements DialogInterface.OnCancelListener {
    public /* synthetic */ RecordIssueDialogDelegate this$0;

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        Switch r0 = this.this$0.screenRecordSwitch;
        if (r0 == null) {
            r0 = null;
        }
        r0.setChecked(false);
    }
}
