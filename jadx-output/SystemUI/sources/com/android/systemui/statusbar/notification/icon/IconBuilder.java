package com.android.systemui.statusbar.notification.icon;

import _COROUTINE.CoroutineDebuggingKt$$ExternalSyntheticOutline0;
import android.app.Notification;
import android.content.Context;
import com.android.systemui.statusbar.StatusBarIconView;
import com.android.systemui.statusbar.notification.NotificationContentDescription;
import com.android.systemui.statusbar.notification.collection.BundleEntry;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import kotlin.Deprecated;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class IconBuilder {
    private final Context context;

    public IconBuilder(Context context) {
        this.context = context;
    }

    public final StatusBarIconView createIconView(NotificationEntry notificationEntry, Context context) {
        return new StatusBarIconView(context, CoroutineDebuggingKt$$ExternalSyntheticOutline0.m(notificationEntry.getSbn().getPackageName(), "/0x", Integer.toHexString(notificationEntry.getSbn().getId())), notificationEntry.getSbn(), false);
    }

    public final CharSequence getIconContentDescription(Notification notification) {
        return NotificationContentDescription.contentDescForNotification(this.context, notification);
    }

    public final StatusBarIconView createIconView(BundleEntry bundleEntry, Context context) {
        StatusBarIconView statusBarIconView = new StatusBarIconView(context, bundleEntry.getKey(), null, false);
        statusBarIconView.mBundleEntry = bundleEntry;
        return statusBarIconView;
    }

    @Deprecated
    public final StatusBarIconView createIconView(NotificationEntry notificationEntry) {
        return createIconView(notificationEntry, this.context);
    }

    @Deprecated
    public final StatusBarIconView createIconView(BundleEntry bundleEntry) {
        return createIconView(bundleEntry, this.context);
    }
}
