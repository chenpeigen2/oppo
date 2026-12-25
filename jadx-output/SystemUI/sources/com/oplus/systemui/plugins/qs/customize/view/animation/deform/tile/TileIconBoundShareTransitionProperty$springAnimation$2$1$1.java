package com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile;

import android.graphics.Rect;
import android.view.View;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.oplus.systemui.qs.base.shareanimation.ViewOverlayManagerKt;
import kotlin.math.MathKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class TileIconBoundShareTransitionProperty$springAnimation$2$1$1 implements COUIDynamicAnimation.OnAnimationUpdateListener {
    public /* synthetic */ View $child;
    public /* synthetic */ TileIconBoundShareTransitionProperty this$0;

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationUpdateListener
    public final void onAnimationUpdate(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
        View view;
        TileIconBoundShareTransitionProperty tileIconBoundShareTransitionProperty = this.this$0;
        Rect rect = tileIconBoundShareTransitionProperty.tmpRect;
        rect.left = MathKt.roundToInt(((tileIconBoundShareTransitionProperty.endRect.left - tileIconBoundShareTransitionProperty.startRect.left) * f) + tileIconBoundShareTransitionProperty.startRect.left);
        rect.top = MathKt.roundToInt(((tileIconBoundShareTransitionProperty.endRect.top - tileIconBoundShareTransitionProperty.startRect.top) * f) + tileIconBoundShareTransitionProperty.startRect.top);
        rect.right = MathKt.roundToInt(((tileIconBoundShareTransitionProperty.endRect.right - tileIconBoundShareTransitionProperty.startRect.right) * f) + tileIconBoundShareTransitionProperty.startRect.right);
        rect.bottom = MathKt.roundToInt(((tileIconBoundShareTransitionProperty.endRect.bottom - tileIconBoundShareTransitionProperty.startRect.bottom) * f) + tileIconBoundShareTransitionProperty.startRect.bottom);
        tileIconBoundShareTransitionProperty.springAnimParam.setValue(f);
        tileIconBoundShareTransitionProperty.springAnimParam.setVelocity(f2);
        tileIconBoundShareTransitionProperty.curRect.set(tileIconBoundShareTransitionProperty.tmpRect);
        if (!tileIconBoundShareTransitionProperty.isNestedBoundShare && (view = this.$child) != null) {
            ViewOverlayManagerKt.minusBoundsDiff(view, tileIconBoundShareTransitionProperty.tmpRect);
        }
        tileIconBoundShareTransitionProperty.setValue(tileIconBoundShareTransitionProperty.tmpRect);
    }
}
