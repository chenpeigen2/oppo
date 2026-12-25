package com.coui.appcompat.seekbar.animation;

import androidx.compose.material3.carousel.KeylinesKt$$ExternalSyntheticOutline0;
import androidx.dynamicanimation.animation.FloatValueHolder;
import androidx.recyclerview.widget.ChildHelper$$ExternalSyntheticOutline0;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringForce;
import com.coui.appcompat.seekbar.core.COUISeekBarCore;
import com.coui.appcompat.seekbar.core.SeekBarState;
import java.lang.invoke.VarHandle;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class StandardAnimationHandler implements IAnimationHandler {
    public static final Companion Companion = new Companion();
    private COUIDynamicAnimation.OnAnimationEndListener mLastEndClickListener;
    private COUISpringAnimation mProgressSpringAnim;
    private final COUISeekBarCore mSeekBar;
    private COUISpringAnimation mThumbScaleSpringAnim;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public static void $r8$lambda$ZLzuP4tuTwggTsv2W6GLOGtRigQ(StandardAnimationHandler standardAnimationHandler, float f) {
        SeekBarState state = standardAnimationHandler.mSeekBar.getState();
        float seekBarLength = standardAnimationHandler.mSeekBar.getSeekBarLength();
        int max = state.getMax() - state.getMin();
        if (seekBarLength <= 0.0f || max <= 0) {
            return;
        }
        float f2 = seekBarLength / max;
        if (f2 > 0.0f) {
            standardAnimationHandler.mSeekBar.getClass();
            int iCoerceIn = RangesKt___RangesKt.coerceIn((int) (f / f2), state.getMin(), state.getMax());
            state.setProgress(iCoerceIn);
            state.setScale(seekBarLength > 0.0f ? KeylinesKt$$ExternalSyntheticOutline0.m(state.getMin(), f2, f, seekBarLength) : 0.0f);
            state.setDrawProgressScale(state.getScale());
            standardAnimationHandler.mSeekBar.syncProgressToParent(iCoerceIn);
            standardAnimationHandler.mSeekBar.invalidate();
        }
    }

    /* renamed from: $r8$lambda$xCbzuy-zO1yjY7HgY9yxusuba5Y, reason: not valid java name */
    public static void m8923$r8$lambda$xCbzuyzO1yjY7HgY9yxusuba5Y(StandardAnimationHandler standardAnimationHandler, float f) {
        SeekBarState state = standardAnimationHandler.mSeekBar.getState();
        if (state != null) {
            state.setCurThumbRadius(f);
            standardAnimationHandler.mSeekBar.invalidate();
        }
    }

    public StandardAnimationHandler(COUISeekBarCore cOUISeekBarCore) {
        this.mSeekBar = cOUISeekBarCore;
    }

    @Override // com.coui.appcompat.seekbar.animation.IAnimationHandler
    public void startProgressAnimation(int i, int i2, boolean z, COUISeekBarCore cOUISeekBarCore) {
        COUISpringAnimation cOUISpringAnimation;
        SeekBarState state = cOUISeekBarCore.getState();
        float seekBarLength = cOUISeekBarCore.getSeekBarLength();
        int max = state.getMax() - state.getMin();
        if (seekBarLength <= 0.0f || max <= 0) {
            cOUISeekBarCore.superSetProgress(i2);
            cOUISeekBarCore.onProgressAnimationEnd(i2, z);
            return;
        }
        float f = max;
        float f2 = seekBarLength / f;
        if (this.mProgressSpringAnim == null) {
            COUISpringAnimation spring = new COUISpringAnimation(new FloatValueHolder(0.0f)).setSpring(ChildHelper$$ExternalSyntheticOutline0.m(0.0f, 0.3f));
            this.mProgressSpringAnim = spring;
            if (spring != null) {
                StandardAnimationHandler$$ExternalSyntheticLambda0 standardAnimationHandler$$ExternalSyntheticLambda0 = new StandardAnimationHandler$$ExternalSyntheticLambda0(1);
                standardAnimationHandler$$ExternalSyntheticLambda0.f$0 = this;
                VarHandle.storeStoreFence();
                spring.addUpdateListener(standardAnimationHandler$$ExternalSyntheticLambda0);
            }
        }
        COUISpringAnimation cOUISpringAnimation2 = this.mProgressSpringAnim;
        if (cOUISpringAnimation2 != null && cOUISpringAnimation2.mRunning) {
            cOUISpringAnimation2.cancel();
        }
        StandardAnimationHandler$$ExternalSyntheticLambda1 standardAnimationHandler$$ExternalSyntheticLambda1 = new StandardAnimationHandler$$ExternalSyntheticLambda1();
        standardAnimationHandler$$ExternalSyntheticLambda1.f$0 = cOUISeekBarCore;
        standardAnimationHandler$$ExternalSyntheticLambda1.f$1 = i2;
        standardAnimationHandler$$ExternalSyntheticLambda1.f$2 = z;
        VarHandle.storeStoreFence();
        COUIDynamicAnimation.OnAnimationEndListener onAnimationEndListener = this.mLastEndClickListener;
        if (onAnimationEndListener != null && (cOUISpringAnimation = this.mProgressSpringAnim) != null) {
            cOUISpringAnimation.removeEndListener(onAnimationEndListener);
        }
        COUISpringAnimation cOUISpringAnimation3 = this.mProgressSpringAnim;
        if (cOUISpringAnimation3 != null) {
            cOUISpringAnimation3.addEndListener(standardAnimationHandler$$ExternalSyntheticLambda1);
        }
        this.mLastEndClickListener = standardAnimationHandler$$ExternalSyntheticLambda1;
        float scale = ((state.getScale() * f) + state.getMin()) * f2;
        float f3 = i2 * f2;
        cOUISeekBarCore.startTrackingTouch(z, false);
        COUISpringAnimation cOUISpringAnimation4 = this.mProgressSpringAnim;
        if (cOUISpringAnimation4 != null) {
        }
        COUISpringAnimation cOUISpringAnimation5 = this.mProgressSpringAnim;
        if (cOUISpringAnimation5 != null) {
            cOUISpringAnimation5.animateToFinalPosition(f3);
        }
    }

    public final void startThumbScaleAnimation(boolean z) {
        COUISpringForce spring;
        SeekBarState state = this.mSeekBar.getState();
        if (this.mThumbScaleSpringAnim == null) {
            COUISpringAnimation spring2 = new COUISpringAnimation(new FloatValueHolder(0.0f)).setSpring(ChildHelper$$ExternalSyntheticOutline0.m(0.3f, 0.5f));
            this.mThumbScaleSpringAnim = spring2;
            if (spring2 != null) {
                StandardAnimationHandler$$ExternalSyntheticLambda0 standardAnimationHandler$$ExternalSyntheticLambda0 = new StandardAnimationHandler$$ExternalSyntheticLambda0(0);
                standardAnimationHandler$$ExternalSyntheticLambda0.f$0 = this;
                VarHandle.storeStoreFence();
                spring2.addUpdateListener(standardAnimationHandler$$ExternalSyntheticLambda0);
            }
        }
        COUISpringAnimation cOUISpringAnimation = this.mThumbScaleSpringAnim;
        if (cOUISpringAnimation != null && cOUISpringAnimation.mRunning) {
            cOUISpringAnimation.cancel();
        }
        if (cOUISpringAnimation != null && (spring = cOUISpringAnimation.getSpring()) != null) {
            spring.setBounce(z ? 0.3f : 0.0f);
            spring.setResponse(0.5f);
        }
        float curThumbRadius = state.getCurThumbRadius();
        float thumbMaxRadius = z ? state.getThumbMaxRadius() : state.getThumbRadius();
        COUISpringAnimation cOUISpringAnimation2 = this.mThumbScaleSpringAnim;
        if (cOUISpringAnimation2 != null) {
        }
        COUISpringAnimation cOUISpringAnimation3 = this.mThumbScaleSpringAnim;
        if (cOUISpringAnimation3 != null) {
            cOUISpringAnimation3.animateToFinalPosition(thumbMaxRadius);
        }
    }

    public final void stopAllAnimations() {
        COUISpringAnimation cOUISpringAnimation = this.mProgressSpringAnim;
        if (cOUISpringAnimation != null && cOUISpringAnimation.mRunning) {
            cOUISpringAnimation.cancel();
        }
        stopThumbScaleAnimation();
    }

    public final void stopThumbScaleAnimation() {
        COUISpringAnimation cOUISpringAnimation = this.mThumbScaleSpringAnim;
        if (cOUISpringAnimation == null || !cOUISpringAnimation.mRunning) {
            return;
        }
        cOUISpringAnimation.cancel();
    }
}
