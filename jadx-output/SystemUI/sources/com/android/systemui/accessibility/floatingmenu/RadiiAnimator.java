package com.android.systemui.accessibility.floatingmenu;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.util.MathUtils;
import com.android.internal.annotations.VisibleForTesting;
import com.android.systemui.accessibility.floatingmenu.MenuAnimationController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class RadiiAnimator {
    public ValueAnimator mAnimationDriver;
    public float[] mEndValues;
    public float[] mStartValues;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.accessibility.floatingmenu.RadiiAnimator$1, reason: invalid class name */
    public final class AnonymousClass1 implements Animator.AnimatorListener {
        public /* synthetic */ RadiiAnimator this$0;
        public /* synthetic */ MenuAnimationController.AnonymousClass1 val$animationListener;

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            MenuAnimationController.AnonymousClass1 anonymousClass1 = this.val$animationListener;
            RadiiAnimator radiiAnimator = this.this$0;
            anonymousClass1.this$0.mMenuView.setRadii(radiiAnimator.evaluate(radiiAnimator.mAnimationDriver.getAnimatedFraction()));
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            MenuAnimationController.AnonymousClass1 anonymousClass1 = this.val$animationListener;
            anonymousClass1.this$0.mMenuView.setRadii(this.this$0.evaluate(0.0f));
        }
    }

    @VisibleForTesting
    public float[] evaluate(float f) {
        float[] fArr = new float[8];
        for (int i = 0; i < 8; i++) {
            fArr[i] = MathUtils.lerp(this.mStartValues[i], this.mEndValues[i], f);
        }
        return fArr;
    }
}
