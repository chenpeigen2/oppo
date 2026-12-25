package com.oplus.systemui.biometrics;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.util.Log;
import android.view.animation.PathInterpolator;
import androidx.dynamicanimation.animation.DynamicAnimation;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusAuthContainerView$addListener$1 implements DynamicAnimation.OnAnimationEndListener {
    public /* synthetic */ String $finalAnimProperty;
    public /* synthetic */ int $finalMoveDist;
    public /* synthetic */ OplusAuthContainerView this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.biometrics.OplusAuthContainerView$addListener$1$2, reason: invalid class name */
    public final class AnonymousClass2 implements Animator.AnimatorListener {
        public /* synthetic */ OplusAuthContainerView this$0;

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            AnimatorSet animatorSet = this.this$0.mAnimatorSet;
            if (animatorSet != null) {
                animatorSet.start();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
        }
    }

    @Override // androidx.dynamicanimation.animation.DynamicAnimation.OnAnimationEndListener
    public final void onAnimationEnd(DynamicAnimation dynamicAnimation, boolean z, float f, float f2) {
        int i = this.$finalMoveDist;
        String str = this.$finalAnimProperty;
        OplusAuthContainerView oplusAuthContainerView = this.this$0;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "OplusAuthContainerView-->AnimatorSet start");
        }
        if (oplusAuthContainerView.mAnimatorSet != null) {
            AnimatorSet animatorSet = oplusAuthContainerView.mAnimatorSet;
            animatorSet.getClass();
            animatorSet.cancel();
            oplusAuthContainerView.mAnimatorSet = null;
        }
        oplusAuthContainerView.mAnimatorSet = new AnimatorSet();
        ObjectAnimator duration = ObjectAnimator.ofFloat(oplusAuthContainerView.mSideFpTip, str, 0.0f, 0.0f).setDuration(200L);
        float f3 = i;
        ObjectAnimator duration2 = ObjectAnimator.ofFloat(oplusAuthContainerView.mSideFpTip, str, 0.0f, f3).setDuration(183L);
        ObjectAnimator duration3 = ObjectAnimator.ofFloat(oplusAuthContainerView.mSideFpTip, str, f3, 0.0f).setDuration(142L);
        ObjectAnimator duration4 = ObjectAnimator.ofFloat(oplusAuthContainerView.mSideFpTip, str, 0.0f, f3).setDuration(142L);
        ObjectAnimator duration5 = ObjectAnimator.ofFloat(oplusAuthContainerView.mSideFpTip, str, f3, 0.0f).setDuration(183L);
        ObjectAnimator duration6 = ObjectAnimator.ofFloat(oplusAuthContainerView.mSideFpTip, str, 0.0f, 0.0f).setDuration(383L);
        AnimatorSet animatorSet2 = oplusAuthContainerView.mAnimatorSet;
        if (animatorSet2 != null) {
            animatorSet2.playSequentially(duration, duration2, duration3, duration4, duration5, duration6);
        }
        AnimatorSet animatorSet3 = oplusAuthContainerView.mAnimatorSet;
        if (animatorSet3 != null) {
            animatorSet3.setInterpolator(new PathInterpolator(0.33f, 0.0f, 0.67f, 1.0f));
        }
        AnimatorSet animatorSet4 = oplusAuthContainerView.mAnimatorSet;
        if (animatorSet4 != null) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2();
            anonymousClass2.this$0 = oplusAuthContainerView;
            VarHandle.storeStoreFence();
            animatorSet4.addListener(anonymousClass2);
        }
        AnimatorSet animatorSet5 = oplusAuthContainerView.mAnimatorSet;
        if (animatorSet5 != null) {
            animatorSet5.start();
        }
    }
}
