package com.android.systemui.statusbar.notification.interruption;

import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.SystemClockImpl;
import kotlin.collections.SetsKt__SetsJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class PeekOldWhenSuppressor extends VisualInterruptionFilter {
    private final SystemClock systemClock;

    public PeekOldWhenSuppressor(SystemClock systemClock) {
        super(SetsKt__SetsJVMKt.setOf(VisualInterruptionType.PEEK), "has old `when`", NotificationInterruptStateProviderImpl$NotificationInterruptEvent.HUN_SUPPRESSED_OLD_WHEN, 24);
        this.systemClock = systemClock;
    }

    @Override // com.android.systemui.statusbar.notification.interruption.VisualInterruptionFilter
    public boolean shouldSuppress(NotificationEntry notificationEntry) {
        if (notificationEntry.getSbn().getNotification().getWhen() > 0 && notificationEntry.getSbn().getNotification().fullScreenIntent == null && !notificationEntry.getSbn().getNotification().isForegroundService() && !notificationEntry.getSbn().getNotification().isUserInitiatedJob()) {
            ((SystemClockImpl) this.systemClock).getClass();
            if (System.currentTimeMillis() - notificationEntry.getSbn().getNotification().getWhen() >= 86400000) {
                return true;
            }
        }
        return false;
    }
}
