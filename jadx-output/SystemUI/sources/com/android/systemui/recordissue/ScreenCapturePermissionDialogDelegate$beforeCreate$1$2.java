package com.android.systemui.recordissue;

import android.content.DialogInterface;
import com.android.systemui.statusbar.phone.SystemUIDialog;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ScreenCapturePermissionDialogDelegate$beforeCreate$1$2 implements DialogInterface.OnClickListener {
    public /* synthetic */ SystemUIDialog $this_apply;
    public /* synthetic */ ScreenCapturePermissionDialogDelegate this$0;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        this.this$0.state.markUserApprovalForScreenRecording();
        this.$this_apply.dismiss();
    }
}
