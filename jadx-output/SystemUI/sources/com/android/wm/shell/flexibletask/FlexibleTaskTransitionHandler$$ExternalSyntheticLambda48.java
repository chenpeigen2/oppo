package com.android.wm.shell.flexibletask;

import android.view.SurfaceControl;
import com.android.wm.shell.flexibletask.FlexibleTaskTransitionHandler;
import com.oplus.flexibletask.animation.MultiSpringAnimation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class FlexibleTaskTransitionHandler$$ExternalSyntheticLambda48 implements MultiSpringAnimation.OnMultiAnimationUpdateListener {
    public /* synthetic */ FlexibleTaskTransitionHandler f$0;
    public /* synthetic */ FlexibleTaskTransitionHandler.FullscreenToFreeformAnimationConfig f$1;
    public /* synthetic */ SurfaceControl.Transaction f$2;

    @Override // com.oplus.flexibletask.animation.MultiSpringAnimation.OnMultiAnimationUpdateListener
    public final void onAnimationUpdate(MultiSpringAnimation multiSpringAnimation) {
        this.f$0.lambda$setupFullscreenToFreeformAnimationListenersLegacy$40(this.f$1, this.f$2, multiSpringAnimation);
    }
}
