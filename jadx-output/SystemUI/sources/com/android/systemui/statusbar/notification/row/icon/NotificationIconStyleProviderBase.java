package com.android.systemui.statusbar.notification.row.icon;

import android.content.Context;
import android.os.Bundle;
import android.service.notification.StatusBarNotification;
import java.util.Collection;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class NotificationIconStyleProviderBase implements NotificationIconStyleProvider {
    public static final Companion Companion = new Companion();
    private static final String OPLUS_SMALLICON_USE_APP_ICON = "oplus_smallicon_use_app_icon";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public abstract boolean packageHasAppIcon(StatusBarNotification statusBarNotification, Context context);

    @Override // com.android.systemui.statusbar.notification.row.icon.NotificationIconStyleProvider
    public abstract /* synthetic */ void purgeCache(Collection collection);

    @Override // com.android.systemui.statusbar.notification.row.icon.NotificationIconStyleProvider
    public boolean shouldShowAppIcon(StatusBarNotification statusBarNotification, Context context) {
        Bundle bundle = statusBarNotification.getNotification().extras;
        return bundle != null && bundle.getBoolean(OPLUS_SMALLICON_USE_APP_ICON, false) && !statusBarNotification.getNotification().extras.getBoolean("android.app.preferSmallIcon") && packageHasAppIcon(statusBarNotification, context);
    }
}
