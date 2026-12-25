package com.oplus.systemui.statusbar.notification.row.menupanel.popupmenu;

import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref$BooleanRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class NotificationPopupMenuImpl$$ExternalSyntheticLambda10 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ NotificationPopupMenuImpl$$ExternalSyntheticLambda0 f$0;
    public /* synthetic */ Ref$BooleanRef f$1;
    public /* synthetic */ NotificationPopupMenuImpl f$2;
    public /* synthetic */ ExpandableNotificationRow f$3;

    public /* synthetic */ NotificationPopupMenuImpl$$ExternalSyntheticLambda10(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                NotificationPopupMenuImpl$$ExternalSyntheticLambda0 notificationPopupMenuImpl$$ExternalSyntheticLambda0 = this.f$0;
                Ref$BooleanRef ref$BooleanRef = this.f$1;
                NotificationPopupMenuImpl notificationPopupMenuImpl = this.f$2;
                ExpandableNotificationRow expandableNotificationRow = this.f$3;
                notificationPopupMenuImpl$$ExternalSyntheticLambda0.invoke();
                if (!ref$BooleanRef.element) {
                    notificationPopupMenuImpl.recordPopupMenuOperation(expandableNotificationRow, "close_undo");
                }
                break;
            default:
                NotificationPopupMenuImpl$$ExternalSyntheticLambda0 notificationPopupMenuImpl$$ExternalSyntheticLambda02 = this.f$0;
                Ref$BooleanRef ref$BooleanRef2 = this.f$1;
                NotificationPopupMenuImpl notificationPopupMenuImpl2 = this.f$2;
                ExpandableNotificationRow expandableNotificationRow2 = this.f$3;
                notificationPopupMenuImpl$$ExternalSyntheticLambda02.invoke();
                if (!ref$BooleanRef2.element) {
                    notificationPopupMenuImpl2.recordPopupMenuOperation(expandableNotificationRow2, "close_undo");
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
