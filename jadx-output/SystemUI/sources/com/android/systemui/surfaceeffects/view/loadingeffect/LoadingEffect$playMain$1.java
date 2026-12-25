package com.android.systemui.surfaceeffects.view.loadingeffect;

import android.animation.ValueAnimator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class LoadingEffect$playMain$1 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ float $initialX;
    public /* synthetic */ float $initialY;
    public /* synthetic */ float $initialZ;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ LoadingEffect this$0;

    public /* synthetic */ LoadingEffect$playMain$1(int i) {
        this.$r8$classId = i;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.$r8$classId) {
            case 0:
                float currentPlayTime = valueAnimator.getCurrentPlayTime() * 0.001f;
                this.this$0.turbulenceNoiseShader.setNoiseMove((this.this$0.config.getNoiseMoveSpeedX() * currentPlayTime) + this.$initialX, (this.this$0.config.getNoiseMoveSpeedY() * currentPlayTime) + this.$initialY, (this.this$0.config.getNoiseMoveSpeedZ() * currentPlayTime) + this.$initialZ);
                LoadingEffect.access$draw(this.this$0);
                break;
            case 1:
                float currentPlayTime2 = valueAnimator.getCurrentPlayTime() * 0.001f;
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                this.this$0.turbulenceNoiseShader.setNoiseMove((this.this$0.config.getNoiseMoveSpeedX() * currentPlayTime2) + this.$initialX, (this.this$0.config.getNoiseMoveSpeedY() * currentPlayTime2) + this.$initialY, (this.this$0.config.getNoiseMoveSpeedZ() * currentPlayTime2) + this.$initialZ);
                this.this$0.turbulenceNoiseShader.setOpacity(this.this$0.config.getLuminosityMultiplier() * fFloatValue);
                LoadingEffect.access$draw(this.this$0);
                break;
            default:
                float currentPlayTime3 = valueAnimator.getCurrentPlayTime() * 0.001f;
                float fFloatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                this.this$0.turbulenceNoiseShader.setNoiseMove((this.this$0.config.getNoiseMoveSpeedX() * currentPlayTime3) + this.$initialX, (this.this$0.config.getNoiseMoveSpeedY() * currentPlayTime3) + this.$initialY, (this.this$0.config.getNoiseMoveSpeedZ() * currentPlayTime3) + this.$initialZ);
                this.this$0.turbulenceNoiseShader.setOpacity(this.this$0.config.getLuminosityMultiplier() * (1.0f - fFloatValue2));
                LoadingEffect.access$draw(this.this$0);
                break;
        }
    }
}
