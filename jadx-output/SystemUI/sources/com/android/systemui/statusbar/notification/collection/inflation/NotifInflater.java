package com.android.systemui.statusbar.notification.collection.inflation;

import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.render.NotifViewController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface NotifInflater {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface InflationCallback {
        void onInflationFinished(NotificationEntry notificationEntry, NotifViewController notifViewController);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public final class Params {
        public final boolean isChildInGroup;
        public final boolean isGroupSummary;
        public final boolean isMinimized;
        private final String reason;
        public final int redactionType;
        public final boolean showSnooze;

        public Params(boolean z, String str, boolean z2, boolean z3, boolean z4, int i) {
            this.isMinimized = z;
            this.reason = str;
            this.showSnooze = z2;
            this.isChildInGroup = z3;
            this.isGroupSummary = z4;
            this.redactionType = i;
        }

        public final String getReason() {
            return this.reason;
        }

        public final int getRedactionType() {
            return this.redactionType;
        }

        public final boolean getShowSnooze() {
            return this.showSnooze;
        }
    }

    boolean abortInflation(NotificationEntry notificationEntry);

    void inflateViews(NotificationEntry notificationEntry, Params params, InflationCallback inflationCallback);

    void rebindViews(NotificationEntry notificationEntry, Params params, InflationCallback inflationCallback);

    void releaseViews(NotificationEntry notificationEntry);
}
