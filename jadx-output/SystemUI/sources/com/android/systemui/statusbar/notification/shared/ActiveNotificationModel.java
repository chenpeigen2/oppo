package com.android.systemui.statusbar.notification.shared;

import android.app.PendingIntent;
import android.graphics.drawable.Icon;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.constraintlayout.core.widgets.ConstraintWidget$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.internal.logging.InstanceId;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.StatusBarIconView;
import com.android.systemui.statusbar.notification.collection.OplusNotificationEntryEx;
import com.android.systemui.statusbar.notification.promoted.shared.model.PromotedNotificationContentModels;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class ActiveNotificationModel extends ActiveNotificationEntryModel {
    public static final Companion Companion = new Companion();
    private static final String TAG = "ActiveNotificationEntryModel";
    private final Icon aodIcon;
    private final String appName;
    public final int bucket;
    private final CallType callType;
    private final PendingIntent contentIntent;
    private final String groupKey;
    private final InstanceId instanceId;
    public final boolean isAmbient;
    public final boolean isCtsTest;
    public final boolean isForegroundService;
    public final boolean isGroupSummary;
    public final boolean isHideStatusBarNotification;
    public final boolean isLastMessageFromReply;
    public final boolean isOngoingEvent;
    public final boolean isOplusNormalSilent;
    public final boolean isPulsing;
    public final boolean isRowDismissed;
    public final boolean isScreenShareNotification;
    public final boolean isSilent;
    public final boolean isSummaryWithChildren;
    public final boolean isSuppressedFromStatusBar;
    private final String key;
    private final OplusNotificationEntryEx notificationEntryEx;
    public final boolean oplusShouldShowIcon;
    private final String packageName;
    private final PromotedNotificationContentModels promotedContent;
    public final boolean requestedPromotion;
    private final ExpandableNotificationRow row;
    private final Icon shelfIcon;
    private final StatusBarIconView statusBarChipIconView;
    private final Icon statusBarIcon;
    private final NotifStyle style;
    public final int uid;
    public final int untruncatedChildCount;
    public final long whenTime;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final class Companion {
    }

    public ActiveNotificationModel(String str, String str2, long j, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, Icon icon, Icon icon2, Icon icon3, StatusBarIconView statusBarIconView, int i, String str3, String str4, PendingIntent pendingIntent, InstanceId instanceId, boolean z9, int i2, CallType callType, PromotedNotificationContentModels promotedNotificationContentModels, boolean z10, boolean z11, boolean z12, boolean z13, int i3, boolean z14, boolean z15, NotifStyle notifStyle, ExpandableNotificationRow expandableNotificationRow, OplusNotificationEntryEx oplusNotificationEntryEx, boolean z16) {
        this.key = str;
        this.groupKey = str2;
        this.whenTime = j;
        this.isForegroundService = z;
        this.isOngoingEvent = z2;
        this.isAmbient = z3;
        this.isRowDismissed = z4;
        this.isSilent = z5;
        this.isLastMessageFromReply = z6;
        this.isSuppressedFromStatusBar = z7;
        this.isPulsing = z8;
        this.aodIcon = icon;
        this.shelfIcon = icon2;
        this.statusBarIcon = icon3;
        this.statusBarChipIconView = statusBarIconView;
        this.uid = i;
        this.packageName = str3;
        this.appName = str4;
        this.contentIntent = pendingIntent;
        this.instanceId = instanceId;
        this.isGroupSummary = z9;
        this.bucket = i2;
        this.callType = callType;
        this.promotedContent = promotedNotificationContentModels;
        this.isCtsTest = z10;
        this.isOplusNormalSilent = z11;
        this.oplusShouldShowIcon = z12;
        this.isSummaryWithChildren = z13;
        this.untruncatedChildCount = i3;
        this.requestedPromotion = z14;
        this.isScreenShareNotification = z15;
        this.style = notifStyle;
        this.row = expandableNotificationRow;
        this.notificationEntryEx = oplusNotificationEntryEx;
        this.isHideStatusBarNotification = z16;
    }

    public final String component1() {
        return this.key;
    }

    public final Icon component12() {
        return this.aodIcon;
    }

    public final Icon component13() {
        return this.shelfIcon;
    }

    public final Icon component14() {
        return this.statusBarIcon;
    }

    public final StatusBarIconView component15() {
        return this.statusBarChipIconView;
    }

    public final String component17() {
        return this.packageName;
    }

    public final String component18() {
        return this.appName;
    }

    public final PendingIntent component19() {
        return this.contentIntent;
    }

    public final String component2() {
        return this.groupKey;
    }

    public final InstanceId component20() {
        return this.instanceId;
    }

    public final CallType component23() {
        return this.callType;
    }

    public final PromotedNotificationContentModels component24() {
        return this.promotedContent;
    }

    public final NotifStyle component32() {
        return this.style;
    }

    public final ExpandableNotificationRow component33() {
        return this.row;
    }

    public final OplusNotificationEntryEx component34() {
        return this.notificationEntryEx;
    }

    public final ActiveNotificationModel copy(String str, String str2, long j, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, Icon icon, Icon icon2, Icon icon3, StatusBarIconView statusBarIconView, int i, String str3, String str4, PendingIntent pendingIntent, InstanceId instanceId, boolean z9, int i2, CallType callType, PromotedNotificationContentModels promotedNotificationContentModels, boolean z10, boolean z11, boolean z12, boolean z13, int i3, boolean z14, boolean z15, NotifStyle notifStyle, ExpandableNotificationRow expandableNotificationRow, OplusNotificationEntryEx oplusNotificationEntryEx, boolean z16) {
        return new ActiveNotificationModel(str, str2, j, z, z2, z3, z4, z5, z6, z7, z8, icon, icon2, icon3, statusBarIconView, i, str3, str4, pendingIntent, instanceId, z9, i2, callType, promotedNotificationContentModels, z10, z11, z12, z13, i3, z14, z15, notifStyle, expandableNotificationRow, oplusNotificationEntryEx, z16);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ActiveNotificationModel)) {
            return false;
        }
        ActiveNotificationModel activeNotificationModel = (ActiveNotificationModel) obj;
        return Intrinsics.areEqual(this.key, activeNotificationModel.key) && Intrinsics.areEqual(this.groupKey, activeNotificationModel.groupKey) && this.whenTime == activeNotificationModel.whenTime && this.isForegroundService == activeNotificationModel.isForegroundService && this.isOngoingEvent == activeNotificationModel.isOngoingEvent && this.isAmbient == activeNotificationModel.isAmbient && this.isRowDismissed == activeNotificationModel.isRowDismissed && this.isSilent == activeNotificationModel.isSilent && this.isLastMessageFromReply == activeNotificationModel.isLastMessageFromReply && this.isSuppressedFromStatusBar == activeNotificationModel.isSuppressedFromStatusBar && this.isPulsing == activeNotificationModel.isPulsing && Intrinsics.areEqual(this.aodIcon, activeNotificationModel.aodIcon) && Intrinsics.areEqual(this.shelfIcon, activeNotificationModel.shelfIcon) && Intrinsics.areEqual(this.statusBarIcon, activeNotificationModel.statusBarIcon) && Intrinsics.areEqual(this.statusBarChipIconView, activeNotificationModel.statusBarChipIconView) && this.uid == activeNotificationModel.uid && Intrinsics.areEqual(this.packageName, activeNotificationModel.packageName) && Intrinsics.areEqual(this.appName, activeNotificationModel.appName) && Intrinsics.areEqual(this.contentIntent, activeNotificationModel.contentIntent) && Intrinsics.areEqual(this.instanceId, activeNotificationModel.instanceId) && this.isGroupSummary == activeNotificationModel.isGroupSummary && this.bucket == activeNotificationModel.bucket && this.callType == activeNotificationModel.callType && Intrinsics.areEqual(this.promotedContent, activeNotificationModel.promotedContent) && this.isCtsTest == activeNotificationModel.isCtsTest && this.isOplusNormalSilent == activeNotificationModel.isOplusNormalSilent && this.oplusShouldShowIcon == activeNotificationModel.oplusShouldShowIcon && this.isSummaryWithChildren == activeNotificationModel.isSummaryWithChildren && this.untruncatedChildCount == activeNotificationModel.untruncatedChildCount && this.requestedPromotion == activeNotificationModel.requestedPromotion && this.isScreenShareNotification == activeNotificationModel.isScreenShareNotification && Intrinsics.areEqual(this.style, activeNotificationModel.style) && Intrinsics.areEqual(this.row, activeNotificationModel.row) && Intrinsics.areEqual(this.notificationEntryEx, activeNotificationModel.notificationEntryEx) && this.isHideStatusBarNotification == activeNotificationModel.isHideStatusBarNotification;
    }

    public final Icon getAodIcon() {
        return this.aodIcon;
    }

    public final String getAppName() {
        return this.appName;
    }

    public final int getBucket() {
        return this.bucket;
    }

    public final CallType getCallType() {
        return this.callType;
    }

    public final PendingIntent getContentIntent() {
        return this.contentIntent;
    }

    public final String getGroupKey() {
        return this.groupKey;
    }

    public final InstanceId getInstanceId() {
        return this.instanceId;
    }

    public final String getKey() {
        return this.key;
    }

    public final OplusNotificationEntryEx getNotificationEntryEx() {
        return this.notificationEntryEx;
    }

    public final boolean getOplusShouldShowIcon() {
        return this.oplusShouldShowIcon;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final PromotedNotificationContentModels getPromotedContent() {
        return this.promotedContent;
    }

    public final boolean getRequestedPromotion() {
        return this.requestedPromotion;
    }

    public final ExpandableNotificationRow getRow() {
        return this.row;
    }

    public final Icon getShelfIcon() {
        return this.shelfIcon;
    }

    public final StatusBarIconView getStatusBarChipIconView() {
        return this.statusBarChipIconView;
    }

    public final Icon getStatusBarIcon() {
        return this.statusBarIcon;
    }

    public final NotifStyle getStyle() {
        return this.style;
    }

    public final int getUid() {
        return this.uid;
    }

    public final int getUntruncatedChildCount() {
        return this.untruncatedChildCount;
    }

    public final long getWhenTime() {
        return this.whenTime;
    }

    public final int hashCode() {
        int iHashCode = this.key.hashCode() * 31;
        String str = this.groupKey;
        int iM = ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.whenTime), 31, this.isForegroundService), 31, this.isOngoingEvent), 31, this.isAmbient), 31, this.isRowDismissed), 31, this.isSilent), 31, this.isLastMessageFromReply), 31, this.isSuppressedFromStatusBar), 31, this.isPulsing);
        Icon icon = this.aodIcon;
        int iHashCode2 = (iM + (icon == null ? 0 : icon.hashCode())) * 31;
        Icon icon2 = this.shelfIcon;
        int iHashCode3 = (iHashCode2 + (icon2 == null ? 0 : icon2.hashCode())) * 31;
        Icon icon3 = this.statusBarIcon;
        int iHashCode4 = (iHashCode3 + (icon3 == null ? 0 : icon3.hashCode())) * 31;
        StatusBarIconView statusBarIconView = this.statusBarChipIconView;
        int iM2 = PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(MonoSpline$$ExternalSyntheticOutline0.m(this.uid, (iHashCode4 + (statusBarIconView == null ? 0 : statusBarIconView.hashCode())) * 31, 31), 31, this.packageName), 31, this.appName);
        PendingIntent pendingIntent = this.contentIntent;
        int iHashCode5 = (iM2 + (pendingIntent == null ? 0 : pendingIntent.hashCode())) * 31;
        InstanceId instanceId = this.instanceId;
        int iHashCode6 = (this.callType.hashCode() + MonoSpline$$ExternalSyntheticOutline0.m(this.bucket, ChangeSize$$ExternalSyntheticOutline0.m((iHashCode5 + (instanceId == null ? 0 : instanceId.hashCode())) * 31, 31, this.isGroupSummary), 31)) * 31;
        PromotedNotificationContentModels promotedNotificationContentModels = this.promotedContent;
        int iM3 = ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(MonoSpline$$ExternalSyntheticOutline0.m(this.untruncatedChildCount, ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m((iHashCode6 + (promotedNotificationContentModels == null ? 0 : promotedNotificationContentModels.hashCode())) * 31, 31, this.isCtsTest), 31, this.isOplusNormalSilent), 31, this.oplusShouldShowIcon), 31, this.isSummaryWithChildren), 31), 31, this.requestedPromotion), 31, this.isScreenShareNotification);
        NotifStyle notifStyle = this.style;
        int iHashCode7 = (iM3 + (notifStyle == null ? 0 : notifStyle.hashCode())) * 31;
        ExpandableNotificationRow expandableNotificationRow = this.row;
        int iHashCode8 = (iHashCode7 + (expandableNotificationRow == null ? 0 : expandableNotificationRow.hashCode())) * 31;
        OplusNotificationEntryEx oplusNotificationEntryEx = this.notificationEntryEx;
        return Boolean.hashCode(this.isHideStatusBarNotification) + ((iHashCode8 + (oplusNotificationEntryEx != null ? oplusNotificationEntryEx.hashCode() : 0)) * 31);
    }

    public String toString() {
        String str = this.key;
        String str2 = this.groupKey;
        Icon icon = this.aodIcon;
        Icon icon2 = this.shelfIcon;
        Icon icon3 = this.statusBarIcon;
        StatusBarIconView statusBarIconView = this.statusBarChipIconView;
        String str3 = this.packageName;
        String str4 = this.appName;
        PendingIntent pendingIntent = this.contentIntent;
        InstanceId instanceId = this.instanceId;
        CallType callType = this.callType;
        PromotedNotificationContentModels promotedNotificationContentModels = this.promotedContent;
        NotifStyle notifStyle = this.style;
        ExpandableNotificationRow expandableNotificationRow = this.row;
        OplusNotificationEntryEx oplusNotificationEntryEx = this.notificationEntryEx;
        StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("ActiveNotificationModel(key=", str, ", groupKey=", str2, ", whenTime=");
        sbM.append(this.whenTime);
        sbM.append(", isForegroundService=");
        sbM.append(this.isForegroundService);
        OplusLockIconView$$ExternalSyntheticOutline0.m(", isOngoingEvent=", ", isAmbient=", sbM, this.isOngoingEvent, this.isAmbient);
        OplusLockIconView$$ExternalSyntheticOutline0.m(", isRowDismissed=", ", isSilent=", sbM, this.isRowDismissed, this.isSilent);
        OplusLockIconView$$ExternalSyntheticOutline0.m(", isLastMessageFromReply=", ", isSuppressedFromStatusBar=", sbM, this.isLastMessageFromReply, this.isSuppressedFromStatusBar);
        sbM.append(", isPulsing=");
        sbM.append(this.isPulsing);
        sbM.append(", aodIcon=");
        sbM.append(icon);
        sbM.append(", shelfIcon=");
        sbM.append(icon2);
        sbM.append(", statusBarIcon=");
        sbM.append(icon3);
        sbM.append(", statusBarChipIconView=");
        sbM.append(statusBarIconView);
        sbM.append(", uid=");
        sbM.append(this.uid);
        ConstraintWidget$$ExternalSyntheticOutline0.m(sbM, ", packageName=", str3, ", appName=", str4);
        sbM.append(", contentIntent=");
        sbM.append(pendingIntent);
        sbM.append(", instanceId=");
        sbM.append(instanceId);
        sbM.append(", isGroupSummary=");
        sbM.append(this.isGroupSummary);
        sbM.append(", bucket=");
        sbM.append(this.bucket);
        sbM.append(", callType=");
        sbM.append(callType);
        sbM.append(", promotedContent=");
        sbM.append(promotedNotificationContentModels);
        OplusLockIconView$$ExternalSyntheticOutline0.m(", isCtsTest=", ", isOplusNormalSilent=", sbM, this.isCtsTest, this.isOplusNormalSilent);
        OplusLockIconView$$ExternalSyntheticOutline0.m(", oplusShouldShowIcon=", ", isSummaryWithChildren=", sbM, this.oplusShouldShowIcon, this.isSummaryWithChildren);
        sbM.append(", untruncatedChildCount=");
        sbM.append(this.untruncatedChildCount);
        sbM.append(", requestedPromotion=");
        sbM.append(this.requestedPromotion);
        sbM.append(", isScreenShareNotification=");
        sbM.append(this.isScreenShareNotification);
        sbM.append(", style=");
        sbM.append(notifStyle);
        sbM.append(", row=");
        sbM.append(expandableNotificationRow);
        sbM.append(", notificationEntryEx=");
        sbM.append(oplusNotificationEntryEx);
        sbM.append(", isHideStatusBarNotification=");
        sbM.append(this.isHideStatusBarNotification);
        sbM.append(")");
        return sbM.toString();
    }
}
