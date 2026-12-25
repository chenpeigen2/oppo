package com.android.wm.shell.taskview;

import android.window.WindowContainerTransaction;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class TaskViewTransitions$$ExternalSyntheticLambda4 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ TaskViewTransitions f$0;
    public /* synthetic */ WindowContainerTransaction f$1;
    public /* synthetic */ TaskViewTaskController f$2;

    public /* synthetic */ TaskViewTransitions$$ExternalSyntheticLambda4(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                this.f$0.lambda$removeTaskView$4(this.f$1, this.f$2);
                break;
            default:
                this.f$0.lambda$moveTaskViewToFullscreen$5(this.f$1, this.f$2);
                break;
        }
    }
}
