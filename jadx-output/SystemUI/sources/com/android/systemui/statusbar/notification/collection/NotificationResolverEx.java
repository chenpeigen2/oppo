package com.android.systemui.statusbar.notification.collection;

import android.app.Notification;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.service.notification.StatusBarNotification;
import kotlin.coroutines.Continuation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class NotificationResolverEx {
    public static final Companion Companion = new Companion();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public void clearAllPackageIcons() {
    }

    public String getAppName(Context context, Notification notification) {
        return "";
    }

    public Drawable getHeaderIconBadgeDrawable(String str) {
        return null;
    }

    public String getLabelByPkg(String str) {
        return "";
    }

    public Object getPackageIcon(String str, Continuation continuation) {
        return null;
    }

    public Object getPackageIconForNotification(StatusBarNotification statusBarNotification, Continuation continuation) {
        return null;
    }

    public Object getPackageIconWithUserId(String str, Integer num, Continuation continuation) {
        return null;
    }

    public int getTargetSdkByPkg(TargetSdkResolver targetSdkResolver, StatusBarNotification statusBarNotification) {
        return targetSdkResolver.resolveNotificationSdk(statusBarNotification);
    }

    public void initialize() {
    }

    public void putHeaderIconBadgeDrawable(String str, Drawable drawable) {
    }

    public void removeHeaderIconBadgeDrawable(String str) {
    }

    public void updatePackage(String str, int i, int i2) {
    }

    public int getTargetSdkByPkg(String str, int i) {
        return 0;
    }
}
