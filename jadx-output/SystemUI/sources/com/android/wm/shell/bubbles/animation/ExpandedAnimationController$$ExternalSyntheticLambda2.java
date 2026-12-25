package com.android.wm.shell.bubbles.animation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class ExpandedAnimationController$$ExternalSyntheticLambda2 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ExpandedAnimationController f$0;

    public /* synthetic */ ExpandedAnimationController$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        ExpandedAnimationController expandedAnimationController = this.f$0;
        switch (i) {
            case 0:
                expandedAnimationController.lambda$startOrUpdatePathAnimation$0();
                break;
            case 1:
                expandedAnimationController.lambda$startOrUpdatePathAnimation$1();
                break;
            default:
                expandedAnimationController.lambda$startOrUpdatePathAnimation$2();
                break;
        }
    }
}
