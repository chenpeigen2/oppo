package com.android.systemui.media.controls.ui.drawable;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.os.Trace;
import android.util.MathUtils;
import com.android.app.animation.Interpolators;
import com.android.app.tracing.TraceUtilsKt;
import com.android.internal.graphics.ColorUtils;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class SquigglyProgress extends Drawable {
    public boolean animate;
    private ValueAnimator heightAnimator;
    public float heightFraction;
    public long lastFrameTime;
    public float lineAmplitude;
    private final Paint linePaint;
    public final float matchedWaveEndpoint;
    public final float minWaveEndpoint;
    private final Path path;
    public float phaseOffset;
    public float phaseSpeed;
    public float strokeWidth;
    public boolean transitionEnabled;
    public final float transitionPeriods;
    public float waveLength;
    private final Paint wavePaint;

    public SquigglyProgress() {
        Paint paint = new Paint();
        this.wavePaint = paint;
        Paint paint2 = new Paint();
        this.linePaint = paint2;
        this.path = new Path();
        this.lastFrameTime = -1L;
        this.transitionPeriods = 1.5f;
        this.minWaveEndpoint = 0.2f;
        this.matchedWaveEndpoint = 0.6f;
        this.transitionEnabled = true;
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        paint2.setStrokeCap(cap);
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        paint.setStyle(style);
        paint2.setAlpha(77);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        String str = Trace.isTagEnabled(4096L) ? "SquigglyProgress#draw" : null;
        boolean z = str != null;
        if (z) {
            TraceUtilsKt.beginSlice(4096L, str);
        }
        try {
            drawTraced(canvas);
        } finally {
            if (z) {
                Trace.traceEnd(4096L);
            }
        }
    }

    public final void drawTraced(Canvas canvas) {
        if (this.animate) {
            invalidateSelf();
            long jUptimeMillis = SystemClock.uptimeMillis();
            this.phaseOffset = ((((jUptimeMillis - this.lastFrameTime) / 1000.0f) * this.phaseSpeed) + this.phaseOffset) % this.waveLength;
            this.lastFrameTime = jUptimeMillis;
        }
        float level = getLevel() / 10000.0f;
        float fWidth = getBounds().width();
        float f = fWidth * level;
        if (this.transitionEnabled) {
            float f2 = this.matchedWaveEndpoint;
            if (level <= f2) {
                level = MathUtils.lerp(this.minWaveEndpoint, f2, MathUtils.lerpInv(0.0f, f2, level));
            }
        }
        float f3 = level * fWidth;
        float f4 = (-this.phaseOffset) - (this.waveLength / 2.0f);
        float f5 = this.transitionEnabled ? fWidth : f3;
        SquigglyProgress$$ExternalSyntheticLambda0 squigglyProgress$$ExternalSyntheticLambda0 = new SquigglyProgress$$ExternalSyntheticLambda0();
        squigglyProgress$$ExternalSyntheticLambda0.f$0 = this;
        squigglyProgress$$ExternalSyntheticLambda0.f$1 = f3;
        VarHandle.storeStoreFence();
        this.path.rewind();
        this.path.moveTo(f4, 0.0f);
        float f6 = 1.0f;
        float fFloatValue = ((Number) squigglyProgress$$ExternalSyntheticLambda0.invoke(Float.valueOf(f4), Float.valueOf(1.0f))).floatValue();
        float f7 = this.waveLength / 2.0f;
        float f8 = fFloatValue;
        float f9 = f4;
        while (f9 < f5) {
            f6 = -f6;
            float f10 = f9 + f7;
            float f11 = (f7 / 2.0f) + f9;
            float fFloatValue2 = ((Number) squigglyProgress$$ExternalSyntheticLambda0.invoke(Float.valueOf(f10), Float.valueOf(f6))).floatValue();
            this.path.cubicTo(f11, f8, f11, fFloatValue2, f10, fFloatValue2);
            f8 = fFloatValue2;
            f9 = f10;
        }
        float f12 = this.lineAmplitude + this.strokeWidth;
        canvas.save();
        canvas.translate(getBounds().left, getBounds().centerY());
        canvas.save();
        float f13 = (-1.0f) * f12;
        canvas.clipRect(0.0f, f13, f, f12);
        canvas.drawPath(this.path, this.wavePaint);
        canvas.restore();
        if (this.transitionEnabled) {
            canvas.save();
            canvas.clipRect(f, f13, fWidth, f12);
            canvas.drawPath(this.path, this.linePaint);
            canvas.restore();
        } else {
            canvas.drawLine(f, 0.0f, fWidth, 0.0f, this.linePaint);
        }
        canvas.drawPoint(0.0f, ((float) Math.cos((Math.abs(f4) / this.waveLength) * 6.2831855f)) * this.lineAmplitude * this.heightFraction, this.wavePaint);
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.wavePaint.getAlpha();
    }

    public final boolean getAnimate() {
        return this.animate;
    }

    public final float getLineAmplitude() {
        return this.lineAmplitude;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public final float getPhaseSpeed() {
        return this.phaseSpeed;
    }

    public final float getStrokeWidth() {
        return this.strokeWidth;
    }

    public final boolean getTransitionEnabled() {
        return this.transitionEnabled;
    }

    public final float getWaveLength() {
        return this.waveLength;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLevelChange(int i) {
        return this.animate;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        updateColors(this.wavePaint.getColor(), i);
    }

    public final void setAnimate(boolean z) {
        if (this.animate == z) {
            return;
        }
        this.animate = z;
        if (z) {
            this.lastFrameTime = SystemClock.uptimeMillis();
        }
        ValueAnimator valueAnimator = this.heightAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.heightFraction, this.animate ? 1.0f : 0.0f);
        if (this.animate) {
            valueAnimatorOfFloat.setStartDelay(60L);
            valueAnimatorOfFloat.setDuration(800L);
            valueAnimatorOfFloat.setInterpolator(Interpolators.EMPHASIZED_DECELERATE);
        } else {
            valueAnimatorOfFloat.setDuration(550L);
            valueAnimatorOfFloat.setInterpolator(Interpolators.STANDARD_DECELERATE);
        }
        SquigglyProgress$animate$1$1 squigglyProgress$animate$1$1 = new SquigglyProgress$animate$1$1();
        squigglyProgress$animate$1$1.this$0 = this;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(squigglyProgress$animate$1$1);
        valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.android.systemui.media.controls.ui.drawable.SquigglyProgress$animate$1$2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                this.this$0.heightAnimator = null;
            }
        });
        valueAnimatorOfFloat.start();
        this.heightAnimator = valueAnimatorOfFloat;
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.wavePaint.setColorFilter(colorFilter);
        this.linePaint.setColorFilter(colorFilter);
    }

    public final void setLineAmplitude(float f) {
        this.lineAmplitude = f;
    }

    public final void setPhaseSpeed(float f) {
        this.phaseSpeed = f;
    }

    public final void setStrokeWidth(float f) {
        if (this.strokeWidth == f) {
            return;
        }
        this.strokeWidth = f;
        this.wavePaint.setStrokeWidth(f);
        this.linePaint.setStrokeWidth(f);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i) {
        updateColors(i, getAlpha());
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        if (colorStateList == null) {
            return;
        }
        updateColors(colorStateList.getDefaultColor(), getAlpha());
    }

    public final void setTransitionEnabled(boolean z) {
        this.transitionEnabled = z;
        invalidateSelf();
    }

    public final void setWaveLength(float f) {
        this.waveLength = f;
    }

    public final void updateColors(int i, int i2) {
        this.wavePaint.setColor(ColorUtils.setAlphaComponent(i, i2));
        this.linePaint.setColor(ColorUtils.setAlphaComponent(i, (int) ((i2 / 255.0f) * 77.0f)));
    }
}
