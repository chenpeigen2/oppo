package com.android.systemui.statusbar.notification.helper;

import android.service.notification.StatusBarNotification;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class NotificationApplyDelayHelper {
    public Runnable getNotificationApplyTask(String str) {
        return null;
    }

    public boolean isNotificationApplyTaskContains(String str) {
        return false;
    }

    public boolean isNotificationCardShow(StatusBarNotification statusBarNotification) {
        return false;
    }

    public void putNotificationApplyTask(String str, Runnable runnable) {
    }

    public void removeNotificationApplyTask(String str) {
    }

    public void setSeedlingAnimatingState(boolean z) {
    }

    public boolean shouldBeReplacedByFluid(StatusBarNotification statusBarNotification) {
        return false;
    }
}
