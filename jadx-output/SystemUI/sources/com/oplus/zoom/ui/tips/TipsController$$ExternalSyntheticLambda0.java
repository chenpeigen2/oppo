package com.oplus.zoom.ui.tips;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class TipsController$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ TipsController f$0;

    public /* synthetic */ TipsController$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        TipsController tipsController = this.f$0;
        switch (i) {
            case 0:
                tipsController.lambda$updateUiStyle$6();
                break;
            default:
                tipsController.lambda$dismissSnackBar$7();
                break;
        }
    }
}
