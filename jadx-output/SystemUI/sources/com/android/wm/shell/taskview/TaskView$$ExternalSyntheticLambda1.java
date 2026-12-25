package com.android.wm.shell.taskview;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class TaskView$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ TaskView f$0;
    public /* synthetic */ int f$1;

    public /* synthetic */ TaskView$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                this.f$0.lambda$setResizeBgColor$2(this.f$1);
                break;
            default:
                this.f$0.lambda$onTaskInfoChanged$0(this.f$1);
                break;
        }
    }
}
