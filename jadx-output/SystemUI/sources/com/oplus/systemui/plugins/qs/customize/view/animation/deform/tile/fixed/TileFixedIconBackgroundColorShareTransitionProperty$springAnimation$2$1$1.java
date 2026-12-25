package com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile.fixed;

import android.util.MathUtils;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class TileFixedIconBackgroundColorShareTransitionProperty$springAnimation$2$1$1 implements COUIDynamicAnimation.OnAnimationUpdateListener {
    public /* synthetic */ TileFixedIconBackgroundColorShareTransitionProperty this$0;

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationUpdateListener
    public final void onAnimationUpdate(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
        TileFixedIconBackgroundColorShareTransitionProperty tileFixedIconBackgroundColorShareTransitionProperty = this.this$0;
        tileFixedIconBackgroundColorShareTransitionProperty.springAnimParam.setValue(f);
        tileFixedIconBackgroundColorShareTransitionProperty.springAnimParam.setVelocity(f2);
        tileFixedIconBackgroundColorShareTransitionProperty.setValue(Integer.valueOf((int) MathUtils.lerp(tileFixedIconBackgroundColorShareTransitionProperty.startAlpha, tileFixedIconBackgroundColorShareTransitionProperty.endAlpha, f)));
    }
}
