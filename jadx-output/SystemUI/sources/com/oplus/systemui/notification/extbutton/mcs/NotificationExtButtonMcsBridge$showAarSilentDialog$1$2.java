package com.oplus.systemui.notification.extbutton.mcs;

import android.content.DialogInterface;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.oplus.systemui.notification.extbutton.ExtButtonControllerKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class NotificationExtButtonMcsBridge$showAarSilentDialog$1$2 implements DialogInterface.OnClickListener {
    public /* synthetic */ ExpandableNotificationRow $row;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        ExtButtonControllerKt.reportSilentPopupWindowAction(this.$row, "cancel", "0");
        dialogInterface.dismiss();
    }
}
