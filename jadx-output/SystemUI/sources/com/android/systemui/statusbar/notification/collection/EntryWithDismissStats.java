package com.android.systemui.statusbar.notification.collection;

import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import com.android.internal.statusbar.NotificationVisibility;
import com.android.systemui.statusbar.notification.collection.notifcollection.DismissedByUserStats;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class EntryWithDismissStats {
    public final int entryHashCode;
    private final String key;
    private final DismissedByUserStats stats;

    public EntryWithDismissStats(DismissedByUserStats dismissedByUserStats, String str, int i) {
        this.stats = dismissedByUserStats;
        this.key = str;
        this.entryHashCode = i;
    }

    public final DismissedByUserStats component1() {
        return this.stats;
    }

    public final String component2() {
        return this.key;
    }

    public final EntryWithDismissStats copy(DismissedByUserStats dismissedByUserStats, String str, int i) {
        return new EntryWithDismissStats(dismissedByUserStats, str, i);
    }

    public final EntryWithDismissStats copyForEntry(NotificationEntry notificationEntry) {
        return new EntryWithDismissStats(new DismissedByUserStats(this.stats.dismissalSurface, NotificationVisibility.obtain(notificationEntry.getKey(), notificationEntry.getRanking().getRank(), this.stats.notificationVisibility.count, false)), notificationEntry.getKey(), notificationEntry.hashCode());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EntryWithDismissStats)) {
            return false;
        }
        EntryWithDismissStats entryWithDismissStats = (EntryWithDismissStats) obj;
        return Intrinsics.areEqual(this.stats, entryWithDismissStats.stats) && Intrinsics.areEqual(this.key, entryWithDismissStats.key) && this.entryHashCode == entryWithDismissStats.entryHashCode;
    }

    public final int getEntryHashCode() {
        return this.entryHashCode;
    }

    public final String getKey() {
        return this.key;
    }

    public final DismissedByUserStats getStats() {
        return this.stats;
    }

    public final int hashCode() {
        return Integer.hashCode(this.entryHashCode) + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.stats.hashCode() * 31, 31, this.key);
    }

    public String toString() {
        DismissedByUserStats dismissedByUserStats = this.stats;
        String str = this.key;
        StringBuilder sb = new StringBuilder("EntryWithDismissStats(stats=");
        sb.append(dismissedByUserStats);
        sb.append(", key=");
        sb.append(str);
        sb.append(", entryHashCode=");
        return SurfaceContainer$$ExternalSyntheticOutline0.m(this.entryHashCode, ")", sb);
    }
}
