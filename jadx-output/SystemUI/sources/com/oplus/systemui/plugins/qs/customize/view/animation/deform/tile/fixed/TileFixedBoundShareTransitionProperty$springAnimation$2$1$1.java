package com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile.fixed;

import android.graphics.Rect;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.oplus.systemui.plugins.qs.customize.view.animation.deform.BaseDeformationAnimationController;
import kotlin.math.MathKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class TileFixedBoundShareTransitionProperty$springAnimation$2$1$1 implements COUIDynamicAnimation.OnAnimationUpdateListener {
    public /* synthetic */ TileFixedBoundShareTransitionProperty this$0;

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationUpdateListener
    public final void onAnimationUpdate(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
        BaseDeformationAnimationController.OnAnimateListener onAnimateListener;
        TileFixedBoundShareTransitionProperty tileFixedBoundShareTransitionProperty = this.this$0;
        tileFixedBoundShareTransitionProperty.springAnimParam.setValue(f);
        tileFixedBoundShareTransitionProperty.springAnimParam.setVelocity(f2);
        int iWidth = tileFixedBoundShareTransitionProperty.tmpRect.width();
        int iHeight = tileFixedBoundShareTransitionProperty.tmpRect.height();
        Rect rect = tileFixedBoundShareTransitionProperty.tmpRect;
        rect.left = MathKt.roundToInt(((tileFixedBoundShareTransitionProperty.endRect.left - tileFixedBoundShareTransitionProperty.startRect.left) * f) + tileFixedBoundShareTransitionProperty.startRect.left);
        rect.top = MathKt.roundToInt(((tileFixedBoundShareTransitionProperty.endRect.top - tileFixedBoundShareTransitionProperty.startRect.top) * f) + tileFixedBoundShareTransitionProperty.startRect.top);
        rect.right = MathKt.roundToInt(((tileFixedBoundShareTransitionProperty.endRect.right - tileFixedBoundShareTransitionProperty.startRect.right) * f) + tileFixedBoundShareTransitionProperty.startRect.right);
        rect.bottom = MathKt.roundToInt(((tileFixedBoundShareTransitionProperty.endRect.bottom - tileFixedBoundShareTransitionProperty.startRect.bottom) * f) + tileFixedBoundShareTransitionProperty.startRect.bottom);
        tileFixedBoundShareTransitionProperty.setValue(tileFixedBoundShareTransitionProperty.tmpRect);
        if ((iWidth == tileFixedBoundShareTransitionProperty.tmpRect.width() && iHeight == tileFixedBoundShareTransitionProperty.tmpRect.height()) || (onAnimateListener = tileFixedBoundShareTransitionProperty.getOnAnimateListener()) == null) {
            return;
        }
        onAnimateListener.onViewHostBoundChanged();
    }
}
