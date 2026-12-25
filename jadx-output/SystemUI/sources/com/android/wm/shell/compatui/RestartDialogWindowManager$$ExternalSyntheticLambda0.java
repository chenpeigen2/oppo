package com.android.wm.shell.compatui;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class RestartDialogWindowManager$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ RestartDialogWindowManager f$0;

    public /* synthetic */ RestartDialogWindowManager$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        RestartDialogWindowManager restartDialogWindowManager = this.f$0;
        switch (i) {
            case 0:
                restartDialogWindowManager.lambda$onDismiss$2();
                break;
            case 1:
                restartDialogWindowManager.onDialogEnterAnimationEnded();
                break;
            case 2:
                restartDialogWindowManager.startEnterAnimation();
                break;
            case 3:
                restartDialogWindowManager.onDismiss();
                break;
            default:
                restartDialogWindowManager.lambda$onDialogEnterAnimationEnded$0();
                break;
        }
    }
}
