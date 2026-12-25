package com.oplus.systemui.notification.headsup.paneview;

import android.graphics.Region;
import android.service.notification.StatusBarNotification;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.headsup.AnimationStateHandler;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManager;
import com.android.systemui.statusbar.notification.headsup.OnHeadsUpChangedListener;
import com.android.systemui.statusbar.notification.headsup.OnHeadsUpPhoneListenerChange;
import com.android.systemui.statusbar.notification.headsup.PinnedStatus;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import java.io.PrintWriter;
import java.util.stream.Stream;
import kotlin.NotImplementedError;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusPaneViewHeadsUpManager implements HeadsUpManager {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusPaneViewHeadsUpMan";
    private final HeadsUpManager origin;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public OplusPaneViewHeadsUpManager(HeadsUpManager headsUpManager) {
        this.origin = headsUpManager;
    }

    public static void assertNotImpl() {
        throw new UnsupportedOperationException("An operation is not implemented: Not yet implemented");
    }

    @Override // com.android.systemui.statusbar.notification.headsup.HeadsUpManager
    public void addHeadsUpPhoneListener(OnHeadsUpPhoneListenerChange onHeadsUpPhoneListenerChange) {
        assertNotImpl();
        throw null;
    }

    @Override // com.android.systemui.statusbar.notification.headsup.HeadsUpManager
    public void addListener(OnHeadsUpChangedListener onHeadsUpChangedListener) {
    }

    @Override // com.android.systemui.statusbar.notification.headsup.HeadsUpManager
    public void addSwipedOutNotification(String str) {
        assertNotImpl();
        throw null;
    }

    @Override // com.android.systemui.statusbar.notification.headsup.HeadsUpManager
    public boolean canRemoveImmediately(String str) {
        assertNotImpl();
        throw null;
    }

    @Override // com.android.systemui.statusbar.notification.headsup.HeadsUpManager
    public void cleanSnoozePkgs(String str) {
        assertNotImpl();
        throw null;
    }

    @Override // com.android.systemui.statusbar.notification.headsup.HeadsUpManager
    public int compare(NotificationEntry notificationEntry, NotificationEntry notificationEntry2) {
        assertNotImpl();
        throw null;
    }

    @Override // com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        assertNotImpl();
        throw null;
    }

    @Override // com.android.systemui.statusbar.notification.headsup.HeadsUpManager
    public final void extendHeadsUp() {
        assertNotImpl();
        throw null;
    }

    @Override // com.android.systemui.statusbar.notification.headsup.HeadsUpManager
    public Stream<NotificationEntry> getAllEntries() {
        assertNotImpl();
        throw null;
    }

    @Override // com.android.systemui.statusbar.notification.headsup.HeadsUpManager
    public long getEarliestRemovalTime(String str) {
        assertNotImpl();
        throw null;
    }

    @Override // com.android.systemui.statusbar.notification.headsup.HeadsUpManager
    public NotificationEntry getTopEntry() {
        assertNotImpl();
        throw null;
    }

    @Override // com.android.systemui.statusbar.notification.headsup.HeadsUpManager
    public Region getTouchableRegion() {
        assertNotImpl();
        throw null;
    }

    @Override // com.android.systemui.statusbar.notification.headsup.HeadsUpManager
    public boolean hasMismatchedEntry(NotificationEntry notificationEntry) {
        assertNotImpl();
        throw null;
    }

    @Override // com.android.systemui.statusbar.notification.headsup.HeadsUpManager
    public final boolean hasPinnedHeadsUp() {
        return false;
    }

    @Override // com.android.systemui.statusbar.notification.headsup.HeadsUpManager
    public final boolean isHeadsUpAnimatingAwayValue() {
        assertNotImpl();
        throw null;
    }

    @Override // com.android.systemui.statusbar.notification.headsup.HeadsUpManager, com.android.systemui.statusbar.notification.data.repository.HeadsUpRepository
    public boolean isHeadsUpEntry(String str) {
        assertNotImpl();
        throw null;
    }

    @Override // com.android.systemui.statusbar.notification.headsup.HeadsUpManager
    public boolean isPinnedByUser(String str) {
        throw new NotImplementedError("An operation is not implemented: Not yet implemented");
    }

    @Override // com.android.systemui.statusbar.notification.headsup.HeadsUpManager
    public boolean isSnoozed(String str) {
        assertNotImpl();
        throw null;
    }

    @Override // com.android.systemui.statusbar.notification.headsup.HeadsUpManager
    public boolean isSticky(String str) {
        assertNotImpl();
        throw null;
    }

    @Override // com.android.systemui.statusbar.notification.headsup.HeadsUpManager, com.android.systemui.statusbar.notification.data.repository.HeadsUpRepository
    public StateFlow isTrackingHeadsUp() {
        return StateFlowKt.MutableStateFlow(Boolean.FALSE);
    }

    @Override // com.android.systemui.statusbar.notification.headsup.HeadsUpManager
    public void onEntryAnimatingAwayEnded(NotificationEntry notificationEntry) {
        assertNotImpl();
        throw null;
    }

    @Override // com.android.systemui.statusbar.notification.headsup.HeadsUpManager
    public final void onExpandingFinished() {
    }

    @Override // com.android.systemui.statusbar.notification.headsup.HeadsUpManager
    public PinnedStatus pinnedHeadsUpStatus() {
        throw new NotImplementedError("An operation is not implemented: Not yet implemented");
    }

    @Override // com.android.systemui.statusbar.notification.headsup.HeadsUpManager
    public void releaseAllImmediately(String str) {
        assertNotImpl();
        throw null;
    }

    @Override // com.android.systemui.statusbar.notification.headsup.HeadsUpManager
    public void removeListener(OnHeadsUpChangedListener onHeadsUpChangedListener) {
        assertNotImpl();
        throw null;
    }

    @Override // com.android.systemui.statusbar.notification.headsup.HeadsUpManager
    public boolean removeNotification(String str, boolean z, String str2) {
        assertNotImpl();
        throw null;
    }

    @Override // com.android.systemui.statusbar.notification.headsup.HeadsUpManager
    public void setAnimationStateHandler(AnimationStateHandler animationStateHandler) {
        assertNotImpl();
        throw null;
    }

    @Override // com.android.systemui.statusbar.notification.headsup.HeadsUpManager
    public void setExpanded(String str, ExpandableNotificationRow expandableNotificationRow, boolean z) {
        assertNotImpl();
        throw null;
    }

    @Override // com.android.systemui.statusbar.notification.headsup.HeadsUpManager
    public void setGutsShown(NotificationEntry notificationEntry, boolean z) {
        assertNotImpl();
        throw null;
    }

    @Override // com.android.systemui.statusbar.notification.headsup.HeadsUpManager, com.android.systemui.statusbar.notification.data.repository.HeadsUpRepository
    public void setHeadsUpAnimatingAway(boolean z) {
        assertNotImpl();
        throw null;
    }

    @Override // com.android.systemui.statusbar.notification.headsup.HeadsUpManager
    public void setHeadsUpDismissTimerPaused(String str, boolean z) {
        throw new NotImplementedError("An operation is not implemented: Not yet implemented");
    }

    @Override // com.android.systemui.statusbar.notification.headsup.HeadsUpManager
    public void setHeadsUpGoingAwayAnimationsAllowed(boolean z) {
        assertNotImpl();
        throw null;
    }

    @Override // com.android.systemui.statusbar.notification.headsup.HeadsUpManager
    public void setPulled(NotificationEntry notificationEntry, boolean z) {
        assertNotImpl();
        throw null;
    }

    @Override // com.android.systemui.statusbar.notification.headsup.HeadsUpManager
    public void setRemoteInputActive(NotificationEntry notificationEntry, boolean z) {
        assertNotImpl();
        throw null;
    }

    @Override // com.android.systemui.statusbar.notification.headsup.HeadsUpManager
    public void setTrackingHeadsUp(boolean z) {
        assertNotImpl();
        throw null;
    }

    @Override // com.android.systemui.statusbar.notification.headsup.HeadsUpManager
    public void setUser(int i) {
        assertNotImpl();
        throw null;
    }

    @Override // com.android.systemui.statusbar.notification.headsup.HeadsUpManager
    public void setUserActionMayIndirectlyRemove(String str) {
        assertNotImpl();
        throw null;
    }

    @Override // com.android.systemui.statusbar.notification.headsup.HeadsUpManager
    public boolean shouldSwallowClick(String str) {
        assertNotImpl();
        throw null;
    }

    @Override // com.android.systemui.statusbar.notification.headsup.HeadsUpManager
    public void showNotification(NotificationEntry notificationEntry, boolean z) {
        assertNotImpl();
        throw null;
    }

    @Override // com.android.systemui.statusbar.notification.headsup.HeadsUpManager
    public final void snooze() {
        assertNotImpl();
        throw null;
    }

    @Override // com.android.systemui.statusbar.notification.headsup.HeadsUpManager, com.android.systemui.statusbar.notification.data.repository.HeadsUpRepository
    public void unpinAll(boolean z, String str) {
        this.origin.unpinAll(z, str);
    }

    @Override // com.android.systemui.statusbar.notification.headsup.HeadsUpManager
    public void unpinAllExceptPickedChild(boolean z, NotificationEntry notificationEntry) {
        assertNotImpl();
        throw null;
    }

    @Override // com.android.systemui.statusbar.notification.headsup.HeadsUpManager
    public void updateNotification(String str, PinnedStatus pinnedStatus) {
        assertNotImpl();
        throw null;
    }

    @Override // com.android.systemui.statusbar.notification.headsup.HeadsUpManager
    public boolean isSnoozed(StatusBarNotification statusBarNotification) {
        assertNotImpl();
        throw null;
    }

    @Override // com.android.systemui.statusbar.notification.headsup.HeadsUpManager
    public boolean removeNotification(String str, boolean z, boolean z2, String str2) {
        assertNotImpl();
        throw null;
    }

    @Override // com.android.systemui.statusbar.notification.headsup.HeadsUpManager
    public void snooze(StatusBarNotification statusBarNotification) {
        assertNotImpl();
        throw null;
    }
}
