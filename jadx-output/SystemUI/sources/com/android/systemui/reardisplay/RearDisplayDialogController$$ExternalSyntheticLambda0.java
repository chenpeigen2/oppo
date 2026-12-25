package com.android.systemui.reardisplay;

import android.content.DialogInterface;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class RearDisplayDialogController$$ExternalSyntheticLambda0 implements DialogInterface.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ RearDisplayDialogController f$0;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        int i2 = this.$r8$classId;
        RearDisplayDialogController rearDisplayDialogController = this.f$0;
        switch (i2) {
            case 0:
                rearDisplayDialogController.closeOverlayAndNotifyService(false);
                break;
            default:
                rearDisplayDialogController.closeOverlayAndNotifyService(true);
                break;
        }
    }
}
