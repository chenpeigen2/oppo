package com.oplus.systemui.notification.collection.drivingmode;

import android.content.Context;
import com.android.systemui.CoreStartable;
import com.android.systemui.statusbar.notification.collection.NotifPipeline;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusDrivingModeManager implements CoreStartable, NotifCollectionListener {
    private final Context context;
    private final NotifPipeline pipeline;

    public OplusDrivingModeManager(Context context, NotifPipeline notifPipeline) {
        this.context = context;
        this.pipeline = notifPipeline;
    }

    @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener
    public void onEntryAdded(NotificationEntry notificationEntry) {
        DrivingModeHelper.Companion.getInstance().onNotificationPosted$vendor__oplus__packages__apps__systemui__oplus_systemui__android_common__Oplus_SystemUI_application_domestic(notificationEntry.getSbn());
    }

    @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener
    public void onEntryRemoved(NotificationEntry notificationEntry, int i) {
        DrivingModeHelper.Companion.getInstance().onNotificationRemoved$vendor__oplus__packages__apps__systemui__oplus_systemui__android_common__Oplus_SystemUI_application_domestic(notificationEntry.getSbn());
    }

    @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener
    public void onEntryUpdated(NotificationEntry notificationEntry) {
        DrivingModeHelper.Companion.getInstance().onNotificationPosted$vendor__oplus__packages__apps__systemui__oplus_systemui__android_common__Oplus_SystemUI_application_domestic(notificationEntry.getSbn());
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        DrivingModeHelper.Companion.getInstance().init$vendor__oplus__packages__apps__systemui__oplus_systemui__android_common__Oplus_SystemUI_application_domestic(this.context);
        this.pipeline.addCollectionListener(this);
    }
}
