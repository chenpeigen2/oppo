package com.android.wm.shell.flexibletask;

import com.android.wm.shell.flexibletask.FlexibleTaskTransitionHandler;
import com.oplus.flexibletask.animation.MultiSpringAnimation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class FlexibleTaskTransitionHandler$$ExternalSyntheticLambda6 implements MultiSpringAnimation.OnMultiAnimationStartListener {
    public /* synthetic */ FlexibleTaskTransitionHandler.FullscreenToFreeformAnimationConfig f$0;

    @Override // com.oplus.flexibletask.animation.MultiSpringAnimation.OnMultiAnimationStartListener
    public final void onAnimationStart(MultiSpringAnimation multiSpringAnimation) {
        FlexibleTaskTransitionHandler.lambda$setupFullscreenToFreeformAnimationLifecycleListeners$44(this.f$0, multiSpringAnimation);
    }
}
