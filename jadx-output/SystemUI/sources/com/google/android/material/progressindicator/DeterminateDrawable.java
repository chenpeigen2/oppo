package com.google.android.material.progressindicator;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.ContentResolver;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.provider.Settings;
import androidx.core.math.MathUtils;
import androidx.dynamicanimation.animation.FloatPropertyCompat;
import androidx.dynamicanimation.animation.SpringAnimation;
import androidx.dynamicanimation.animation.SpringForce;
import com.android.systemui.R;
import com.google.android.material.animation.AnimationUtils;
import com.google.android.material.motion.MotionUtils;
import com.google.android.material.progressindicator.DrawingDelegate;
import com.oplus.systemui.volume.observer.VolumeSettingsValueProxy;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class DeterminateDrawable extends DrawableWithAnimatedVisibilityChange {
    public static final AnonymousClass1 INDICATOR_LENGTH_IN_LEVEL = new AnonymousClass1("indicatorLevel");
    public final DrawingDelegate.ActiveIndicator activeIndicator;
    public ValueAnimator amplitudeAnimator;
    public TimeInterpolator amplitudeInterpolator;
    public TimeInterpolator amplitudeOffInterpolator;
    public TimeInterpolator amplitudeOnInterpolator;
    public DrawingDelegate drawingDelegate;
    public final ValueAnimator phaseAnimator;
    public boolean skipAnimationOnLevelChange;
    public final SpringAnimation springAnimation;
    public final SpringForce springForce;
    public float targetAmplitudeFraction;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.google.android.material.progressindicator.DeterminateDrawable$1, reason: invalid class name */
    public final class AnonymousClass1 extends FloatPropertyCompat {
        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public final float getValue(Object obj) {
            return ((DeterminateDrawable) obj).getIndicatorFraction() * 10000.0f;
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public final void setValue(Object obj, float f) {
            DeterminateDrawable determinateDrawable = (DeterminateDrawable) obj;
            determinateDrawable.setIndicatorFraction(f / 10000.0f);
            DeterminateDrawable.access$200(determinateDrawable, (int) f);
        }
    }

    public DeterminateDrawable(Context context, BaseProgressIndicatorSpec baseProgressIndicatorSpec, DrawingDelegate drawingDelegate) {
        super(context, baseProgressIndicatorSpec);
        this.skipAnimationOnLevelChange = false;
        setDrawingDelegate(drawingDelegate);
        DrawingDelegate.ActiveIndicator activeIndicator = new DrawingDelegate.ActiveIndicator();
        this.activeIndicator = activeIndicator;
        activeIndicator.isDeterminate = true;
        SpringForce springForce = new SpringForce();
        this.springForce = springForce;
        springForce.setDampingRatio(1.0f);
        springForce.setStiffness(50.0f);
        SpringAnimation springAnimation = new SpringAnimation(INDICATOR_LENGTH_IN_LEVEL, this);
        this.springAnimation = springAnimation;
        springAnimation.setSpring(springForce);
        ValueAnimator valueAnimator = new ValueAnimator();
        this.phaseAnimator = valueAnimator;
        valueAnimator.setDuration(1000L);
        valueAnimator.setFloatValues(0.0f, 1.0f);
        valueAnimator.setRepeatCount(-1);
        DeterminateDrawable$$ExternalSyntheticLambda1 determinateDrawable$$ExternalSyntheticLambda1 = new DeterminateDrawable$$ExternalSyntheticLambda1();
        determinateDrawable$$ExternalSyntheticLambda1.f$0 = this;
        determinateDrawable$$ExternalSyntheticLambda1.f$1 = baseProgressIndicatorSpec;
        VarHandle.storeStoreFence();
        valueAnimator.addUpdateListener(determinateDrawable$$ExternalSyntheticLambda1);
        if (baseProgressIndicatorSpec.hasWavyEffect(true) && baseProgressIndicatorSpec.waveSpeed != 0) {
            valueAnimator.start();
        }
        setGrowFraction(1.0f);
    }

    public static void access$200(DeterminateDrawable determinateDrawable, int i) {
        if (determinateDrawable.baseSpec.hasWavyEffect(true)) {
            if (determinateDrawable.amplitudeAnimator == null) {
                Context context = determinateDrawable.context;
                TimeInterpolator timeInterpolator = AnimationUtils.LINEAR_INTERPOLATOR;
                determinateDrawable.amplitudeOnInterpolator = MotionUtils.resolveThemeInterpolator(context, R.attr.motionEasingStandardInterpolator, timeInterpolator);
                determinateDrawable.amplitudeOffInterpolator = MotionUtils.resolveThemeInterpolator(determinateDrawable.context, R.attr.motionEasingEmphasizedAccelerateInterpolator, timeInterpolator);
                ValueAnimator valueAnimator = new ValueAnimator();
                determinateDrawable.amplitudeAnimator = valueAnimator;
                valueAnimator.setDuration(500L);
                determinateDrawable.amplitudeAnimator.setFloatValues(0.0f, 1.0f);
                determinateDrawable.amplitudeAnimator.setInterpolator(null);
                ValueAnimator valueAnimator2 = determinateDrawable.amplitudeAnimator;
                DeterminateDrawable$$ExternalSyntheticLambda0 determinateDrawable$$ExternalSyntheticLambda0 = new DeterminateDrawable$$ExternalSyntheticLambda0();
                determinateDrawable$$ExternalSyntheticLambda0.f$0 = determinateDrawable;
                VarHandle.storeStoreFence();
                valueAnimator2.addUpdateListener(determinateDrawable$$ExternalSyntheticLambda0);
            }
            float f = i;
            float f2 = (f < 1000.0f || f > 9000.0f) ? 0.0f : 1.0f;
            float f3 = determinateDrawable.targetAmplitudeFraction;
            ValueAnimator valueAnimator3 = determinateDrawable.amplitudeAnimator;
            if (f2 == f3) {
                if (valueAnimator3.isRunning()) {
                    return;
                }
                determinateDrawable.setAmplitudeFraction(f2);
                return;
            }
            if (valueAnimator3.isRunning()) {
                determinateDrawable.amplitudeAnimator.cancel();
            }
            determinateDrawable.targetAmplitudeFraction = f2;
            if (f2 == 1.0f) {
                determinateDrawable.amplitudeInterpolator = determinateDrawable.amplitudeOnInterpolator;
                determinateDrawable.amplitudeAnimator.start();
            } else {
                determinateDrawable.amplitudeInterpolator = determinateDrawable.amplitudeOffInterpolator;
                determinateDrawable.amplitudeAnimator.reverse();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getIndicatorFraction() {
        return this.activeIndicator.endFraction;
    }

    private void setAmplitudeFraction(float f) {
        this.activeIndicator.amplitudeFraction = f;
        invalidateSelf();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setIndicatorFraction(float f) {
        this.activeIndicator.endFraction = f;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        if (!getBounds().isEmpty() && isVisible() && canvas.getClipBounds(this.clipBounds)) {
            canvas.save();
            DrawingDelegate drawingDelegate = this.drawingDelegate;
            Rect bounds = getBounds();
            float growFraction = getGrowFraction();
            boolean zIsShowing = isShowing();
            boolean zIsHiding = isHiding();
            drawingDelegate.spec.validateSpec();
            drawingDelegate.adjustCanvas(canvas, bounds, growFraction, zIsShowing, zIsHiding);
            this.activeIndicator.phaseFraction = getPhaseFraction();
            this.paint.setStyle(Paint.Style.FILL);
            this.paint.setAntiAlias(true);
            DrawingDelegate.ActiveIndicator activeIndicator = this.activeIndicator;
            BaseProgressIndicatorSpec baseProgressIndicatorSpec = this.baseSpec;
            activeIndicator.color = baseProgressIndicatorSpec.indicatorColors[0];
            int iClamp = baseProgressIndicatorSpec.indicatorTrackGapSize;
            DrawingDelegate drawingDelegate2 = this.drawingDelegate;
            if (iClamp > 0) {
                if (!(drawingDelegate2 instanceof LinearDrawingDelegate)) {
                    iClamp = (int) ((MathUtils.clamp(getIndicatorFraction(), 0.0f, 0.01f) * iClamp) / 0.01f);
                }
                this.drawingDelegate.fillTrack(canvas, this.paint, getIndicatorFraction(), 1.0f, this.baseSpec.trackColor, getAlpha(), iClamp);
            } else {
                drawingDelegate2.fillTrack(canvas, this.paint, 0.0f, 1.0f, baseProgressIndicatorSpec.trackColor, getAlpha(), 0);
            }
            this.drawingDelegate.fillIndicator(canvas, this.paint, this.activeIndicator, getAlpha());
            this.drawingDelegate.drawStopIndicator(this.baseSpec.indicatorColors[0], getAlpha(), canvas, this.paint);
            canvas.restore();
        }
    }

    @Override // com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getAlpha() {
        return super.getAlpha();
    }

    public DrawingDelegate getDrawingDelegate() {
        return this.drawingDelegate;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.drawingDelegate.getPreferredHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.drawingDelegate.getPreferredWidth();
    }

    @Override // com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getOpacity() {
        return super.getOpacity();
    }

    @Override // android.graphics.drawable.Drawable
    public final void jumpToCurrentState() {
        this.springAnimation.skipToEnd();
        setIndicatorFraction(getLevel() / 10000.0f);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLevelChange(int i) {
        float f = i;
        float f2 = (f < 1000.0f || f > 9000.0f) ? 0.0f : 1.0f;
        boolean z = this.skipAnimationOnLevelChange;
        SpringAnimation springAnimation = this.springAnimation;
        if (!z) {
            springAnimation.setStartValue(getIndicatorFraction() * 10000.0f);
            this.springAnimation.animateToFinalPosition(f);
            return true;
        }
        springAnimation.skipToEnd();
        setIndicatorFraction(f / 10000.0f);
        setAmplitudeFraction(f2);
        return true;
    }

    @Override // com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setAlpha(int i) {
        super.setAlpha(i);
    }

    @Override // com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setColorFilter(ColorFilter colorFilter) {
        super.setColorFilter(colorFilter);
    }

    public void setDrawingDelegate(DrawingDelegate drawingDelegate) {
        this.drawingDelegate = drawingDelegate;
    }

    public void setEnforcedDrawing(boolean z) {
        if (z && !this.phaseAnimator.isRunning()) {
            this.phaseAnimator.start();
        } else {
            if (z || !this.phaseAnimator.isRunning()) {
                return;
            }
            this.phaseAnimator.cancel();
        }
    }

    public void setLevelByFraction(float f) {
        setLevel((int) (f * 10000.0f));
    }

    @Override // com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange
    public final boolean setVisibleInternal(boolean z, boolean z2, boolean z3) {
        boolean visibleInternal = super.setVisibleInternal(z, z2, z3);
        AnimatorDurationScaleProvider animatorDurationScaleProvider = this.animatorDurationScaleProvider;
        ContentResolver contentResolver = this.context.getContentResolver();
        animatorDurationScaleProvider.getClass();
        float f = Settings.Global.getFloat(contentResolver, VolumeSettingsValueProxy.SETTINGS_ANIMATION_SCALE, 1.0f);
        if (f == 0.0f) {
            this.skipAnimationOnLevelChange = true;
            return visibleInternal;
        }
        this.skipAnimationOnLevelChange = false;
        this.springForce.setStiffness(50.0f / f);
        return visibleInternal;
    }
}
