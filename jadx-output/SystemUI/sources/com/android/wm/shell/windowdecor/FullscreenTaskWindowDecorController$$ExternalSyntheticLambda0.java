package com.android.wm.shell.windowdecor;

import com.android.wm.shell.windowdecor.FullscreenTaskWindowDecorController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class FullscreenTaskWindowDecorController$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ FullscreenTaskWindowDecorController$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                ((FullscreenTaskWindowDecorController) obj).setWindowDecorsForceHiddenIfNeed();
                break;
            case 1:
                ((FullscreenTaskWindowDecorController) obj).lambda$new$0();
                break;
            case 2:
                ((FullscreenTaskWindowDecorController) obj).lambda$new$1();
                break;
            case 3:
                ((FullscreenTaskWindowDecorController) obj).onInit();
                break;
            default:
                ((FullscreenTaskWindowDecorController.AnonymousClass1) obj).lambda$onLockTaskModeChanged$0();
                break;
        }
    }
}
