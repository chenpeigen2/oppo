package com.android.systemui.statusbar.notification.collection;

import android.os.Handler;
import android.service.notification.StatusBarNotification;
import com.android.systemui.statusbar.notification.collection.notifcollection.InternalNotifUpdater;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class NotifCollection$$ExternalSyntheticLambda0 implements InternalNotifUpdater {
    public /* synthetic */ NotifCollection f$0;
    public /* synthetic */ String f$1;

    public final void onInternalNotificationUpdate(String str, StatusBarNotification statusBarNotification) {
        NotifCollection notifCollection = this.f$0;
        String str2 = this.f$1;
        Handler handler = notifCollection.mMainHandler;
        NotifCollection$$ExternalSyntheticLambda12 notifCollection$$ExternalSyntheticLambda12 = new NotifCollection$$ExternalSyntheticLambda12();
        notifCollection$$ExternalSyntheticLambda12.f$0 = notifCollection;
        notifCollection$$ExternalSyntheticLambda12.f$1 = statusBarNotification;
        notifCollection$$ExternalSyntheticLambda12.f$2 = str2;
        notifCollection$$ExternalSyntheticLambda12.f$3 = str;
        VarHandle.storeStoreFence();
        handler.post(notifCollection$$ExternalSyntheticLambda12);
    }
}
