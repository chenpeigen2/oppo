package com.android.systemui.statusbar.notification.logging;

import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class NotificationObjectUsage {
    public final int bigPicture;
    public final int extender;
    public final int extras;
    public final boolean hasCustomView;
    public final int largeIcon;
    public final int smallIcon;
    public final int style;
    public final int styleIcon;

    public NotificationObjectUsage(int i, int i2, int i3, int i4, int i5, int i6, int i7, boolean z) {
        this.smallIcon = i;
        this.largeIcon = i2;
        this.extras = i3;
        this.style = i4;
        this.styleIcon = i5;
        this.bigPicture = i6;
        this.extender = i7;
        this.hasCustomView = z;
    }

    public final NotificationObjectUsage copy(int i, int i2, int i3, int i4, int i5, int i6, int i7, boolean z) {
        return new NotificationObjectUsage(i, i2, i3, i4, i5, i6, i7, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NotificationObjectUsage)) {
            return false;
        }
        NotificationObjectUsage notificationObjectUsage = (NotificationObjectUsage) obj;
        return this.smallIcon == notificationObjectUsage.smallIcon && this.largeIcon == notificationObjectUsage.largeIcon && this.extras == notificationObjectUsage.extras && this.style == notificationObjectUsage.style && this.styleIcon == notificationObjectUsage.styleIcon && this.bigPicture == notificationObjectUsage.bigPicture && this.extender == notificationObjectUsage.extender && this.hasCustomView == notificationObjectUsage.hasCustomView;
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

    public final boolean getHasCustomView() {
        return this.hasCustomView;
    }

    public final int getLargeIcon() {
        return this.largeIcon;
    }

    public final int getSmallIcon() {
        return this.smallIcon;
    }

    public final int getStyle() {
        return this.style;
    }

    public final int getStyleIcon() {
        return this.styleIcon;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.hasCustomView) + MonoSpline$$ExternalSyntheticOutline0.m(this.extender, MonoSpline$$ExternalSyntheticOutline0.m(this.bigPicture, MonoSpline$$ExternalSyntheticOutline0.m(this.styleIcon, MonoSpline$$ExternalSyntheticOutline0.m(this.style, MonoSpline$$ExternalSyntheticOutline0.m(this.extras, MonoSpline$$ExternalSyntheticOutline0.m(this.largeIcon, Integer.hashCode(this.smallIcon) * 31, 31), 31), 31), 31), 31), 31);
    }

    public String toString() {
        StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("NotificationObjectUsage(smallIcon=", this.smallIcon, this.largeIcon, ", largeIcon=", ", extras=");
        RectList$$ExternalSyntheticOutline0.m(this.extras, this.style, ", style=", ", styleIcon=", sbM);
        RectList$$ExternalSyntheticOutline0.m(this.styleIcon, this.bigPicture, ", bigPicture=", ", extender=", sbM);
        sbM.append(this.extender);
        sbM.append(", hasCustomView=");
        sbM.append(this.hasCustomView);
        sbM.append(")");
        return sbM.toString();
    }
}
