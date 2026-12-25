package com.android.wm.shell.splitscreen;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class SplitScreenTransitions$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SplitScreenTransitions f$0;

    public /* synthetic */ SplitScreenTransitions$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        SplitScreenTransitions splitScreenTransitions = this.f$0;
        switch (i) {
            case 0:
                splitScreenTransitions.lambda$startEnterTransition$4();
                break;
            case 1:
                splitScreenTransitions.lambda$playDragDismissAnimation$0();
                break;
            default:
                splitScreenTransitions.lambda$playResizeAnimation$2();
                break;
        }
    }
}
