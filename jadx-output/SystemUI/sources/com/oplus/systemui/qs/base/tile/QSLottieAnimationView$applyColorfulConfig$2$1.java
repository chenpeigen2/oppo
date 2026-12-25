package com.oplus.systemui.qs.base.tile;

import android.animation.ValueAnimator;
import com.oplus.systemui.qs.base.tile.QSLottieAnimationView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class QSLottieAnimationView$applyColorfulConfig$2$1 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ QSLottieAnimationView.ColorfulConfig $it;
    public /* synthetic */ QSLottieAnimationView this$0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float interpolation = this.this$0.getInterpolator().getInterpolation(valueAnimator.getAnimatedFraction());
        this.this$0.setAlpha(((this.$it.getEndAlpha() - this.$it.getStartAlpha()) * interpolation) + this.$it.getStartAlpha());
    }
}
