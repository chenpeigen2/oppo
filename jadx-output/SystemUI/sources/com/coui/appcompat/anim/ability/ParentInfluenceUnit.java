package com.coui.appcompat.anim.ability;

import com.coui.appcompat.animation.dynamicanimation.COUIComposeMotionAnimator;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.nonlinearmotion.COUINonlinearMotionUnit;
import com.coui.appcompat.animation.touchanimation.COUIIComposeMotionUnit;
import com.coui.appcompat.animation.touchanimation.COUITouchMotionAnimator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class ParentInfluenceUnit extends COUINonlinearMotionUnit {
    public float mAlpha;
    public float mScaleX;
    public float mScaleY;
    public float mTranslateX;
    public float mTranslateY;

    @Override // com.coui.appcompat.animation.touchanimation.COUIIComposeMotionUnit
    public final void cancel() {
    }

    @Override // com.coui.appcompat.animation.touchanimation.COUIIComposeMotionUnit
    public final void contribute(COUIIComposeMotionUnit.ContributeSink contributeSink) {
        COUITouchMotionAnimator.TouchMotionCollector touchMotionCollector = (COUITouchMotionAnimator.TouchMotionCollector) contributeSink;
        touchMotionCollector.put(COUIIComposeMotionUnit.Property.TRANSLATE_X, this.mTranslateX);
        touchMotionCollector.put(COUIIComposeMotionUnit.Property.TRANSLATE_Y, this.mTranslateY);
        touchMotionCollector.put(COUIIComposeMotionUnit.Property.SCALE_X, this.mScaleX);
        touchMotionCollector.put(COUIIComposeMotionUnit.Property.SCALE_Y, this.mScaleY);
        touchMotionCollector.put(COUIIComposeMotionUnit.Property.ALPHA, this.mAlpha);
    }

    @Override // com.coui.appcompat.animation.nonlinearmotion.COUINonlinearMotionUnit, com.coui.appcompat.animation.touchanimation.COUIIComposeMotionUnit
    public CharSequence getTag() {
        return "ParentInfluenceUnit";
    }

    @Override // com.coui.appcompat.animation.touchanimation.COUIIComposeMotionUnit
    public final void reset(boolean z) {
        COUISpringAnimation cOUISpringAnimation;
        COUIComposeMotionAnimator cOUIComposeMotionAnimator = this.mAnimator;
        if (cOUIComposeMotionAnimator != null && (cOUISpringAnimation = this.mSpringAnimation) != null) {
            cOUIComposeMotionAnimator.unScheduleAnimation(cOUISpringAnimation);
        }
        this.mIsAnimating = false;
        COUISpringAnimation cOUISpringAnimation2 = this.mSpringAnimation;
        if (cOUISpringAnimation2 != null) {
            cOUISpringAnimation2.reset();
        }
        if (z) {
            return;
        }
        this.mTranslateX = 0.0f;
        this.mTranslateY = 0.0f;
        this.mScaleX = 1.0f;
        this.mScaleY = 1.0f;
        this.mAlpha = 1.0f;
    }

    public final void updateFromParent(float f, float f2, float f3, float f4, float f5) {
        COUIComposeMotionAnimator cOUIComposeMotionAnimator;
        boolean z = (this.mTranslateX == f && this.mTranslateY == f2 && this.mScaleX == f3 && this.mScaleY == f4 && this.mAlpha == f5) ? false : true;
        this.mTranslateX = f;
        this.mTranslateY = f2;
        this.mScaleX = f3;
        this.mScaleY = f4;
        this.mAlpha = f5;
        if (!z || (cOUIComposeMotionAnimator = this.mAnimator) == null) {
            return;
        }
        cOUIComposeMotionAnimator.onUnitUpdate(null);
    }
}
