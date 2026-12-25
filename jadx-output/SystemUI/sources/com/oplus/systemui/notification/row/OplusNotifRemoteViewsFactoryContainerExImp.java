package com.oplus.systemui.notification.row;

import com.android.systemui.statusbar.notification.row.NotifRemoteViewsFactory;
import com.android.systemui.statusbar.notification.row.OplusNotifRemoteViewsFactoryContainerEx;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusNotifRemoteViewsFactoryContainerExImp implements OplusNotifRemoteViewsFactoryContainerEx {
    private final OplusNotificationDateTimeViewFactory factoryContainer;

    public OplusNotifRemoteViewsFactoryContainerExImp(OplusNotificationDateTimeViewFactory oplusNotificationDateTimeViewFactory) {
        this.factoryContainer = oplusNotificationDateTimeViewFactory;
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusNotifRemoteViewsFactoryContainerEx
    public void addExtraFactory(Set<NotifRemoteViewsFactory> set) {
        set.add(this.factoryContainer);
    }
}
