package com.android.systemui.statusbar.notification.headsup;

import com.android.systemui.statusbar.notification.headsup.HeadsUpManagerImpl;
import java.util.function.BiConsumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class HeadsUpManagerImpl$$ExternalSyntheticLambda3 implements BiConsumer {
    public /* synthetic */ HeadsUpManagerImpl f$0;

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        HeadsUpManagerImpl headsUpManagerImpl = this.f$0;
        HeadsUpManagerImpl.HeadsUpEntry headsUpEntry = (HeadsUpManagerImpl.HeadsUpEntry) obj;
        if (((String) obj2).contains("mOnReorderingAllowedListener")) {
            return;
        }
        headsUpManagerImpl.mEntriesToRemoveWhenReorderingAllowed.remove(headsUpEntry.mEntry);
    }
}
