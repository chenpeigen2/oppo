package com.android.wm.shell.back;

import com.android.wm.shell.back.BackAnimationController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class BackAnimationController$3$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ BackAnimationController$3$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalAccessException, NoSuchFieldException, IllegalArgumentException {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                ((BackAnimationController.AnonymousClass3) obj).lambda$onAnimationCancelled$1();
                break;
            default:
                ((BackAnimationController.BackTransitionHandler) obj).lambda$mergeAnimation$0();
                break;
        }
    }
}
