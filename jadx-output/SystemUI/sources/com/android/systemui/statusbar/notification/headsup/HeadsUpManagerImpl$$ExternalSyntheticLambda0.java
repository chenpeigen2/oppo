package com.android.systemui.statusbar.notification.headsup;

import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.provider.OnReorderingAllowedListener;
import java.util.Iterator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class HeadsUpManagerImpl$$ExternalSyntheticLambda0 implements OnReorderingAllowedListener {
    public /* synthetic */ HeadsUpManagerImpl f$0;

    @Override // com.android.systemui.statusbar.notification.collection.provider.OnReorderingAllowedListener
    public final void onReorderingAllowed() {
        HeadsUpManagerImpl headsUpManagerImpl = this.f$0;
        headsUpManagerImpl.mAvalancheController.setEnableAtRuntime(true);
        if (headsUpManagerImpl.mEntriesToRemoveWhenReorderingAllowed.isEmpty()) {
            return;
        }
        headsUpManagerImpl.mAnimationStateHandler.setHeadsUpGoingAwayAnimationsAllowed(false);
        Iterator<NotificationEntry> it = headsUpManagerImpl.mEntriesToRemoveWhenReorderingAllowed.iterator();
        while (it.hasNext()) {
            NotificationEntry next = it.next();
            if (next != null && headsUpManagerImpl.isHeadsUpEntry(next.getKey())) {
                headsUpManagerImpl.removeEntry(next.getKey(), "mOnReorderingAllowedListener");
            }
        }
        headsUpManagerImpl.mEntriesToRemoveWhenReorderingAllowed.clear();
        headsUpManagerImpl.mAnimationStateHandler.setHeadsUpGoingAwayAnimationsAllowed(true);
    }
}
