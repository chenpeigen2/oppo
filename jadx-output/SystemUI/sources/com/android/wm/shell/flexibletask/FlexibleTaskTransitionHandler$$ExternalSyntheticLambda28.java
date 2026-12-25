package com.android.wm.shell.flexibletask;

import com.android.wm.shell.flexibletask.FlexibleTaskTransitionHandler;
import com.oplus.flexibletask.animation.MultiSpringAnimation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class FlexibleTaskTransitionHandler$$ExternalSyntheticLambda28 implements MultiSpringAnimation.OnMultiAnimationUpdateListener {
    public /* synthetic */ FlexibleTaskTransitionHandler f$0;
    public /* synthetic */ FlexibleTaskTransitionHandler.ReverseAnimationSession f$1;

    @Override // com.oplus.flexibletask.animation.MultiSpringAnimation.OnMultiAnimationUpdateListener
    public final void onAnimationUpdate(MultiSpringAnimation multiSpringAnimation) {
        this.f$0.lambda$setupReverseSessionAnimationListeners$23(this.f$1, multiSpringAnimation);
    }
}
