package com.google.android.material.appbar;

import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class COUICollapsingToolbarLayout$$ExternalSyntheticLambda2 implements COUIDynamicAnimation.OnAnimationEndListener {
    public /* synthetic */ COUICollapsingToolbarLayout f$0;

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
    public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
        this.f$0.lambda$initAlphaSpringAnimation$1(cOUIDynamicAnimation, z, f, f2);
    }
}
