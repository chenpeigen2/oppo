package com.oplus.flashback.animation;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.PathInterpolator;
import androidx.appcompat.graphics.drawable.DrawerArrowDrawable$$ExternalSyntheticOutline0;
import com.oplus.flashback.manager.panel.FlashViewsWindowManager;
import com.oplus.flashback.manager.panel.FlashViewsWindowManager$$ExternalSyntheticLambda19;
import com.oplus.flashback.manager.panel.FlashViewsWindowManager$$ExternalSyntheticLambda9;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class FlashViewAnimatorHelper {
    public ValueAnimator mAlphaAnim;
    public FlashViewsWindowManager mManager;
    public View mPanelView;
    public ValueAnimator mRemoveAnim;
    public AnimatorSet mWindowEnterAnim;
    public AnimatorSet mWindowExitAnim;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.flashback.animation.FlashViewAnimatorHelper$1, reason: invalid class name */
    public final class AnonymousClass1 implements Animator.AnimatorListener {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ IOnAnimationEnd val$callback;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        private final void onAnimationRepeat$com$oplus$flashback$animation$FlashViewAnimatorHelper$1(Animator animator) {
        }

        private final void onAnimationRepeat$com$oplus$flashback$animation$FlashViewAnimatorHelper$2(Animator animator) {
        }

        private final void onAnimationStart$com$oplus$flashback$animation$FlashViewAnimatorHelper$1(Animator animator) {
        }

        private final void onAnimationStart$com$oplus$flashback$animation$FlashViewAnimatorHelper$2(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            switch (this.$r8$classId) {
                case 0:
                    ((FlashViewsWindowManager$$ExternalSyntheticLambda9) this.val$callback).onAnimationEnd();
                    break;
                default:
                    ((FlashViewsWindowManager$$ExternalSyntheticLambda19) this.val$callback).onAnimationEnd();
                    break;
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            switch (this.$r8$classId) {
                case 0:
                    ((FlashViewsWindowManager$$ExternalSyntheticLambda9) this.val$callback).onAnimationEnd();
                    break;
                default:
                    ((FlashViewsWindowManager$$ExternalSyntheticLambda19) this.val$callback).onAnimationEnd();
                    break;
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
            int i = this.$r8$classId;
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            int i = this.$r8$classId;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.flashback.animation.FlashViewAnimatorHelper$3, reason: invalid class name */
    public final class AnonymousClass3 implements ValueAnimator.AnimatorUpdateListener {
        public /* synthetic */ FlashViewAnimatorHelper this$0;
        public /* synthetic */ float val$start;
        public /* synthetic */ float val$target;

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            Object animatedValue = valueAnimator.getAnimatedValue();
            float fFloatValue = animatedValue != null ? ((Float) animatedValue).floatValue() : 1.0f;
            float f = this.val$start;
            float fM = DrawerArrowDrawable$$ExternalSyntheticOutline0.m(this.val$target, f, fFloatValue, f);
            View view = this.this$0.mPanelView;
            if (view == null) {
                return;
            }
            view.setAlpha(fM);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.flashback.animation.FlashViewAnimatorHelper$4, reason: invalid class name */
    public final class AnonymousClass4 implements ValueAnimator.AnimatorUpdateListener {
        public /* synthetic */ FlashViewAnimatorHelper this$0;
        public /* synthetic */ float val$endX;
        public /* synthetic */ float val$startAlpha;
        public /* synthetic */ float val$startX;

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            if (this.this$0.mManager.isResourceReleased()) {
                return;
            }
            Object animatedValue = valueAnimator.getAnimatedValue();
            float fFloatValue = animatedValue != null ? ((Float) animatedValue).floatValue() : 0.0f;
            float f = (1.0f - fFloatValue) * this.val$startAlpha;
            float f2 = this.val$startX;
            float fM = DrawerArrowDrawable$$ExternalSyntheticOutline0.m(this.val$endX, f2, fFloatValue, f2);
            this.this$0.mPanelView.setAlpha(f);
            FlashViewsWindowManager flashViewsWindowManager = this.this$0.mManager;
            flashViewsWindowManager.updatePanelViewPosition(fM, flashViewsWindowManager.getPanelView().getTranslationY());
        }
    }

    public final void updateAlphaWithAnim(float f, float f2) {
        ValueAnimator valueAnimator = this.mAlphaAnim;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.mAlphaAnim.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.mAlphaAnim = valueAnimatorOfFloat;
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.this$0 = this;
        anonymousClass3.val$start = f;
        anonymousClass3.val$target = f2;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(anonymousClass3);
        this.mAlphaAnim.setDuration(260L);
        this.mAlphaAnim.setInterpolator(new PathInterpolator(0.33f, 0.0f, 0.67f, 1.0f));
        this.mAlphaAnim.start();
    }
}
