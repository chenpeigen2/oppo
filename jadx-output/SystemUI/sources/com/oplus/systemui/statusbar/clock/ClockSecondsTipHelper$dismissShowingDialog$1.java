package com.oplus.systemui.statusbar.clock;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import androidx.appcompat.app.AlertDialog;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class ClockSecondsTipHelper$dismissShowingDialog$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ String $reason;
    public /* synthetic */ ClockSecondsTipHelper this$0;

    public /* synthetic */ ClockSecondsTipHelper$dismissShowingDialog$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                AlertDialog alertDialog = this.this$0.dialog;
                if (alertDialog != null && alertDialog.isShowing()) {
                    LogUtil.i$default(LogUtil.TAG_STATUSBAR, "ClockSecondsTipHelper", FileProvider$$ExternalSyntheticOutline0.m("dismiss tip dialog reason=", this.$reason), null, 8);
                    alertDialog.dismiss();
                    break;
                }
                break;
            default:
                AlertDialog alertDialog2 = this.this$0.dialog;
                if (alertDialog2 != null) {
                    alertDialog2.dismiss();
                }
                LogUtil.i$default(LogUtil.TAG_STATUSBAR, "ClockSecondsTipHelper", "rebuild tip dialog reason=".concat(this.$reason), null, 8);
                ClockSecondsTipHelper.access$showDialog(this.this$0);
                break;
        }
    }
}
