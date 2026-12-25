package com.oplus.systemui.statusbar.notification.util;

import android.app.Notification;
import android.os.Bundle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusNotificationSmallIconUtil {
    public static final OplusNotificationSmallIconUtil INSTANCE = new OplusNotificationSmallIconUtil();
    private static final String OPLUS_SMALLICON_USE_APP_ICON = "oplus_smallicon_use_app_icon";

    public static final boolean useAppIconForSmallIcon(Notification notification) {
        Bundle bundle;
        return (notification == null || (bundle = notification.extras) == null || !bundle.getBoolean(OPLUS_SMALLICON_USE_APP_ICON, false)) ? false : true;
    }
}
