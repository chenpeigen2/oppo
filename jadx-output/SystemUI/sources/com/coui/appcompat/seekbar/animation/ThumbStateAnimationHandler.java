package com.coui.appcompat.seekbar.animation;

import androidx.appcompat.graphics.drawable.DrawerArrowDrawable$$ExternalSyntheticOutline0;
import androidx.dynamicanimation.animation.FloatValueHolder;
import androidx.recyclerview.widget.ChildHelper$$ExternalSyntheticOutline0;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringForce;
import com.coui.appcompat.seekbar.COUIIntentSeekBar;
import com.coui.appcompat.seekbar.COUIIntentSeekBar$mThumbStateCallback$1;
import com.coui.appcompat.seekbar.core.SeekBarState;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ThumbStateAnimationHandler {
    public static final Companion Companion = new Companion();
    private final Callback callback;
    public float fromRadius;
    public float lastEnlargeFraction;
    public boolean pendingShrink;
    private COUISpringAnimation springAnim;
    private final SeekBarState state;
    public float toRadius;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public interface Callback {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final class Companion {
    }

    /* renamed from: $r8$lambda$tSBH9H-hz0ZNjnWLSLNugHpPWSI, reason: not valid java name */
    public static void m8924$r8$lambda$tSBH9Hhz0ZNjnWLSLNugHpPWSI(ThumbStateAnimationHandler thumbStateAnimationHandler, float f) {
        SeekBarState seekBarState = thumbStateAnimationHandler.state;
        float f2 = thumbStateAnimationHandler.fromRadius;
        float fM = DrawerArrowDrawable$$ExternalSyntheticOutline0.m(thumbStateAnimationHandler.toRadius, f2, f / 10000.0f, f2);
        if (fM < 0.0f) {
            fM = 0.0f;
        }
        seekBarState.setCurThumbRadius(fM);
        ((COUIIntentSeekBar$mThumbStateCallback$1) thumbStateAnimationHandler.callback).this$0.invalidate();
    }

    public ThumbStateAnimationHandler(SeekBarState seekBarState, Callback callback) {
        this.state = seekBarState;
        this.callback = callback;
    }

    public final void cancel() {
        COUISpringAnimation cOUISpringAnimation = this.springAnim;
        if (cOUISpringAnimation == null || !cOUISpringAnimation.mRunning) {
            return;
        }
        cOUISpringAnimation.cancel();
    }

    public final void checkPendingShrink(float f) {
        if (this.pendingShrink && f < this.lastEnlargeFraction) {
            this.pendingShrink = false;
            COUIIntentSeekBar cOUIIntentSeekBar = ((COUIIntentSeekBar$mThumbStateCallback$1) this.callback).this$0;
            COUIIntentSeekBar.Companion companion = COUIIntentSeekBar.Companion;
            cOUIIntentSeekBar.executeThumbReleaseAfterDrag();
        }
        this.lastEnlargeFraction = f;
    }

    public final float getLastEnlargeFraction() {
        return this.lastEnlargeFraction;
    }

    public final boolean getPendingShrink() {
        return this.pendingShrink;
    }

    public final boolean isRunning() {
        COUISpringAnimation cOUISpringAnimation = this.springAnim;
        return cOUISpringAnimation != null && cOUISpringAnimation.mRunning;
    }

    public final void setLastEnlargeFraction(float f) {
        this.lastEnlargeFraction = f;
    }

    public final void setPendingShrink(boolean z) {
        this.pendingShrink = z;
    }

    public final void startTransition(float f, float f2, boolean z) {
        COUIIntentSeekBar cOUIIntentSeekBar = ((COUIIntentSeekBar$mThumbStateCallback$1) this.callback).this$0;
        COUIIntentSeekBar.Companion companion = COUIIntentSeekBar.Companion;
        IAnimationHandler mAnimationHandler = cOUIIntentSeekBar.getMAnimationHandler();
        if (mAnimationHandler != null) {
            ((StandardAnimationHandler) mAnimationHandler).stopThumbScaleAnimation();
        }
        if (this.springAnim == null) {
            COUISpringAnimation spring = new COUISpringAnimation(new FloatValueHolder(0.0f)).setSpring(ChildHelper$$ExternalSyntheticOutline0.m(0.3f, 0.5f));
            this.springAnim = spring;
            if (spring != null) {
                ThumbStateAnimationHandler$$ExternalSyntheticLambda0 thumbStateAnimationHandler$$ExternalSyntheticLambda0 = new ThumbStateAnimationHandler$$ExternalSyntheticLambda0();
                thumbStateAnimationHandler$$ExternalSyntheticLambda0.f$0 = this;
                VarHandle.storeStoreFence();
                spring.addUpdateListener(thumbStateAnimationHandler$$ExternalSyntheticLambda0);
            }
        }
        COUISpringAnimation cOUISpringAnimation = this.springAnim;
        if (cOUISpringAnimation == null) {
            return;
        }
        if (cOUISpringAnimation.mRunning) {
            cOUISpringAnimation.cancel();
        }
        this.fromRadius = f;
        this.toRadius = f2;
        COUISpringForce spring2 = cOUISpringAnimation.getSpring();
        if (spring2 != null) {
            spring2.setBounce(z ? 0.3f : 0.0f);
            spring2.setResponse(z ? 0.5f : 0.4f);
        }
        this.state.setCurThumbRadius(f);
        cOUISpringAnimation.setStartValue(0.0f);
        cOUISpringAnimation.animateToFinalPosition(10000.0f);
    }
}
