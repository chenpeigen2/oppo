package com.android.systemui.statusbar.notification.collection.coordinator;

import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.coordinator.HeadsUpCoordinator;
import com.android.systemui.statusbar.notification.collection.notifcollection.UpdateSource;
import java.util.function.BiFunction;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class HeadsUpCoordinator$mNotifCollectionListener$1$onEntryUpdated$posted$1 implements BiFunction {
    public /* synthetic */ NotificationEntry $entry;
    public /* synthetic */ boolean $isBinding;
    public /* synthetic */ boolean $isHeadsUpEntry;
    public /* synthetic */ boolean $isPinnedByUser;
    public /* synthetic */ boolean $shouldHeadsUpAgain;
    public /* synthetic */ boolean $shouldHeadsUpEver;
    public /* synthetic */ UpdateSource $source;

    @Override // java.util.function.BiFunction
    public final Object apply(Object obj, Object obj2) {
        HeadsUpCoordinator.PostedEntry postedEntry = (HeadsUpCoordinator.PostedEntry) obj2;
        if (postedEntry == null) {
            return new HeadsUpCoordinator.PostedEntry(this.$entry, false, this.$source, this.$shouldHeadsUpEver, this.$shouldHeadsUpAgain, false, this.$isHeadsUpEntry, this.$isPinnedByUser, this.$isBinding);
        }
        UpdateSource updateSource = this.$source;
        boolean z = this.$shouldHeadsUpEver;
        boolean z2 = this.$shouldHeadsUpAgain;
        boolean z3 = this.$isHeadsUpEntry;
        boolean z4 = this.$isPinnedByUser;
        boolean z5 = this.$isBinding;
        postedEntry.setWasUpdatedBy(updateSource);
        postedEntry.setShouldHeadsUpEver(z);
        postedEntry.setShouldHeadsUpAgain(postedEntry.getShouldHeadsUpAgain() || z2);
        postedEntry.setHeadsUpEntry(z3);
        postedEntry.setPinnedByUser(z4);
        postedEntry.setBinding(z5);
        return postedEntry;
    }
}
