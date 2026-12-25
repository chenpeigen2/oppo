package com.oplus.anim.utils;

import android.animation.Animator;
import android.graphics.PointF;
import android.view.Choreographer;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.oplus.anim.EffectiveAnimationComposition;
import com.oplus.anim.L;
import com.oplus.wrapper.os.Trace;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class EffectiveValueAnimator extends BaseAnimator implements Choreographer.FrameCallback {
    public EffectiveAnimationComposition composition;
    public String createCallers;
    public float frame;
    public float frameRaw;
    public long lastFrameTimeNs;
    public float maxFrame;
    public float minFrame;
    public int repeatCount;
    public boolean running;
    public float speed;
    public boolean speedReversedForRepeatMode;
    public boolean useCompositionFrameRate;

    private float getFrameDurationNs() {
        EffectiveAnimationComposition effectiveAnimationComposition = this.composition;
        if (effectiveAnimationComposition == null) {
            return Float.MAX_VALUE;
        }
        return (1.0E9f / effectiveAnimationComposition.getFrameRate()) / Math.abs(this.speed);
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final void cancel() {
        markEnd();
        Iterator it = ((CopyOnWriteArraySet) this.listeners).iterator();
        while (it.hasNext()) {
            ((Animator.AnimatorListener) it.next()).onAnimationCancel(this);
        }
        notifyEnd(isReversed());
        removeFrameCallback(true);
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        boolean z = false;
        if (this.running) {
            removeFrameCallback(false);
            Choreographer.getInstance().postFrameCallback(this);
        }
        if (this.composition == null || !this.running) {
            return;
        }
        L.beginSection("LottieValueAnimator#doFrame");
        float frameDurationNs = (this.lastFrameTimeNs != 0 ? j - r2 : 0L) / getFrameDurationNs();
        float f = this.frameRaw;
        if (isReversed()) {
            frameDurationNs = -frameDurationNs;
        }
        float f2 = f + frameDurationNs;
        float minFrame = getMinFrame();
        float maxFrame = getMaxFrame();
        PointF pointF = MiscUtils.pathFromDataCurrentPoint;
        if (f2 >= minFrame && f2 <= maxFrame) {
            z = true;
        }
        float f3 = this.frameRaw;
        float fClamp = MiscUtils.clamp(f2, getMinFrame(), getMaxFrame());
        this.frameRaw = fClamp;
        if (this.useCompositionFrameRate) {
            fClamp = (float) Math.floor(fClamp);
        }
        this.frame = fClamp;
        this.lastFrameTimeNs = j;
        if (!this.useCompositionFrameRate || this.frameRaw != f3) {
            notifyUpdate();
        }
        if (!z) {
            if (getRepeatCount() == -1 || this.repeatCount < getRepeatCount()) {
                markStart();
                Iterator it = ((CopyOnWriteArraySet) this.listeners).iterator();
                while (it.hasNext()) {
                    ((Animator.AnimatorListener) it.next()).onAnimationRepeat(this);
                }
                this.repeatCount++;
                if (getRepeatMode() == 2) {
                    this.speedReversedForRepeatMode = !this.speedReversedForRepeatMode;
                    setSpeed(-getSpeed());
                } else {
                    float maxFrame2 = isReversed() ? getMaxFrame() : getMinFrame();
                    this.frameRaw = maxFrame2;
                    this.frame = maxFrame2;
                }
                this.lastFrameTimeNs = j;
            } else {
                float minFrame2 = this.speed < 0.0f ? getMinFrame() : getMaxFrame();
                this.frameRaw = minFrame2;
                this.frame = minFrame2;
                removeFrameCallback(true);
                markEnd();
                notifyEnd(isReversed());
            }
        }
        if (this.composition != null) {
            float f4 = this.frame;
            float f5 = this.minFrame;
            if (f4 < f5 || f4 > this.maxFrame) {
                throw new IllegalStateException(String.format("Frame must be [%f,%f]. It is %f", Float.valueOf(f5), Float.valueOf(this.maxFrame), Float.valueOf(this.frame)));
            }
        }
        L.endSection("LottieValueAnimator#doFrame");
    }

    @Override // android.animation.ValueAnimator
    public float getAnimatedFraction() {
        float minFrame;
        float maxFrame;
        float minFrame2;
        if (this.composition == null) {
            return 0.0f;
        }
        if (isReversed()) {
            minFrame = getMaxFrame() - this.frame;
            maxFrame = getMaxFrame();
            minFrame2 = getMinFrame();
        } else {
            minFrame = this.frame - getMinFrame();
            maxFrame = getMaxFrame();
            minFrame2 = getMinFrame();
        }
        return minFrame / (maxFrame - minFrame2);
    }

    @Override // android.animation.ValueAnimator
    public Object getAnimatedValue() {
        return Float.valueOf(getAnimatedValueAbsolute());
    }

    public float getAnimatedValueAbsolute() {
        EffectiveAnimationComposition effectiveAnimationComposition = this.composition;
        if (effectiveAnimationComposition == null) {
            return 0.0f;
        }
        return (this.frame - effectiveAnimationComposition.getStartFrame()) / (this.composition.getEndFrame() - this.composition.getStartFrame());
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public long getDuration() {
        EffectiveAnimationComposition effectiveAnimationComposition = this.composition;
        if (effectiveAnimationComposition == null) {
            return 0L;
        }
        return (long) effectiveAnimationComposition.getDuration();
    }

    public float getFrame() {
        return this.frame;
    }

    public float getMaxFrame() {
        EffectiveAnimationComposition effectiveAnimationComposition = this.composition;
        if (effectiveAnimationComposition == null) {
            return 0.0f;
        }
        float f = this.maxFrame;
        return f == 2.1474836E9f ? effectiveAnimationComposition.getEndFrame() : f;
    }

    public float getMinFrame() {
        EffectiveAnimationComposition effectiveAnimationComposition = this.composition;
        if (effectiveAnimationComposition == null) {
            return 0.0f;
        }
        float f = this.minFrame;
        return f == -2.1474836E9f ? effectiveAnimationComposition.getStartFrame() : f;
    }

    public float getSpeed() {
        return this.speed;
    }

    public final boolean isReversed() {
        return getSpeed() < 0.0f;
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final boolean isRunning() {
        return this.running;
    }

    public final void markEnd() {
        if (this.createCallers.isEmpty()) {
            return;
        }
        try {
            Trace.asyncTraceEnd(Trace.TRACE_TAG_VIEW, "lottie_animator", System.identityHashCode(this));
        } catch (Error | Exception unused) {
        }
    }

    public final void markStart() {
        if (this.createCallers.isEmpty()) {
            return;
        }
        try {
            long j = Trace.TRACE_TAG_VIEW;
            Trace.traceBegin(j, "AnimatorStart " + this.createCallers);
            Trace.traceEnd(j);
            Trace.asyncTraceBegin(j, "lottie_animator", System.identityHashCode(this));
        } catch (Error | Exception unused) {
        }
    }

    public final void removeFrameCallback(boolean z) {
        Choreographer.getInstance().removeFrameCallback(this);
        if (z) {
            this.running = false;
        }
    }

    public void setComposition(EffectiveAnimationComposition effectiveAnimationComposition) {
        boolean z = this.composition == null;
        this.composition = effectiveAnimationComposition;
        if (z) {
            setMinAndMaxFrames(Math.max(this.minFrame, effectiveAnimationComposition.getStartFrame()), Math.min(this.maxFrame, effectiveAnimationComposition.getEndFrame()));
        } else {
            setMinAndMaxFrames((int) effectiveAnimationComposition.getStartFrame(), (int) effectiveAnimationComposition.getEndFrame());
        }
        float f = this.frame;
        this.frame = 0.0f;
        this.frameRaw = 0.0f;
        setFrame((int) f);
        notifyUpdate();
    }

    public void setFrame(float f) {
        if (this.frameRaw == f) {
            return;
        }
        float fClamp = MiscUtils.clamp(f, getMinFrame(), getMaxFrame());
        this.frameRaw = fClamp;
        if (this.useCompositionFrameRate) {
            fClamp = (float) Math.floor(fClamp);
        }
        this.frame = fClamp;
        this.lastFrameTimeNs = 0L;
        notifyUpdate();
    }

    public void setMaxFrame(float f) {
        setMinAndMaxFrames(this.minFrame, f);
    }

    public final void setMinAndMaxFrames(float f, float f2) {
        if (f > f2) {
            Path$$ExternalSyntheticBUOutline0.m(ListPopupWindow$$ExternalSyntheticOutline0.m("minFrame (", f, ") must be <= maxFrame (", f2, ")"));
            return;
        }
        EffectiveAnimationComposition effectiveAnimationComposition = this.composition;
        float startFrame = effectiveAnimationComposition == null ? -3.4028235E38f : effectiveAnimationComposition.getStartFrame();
        EffectiveAnimationComposition effectiveAnimationComposition2 = this.composition;
        float endFrame = effectiveAnimationComposition2 == null ? Float.MAX_VALUE : effectiveAnimationComposition2.getEndFrame();
        float fClamp = MiscUtils.clamp(f, startFrame, endFrame);
        float fClamp2 = MiscUtils.clamp(f2, startFrame, endFrame);
        if (fClamp == this.minFrame && fClamp2 == this.maxFrame) {
            return;
        }
        this.minFrame = fClamp;
        this.maxFrame = fClamp2;
        setFrame((int) MiscUtils.clamp(this.frame, fClamp, fClamp2));
    }

    public void setMinFrame(int i) {
        setMinAndMaxFrames(i, (int) this.maxFrame);
    }

    @Override // android.animation.ValueAnimator
    public void setRepeatMode(int i) {
        super.setRepeatMode(i);
        if (i == 2 || !this.speedReversedForRepeatMode) {
            return;
        }
        this.speedReversedForRepeatMode = false;
        setSpeed(-getSpeed());
    }

    public void setSpeed(float f) {
        this.speed = f;
    }

    public void setUseCompositionFrameRate(boolean z) {
        this.useCompositionFrameRate = z;
    }
}
