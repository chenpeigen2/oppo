package com.android.wm.shell.fullscreen;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class OplusDragTaskFullAnimation$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusDragTaskFullAnimation f$0;

    public /* synthetic */ OplusDragTaskFullAnimation$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        OplusDragTaskFullAnimation oplusDragTaskFullAnimation = this.f$0;
        switch (i) {
            case 0:
                oplusDragTaskFullAnimation.lambda$changeToState$6();
                break;
            case 1:
                oplusDragTaskFullAnimation.lambda$interruptDrag$1();
                break;
            case 2:
                oplusDragTaskFullAnimation.lambda$onAnimationFinished$9();
                break;
            case 3:
                oplusDragTaskFullAnimation.lambda$initializeFullAnimationSource$3();
                break;
            default:
                oplusDragTaskFullAnimation.lambda$initializeFullAnimationSource$4();
                break;
        }
    }
}
