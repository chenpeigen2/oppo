package com.oplus.systemui.aod.display;

import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.Dependency;
import com.oplus.systemui.aod.display.AODDisplayUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class AODDisplayUtil$8$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ AODDisplayUtil$8$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                ((AODDisplayUtil.AnonymousClass8) obj).lambda$onUiStateChanged$0();
                break;
            default:
                ((AODDisplayUtil.AnonymousClass6) obj).this$0.mFPDelayAuth = false;
                ((KeyguardUpdateMonitor) Dependency.sDependency.getDependencyInner(KeyguardUpdateMonitor.class)).updateFingerprintListeningState(2);
                break;
        }
    }
}
