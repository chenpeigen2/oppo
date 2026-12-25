package com.android.wm.shell.splitscreen;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class SplitScreenController$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SplitScreenController f$0;

    public /* synthetic */ SplitScreenController$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        SplitScreenController splitScreenController = this.f$0;
        switch (i) {
            case 0:
                splitScreenController.onInit();
                break;
            case 1:
                splitScreenController.onStartedWakingUp();
                break;
            case 2:
                splitScreenController.onStartedGoingToSleep();
                break;
            default:
                splitScreenController.goToFullscreenFromSplit();
                break;
        }
    }
}
