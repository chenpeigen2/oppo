package com.android.systemui.logcat;

import android.content.DialogInterface;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class LogAccessDialogActivity$$ExternalSyntheticLambda1 implements DialogInterface.OnDismissListener {
    public /* synthetic */ LogAccessDialogActivity f$0;

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        LogAccessDialogActivity logAccessDialogActivity = this.f$0;
        logAccessDialogActivity.mAlert = null;
        logAccessDialogActivity.finish();
    }
}
