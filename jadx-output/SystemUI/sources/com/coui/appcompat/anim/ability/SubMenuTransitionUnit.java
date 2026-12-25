package com.coui.appcompat.anim.ability;

import com.coui.appcompat.animation.dynamicanimation.COUIComposeMotionAnimator;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.touchanimation.COUIIComposeMotionUnit;
import com.coui.appcompat.animation.touchanimation.COUITouchMotionAnimator;
import com.coui.appcompat.poplist.SmallScreenAnimationController;
import com.coui.appcompat.poplist.SmallScreenAnimationController$$ExternalSyntheticLambda0;
import com.coui.appcompat.uiutil.UIUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class SubMenuTransitionUnit extends SpringProgressUnit {
    public float mCurrentAlpha;
    public float mCurrentScaleX;
    public float mCurrentScaleY;
    public float mCurrentTranslateY;
    public OnProgressUpdateCallback mProgressCallback;
    public float mTargetAlphaEnd;
    public float mTargetAlphaStart;
    public float mTargetScaleEndX;
    public float mTargetScaleEndY;
    public float mTargetScaleStartX;
    public float mTargetScaleStartY;
    public float mTargetTranslateYStart;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface OnProgressUpdateCallback {
    }

    @Override // com.coui.appcompat.animation.touchanimation.COUIIComposeMotionUnit
    public final void contribute(COUIIComposeMotionUnit.ContributeSink contributeSink) {
        COUITouchMotionAnimator.TouchMotionCollector touchMotionCollector = (COUITouchMotionAnimator.TouchMotionCollector) contributeSink;
        touchMotionCollector.put(COUIIComposeMotionUnit.Property.SCALE_X, this.mCurrentScaleX);
        touchMotionCollector.put(COUIIComposeMotionUnit.Property.SCALE_Y, this.mCurrentScaleY);
        touchMotionCollector.put(COUIIComposeMotionUnit.Property.ALPHA, this.mCurrentAlpha);
        touchMotionCollector.put(COUIIComposeMotionUnit.Property.TRANSLATE_Y, this.mCurrentTranslateY);
    }

    public float getCurrentProgress() {
        return getCurrentProgressValue();
    }

    @Override // com.coui.appcompat.anim.ability.SpringProgressUnit, com.coui.appcompat.animation.nonlinearmotion.COUINonlinearMotionUnit, com.coui.appcompat.animation.touchanimation.COUIIComposeMotionUnit
    public CharSequence getTag() {
        return "SubMenuTransitionUnit";
    }

    @Override // com.coui.appcompat.anim.ability.SpringProgressUnit
    public final void onProgressUpdate(float f) {
        this.mCurrentScaleX = UIUtil.getConvertedFraction(this.mTargetScaleStartX, this.mTargetScaleEndX, f);
        this.mCurrentScaleY = UIUtil.getConvertedFraction(this.mTargetScaleStartY, this.mTargetScaleEndY, f);
        this.mCurrentAlpha = UIUtil.getConvertedFraction(this.mTargetAlphaStart, this.mTargetAlphaEnd, f);
        this.mCurrentTranslateY = UIUtil.getConvertedFraction(this.mTargetTranslateYStart, 0.0f, f);
        OnProgressUpdateCallback onProgressUpdateCallback = this.mProgressCallback;
        if (onProgressUpdateCallback != null) {
            SmallScreenAnimationController.m8920$r8$lambda$y9IgcLJ4OBakhdJqzP4JkbVdc(((SmallScreenAnimationController$$ExternalSyntheticLambda0) onProgressUpdateCallback).f$0, f);
        }
        COUISpringAnimation cOUISpringAnimation = this.mTransitionSpring;
        COUIComposeMotionAnimator cOUIComposeMotionAnimator = this.mAnimator;
        if (cOUIComposeMotionAnimator != null) {
            cOUIComposeMotionAnimator.onUnitUpdate(cOUISpringAnimation);
        }
    }

    @Override // com.coui.appcompat.anim.ability.SpringProgressUnit, com.coui.appcompat.animation.touchanimation.COUIIComposeMotionUnit
    public final void reset(boolean z) {
        super.reset(z);
        if (z) {
            return;
        }
        this.mCurrentScaleX = 1.0f;
        this.mCurrentScaleY = 1.0f;
        this.mCurrentAlpha = 1.0f;
        this.mCurrentTranslateY = 0.0f;
        this.mTargetScaleStartX = 1.0f;
        this.mTargetScaleStartY = 1.0f;
        this.mTargetScaleEndX = 1.0f;
        this.mTargetScaleEndY = 1.0f;
        this.mTargetAlphaStart = 1.0f;
        this.mTargetAlphaEnd = 1.0f;
        this.mTargetTranslateYStart = 0.0f;
    }

    public void setProgressCallback(OnProgressUpdateCallback onProgressUpdateCallback) {
        this.mProgressCallback = onProgressUpdateCallback;
    }
}
