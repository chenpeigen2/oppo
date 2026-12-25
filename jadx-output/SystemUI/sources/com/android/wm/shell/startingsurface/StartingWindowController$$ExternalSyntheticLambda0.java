package com.android.wm.shell.startingsurface;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class StartingWindowController$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ StartingWindowController f$0;
    public /* synthetic */ int f$1;

    public /* synthetic */ StartingWindowController$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                this.f$0.lambda$copySplashScreenView$3(this.f$1);
                break;
            case 1:
                this.f$0.lambda$onImeDrawnOnTask$5(this.f$1);
                break;
            default:
                this.f$0.lambda$onAppSplashScreenViewRemoved$4(this.f$1);
                break;
        }
    }
}
