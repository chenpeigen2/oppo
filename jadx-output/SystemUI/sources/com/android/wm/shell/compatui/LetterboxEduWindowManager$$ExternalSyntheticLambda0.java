package com.android.wm.shell.compatui;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class LetterboxEduWindowManager$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ LetterboxEduWindowManager f$0;

    public /* synthetic */ LetterboxEduWindowManager$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        LetterboxEduWindowManager letterboxEduWindowManager = this.f$0;
        switch (i) {
            case 0:
                letterboxEduWindowManager.startEnterAnimation();
                break;
            case 1:
                letterboxEduWindowManager.lambda$onDismiss$0();
                break;
            case 2:
                letterboxEduWindowManager.onDialogEnterAnimationEnded();
                break;
            default:
                letterboxEduWindowManager.onDismiss();
                break;
        }
    }
}
