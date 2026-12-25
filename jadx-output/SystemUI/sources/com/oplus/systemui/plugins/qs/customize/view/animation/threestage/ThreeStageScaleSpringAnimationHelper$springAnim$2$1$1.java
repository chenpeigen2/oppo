package com.oplus.systemui.plugins.qs.customize.view.animation.threestage;

import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ThreeStageScaleSpringAnimationHelper$springAnim$2$1$1 implements COUIDynamicAnimation.OnAnimationUpdateListener {
    public /* synthetic */ ThreeStageScaleSpringAnimationHelper this$0;

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationUpdateListener
    public final void onAnimationUpdate(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
        ThreeStageScaleSpringAnimationHelper threeStageScaleSpringAnimationHelper = this.this$0;
        threeStageScaleSpringAnimationHelper.iconView.setScaleX(f);
        threeStageScaleSpringAnimationHelper.iconView.setScaleY(f);
        threeStageScaleSpringAnimationHelper.lottieView.setScaleX(f);
        threeStageScaleSpringAnimationHelper.lottieView.setScaleY(f);
    }
}
