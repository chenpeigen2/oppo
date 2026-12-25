package com.android.systemui.screenshot;

import android.animation.ValueAnimator;
import android.util.MathUtils;
import com.android.systemui.screenshot.DraggableConstraintLayout;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class DraggableConstraintLayout$SwipeDismissHandler$$ExternalSyntheticLambda0 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ DraggableConstraintLayout.SwipeDismissHandler f$0;
    public /* synthetic */ float f$1;
    public /* synthetic */ float f$2;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        DraggableConstraintLayout.SwipeDismissHandler swipeDismissHandler = this.f$0;
        float f = this.f$1;
        swipeDismissHandler.mView.setTranslationX(MathUtils.lerp(f, this.f$2 + f, valueAnimator.getAnimatedFraction()));
        swipeDismissHandler.mView.setAlpha(1.0f - valueAnimator.getAnimatedFraction());
    }
}
