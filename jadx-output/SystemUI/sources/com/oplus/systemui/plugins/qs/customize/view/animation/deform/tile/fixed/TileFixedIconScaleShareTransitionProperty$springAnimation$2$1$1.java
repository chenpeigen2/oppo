package com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile.fixed;

import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile.fixed.TileFixedIconScaleShareTransitionProperty;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class TileFixedIconScaleShareTransitionProperty$springAnimation$2$1$1 implements COUIDynamicAnimation.OnAnimationUpdateListener {
    public /* synthetic */ TileFixedIconScaleShareTransitionProperty this$0;

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationUpdateListener
    public final void onAnimationUpdate(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
        TileFixedIconScaleShareTransitionProperty tileFixedIconScaleShareTransitionProperty = this.this$0;
        TileFixedIconScaleShareTransitionProperty.Companion companion = TileFixedIconScaleShareTransitionProperty.Companion;
        tileFixedIconScaleShareTransitionProperty.calculateTempRect(f);
        tileFixedIconScaleShareTransitionProperty.springAnimParam.setValue(f);
        tileFixedIconScaleShareTransitionProperty.springAnimParam.setVelocity(f2);
        tileFixedIconScaleShareTransitionProperty.curRect.set(tileFixedIconScaleShareTransitionProperty.tmpRect);
        tileFixedIconScaleShareTransitionProperty.setValue(tileFixedIconScaleShareTransitionProperty.tmpRect);
    }
}
