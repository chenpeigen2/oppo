package com.oplus.keyguard.fpquicklaunch.quicklaunch.view;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import com.android.systemui.R;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.IReinitializeCallback;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.QuickLaunchData;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.QuickLaunchManager;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.helper.AnimatorHelper;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class QuickLaunchRoundIcon extends AppCompatImageView implements IReinitializeCallback {
    public static final Companion Companion = new Companion();
    private static final String TAG = "QuickLaunchRoundIcon";
    public boolean needToInit;
    private AnimatorSet pressAnimatorSet;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public QuickLaunchRoundIcon(Context context, QuickLaunchManager quickLaunchManager) {
        super(context);
        this.needToInit = true;
        quickLaunchManager.addReinitializeCallback(this);
    }

    public final AnimatorSet getPressAnimatorSet() {
        return this.pressAnimatorSet;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        if (this.needToInit) {
            QuickLaunchData quickLaunchData = QuickLaunchData.INSTANCE;
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(quickLaunchData.getRoundIconSize(), quickLaunchData.getRoundIconSize(), 17);
            layoutParams.gravity = 81;
            layoutParams.bottomMargin = ((quickLaunchData.getIconSize() / 2) + quickLaunchData.getIconMarginBottom()) - (quickLaunchData.getRoundIconSize() / 2);
            setLayoutParams(layoutParams);
            this.needToInit = false;
        }
        super.onAttachedToWindow();
    }

    @Override // com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.IReinitializeCallback
    public void reinitialize(Context context) {
        this.needToInit = true;
    }

    public final void setPressAnimatorSet(AnimatorSet animatorSet) {
        this.pressAnimatorSet = animatorSet;
    }

    public final AnimatorSet startLongPressAnim(Animator.AnimatorListener animatorListener, ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        if (getDrawable() == null) {
            setImageDrawable(getContext().getDrawable(R.drawable.kgd_fp_ql_round_icon));
        }
        AnimatorSet longPressAnim = AnimatorHelper.INSTANCE.getLongPressAnim(this);
        this.pressAnimatorSet = longPressAnim;
        longPressAnim.getClass();
        longPressAnim.addListener(animatorListener);
        AnimatorSet animatorSet = this.pressAnimatorSet;
        animatorSet.getClass();
        if (animatorSet.getChildAnimations().size() > 0) {
            AnimatorSet animatorSet2 = this.pressAnimatorSet;
            animatorSet2.getClass();
            ((ObjectAnimator) animatorSet2.getChildAnimations().get(0)).addUpdateListener(animatorUpdateListener);
        }
        AnimatorSet animatorSet3 = this.pressAnimatorSet;
        animatorSet3.getClass();
        animatorSet3.start();
        AnimatorSet animatorSet4 = this.pressAnimatorSet;
        animatorSet4.getClass();
        return animatorSet4;
    }

    public final void startLongPressRevokeAnim() {
        AnimatorSet animatorSet = this.pressAnimatorSet;
        if (animatorSet == null || !animatorSet.isRunning()) {
            return;
        }
        animatorSet.cancel();
        AnimatorHelper.INSTANCE.getLongPressRevokeAnim(this, getScaleX(), getAlpha()).start();
    }
}
