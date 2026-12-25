package com.android.systemui.controls.ui;

import android.app.PendingIntent;
import android.view.View;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class DetailDialog$1$1 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ DetailDialog this$0;

    public /* synthetic */ DetailDialog$1$1(int i) {
        this.$r8$classId = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws PendingIntent.CanceledException {
        switch (this.$r8$classId) {
            case 0:
                this.this$0.dismiss();
                break;
            case 1:
                this.this$0.dismiss();
                break;
            default:
                this.this$0.dismiss();
                DetailDialog detailDialog = this.this$0;
                DetailDialog$4$1$action$1 detailDialog$4$1$action$1 = new DetailDialog$4$1$action$1();
                detailDialog$4$1$action$1.this$0 = detailDialog;
                VarHandle.storeStoreFence();
                if (!detailDialog.getKeyguardStateController().isUnlocked()) {
                    this.this$0.getActivityStarter().dismissKeyguardThenExecute(detailDialog$4$1$action$1, null, true);
                    break;
                } else {
                    detailDialog$4$1$action$1.onDismiss();
                    break;
                }
        }
    }
}
