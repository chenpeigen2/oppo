package com.oplus.systemui.plugins.qs.customize.view.tile;

import android.animation.Animator;
import android.util.Log;
import android.widget.ImageView;
import com.oplus.systemui.plugins.qs.customize.view.animation.threestage.ThreeStageIconAlphaSpringAnimator;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusQSThreeStageLottieView$initLottieAnimListener$1 implements Animator.AnimatorListener {
    public /* synthetic */ int $activeColor;
    public /* synthetic */ ThreeStageIconAlphaSpringAnimator $alphaAnimator;
    public /* synthetic */ int $defaultColor;
    public /* synthetic */ ImageView $iconView;
    public /* synthetic */ OplusQSThreeStageLottieView this$0;

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        ImageView imageView = this.$iconView;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", "OplusQSThreeStageIconView-->".concat("onAnimationCancel: " + imageView));
        }
        this.this$0.setVisibility(4);
        this.$iconView.setVisibility(0);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ImageView imageView = this.$iconView;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", "OplusQSThreeStageIconView-->".concat("onAnimationEnd: " + imageView));
        }
        OplusQSThreeStageLottieView oplusQSThreeStageLottieView = this.this$0;
        oplusQSThreeStageLottieView.animating = false;
        oplusQSThreeStageLottieView.setVisibility(4);
        this.$iconView.setVisibility(0);
        this.$alphaAnimator.setLottiViewSelected(false);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        ImageView imageView = this.$iconView;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", "OplusQSThreeStageIconView-->".concat("onAnimationStart: " + imageView));
        }
        OplusQSThreeStageLottieView oplusQSThreeStageLottieView = this.this$0;
        oplusQSThreeStageLottieView.animating = true;
        oplusQSThreeStageLottieView.setVisibility(0);
        this.$iconView.setVisibility(4);
        this.$alphaAnimator.setIconSelected(this.$activeColor, this.$defaultColor, true);
        this.$alphaAnimator.setLottiViewSelected(true);
    }
}
