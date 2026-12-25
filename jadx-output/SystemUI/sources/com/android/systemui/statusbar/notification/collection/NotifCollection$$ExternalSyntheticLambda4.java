package com.android.systemui.statusbar.notification.collection;

import android.hidl.base.V1_0.DebugInfo$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.systemui.statusbar.notification.NotificationUtils;
import com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionLogger;
import com.android.systemui.statusbar.notification.collection.notifcollection.NotifDismissInterceptor;
import com.android.systemui.statusbar.notification.collection.notifcollection.NotifLifetimeExtender;
import com.android.systemui.util.Assert;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class NotifCollection$$ExternalSyntheticLambda4 implements NotifDismissInterceptor.OnEndDismissInterception, NotifLifetimeExtender.OnEndLifetimeExtensionCallback {
    public /* synthetic */ NotifCollection f$0;

    public void onEndLifetimeExtension(NotificationEntry notificationEntry, NotifLifetimeExtender notifLifetimeExtender) {
        NotifCollection notifCollection = this.f$0;
        NotifCollectionLogger notifCollectionLogger = notifCollection.mLogger;
        Assert.isMainThread();
        if (notifCollection.mAttached) {
            notifCollection.checkForReentrantCall();
            NotificationEntry entry = notifCollection.getEntry(notificationEntry.getKey());
            String strLogKey = NotificationUtils.logKey(notificationEntry);
            String str = entry == null ? "null" : notificationEntry == entry ? "same" : "different";
            if (notificationEntry != entry) {
                notifCollectionLogger.logEntryBeingExtendedNotInCollection(notificationEntry, notifLifetimeExtender, str);
            }
            if (!notificationEntry.mLifetimeExtenders.remove(notifLifetimeExtender)) {
                throw ((IllegalStateException) notifCollection.mEulogizer.record(new IllegalStateException(DebugInfo$$ExternalSyntheticOutline0.m(ExifInterface$$ExternalSyntheticOutline1.m("Cannot end lifetime extension for extender \"", notifLifetimeExtender.getName(), "\" of entry ", strLogKey, " (collection entry is "), str, ")"))));
            }
            notifCollectionLogger.logLifetimeExtensionEnded(notificationEntry, notifLifetimeExtender, ((ArrayList) notificationEntry.mLifetimeExtenders).size());
            if (((ArrayList) notificationEntry.mLifetimeExtenders).size() <= 0 && notifCollection.tryRemoveNotification(notificationEntry)) {
                notifCollection.mHasSkipPostBuildList = false;
                notifCollection.dispatchEventsAndRebuildList("onEndLifetimeExtension", false);
            }
        }
    }
}
