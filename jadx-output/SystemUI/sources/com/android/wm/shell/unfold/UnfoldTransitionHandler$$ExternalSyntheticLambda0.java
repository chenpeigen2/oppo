package com.android.wm.shell.unfold;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class UnfoldTransitionHandler$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ UnfoldTransitionHandler f$0;

    public /* synthetic */ UnfoldTransitionHandler$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        UnfoldTransitionHandler unfoldTransitionHandler = this.f$0;
        switch (i) {
            case 0:
                unfoldTransitionHandler.lambda$new$0();
                break;
            default:
                unfoldTransitionHandler.onInit();
                break;
        }
    }
}
