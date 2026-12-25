package com.oplus.systemui.statusbar.notification.row.menupanel.popupmenu;

import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class NotificationPopupMenuImpl$$ExternalSyntheticLambda3 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ NotificationPopupMenuImpl$$ExternalSyntheticLambda1 f$0;
    public /* synthetic */ NotificationPopupMenuImpl f$1;
    public /* synthetic */ ExpandableNotificationRow f$2;

    public /* synthetic */ NotificationPopupMenuImpl$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                NotificationPopupMenuImpl$$ExternalSyntheticLambda1 notificationPopupMenuImpl$$ExternalSyntheticLambda1 = this.f$0;
                NotificationPopupMenuImpl notificationPopupMenuImpl = this.f$1;
                ExpandableNotificationRow expandableNotificationRow = this.f$2;
                notificationPopupMenuImpl$$ExternalSyntheticLambda1.invoke();
                notificationPopupMenuImpl.recordPopupMenuOperation(expandableNotificationRow, "conversation_mute");
                break;
            case 1:
                NotificationPopupMenuImpl$$ExternalSyntheticLambda1 notificationPopupMenuImpl$$ExternalSyntheticLambda12 = this.f$0;
                NotificationPopupMenuImpl notificationPopupMenuImpl2 = this.f$1;
                ExpandableNotificationRow expandableNotificationRow2 = this.f$2;
                notificationPopupMenuImpl$$ExternalSyntheticLambda12.invoke();
                notificationPopupMenuImpl2.recordPopupMenuOperation(expandableNotificationRow2, "conversation_unmute");
                break;
            default:
                NotificationPopupMenuImpl$$ExternalSyntheticLambda1 notificationPopupMenuImpl$$ExternalSyntheticLambda13 = this.f$0;
                NotificationPopupMenuImpl notificationPopupMenuImpl3 = this.f$1;
                ExpandableNotificationRow expandableNotificationRow3 = this.f$2;
                notificationPopupMenuImpl$$ExternalSyntheticLambda13.invoke();
                notificationPopupMenuImpl3.recordPopupMenuOperation(expandableNotificationRow3, "close_sucess");
                break;
        }
        return Unit.INSTANCE;
    }
}
