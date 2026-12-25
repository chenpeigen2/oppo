package com.android.systemui.biometrics;

import android.animation.ValueAnimator;
import com.android.internal.graphics.ColorUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class AuthRippleView$fadeDwellRipple$1$1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ AuthRippleView this$0;

    public /* synthetic */ AuthRippleView$fadeDwellRipple$1$1(int i) {
        this.$r8$classId = i;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.$r8$classId) {
            case 0:
                this.this$0.dwellShader.setColor(ColorUtils.setAlphaComponent(this.this$0.dwellShader.getColor(), ((Integer) valueAnimator.getAnimatedValue()).intValue()));
                this.this$0.invalidate();
                break;
            case 1:
                this.this$0.dwellShader.setColor(ColorUtils.setAlphaComponent(this.this$0.dwellShader.getColor(), ((Integer) valueAnimator.getAnimatedValue()).intValue()));
                this.this$0.invalidate();
                break;
            case 2:
                long currentPlayTime = valueAnimator.getCurrentPlayTime();
                this.this$0.dwellShader.setProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                this.this$0.dwellShader.setTime(currentPlayTime);
                this.this$0.invalidate();
                break;
            case 3:
                long currentPlayTime2 = valueAnimator.getCurrentPlayTime();
                this.this$0.dwellShader.setProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                this.this$0.dwellShader.setTime(currentPlayTime2);
                this.this$0.invalidate();
                break;
            case 4:
                long currentPlayTime3 = valueAnimator.getCurrentPlayTime();
                this.this$0.dwellShader.setProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                this.this$0.dwellShader.setTime(currentPlayTime3);
                this.this$0.invalidate();
                break;
            default:
                long currentPlayTime4 = valueAnimator.getCurrentPlayTime();
                this.this$0.rippleShader.setRawProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                this.this$0.rippleShader.setTime(currentPlayTime4);
                this.this$0.invalidate();
                break;
        }
    }
}
