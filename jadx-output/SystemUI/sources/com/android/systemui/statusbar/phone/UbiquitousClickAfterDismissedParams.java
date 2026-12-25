package com.android.systemui.statusbar.phone;

import android.app.PendingIntent;
import android.content.Intent;
import android.hidl.base.V1_0.DebugInfo$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class UbiquitousClickAfterDismissedParams {
    private final String seedServiceId;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final class UbiquitousClickIntentParam extends UbiquitousClickAfterDismissedParams {
        private final StatusBarNotificationActivityStarter activityStarter;
        private final Intent intent;
        private final Iterator<Intent> iterator;
        public final boolean overrideTransition;
        private final String seedServiceId;
        public final boolean showOverLockscreen;

        /* JADX WARN: Multi-variable type inference failed */
        public UbiquitousClickIntentParam(Intent intent, Iterator<? extends Intent> it, boolean z, StatusBarNotificationActivityStarter statusBarNotificationActivityStarter, boolean z2, String str) {
            super(str);
            this.intent = intent;
            this.iterator = it;
            this.showOverLockscreen = z;
            this.activityStarter = statusBarNotificationActivityStarter;
            this.overrideTransition = z2;
            this.seedServiceId = str;
        }

        public final Intent component1() {
            return this.intent;
        }

        public final Iterator<Intent> component2() {
            return this.iterator;
        }

        public final StatusBarNotificationActivityStarter component4() {
            return this.activityStarter;
        }

        public final String component6() {
            return this.seedServiceId;
        }

        public final UbiquitousClickIntentParam copy(Intent intent, Iterator<? extends Intent> it, boolean z, StatusBarNotificationActivityStarter statusBarNotificationActivityStarter, boolean z2, String str) {
            return new UbiquitousClickIntentParam(intent, it, z, statusBarNotificationActivityStarter, z2, str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof UbiquitousClickIntentParam)) {
                return false;
            }
            UbiquitousClickIntentParam ubiquitousClickIntentParam = (UbiquitousClickIntentParam) obj;
            return Intrinsics.areEqual(this.intent, ubiquitousClickIntentParam.intent) && Intrinsics.areEqual(this.iterator, ubiquitousClickIntentParam.iterator) && this.showOverLockscreen == ubiquitousClickIntentParam.showOverLockscreen && Intrinsics.areEqual(this.activityStarter, ubiquitousClickIntentParam.activityStarter) && this.overrideTransition == ubiquitousClickIntentParam.overrideTransition && Intrinsics.areEqual(this.seedServiceId, ubiquitousClickIntentParam.seedServiceId);
        }

        public final StatusBarNotificationActivityStarter getActivityStarter() {
            return this.activityStarter;
        }

        public final Intent getIntent() {
            return this.intent;
        }

        public final Iterator<Intent> getIterator() {
            return this.iterator;
        }

        public final boolean getOverrideTransition() {
            return this.overrideTransition;
        }

        @Override // com.android.systemui.statusbar.phone.UbiquitousClickAfterDismissedParams
        public String getSeedServiceId() {
            return this.seedServiceId;
        }

        public final boolean getShowOverLockscreen() {
            return this.showOverLockscreen;
        }

        public final int hashCode() {
            Intent intent = this.intent;
            int iHashCode = (intent == null ? 0 : intent.hashCode()) * 31;
            Iterator<Intent> it = this.iterator;
            int iM = ChangeSize$$ExternalSyntheticOutline0.m((this.activityStarter.hashCode() + ChangeSize$$ExternalSyntheticOutline0.m((iHashCode + (it == null ? 0 : it.hashCode())) * 31, 31, this.showOverLockscreen)) * 31, 31, this.overrideTransition);
            String str = this.seedServiceId;
            return iM + (str != null ? str.hashCode() : 0);
        }

        public String toString() {
            return "UbiquitousClickIntentParam(intent=" + this.intent + ", iterator=" + this.iterator + ", showOverLockscreen=" + this.showOverLockscreen + ", activityStarter=" + this.activityStarter + ", overrideTransition=" + this.overrideTransition + ", seedServiceId=" + this.seedServiceId + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class UbiquitousClickPendingIntentParam extends UbiquitousClickAfterDismissedParams {
        public final boolean overrideTransition;
        private final PendingIntent pendingIntent;
        private final String seedServiceId;
        public final boolean showOverLockscreen;

        public UbiquitousClickPendingIntentParam(boolean z, PendingIntent pendingIntent, boolean z2, String str) {
            super(str);
            this.showOverLockscreen = z;
            this.pendingIntent = pendingIntent;
            this.overrideTransition = z2;
            this.seedServiceId = str;
        }

        public final PendingIntent component2() {
            return this.pendingIntent;
        }

        public final String component4() {
            return this.seedServiceId;
        }

        public final UbiquitousClickPendingIntentParam copy(boolean z, PendingIntent pendingIntent, boolean z2, String str) {
            return new UbiquitousClickPendingIntentParam(z, pendingIntent, z2, str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof UbiquitousClickPendingIntentParam)) {
                return false;
            }
            UbiquitousClickPendingIntentParam ubiquitousClickPendingIntentParam = (UbiquitousClickPendingIntentParam) obj;
            return this.showOverLockscreen == ubiquitousClickPendingIntentParam.showOverLockscreen && Intrinsics.areEqual(this.pendingIntent, ubiquitousClickPendingIntentParam.pendingIntent) && this.overrideTransition == ubiquitousClickPendingIntentParam.overrideTransition && Intrinsics.areEqual(this.seedServiceId, ubiquitousClickPendingIntentParam.seedServiceId);
        }

        public final boolean getOverrideTransition() {
            return this.overrideTransition;
        }

        public final PendingIntent getPendingIntent() {
            return this.pendingIntent;
        }

        @Override // com.android.systemui.statusbar.phone.UbiquitousClickAfterDismissedParams
        public String getSeedServiceId() {
            return this.seedServiceId;
        }

        public final boolean getShowOverLockscreen() {
            return this.showOverLockscreen;
        }

        public final int hashCode() {
            int iHashCode = Boolean.hashCode(this.showOverLockscreen) * 31;
            PendingIntent pendingIntent = this.pendingIntent;
            int iM = ChangeSize$$ExternalSyntheticOutline0.m((iHashCode + (pendingIntent == null ? 0 : pendingIntent.hashCode())) * 31, 31, this.overrideTransition);
            String str = this.seedServiceId;
            return iM + (str != null ? str.hashCode() : 0);
        }

        public String toString() {
            return "UbiquitousClickPendingIntentParam(showOverLockscreen=" + this.showOverLockscreen + ", pendingIntent=" + this.pendingIntent + ", overrideTransition=" + this.overrideTransition + ", seedServiceId=" + this.seedServiceId + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final class UbiquitousClickTaskIdParam extends UbiquitousClickAfterDismissedParams {
        private final Intent baseIntent;
        public final boolean overrideTransition;
        private final String seedServiceId;
        public final boolean showOverLockscreen;
        public final int taskId;

        public UbiquitousClickTaskIdParam(boolean z, int i, Intent intent, boolean z2, String str) {
            super(str);
            this.showOverLockscreen = z;
            this.taskId = i;
            this.baseIntent = intent;
            this.overrideTransition = z2;
            this.seedServiceId = str;
        }

        public final Intent component3() {
            return this.baseIntent;
        }

        public final String component5() {
            return this.seedServiceId;
        }

        public final UbiquitousClickTaskIdParam copy(boolean z, int i, Intent intent, boolean z2, String str) {
            return new UbiquitousClickTaskIdParam(z, i, intent, z2, str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof UbiquitousClickTaskIdParam)) {
                return false;
            }
            UbiquitousClickTaskIdParam ubiquitousClickTaskIdParam = (UbiquitousClickTaskIdParam) obj;
            return this.showOverLockscreen == ubiquitousClickTaskIdParam.showOverLockscreen && this.taskId == ubiquitousClickTaskIdParam.taskId && Intrinsics.areEqual(this.baseIntent, ubiquitousClickTaskIdParam.baseIntent) && this.overrideTransition == ubiquitousClickTaskIdParam.overrideTransition && Intrinsics.areEqual(this.seedServiceId, ubiquitousClickTaskIdParam.seedServiceId);
        }

        public final Intent getBaseIntent() {
            return this.baseIntent;
        }

        public final boolean getOverrideTransition() {
            return this.overrideTransition;
        }

        @Override // com.android.systemui.statusbar.phone.UbiquitousClickAfterDismissedParams
        public String getSeedServiceId() {
            return this.seedServiceId;
        }

        public final boolean getShowOverLockscreen() {
            return this.showOverLockscreen;
        }

        public final int getTaskId() {
            return this.taskId;
        }

        public final int hashCode() {
            int iM = MonoSpline$$ExternalSyntheticOutline0.m(this.taskId, Boolean.hashCode(this.showOverLockscreen) * 31, 31);
            Intent intent = this.baseIntent;
            int iM2 = ChangeSize$$ExternalSyntheticOutline0.m((iM + (intent == null ? 0 : intent.hashCode())) * 31, 31, this.overrideTransition);
            String str = this.seedServiceId;
            return iM2 + (str != null ? str.hashCode() : 0);
        }

        public String toString() {
            Intent intent = this.baseIntent;
            String str = this.seedServiceId;
            StringBuilder sbM = OplusLockIconView$$ExternalSyntheticOutline0.m("UbiquitousClickTaskIdParam(showOverLockscreen=", this.taskId, ", taskId=", ", baseIntent=", this.showOverLockscreen);
            sbM.append(intent);
            sbM.append(", overrideTransition=");
            sbM.append(this.overrideTransition);
            sbM.append(", seedServiceId=");
            return DebugInfo$$ExternalSyntheticOutline0.m(sbM, str, ")");
        }
    }

    public UbiquitousClickAfterDismissedParams(String str) {
        this.seedServiceId = str;
    }

    public String getSeedServiceId() {
        return this.seedServiceId;
    }
}
