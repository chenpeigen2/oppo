package com.oplus.systemui.media;

import android.content.DialogInterface;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class BackStageMediaProjectionActivity$onCancelListener$1 implements DialogInterface.OnCancelListener {
    public /* synthetic */ BackStageMediaProjectionActivity this$0;

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        if (this.this$0.isFinishing()) {
            return;
        }
        this.this$0.finish();
    }
}
