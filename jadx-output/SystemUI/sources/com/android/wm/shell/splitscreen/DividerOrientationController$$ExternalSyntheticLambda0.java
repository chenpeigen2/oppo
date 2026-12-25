package com.android.wm.shell.splitscreen;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class DividerOrientationController$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ DividerOrientationController f$0;

    public /* synthetic */ DividerOrientationController$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        DividerOrientationController dividerOrientationController = this.f$0;
        switch (i) {
            case 0:
                dividerOrientationController.lambda$onStageTopActivityChanged$0();
                break;
            default:
                dividerOrientationController.lambda$toggleDividerOrientation$2();
                break;
        }
    }
}
