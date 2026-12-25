package com.android.systemui.logcat;

import android.content.DialogInterface;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class LogAccessDialogActivity$$ExternalSyntheticLambda0 implements DialogInterface.OnCancelListener {
    public /* synthetic */ LogAccessDialogActivity f$0;

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        LogAccessDialogActivity logAccessDialogActivity = this.f$0;
        int i = LogAccessDialogActivity.DIALOG_TIME_OUT;
        logAccessDialogActivity.declineLogAccess();
    }
}
