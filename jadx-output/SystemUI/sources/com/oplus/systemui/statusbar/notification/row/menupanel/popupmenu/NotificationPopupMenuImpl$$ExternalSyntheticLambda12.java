package com.oplus.systemui.statusbar.notification.row.menupanel.popupmenu;

import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class NotificationPopupMenuImpl$$ExternalSyntheticLambda12 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ NotificationPopupMenuImpl f$0;
    public /* synthetic */ ExpandableNotificationRow f$1;

    public /* synthetic */ NotificationPopupMenuImpl$$ExternalSyntheticLambda12(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return NotificationPopupMenuImpl.$r8$lambda$fpHzpmFQYbQMxQd6bNeO9Efwvnk(this.f$0, this.f$1);
            default:
                this.f$0.recordPopupMenuOperation(this.f$1, "close_popup_expose");
                return Unit.INSTANCE;
        }
    }
}
