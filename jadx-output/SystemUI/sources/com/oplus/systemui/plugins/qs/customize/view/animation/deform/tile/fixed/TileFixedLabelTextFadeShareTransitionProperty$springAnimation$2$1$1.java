package com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile.fixed;

import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class TileFixedLabelTextFadeShareTransitionProperty$springAnimation$2$1$1 implements COUIDynamicAnimation.OnAnimationUpdateListener {
    public /* synthetic */ TileFixedLabelTextFadeShareTransitionProperty this$0;

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationUpdateListener
    public final void onAnimationUpdate(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
        TileFixedLabelTextFadeShareTransitionProperty tileFixedLabelTextFadeShareTransitionProperty = this.this$0;
        tileFixedLabelTextFadeShareTransitionProperty.springAnimParam.setValue(f);
        tileFixedLabelTextFadeShareTransitionProperty.springAnimParam.setVelocity(f2);
        tileFixedLabelTextFadeShareTransitionProperty.setValue(Float.valueOf(f));
    }
}
