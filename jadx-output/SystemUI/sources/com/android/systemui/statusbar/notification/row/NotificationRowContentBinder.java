package com.android.systemui.statusbar.notification.row;

import android.annotation.Nullable;
import android.app.Notification;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface NotificationRowContentBinder {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class BindParams {
        public boolean isMinimized;
        public int redactionType;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes.dex */
    public interface InflationCallback {
        void handleInflationException(Exception exc);

        default void handleInflationException$1(Exception exc) {
            handleInflationException(exc);
        }

        void onAsyncInflationFinished();

        default void onAsyncInflationFinished$1() {
            onAsyncInflationFinished();
        }
    }

    void bindContent(NotificationEntry notificationEntry, ExpandableNotificationRow expandableNotificationRow, int i, BindParams bindParams, boolean z, InflationCallback inflationCallback);

    boolean cancelBind(NotificationEntry notificationEntry, ExpandableNotificationRow expandableNotificationRow);

    void setInflateSynchronously(boolean z);

    void setUserProfileBadgeProvider(@Nullable Notification.UserProfileBadgeProvider userProfileBadgeProvider);

    void unbindContent(NotificationEntry notificationEntry, ExpandableNotificationRow expandableNotificationRow, int i);
}
