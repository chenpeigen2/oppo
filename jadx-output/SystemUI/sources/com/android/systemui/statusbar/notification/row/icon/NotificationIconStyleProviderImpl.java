package com.android.systemui.statusbar.notification.row.icon;

import android.content.Context;
import android.service.notification.StatusBarNotification;
import com.android.systemui.Dumpable;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.statusbar.notification.collection.NotifCollectionCache;
import com.android.systemui.util.DumpUtilsKt;
import com.android.systemui.util.time.SystemClock;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.Collection;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class NotificationIconStyleProviderImpl extends NotificationIconStyleProviderBase implements Dumpable {
    public static final Companion Companion = new Companion();
    public static final String TAG = "NotificationIconStyleProviderImpl";
    private final NotifCollectionCache cache;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public NotificationIconStyleProviderImpl(DumpManager dumpManager, SystemClock systemClock) {
        dumpManager.registerNormalDumpable(TAG, this);
        this.cache = new NotifCollectionCache(systemClock);
    }

    @Override // com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        PrintWriter printWriterAsIndenting = DumpUtilsKt.asIndenting(printWriter);
        printWriterAsIndenting.println("cache information:");
        printWriterAsIndenting.increaseIndent();
        try {
            this.cache.dump(printWriterAsIndenting, strArr);
        } finally {
            printWriterAsIndenting.decreaseIndent();
        }
    }

    @Override // com.android.systemui.statusbar.notification.row.icon.NotificationIconStyleProviderBase
    public boolean packageHasAppIcon(StatusBarNotification statusBarNotification, Context context) {
        NotifCollectionCache notifCollectionCache = this.cache;
        String packageName = statusBarNotification.getPackageName();
        NotificationIconStyleProviderImpl$$ExternalSyntheticLambda0 notificationIconStyleProviderImpl$$ExternalSyntheticLambda0 = new NotificationIconStyleProviderImpl$$ExternalSyntheticLambda0();
        notificationIconStyleProviderImpl$$ExternalSyntheticLambda0.f$0 = statusBarNotification;
        notificationIconStyleProviderImpl$$ExternalSyntheticLambda0.f$1 = context;
        notificationIconStyleProviderImpl$$ExternalSyntheticLambda0.f$2 = this;
        VarHandle.storeStoreFence();
        return ((Boolean) notifCollectionCache.getOrFetch(packageName, notificationIconStyleProviderImpl$$ExternalSyntheticLambda0)).booleanValue();
    }

    @Override // com.android.systemui.statusbar.notification.row.icon.NotificationIconStyleProviderBase, com.android.systemui.statusbar.notification.row.icon.NotificationIconStyleProvider
    public void purgeCache(Collection<String> collection) {
        this.cache.purge(collection);
    }
}
