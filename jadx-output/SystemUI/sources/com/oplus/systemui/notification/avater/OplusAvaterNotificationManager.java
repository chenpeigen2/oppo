package com.oplus.systemui.notification.avater;

import android.content.Context;
import android.content.res.Resources;
import android.os.Handler;
import android.os.UserHandle;
import com.android.systemui.CoreStartable;
import com.android.systemui.statusbar.notification.collection.NotifPipeline;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusAvaterNotificationManager implements CoreStartable, NotifCollectionListener {
    private final Context context;
    private final NotifPipeline pipeline;

    public OplusAvaterNotificationManager(NotifPipeline notifPipeline, Context context) {
        this.pipeline = notifPipeline;
        this.context = context;
    }

    @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener
    public void onEntryAdded(NotificationEntry notificationEntry) throws Resources.NotFoundException {
        SystemAvaterNotificationHelper.getInstance(this.context).checkAndShowSystemAvatarNotification(this.context, notificationEntry.getSbn());
    }

    @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener
    public void onEntryUpdated(NotificationEntry notificationEntry) throws Resources.NotFoundException {
        SystemAvaterNotificationHelper.getInstance(this.context).checkAndShowSystemAvatarNotification(this.context, notificationEntry.getSbn());
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        SystemAvaterShareStateObserver.getInstance().registerForUserSwitch(this.context, -1, false);
        SystemAvaterReceiver.getInstance().register(this.context, UserHandle.ALL, (Handler) null);
        this.pipeline.addCollectionListener(this);
    }
}
