package com.android.wm.shell.pip2.tv;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class TvPipController$$ExternalSyntheticLambda2 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ TvPipController f$0;

    public /* synthetic */ TvPipController$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        TvPipController tvPipController = this.f$0;
        switch (i) {
            case 0:
                tvPipController.onInit();
                break;
            default:
                tvPipController.lambda$customClosePip$1();
                break;
        }
    }
}
