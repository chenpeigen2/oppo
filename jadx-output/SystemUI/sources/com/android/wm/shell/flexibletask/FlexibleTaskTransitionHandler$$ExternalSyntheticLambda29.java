package com.android.wm.shell.flexibletask;

import com.android.wm.shell.flexibletask.FlexibleTaskTransitionHandler;
import com.oplus.flexibletask.animation.MultiSpringAnimation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class FlexibleTaskTransitionHandler$$ExternalSyntheticLambda29 implements MultiSpringAnimation.OnMultiAnimationStartListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ FlexibleTaskTransitionHandler f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ FlexibleTaskTransitionHandler$$ExternalSyntheticLambda29(int i) {
        this.$r8$classId = i;
    }

    @Override // com.oplus.flexibletask.animation.MultiSpringAnimation.OnMultiAnimationStartListener
    public final void onAnimationStart(MultiSpringAnimation multiSpringAnimation) {
        switch (this.$r8$classId) {
            case 0:
                this.f$0.lambda$setupReverseSessionAnimationListeners$24((FlexibleTaskTransitionHandler.ReverseAnimationSession) this.f$1, multiSpringAnimation);
                break;
            default:
                this.f$0.lambda$setupAnimationLifecycleListeners$36((FlexibleTaskTransitionHandler.MaximizedAnimationConfig) this.f$1, multiSpringAnimation);
                break;
        }
    }
}
