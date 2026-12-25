package com.android.systemui.statusbar.notification.row;

import android.content.Intent;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class NotificationMenuRow$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ NotificationMenuRow f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        NotificationMenuRow notificationMenuRow = this.f$0;
        notificationMenuRow.mParent.getGuts().resetFalsingCheck();
        ExpandableNotificationRow expandableNotificationRow = notificationMenuRow.mParent;
        notificationMenuRow.mNotificationActivityStarter.startNotificationGutsIntent(new Intent("android.settings.NOTIFICATION_BUNDLES"), 0, expandableNotificationRow);
        return Unit.INSTANCE;
    }
}
