package com.android.wm.shell.taskview;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class TaskViewTransitions$$ExternalSyntheticLambda2 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ TaskViewTransitions f$0;

    public /* synthetic */ TaskViewTransitions$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        TaskViewTransitions taskViewTransitions = this.f$0;
        switch (i) {
            case 0:
                taskViewTransitions.lambda$startAnimationLegacy$10();
                break;
            case 1:
                taskViewTransitions.startNextTransition();
                break;
            default:
                taskViewTransitions.lambda$startAnimation$8();
                break;
        }
    }
}
