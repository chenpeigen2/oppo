package com.android.wm.shell.pip;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class PipTaskOrganizer$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ PipTaskOrganizer f$0;

    public /* synthetic */ PipTaskOrganizer$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        PipTaskOrganizer pipTaskOrganizer = this.f$0;
        switch (i) {
            case 0:
                pipTaskOrganizer.onInit();
                break;
            default:
                pipTaskOrganizer.lambda$onInit$1();
                break;
        }
    }
}
