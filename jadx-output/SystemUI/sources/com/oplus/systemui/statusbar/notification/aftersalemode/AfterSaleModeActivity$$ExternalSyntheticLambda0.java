package com.oplus.systemui.statusbar.notification.aftersalemode;

import android.content.DialogInterface;
import androidx.appcompat.app.AlertDialog;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class AfterSaleModeActivity$$ExternalSyntheticLambda0 implements DialogInterface.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ AfterSaleModeActivity f$0;

    public /* synthetic */ AfterSaleModeActivity$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        int i2 = this.$r8$classId;
        AfterSaleModeActivity afterSaleModeActivity = this.f$0;
        switch (i2) {
            case 0:
                AlertDialog alertDialog = afterSaleModeActivity.mDialog;
                if (alertDialog != null && alertDialog.isShowing()) {
                    afterSaleModeActivity.mDialog.dismiss();
                }
                afterSaleModeActivity.finish();
                break;
            default:
                int i3 = AfterSaleModeActivity.$r8$clinit;
                AfterSaleModeActivity$$ExternalSyntheticLambda2 afterSaleModeActivity$$ExternalSyntheticLambda2 = new AfterSaleModeActivity$$ExternalSyntheticLambda2();
                afterSaleModeActivity$$ExternalSyntheticLambda2.f$0 = afterSaleModeActivity;
                VarHandle.storeStoreFence();
                new Thread(afterSaleModeActivity$$ExternalSyntheticLambda2).start();
                break;
        }
    }
}
