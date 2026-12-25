package com.android.systemui.statusbar.notification.logging;

import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class NotificationMemoryDumper$dumpNotificationViewUsage$Totals {
    public int customViews;
    public int largeIcon;
    public int smallIcon;
    public int softwareBitmapsPenalty;
    public int style;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NotificationMemoryDumper$dumpNotificationViewUsage$Totals)) {
            return false;
        }
        NotificationMemoryDumper$dumpNotificationViewUsage$Totals notificationMemoryDumper$dumpNotificationViewUsage$Totals = (NotificationMemoryDumper$dumpNotificationViewUsage$Totals) obj;
        return this.smallIcon == notificationMemoryDumper$dumpNotificationViewUsage$Totals.smallIcon && this.largeIcon == notificationMemoryDumper$dumpNotificationViewUsage$Totals.largeIcon && this.style == notificationMemoryDumper$dumpNotificationViewUsage$Totals.style && this.customViews == notificationMemoryDumper$dumpNotificationViewUsage$Totals.customViews && this.softwareBitmapsPenalty == notificationMemoryDumper$dumpNotificationViewUsage$Totals.softwareBitmapsPenalty;
    }

    public final int getCustomViews() {
        return this.customViews;
    }

    public final int getLargeIcon() {
        return this.largeIcon;
    }

    public final int getSmallIcon() {
        return this.smallIcon;
    }

    public final int getSoftwareBitmapsPenalty() {
        return this.softwareBitmapsPenalty;
    }

    public final int getStyle() {
        return this.style;
    }

    public final int hashCode() {
        return Integer.hashCode(this.softwareBitmapsPenalty) + MonoSpline$$ExternalSyntheticOutline0.m(this.customViews, MonoSpline$$ExternalSyntheticOutline0.m(this.style, MonoSpline$$ExternalSyntheticOutline0.m(this.largeIcon, Integer.hashCode(this.smallIcon) * 31, 31), 31), 31);
    }

    public final void setCustomViews(int i) {
        this.customViews = i;
    }

    public final void setLargeIcon(int i) {
        this.largeIcon = i;
    }

    public final void setSmallIcon(int i) {
        this.smallIcon = i;
    }

    public final void setSoftwareBitmapsPenalty(int i) {
        this.softwareBitmapsPenalty = i;
    }

    public final void setStyle(int i) {
        this.style = i;
    }

    public final String toString() {
        int i = this.smallIcon;
        int i2 = this.largeIcon;
        int i3 = this.style;
        int i4 = this.customViews;
        int i5 = this.softwareBitmapsPenalty;
        StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("Totals(smallIcon=", i, i2, ", largeIcon=", ", style=");
        RectList$$ExternalSyntheticOutline0.m(i3, i4, ", customViews=", ", softwareBitmapsPenalty=", sbM);
        return SurfaceContainer$$ExternalSyntheticOutline0.m(i5, ")", sbM);
    }
}
