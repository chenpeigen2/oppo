package com.android.wm.shell.back;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class BackAnimationController$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ BackAnimationController f$0;

    public /* synthetic */ BackAnimationController$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalAccessException, NoSuchFieldException, IllegalArgumentException {
        int i = this.$r8$classId;
        BackAnimationController backAnimationController = this.f$0;
        switch (i) {
            case 0:
                backAnimationController.lambda$startPredictiveBackAnimationIfNeeded$2();
                break;
            case 1:
                backAnimationController.lambda$scheduleTransitionIdleRunner$4();
                break;
            case 2:
                backAnimationController.lambda$registerBackGestureDelegate$6();
                break;
            case 3:
                backAnimationController.updateAnimationScale();
                break;
            case 4:
                backAnimationController.lambda$onMotionEvent$3();
                break;
            case 5:
                backAnimationController.onBackAnimationFinished();
                break;
            case 6:
                backAnimationController.lambda$startSystemAnimation$5();
                break;
            case 7:
                backAnimationController.lambda$new$0();
                break;
            case 8:
                backAnimationController.onInit();
                break;
            default:
                backAnimationController.onThresholdCrossed();
                break;
        }
    }
}
