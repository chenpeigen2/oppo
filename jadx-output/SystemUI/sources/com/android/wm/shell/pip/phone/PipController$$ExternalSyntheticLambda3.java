package com.android.wm.shell.pip.phone;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class PipController$$ExternalSyntheticLambda3 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ PipController f$0;

    public /* synthetic */ PipController$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        PipController pipController = this.f$0;
        switch (i) {
            case 0:
                pipController.lambda$onInit$6();
                break;
            case 1:
                pipController.onKeepClearAreasChangedCallback();
                break;
            case 2:
                pipController.lambda$new$0();
                break;
            default:
                pipController.onInit();
                break;
        }
    }
}
