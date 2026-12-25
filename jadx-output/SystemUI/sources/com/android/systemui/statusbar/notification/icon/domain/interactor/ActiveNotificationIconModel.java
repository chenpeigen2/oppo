package com.android.systemui.statusbar.notification.icon.domain.interactor;

import android.graphics.drawable.Icon;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class ActiveNotificationIconModel {
    private final Icon aodIcon;
    private final String groupKey;
    public final boolean isAmbient;
    private final String notifKey;
    private final String packageName;
    private final Icon shelfIcon;
    private final Icon statusBarIcon;
    public final int untruncatedChildCount;

    public ActiveNotificationIconModel(String str, String str2, Icon icon, Icon icon2, Icon icon3, boolean z, String str3, int i) {
        this.notifKey = str;
        this.groupKey = str2;
        this.shelfIcon = icon;
        this.statusBarIcon = icon2;
        this.aodIcon = icon3;
        this.isAmbient = z;
        this.packageName = str3;
        this.untruncatedChildCount = i;
    }

    public final String component1() {
        return this.notifKey;
    }

    public final String component2() {
        return this.groupKey;
    }

    public final Icon component3() {
        return this.shelfIcon;
    }

    public final Icon component4() {
        return this.statusBarIcon;
    }

    public final Icon component5() {
        return this.aodIcon;
    }

    public final String component7() {
        return this.packageName;
    }

    public final ActiveNotificationIconModel copy(String str, String str2, Icon icon, Icon icon2, Icon icon3, boolean z, String str3, int i) {
        return new ActiveNotificationIconModel(str, str2, icon, icon2, icon3, z, str3, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ActiveNotificationIconModel)) {
            return false;
        }
        ActiveNotificationIconModel activeNotificationIconModel = (ActiveNotificationIconModel) obj;
        return Intrinsics.areEqual(this.notifKey, activeNotificationIconModel.notifKey) && Intrinsics.areEqual(this.groupKey, activeNotificationIconModel.groupKey) && Intrinsics.areEqual(this.shelfIcon, activeNotificationIconModel.shelfIcon) && Intrinsics.areEqual(this.statusBarIcon, activeNotificationIconModel.statusBarIcon) && Intrinsics.areEqual(this.aodIcon, activeNotificationIconModel.aodIcon) && this.isAmbient == activeNotificationIconModel.isAmbient && Intrinsics.areEqual(this.packageName, activeNotificationIconModel.packageName) && this.untruncatedChildCount == activeNotificationIconModel.untruncatedChildCount;
    }

    public final Icon getAodIcon() {
        return this.aodIcon;
    }

    public final String getGroupKey() {
        return this.groupKey;
    }

    public final String getNotifKey() {
        return this.notifKey;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final Icon getShelfIcon() {
        return this.shelfIcon;
    }

    public final Icon getStatusBarIcon() {
        return this.statusBarIcon;
    }

    public final int getUntruncatedChildCount() {
        return this.untruncatedChildCount;
    }

    public final int hashCode() {
        int iM = PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.notifKey.hashCode() * 31, 31, this.groupKey);
        Icon icon = this.shelfIcon;
        int iHashCode = (iM + (icon == null ? 0 : icon.hashCode())) * 31;
        Icon icon2 = this.statusBarIcon;
        int iHashCode2 = (iHashCode + (icon2 == null ? 0 : icon2.hashCode())) * 31;
        Icon icon3 = this.aodIcon;
        int iM2 = ChangeSize$$ExternalSyntheticOutline0.m((iHashCode2 + (icon3 == null ? 0 : icon3.hashCode())) * 31, 31, this.isAmbient);
        String str = this.packageName;
        return Integer.hashCode(this.untruncatedChildCount) + ((iM2 + (str != null ? str.hashCode() : 0)) * 31);
    }

    public String toString() {
        String str = this.notifKey;
        String str2 = this.groupKey;
        Icon icon = this.shelfIcon;
        Icon icon2 = this.statusBarIcon;
        Icon icon3 = this.aodIcon;
        String str3 = this.packageName;
        StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("ActiveNotificationIconModel(notifKey=", str, ", groupKey=", str2, ", shelfIcon=");
        sbM.append(icon);
        sbM.append(", statusBarIcon=");
        sbM.append(icon2);
        sbM.append(", aodIcon=");
        sbM.append(icon3);
        sbM.append(", isAmbient=");
        sbM.append(this.isAmbient);
        sbM.append(", packageName=");
        sbM.append(str3);
        sbM.append(", untruncatedChildCount=");
        sbM.append(this.untruncatedChildCount);
        sbM.append(")");
        return sbM.toString();
    }
}
