package com.android.wm.shell.flexibletask;

import com.oplus.flexibletask.animation.MultiSpringAnimation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class FlexibleTaskTransitionHandler$$ExternalSyntheticLambda9 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MultiSpringAnimation f$0;

    public /* synthetic */ FlexibleTaskTransitionHandler$$ExternalSyntheticLambda9(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        MultiSpringAnimation multiSpringAnimation = this.f$0;
        switch (i) {
            case 0:
                multiSpringAnimation.skipToEnd();
                break;
            case 1:
                multiSpringAnimation.start();
                break;
            default:
                multiSpringAnimation.cancel();
                break;
        }
    }
}
