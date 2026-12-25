package com.oplus.systemui.navigationbar.gesture.sidegesture.view.animcalculator;

import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class RubberBandBezierCalculator$initAnim$1$2 implements COUIDynamicAnimation.OnAnimationUpdateListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ RubberBandBezierCalculator this$0;

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationUpdateListener
    public final void onAnimationUpdate(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
        switch (this.$r8$classId) {
            case 0:
                RubberBandBezierCalculator rubberBandBezierCalculator = this.this$0;
                rubberBandBezierCalculator.getCurrentPoint().y = f;
                rubberBandBezierCalculator.updateView();
                break;
            default:
                RubberBandBezierCalculator rubberBandBezierCalculator2 = this.this$0;
                rubberBandBezierCalculator2.getCurrentPoint().x = f;
                rubberBandBezierCalculator2.updateView();
                break;
        }
    }
}
