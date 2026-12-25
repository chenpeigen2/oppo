package com.oplus.systemui.biometrics;

import com.oplus.systemui.biometrics.OplusAuthContainerView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusAuthContainerView$mRotationWatcher$1$onRotationChanged$2 implements Runnable {
    public /* synthetic */ OplusAuthContainerView this$0;

    @Override // java.lang.Runnable
    public final void run() {
        OplusAuthContainerView oplusAuthContainerView = this.this$0;
        OplusAuthContainerView.Companion companion = OplusAuthContainerView.Companion;
        oplusAuthContainerView.startSideTipAnim();
    }
}
