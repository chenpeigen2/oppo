package com.oplus.systemui.qs;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusQSAnimator$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ OplusQSAnimator f$0;

    @Override // java.lang.Runnable
    public final void run() {
        OplusQSAnimator oplusQSAnimator = this.f$0;
        oplusQSAnimator.updateAnimators();
        oplusQSAnimator.setPosition(oplusQSAnimator.mLastPosition);
    }
}
