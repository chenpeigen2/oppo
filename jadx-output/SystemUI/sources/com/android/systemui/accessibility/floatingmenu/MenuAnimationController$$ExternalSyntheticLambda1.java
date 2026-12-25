package com.android.systemui.accessibility.floatingmenu;

import android.graphics.PointF;
import androidx.dynamicanimation.animation.DynamicAnimation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class MenuAnimationController$$ExternalSyntheticLambda1 implements DynamicAnimation.OnAnimationEndListener {
    public /* synthetic */ MenuAnimationController f$0;
    public /* synthetic */ float f$1;
    public /* synthetic */ boolean f$2;

    @Override // androidx.dynamicanimation.animation.DynamicAnimation.OnAnimationEndListener
    public final void onAnimationEnd(DynamicAnimation dynamicAnimation, boolean z, float f, float f2) {
        MenuAnimationController menuAnimationController = this.f$0;
        float f3 = this.f$1;
        boolean z2 = this.f$2;
        MenuView menuView = menuAnimationController.mMenuView;
        if (z || f != f3 || menuAnimationController.mPositionAnimations.values().stream().anyMatch(new MenuAnimationController$$ExternalSyntheticLambda5())) {
            return;
        }
        PointF pointF = new PointF(menuView.getTranslationX(), menuView.getTranslationY());
        menuView.mBoundsInParent.offsetTo((int) pointF.x, (int) pointF.y);
        menuAnimationController.constrainPositionAndUpdate(pointF, z2);
        Runnable runnable = menuAnimationController.mSpringAnimationsEndAction;
        if (runnable != null) {
            runnable.run();
        }
    }
}
