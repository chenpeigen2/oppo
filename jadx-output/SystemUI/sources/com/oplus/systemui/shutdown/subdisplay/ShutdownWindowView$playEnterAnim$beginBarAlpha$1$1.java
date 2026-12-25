package com.oplus.systemui.shutdown.subdisplay;

import android.animation.ValueAnimator;
import com.airbnb.lottie.LottieAnimationView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ShutdownWindowView$playEnterAnim$beginBarAlpha$1$1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ShutdownWindowView this$0;

    public /* synthetic */ ShutdownWindowView$playEnterAnim$beginBarAlpha$1$1(int i) {
        this.$r8$classId = i;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.$r8$classId) {
            case 0:
                ShutdownView shutdownView = this.this$0.shutdownView;
                if (shutdownView != null) {
                    shutdownView.setBarAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                    break;
                }
                break;
            case 1:
                ShutdownView shutdownView2 = this.this$0.shutdownView;
                if (shutdownView2 != null) {
                    shutdownView2.setBarHeightDelta(((Integer) valueAnimator.getAnimatedValue()).intValue());
                    break;
                }
                break;
            case 2:
                ShutdownView shutdownView3 = this.this$0.shutdownView;
                if (shutdownView3 != null) {
                    shutdownView3.setEmergencyAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                    break;
                }
                break;
            case 3:
                ShutdownView shutdownView4 = this.this$0.shutdownView;
                if (shutdownView4 != null) {
                    shutdownView4.setHandleAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                    break;
                }
                break;
            case 4:
                ShutdownView shutdownView5 = this.this$0.shutdownView;
                if (shutdownView5 != null) {
                    shutdownView5.setHandleScale(((Float) valueAnimator.getAnimatedValue()).floatValue());
                    break;
                }
                break;
            case 5:
                LottieAnimationView lottieAnimationView = this.this$0.rebootAnimationView;
                if (lottieAnimationView != null) {
                    lottieAnimationView.setProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                    break;
                }
                break;
            default:
                LottieAnimationView lottieAnimationView2 = this.this$0.shutdownAnimationView;
                if (lottieAnimationView2 != null) {
                    lottieAnimationView2.setProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                    break;
                }
                break;
        }
    }
}
