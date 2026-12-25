package com.android.wm.shell.windowdecor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class WindowDecoration$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ WindowDecoration f$0;

    public /* synthetic */ WindowDecoration$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        WindowDecoration windowDecoration = this.f$0;
        switch (i) {
            case 0:
                windowDecoration.lambda$releaseViews$2();
                break;
            default:
                windowDecoration.lambda$obtainDisplayOrRegisterListener$1();
                break;
        }
    }
}
