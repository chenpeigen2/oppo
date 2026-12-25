package com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.strategy;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.ImageView;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.helper.AnimatorHelper;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.view.QuickLaunchEditView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class EditViewAnimateStrategy implements IAnimateStrategy {
    @Override // com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.strategy.IAnimateStrategy
    public void animateAfterChosen(View view) {
        QuickLaunchEditView quickLaunchEditView = (QuickLaunchEditView) view;
        ImageView iconView = quickLaunchEditView.getIconView();
        if (iconView != null) {
            iconView.animate().cancel();
            iconView.animate().alpha(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(167L).setInterpolator(AnimatorHelper.INSTANCE.getQL_EDIT_REGION_OPENED_ANIM_INTERPOLATOR()).start();
        }
        ImageView circleView = quickLaunchEditView.getCircleView();
        if (circleView != null) {
            circleView.animate().cancel();
            circleView.animate().alpha(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(167L).setInterpolator(AnimatorHelper.INSTANCE.getQL_EDIT_REGION_OPENED_ANIM_INTERPOLATOR()).start();
        }
    }

    @Override // com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.strategy.IAnimateStrategy
    public void animateAfterOtherChosen(View view) {
        QuickLaunchEditView quickLaunchEditView = (QuickLaunchEditView) view;
        ImageView iconView = quickLaunchEditView.getIconView();
        if (iconView != null) {
            iconView.animate().cancel();
            iconView.animate().alpha(0.0f).setDuration(167L).setInterpolator(AnimatorHelper.INSTANCE.getIMAGE_VIEW_OPENED_ANIM_INTERPOLATOR()).start();
        }
        ImageView circleView = quickLaunchEditView.getCircleView();
        if (circleView != null) {
            circleView.animate().cancel();
            circleView.animate().alpha(0.0f).setDuration(167L).setInterpolator(AnimatorHelper.INSTANCE.getIMAGE_VIEW_OPENED_ANIM_INTERPOLATOR()).start();
        }
    }

    @Override // com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.strategy.IAnimateStrategy
    public void animateChosen(View view) {
        QuickLaunchEditView quickLaunchEditView = (QuickLaunchEditView) view;
        ImageView iconView = quickLaunchEditView.getIconView();
        if (iconView != null) {
            iconView.animate().cancel();
            iconView.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).setInterpolator(AnimatorHelper.INSTANCE.getQL_EDIT_REGION_FADE_IN_ANIM_INTERPOLATOR()).start();
        }
        ImageView circleView = quickLaunchEditView.getCircleView();
        if (circleView != null) {
            circleView.animate().cancel();
            circleView.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).setInterpolator(AnimatorHelper.INSTANCE.getQL_EDIT_REGION_FADE_IN_ANIM_INTERPOLATOR()).start();
        }
    }

    @Override // com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.strategy.IAnimateStrategy
    public void animateFadeIn(View view) {
        QuickLaunchEditView quickLaunchEditView = (QuickLaunchEditView) view;
        ImageView iconView = quickLaunchEditView.getIconView();
        if (iconView != null) {
            iconView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_ATOP));
            iconView.animate().cancel();
            iconView.setAlpha(0.0f);
            iconView.animate().alpha(0.8f).setDuration(417L).setInterpolator(AnimatorHelper.INSTANCE.getQL_EDIT_REGION_FADE_IN_ANIM_INTERPOLATOR()).start();
        }
        ImageView circleView = quickLaunchEditView.getCircleView();
        if (circleView != null) {
            circleView.animate().cancel();
            circleView.setAlpha(0.0f);
            circleView.animate().alpha(0.2f).setDuration(417L).setInterpolator(AnimatorHelper.INSTANCE.getQL_EDIT_REGION_FADE_IN_ANIM_INTERPOLATOR()).start();
        }
    }

    @Override // com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.strategy.IAnimateStrategy
    public void animateFadeOut(View view) {
        QuickLaunchEditView quickLaunchEditView = (QuickLaunchEditView) view;
        ImageView iconView = quickLaunchEditView.getIconView();
        if (iconView != null) {
            iconView.animate().cancel();
            iconView.animate().alpha(0.0f).scaleX(0.0f).scaleY(0.0f).setDuration(167L).setInterpolator(AnimatorHelper.INSTANCE.getIMAGE_VIEW_OPENED_ANIM_INTERPOLATOR()).start();
        }
        ImageView circleView = quickLaunchEditView.getCircleView();
        if (circleView != null) {
            circleView.animate().cancel();
            circleView.animate().alpha(0.0f).scaleX(0.0f).scaleY(0.0f).setDuration(167L).setInterpolator(AnimatorHelper.INSTANCE.getIMAGE_VIEW_OPENED_ANIM_INTERPOLATOR()).start();
        }
    }

    @Override // com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.strategy.IAnimateStrategy
    public void animateNormal(View view) {
    }

    @Override // com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.strategy.IAnimateStrategy
    public void animateOtherChosen(View view) {
    }
}
