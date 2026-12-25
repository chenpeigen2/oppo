package com.android.wm.shell.splitscreen;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class StageCoordinatorExt$$ExternalSyntheticLambda2 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ StageCoordinatorExt f$0;

    public /* synthetic */ StageCoordinatorExt$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        StageCoordinatorExt stageCoordinatorExt = this.f$0;
        switch (i) {
            case 0:
                stageCoordinatorExt.exitSplitScreenForOneStageVisible();
                break;
            case 1:
                stageCoordinatorExt.resetOrientation();
                break;
            case 2:
                stageCoordinatorExt.resetEnterNormalType();
                break;
            default:
                stageCoordinatorExt.resetIsEnteringMinimized();
                break;
        }
    }
}
