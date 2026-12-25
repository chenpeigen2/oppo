package com.android.wm.shell.windowdecor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class FullscreenTaskIndicatorManager$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ FullscreenTaskIndicatorManager f$0;

    public /* synthetic */ FullscreenTaskIndicatorManager$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        FullscreenTaskIndicatorManager fullscreenTaskIndicatorManager = this.f$0;
        switch (i) {
            case 0:
                fullscreenTaskIndicatorManager.lambda$new$0();
                break;
            case 1:
                fullscreenTaskIndicatorManager.lambda$new$1();
                break;
            case 2:
                fullscreenTaskIndicatorManager.lambda$handleMotionEvent$4();
                break;
            default:
                fullscreenTaskIndicatorManager.lambda$handleMotionEvent$6();
                break;
        }
    }
}
