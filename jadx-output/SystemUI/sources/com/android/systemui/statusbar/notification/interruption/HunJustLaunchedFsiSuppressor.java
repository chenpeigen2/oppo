package com.android.systemui.statusbar.notification.interruption;

import android.os.SystemClock;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class HunJustLaunchedFsiSuppressor extends VisualInterruptionFilter {
    @Override // com.android.systemui.statusbar.notification.interruption.VisualInterruptionFilter
    public boolean shouldSuppress(NotificationEntry notificationEntry) {
        notificationEntry.getClass();
        return SystemClock.elapsedRealtime() < notificationEntry.lastFullScreenIntentLaunchTime + 2000;
    }
}
