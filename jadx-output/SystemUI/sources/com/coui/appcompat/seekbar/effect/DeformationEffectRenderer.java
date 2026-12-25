package com.coui.appcompat.seekbar.effect;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import androidx.dynamicanimation.animation.FloatValueHolder;
import androidx.recyclerview.widget.ChildHelper$$ExternalSyntheticOutline0;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.seekbar.core.COUISeekBarCore;
import com.coui.appcompat.seekbar.core.SeekBarState;
import com.coui.appcompat.seekbar.effect.IEffectRenderer;
import com.coui.appcompat.seekbar.listener.DeformedValueBean;
import com.coui.appcompat.seekbar.listener.OnDeformedListener;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class DeformationEffectRenderer implements IEffectRenderer {
    public static final Companion Companion = new Companion();
    private static final String TAG = "DeformationEffectRenderer";
    private COUISpringAnimation mDeformationAnim;
    private OnDeformedListener mOnDeformedListener;
    private DeformationEffectParams mParams;
    private ValueAnimator mReleaseAnimator;
    private SeekBarState mState;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* renamed from: $r8$lambda$CBYICtQLitzRLeDI-TDLMVOMaok, reason: not valid java name */
    public static void m8926$r8$lambda$CBYICtQLitzRLeDITDLMVOMaok(DeformationEffectRenderer deformationEffectRenderer, float f) {
        SeekBarState seekBarState = deformationEffectRenderer.mState;
        if (seekBarState == null) {
            return;
        }
        float f2 = f / 100000.0f;
        if (seekBarState.getScale() > 1.0f) {
            double d = f2;
            deformationEffectRenderer.mParams.setHeightBottomDeformedUpValue(computeValue(d, r1.getMaxMovingDistance()));
            deformationEffectRenderer.mParams.setHeightTopDeformedUpValue(computeValue(d, deformationEffectRenderer.mParams.getMaxHeightDeformedValue() + r6.getMaxMovingDistance()));
            DeformationEffectParams deformationEffectParams = deformationEffectRenderer.mParams;
            deformationEffectParams.setWidthDeformedValue(computeValue(d, deformationEffectParams.getMaxWidthDeformedValue()));
            deformationEffectRenderer.syncDeformationValuesToState();
            COUISeekBarCore view = seekBarState.getView();
            if (view != null) {
                view.invalidate();
                return;
            }
            return;
        }
        if (seekBarState.getScale() < 0.0f) {
            double d2 = f2;
            deformationEffectRenderer.mParams.setHeightTopDeformedDownValue(computeValue(d2, r1.getMaxMovingDistance()));
            deformationEffectRenderer.mParams.setHeightBottomDeformedDownValue(computeValue(d2, deformationEffectRenderer.mParams.getMaxHeightDeformedValue() + r6.getMaxMovingDistance()));
            DeformationEffectParams deformationEffectParams2 = deformationEffectRenderer.mParams;
            deformationEffectParams2.setWidthDeformedValue(computeValue(d2, deformationEffectParams2.getMaxWidthDeformedValue()));
            deformationEffectRenderer.syncDeformationValuesToState();
            COUISeekBarCore view2 = seekBarState.getView();
            if (view2 != null) {
                view2.invalidate();
            }
        }
    }

    public DeformationEffectRenderer() {
        DeformationEffectParams deformationEffectParams = new DeformationEffectParams();
        deformationEffectParams.maxMovingDistance = 30;
        deformationEffectParams.maxHeightDeformedValue = 28.5f;
        deformationEffectParams.maxWidthDeformedValue = 4.7f;
        deformationEffectParams.flingFrequency = 2.8f;
        deformationEffectParams.flingDampingRatio = 1.0f;
        deformationEffectParams.flingLinearDamping = 15.0f;
        deformationEffectParams.setEnabled(true);
        this.mParams = deformationEffectParams;
    }

    public static float computeValue(double d, float f) {
        return (float) ((1.0d - Math.exp(d * (-11.5d))) * f);
    }

    public final void calculateFlingDeformationValue(float f) {
        COUISpringAnimation cOUISpringAnimation = this.mDeformationAnim;
        if (cOUISpringAnimation == null) {
            return;
        }
        if (f > 1.0f) {
            cOUISpringAnimation.animateToFinalPosition((f - 1.0f) * 100000.0f);
        } else if (f < 0.0f) {
            cOUISpringAnimation.animateToFinalPosition(Math.abs(f) * 100000.0f);
        } else {
            resetDeformationValue();
        }
    }

    public final void calculateTouchDeformationValue() {
        SeekBarState seekBarState;
        COUISpringAnimation cOUISpringAnimation = this.mDeformationAnim;
        if (cOUISpringAnimation == null || (seekBarState = this.mState) == null) {
            return;
        }
        if (seekBarState.getScale() > 1.0f) {
            cOUISpringAnimation.animateToFinalPosition(((seekBarState.getScale() - 1.0f) / 5.0f) * 100000.0f);
        } else if (seekBarState.getScale() < 0.0f) {
            cOUISpringAnimation.animateToFinalPosition((Math.abs(seekBarState.getScale()) / 5.0f) * 100000.0f);
        }
    }

    public final void cancelAll() {
        COUISpringAnimation cOUISpringAnimation = this.mDeformationAnim;
        if (cOUISpringAnimation != null) {
            cOUISpringAnimation.cancel();
        }
        ValueAnimator valueAnimator = this.mReleaseAnimator;
        if (valueAnimator != null) {
            if (!valueAnimator.isRunning()) {
                valueAnimator = null;
            }
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
        }
        this.mReleaseAnimator = null;
    }

    @Override // com.coui.appcompat.seekbar.effect.IEffectRenderer
    public void drawEffect(Canvas canvas, SeekBarState seekBarState, float f) {
    }

    public final DeformationEffectParams getDeformationParams() {
        return this.mParams;
    }

    @Override // com.coui.appcompat.seekbar.effect.IEffectRenderer
    public DrawPhase getDrawPhase() {
        return IEffectRenderer.DefaultImpls.getDrawPhase(this);
    }

    @Override // com.coui.appcompat.seekbar.effect.IEffectRenderer
    public EffectParams getEffectParams() {
        return this.mParams;
    }

    public final float getHeightBottomDeformedValue() {
        float heightBottomDeformedUpValue;
        float heightBottomDeformedDownValue;
        SeekBarState seekBarState = this.mState;
        if (seekBarState == null || !seekBarState.isRtl) {
            heightBottomDeformedUpValue = this.mParams.getHeightBottomDeformedUpValue();
            heightBottomDeformedDownValue = this.mParams.getHeightBottomDeformedDownValue();
        } else {
            heightBottomDeformedUpValue = this.mParams.getHeightBottomDeformedDownValue();
            heightBottomDeformedDownValue = this.mParams.getHeightBottomDeformedUpValue();
        }
        return heightBottomDeformedUpValue - heightBottomDeformedDownValue;
    }

    public final float getHeightTopDeformedValue() {
        float heightTopDeformedUpValue;
        float heightTopDeformedDownValue;
        SeekBarState seekBarState = this.mState;
        if (seekBarState == null || !seekBarState.isRtl) {
            heightTopDeformedUpValue = this.mParams.getHeightTopDeformedUpValue();
            heightTopDeformedDownValue = this.mParams.getHeightTopDeformedDownValue();
        } else {
            heightTopDeformedUpValue = this.mParams.getHeightTopDeformedDownValue();
            heightTopDeformedDownValue = this.mParams.getHeightTopDeformedUpValue();
        }
        return heightTopDeformedUpValue - heightTopDeformedDownValue;
    }

    public final OnDeformedListener getOnDeformedListener() {
        return null;
    }

    public final float getWidthDeformedValue() {
        return this.mParams.getWidthDeformedValue();
    }

    public final void initDeformationAnim() {
        if (this.mDeformationAnim != null) {
            return;
        }
        FloatValueHolder floatValueHolder = new FloatValueHolder(0.0f);
        COUISpringAnimation spring = new COUISpringAnimation(floatValueHolder).setSpring(ChildHelper$$ExternalSyntheticOutline0.m(0.0f, 0.1f));
        this.mDeformationAnim = spring;
        if (spring != null) {
            DeformationEffectRenderer$$ExternalSyntheticLambda0 deformationEffectRenderer$$ExternalSyntheticLambda0 = new DeformationEffectRenderer$$ExternalSyntheticLambda0();
            deformationEffectRenderer$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            spring.addUpdateListener(deformationEffectRenderer$$ExternalSyntheticLambda0);
        }
    }

    @Override // com.coui.appcompat.seekbar.effect.IEffectRenderer
    public final boolean isEnabled() {
        SeekBarState seekBarState;
        return this.mParams.getEnabled() && (seekBarState = this.mState) != null && seekBarState.isSupportDeformation;
    }

    public final void resetDeformationValue() {
        DeformationEffectParams deformationEffectParams = this.mParams;
        deformationEffectParams.heightBottomDeformedUpValue = 0.0f;
        deformationEffectParams.heightTopDeformedUpValue = 0.0f;
        deformationEffectParams.widthDeformedValue = 0.0f;
        deformationEffectParams.heightBottomDeformedDownValue = 0.0f;
        deformationEffectParams.heightTopDeformedDownValue = 0.0f;
        deformationEffectParams.curTopDeformationValue = 0.0f;
        deformationEffectParams.curBottomDeformationValue = 0.0f;
        syncDeformationValuesToState();
        COUISpringAnimation cOUISpringAnimation = this.mDeformationAnim;
        if (cOUISpringAnimation == null || !cOUISpringAnimation.mRunning) {
            return;
        }
        cOUISpringAnimation.cancel();
    }

    public final void setDeformedListener(OnDeformedListener onDeformedListener) {
    }

    public final void setDeformedParams(DeformedValueBean deformedValueBean) {
        SeekBarState seekBarState;
        if (deformedValueBean == null || (seekBarState = this.mState) == null) {
            return;
        }
        seekBarState.setScale(deformedValueBean.getScale());
        seekBarState.setDrawProgressScale(deformedValueBean.getDrawProgressScale());
        this.mParams.setFromBean(deformedValueBean);
        COUISeekBarCore view = seekBarState.getView();
        if (view != null) {
            view.invalidate();
        }
    }

    @Override // com.coui.appcompat.seekbar.effect.IEffectRenderer
    public void setEffectParams(EffectParams effectParams) {
        if (effectParams instanceof DeformationEffectParams) {
            this.mParams = (DeformationEffectParams) effectParams;
        }
    }

    public final void setState(SeekBarState seekBarState) {
        this.mState = seekBarState;
    }

    public final void syncDeformationValuesToState() {
        SeekBarState seekBarState = this.mState;
        if (seekBarState == null) {
            return;
        }
        seekBarState.setHeightTopDeformedUpValue(this.mParams.getHeightTopDeformedUpValue());
        seekBarState.setHeightBottomDeformedUpValue(this.mParams.getHeightBottomDeformedUpValue());
        seekBarState.setHeightTopDeformedDownValue(this.mParams.getHeightTopDeformedDownValue());
        seekBarState.setHeightBottomDeformedDownValue(this.mParams.getHeightBottomDeformedDownValue());
        seekBarState.setWidthDeformedValue(this.mParams.getWidthDeformedValue());
    }
}
