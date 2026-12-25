package com.oplus.systemui.notification.lockscreen.capsule;

import android.animation.Animator;
import com.oplus.systemui.notification.lockscreen.capsule.stroke.StrokeView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class StokeViewControl$createAnimator$lambda$8$$inlined$addListener$default$1 implements Animator.AnimatorListener {
    public /* synthetic */ StokeViewControl this$0;

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        StrokeView strokeView = this.this$0.strokeView;
        if (strokeView != null) {
            strokeView.setVisibility(8);
        }
        this.this$0.getBindDataInterceptor().unIntercept();
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        StrokeView strokeView = this.this$0.strokeView;
        if (strokeView != null) {
            strokeView.setVisibility(8);
        }
        this.this$0.getBindDataInterceptor().unIntercept();
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        StrokeView strokeView = this.this$0.strokeView;
        if (strokeView != null) {
            strokeView.setVisibility(0);
        }
    }
}
