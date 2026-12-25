package com.android.systemui.statusbar.notification.headsup;

import android.graphics.Region;
import android.service.notification.StatusBarNotification;
import com.android.systemui.Dumpable;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import java.util.stream.Stream;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface HeadsUpManager extends Dumpable {
    void addHeadsUpPhoneListener(OnHeadsUpPhoneListenerChange onHeadsUpPhoneListenerChange);

    void addListener(OnHeadsUpChangedListener onHeadsUpChangedListener);

    void addSwipedOutNotification(String str);

    boolean canRemoveImmediately(String str);

    void cleanSnoozePkgs(String str);

    int compare(NotificationEntry notificationEntry, NotificationEntry notificationEntry2);

    void extendHeadsUp();

    Stream<NotificationEntry> getAllEntries();

    long getEarliestRemovalTime(String str);

    NotificationEntry getTopEntry();

    Region getTouchableRegion();

    boolean hasMismatchedEntry(NotificationEntry notificationEntry);

    default boolean hasNotifications() {
        return false;
    }

    boolean hasPinnedHeadsUp();

    boolean isHeadsUpAnimatingAwayValue();

    boolean isHeadsUpEntry(String str);

    boolean isPinnedByUser(String str);

    boolean isSnoozed(StatusBarNotification statusBarNotification);

    boolean isSnoozed(String str);

    boolean isSticky(String str);

    StateFlow isTrackingHeadsUp();

    void onEntryAnimatingAwayEnded(NotificationEntry notificationEntry);

    void onExpandingFinished();

    PinnedStatus pinnedHeadsUpStatus();

    void releaseAllImmediately(String str);

    void removeListener(OnHeadsUpChangedListener onHeadsUpChangedListener);

    boolean removeNotification(String str, boolean z, String str2);

    boolean removeNotification(String str, boolean z, boolean z2, String str2);

    void setAnimationStateHandler(AnimationStateHandler animationStateHandler);

    void setExpanded(String str, ExpandableNotificationRow expandableNotificationRow, boolean z);

    void setGutsShown(NotificationEntry notificationEntry, boolean z);

    void setHeadsUpAnimatingAway(boolean z);

    void setHeadsUpDismissTimerPaused(String str, boolean z);

    void setHeadsUpGoingAwayAnimationsAllowed(boolean z);

    void setPulled(NotificationEntry notificationEntry, boolean z);

    void setRemoteInputActive(NotificationEntry notificationEntry, boolean z);

    void setTrackingHeadsUp(boolean z);

    void setUser(int i);

    void setUserActionMayIndirectlyRemove(String str);

    boolean shouldSwallowClick(String str);

    void showNotification(NotificationEntry notificationEntry, boolean z);

    void snooze();

    void snooze(StatusBarNotification statusBarNotification);

    void unpinAll(boolean z, String str);

    void unpinAllExceptPickedChild(boolean z, NotificationEntry notificationEntry);

    void updateNotification(String str, PinnedStatus pinnedStatus);
}
