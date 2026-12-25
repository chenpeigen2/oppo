package com.oplus.systemui.palmunlock.data;

import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.Dependency;
import com.android.systemui.broadcast.BroadcastDispatcher;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class PalmRepositoryImpl$faceErrorStateModel$1$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ PalmRepositoryImpl$faceErrorStateModel$1$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                ((KeyguardUpdateMonitor) Dependency.sDependency.getDependencyInner(KeyguardUpdateMonitor.class)).removeCallback((PalmRepositoryImpl$faceErrorStateModel$1$callback$1) obj);
                break;
            case 1:
                ((BroadcastDispatcher) Dependency.sDependency.getDependencyInner(BroadcastDispatcher.class)).unregisterReceiver((PalmRepositoryImpl$gesturePressSleepTimeStamp$1$broadcastReceiver$1) obj);
                break;
            case 2:
                ((KeyguardUpdateMonitor) Dependency.sDependency.getDependencyInner(KeyguardUpdateMonitor.class)).removeCallback((PalmRepositoryImpl$palmAcquireStateModel$1$callback$1) obj);
                break;
            default:
                ((KeyguardUpdateMonitor) Dependency.sDependency.getDependencyInner(KeyguardUpdateMonitor.class)).removeCallback((PalmRepositoryImpl$palmUnlockRunningStateModel$1$callback$1) obj);
                break;
        }
        return Unit.INSTANCE;
    }
}
