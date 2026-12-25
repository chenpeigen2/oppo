package com.android.systemui.statusbar.notification.logging;

import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class NotificationViewUsage {
    public final int customViews;
    public final int largeIcon;
    public final int smallIcon;
    public final int softwareBitmapsPenalty;
    public final int style;
    public final int systemIcons;
    private final ViewType viewType;

    public NotificationViewUsage(ViewType viewType, int i, int i2, int i3, int i4, int i5, int i6) {
        this.viewType = viewType;
        this.smallIcon = i;
        this.largeIcon = i2;
        this.systemIcons = i3;
        this.style = i4;
        this.customViews = i5;
        this.softwareBitmapsPenalty = i6;
    }

    public final ViewType component1() {
        return this.viewType;
    }

    public final NotificationViewUsage copy(ViewType viewType, int i, int i2, int i3, int i4, int i5, int i6) {
        return new NotificationViewUsage(viewType, i, i2, i3, i4, i5, i6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NotificationViewUsage)) {
            return false;
        }
        NotificationViewUsage notificationViewUsage = (NotificationViewUsage) obj;
        return this.viewType == notificationViewUsage.viewType && this.smallIcon == notificationViewUsage.smallIcon && this.largeIcon == notificationViewUsage.largeIcon && this.systemIcons == notificationViewUsage.systemIcons && this.style == notificationViewUsage.style && this.customViews == notificationViewUsage.customViews && this.softwareBitmapsPenalty == notificationViewUsage.softwareBitmapsPenalty;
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

    public final int getSystemIcons() {
        return this.systemIcons;
    }

    public final ViewType getViewType() {
        return this.viewType;
    }

    public final int hashCode() {
        return Integer.hashCode(this.softwareBitmapsPenalty) + MonoSpline$$ExternalSyntheticOutline0.m(this.customViews, MonoSpline$$ExternalSyntheticOutline0.m(this.style, MonoSpline$$ExternalSyntheticOutline0.m(this.systemIcons, MonoSpline$$ExternalSyntheticOutline0.m(this.largeIcon, MonoSpline$$ExternalSyntheticOutline0.m(this.smallIcon, this.viewType.hashCode() * 31, 31), 31), 31), 31), 31);
    }

    public String toString() {
        ViewType viewType = this.viewType;
        StringBuilder sb = new StringBuilder("NotificationViewUsage(viewType=");
        sb.append(viewType);
        sb.append(", smallIcon=");
        sb.append(this.smallIcon);
        sb.append(", largeIcon=");
        RectList$$ExternalSyntheticOutline0.m(this.largeIcon, this.systemIcons, ", systemIcons=", ", style=", sb);
        RectList$$ExternalSyntheticOutline0.m(this.style, this.customViews, ", customViews=", ", softwareBitmapsPenalty=", sb);
        return SurfaceContainer$$ExternalSyntheticOutline0.m(this.softwareBitmapsPenalty, ")", sb);
    }
}
