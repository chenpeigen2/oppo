package com.android.systemui.statusbar.notification.icon.ui.viewbinder;

import com.android.systemui.statusbar.StatusBarIconView;
import com.android.systemui.statusbar.notification.collection.NotifPipeline;
import com.android.systemui.statusbar.notification.icon.ui.viewbinder.NotificationIconContainerViewBinder;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class StatusBarNotificationIconViewStore implements NotificationIconContainerViewBinder.IconViewStore {
    public final /* synthetic */ NotificationIconContainerViewBinder.IconViewStore $$delegate_0;

    public StatusBarNotificationIconViewStore(NotifPipeline notifPipeline) {
        this.$$delegate_0 = NotificationIconContainerViewBinderKt.iconViewStoreBy(notifPipeline, new StatusBarNotificationIconViewStore$$ExternalSyntheticLambda0());
    }

    @Override // com.android.systemui.statusbar.notification.icon.ui.viewbinder.NotificationIconContainerViewBinder.IconViewStore
    public StatusBarIconView iconView(String str) {
        return this.$$delegate_0.iconView(str);
    }
}
