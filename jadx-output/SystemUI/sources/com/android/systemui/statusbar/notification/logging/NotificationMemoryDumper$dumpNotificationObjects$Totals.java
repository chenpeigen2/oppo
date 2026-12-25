package com.android.systemui.statusbar.notification.logging;

import androidx.car.app.model.TimerSpan$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class NotificationMemoryDumper$dumpNotificationObjects$Totals {
    public int bigPicture;
    public int extender;
    public int extras;
    public int largeIcon;
    public int smallIcon;
    public int styleIcon;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NotificationMemoryDumper$dumpNotificationObjects$Totals)) {
            return false;
        }
        NotificationMemoryDumper$dumpNotificationObjects$Totals notificationMemoryDumper$dumpNotificationObjects$Totals = (NotificationMemoryDumper$dumpNotificationObjects$Totals) obj;
        return this.smallIcon == notificationMemoryDumper$dumpNotificationObjects$Totals.smallIcon && this.largeIcon == notificationMemoryDumper$dumpNotificationObjects$Totals.largeIcon && this.styleIcon == notificationMemoryDumper$dumpNotificationObjects$Totals.styleIcon && this.bigPicture == notificationMemoryDumper$dumpNotificationObjects$Totals.bigPicture && this.extender == notificationMemoryDumper$dumpNotificationObjects$Totals.extender && this.extras == notificationMemoryDumper$dumpNotificationObjects$Totals.extras;
    }

    public final int getBigPicture() {
        return this.bigPicture;
    }

    public final int getExtender() {
        return this.extender;
    }

    public final int getExtras() {
        return this.extras;
    }

    public final int getLargeIcon() {
        return this.largeIcon;
    }

    public final int getSmallIcon() {
        return this.smallIcon;
    }

    public final int getStyleIcon() {
        return this.styleIcon;
    }

    public final int hashCode() {
        return Integer.hashCode(this.extras) + MonoSpline$$ExternalSyntheticOutline0.m(this.extender, MonoSpline$$ExternalSyntheticOutline0.m(this.bigPicture, MonoSpline$$ExternalSyntheticOutline0.m(this.styleIcon, MonoSpline$$ExternalSyntheticOutline0.m(this.largeIcon, Integer.hashCode(this.smallIcon) * 31, 31), 31), 31), 31);
    }

    public final void setBigPicture(int i) {
        this.bigPicture = i;
    }

    public final void setExtender(int i) {
        this.extender = i;
    }

    public final void setExtras(int i) {
        this.extras = i;
    }

    public final void setLargeIcon(int i) {
        this.largeIcon = i;
    }

    public final void setSmallIcon(int i) {
        this.smallIcon = i;
    }

    public final void setStyleIcon(int i) {
        this.styleIcon = i;
    }

    public final String toString() {
        int i = this.smallIcon;
        int i2 = this.largeIcon;
        int i3 = this.styleIcon;
        int i4 = this.bigPicture;
        int i5 = this.extender;
        int i6 = this.extras;
        StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("Totals(smallIcon=", i, i2, ", largeIcon=", ", styleIcon=");
        RectList$$ExternalSyntheticOutline0.m(i3, i4, ", bigPicture=", ", extender=", sbM);
        return TimerSpan$$ExternalSyntheticOutline0.m(i5, i6, ", extras=", ")", sbM);
    }
}
