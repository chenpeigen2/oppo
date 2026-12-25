package com.android.wm.shell.flexibletask;

import com.android.wm.shell.flexibletask.FlexibleTaskTransitionHandler;
import com.oplus.flexibletask.animation.MultiSpringAnimation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class FlexibleTaskTransitionHandler$$ExternalSyntheticLambda30 implements MultiSpringAnimation.OnMultiAnimationLogicEndListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ FlexibleTaskTransitionHandler.BaseAnimationConfig f$0;
    public /* synthetic */ MultiSpringAnimation f$1;

    public /* synthetic */ FlexibleTaskTransitionHandler$$ExternalSyntheticLambda30(int i) {
        this.$r8$classId = i;
    }

    @Override // com.oplus.flexibletask.animation.MultiSpringAnimation.OnMultiAnimationLogicEndListener
    public final void onAnimationLogicEnd(MultiSpringAnimation multiSpringAnimation, boolean z) {
        switch (this.$r8$classId) {
            case 0:
                FlexibleTaskTransitionHandler.lambda$setupReverseSessionAnimationListeners$25(this.f$0, this.f$1, multiSpringAnimation, z);
                break;
            case 1:
                FlexibleTaskTransitionHandler.lambda$setupAnimationLifecycleListeners$37((FlexibleTaskTransitionHandler.MaximizedAnimationConfig) this.f$0, this.f$1, multiSpringAnimation, z);
                break;
            default:
                FlexibleTaskTransitionHandler.lambda$setupFullscreenToFreeformAnimationListenersLegacy$41((FlexibleTaskTransitionHandler.FullscreenToFreeformAnimationConfig) this.f$0, this.f$1, multiSpringAnimation, z);
                break;
        }
    }
}
