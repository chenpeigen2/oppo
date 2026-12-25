package com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile;

import androidx.core.animation.ArgbEvaluator;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class TileBackgroundShareTransitionProperty$springAnimation$2$1$1 implements COUIDynamicAnimation.OnAnimationUpdateListener {
    public /* synthetic */ TileBackgroundShareTransitionProperty this$0;

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationUpdateListener
    public final void onAnimationUpdate(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
        TileBackgroundShareTransitionProperty tileBackgroundShareTransitionProperty = this.this$0;
        tileBackgroundShareTransitionProperty.springAnimParam.setValue(f);
        tileBackgroundShareTransitionProperty.springAnimParam.setVelocity(f2);
        tileBackgroundShareTransitionProperty.setValue(Integer.valueOf(ArgbEvaluator.getInstance().evaluate(f, (Integer) 0, (Integer) 0).intValue()));
    }
}
