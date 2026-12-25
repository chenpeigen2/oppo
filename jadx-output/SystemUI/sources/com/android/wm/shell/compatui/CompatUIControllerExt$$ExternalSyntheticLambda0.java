package com.android.wm.shell.compatui;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class CompatUIControllerExt$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ CompatUIControllerExt f$0;

    public /* synthetic */ CompatUIControllerExt$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        CompatUIControllerExt compatUIControllerExt = this.f$0;
        switch (i) {
            case 0:
                compatUIControllerExt.lambda$new$0();
                break;
            default:
                compatUIControllerExt.lambda$new$1();
                break;
        }
    }
}
