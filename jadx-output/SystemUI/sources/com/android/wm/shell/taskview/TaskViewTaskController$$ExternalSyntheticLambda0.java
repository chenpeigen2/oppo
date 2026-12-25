package com.android.wm.shell.taskview;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class TaskViewTaskController$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ TaskViewTaskController f$0;

    public /* synthetic */ TaskViewTaskController$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        TaskViewTaskController taskViewTaskController = this.f$0;
        switch (i) {
            case 0:
                taskViewTaskController.lambda$notifyReleased$2();
                break;
            case 1:
                taskViewTaskController.lambda$surfaceCreated$7();
                break;
            case 2:
                taskViewTaskController.lambda$notifySurfaceAlreadyCreated$10();
                break;
            case 3:
                taskViewTaskController.lambda$new$0();
                break;
            case 4:
                taskViewTaskController.lambda$surfaceDestroyed$8();
                break;
            case 5:
                taskViewTaskController.lambda$notifyInitialized$9();
                break;
            default:
                taskViewTaskController.lambda$performRelease$1();
                break;
        }
    }
}
