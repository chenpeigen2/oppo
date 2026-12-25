package com.oplus.systemui.navigationbar.gesture.sidegesture.view.animcalculator;

import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.oplus.systemui.navigationbar.gesture.sidegesture.view.SideGestureNavView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class BaseBezierCalculator$startCancelAnimation$1$3 implements COUIDynamicAnimation.OnAnimationEndListener {
    public /* synthetic */ BaseBezierCalculator this$0;

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
    public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
        SideGestureNavView sideGestureNavView = (SideGestureNavView) this.this$0.getCallback();
        sideGestureNavView.exitAnimProcessing = false;
        if (sideGestureNavView.hasDownEvent || sideGestureNavView.getVisibility() == 8) {
            return;
        }
        sideGestureNavView.resetState();
    }
}
