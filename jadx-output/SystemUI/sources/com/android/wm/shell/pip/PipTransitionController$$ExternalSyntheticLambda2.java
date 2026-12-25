package com.android.wm.shell.pip;

import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class PipTransitionController$$ExternalSyntheticLambda2 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Map.Entry f$0;
    public /* synthetic */ int f$1;

    public /* synthetic */ PipTransitionController$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                PipTransitionController.lambda$sendOnPipTransitionFinished$1(this.f$0, this.f$1);
                break;
            default:
                PipTransitionController.lambda$sendOnPipTransitionCancelled$2(this.f$0, this.f$1);
                break;
        }
    }
}
