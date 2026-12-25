package com.oplus.systemui.statusbar.notification.row.menupanel.popupmenu;

import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref$BooleanRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class NotificationPopupMenuImpl$$ExternalSyntheticLambda9 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Ref$BooleanRef f$0;
    public /* synthetic */ NotificationPopupMenuImpl$$ExternalSyntheticLambda1 f$1;
    public /* synthetic */ NotificationPopupMenuImpl f$2;
    public /* synthetic */ ExpandableNotificationRow f$3;

    public /* synthetic */ NotificationPopupMenuImpl$$ExternalSyntheticLambda9(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                Ref$BooleanRef ref$BooleanRef = this.f$0;
                NotificationPopupMenuImpl$$ExternalSyntheticLambda1 notificationPopupMenuImpl$$ExternalSyntheticLambda1 = this.f$1;
                NotificationPopupMenuImpl notificationPopupMenuImpl = this.f$2;
                ExpandableNotificationRow expandableNotificationRow = this.f$3;
                ref$BooleanRef.element = true;
                notificationPopupMenuImpl$$ExternalSyntheticLambda1.invoke();
                notificationPopupMenuImpl.recordPopupMenuOperation(expandableNotificationRow, "close_sucess");
                return Unit.INSTANCE;
            default:
                return NotificationPopupMenuImpl.m10586$r8$lambda$2StZBttk8bxEgpbN6I83t4qnOM(this.f$0, this.f$1, this.f$2, this.f$3);
        }
    }
}
