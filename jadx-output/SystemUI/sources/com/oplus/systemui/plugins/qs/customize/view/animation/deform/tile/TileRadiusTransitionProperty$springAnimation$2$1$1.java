package com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile;

import android.util.MathUtils;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.oplus.systemui.plugins.qs.customize.view.tile.OplusQSResizeableTileView;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class TileRadiusTransitionProperty$springAnimation$2$1$1 implements COUIDynamicAnimation.OnAnimationUpdateListener {
    public /* synthetic */ OplusQSResizeableTileView $targetView;
    public /* synthetic */ TileRadiusTransitionProperty this$0;

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationUpdateListener
    public final void onAnimationUpdate(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
        TileRadiusTransitionProperty tileRadiusTransitionProperty = this.this$0;
        if (Intrinsics.areEqual(tileRadiusTransitionProperty.startSpanSize, tileRadiusTransitionProperty.endSpanSize) || tileRadiusTransitionProperty.startRadiusParam.getRadius() == 0.0f || tileRadiusTransitionProperty.endRadiusParam.getRadius() == 0.0f) {
            return;
        }
        tileRadiusTransitionProperty.springAnimParam.setValue(f);
        tileRadiusTransitionProperty.springAnimParam.setVelocity(f2);
        tileRadiusTransitionProperty.curRadiusParam.setSmoothRadius(MathUtils.lerp(tileRadiusTransitionProperty.startRadiusParam.getSmoothRadius(), tileRadiusTransitionProperty.endRadiusParam.getSmoothRadius(), f));
        tileRadiusTransitionProperty.curRadiusParam.setRadius(MathUtils.lerp(tileRadiusTransitionProperty.startRadiusParam.getRadius(), tileRadiusTransitionProperty.endRadiusParam.getRadius(), f));
        this.$targetView.setDeformPathProvider(tileRadiusTransitionProperty.curRadiusParam);
    }
}
