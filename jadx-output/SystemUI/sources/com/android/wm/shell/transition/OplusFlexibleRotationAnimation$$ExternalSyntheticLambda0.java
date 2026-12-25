package com.android.wm.shell.transition;

import com.oplus.flexibletask.animation.MultiSpringAnimation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class OplusFlexibleRotationAnimation$$ExternalSyntheticLambda0 implements MultiSpringAnimation.OnMultiAnimationEndListener {
    public /* synthetic */ OplusFlexibleRotationAnimation f$0;
    public /* synthetic */ MultiSpringAnimation.OnMultiAnimationUpdateListener f$1;
    public /* synthetic */ Runnable f$2;

    @Override // com.oplus.flexibletask.animation.MultiSpringAnimation.OnMultiAnimationEndListener
    public final void onAnimationEnd(MultiSpringAnimation multiSpringAnimation, boolean z) {
        this.f$0.lambda$startFlexibleRotationMultiSpringAnimation$1(this.f$1, this.f$2, multiSpringAnimation, z);
    }
}
