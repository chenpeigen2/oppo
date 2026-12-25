package com.android.systemui.statusbar.notification.icon.ui.viewmodel;

import android.graphics.drawable.Icon;
import android.hidl.base.V1_0.DebugInfo$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class NotificationIconInfo {
    private final String groupKey;
    private final String notifKey;
    private final Icon sourceIcon;

    public NotificationIconInfo(Icon icon, String str, String str2) {
        this.sourceIcon = icon;
        this.notifKey = str;
        this.groupKey = str2;
    }

    public final Icon component1() {
        return this.sourceIcon;
    }

    public final String component2() {
        return this.notifKey;
    }

    public final String component3() {
        return this.groupKey;
    }

    public final NotificationIconInfo copy(Icon icon, String str, String str2) {
        return new NotificationIconInfo(icon, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NotificationIconInfo)) {
            return false;
        }
        NotificationIconInfo notificationIconInfo = (NotificationIconInfo) obj;
        return Intrinsics.areEqual(this.sourceIcon, notificationIconInfo.sourceIcon) && Intrinsics.areEqual(this.notifKey, notificationIconInfo.notifKey) && Intrinsics.areEqual(this.groupKey, notificationIconInfo.groupKey);
    }

    public final String getGroupKey() {
        return this.groupKey;
    }

    public final String getNotifKey() {
        return this.notifKey;
    }

    public final Icon getSourceIcon() {
        return this.sourceIcon;
    }

    public final int hashCode() {
        return this.groupKey.hashCode() + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.sourceIcon.hashCode() * 31, 31, this.notifKey);
    }

    public String toString() {
        Icon icon = this.sourceIcon;
        String str = this.notifKey;
        String str2 = this.groupKey;
        StringBuilder sb = new StringBuilder("NotificationIconInfo(sourceIcon=");
        sb.append(icon);
        sb.append(", notifKey=");
        sb.append(str);
        sb.append(", groupKey=");
        return DebugInfo$$ExternalSyntheticOutline0.m(sb, str2, ")");
    }
}
