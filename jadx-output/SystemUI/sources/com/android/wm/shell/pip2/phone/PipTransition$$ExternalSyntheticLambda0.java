package com.android.wm.shell.pip2.phone;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class PipTransition$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ PipTransition f$0;

    public /* synthetic */ PipTransition$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        PipTransition pipTransition = this.f$0;
        switch (i) {
            case 0:
                pipTransition.lambda$new$0();
                break;
            default:
                pipTransition.lambda$startRemoveAnimation$8();
                break;
        }
    }
}
