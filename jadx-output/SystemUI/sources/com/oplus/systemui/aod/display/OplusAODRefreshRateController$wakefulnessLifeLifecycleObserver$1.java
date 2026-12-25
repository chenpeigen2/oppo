package com.oplus.systemui.aod.display;

import com.android.systemui.Dependency;
import com.android.systemui.keyguard.WakefulnessLifecycle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusAODRefreshRateController$wakefulnessLifeLifecycleObserver$1 implements WakefulnessLifecycle.Observer {
    public /* synthetic */ OplusAODRefreshRateController this$0;

    @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
    public final void onStartedWakingUp() {
        if (((WakefulnessLifecycle) Dependency.sDependency.getDependencyInner(WakefulnessLifecycle.class)).getLastWakeReason() != 98) {
            this.this$0.updateRefreshRateIfNeeded(2, false, "onStartedWakingUp", false);
        }
    }
}
