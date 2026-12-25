package com.oplus.systemui.aod.common;

import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.Dependency;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class AodManager$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ AodManager f$0;

    @Override // java.lang.Runnable
    public final void run() {
        ((KeyguardUpdateMonitor) Dependency.sDependency.getDependencyInner(KeyguardUpdateMonitor.class)).registerCallback(this.f$0.mUpdateMonitorCallback);
    }
}
