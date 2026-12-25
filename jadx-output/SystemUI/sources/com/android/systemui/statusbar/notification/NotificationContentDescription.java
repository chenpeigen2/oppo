package com.android.systemui.statusbar.notification;

import android.app.Notification;
import android.content.Context;
import com.android.systemui.R;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class NotificationContentDescription {
    public static final CharSequence contentDescForNotification(Context context, Notification notification) {
        String strLoadHeaderAppName = notification.loadHeaderAppName(context);
        if (strLoadHeaderAppName == null) {
            strLoadHeaderAppName = "";
        }
        return context.getString(R.string.accessibility_desc_notification_icon, strLoadHeaderAppName, "");
    }
}
