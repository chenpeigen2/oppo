package com.android.systemui.qs.tileimpl;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleRegistry;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class QSTileImpl$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ QSTileImpl f$0;

    public /* synthetic */ QSTileImpl$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        QSTileImpl qSTileImpl = this.f$0;
        switch (i) {
            case 0:
                qSTileImpl.mLifecycle.setCurrentState(Lifecycle.State.CREATED);
                break;
            case 1:
                qSTileImpl.mLifecycle.setCurrentState(Lifecycle.State.DESTROYED);
                qSTileImpl.mHandler.removeCallbacksAndMessages(null);
                break;
            case 2:
                if (!qSTileImpl.mLifecycle.getCurrentState().equals(Lifecycle.State.DESTROYED)) {
                    qSTileImpl.mLifecycle.setCurrentState(Lifecycle.State.RESUMED);
                    if (qSTileImpl.mReadyState == 0) {
                        qSTileImpl.mReadyState = 1;
                    }
                    qSTileImpl.refreshState(null);
                    break;
                }
                break;
            default:
                LifecycleRegistry lifecycleRegistry = qSTileImpl.mLifecycle;
                if (!lifecycleRegistry.getCurrentState().equals(Lifecycle.State.DESTROYED)) {
                    lifecycleRegistry.setCurrentState(Lifecycle.State.STARTED);
                    break;
                }
                break;
        }
    }
}
