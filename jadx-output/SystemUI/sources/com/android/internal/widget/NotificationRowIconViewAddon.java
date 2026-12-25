package com.android.internal.widget;

import android.graphics.drawable.Drawable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class NotificationRowIconViewAddon {
    public static final NotificationRowIconViewAddon INSTANCE = new NotificationRowIconViewAddon();

    public static final void updateAppIcon(NotificationRowIconView notificationRowIconView, Drawable drawable) {
        if (notificationRowIconView == null || drawable == null) {
            return;
        }
        notificationRowIconView.updateAppIcon(drawable);
    }
}
