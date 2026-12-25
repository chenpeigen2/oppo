package com.android.systemui.surfaceeffects.view.ripple;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import com.android.systemui.surfaceeffects.core.ripple.RippleShader;
import java.lang.invoke.VarHandle;
import java.util.Arrays;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class RippleView extends View {
    public static final /* synthetic */ int $r8$clinit = 0;
    private final ValueAnimator animator;
    public float centerX;
    public float centerY;
    public long duration;
    private final Paint ripplePaint;
    public RippleShader rippleShader;
    public RippleShader.RippleShape rippleShape;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.surfaceeffects.view.ripple.RippleView$startRipple$1, reason: invalid class name */
    /* loaded from: classes7.dex */
    public final class AnonymousClass1 implements ValueAnimator.AnimatorUpdateListener {
        public /* synthetic */ RippleView this$0;

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            long currentPlayTime = valueAnimator.getCurrentPlayTime();
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            this.this$0.getRippleShader().setRawProgress(fFloatValue);
            this.this$0.getRippleShader().setDistortionStrength(1.0f - fFloatValue);
            this.this$0.getRippleShader().setTime(currentPlayTime);
            this.this$0.invalidate();
        }
    }

    public RippleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.ripplePaint = new Paint();
        this.animator = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.duration = 1750L;
    }

    public final ValueAnimator getAnimator() {
        return this.animator;
    }

    public final long getDuration() {
        return this.duration;
    }

    public final RippleShader getRippleShader() {
        RippleShader rippleShader = this.rippleShader;
        if (rippleShader != null) {
            return rippleShader;
        }
        return null;
    }

    public final RippleShader.RippleShape getRippleShape() {
        RippleShader.RippleShape rippleShape = this.rippleShape;
        if (rippleShape != null) {
            return rippleShape;
        }
        return null;
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        getRippleShader().setPixelDensity(getResources().getDisplayMetrics().density);
        super.onAttachedToWindow();
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        getRippleShader().setPixelDensity(getResources().getDisplayMetrics().density);
        super.onConfigurationChanged(configuration);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (canvas.isHardwareAccelerated()) {
            if (getRippleShape() == RippleShader.RippleShape.CIRCLE) {
                canvas.drawCircle(this.centerX, this.centerY, getRippleShader().getRippleSize().getCurrentWidth(), this.ripplePaint);
            } else {
                if (getRippleShape() != RippleShader.RippleShape.ELLIPSE) {
                    canvas.drawPaint(this.ripplePaint);
                    return;
                }
                float currentWidth = getRippleShader().getRippleSize().getCurrentWidth() * 2.0f;
                float currentHeight = getRippleShader().getRippleSize().getCurrentHeight() * 2.0f;
                float f = this.centerX;
                float f2 = this.centerY;
                canvas.drawRect(f - currentWidth, f2 - currentHeight, f + currentWidth, f2 + currentHeight, this.ripplePaint);
            }
        }
    }

    public final boolean rippleInProgress() {
        return this.animator.isRunning();
    }

    public final void setBaseRingFadeParams(float f) {
        float fadeInEnd = getRippleShader().getBaseRingFadeParams().getFadeInEnd();
        float fadeOutStart = getRippleShader().getBaseRingFadeParams().getFadeOutStart();
        float fadeOutEnd = getRippleShader().getBaseRingFadeParams().getFadeOutEnd();
        RippleShader.FadeParams baseRingFadeParams = getRippleShader().getBaseRingFadeParams();
        baseRingFadeParams.setFadeInStart(f);
        baseRingFadeParams.setFadeInEnd(fadeInEnd);
        baseRingFadeParams.setFadeOutStart(fadeOutStart);
        baseRingFadeParams.setFadeOutEnd(fadeOutEnd);
    }

    public final void setCenter(float f, float f2) {
        this.centerX = f;
        this.centerY = f2;
        getRippleShader().setFloatUniform("in_center", f, f2);
    }

    public final void setCenterFillFadeParams(float f) {
        float fadeInEnd = getRippleShader().getCenterFillFadeParams().getFadeInEnd();
        float fadeOutStart = getRippleShader().getCenterFillFadeParams().getFadeOutStart();
        float fadeOutEnd = getRippleShader().getCenterFillFadeParams().getFadeOutEnd();
        RippleShader.FadeParams centerFillFadeParams = getRippleShader().getCenterFillFadeParams();
        centerFillFadeParams.setFadeInStart(f);
        centerFillFadeParams.setFadeInEnd(fadeInEnd);
        centerFillFadeParams.setFadeOutStart(fadeOutStart);
        centerFillFadeParams.setFadeOutEnd(fadeOutEnd);
    }

    public final void setDuration(long j) {
        this.duration = j;
    }

    public final void setRippleShader(RippleShader rippleShader) {
        this.rippleShader = rippleShader;
    }

    public final void setSizeAtProgresses(RippleShader.SizeAtProgress... sizeAtProgressArr) {
        getRippleShader().getRippleSize().setSizeAtProgresses((RippleShader.SizeAtProgress[]) Arrays.copyOf(sizeAtProgressArr, sizeAtProgressArr.length));
    }

    public final void setSparkleRingFadeParams(float f) {
        float fadeInEnd = getRippleShader().getSparkleRingFadeParams().getFadeInEnd();
        float fadeOutStart = getRippleShader().getSparkleRingFadeParams().getFadeOutStart();
        float fadeOutEnd = getRippleShader().getSparkleRingFadeParams().getFadeOutEnd();
        RippleShader.FadeParams sparkleRingFadeParams = getRippleShader().getSparkleRingFadeParams();
        sparkleRingFadeParams.setFadeInStart(f);
        sparkleRingFadeParams.setFadeInEnd(fadeInEnd);
        sparkleRingFadeParams.setFadeOutStart(fadeOutStart);
        sparkleRingFadeParams.setFadeOutEnd(fadeOutEnd);
    }

    public final void setSparkleStrength(float f) {
        getRippleShader().setSparkleStrength(f);
    }

    public final void setupShader(RippleShader.RippleShape rippleShape) {
        this.rippleShape = rippleShape;
        setRippleShader(new RippleShader(rippleShape));
        getRippleShader().setColor(-1);
        getRippleShader().setRawProgress(0.0f);
        getRippleShader().setSparkleStrength(0.3f);
        getRippleShader().setPixelDensity(getResources().getDisplayMetrics().density);
        this.ripplePaint.setShader(getRippleShader());
    }

    public final void startRipple(final Runnable runnable) {
        if (this.animator.isRunning()) {
            return;
        }
        this.animator.setDuration(this.duration);
        ValueAnimator valueAnimator = this.animator;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        valueAnimator.addUpdateListener(anonymousClass1);
        this.animator.addListener(new AnimatorListenerAdapter() { // from class: com.android.systemui.surfaceeffects.view.ripple.RippleView.startRipple.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                Runnable runnable2 = runnable;
                if (runnable2 != null) {
                    runnable2.run();
                }
            }
        });
        this.animator.start();
    }
}
