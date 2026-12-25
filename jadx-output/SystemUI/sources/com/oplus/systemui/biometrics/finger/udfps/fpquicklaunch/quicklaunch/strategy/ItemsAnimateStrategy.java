package com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.strategy;

import android.view.View;
import android.view.ViewPropertyAnimator;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.helper.AnimatorHelper;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ItemsAnimateStrategy implements IAnimateStrategy {
    @Override // com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.strategy.IAnimateStrategy
    public void animateAfterChosen(View view) {
        view.animate().cancel();
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        AnimatorHelper animatorHelper = AnimatorHelper.INSTANCE;
        viewPropertyAnimatorAnimate.scaleX(animatorHelper.getQL_ITEM_OPEN_APP_ANIM_SCALE()).scaleY(animatorHelper.getQL_ITEM_OPEN_APP_ANIM_SCALE()).alpha(0.0f).setDuration(animatorHelper.getQL_ITEM_OPEN_APP_SELECT_ANIM_DURATION()).setInterpolator(animatorHelper.getIMAGE_VIEW_OPENED_ANIM_INTERPOLATOR()).start();
    }

    @Override // com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.strategy.IAnimateStrategy
    public void animateAfterOtherChosen(View view) {
        view.animate().cancel();
        ViewPropertyAnimator viewPropertyAnimatorAlpha = view.animate().alpha(0.0f);
        AnimatorHelper animatorHelper = AnimatorHelper.INSTANCE;
        viewPropertyAnimatorAlpha.setDuration(animatorHelper.getQL_ITEM_OPEN_APP_UNSELECT_ANIM_DURATION()).setInterpolator(animatorHelper.getIMAGE_VIEW_OPENED_ANIM_INTERPOLATOR()).start();
    }

    @Override // com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.strategy.IAnimateStrategy
    public void animateChosen(View view) {
        view.animate().cancel();
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        AnimatorHelper animatorHelper = AnimatorHelper.INSTANCE;
        viewPropertyAnimatorAnimate.scaleX(animatorHelper.getQL_ITEM_OPTIONAL_ANIM_SCALE()).scaleY(animatorHelper.getQL_ITEM_OPTIONAL_ANIM_SCALE()).alpha(1.0f).setDuration(animatorHelper.getQL_ITEM_OPTIONAL_ANIM_DURATION()).setInterpolator(animatorHelper.getIMAGE_VIEW_OPTIONAL_ANIM_INTERPOLATOR()).start();
    }

    @Override // com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.strategy.IAnimateStrategy
    public void animateFadeIn(View view) {
        view.animate().cancel();
        view.setAlpha(0.0f);
        ViewPropertyAnimator viewPropertyAnimatorAlpha = view.animate().alpha(1.0f);
        AnimatorHelper animatorHelper = AnimatorHelper.INSTANCE;
        viewPropertyAnimatorAlpha.setDuration(animatorHelper.getQL_ITEM_ENTER_ANIM_DURATION()).setInterpolator(animatorHelper.getIMAGE_VIEW_ENTER_ANIM_INTERPOLATOR()).start();
    }

    @Override // com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.strategy.IAnimateStrategy
    public void animateFadeOut(View view) {
        view.animate().cancel();
        ViewPropertyAnimator viewPropertyAnimatorAlpha = view.animate().alpha(0.0f);
        AnimatorHelper animatorHelper = AnimatorHelper.INSTANCE;
        viewPropertyAnimatorAlpha.setDuration(animatorHelper.getQL_ITEM_OPEN_APP_UNSELECT_ANIM_DURATION()).setInterpolator(animatorHelper.getIMAGE_VIEW_OPENED_ANIM_INTERPOLATOR()).start();
    }

    @Override // com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.strategy.IAnimateStrategy
    public void animateNormal(View view) {
        view.animate().cancel();
        ViewPropertyAnimator viewPropertyAnimatorAlpha = view.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f);
        AnimatorHelper animatorHelper = AnimatorHelper.INSTANCE;
        viewPropertyAnimatorAlpha.setDuration(animatorHelper.getQL_ITEM_OPTIONAL_ANIM_DURATION()).setInterpolator(animatorHelper.getIMAGE_VIEW_OPTIONAL_ANIM_INTERPOLATOR()).start();
    }

    @Override // com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.strategy.IAnimateStrategy
    public void animateOtherChosen(View view) {
        view.animate().cancel();
        ViewPropertyAnimator viewPropertyAnimatorScaleY = view.animate().scaleX(1.0f).scaleY(1.0f);
        AnimatorHelper animatorHelper = AnimatorHelper.INSTANCE;
        viewPropertyAnimatorScaleY.alpha(animatorHelper.getQL_ITEM_OPTIONAL_ANIM_MIN_ALPHA()).setDuration(animatorHelper.getQL_ITEM_OPTIONAL_ANIM_DURATION()).setInterpolator(animatorHelper.getIMAGE_VIEW_OPTIONAL_ANIM_INTERPOLATOR()).start();
    }
}
