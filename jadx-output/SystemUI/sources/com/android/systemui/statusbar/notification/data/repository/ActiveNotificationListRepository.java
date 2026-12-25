package com.android.systemui.statusbar.notification.data.repository;

import com.android.systemui.Dumpable;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.statusbar.notification.data.model.NotifStats;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class ActiveNotificationListRepository implements Dumpable {
    private final MutableStateFlow activeNotifications = StateFlowKt.MutableStateFlow(new ActiveNotificationsStore(MapsKt__MapsKt.emptyMap(), MapsKt__MapsKt.emptyMap(), MapsKt__MapsKt.emptyMap(), CollectionsKt__CollectionsKt.emptyList(), MapsKt__MapsKt.emptyMap()));
    private final MutableStateFlow hasFilteredOutSeenNotifications = StateFlowKt.MutableStateFlow(Boolean.FALSE);
    private final MutableStateFlow notifStats = StateFlowKt.MutableStateFlow(NotifStats.Companion.getEmpty());
    private final MutableStateFlow topOngoingNotificationKey = StateFlowKt.MutableStateFlow(null);
    private final MutableStateFlow topUnseenNotificationKey = StateFlowKt.MutableStateFlow(null);

    public ActiveNotificationListRepository(DumpManager dumpManager) {
        dumpManager.registerCriticalDumpable(this);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x00f1, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x01b0, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x01b9, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x01be, code lost:
    
        throw r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x01ca, code lost:
    
        throw r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x01d2, code lost:
    
        throw r4;
     */
    @Override // com.android.systemui.Dumpable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void dump(java.io.PrintWriter r5, java.lang.String[] r6) {
        /*
            Method dump skipped, instructions count: 472
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.data.repository.ActiveNotificationListRepository.dump(java.io.PrintWriter, java.lang.String[]):void");
    }

    public final MutableStateFlow getActiveNotifications() {
        return this.activeNotifications;
    }

    public final MutableStateFlow getHasFilteredOutSeenNotifications() {
        return this.hasFilteredOutSeenNotifications;
    }

    public final MutableStateFlow getNotifStats() {
        return this.notifStats;
    }

    public final MutableStateFlow getTopOngoingNotificationKey() {
        return this.topOngoingNotificationKey;
    }

    public final MutableStateFlow getTopUnseenNotificationKey() {
        return this.topUnseenNotificationKey;
    }
}
