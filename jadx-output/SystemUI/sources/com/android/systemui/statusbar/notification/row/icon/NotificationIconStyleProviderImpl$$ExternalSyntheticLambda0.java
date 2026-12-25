package com.android.systemui.statusbar.notification.row.icon;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.service.notification.StatusBarNotification;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class NotificationIconStyleProviderImpl$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ StatusBarNotification f$0;
    public /* synthetic */ Context f$1;
    public /* synthetic */ NotificationIconStyleProviderImpl f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Context packageContext = this.f$0.getPackageContext(this.f$1);
        packageContext.getClass();
        ApplicationInfo applicationInfo = packageContext.getApplicationInfo();
        boolean z = false;
        if (applicationInfo != null && (applicationInfo.flags & 1) != 0 && packageContext.getPackageManager().getLaunchIntentForPackage(applicationInfo.packageName, true) == null) {
            z = true;
        }
        return Boolean.valueOf(!z);
    }
}
