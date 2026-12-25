package com.android.systemui.statusbar.notification.interruption;

import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManager;
import kotlin.collections.SetsKt__SetsJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class PeekPackageSnoozedSuppressor extends VisualInterruptionFilter {
    private final HeadsUpManager headsUpManager;

    public PeekPackageSnoozedSuppressor(HeadsUpManager headsUpManager) {
        super(SetsKt__SetsJVMKt.setOf(VisualInterruptionType.PEEK), "package snoozed");
        this.headsUpManager = headsUpManager;
    }

    @Override // com.android.systemui.statusbar.notification.interruption.VisualInterruptionFilter
    public boolean shouldSuppress(NotificationEntry notificationEntry) {
        if (notificationEntry.getSbn().getNotification().fullScreenIntent != null) {
            return false;
        }
        return this.headsUpManager.isSnoozed(notificationEntry.getSbn());
    }
}
