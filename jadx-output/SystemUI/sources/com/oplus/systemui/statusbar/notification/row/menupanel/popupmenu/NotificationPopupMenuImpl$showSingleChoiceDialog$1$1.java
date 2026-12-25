package com.oplus.systemui.statusbar.notification.row.menupanel.popupmenu;

import android.content.DialogInterface;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class NotificationPopupMenuImpl$showSingleChoiceDialog$1$1 implements DialogInterface.OnClickListener {
    public /* synthetic */ Function0 $onOperationClick;
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ NotificationPopupMenuImpl$showSingleChoiceDialog$1$1(int i) {
        this.$r8$classId = i;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.$r8$classId) {
            case 0:
                ((NotificationPopupMenuImpl$$ExternalSyntheticLambda9) this.$onOperationClick).invoke();
                break;
            case 1:
                ((NotificationPopupMenuImpl$$ExternalSyntheticLambda3) this.$onOperationClick).invoke();
                break;
            case 2:
                ((NotificationPopupMenuImpl$$ExternalSyntheticLambda0) this.$onOperationClick).invoke();
                break;
            default:
                ((NotificationPopupMenuImpl$$ExternalSyntheticLambda1) this.$onOperationClick).invoke();
                break;
        }
    }
}
