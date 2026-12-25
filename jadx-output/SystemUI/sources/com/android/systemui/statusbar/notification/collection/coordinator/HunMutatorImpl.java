package com.android.systemui.statusbar.notification.collection.coordinator;

import com.android.systemui.statusbar.notification.headsup.HeadsUpManager;
import com.android.systemui.statusbar.notification.headsup.PinnedStatus;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class HunMutatorImpl implements HunMutator {
    private final List<Pair<String, Boolean>> deferred = new ArrayList();
    private final HeadsUpManager headsUpManager;

    public HunMutatorImpl(HeadsUpManager headsUpManager) {
        this.headsUpManager = headsUpManager;
    }

    public final void commitModifications() {
        Iterator<T> it = this.deferred.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            this.headsUpManager.removeNotification((String) pair.component1(), ((Boolean) pair.component2()).booleanValue(), "commitModifications");
        }
        this.deferred.clear();
    }

    @Override // com.android.systemui.statusbar.notification.collection.coordinator.HunMutator
    public void removeNotification(String str, boolean z) {
        this.deferred.add(new Pair<>(str, Boolean.valueOf(z)));
    }

    @Override // com.android.systemui.statusbar.notification.collection.coordinator.HunMutator
    public void updateNotification(String str, PinnedStatus pinnedStatus) {
        this.headsUpManager.updateNotification(str, pinnedStatus);
    }
}
