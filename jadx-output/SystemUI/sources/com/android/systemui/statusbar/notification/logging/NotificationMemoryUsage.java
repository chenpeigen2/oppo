package com.android.systemui.statusbar.notification.logging;

import android.app.Notification;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class NotificationMemoryUsage {
    private final Notification notification;
    private final String notificationKey;
    private final NotificationObjectUsage objectUsage;
    private final String packageName;
    public final int uid;
    private final List<NotificationViewUsage> viewUsage;

    public NotificationMemoryUsage(String str, int i, String str2, Notification notification, NotificationObjectUsage notificationObjectUsage, List<NotificationViewUsage> list) {
        this.packageName = str;
        this.uid = i;
        this.notificationKey = str2;
        this.notification = notification;
        this.objectUsage = notificationObjectUsage;
        this.viewUsage = list;
    }

    public final String component1() {
        return this.packageName;
    }

    public final String component3() {
        return this.notificationKey;
    }

    public final Notification component4() {
        return this.notification;
    }

    public final NotificationObjectUsage component5() {
        return this.objectUsage;
    }

    public final List<NotificationViewUsage> component6() {
        return this.viewUsage;
    }

    public final NotificationMemoryUsage copy(String str, int i, String str2, Notification notification, NotificationObjectUsage notificationObjectUsage, List<NotificationViewUsage> list) {
        return new NotificationMemoryUsage(str, i, str2, notification, notificationObjectUsage, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NotificationMemoryUsage)) {
            return false;
        }
        NotificationMemoryUsage notificationMemoryUsage = (NotificationMemoryUsage) obj;
        return Intrinsics.areEqual(this.packageName, notificationMemoryUsage.packageName) && this.uid == notificationMemoryUsage.uid && Intrinsics.areEqual(this.notificationKey, notificationMemoryUsage.notificationKey) && Intrinsics.areEqual(this.notification, notificationMemoryUsage.notification) && Intrinsics.areEqual(this.objectUsage, notificationMemoryUsage.objectUsage) && Intrinsics.areEqual(this.viewUsage, notificationMemoryUsage.viewUsage);
    }

    public final Notification getNotification() {
        return this.notification;
    }

    public final String getNotificationKey() {
        return this.notificationKey;
    }

    public final NotificationObjectUsage getObjectUsage() {
        return this.objectUsage;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final int getUid() {
        return this.uid;
    }

    public final List<NotificationViewUsage> getViewUsage() {
        return this.viewUsage;
    }

    public final int hashCode() {
        return this.viewUsage.hashCode() + ((this.objectUsage.hashCode() + ((this.notification.hashCode() + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(MonoSpline$$ExternalSyntheticOutline0.m(this.uid, this.packageName.hashCode() * 31, 31), 31, this.notificationKey)) * 31)) * 31);
    }

    public String toString() {
        String str = this.packageName;
        String str2 = this.notificationKey;
        Notification notification = this.notification;
        NotificationObjectUsage notificationObjectUsage = this.objectUsage;
        List<NotificationViewUsage> list = this.viewUsage;
        StringBuilder sbM4621m = ConstraintSet$$ExternalSyntheticOutline0.m4621m(this.uid, "NotificationMemoryUsage(packageName=", str, ", uid=", ", notificationKey=");
        sbM4621m.append(str2);
        sbM4621m.append(", notification=");
        sbM4621m.append(notification);
        sbM4621m.append(", objectUsage=");
        sbM4621m.append(notificationObjectUsage);
        sbM4621m.append(", viewUsage=");
        sbM4621m.append(list);
        sbM4621m.append(")");
        return sbM4621m.toString();
    }
}
