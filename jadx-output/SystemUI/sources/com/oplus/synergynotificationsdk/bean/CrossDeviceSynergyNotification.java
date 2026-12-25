package com.oplus.synergynotificationsdk.bean;

import android.hidl.base.V1_0.DebugInfo$$ExternalSyntheticOutline0;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import androidx.car.app.hardware.common.CarZone$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.constraintlayout.core.widgets.ConstraintWidget$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import androidx.core.provider.FontRequest$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.biometrics.ui.PromptIconState$$ExternalSyntheticOutline0;
import com.android.systemui.bluetooth.qsdialog.DeviceItem$$ExternalSyntheticOutline0;
import com.oplus.systemui.statusbar.notification.icdf.IcdfNotificationManagerOuterClass$NotificationStyle;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class CrossDeviceSynergyNotification {
    private final ContractedChild contractedChild;
    private final ExpandedChild expandedChild;
    private final GroupState groupState;
    private final HeaderView headerView;
    public final int importanceLevel;
    public final boolean isBannerShow;
    public final boolean isCustomContent;
    public final boolean isVerification;
    private final String key;
    public final boolean onGoing;
    public final boolean pinned;
    private final String pkgName;
    public final int userIdentifier;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class BigPictureStyleState {
        private final String bigLargeIconByteStr;
        private final String bigPictureByteStr;
        private final String expandedSummaryText;
        private final String expandedTitle;

        public BigPictureStyleState(String str, String str2, String str3, String str4) {
            this.expandedTitle = str;
            this.expandedSummaryText = str2;
            this.bigLargeIconByteStr = str3;
            this.bigPictureByteStr = str4;
        }

        public final String component1() {
            return this.expandedTitle;
        }

        public final String component2() {
            return this.expandedSummaryText;
        }

        public final String component3() {
            return this.bigLargeIconByteStr;
        }

        public final String component4() {
            return this.bigPictureByteStr;
        }

        public final BigPictureStyleState copy(String str, String str2, String str3, String str4) {
            return new BigPictureStyleState(str, str2, str3, str4);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof BigPictureStyleState)) {
                return false;
            }
            BigPictureStyleState bigPictureStyleState = (BigPictureStyleState) obj;
            return Intrinsics.areEqual(this.expandedTitle, bigPictureStyleState.expandedTitle) && Intrinsics.areEqual(this.expandedSummaryText, bigPictureStyleState.expandedSummaryText) && Intrinsics.areEqual(this.bigLargeIconByteStr, bigPictureStyleState.bigLargeIconByteStr) && Intrinsics.areEqual(this.bigPictureByteStr, bigPictureStyleState.bigPictureByteStr);
        }

        public final String getBigLargeIconByteStr() {
            return this.bigLargeIconByteStr;
        }

        public final String getBigPictureByteStr() {
            return this.bigPictureByteStr;
        }

        public final String getExpandedSummaryText() {
            return this.expandedSummaryText;
        }

        public final String getExpandedTitle() {
            return this.expandedTitle;
        }

        public final int hashCode() {
            return this.bigPictureByteStr.hashCode() + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.expandedTitle.hashCode() * 31, 31, this.expandedSummaryText), 31, this.bigLargeIconByteStr);
        }

        public String toString() {
            String str = this.expandedTitle;
            String str2 = this.expandedSummaryText;
            return FontRequest$$ExternalSyntheticOutline0.m(ExifInterface$$ExternalSyntheticOutline1.m("BigPictureStyleState(expandedTitle=", str, ", expandedSummaryText=", str2, ", bigLargeIconByteStr="), this.bigLargeIconByteStr, ", bigPictureByteStr=", this.bigPictureByteStr, ")");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class BigTextStyleState {
        private final String bitText;
        private final String expandedSummaryText;
        private final String expandedTitle;

        public BigTextStyleState(String str, String str2, String str3) {
            this.expandedTitle = str;
            this.expandedSummaryText = str2;
            this.bitText = str3;
        }

        public final String component1() {
            return this.expandedTitle;
        }

        public final String component2() {
            return this.expandedSummaryText;
        }

        public final String component3() {
            return this.bitText;
        }

        public final BigTextStyleState copy(String str, String str2, String str3) {
            return new BigTextStyleState(str, str2, str3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof BigTextStyleState)) {
                return false;
            }
            BigTextStyleState bigTextStyleState = (BigTextStyleState) obj;
            return Intrinsics.areEqual(this.expandedTitle, bigTextStyleState.expandedTitle) && Intrinsics.areEqual(this.expandedSummaryText, bigTextStyleState.expandedSummaryText) && Intrinsics.areEqual(this.bitText, bigTextStyleState.bitText);
        }

        public final String getBitText() {
            return this.bitText;
        }

        public final String getExpandedSummaryText() {
            return this.expandedSummaryText;
        }

        public final String getExpandedTitle() {
            return this.expandedTitle;
        }

        public final int hashCode() {
            return this.bitText.hashCode() + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.expandedTitle.hashCode() * 31, 31, this.expandedSummaryText);
        }

        public String toString() {
            String str = this.expandedTitle;
            String str2 = this.expandedSummaryText;
            return DebugInfo$$ExternalSyntheticOutline0.m(ExifInterface$$ExternalSyntheticOutline1.m("BigTextStyleState(expandedTitle=", str, ", expandedSummaryText=", str2, ", bitText="), this.bitText, ")");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ContractedChild {
        private final String contractedContent;
        private final String contractedTitle;
        private final String largeIconByteStr;
        private final ProgressState progress;

        public ContractedChild(String str, String str2, String str3, ProgressState progressState) {
            this.contractedTitle = str;
            this.contractedContent = str2;
            this.largeIconByteStr = str3;
            this.progress = progressState;
        }

        public final String component1() {
            return this.contractedTitle;
        }

        public final String component2() {
            return this.contractedContent;
        }

        public final String component3() {
            return this.largeIconByteStr;
        }

        public final ProgressState component4() {
            return this.progress;
        }

        public final ContractedChild copy(String str, String str2, String str3, ProgressState progressState) {
            return new ContractedChild(str, str2, str3, progressState);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ContractedChild)) {
                return false;
            }
            ContractedChild contractedChild = (ContractedChild) obj;
            return Intrinsics.areEqual(this.contractedTitle, contractedChild.contractedTitle) && Intrinsics.areEqual(this.contractedContent, contractedChild.contractedContent) && Intrinsics.areEqual(this.largeIconByteStr, contractedChild.largeIconByteStr) && Intrinsics.areEqual(this.progress, contractedChild.progress);
        }

        public final String getContractedContent() {
            return this.contractedContent;
        }

        public final String getContractedTitle() {
            return this.contractedTitle;
        }

        public final String getLargeIconByteStr() {
            return this.largeIconByteStr;
        }

        public final ProgressState getProgress() {
            return this.progress;
        }

        public final int hashCode() {
            int iM = PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.contractedTitle.hashCode() * 31, 31, this.contractedContent), 31, this.largeIconByteStr);
            ProgressState progressState = this.progress;
            return iM + (progressState == null ? 0 : progressState.hashCode());
        }

        public String toString() {
            String str = this.contractedTitle;
            String str2 = this.contractedContent;
            String str3 = this.largeIconByteStr;
            ProgressState progressState = this.progress;
            StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("ContractedChild(contractedTitle=", str, ", contractedContent=", str2, ", largeIconByteStr=");
            sbM.append(str3);
            sbM.append(", progress=");
            sbM.append(progressState);
            sbM.append(")");
            return sbM.toString();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ExpandedChild {
        private final BigPictureStyleState bigPictureStyleState;
        private final BigTextStyleState bigTextStyleState;
        private final List<IcdfAction> icdfActions;
        private final InboxStyleState inboxStyleState;
        private final MessagingStyleState messagingStyleState;
        private final IcdfNotificationManagerOuterClass$NotificationStyle notificationStyle;
        private final List<String> replyContent;

        public ExpandedChild(List<IcdfAction> list, List<String> list2, IcdfNotificationManagerOuterClass$NotificationStyle icdfNotificationManagerOuterClass$NotificationStyle, BigPictureStyleState bigPictureStyleState, BigTextStyleState bigTextStyleState, InboxStyleState inboxStyleState, MessagingStyleState messagingStyleState) {
            this.icdfActions = list;
            this.replyContent = list2;
            this.notificationStyle = icdfNotificationManagerOuterClass$NotificationStyle;
            this.bigPictureStyleState = bigPictureStyleState;
            this.bigTextStyleState = bigTextStyleState;
            this.inboxStyleState = inboxStyleState;
            this.messagingStyleState = messagingStyleState;
        }

        public final List<IcdfAction> component1() {
            return this.icdfActions;
        }

        public final List<String> component2() {
            return this.replyContent;
        }

        public final IcdfNotificationManagerOuterClass$NotificationStyle component3() {
            return this.notificationStyle;
        }

        public final BigPictureStyleState component4() {
            return this.bigPictureStyleState;
        }

        public final BigTextStyleState component5() {
            return this.bigTextStyleState;
        }

        public final InboxStyleState component6() {
            return this.inboxStyleState;
        }

        public final MessagingStyleState component7() {
            return this.messagingStyleState;
        }

        public final ExpandedChild copy(List<IcdfAction> list, List<String> list2, IcdfNotificationManagerOuterClass$NotificationStyle icdfNotificationManagerOuterClass$NotificationStyle, BigPictureStyleState bigPictureStyleState, BigTextStyleState bigTextStyleState, InboxStyleState inboxStyleState, MessagingStyleState messagingStyleState) {
            return new ExpandedChild(list, list2, icdfNotificationManagerOuterClass$NotificationStyle, bigPictureStyleState, bigTextStyleState, inboxStyleState, messagingStyleState);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ExpandedChild)) {
                return false;
            }
            ExpandedChild expandedChild = (ExpandedChild) obj;
            return Intrinsics.areEqual(this.icdfActions, expandedChild.icdfActions) && Intrinsics.areEqual(this.replyContent, expandedChild.replyContent) && this.notificationStyle == expandedChild.notificationStyle && Intrinsics.areEqual(this.bigPictureStyleState, expandedChild.bigPictureStyleState) && Intrinsics.areEqual(this.bigTextStyleState, expandedChild.bigTextStyleState) && Intrinsics.areEqual(this.inboxStyleState, expandedChild.inboxStyleState) && Intrinsics.areEqual(this.messagingStyleState, expandedChild.messagingStyleState);
        }

        public final BigPictureStyleState getBigPictureStyleState() {
            return this.bigPictureStyleState;
        }

        public final BigTextStyleState getBigTextStyleState() {
            return this.bigTextStyleState;
        }

        public final List<IcdfAction> getIcdfActions() {
            return this.icdfActions;
        }

        public final InboxStyleState getInboxStyleState() {
            return this.inboxStyleState;
        }

        public final MessagingStyleState getMessagingStyleState() {
            return this.messagingStyleState;
        }

        public final IcdfNotificationManagerOuterClass$NotificationStyle getNotificationStyle() {
            return this.notificationStyle;
        }

        public final List<String> getReplyContent() {
            return this.replyContent;
        }

        public final int hashCode() {
            int iM = PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.icdfActions.hashCode() * 31, 31, this.replyContent);
            IcdfNotificationManagerOuterClass$NotificationStyle icdfNotificationManagerOuterClass$NotificationStyle = this.notificationStyle;
            int iHashCode = (iM + (icdfNotificationManagerOuterClass$NotificationStyle == null ? 0 : icdfNotificationManagerOuterClass$NotificationStyle.hashCode())) * 31;
            BigPictureStyleState bigPictureStyleState = this.bigPictureStyleState;
            int iHashCode2 = (iHashCode + (bigPictureStyleState == null ? 0 : bigPictureStyleState.hashCode())) * 31;
            BigTextStyleState bigTextStyleState = this.bigTextStyleState;
            int iHashCode3 = (iHashCode2 + (bigTextStyleState == null ? 0 : bigTextStyleState.hashCode())) * 31;
            InboxStyleState inboxStyleState = this.inboxStyleState;
            int iHashCode4 = (iHashCode3 + (inboxStyleState == null ? 0 : inboxStyleState.hashCode())) * 31;
            MessagingStyleState messagingStyleState = this.messagingStyleState;
            return iHashCode4 + (messagingStyleState != null ? messagingStyleState.hashCode() : 0);
        }

        public String toString() {
            return "ExpandedChild(icdfActions=" + this.icdfActions + ", replyContent=" + this.replyContent + ", notificationStyle=" + this.notificationStyle + ", bigPictureStyleState=" + this.bigPictureStyleState + ", bigTextStyleState=" + this.bigTextStyleState + ", inboxStyleState=" + this.inboxStyleState + ", messagingStyleState=" + this.messagingStyleState + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class GroupState {
        public final boolean childrenInGroup;
        private final IcdfHybridNotification groupLine;
        private final String groupName;
        public final boolean groupSummary;

        public GroupState(String str, boolean z, boolean z2, IcdfHybridNotification icdfHybridNotification) {
            this.groupName = str;
            this.groupSummary = z;
            this.childrenInGroup = z2;
            this.groupLine = icdfHybridNotification;
        }

        public final String component1() {
            return this.groupName;
        }

        public final IcdfHybridNotification component4() {
            return this.groupLine;
        }

        public final GroupState copy(String str, boolean z, boolean z2, IcdfHybridNotification icdfHybridNotification) {
            return new GroupState(str, z, z2, icdfHybridNotification);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof GroupState)) {
                return false;
            }
            GroupState groupState = (GroupState) obj;
            return Intrinsics.areEqual(this.groupName, groupState.groupName) && this.groupSummary == groupState.groupSummary && this.childrenInGroup == groupState.childrenInGroup && Intrinsics.areEqual(this.groupLine, groupState.groupLine);
        }

        public final boolean getChildrenInGroup() {
            return this.childrenInGroup;
        }

        public final IcdfHybridNotification getGroupLine() {
            return this.groupLine;
        }

        public final String getGroupName() {
            return this.groupName;
        }

        public final boolean getGroupSummary() {
            return this.groupSummary;
        }

        public final int hashCode() {
            return this.groupLine.hashCode() + ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(this.groupName.hashCode() * 31, 31, this.groupSummary), 31, this.childrenInGroup);
        }

        public String toString() {
            String str = this.groupName;
            IcdfHybridNotification icdfHybridNotification = this.groupLine;
            StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m("GroupState(groupName=", str, ", groupSummary=", this.groupSummary, ", childrenInGroup=");
            sbM.append(this.childrenInGroup);
            sbM.append(", groupLine=");
            sbM.append(icdfHybridNotification);
            sbM.append(")");
            return sbM.toString();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class HeaderView {
        private final String headerText;
        private final String headerTextSecondary;
        private final String label;
        public final boolean showWhen;
        private final String smallIconByteStr;
        public final long whenTime;

        public HeaderView(String str, boolean z, long j, String str2, String str3, String str4) {
            this.label = str;
            this.showWhen = z;
            this.whenTime = j;
            this.smallIconByteStr = str2;
            this.headerTextSecondary = str3;
            this.headerText = str4;
        }

        public final String component1() {
            return this.label;
        }

        public final String component4() {
            return this.smallIconByteStr;
        }

        public final String component5() {
            return this.headerTextSecondary;
        }

        public final String component6() {
            return this.headerText;
        }

        public final HeaderView copy(String str, boolean z, long j, String str2, String str3, String str4) {
            return new HeaderView(str, z, j, str2, str3, str4);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof HeaderView)) {
                return false;
            }
            HeaderView headerView = (HeaderView) obj;
            return Intrinsics.areEqual(this.label, headerView.label) && this.showWhen == headerView.showWhen && this.whenTime == headerView.whenTime && Intrinsics.areEqual(this.smallIconByteStr, headerView.smallIconByteStr) && Intrinsics.areEqual(this.headerTextSecondary, headerView.headerTextSecondary) && Intrinsics.areEqual(this.headerText, headerView.headerText);
        }

        public final String getHeaderText() {
            return this.headerText;
        }

        public final String getHeaderTextSecondary() {
            return this.headerTextSecondary;
        }

        public final String getLabel() {
            return this.label;
        }

        public final boolean getShowWhen() {
            return this.showWhen;
        }

        public final String getSmallIconByteStr() {
            return this.smallIconByteStr;
        }

        public final long getWhenTime() {
            return this.whenTime;
        }

        public final int hashCode() {
            return this.headerText.hashCode() + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(this.label.hashCode() * 31, 31, this.showWhen), 31, this.whenTime), 31, this.smallIconByteStr), 31, this.headerTextSecondary);
        }

        public String toString() {
            String str = this.label;
            String str2 = this.smallIconByteStr;
            String str3 = this.headerTextSecondary;
            String str4 = this.headerText;
            StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m("HeaderView(label=", str, ", showWhen=", this.showWhen, ", whenTime=");
            sbM.append(this.whenTime);
            sbM.append(", smallIconByteStr=");
            sbM.append(str2);
            ConstraintWidget$$ExternalSyntheticOutline0.m(sbM, ", headerTextSecondary=", str3, ", headerText=", str4);
            sbM.append(")");
            return sbM.toString();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class IcdfAction {
        public final int actionId;
        private final String iconByteStr;
        private final String label;
        private final String notificationKey;
        public final boolean smartReply;

        public IcdfAction(String str, int i, String str2, String str3, boolean z) {
            this.notificationKey = str;
            this.actionId = i;
            this.label = str2;
            this.iconByteStr = str3;
            this.smartReply = z;
        }

        public final String component1() {
            return this.notificationKey;
        }

        public final String component3() {
            return this.label;
        }

        public final String component4() {
            return this.iconByteStr;
        }

        public final IcdfAction copy(String str, int i, String str2, String str3, boolean z) {
            return new IcdfAction(str, i, str2, str3, z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof IcdfAction)) {
                return false;
            }
            IcdfAction icdfAction = (IcdfAction) obj;
            return Intrinsics.areEqual(this.notificationKey, icdfAction.notificationKey) && this.actionId == icdfAction.actionId && Intrinsics.areEqual(this.label, icdfAction.label) && Intrinsics.areEqual(this.iconByteStr, icdfAction.iconByteStr) && this.smartReply == icdfAction.smartReply;
        }

        public final int getActionId() {
            return this.actionId;
        }

        public final String getIconByteStr() {
            return this.iconByteStr;
        }

        public final String getLabel() {
            return this.label;
        }

        public final String getNotificationKey() {
            return this.notificationKey;
        }

        public final boolean getSmartReply() {
            return this.smartReply;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.smartReply) + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(MonoSpline$$ExternalSyntheticOutline0.m(this.actionId, this.notificationKey.hashCode() * 31, 31), 31, this.label), 31, this.iconByteStr);
        }

        public String toString() {
            String str = this.notificationKey;
            String str2 = this.label;
            String str3 = this.iconByteStr;
            StringBuilder sbM4621m = ConstraintSet$$ExternalSyntheticOutline0.m4621m(this.actionId, "IcdfAction(notificationKey=", str, ", actionId=", ", label=");
            ConstraintWidget$$ExternalSyntheticOutline0.m(sbM4621m, str2, ", iconByteStr=", str3, ", smartReply=");
            return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(")", sbM4621m, this.smartReply);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class IcdfHybridNotification {
        private final String text;
        private final String title;

        public IcdfHybridNotification(String str, String str2) {
            this.title = str;
            this.text = str2;
        }

        public final String component1() {
            return this.title;
        }

        public final String component2() {
            return this.text;
        }

        public final IcdfHybridNotification copy(String str, String str2) {
            return new IcdfHybridNotification(str, str2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof IcdfHybridNotification)) {
                return false;
            }
            IcdfHybridNotification icdfHybridNotification = (IcdfHybridNotification) obj;
            return Intrinsics.areEqual(this.title, icdfHybridNotification.title) && Intrinsics.areEqual(this.text, icdfHybridNotification.text);
        }

        public final String getText() {
            return this.text;
        }

        public final String getTitle() {
            return this.title;
        }

        public final int hashCode() {
            return this.text.hashCode() + (this.title.hashCode() * 31);
        }

        public String toString() {
            return CarZone$$ExternalSyntheticOutline0.m("IcdfHybridNotification(title=", this.title, ", text=", this.text, ")");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class IcdfMessage {
        private final List<IcdfMessagingMessage> messagingMessage;
        private final IcdfPerson person;

        public IcdfMessage(List<IcdfMessagingMessage> list, IcdfPerson icdfPerson) {
            this.messagingMessage = list;
            this.person = icdfPerson;
        }

        public final List<IcdfMessagingMessage> component1() {
            return this.messagingMessage;
        }

        public final IcdfPerson component2() {
            return this.person;
        }

        public final IcdfMessage copy(List<IcdfMessagingMessage> list, IcdfPerson icdfPerson) {
            return new IcdfMessage(list, icdfPerson);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof IcdfMessage)) {
                return false;
            }
            IcdfMessage icdfMessage = (IcdfMessage) obj;
            return Intrinsics.areEqual(this.messagingMessage, icdfMessage.messagingMessage) && Intrinsics.areEqual(this.person, icdfMessage.person);
        }

        public final List<IcdfMessagingMessage> getMessagingMessage() {
            return this.messagingMessage;
        }

        public final IcdfPerson getPerson() {
            return this.person;
        }

        public final int hashCode() {
            return this.person.hashCode() + (this.messagingMessage.hashCode() * 31);
        }

        public String toString() {
            return "IcdfMessage(messagingMessage=" + this.messagingMessage + ", person=" + this.person + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class IcdfMessagingMessage {
        private final String drawableByteStr;
        private final String text;

        public IcdfMessagingMessage(String str, String str2) {
            this.text = str;
            this.drawableByteStr = str2;
        }

        public final String component1() {
            return this.text;
        }

        public final String component2() {
            return this.drawableByteStr;
        }

        public final IcdfMessagingMessage copy(String str, String str2) {
            return new IcdfMessagingMessage(str, str2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof IcdfMessagingMessage)) {
                return false;
            }
            IcdfMessagingMessage icdfMessagingMessage = (IcdfMessagingMessage) obj;
            return Intrinsics.areEqual(this.text, icdfMessagingMessage.text) && Intrinsics.areEqual(this.drawableByteStr, icdfMessagingMessage.drawableByteStr);
        }

        public final String getDrawableByteStr() {
            return this.drawableByteStr;
        }

        public final String getText() {
            return this.text;
        }

        public final int hashCode() {
            return this.drawableByteStr.hashCode() + (this.text.hashCode() * 31);
        }

        public String toString() {
            return CarZone$$ExternalSyntheticOutline0.m("IcdfMessagingMessage(text=", this.text, ", drawableByteStr=", this.drawableByteStr, ")");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class IcdfPerson {
        private final String iconByteStr;
        private final String name;

        public IcdfPerson(String str, String str2) {
            this.name = str;
            this.iconByteStr = str2;
        }

        public final String component1() {
            return this.name;
        }

        public final String component2() {
            return this.iconByteStr;
        }

        public final IcdfPerson copy(String str, String str2) {
            return new IcdfPerson(str, str2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof IcdfPerson)) {
                return false;
            }
            IcdfPerson icdfPerson = (IcdfPerson) obj;
            return Intrinsics.areEqual(this.name, icdfPerson.name) && Intrinsics.areEqual(this.iconByteStr, icdfPerson.iconByteStr);
        }

        public final String getIconByteStr() {
            return this.iconByteStr;
        }

        public final String getName() {
            return this.name;
        }

        public final int hashCode() {
            return this.iconByteStr.hashCode() + (this.name.hashCode() * 31);
        }

        public String toString() {
            return CarZone$$ExternalSyntheticOutline0.m("IcdfPerson(name=", this.name, ", iconByteStr=", this.iconByteStr, ")");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class InboxStyleState {
        private final String expandedSummaryText;
        private final String expandedTitle;
        private final List<String> inboxLines;

        public InboxStyleState(String str, String str2, List<String> list) {
            this.expandedTitle = str;
            this.expandedSummaryText = str2;
            this.inboxLines = list;
        }

        public final String component1() {
            return this.expandedTitle;
        }

        public final String component2() {
            return this.expandedSummaryText;
        }

        public final List<String> component3() {
            return this.inboxLines;
        }

        public final InboxStyleState copy(String str, String str2, List<String> list) {
            return new InboxStyleState(str, str2, list);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof InboxStyleState)) {
                return false;
            }
            InboxStyleState inboxStyleState = (InboxStyleState) obj;
            return Intrinsics.areEqual(this.expandedTitle, inboxStyleState.expandedTitle) && Intrinsics.areEqual(this.expandedSummaryText, inboxStyleState.expandedSummaryText) && Intrinsics.areEqual(this.inboxLines, inboxStyleState.inboxLines);
        }

        public final String getExpandedSummaryText() {
            return this.expandedSummaryText;
        }

        public final String getExpandedTitle() {
            return this.expandedTitle;
        }

        public final List<String> getInboxLines() {
            return this.inboxLines;
        }

        public final int hashCode() {
            return this.inboxLines.hashCode() + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.expandedTitle.hashCode() * 31, 31, this.expandedSummaryText);
        }

        public String toString() {
            String str = this.expandedTitle;
            String str2 = this.expandedSummaryText;
            return CarZone$$ExternalSyntheticOutline0.m(ExifInterface$$ExternalSyntheticOutline1.m("InboxStyleState(expandedTitle=", str, ", expandedSummaryText=", str2, ", inboxLines="), this.inboxLines, ")");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class MessagingStyleState {
        private final String conversationTitle;
        private final List<IcdfMessage> historicMessages;
        private final List<IcdfMessage> messages;
        private final IcdfPerson person;

        public MessagingStyleState(String str, List<IcdfMessage> list, List<IcdfMessage> list2, IcdfPerson icdfPerson) {
            this.conversationTitle = str;
            this.messages = list;
            this.historicMessages = list2;
            this.person = icdfPerson;
        }

        public final String component1() {
            return this.conversationTitle;
        }

        public final List<IcdfMessage> component2() {
            return this.messages;
        }

        public final List<IcdfMessage> component3() {
            return this.historicMessages;
        }

        public final IcdfPerson component4() {
            return this.person;
        }

        public final MessagingStyleState copy(String str, List<IcdfMessage> list, List<IcdfMessage> list2, IcdfPerson icdfPerson) {
            return new MessagingStyleState(str, list, list2, icdfPerson);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MessagingStyleState)) {
                return false;
            }
            MessagingStyleState messagingStyleState = (MessagingStyleState) obj;
            return Intrinsics.areEqual(this.conversationTitle, messagingStyleState.conversationTitle) && Intrinsics.areEqual(this.messages, messagingStyleState.messages) && Intrinsics.areEqual(this.historicMessages, messagingStyleState.historicMessages) && Intrinsics.areEqual(this.person, messagingStyleState.person);
        }

        public final String getConversationTitle() {
            return this.conversationTitle;
        }

        public final List<IcdfMessage> getHistoricMessages() {
            return this.historicMessages;
        }

        public final List<IcdfMessage> getMessages() {
            return this.messages;
        }

        public final IcdfPerson getPerson() {
            return this.person;
        }

        public final int hashCode() {
            return this.person.hashCode() + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.conversationTitle.hashCode() * 31, 31, this.messages), 31, this.historicMessages);
        }

        public String toString() {
            return "MessagingStyleState(conversationTitle=" + this.conversationTitle + ", messages=" + this.messages + ", historicMessages=" + this.historicMessages + ", person=" + this.person + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ProgressState {
        public final boolean indeterminate;
        public final int max;
        public final int value;

        public ProgressState(int i, int i2, boolean z) {
            this.indeterminate = z;
            this.value = i;
            this.max = i2;
        }

        public final ProgressState copy(boolean z, int i, int i2) {
            return new ProgressState(i, i2, z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ProgressState)) {
                return false;
            }
            ProgressState progressState = (ProgressState) obj;
            return this.indeterminate == progressState.indeterminate && this.value == progressState.value && this.max == progressState.max;
        }

        public final boolean getIndeterminate() {
            return this.indeterminate;
        }

        public final int getMax() {
            return this.max;
        }

        public final int getValue() {
            return this.value;
        }

        public final int hashCode() {
            return Integer.hashCode(this.max) + MonoSpline$$ExternalSyntheticOutline0.m(this.value, Boolean.hashCode(this.indeterminate) * 31, 31);
        }

        public String toString() {
            return SurfaceContainer$$ExternalSyntheticOutline0.m(this.max, ")", OplusLockIconView$$ExternalSyntheticOutline0.m("ProgressState(indeterminate=", this.value, ", value=", ", max=", this.indeterminate));
        }
    }

    public CrossDeviceSynergyNotification(String str, boolean z, boolean z2, String str2, HeaderView headerView, ContractedChild contractedChild, ExpandedChild expandedChild, GroupState groupState, boolean z3, boolean z4, boolean z5, int i, int i2) {
        this.pkgName = str;
        this.pinned = z;
        this.onGoing = z2;
        this.key = str2;
        this.headerView = headerView;
        this.contractedChild = contractedChild;
        this.expandedChild = expandedChild;
        this.groupState = groupState;
        this.isCustomContent = z3;
        this.isVerification = z4;
        this.isBannerShow = z5;
        this.importanceLevel = i;
        this.userIdentifier = i2;
    }

    public final String component1() {
        return this.pkgName;
    }

    public final String component4() {
        return this.key;
    }

    public final HeaderView component5() {
        return this.headerView;
    }

    public final ContractedChild component6() {
        return this.contractedChild;
    }

    public final ExpandedChild component7() {
        return this.expandedChild;
    }

    public final GroupState component8() {
        return this.groupState;
    }

    public final CrossDeviceSynergyNotification copy(String str, boolean z, boolean z2, String str2, HeaderView headerView, ContractedChild contractedChild, ExpandedChild expandedChild, GroupState groupState, boolean z3, boolean z4, boolean z5, int i, int i2) {
        return new CrossDeviceSynergyNotification(str, z, z2, str2, headerView, contractedChild, expandedChild, groupState, z3, z4, z5, i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CrossDeviceSynergyNotification)) {
            return false;
        }
        CrossDeviceSynergyNotification crossDeviceSynergyNotification = (CrossDeviceSynergyNotification) obj;
        return Intrinsics.areEqual(this.pkgName, crossDeviceSynergyNotification.pkgName) && this.pinned == crossDeviceSynergyNotification.pinned && this.onGoing == crossDeviceSynergyNotification.onGoing && Intrinsics.areEqual(this.key, crossDeviceSynergyNotification.key) && Intrinsics.areEqual(this.headerView, crossDeviceSynergyNotification.headerView) && Intrinsics.areEqual(this.contractedChild, crossDeviceSynergyNotification.contractedChild) && Intrinsics.areEqual(this.expandedChild, crossDeviceSynergyNotification.expandedChild) && Intrinsics.areEqual(this.groupState, crossDeviceSynergyNotification.groupState) && this.isCustomContent == crossDeviceSynergyNotification.isCustomContent && this.isVerification == crossDeviceSynergyNotification.isVerification && this.isBannerShow == crossDeviceSynergyNotification.isBannerShow && this.importanceLevel == crossDeviceSynergyNotification.importanceLevel && this.userIdentifier == crossDeviceSynergyNotification.userIdentifier;
    }

    public final ContractedChild getContractedChild() {
        return this.contractedChild;
    }

    public final ExpandedChild getExpandedChild() {
        return this.expandedChild;
    }

    public final GroupState getGroupState() {
        return this.groupState;
    }

    public final HeaderView getHeaderView() {
        return this.headerView;
    }

    public final int getImportanceLevel() {
        return this.importanceLevel;
    }

    public final String getKey() {
        return this.key;
    }

    public final boolean getOnGoing() {
        return this.onGoing;
    }

    public final boolean getPinned() {
        return this.pinned;
    }

    public final String getPkgName() {
        return this.pkgName;
    }

    public final int getUserIdentifier() {
        return this.userIdentifier;
    }

    public final int hashCode() {
        int iM = PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(this.pkgName.hashCode() * 31, 31, this.pinned), 31, this.onGoing), 31, this.key);
        HeaderView headerView = this.headerView;
        int iHashCode = (iM + (headerView == null ? 0 : headerView.hashCode())) * 31;
        ContractedChild contractedChild = this.contractedChild;
        int iHashCode2 = (iHashCode + (contractedChild == null ? 0 : contractedChild.hashCode())) * 31;
        ExpandedChild expandedChild = this.expandedChild;
        int iHashCode3 = (iHashCode2 + (expandedChild == null ? 0 : expandedChild.hashCode())) * 31;
        GroupState groupState = this.groupState;
        return Integer.hashCode(this.userIdentifier) + MonoSpline$$ExternalSyntheticOutline0.m(this.importanceLevel, ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m((iHashCode3 + (groupState != null ? groupState.hashCode() : 0)) * 31, 31, this.isCustomContent), 31, this.isVerification), 31, this.isBannerShow), 31);
    }

    public String toString() {
        String str = this.pkgName;
        String str2 = this.key;
        HeaderView headerView = this.headerView;
        ContractedChild contractedChild = this.contractedChild;
        ExpandedChild expandedChild = this.expandedChild;
        GroupState groupState = this.groupState;
        StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m("CrossDeviceSynergyNotification(pkgName=", str, ", pinned=", this.pinned, ", onGoing=");
        DeviceItem$$ExternalSyntheticOutline0.m(", key=", str2, ", headerView=", sbM, this.onGoing);
        sbM.append(headerView);
        sbM.append(", contractedChild=");
        sbM.append(contractedChild);
        sbM.append(", expandedChild=");
        sbM.append(expandedChild);
        sbM.append(", groupState=");
        sbM.append(groupState);
        sbM.append(", isCustomContent=");
        KeyguardLogger$$ExternalSyntheticOutline0.m(", isVerification=", ", isBannerShow=", sbM, this.isCustomContent, this.isVerification);
        PromptIconState$$ExternalSyntheticOutline0.m(this.importanceLevel, ", importanceLevel=", ", userIdentifier=", sbM, this.isBannerShow);
        return SurfaceContainer$$ExternalSyntheticOutline0.m(this.userIdentifier, ")", sbM);
    }
}
