package com.oplus.systemui.aod.display;

import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.systemui.DependencyEx;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class AODDisplayUtil$$ExternalSyntheticLambda29 implements Runnable {
    public /* synthetic */ int f$0;

    @Override // java.lang.Runnable
    public final void run() {
        ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusPanoramicAodStatController().onScreenStateChanged(this.f$0);
    }
}
