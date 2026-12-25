package com.coui.appcompat.anim.ability;

import com.coui.appcompat.animation.dynamicanimation.COUIComposeMotionAnimator;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.touchanimation.COUIIComposeMotionUnit;
import com.coui.appcompat.animation.touchanimation.COUITouchMotionAnimator;
import com.coui.appcompat.uiutil.UIUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class MenuTransitionUnit extends SpringProgressUnit {
    public float mCurrentScaleX = 1.0f;
    public float mCurrentScaleY = 1.0f;
    public float mCurrentTranslationY = 0.0f;
    public float mCurrentContentAlpha = 1.0f;
    public float mTargetScaleX = 1.0f;
    public float mTargetScaleY = 1.0f;
    public float mTargetTranslationY = 0.0f;
    public float mTargetContentAlpha = 1.0f;

    @Override // com.coui.appcompat.animation.touchanimation.COUIIComposeMotionUnit
    public final void contribute(COUIIComposeMotionUnit.ContributeSink contributeSink) {
        COUITouchMotionAnimator.TouchMotionCollector touchMotionCollector = (COUITouchMotionAnimator.TouchMotionCollector) contributeSink;
        touchMotionCollector.put(COUIIComposeMotionUnit.Property.SCALE_X, this.mCurrentScaleX);
        touchMotionCollector.put(COUIIComposeMotionUnit.Property.SCALE_Y, this.mCurrentScaleY);
        touchMotionCollector.put(COUIIComposeMotionUnit.Property.TRANSLATE_Y, this.mCurrentTranslationY);
        touchMotionCollector.put(COUIIComposeMotionUnit.Property.ALPHA, this.mCurrentContentAlpha);
    }

    public float getCurrentContentAlpha() {
        return this.mCurrentContentAlpha;
    }

    public float getCurrentScaleX() {
        return this.mCurrentScaleX;
    }

    public float getCurrentScaleY() {
        return this.mCurrentScaleY;
    }

    public float getCurrentTranslationY() {
        return this.mCurrentTranslationY;
    }

    @Override // com.coui.appcompat.anim.ability.SpringProgressUnit, com.coui.appcompat.animation.nonlinearmotion.COUINonlinearMotionUnit, com.coui.appcompat.animation.touchanimation.COUIIComposeMotionUnit
    public CharSequence getTag() {
        return "MenuTransitionUnit";
    }

    @Override // com.coui.appcompat.anim.ability.SpringProgressUnit
    public final void onProgressUpdate(float f) {
        this.mCurrentScaleX = UIUtil.getConvertedFraction(1.0f, this.mTargetScaleX, f);
        this.mCurrentScaleY = UIUtil.getConvertedFraction(1.0f, this.mTargetScaleY, f);
        this.mCurrentTranslationY = UIUtil.getConvertedFraction(0.0f, this.mTargetTranslationY, f);
        this.mCurrentContentAlpha = UIUtil.getConvertedFraction(1.0f, this.mTargetContentAlpha, f);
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
        this.mCurrentTranslationY = 0.0f;
        this.mCurrentContentAlpha = 1.0f;
        this.mTargetScaleX = 1.0f;
        this.mTargetScaleY = 1.0f;
        this.mTargetTranslationY = 0.0f;
        this.mTargetContentAlpha = 1.0f;
    }
}
