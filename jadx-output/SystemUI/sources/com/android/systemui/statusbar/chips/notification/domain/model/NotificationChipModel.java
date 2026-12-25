package com.android.systemui.statusbar.chips.notification.domain.model;

import android.content.ComponentName;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.internal.logging.InstanceId;
import com.android.systemui.statusbar.StatusBarIconView;
import com.android.systemui.statusbar.notification.promoted.shared.model.PromotedNotificationContentModels;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class NotificationChipModel {
    private final String appName;
    private final ComponentName componentName;
    public final long creationTime;
    private final InstanceId instanceId;
    public final boolean isAppVisible;
    public final boolean isScreenShareNotification;
    private final String key;
    private final Long lastAppVisibleTime;
    private final String packageName;
    private final PromotedNotificationContentModels promotedContent;
    private final StatusBarIconView statusBarChipIconView;

    public NotificationChipModel(String str, String str2, String str3, ComponentName componentName, StatusBarIconView statusBarIconView, PromotedNotificationContentModels promotedNotificationContentModels, long j, boolean z, Long l, InstanceId instanceId, boolean z2) {
        this.key = str;
        this.appName = str2;
        this.packageName = str3;
        this.componentName = componentName;
        this.statusBarChipIconView = statusBarIconView;
        this.promotedContent = promotedNotificationContentModels;
        this.creationTime = j;
        this.isAppVisible = z;
        this.lastAppVisibleTime = l;
        this.instanceId = instanceId;
        this.isScreenShareNotification = z2;
    }

    public final String component1() {
        return this.key;
    }

    public final InstanceId component10() {
        return this.instanceId;
    }

    public final String component2() {
        return this.appName;
    }

    public final String component3() {
        return this.packageName;
    }

    public final ComponentName component4() {
        return this.componentName;
    }

    public final StatusBarIconView component5() {
        return this.statusBarChipIconView;
    }

    public final PromotedNotificationContentModels component6() {
        return this.promotedContent;
    }

    public final Long component9() {
        return this.lastAppVisibleTime;
    }

    public final NotificationChipModel copy(String str, String str2, String str3, ComponentName componentName, StatusBarIconView statusBarIconView, PromotedNotificationContentModels promotedNotificationContentModels, long j, boolean z, Long l, InstanceId instanceId, boolean z2) {
        return new NotificationChipModel(str, str2, str3, componentName, statusBarIconView, promotedNotificationContentModels, j, z, l, instanceId, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NotificationChipModel)) {
            return false;
        }
        NotificationChipModel notificationChipModel = (NotificationChipModel) obj;
        return Intrinsics.areEqual(this.key, notificationChipModel.key) && Intrinsics.areEqual(this.appName, notificationChipModel.appName) && Intrinsics.areEqual(this.packageName, notificationChipModel.packageName) && Intrinsics.areEqual(this.componentName, notificationChipModel.componentName) && Intrinsics.areEqual(this.statusBarChipIconView, notificationChipModel.statusBarChipIconView) && Intrinsics.areEqual(this.promotedContent, notificationChipModel.promotedContent) && this.creationTime == notificationChipModel.creationTime && this.isAppVisible == notificationChipModel.isAppVisible && Intrinsics.areEqual(this.lastAppVisibleTime, notificationChipModel.lastAppVisibleTime) && Intrinsics.areEqual(this.instanceId, notificationChipModel.instanceId) && this.isScreenShareNotification == notificationChipModel.isScreenShareNotification;
    }

    public final String getAppName() {
        return this.appName;
    }

    public final ComponentName getComponentName() {
        return this.componentName;
    }

    public final long getCreationTime() {
        return this.creationTime;
    }

    public final InstanceId getInstanceId() {
        return this.instanceId;
    }

    public final String getKey() {
        return this.key;
    }

    public final Long getLastAppVisibleTime() {
        return this.lastAppVisibleTime;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final PromotedNotificationContentModels getPromotedContent() {
        return this.promotedContent;
    }

    public final StatusBarIconView getStatusBarChipIconView() {
        return this.statusBarChipIconView;
    }

    public final int hashCode() {
        int iM = PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.key.hashCode() * 31, 31, this.appName), 31, this.packageName);
        ComponentName componentName = this.componentName;
        int iHashCode = (iM + (componentName == null ? 0 : componentName.hashCode())) * 31;
        StatusBarIconView statusBarIconView = this.statusBarChipIconView;
        int iM2 = ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m((this.promotedContent.hashCode() + ((iHashCode + (statusBarIconView == null ? 0 : statusBarIconView.hashCode())) * 31)) * 31, 31, this.creationTime), 31, this.isAppVisible);
        Long l = this.lastAppVisibleTime;
        int iHashCode2 = (iM2 + (l == null ? 0 : l.hashCode())) * 31;
        InstanceId instanceId = this.instanceId;
        return Boolean.hashCode(this.isScreenShareNotification) + ((iHashCode2 + (instanceId != null ? instanceId.hashCode() : 0)) * 31);
    }

    public String toString() {
        String str = this.key;
        String str2 = this.appName;
        String str3 = this.packageName;
        ComponentName componentName = this.componentName;
        StatusBarIconView statusBarIconView = this.statusBarChipIconView;
        PromotedNotificationContentModels promotedNotificationContentModels = this.promotedContent;
        Long l = this.lastAppVisibleTime;
        InstanceId instanceId = this.instanceId;
        StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("NotificationChipModel(key=", str, ", appName=", str2, ", packageName=");
        sbM.append(str3);
        sbM.append(", componentName=");
        sbM.append(componentName);
        sbM.append(", statusBarChipIconView=");
        sbM.append(statusBarIconView);
        sbM.append(", promotedContent=");
        sbM.append(promotedNotificationContentModels);
        sbM.append(", creationTime=");
        sbM.append(this.creationTime);
        sbM.append(", isAppVisible=");
        sbM.append(this.isAppVisible);
        sbM.append(", lastAppVisibleTime=");
        sbM.append(l);
        sbM.append(", instanceId=");
        sbM.append(instanceId);
        sbM.append(", isScreenShareNotification=");
        sbM.append(this.isScreenShareNotification);
        sbM.append(")");
        return sbM.toString();
    }
}
