package com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile.threestage;

import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ThreeStageShareTransitionProperty$createSpringAnimation$1$2 implements COUIDynamicAnimation.OnAnimationUpdateListener {
    public /* synthetic */ ThreeStageShareTransitionProperty this$0;

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationUpdateListener
    public final void onAnimationUpdate(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
        ThreeStageShareTransitionProperty threeStageShareTransitionProperty = this.this$0;
        threeStageShareTransitionProperty.getSpringAnimParam().setValue(f);
        threeStageShareTransitionProperty.getSpringAnimParam().setVelocity(f2);
        threeStageShareTransitionProperty.onAnimateUpdate(f);
    }
}
