package com.google.android.material.progressindicator;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.ContentResolver;
import android.content.Context;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.provider.Settings;
import android.util.Property;
import androidx.vectordrawable.graphics.drawable.Animatable2Compat;
import com.google.android.material.animation.AnimationUtils;
import com.oplus.systemui.volume.observer.VolumeSettingsValueProxy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class DrawableWithAnimatedVisibilityChange extends Drawable implements Animatable2Compat {
    public static final AnonymousClass3 GROW_FRACTION = new AnonymousClass3(Float.class, "growFraction");
    public List animationCallbacks;
    public final BaseProgressIndicatorSpec baseSpec;
    public final Context context;
    public float growFraction;
    public ValueAnimator hideAnimator;
    public boolean ignoreCallbacks;
    public Animatable2Compat.AnimationCallback internalAnimationCallback;
    public float mockGrowFraction;
    public boolean mockHideAnimationRunning;
    public boolean mockShowAnimationRunning;
    public ValueAnimator showAnimator;
    public int totalAlpha;
    public float mockPhaseFraction = -1.0f;
    public final Paint paint = new Paint();
    public final Rect clipBounds = new Rect();
    public AnimatorDurationScaleProvider animatorDurationScaleProvider = new AnimatorDurationScaleProvider();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange$1, reason: invalid class name */
    public final class AnonymousClass1 extends AnimatorListenerAdapter {
        public final /* synthetic */ int $r8$classId;
        public final /* synthetic */ DrawableWithAnimatedVisibilityChange this$0;

        public /* synthetic */ AnonymousClass1(DrawableWithAnimatedVisibilityChange drawableWithAnimatedVisibilityChange, int i) {
            this.$r8$classId = i;
            this.this$0 = drawableWithAnimatedVisibilityChange;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            switch (this.$r8$classId) {
                case 1:
                    super.onAnimationEnd(animator);
                    DrawableWithAnimatedVisibilityChange.super.setVisible(false, false);
                    DrawableWithAnimatedVisibilityChange drawableWithAnimatedVisibilityChange = this.this$0;
                    Animatable2Compat.AnimationCallback animationCallback = drawableWithAnimatedVisibilityChange.internalAnimationCallback;
                    if (animationCallback != null) {
                        animationCallback.onAnimationEnd(drawableWithAnimatedVisibilityChange);
                    }
                    List list = drawableWithAnimatedVisibilityChange.animationCallbacks;
                    if (list != null && !drawableWithAnimatedVisibilityChange.ignoreCallbacks) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            ((Animatable2Compat.AnimationCallback) it.next()).onAnimationEnd(drawableWithAnimatedVisibilityChange);
                        }
                        break;
                    }
                    break;
                default:
                    super.onAnimationEnd(animator);
                    break;
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            switch (this.$r8$classId) {
                case 0:
                    super.onAnimationStart(animator);
                    DrawableWithAnimatedVisibilityChange drawableWithAnimatedVisibilityChange = this.this$0;
                    Animatable2Compat.AnimationCallback animationCallback = drawableWithAnimatedVisibilityChange.internalAnimationCallback;
                    if (animationCallback != null) {
                        animationCallback.onAnimationStart(drawableWithAnimatedVisibilityChange);
                    }
                    List list = drawableWithAnimatedVisibilityChange.animationCallbacks;
                    if (list != null && !drawableWithAnimatedVisibilityChange.ignoreCallbacks) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            ((Animatable2Compat.AnimationCallback) it.next()).onAnimationStart(drawableWithAnimatedVisibilityChange);
                        }
                        break;
                    }
                    break;
                default:
                    super.onAnimationStart(animator);
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange$3, reason: invalid class name */
    public final class AnonymousClass3 extends Property {
        @Override // android.util.Property
        public final Object get(Object obj) {
            return Float.valueOf(((DrawableWithAnimatedVisibilityChange) obj).getGrowFraction());
        }

        @Override // android.util.Property
        public final void set(Object obj, Object obj2) {
            ((DrawableWithAnimatedVisibilityChange) obj).setGrowFraction(((Float) obj2).floatValue());
        }
    }

    public DrawableWithAnimatedVisibilityChange(Context context, BaseProgressIndicatorSpec baseProgressIndicatorSpec) {
        this.context = context;
        this.baseSpec = baseProgressIndicatorSpec;
        setAlpha(255);
    }

    private void setHideAnimator(ValueAnimator valueAnimator) {
        ValueAnimator valueAnimator2 = this.hideAnimator;
        if (valueAnimator2 != null && valueAnimator2.isRunning()) {
            Path$$ExternalSyntheticBUOutline0.m("Cannot set hideAnimator while the current hideAnimator is running.");
        } else {
            this.hideAnimator = valueAnimator;
            valueAnimator.addListener(new AnonymousClass1(this, 1));
        }
    }

    private void setShowAnimator(ValueAnimator valueAnimator) {
        ValueAnimator valueAnimator2 = this.showAnimator;
        if (valueAnimator2 != null && valueAnimator2.isRunning()) {
            Path$$ExternalSyntheticBUOutline0.m("Cannot set showAnimator while the current showAnimator is running.");
        } else {
            this.showAnimator = valueAnimator;
            valueAnimator.addListener(new AnonymousClass1(this, 0));
        }
    }

    @Override // androidx.vectordrawable.graphics.drawable.Animatable2Compat
    public final void clearAnimationCallbacks() {
        this.animationCallbacks.clear();
        this.animationCallbacks = null;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.totalAlpha;
    }

    public float getGrowFraction() {
        BaseProgressIndicatorSpec baseProgressIndicatorSpec = this.baseSpec;
        if (baseProgressIndicatorSpec.showAnimationBehavior == 0 && baseProgressIndicatorSpec.hideAnimationBehavior == 0) {
            return 1.0f;
        }
        return (this.mockHideAnimationRunning || this.mockShowAnimationRunning) ? this.mockGrowFraction : this.growFraction;
    }

    public ValueAnimator getHideAnimator() {
        return this.hideAnimator;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public float getPhaseFraction() {
        float f = this.mockPhaseFraction;
        if (f > 0.0f) {
            return f;
        }
        boolean z = this instanceof DeterminateDrawable;
        if (this.baseSpec.hasWavyEffect(z) && this.baseSpec.waveSpeed != 0) {
            AnimatorDurationScaleProvider animatorDurationScaleProvider = this.animatorDurationScaleProvider;
            ContentResolver contentResolver = this.context.getContentResolver();
            animatorDurationScaleProvider.getClass();
            float f2 = Settings.Global.getFloat(contentResolver, VolumeSettingsValueProxy.SETTINGS_ANIMATION_SCALE, 1.0f);
            if (f2 > 0.0f) {
                BaseProgressIndicatorSpec baseProgressIndicatorSpec = this.baseSpec;
                float fUptimeMillis = (SystemClock.uptimeMillis() % r7) / ((int) ((((z ? baseProgressIndicatorSpec.wavelengthDeterminate : baseProgressIndicatorSpec.wavelengthIndeterminate) * 1000.0f) / baseProgressIndicatorSpec.waveSpeed) * f2));
                return fUptimeMillis < 0.0f ? (fUptimeMillis % 1.0f) + 1.0f : fUptimeMillis;
            }
        }
        return 0.0f;
    }

    public final boolean isHiding() {
        ValueAnimator valueAnimator = this.hideAnimator;
        return (valueAnimator != null && valueAnimator.isRunning()) || this.mockHideAnimationRunning;
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        return isShowing() || isHiding();
    }

    public final boolean isShowing() {
        ValueAnimator valueAnimator = this.showAnimator;
        return (valueAnimator != null && valueAnimator.isRunning()) || this.mockShowAnimationRunning;
    }

    @Override // androidx.vectordrawable.graphics.drawable.Animatable2Compat
    public final void registerAnimationCallback(Animatable2Compat.AnimationCallback animationCallback) {
        if (this.animationCallbacks == null) {
            this.animationCallbacks = new ArrayList();
        }
        if (this.animationCallbacks.contains(animationCallback)) {
            return;
        }
        this.animationCallbacks.add(animationCallback);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.totalAlpha = i;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.paint.setColorFilter(colorFilter);
        invalidateSelf();
    }

    public void setGrowFraction(float f) {
        if (this.growFraction != f) {
            this.growFraction = f;
            invalidateSelf();
        }
    }

    public void setInternalAnimationCallback(Animatable2Compat.AnimationCallback animationCallback) {
        this.internalAnimationCallback = animationCallback;
    }

    public void setMockHideAnimationRunning(boolean z, float f) {
        this.mockHideAnimationRunning = z;
        this.mockGrowFraction = f;
    }

    public void setMockPhaseFraction(float f) {
        this.mockPhaseFraction = f;
    }

    public void setMockShowAnimationRunning(boolean z, float f) {
        this.mockShowAnimationRunning = z;
        this.mockGrowFraction = f;
    }

    public final boolean setVisible(boolean z, boolean z2, boolean z3) {
        AnimatorDurationScaleProvider animatorDurationScaleProvider = this.animatorDurationScaleProvider;
        ContentResolver contentResolver = this.context.getContentResolver();
        animatorDurationScaleProvider.getClass();
        return setVisibleInternal(z, z2, z3 && Settings.Global.getFloat(contentResolver, VolumeSettingsValueProxy.SETTINGS_ANIMATION_SCALE, 1.0f) > 0.0f);
    }

    public boolean setVisibleInternal(boolean z, boolean z2, boolean z3) {
        if (this.showAnimator == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, GROW_FRACTION, 0.0f, 1.0f);
            this.showAnimator = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(500L);
            this.showAnimator.setInterpolator(AnimationUtils.FAST_OUT_SLOW_IN_INTERPOLATOR);
            setShowAnimator(this.showAnimator);
        }
        if (this.hideAnimator == null) {
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, GROW_FRACTION, 1.0f, 0.0f);
            this.hideAnimator = objectAnimatorOfFloat2;
            objectAnimatorOfFloat2.setDuration(500L);
            this.hideAnimator.setInterpolator(AnimationUtils.FAST_OUT_SLOW_IN_INTERPOLATOR);
            setHideAnimator(this.hideAnimator);
        }
        if (isVisible() || z) {
            ValueAnimator valueAnimator = z ? this.showAnimator : this.hideAnimator;
            ValueAnimator valueAnimator2 = z ? this.hideAnimator : this.showAnimator;
            if (!z3) {
                if (valueAnimator2.isRunning()) {
                    ValueAnimator[] valueAnimatorArr = new ValueAnimator[1];
                    boolean z4 = this.ignoreCallbacks;
                    this.ignoreCallbacks = true;
                    valueAnimator2.cancel();
                    this.ignoreCallbacks = z4;
                }
                if (valueAnimator.isRunning()) {
                    valueAnimator.end();
                } else {
                    ValueAnimator[] valueAnimatorArr2 = new ValueAnimator[1];
                    boolean z5 = this.ignoreCallbacks;
                    this.ignoreCallbacks = true;
                    valueAnimator.end();
                    this.ignoreCallbacks = z5;
                }
                return super.setVisible(z, false);
            }
            if (!valueAnimator.isRunning()) {
                boolean z6 = !z || super.setVisible(z, false);
                BaseProgressIndicatorSpec baseProgressIndicatorSpec = this.baseSpec;
                if (!z ? baseProgressIndicatorSpec.hideAnimationBehavior != 0 : baseProgressIndicatorSpec.showAnimationBehavior != 0) {
                    ValueAnimator[] valueAnimatorArr3 = new ValueAnimator[1];
                    boolean z7 = this.ignoreCallbacks;
                    this.ignoreCallbacks = true;
                    valueAnimator.end();
                    this.ignoreCallbacks = z7;
                    return z6;
                }
                if (z2 || !valueAnimator.isPaused()) {
                    valueAnimator.start();
                    return z6;
                }
                valueAnimator.resume();
                return z6;
            }
        }
        return false;
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        setVisibleInternal(true, true, false);
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        setVisibleInternal(false, true, false);
    }

    public final boolean unregisterAnimationCallback(Animatable2Compat.AnimationCallback animationCallback) {
        List list = this.animationCallbacks;
        if (list == null || !list.contains(animationCallback)) {
            return false;
        }
        this.animationCallbacks.remove(animationCallback);
        if (!this.animationCallbacks.isEmpty()) {
            return true;
        }
        this.animationCallbacks = null;
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z, boolean z2) {
        return setVisible(z, z2, true);
    }
}
