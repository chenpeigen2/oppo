package com.oplus.flashback.settings.utils;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.PathInterpolator;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class FlashBackJumpPreference$$ExternalSyntheticLambda0 implements View.OnTouchListener {
    public /* synthetic */ FlashBackJumpPreference f$0;

    /* JADX WARN: Type inference failed for: r1v4, types: [com.oplus.flashback.settings.utils.FlashBackJumpPreference$1] */
    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        final FlashBackJumpPreference flashBackJumpPreference = this.f$0;
        if (flashBackJumpPreference.mRootView.isEnabled()) {
            int action = motionEvent.getAction();
            if (action == 0) {
                flashBackJumpPreference.cancelPressAnimRecord(true);
                View view2 = flashBackJumpPreference.mRootView;
                PathInterpolator pathInterpolator = PressFeedbackUtil.PRESS_FEEDBACK_INTERPOLATOR;
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.9f);
                valueAnimatorOfFloat.setDuration(200L);
                PathInterpolator pathInterpolator2 = PressFeedbackUtil.PRESS_FEEDBACK_INTERPOLATOR;
                valueAnimatorOfFloat.setInterpolator(pathInterpolator2);
                flashBackJumpPreference.mPressAnimationRecorder = valueAnimatorOfFloat;
                FlashBackJumpPreference$$ExternalSyntheticLambda1 flashBackJumpPreference$$ExternalSyntheticLambda1 = new FlashBackJumpPreference$$ExternalSyntheticLambda1();
                flashBackJumpPreference$$ExternalSyntheticLambda1.f$0 = flashBackJumpPreference;
                flashBackJumpPreference$$ExternalSyntheticLambda1.f$1 = view2;
                VarHandle.storeStoreFence();
                valueAnimatorOfFloat.addUpdateListener(flashBackJumpPreference$$ExternalSyntheticLambda1);
                View view3 = flashBackJumpPreference.mRootView;
                view3.clearAnimation();
                PressFeedbackUtil.createAnim(view3, 1.0f, 0.8f, 1.0f, 0.9f, 1.0f, 0.9f, 200L, pathInterpolator2, new AnimatorListenerAdapter() { // from class: com.oplus.flashback.settings.utils.FlashBackJumpPreference.1
                    public AnonymousClass1() {
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animator) {
                        ValueAnimator valueAnimator = FlashBackJumpPreference.this.mPressAnimationRecorder;
                        if (valueAnimator != null) {
                            valueAnimator.start();
                        }
                    }
                }).start();
            } else if (action == 1 || action == 3) {
                flashBackJumpPreference.cancelPressAnimRecord(false);
                flashBackJumpPreference.animateNormal(flashBackJumpPreference.mRootView);
                return false;
            }
        }
        return false;
    }
}
