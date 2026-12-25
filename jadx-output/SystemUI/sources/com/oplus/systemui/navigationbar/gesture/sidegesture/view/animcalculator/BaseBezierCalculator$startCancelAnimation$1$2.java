package com.oplus.systemui.navigationbar.gesture.sidegesture.view.animcalculator;

import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class BaseBezierCalculator$startCancelAnimation$1$2 implements COUIDynamicAnimation.OnAnimationUpdateListener {
    public /* synthetic */ BaseBezierCalculator this$0;

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationUpdateListener
    public final void onAnimationUpdate(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
        BaseBezierCalculator baseBezierCalculator = this.this$0;
        baseBezierCalculator.getCurrentPoint().x = f;
        baseBezierCalculator.updateView();
    }
}
