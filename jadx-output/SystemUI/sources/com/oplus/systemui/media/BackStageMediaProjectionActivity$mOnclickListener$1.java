package com.oplus.systemui.media;

import android.content.DialogInterface;
import android.util.Log;
import androidx.appcompat.app.AlertDialog;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class BackStageMediaProjectionActivity$mOnclickListener$1 implements DialogInterface.OnClickListener {
    public /* synthetic */ BackStageMediaProjectionActivity this$0;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        if (i == -2) {
            Log.i("BackStageMediaProjectionActivity", "stopRecording");
            BackStageMediaProjectionActivity.access$stopRecording(this.this$0);
        }
        AlertDialog alertDialog = this.this$0.mDialog;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
        if (this.this$0.isFinishing()) {
            return;
        }
        this.this$0.finish();
    }
}
