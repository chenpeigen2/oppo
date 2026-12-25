package com.android.systemui.statusbar.phone.ongoingcall.shared.model;

import android.app.PendingIntent;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import com.android.internal.logging.InstanceId;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.settingslib.media.DynamicRouteAttributes$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.StatusBarIconView;
import com.android.systemui.statusbar.notification.promoted.shared.model.PromotedNotificationContentModels;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface OngoingCallModel {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class InCall implements OngoingCallModel {
        private final String appName;
        private final PendingIntent intent;
        public final boolean isAppVisible;
        private final StatusBarIconView notificationIconView;
        private final InstanceId notificationInstanceId;
        private final String notificationKey;
        private final String packageName;
        private final PromotedNotificationContentModels promotedContent;
        public final boolean requestedPromotion;
        public final long startTimeMs;

        public InCall(long j, StatusBarIconView statusBarIconView, PendingIntent pendingIntent, String str, String str2, boolean z, PromotedNotificationContentModels promotedNotificationContentModels, boolean z2, InstanceId instanceId, String str3) {
            this.startTimeMs = j;
            this.notificationIconView = statusBarIconView;
            this.intent = pendingIntent;
            this.notificationKey = str;
            this.appName = str2;
            this.requestedPromotion = z;
            this.promotedContent = promotedNotificationContentModels;
            this.isAppVisible = z2;
            this.notificationInstanceId = instanceId;
            this.packageName = str3;
        }

        public final String component10() {
            return this.packageName;
        }

        public final StatusBarIconView component2() {
            return this.notificationIconView;
        }

        public final PendingIntent component3() {
            return this.intent;
        }

        public final String component4() {
            return this.notificationKey;
        }

        public final String component5() {
            return this.appName;
        }

        public final PromotedNotificationContentModels component7() {
            return this.promotedContent;
        }

        public final InstanceId component9() {
            return this.notificationInstanceId;
        }

        public final InCall copy(long j, StatusBarIconView statusBarIconView, PendingIntent pendingIntent, String str, String str2, boolean z, PromotedNotificationContentModels promotedNotificationContentModels, boolean z2, InstanceId instanceId, String str3) {
            return new InCall(j, statusBarIconView, pendingIntent, str, str2, z, promotedNotificationContentModels, z2, instanceId, str3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof InCall)) {
                return false;
            }
            InCall inCall = (InCall) obj;
            return this.startTimeMs == inCall.startTimeMs && Intrinsics.areEqual(this.notificationIconView, inCall.notificationIconView) && Intrinsics.areEqual(this.intent, inCall.intent) && Intrinsics.areEqual(this.notificationKey, inCall.notificationKey) && Intrinsics.areEqual(this.appName, inCall.appName) && this.requestedPromotion == inCall.requestedPromotion && Intrinsics.areEqual(this.promotedContent, inCall.promotedContent) && this.isAppVisible == inCall.isAppVisible && Intrinsics.areEqual(this.notificationInstanceId, inCall.notificationInstanceId) && Intrinsics.areEqual(this.packageName, inCall.packageName);
        }

        public final String getAppName() {
            return this.appName;
        }

        public final PendingIntent getIntent() {
            return this.intent;
        }

        public final StatusBarIconView getNotificationIconView() {
            return this.notificationIconView;
        }

        public final InstanceId getNotificationInstanceId() {
            return this.notificationInstanceId;
        }

        public final String getNotificationKey() {
            return this.notificationKey;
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

        public final long getStartTimeMs() {
            return this.startTimeMs;
        }

        public final int hashCode() {
            int iHashCode = Long.hashCode(this.startTimeMs) * 31;
            StatusBarIconView statusBarIconView = this.notificationIconView;
            int iHashCode2 = (iHashCode + (statusBarIconView == null ? 0 : statusBarIconView.hashCode())) * 31;
            PendingIntent pendingIntent = this.intent;
            int iM = ChangeSize$$ExternalSyntheticOutline0.m(PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(PropertyValuesHolder2D$$ExternalSyntheticOutline0.m((iHashCode2 + (pendingIntent == null ? 0 : pendingIntent.hashCode())) * 31, 31, this.notificationKey), 31, this.appName), 31, this.requestedPromotion);
            PromotedNotificationContentModels promotedNotificationContentModels = this.promotedContent;
            int iM2 = ChangeSize$$ExternalSyntheticOutline0.m((iM + (promotedNotificationContentModels == null ? 0 : promotedNotificationContentModels.hashCode())) * 31, 31, this.isAppVisible);
            InstanceId instanceId = this.notificationInstanceId;
            return this.packageName.hashCode() + ((iM2 + (instanceId != null ? instanceId.hashCode() : 0)) * 31);
        }

        @Override // com.android.systemui.statusbar.phone.ongoingcall.shared.model.OngoingCallModel
        public String logString() {
            return DynamicRouteAttributes$$ExternalSyntheticOutline0.m(" isAppVisible=", ")", KeyguardLogger$$ExternalSyntheticOutline0.m("InCall(notifKey=", this.notificationKey, " requestedPromotion=", this.requestedPromotion, " hasPromotedContent="), this.promotedContent != null, this.isAppVisible);
        }

        public String toString() {
            return "InCall(startTimeMs=" + this.startTimeMs + ", notificationIconView=" + this.notificationIconView + ", intent=" + this.intent + ", notificationKey=" + this.notificationKey + ", appName=" + this.appName + ", requestedPromotion=" + this.requestedPromotion + ", promotedContent=" + this.promotedContent + ", isAppVisible=" + this.isAppVisible + ", notificationInstanceId=" + this.notificationInstanceId + ", packageName=" + this.packageName + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class NoCall implements OngoingCallModel {
        public static final NoCall INSTANCE = new NoCall();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof NoCall);
        }

        public final int hashCode() {
            return 2137519088;
        }

        @Override // com.android.systemui.statusbar.phone.ongoingcall.shared.model.OngoingCallModel
        public String logString() {
            return "NoCall";
        }

        public String toString() {
            return "NoCall";
        }
    }

    String logString();
}
