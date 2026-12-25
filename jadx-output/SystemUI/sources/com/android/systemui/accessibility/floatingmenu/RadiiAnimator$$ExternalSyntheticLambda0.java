package com.android.systemui.accessibility.floatingmenu;

import android.animation.ValueAnimator;
import com.android.systemui.accessibility.floatingmenu.MenuAnimationController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class RadiiAnimator$$ExternalSyntheticLambda0 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ RadiiAnimator f$0;
    public /* synthetic */ MenuAnimationController.AnonymousClass1 f$1;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        RadiiAnimator radiiAnimator = this.f$0;
        MenuAnimationController.AnonymousClass1 anonymousClass1 = this.f$1;
        anonymousClass1.this$0.mMenuView.setRadii(radiiAnimator.evaluate(valueAnimator.getAnimatedFraction()));
    }
}
