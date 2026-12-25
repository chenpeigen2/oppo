package com.oplus.systemui.statusbar.notification.row.menupanel.popupmenu;

import android.content.DialogInterface;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class NotificationPopupMenuImpl$showDialog$1$3 implements DialogInterface.OnDismissListener {
    public /* synthetic */ Function0 $onDismiss;
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ NotificationPopupMenuImpl$showDialog$1$3(int i) {
        this.$r8$classId = i;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        switch (this.$r8$classId) {
            case 0:
                this.$onDismiss.invoke();
                break;
            case 1:
                ((NotificationPopupMenuImpl$$ExternalSyntheticLambda0) this.$onDismiss).invoke();
                break;
            default:
                ((NotificationPopupMenuImpl$$ExternalSyntheticLambda10) this.$onDismiss).invoke();
                break;
        }
    }
}
