package com.android.wm.shell.windowdecor;

import com.android.wm.shell.windowdecor.FullscreenTaskIndicatorManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class FullscreenTaskIndicatorManager$$ExternalSyntheticLambda2 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ FullscreenTaskIndicatorManager.SpringDragManager f$0;

    public /* synthetic */ FullscreenTaskIndicatorManager$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        FullscreenTaskIndicatorManager.SpringDragManager springDragManager = this.f$0;
        switch (i) {
            case 0:
                springDragManager.onAnimationFinished();
                break;
            case 1:
                springDragManager.lambda$initTaskMask$5();
                break;
            default:
                springDragManager.lambda$new$0();
                break;
        }
    }
}
