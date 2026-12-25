package com.oplus.zoom.transition;

import com.oplus.zoom.transition.ZoomTransitionManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class ZoomTransitionManager$ActiveTransition$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ZoomTransitionManager.ActiveTransition f$0;

    public /* synthetic */ ZoomTransitionManager$ActiveTransition$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        ZoomTransitionManager.ActiveTransition activeTransition = this.f$0;
        switch (i) {
            case 0:
                activeTransition.lambda$onAnimationEnd$1();
                break;
            default:
                activeTransition.lambda$cancel$0();
                break;
        }
    }
}
