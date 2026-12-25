package com.oplus.systemui.media.output;

import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusMediaOutputItemBgAnimator$seekBarSpringAnimator$2$1$3 implements COUIDynamicAnimation.OnAnimationEndListener {
    public /* synthetic */ OplusMediaOutputItemBgAnimator this$0;

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
    public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
        OplusMediaOutputItemBgAnimator oplusMediaOutputItemBgAnimator = this.this$0;
        oplusMediaOutputItemBgAnimator.seekBar.setVisibility(oplusMediaOutputItemBgAnimator.getAnimationHolder().getSeekBarVisible() ? 0 : 8);
    }
}
