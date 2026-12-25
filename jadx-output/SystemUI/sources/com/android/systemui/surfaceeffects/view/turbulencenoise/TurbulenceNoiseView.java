package com.android.systemui.surfaceeffects.view.turbulencenoise;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import com.android.systemui.surfaceeffects.core.turbulencenoise.TurbulenceNoiseAnimationConfig;
import com.android.systemui.surfaceeffects.core.turbulencenoise.TurbulenceNoiseShader;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class TurbulenceNoiseView extends View {
    public static final Companion Companion = new Companion();
    private ValueAnimator currentAnimator;
    private TurbulenceNoiseAnimationConfig noiseConfig;
    private final Paint paint;
    private TurbulenceNoiseShader turbulenceNoiseShader;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.surfaceeffects.view.turbulencenoise.TurbulenceNoiseView$play$1, reason: invalid class name */
    public final class AnonymousClass1 implements ValueAnimator.AnimatorUpdateListener {
        public /* synthetic */ TurbulenceNoiseAnimationConfig $config;
        public /* synthetic */ float $initialX;
        public /* synthetic */ float $initialY;
        public /* synthetic */ float $initialZ;
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ TurbulenceNoiseShader $shader;
        public /* synthetic */ TurbulenceNoiseView this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            switch (this.$r8$classId) {
                case 0:
                    float currentPlayTime = valueAnimator.getCurrentPlayTime() * 0.001f;
                    this.$shader.setNoiseMove((this.$config.getNoiseMoveSpeedX() * currentPlayTime) + this.$initialX, (this.$config.getNoiseMoveSpeedY() * currentPlayTime) + this.$initialY, (this.$config.getNoiseMoveSpeedZ() * currentPlayTime) + this.$initialZ);
                    this.$shader.setOpacity(this.$config.getLuminosityMultiplier());
                    this.this$0.invalidate();
                    break;
                case 1:
                    float currentPlayTime2 = valueAnimator.getCurrentPlayTime() * 0.001f;
                    float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    this.$shader.setNoiseMove((this.$config.getNoiseMoveSpeedX() * currentPlayTime2) + this.$initialX, (this.$config.getNoiseMoveSpeedY() * currentPlayTime2) + this.$initialY, (this.$config.getNoiseMoveSpeedZ() * currentPlayTime2) + this.$initialZ);
                    this.$shader.setOpacity(this.$config.getLuminosityMultiplier() * fFloatValue);
                    this.this$0.invalidate();
                    break;
                default:
                    float currentPlayTime3 = valueAnimator.getCurrentPlayTime() * 0.001f;
                    float fFloatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    this.$shader.setNoiseMove((this.$config.getNoiseMoveSpeedX() * currentPlayTime3) + this.$initialX, (this.$config.getNoiseMoveSpeedY() * currentPlayTime3) + this.$initialY, (this.$config.getNoiseMoveSpeedZ() * currentPlayTime3) + this.$initialZ);
                    this.$shader.setOpacity(this.$config.getLuminosityMultiplier() * (1.0f - fFloatValue2));
                    this.this$0.invalidate();
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.surfaceeffects.view.turbulencenoise.TurbulenceNoiseView$play$2, reason: invalid class name */
    public final class AnonymousClass2 extends AnimatorListenerAdapter {
        public final /* synthetic */ Runnable $onAnimationEnd;
        public final /* synthetic */ int $r8$classId;
        public final /* synthetic */ TurbulenceNoiseView this$0;

        public /* synthetic */ AnonymousClass2(TurbulenceNoiseView turbulenceNoiseView, Runnable runnable, int i) {
            this.$r8$classId = i;
            this.this$0 = turbulenceNoiseView;
            this.$onAnimationEnd = runnable;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            switch (this.$r8$classId) {
                case 0:
                    this.this$0.setCurrentAnimator(null);
                    Runnable runnable = this.$onAnimationEnd;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                    break;
                case 1:
                    this.this$0.setCurrentAnimator(null);
                    Runnable runnable2 = this.$onAnimationEnd;
                    if (runnable2 != null) {
                        runnable2.run();
                        break;
                    }
                    break;
                default:
                    this.this$0.setCurrentAnimator(null);
                    Runnable runnable3 = this.$onAnimationEnd;
                    if (runnable3 != null) {
                        runnable3.run();
                        break;
                    }
                    break;
            }
        }
    }

    public TurbulenceNoiseView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.paint = new Paint();
    }

    public static /* synthetic */ void getCurrentAnimator$annotations() {
    }

    public static /* synthetic */ void getNoiseConfig$annotations() {
    }

    public static /* synthetic */ void getTurbulenceNoiseShader$annotations() {
    }

    public final void clearConfig$frameworks__libs__systemui__surfaceeffects__view__android_common__SurfaceEffectsViewLib() {
        this.noiseConfig = null;
    }

    public final void finish(Runnable runnable) {
        ValueAnimator valueAnimator = this.currentAnimator;
        if (valueAnimator != null) {
            valueAnimator.pause();
        }
        this.currentAnimator = null;
        if (runnable != null) {
            runnable.run();
        }
    }

    public final ValueAnimator getCurrentAnimator() {
        return this.currentAnimator;
    }

    public final TurbulenceNoiseAnimationConfig getNoiseConfig() {
        return this.noiseConfig;
    }

    public final TurbulenceNoiseShader getTurbulenceNoiseShader() {
        return this.turbulenceNoiseShader;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0010  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void initShader(com.android.systemui.surfaceeffects.core.turbulencenoise.TurbulenceNoiseShader.Companion.Type r2, com.android.systemui.surfaceeffects.core.turbulencenoise.TurbulenceNoiseAnimationConfig r3) {
        /*
            r1 = this;
            r1.noiseConfig = r3
            com.android.systemui.surfaceeffects.core.turbulencenoise.TurbulenceNoiseShader r0 = r1.turbulenceNoiseShader
            if (r0 == 0) goto L10
            if (r0 == 0) goto Ld
            com.android.systemui.surfaceeffects.core.turbulencenoise.TurbulenceNoiseShader$Companion$Type r0 = r0.getBaseType()
            goto Le
        Ld:
            r0 = 0
        Le:
            if (r0 == r2) goto L1c
        L10:
            com.android.systemui.surfaceeffects.core.turbulencenoise.TurbulenceNoiseShader r0 = new com.android.systemui.surfaceeffects.core.turbulencenoise.TurbulenceNoiseShader
            r0.<init>(r2)
            r1.turbulenceNoiseShader = r0
            android.graphics.Paint r2 = r1.paint
            r2.setShader(r0)
        L1c:
            com.android.systemui.surfaceeffects.core.turbulencenoise.TurbulenceNoiseShader r1 = r1.turbulenceNoiseShader
            r1.getClass()
            r1.applyConfig(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.surfaceeffects.view.turbulencenoise.TurbulenceNoiseView.initShader(com.android.systemui.surfaceeffects.core.turbulencenoise.TurbulenceNoiseShader$Companion$Type, com.android.systemui.surfaceeffects.core.turbulencenoise.TurbulenceNoiseAnimationConfig):void");
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (canvas.isHardwareAccelerated()) {
            canvas.drawPaint(this.paint);
        }
    }

    public final void play(Runnable runnable) {
        TurbulenceNoiseAnimationConfig turbulenceNoiseAnimationConfig = this.noiseConfig;
        if (turbulenceNoiseAnimationConfig == null) {
            return;
        }
        TurbulenceNoiseShader turbulenceNoiseShader = this.turbulenceNoiseShader;
        turbulenceNoiseShader.getClass();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration((long) turbulenceNoiseAnimationConfig.getMaxDuration());
        float noiseOffsetX = turbulenceNoiseShader.getNoiseOffsetX();
        float noiseOffsetY = turbulenceNoiseShader.getNoiseOffsetY();
        float noiseOffsetZ = turbulenceNoiseShader.getNoiseOffsetZ();
        int i = 0;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(i);
        anonymousClass1.$shader = turbulenceNoiseShader;
        anonymousClass1.$initialX = noiseOffsetX;
        anonymousClass1.$config = turbulenceNoiseAnimationConfig;
        anonymousClass1.$initialY = noiseOffsetY;
        anonymousClass1.$initialZ = noiseOffsetZ;
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(anonymousClass1);
        valueAnimatorOfFloat.addListener(new AnonymousClass2(this, runnable, i));
        valueAnimatorOfFloat.start();
        this.currentAnimator = valueAnimatorOfFloat;
    }

    public final void playFadeIn(Runnable runnable) {
        TurbulenceNoiseAnimationConfig turbulenceNoiseAnimationConfig = this.noiseConfig;
        if (turbulenceNoiseAnimationConfig == null) {
            return;
        }
        TurbulenceNoiseShader turbulenceNoiseShader = this.turbulenceNoiseShader;
        turbulenceNoiseShader.getClass();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration((long) turbulenceNoiseAnimationConfig.getFadeInDuration());
        float noiseOffsetX = turbulenceNoiseShader.getNoiseOffsetX();
        float noiseOffsetY = turbulenceNoiseShader.getNoiseOffsetY();
        float noiseOffsetZ = turbulenceNoiseShader.getNoiseOffsetZ();
        int i = 1;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(i);
        anonymousClass1.$shader = turbulenceNoiseShader;
        anonymousClass1.$initialX = noiseOffsetX;
        anonymousClass1.$config = turbulenceNoiseAnimationConfig;
        anonymousClass1.$initialY = noiseOffsetY;
        anonymousClass1.$initialZ = noiseOffsetZ;
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(anonymousClass1);
        valueAnimatorOfFloat.addListener(new AnonymousClass2(this, runnable, i));
        valueAnimatorOfFloat.start();
        this.currentAnimator = valueAnimatorOfFloat;
    }

    public final void playFadeOut(Runnable runnable) {
        TurbulenceNoiseAnimationConfig turbulenceNoiseAnimationConfig = this.noiseConfig;
        if (turbulenceNoiseAnimationConfig == null) {
            return;
        }
        TurbulenceNoiseShader turbulenceNoiseShader = this.turbulenceNoiseShader;
        turbulenceNoiseShader.getClass();
        int i = 2;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration((long) turbulenceNoiseAnimationConfig.getFadeOutDuration());
        float noiseOffsetX = turbulenceNoiseShader.getNoiseOffsetX();
        float noiseOffsetY = turbulenceNoiseShader.getNoiseOffsetY();
        float noiseOffsetZ = turbulenceNoiseShader.getNoiseOffsetZ();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(i);
        anonymousClass1.$shader = turbulenceNoiseShader;
        anonymousClass1.$initialX = noiseOffsetX;
        anonymousClass1.$config = turbulenceNoiseAnimationConfig;
        anonymousClass1.$initialY = noiseOffsetY;
        anonymousClass1.$initialZ = noiseOffsetZ;
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(anonymousClass1);
        valueAnimatorOfFloat.addListener(new AnonymousClass2(this, runnable, i));
        valueAnimatorOfFloat.start();
        this.currentAnimator = valueAnimatorOfFloat;
    }

    public final void setBlendMode(BlendMode blendMode) {
        this.paint.setBlendMode(blendMode);
    }

    public final void setCurrentAnimator(ValueAnimator valueAnimator) {
        this.currentAnimator = valueAnimator;
    }

    public final void setNoiseConfig(TurbulenceNoiseAnimationConfig turbulenceNoiseAnimationConfig) {
        this.noiseConfig = turbulenceNoiseAnimationConfig;
    }

    public final void setTurbulenceNoiseShader(TurbulenceNoiseShader turbulenceNoiseShader) {
        this.turbulenceNoiseShader = turbulenceNoiseShader;
    }

    public final void updateColor$frameworks__libs__systemui__surfaceeffects__view__android_common__SurfaceEffectsViewLib(int i) {
        TurbulenceNoiseShader turbulenceNoiseShader = this.turbulenceNoiseShader;
        if (turbulenceNoiseShader != null) {
            turbulenceNoiseShader.setColor(i);
        }
    }
}
