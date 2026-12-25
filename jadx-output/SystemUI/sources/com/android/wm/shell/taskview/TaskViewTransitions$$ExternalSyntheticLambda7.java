package com.android.wm.shell.taskview;

import android.graphics.Rect;
import android.os.Binder;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class TaskViewTransitions$$ExternalSyntheticLambda7 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ TaskViewTransitions f$0;
    public /* synthetic */ TaskViewTaskController f$1;
    public /* synthetic */ Object f$2;

    public /* synthetic */ TaskViewTransitions$$ExternalSyntheticLambda7(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                this.f$0.lambda$setTaskBounds$6(this.f$1, (Rect) this.f$2);
                break;
            default:
                this.f$0.lambda$prepareActivityOptions$1((Binder) this.f$2, this.f$1);
                break;
        }
    }
}
