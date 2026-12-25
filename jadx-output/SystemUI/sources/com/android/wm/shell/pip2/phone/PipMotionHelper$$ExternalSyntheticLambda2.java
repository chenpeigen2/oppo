package com.android.wm.shell.pip2.phone;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class PipMotionHelper$$ExternalSyntheticLambda2 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ PipMotionHelper f$0;

    public /* synthetic */ PipMotionHelper$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        PipMotionHelper pipMotionHelper = this.f$0;
        switch (i) {
            case 0:
                pipMotionHelper.lambda$settlePipBoundsAfterFling$3();
                break;
            case 1:
                pipMotionHelper.onBoundsPhysicsAnimationEnd();
                break;
            case 2:
                pipMotionHelper.onBoundsPhysicsEndOrCancel();
                break;
            case 3:
                pipMotionHelper.lambda$animateDismiss$2();
                break;
            default:
                pipMotionHelper.releaseDismissFrameRateIfNeeded();
                break;
        }
    }
}
