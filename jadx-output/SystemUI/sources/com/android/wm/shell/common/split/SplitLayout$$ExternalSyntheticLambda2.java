package com.android.wm.shell.common.split;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class SplitLayout$$ExternalSyntheticLambda2 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SplitLayout f$0;

    public /* synthetic */ SplitLayout$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        SplitLayout splitLayout = this.f$0;
        switch (i) {
            case 0:
                splitLayout.lambda$snapToTarget$3();
                break;
            default:
                splitLayout.lambda$snapToTarget$4();
                break;
        }
    }
}
