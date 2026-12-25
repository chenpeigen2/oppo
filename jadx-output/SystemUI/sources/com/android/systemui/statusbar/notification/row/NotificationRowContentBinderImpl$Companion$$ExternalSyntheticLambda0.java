package com.android.systemui.statusbar.notification.row;

import android.view.NotificationHeaderView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class NotificationRowContentBinderImpl$Companion$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ExpandableNotificationRow f$0;
    public /* synthetic */ boolean f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                ExpandableNotificationRow expandableNotificationRow = this.f$0;
                expandableNotificationRow.setIsMinimized(this.f$1);
                expandableNotificationRow.setGroupHeader((NotificationHeaderView) obj);
                break;
            default:
                ExpandableNotificationRow expandableNotificationRow2 = this.f$0;
                expandableNotificationRow2.setIsMinimized(this.f$1);
                expandableNotificationRow2.setMinimizedGroupHeader((NotificationHeaderView) obj);
                break;
        }
        return Unit.INSTANCE;
    }
}
