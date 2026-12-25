package com.android.wm.shell.splitscreen.animation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class AnimationRunner$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ AnimationRunner f$0;

    public /* synthetic */ AnimationRunner$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        AnimationRunner animationRunner = this.f$0;
        switch (i) {
            case 0:
                animationRunner.lambda$cancel$0();
                break;
            case 1:
                animationRunner.lambda$start$3();
                break;
            default:
                animationRunner.lambda$skipToEnd$1();
                break;
        }
    }
}
