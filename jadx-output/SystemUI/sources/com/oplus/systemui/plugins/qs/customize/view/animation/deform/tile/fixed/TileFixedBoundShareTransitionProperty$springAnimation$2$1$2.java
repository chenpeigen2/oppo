package com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile.fixed;

import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.oplus.systemui.plugins.qs.customize.view.animation.deform.BaseDeformationAnimationController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class TileFixedBoundShareTransitionProperty$springAnimation$2$1$2 implements COUIDynamicAnimation.OnAnimationEndListener {
    public /* synthetic */ TileFixedBoundShareTransitionProperty this$0;

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
    public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
        BaseDeformationAnimationController.OnAnimateListener onAnimateListener;
        if (z || (onAnimateListener = this.this$0.getOnAnimateListener()) == null) {
            return;
        }
        onAnimateListener.onAnimationEnd(false);
    }
}
