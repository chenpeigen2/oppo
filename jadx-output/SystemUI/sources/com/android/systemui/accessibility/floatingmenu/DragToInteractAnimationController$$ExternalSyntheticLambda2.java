package com.android.systemui.accessibility.floatingmenu;

import android.animation.ValueAnimator;
import com.android.wm.shell.shared.bubbles.DismissCircleView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class DragToInteractAnimationController$$ExternalSyntheticLambda2 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ DragToInteractAnimationController f$0;
    public /* synthetic */ DismissCircleView f$1;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        DragToInteractAnimationController dragToInteractAnimationController = this.f$0;
        DismissCircleView dismissCircleView = this.f$1;
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        float fMax = Math.max(fFloatValue, dragToInteractAnimationController.mSizePercent);
        dismissCircleView.setScaleX(fMax);
        dismissCircleView.setScaleY(fMax);
        dragToInteractAnimationController.mMenuView.setAlpha(Math.max(fFloatValue, 0.7f));
    }
}
