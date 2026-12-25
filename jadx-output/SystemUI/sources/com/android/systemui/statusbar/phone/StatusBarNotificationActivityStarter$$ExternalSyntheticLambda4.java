package com.android.systemui.statusbar.phone;

import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.provider.LaunchFullScreenIntentProvider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class StatusBarNotificationActivityStarter$$ExternalSyntheticLambda4 implements LaunchFullScreenIntentProvider.Listener {
    public /* synthetic */ StatusBarNotificationActivityStarter f$0;

    @Override // com.android.systemui.statusbar.notification.collection.provider.LaunchFullScreenIntentProvider.Listener
    public final void onFullScreenIntentRequested(NotificationEntry notificationEntry) {
        this.f$0.launchFullScreenIntent(notificationEntry);
    }
}
