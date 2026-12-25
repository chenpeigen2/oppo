package com.android.systemui.statusbar.notification.collection;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.service.notification.StatusBarNotification;
import android.util.Log;
import com.android.systemui.statusbar.notification.collection.notifcollection.CommonNotifCollection;
import com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class TargetSdkResolver {
    private final String TAG = "TargetSdkResolver";
    private final Context context;
    private final NotificationResolverEx notifcationResolverEx;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.collection.TargetSdkResolver$initialize$1, reason: invalid class name */
    public final class AnonymousClass1 implements NotifCollectionListener {
        public /* synthetic */ TargetSdkResolver this$0;

        @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener
        public final void onEntryBind(NotificationEntry notificationEntry, StatusBarNotification statusBarNotification) {
            TargetSdkResolver targetSdkResolver = this.this$0;
            notificationEntry.targetSdk = targetSdkResolver.notifcationResolverEx.getTargetSdkByPkg(targetSdkResolver, statusBarNotification);
        }
    }

    public TargetSdkResolver(Context context, NotificationResolverEx notificationResolverEx) {
        this.context = context;
        this.notifcationResolverEx = notificationResolverEx;
    }

    public final void initialize(CommonNotifCollection commonNotifCollection) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        commonNotifCollection.addCollectionListener(anonymousClass1);
        this.notifcationResolverEx.initialize();
    }

    public final int resolveNotificationSdk(StatusBarNotification statusBarNotification) throws PackageManager.NameNotFoundException {
        ApplicationInfo applicationInfo;
        ApplicationInfo applicationInfo2 = (ApplicationInfo) statusBarNotification.getNotification().extras.getParcelable("android.appInfo", ApplicationInfo.class);
        if (applicationInfo2 == null) {
            try {
                applicationInfo = statusBarNotification.getPackageManagerForUser(this.context).getApplicationInfo(statusBarNotification.getPackageName(), 0);
            } catch (PackageManager.NameNotFoundException e) {
                Log.e(this.TAG, "Failed looking up ApplicationInfo for " + statusBarNotification.getPackageName(), e);
                applicationInfo = null;
            }
            applicationInfo2 = applicationInfo;
        }
        if (applicationInfo2 != null) {
            return applicationInfo2.targetSdkVersion;
        }
        return 0;
    }
}
