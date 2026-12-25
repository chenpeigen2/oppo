package com.android.systemui.biometrics;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Point;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.PathInterpolator;
import com.android.app.animation.Interpolators;
import com.android.internal.graphics.ColorUtils;
import com.android.systemui.surfaceeffects.core.dwellrippleeffect.DwellRippleShader;
import com.android.systemui.surfaceeffects.core.ripple.RippleShader;
import java.lang.invoke.VarHandle;
import kotlin.comparisons.ComparisonsKt___ComparisonsJvmKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class AuthRippleView extends View {
    public boolean drawDwell;
    public boolean drawRipple;
    public final long dwellExpandDuration;
    private Point dwellOrigin;
    private final Paint dwellPaint;
    public final long dwellPulseDuration;
    private Animator dwellPulseOutAnimator;
    public float dwellRadius;
    private final DwellRippleShader dwellShader;
    public final long fadeDuration;
    private Animator fadeDwellAnimator;
    public int lockScreenColorVal;
    private Point origin;
    public float radius;
    public final long retractDuration;
    private Animator retractDwellAnimator;
    private final PathInterpolator retractInterpolator;
    private final Paint ripplePaint;
    private final RippleShader rippleShader;
    private Animator unlockedRippleAnimator;

    public AuthRippleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.retractInterpolator = new PathInterpolator(0.05f, 0.93f, 0.1f, 1.0f);
        this.dwellPulseDuration = 100L;
        this.dwellExpandDuration = 2000 - 100;
        this.lockScreenColorVal = -1;
        this.fadeDuration = 83L;
        this.retractDuration = 400L;
        DwellRippleShader dwellRippleShader = new DwellRippleShader();
        this.dwellShader = dwellRippleShader;
        Paint paint = new Paint();
        this.dwellPaint = paint;
        RippleShader rippleShader = new RippleShader(RippleShader.RippleShape.CIRCLE);
        this.rippleShader = rippleShader;
        Paint paint2 = new Paint();
        this.ripplePaint = paint2;
        this.dwellOrigin = new Point();
        this.origin = new Point();
        rippleShader.setRawProgress(0.0f);
        rippleShader.setPixelDensity(getResources().getDisplayMetrics().density);
        rippleShader.setSparkleStrength(0.3f);
        rippleShader.getBaseRingFadeParams().setFadeInStart(0.0f);
        rippleShader.getBaseRingFadeParams().setFadeInEnd(0.2f);
        rippleShader.getBaseRingFadeParams().setFadeOutStart(0.2f);
        rippleShader.getBaseRingFadeParams().setFadeOutEnd(1.0f);
        rippleShader.getCenterFillFadeParams().setFadeInStart(0.0f);
        rippleShader.getCenterFillFadeParams().setFadeInEnd(0.15f);
        rippleShader.getCenterFillFadeParams().setFadeOutStart(0.15f);
        rippleShader.getCenterFillFadeParams().setFadeOutEnd(0.56f);
        paint2.setShader(rippleShader);
        setLockScreenColor(-1);
        dwellRippleShader.setColor(-1);
        dwellRippleShader.setProgress(0.0f);
        dwellRippleShader.setDistortionStrength(0.4f);
        paint.setShader(dwellRippleShader);
        setVisibility(8);
    }

    private final void setDwellOrigin(Point point) {
        this.dwellShader.setOrigin(point);
        this.dwellOrigin = point;
    }

    private final void setDwellRadius(float f) {
        this.dwellShader.setMaxRadius(f);
        this.dwellRadius = f;
    }

    private final void setOrigin(Point point) {
        this.rippleShader.setFloatUniform("in_center", point.x, point.y);
        this.origin = point;
    }

    private final void setRadius(float f) {
        this.radius = f * 0.9f;
        RippleShader.RippleSize rippleSize = this.rippleShader.getRippleSize();
        float f2 = this.radius;
        rippleSize.setMaxSize(f2 * 2.0f, f2 * 2.0f);
    }

    public final void fadeDwellRipple() {
        Animator animator;
        Animator animator2 = this.fadeDwellAnimator;
        if (animator2 == null || !animator2.isRunning()) {
            Animator animator3 = this.dwellPulseOutAnimator;
            if ((animator3 == null || !animator3.isRunning()) && ((animator = this.retractDwellAnimator) == null || !animator.isRunning())) {
                return;
            }
            int i = 0;
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(Color.alpha(this.dwellShader.getColor()), 0);
            valueAnimatorOfInt.setInterpolator(Interpolators.LINEAR);
            valueAnimatorOfInt.setDuration(this.fadeDuration);
            AuthRippleView$fadeDwellRipple$1$1 authRippleView$fadeDwellRipple$1$1 = new AuthRippleView$fadeDwellRipple$1$1(i);
            authRippleView$fadeDwellRipple$1$1.this$0 = this;
            VarHandle.storeStoreFence();
            valueAnimatorOfInt.addUpdateListener(authRippleView$fadeDwellRipple$1$1);
            valueAnimatorOfInt.addListener(new AuthRippleView$fadeDwellRipple$1$2(this, i));
            valueAnimatorOfInt.start();
            this.fadeDwellAnimator = valueAnimatorOfInt;
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.drawDwell) {
            float progress = (1.0f - ((1.0f - this.dwellShader.getProgress()) * ((1.0f - this.dwellShader.getProgress()) * (1.0f - this.dwellShader.getProgress())))) * this.dwellRadius * 2.0f;
            Point point = this.dwellOrigin;
            canvas.drawCircle(point.x, point.y, progress, this.dwellPaint);
        }
        if (this.drawRipple) {
            Point point2 = this.origin;
            canvas.drawCircle(point2.x, point2.y, this.rippleShader.getRippleSize().getCurrentWidth(), this.ripplePaint);
        }
    }

    public final void resetDwellAlpha() {
        DwellRippleShader dwellRippleShader = this.dwellShader;
        dwellRippleShader.setColor(ColorUtils.setAlphaComponent(dwellRippleShader.getColor(), 255));
    }

    public final void retractDwellRipple() {
        Animator animator;
        Animator animator2 = this.retractDwellAnimator;
        int i = 1;
        if (animator2 == null || !animator2.isRunning()) {
            Animator animator3 = this.fadeDwellAnimator;
            if ((animator3 == null || !animator3.isRunning()) && (animator = this.dwellPulseOutAnimator) != null && animator.isRunning()) {
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.dwellShader.getProgress(), 0.0f);
                valueAnimatorOfFloat.setInterpolator(this.retractInterpolator);
                valueAnimatorOfFloat.setDuration(this.retractDuration);
                AuthRippleView$fadeDwellRipple$1$1 authRippleView$fadeDwellRipple$1$1 = new AuthRippleView$fadeDwellRipple$1$1(2);
                authRippleView$fadeDwellRipple$1$1.this$0 = this;
                VarHandle.storeStoreFence();
                valueAnimatorOfFloat.addUpdateListener(authRippleView$fadeDwellRipple$1$1);
                ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(255, 0);
                valueAnimatorOfInt.setInterpolator(Interpolators.LINEAR);
                valueAnimatorOfInt.setDuration(this.retractDuration);
                AuthRippleView$fadeDwellRipple$1$1 authRippleView$fadeDwellRipple$1$12 = new AuthRippleView$fadeDwellRipple$1$1(i);
                authRippleView$fadeDwellRipple$1$12.this$0 = this;
                VarHandle.storeStoreFence();
                valueAnimatorOfInt.addUpdateListener(authRippleView$fadeDwellRipple$1$12);
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfInt);
                animatorSet.addListener(new AuthRippleView$fadeDwellRipple$1$2(this, i));
                animatorSet.start();
                this.retractDwellAnimator = animatorSet;
            }
        }
    }

    public final void setFingerprintSensorLocation(Point point, float f) {
        setOrigin(point);
        setRadius(ComparisonsKt___ComparisonsJvmKt.maxOf(point.x, point.y, getWidth() - point.x, getHeight() - point.y));
        setDwellOrigin(point);
        setDwellRadius(f * 1.5f);
    }

    public final void setLockScreenColor(int i) {
        this.lockScreenColorVal = i;
        this.rippleShader.setColor(ColorUtils.setAlphaComponent(i, 62));
    }

    public final void setSensorLocation(Point point) {
        setOrigin(point);
        setRadius(ComparisonsKt___ComparisonsJvmKt.maxOf(point.x, point.y, getWidth() - point.x, getHeight() - point.y));
    }

    public final void startDwellRipple(boolean z) {
        Animator animator = this.unlockedRippleAnimator;
        if (animator == null || !animator.isRunning()) {
            Animator animator2 = this.dwellPulseOutAnimator;
            if (animator2 == null || !animator2.isRunning()) {
                DwellRippleShader dwellRippleShader = this.dwellShader;
                if (z) {
                    dwellRippleShader.setColor(-1);
                } else {
                    dwellRippleShader.setColor(this.lockScreenColorVal);
                }
                resetDwellAlpha();
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 0.8f);
                valueAnimatorOfFloat.setInterpolator(Interpolators.LINEAR);
                valueAnimatorOfFloat.setDuration(this.dwellPulseDuration);
                AuthRippleView$fadeDwellRipple$1$1 authRippleView$fadeDwellRipple$1$1 = new AuthRippleView$fadeDwellRipple$1$1(3);
                authRippleView$fadeDwellRipple$1$1.this$0 = this;
                VarHandle.storeStoreFence();
                valueAnimatorOfFloat.addUpdateListener(authRippleView$fadeDwellRipple$1$1);
                ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.8f, 1.0f);
                valueAnimatorOfFloat2.setInterpolator(Interpolators.LINEAR_OUT_SLOW_IN);
                valueAnimatorOfFloat2.setDuration(this.dwellExpandDuration);
                AuthRippleView$fadeDwellRipple$1$1 authRippleView$fadeDwellRipple$1$12 = new AuthRippleView$fadeDwellRipple$1$1(4);
                authRippleView$fadeDwellRipple$1$12.this$0 = this;
                VarHandle.storeStoreFence();
                valueAnimatorOfFloat2.addUpdateListener(authRippleView$fadeDwellRipple$1$12);
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playSequentially(valueAnimatorOfFloat, valueAnimatorOfFloat2);
                animatorSet.addListener(new AuthRippleView$fadeDwellRipple$1$2(this, 2));
                animatorSet.start();
                this.dwellPulseOutAnimator = animatorSet;
            }
        }
    }

    public final void startUnlockedRipple(final Runnable runnable) {
        Animator animator = this.unlockedRippleAnimator;
        if (animator != null) {
            animator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(800L);
        AuthRippleView$fadeDwellRipple$1$1 authRippleView$fadeDwellRipple$1$1 = new AuthRippleView$fadeDwellRipple$1$1(5);
        authRippleView$fadeDwellRipple$1$1.this$0 = this;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(authRippleView$fadeDwellRipple$1$1);
        valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.android.systemui.biometrics.AuthRippleView$startUnlockedRipple$1$1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator2) {
                Runnable runnable2 = runnable;
                if (runnable2 != null) {
                    runnable2.run();
                }
                AuthRippleView authRippleView = this.this$0;
                authRippleView.drawRipple = false;
                authRippleView.setVisibility(8);
                this.this$0.unlockedRippleAnimator = null;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator2) {
                AuthRippleView authRippleView = this.this$0;
                authRippleView.drawRipple = true;
                authRippleView.setVisibility(0);
            }
        });
        this.unlockedRippleAnimator = valueAnimatorOfFloat;
        valueAnimatorOfFloat.start();
    }
}
