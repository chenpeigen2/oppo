package com.coui.appcompat.animation.touchanimation;

import android.content.Context;
import android.view.MotionEvent;
import androidx.appcompat.graphics.drawable.DrawerArrowDrawable$$ExternalSyntheticOutline0;
import com.coui.appcompat.animation.dynamicanimation.COUIComposeMotionAnimator;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.touchanimation.COUIIComposeMotionUnit;
import com.coui.appcompat.animation.touchanimation.COUIITouchMotionUnit;
import com.coui.appcompat.animation.touchanimation.COUITouchMotionAnimator;
import com.coui.appcompat.animation.touchanimation.param.ICommonParams;
import com.coui.appcompat.animation.touchanimation.param.ITouchMotionTierParams;
import com.oplus.systemui.plugins.qs.customize.view.animation.drag.animator.MultiAnimViewDelegate;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class COUIDeformAnimatorUnit extends COUIITouchMotionUnit implements COUIDynamicAnimation.OnAnimationEndListener {
    public static final /* synthetic */ int $r8$clinit = 0;
    public float mCachedDeformRubberCurveRatio;
    public float mCachedMaxDeformRubberDp;
    public float mCachedMaxDeformRubberPx;
    public float mMaxScale;
    public float mScaleX;
    public COUISpringAnimation mScaleXSpring;
    public float mScaleY;
    public COUISpringAnimation mScaleYSpring;
    public ITouchMotionTierParams mTierParams;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final class ScaleFactors {
        public final float mSx;
        public final float mSy;

        public ScaleFactors(float f, float f2) {
            this.mSx = f;
            this.mSy = f2;
        }
    }

    public COUIDeformAnimatorUnit(Context context) {
        super(context);
        this.mMaxScale = 1.0f;
        this.mScaleX = 1.0f;
        this.mScaleY = 1.0f;
        this.mCachedMaxDeformRubberDp = Float.NaN;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getScaleX() {
        return this.mScaleX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getScaleY() {
        return this.mScaleY;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setScaleX(float f) {
        this.mScaleX = f;
        COUISpringAnimation cOUISpringAnimation = this.mScaleXSpring;
        COUIComposeMotionAnimator cOUIComposeMotionAnimator = this.mAnimator;
        if (cOUIComposeMotionAnimator != null) {
            cOUIComposeMotionAnimator.onUnitUpdate(cOUISpringAnimation);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setScaleY(float f) {
        this.mScaleY = f;
        COUISpringAnimation cOUISpringAnimation = this.mScaleYSpring;
        COUIComposeMotionAnimator cOUIComposeMotionAnimator = this.mAnimator;
        if (cOUIComposeMotionAnimator != null) {
            cOUIComposeMotionAnimator.onUnitUpdate(cOUISpringAnimation);
        }
    }

    public final boolean applyDeformAxisHandUp(COUISpringAnimation cOUISpringAnimation, float f, float f2, float f3, boolean z, String str) {
        float f4 = f - 1.0f;
        if (Math.abs(f4) >= 0.002f) {
            applyHandUpSpring(cOUISpringAnimation, f, f2, f3, Math.abs(f4), this.mTierParams, str);
            return true;
        }
        if (z) {
            setScaleX(1.0f);
        } else {
            setScaleY(1.0f);
        }
        unScheduleAnimation(cOUISpringAnimation);
        cOUISpringAnimation.cancelComplete();
        return false;
    }

    public final void backAnimation(float f, float f2) {
        TouchAnimatorParamProvider touchAnimatorParamProvider;
        if (this.mTierParams == null || this.mTouchParams == null || (touchAnimatorParamProvider = this.mParamProvider) == null) {
            return;
        }
        if (touchAnimatorParamProvider != null) {
            this.mTierParams = touchAnimatorParamProvider.getTierParams();
        }
        refreshParamsFromProvider();
        float fResolveTotalDistancePx = TouchMotionHandUpHelper.resolveTotalDistancePx(this.mCtx, this.mTierParams);
        float deformMinimumVisibleChange = this.mTouchParams.getDeformMinimumVisibleChange();
        this.mScaleXSpring.setMinimumVisibleChange(deformMinimumVisibleChange);
        this.mScaleYSpring.setMinimumVisibleChange(deformMinimumVisibleChange);
        boolean zApplyDeformAxisHandUp = applyDeformAxisHandUp(this.mScaleXSpring, this.mScaleX, f, fResolveTotalDistancePx, true, MultiAnimViewDelegate.PROPERTY_SCALE_X);
        boolean zApplyDeformAxisHandUp2 = applyDeformAxisHandUp(this.mScaleYSpring, this.mScaleY, f2, fResolveTotalDistancePx, false, MultiAnimViewDelegate.PROPERTY_SCALE_Y);
        if (zApplyDeformAxisHandUp || zApplyDeformAxisHandUp2) {
            if (this.mAnimator != null) {
                if (zApplyDeformAxisHandUp) {
                    scheduleAnimation(this.mScaleXSpring);
                }
                if (zApplyDeformAxisHandUp2) {
                    scheduleAnimation(this.mScaleYSpring);
                }
            }
            if (zApplyDeformAxisHandUp) {
                this.mScaleXSpring.addEndListener(this);
                this.mScaleXSpring.animateToFinalPosition(1.0f);
            }
            if (zApplyDeformAxisHandUp2) {
                this.mScaleYSpring.addEndListener(this);
                this.mScaleYSpring.animateToFinalPosition(1.0f);
            }
            COUIComposeMotionAnimator cOUIComposeMotionAnimator = this.mAnimator;
            if (cOUIComposeMotionAnimator != null) {
                cOUIComposeMotionAnimator.collect();
            }
        }
    }

    @Override // com.coui.appcompat.animation.touchanimation.COUIITouchMotionUnit
    public final float calculateCurrentEffectiveDistanceX() {
        float f = this.mScaleX;
        float f2 = this.mScaleY;
        boolean z = f >= f2;
        if (!z || this.mTierParams == null) {
            return 0.0f;
        }
        if (!z) {
            f = f2;
        }
        if (Float.compare(f, 1.0f) == 0) {
            return 0.0f;
        }
        float f3 = this.mMaxScale - 1.0f;
        if (Float.compare(f3, 0.0f) <= 0) {
            return 1.0f;
        }
        float f4 = this.mCachedMaxDeformRubberPx;
        if (f4 <= 0.0f) {
            return 0.0f;
        }
        return TouchMotionRubberBand.inverse(Math.min((f - 1.0f) / f3, 1.0f) * f4, this.mCachedDeformRubberCurveRatio, f4);
    }

    @Override // com.coui.appcompat.animation.touchanimation.COUIITouchMotionUnit
    public final float calculateCurrentEffectiveDistanceY() {
        float f = this.mScaleX;
        float f2 = this.mScaleY;
        boolean z = f >= f2;
        if (z || this.mTierParams == null) {
            return 0.0f;
        }
        if (!z) {
            f = f2;
        }
        if (Float.compare(f, 1.0f) == 0) {
            return 0.0f;
        }
        float f3 = this.mMaxScale - 1.0f;
        if (Float.compare(f3, 0.0f) <= 0) {
            return 1.0f;
        }
        float f4 = this.mCachedMaxDeformRubberPx;
        if (f4 <= 0.0f) {
            return 0.0f;
        }
        return TouchMotionRubberBand.inverse(Math.min((f - 1.0f) / f3, 1.0f) * f4, this.mCachedDeformRubberCurveRatio, f4);
    }

    public final ScaleFactors calculateDirectionScale(float f, float f2, float f3, boolean z) {
        if (f > 0.0f && f3 > 0.0f) {
            float fM = DrawerArrowDrawable$$ExternalSyntheticOutline0.m(this.mMaxScale, 1.0f, TouchMotionRubberBand.apply(f, f2, f3) / f3, 1.0f);
            float f4 = fM > 0.0f ? 1.0f / fM : 1.0f;
            return z ? new ScaleFactors(fM, f4) : new ScaleFactors(f4, fM);
        }
        return new ScaleFactors(1.0f, 1.0f);
    }

    @Override // com.coui.appcompat.animation.touchanimation.COUIIComposeMotionUnit
    public void cancel() {
        unScheduleAnimation(this.mScaleXSpring);
        unScheduleAnimation(this.mScaleYSpring);
        this.mScaleXSpring.cancel();
        this.mScaleYSpring.cancel();
        this.mIsAniming = false;
    }

    @Override // com.coui.appcompat.animation.touchanimation.COUIITouchMotionUnit
    public final void configureParams() {
        refreshParamsFromProvider();
        refreshParamsFromProvider();
        TouchAnimatorParamProvider touchAnimatorParamProvider = this.mParamProvider;
        if (touchAnimatorParamProvider != null) {
            this.mTierParams = touchAnimatorParamProvider.getTierParams();
        }
        refreshDeformRubberCacheIfNeeded();
        ICommonParams iCommonParams = this.mTouchParams;
        if (iCommonParams != null && this.mTierParams != null) {
            float f = this.mTargetWidth;
            float f2 = this.mTargetHeight;
            float maxScale = iCommonParams.getMaxScale();
            int k1 = this.mTouchParams.getK1();
            int k2 = this.mTouchParams.getK2();
            TouchAnimatorParamProvider.Companion.getClass();
            int i = (int) (f * f2);
            float fMax = Math.max(f, f2);
            float fMin = Math.min(f, f2);
            if (i > 38416 && fMin != 0.0f) {
                maxScale = Math.max(((maxScale - 1.03f) * ((float) (1.0d - Math.min(((k2 / 1000.0d) * ((fMax / fMin) - 1.0f)) + ((k1 / 1000000.0d) * Math.log(i / 38416.0d)), 1.0d)))) + 1.03f, 1.03f);
            }
            this.mMaxScale = maxScale;
        }
        ICommonParams iCommonParams2 = this.mTouchParams;
        float deformMinimumVisibleChange = iCommonParams2 == null ? 5.0E-4f : iCommonParams2.getDeformMinimumVisibleChange();
        COUISpringAnimation cOUISpringAnimation = this.mScaleXSpring;
        if (cOUISpringAnimation != null) {
            cOUISpringAnimation.setMinimumVisibleChange(deformMinimumVisibleChange);
        }
        COUISpringAnimation cOUISpringAnimation2 = this.mScaleYSpring;
        if (cOUISpringAnimation2 != null) {
            cOUISpringAnimation2.setMinimumVisibleChange(deformMinimumVisibleChange);
        }
    }

    @Override // com.coui.appcompat.animation.touchanimation.COUIIComposeMotionUnit
    public final void contribute(COUIIComposeMotionUnit.ContributeSink contributeSink) {
        COUITouchMotionAnimator.TouchMotionCollector touchMotionCollector = (COUITouchMotionAnimator.TouchMotionCollector) contributeSink;
        touchMotionCollector.put(COUIIComposeMotionUnit.Property.SCALE_X, this.mScaleX);
        touchMotionCollector.put(COUIIComposeMotionUnit.Property.SCALE_Y, this.mScaleY);
    }

    @Override // com.coui.appcompat.animation.touchanimation.COUIITouchMotionUnit, com.coui.appcompat.animation.touchanimation.COUIIComposeMotionUnit
    public CharSequence getTag() {
        return "COUIDeformAnimatorUnit";
    }

    @Override // com.coui.appcompat.animation.touchanimation.COUIITouchMotionUnit
    public final void handleTouchCancel(MotionEvent motionEvent) {
        handleTouchUp(0.0f, 0.0f, motionEvent);
    }

    @Override // com.coui.appcompat.animation.touchanimation.COUIITouchMotionUnit
    public final void handleTouchDown(MotionEvent motionEvent) {
        ICommonParams iCommonParams = this.mTouchParams;
        float deformMinimumVisibleChange = iCommonParams == null ? 5.0E-4f : iCommonParams.getDeformMinimumVisibleChange();
        COUISpringAnimation cOUISpringAnimation = this.mScaleXSpring;
        if (cOUISpringAnimation != null) {
            cOUISpringAnimation.setMinimumVisibleChange(deformMinimumVisibleChange);
        }
        COUISpringAnimation cOUISpringAnimation2 = this.mScaleYSpring;
        if (cOUISpringAnimation2 != null) {
            cOUISpringAnimation2.setMinimumVisibleChange(deformMinimumVisibleChange);
        }
        super.handleTouchDown(motionEvent);
    }

    @Override // com.coui.appcompat.animation.touchanimation.COUIITouchMotionUnit
    public final void handleTouchUp(float f, float f2, MotionEvent motionEvent) {
        if (this.mIsAniming) {
            backAnimation(f, f2);
        }
        super.handleTouchUp(f, f2, motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x004a  */
    @Override // com.coui.appcompat.animation.touchanimation.COUIITouchMotionUnit
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void moveAnimate(float r7, float r8, float r9, float r10) {
        /*
            Method dump skipped, instructions count: 325
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.animation.touchanimation.COUIDeformAnimatorUnit.moveAnimate(float, float, float, float):void");
    }

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
    public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
        if (!(this.mScaleXSpring.mRunning || this.mScaleYSpring.mRunning)) {
            this.mIsAniming = false;
            COUIComposeMotionAnimator cOUIComposeMotionAnimator = this.mAnimationEndListener;
            if (cOUIComposeMotionAnimator != null) {
                cOUIComposeMotionAnimator.onAnimationEnd(this, z, f, f2);
            }
        }
        cOUIDynamicAnimation.removeEndListener(this);
    }

    @Override // com.coui.appcompat.animation.touchanimation.COUIITouchMotionUnit
    public final void onBind() {
        TouchAnimatorParamProvider touchAnimatorParamProvider = this.mParamProvider;
        if (touchAnimatorParamProvider != null) {
            this.mTierParams = touchAnimatorParamProvider.getTierParams();
        }
        ITouchMotionTierParams iTouchMotionTierParams = this.mTierParams;
        float dragSpringResponse = iTouchMotionTierParams == null ? 0.01f : iTouchMotionTierParams.getDragSpringResponse();
        ITouchMotionTierParams iTouchMotionTierParams2 = this.mTierParams;
        float dragSpringBounce = iTouchMotionTierParams2 == null ? 0.0f : iTouchMotionTierParams2.getDragSpringBounce();
        final int i = 0;
        COUIDeformAnimatorUnit$$ExternalSyntheticLambda0 cOUIDeformAnimatorUnit$$ExternalSyntheticLambda0 = new COUIDeformAnimatorUnit$$ExternalSyntheticLambda0(i);
        cOUIDeformAnimatorUnit$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        COUISpringAnimation cOUISpringAnimationCreateSpringAnimation = COUIITouchMotionUnit.createSpringAnimation("COUIDeformAnimatorUnit scaleX", this, dragSpringResponse, dragSpringBounce, cOUIDeformAnimatorUnit$$ExternalSyntheticLambda0, new COUIITouchMotionUnit.GetPropertyCall() { // from class: com.coui.appcompat.animation.touchanimation.COUIDeformAnimatorUnit$$ExternalSyntheticLambda1
            @Override // com.coui.appcompat.animation.touchanimation.COUIITouchMotionUnit.GetPropertyCall
            public final Float get(Object obj) {
                float scaleX;
                COUIDeformAnimatorUnit cOUIDeformAnimatorUnit = (COUIDeformAnimatorUnit) obj;
                switch (i) {
                    case 0:
                        scaleX = cOUIDeformAnimatorUnit.getScaleX();
                        break;
                    default:
                        scaleX = cOUIDeformAnimatorUnit.getScaleY();
                        break;
                }
                return Float.valueOf(scaleX);
            }
        });
        this.mScaleXSpring = cOUISpringAnimationCreateSpringAnimation;
        ICommonParams iCommonParams = this.mTouchParams;
        cOUISpringAnimationCreateSpringAnimation.setMinimumVisibleChange(iCommonParams == null ? 5.0E-4f : iCommonParams.getDeformMinimumVisibleChange());
        COUISpringAnimation cOUISpringAnimation = this.mScaleXSpring;
        COUIDeformAnimatorUnit$$ExternalSyntheticLambda2 cOUIDeformAnimatorUnit$$ExternalSyntheticLambda2 = new COUIDeformAnimatorUnit$$ExternalSyntheticLambda2(i);
        cOUIDeformAnimatorUnit$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        cOUISpringAnimation.addEndListener(cOUIDeformAnimatorUnit$$ExternalSyntheticLambda2);
        ITouchMotionTierParams iTouchMotionTierParams3 = this.mTierParams;
        float dragSpringResponse2 = iTouchMotionTierParams3 != null ? iTouchMotionTierParams3.getDragSpringResponse() : 0.01f;
        ITouchMotionTierParams iTouchMotionTierParams4 = this.mTierParams;
        float dragSpringBounce2 = iTouchMotionTierParams4 != null ? iTouchMotionTierParams4.getDragSpringBounce() : 0.0f;
        final int i2 = 1;
        COUIDeformAnimatorUnit$$ExternalSyntheticLambda0 cOUIDeformAnimatorUnit$$ExternalSyntheticLambda02 = new COUIDeformAnimatorUnit$$ExternalSyntheticLambda0(i2);
        cOUIDeformAnimatorUnit$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        COUISpringAnimation cOUISpringAnimationCreateSpringAnimation2 = COUIITouchMotionUnit.createSpringAnimation("COUIDeformAnimatorUnit scaleY", this, dragSpringResponse2, dragSpringBounce2, cOUIDeformAnimatorUnit$$ExternalSyntheticLambda02, new COUIITouchMotionUnit.GetPropertyCall() { // from class: com.coui.appcompat.animation.touchanimation.COUIDeformAnimatorUnit$$ExternalSyntheticLambda1
            @Override // com.coui.appcompat.animation.touchanimation.COUIITouchMotionUnit.GetPropertyCall
            public final Float get(Object obj) {
                float scaleX;
                COUIDeformAnimatorUnit cOUIDeformAnimatorUnit = (COUIDeformAnimatorUnit) obj;
                switch (i2) {
                    case 0:
                        scaleX = cOUIDeformAnimatorUnit.getScaleX();
                        break;
                    default:
                        scaleX = cOUIDeformAnimatorUnit.getScaleY();
                        break;
                }
                return Float.valueOf(scaleX);
            }
        });
        this.mScaleYSpring = cOUISpringAnimationCreateSpringAnimation2;
        ICommonParams iCommonParams2 = this.mTouchParams;
        cOUISpringAnimationCreateSpringAnimation2.setMinimumVisibleChange(iCommonParams2 != null ? iCommonParams2.getDeformMinimumVisibleChange() : 5.0E-4f);
        COUISpringAnimation cOUISpringAnimation2 = this.mScaleYSpring;
        COUIDeformAnimatorUnit$$ExternalSyntheticLambda2 cOUIDeformAnimatorUnit$$ExternalSyntheticLambda22 = new COUIDeformAnimatorUnit$$ExternalSyntheticLambda2(i2);
        cOUIDeformAnimatorUnit$$ExternalSyntheticLambda22.f$0 = this;
        VarHandle.storeStoreFence();
        cOUISpringAnimation2.addEndListener(cOUIDeformAnimatorUnit$$ExternalSyntheticLambda22);
    }

    @Override // com.coui.appcompat.animation.touchanimation.COUIITouchMotionUnit
    public final void onUnBind() {
        reset(false);
    }

    public final void refreshDeformRubberCacheIfNeeded() {
        ITouchMotionTierParams iTouchMotionTierParams = this.mTierParams;
        if (iTouchMotionTierParams == null) {
            this.mCachedMaxDeformRubberPx = 0.0f;
            this.mCachedDeformRubberCurveRatio = 1.0f;
            this.mCachedMaxDeformRubberDp = Float.NaN;
            return;
        }
        float maxDeformRubberDistance = iTouchMotionTierParams.getMaxDeformRubberDistance();
        float deformRubberCurveRatio = this.mTierParams.getDeformRubberCurveRatio();
        if (maxDeformRubberDistance == this.mCachedMaxDeformRubberDp && deformRubberCurveRatio == this.mCachedDeformRubberCurveRatio) {
            return;
        }
        this.mCachedMaxDeformRubberDp = maxDeformRubberDistance;
        this.mCachedDeformRubberCurveRatio = deformRubberCurveRatio;
        this.mCachedMaxDeformRubberPx = TouchAnimatorParamProvider.dp2pxF(this.mCtx, maxDeformRubberDistance);
    }

    @Override // com.coui.appcompat.animation.touchanimation.COUIITouchMotionUnit, com.coui.appcompat.animation.touchanimation.COUIIComposeMotionUnit
    public final void reset(boolean z) {
        super.reset(z);
        if (z) {
            backAnimation(0.0f, 0.0f);
            return;
        }
        unScheduleAnimation(this.mScaleXSpring);
        unScheduleAnimation(this.mScaleYSpring);
        this.mScaleX = 1.0f;
        this.mScaleY = 1.0f;
        this.mScaleXSpring.reset();
        this.mScaleYSpring.reset();
        this.mScaleXSpring.setStartValue(this.mScaleX);
        this.mScaleYSpring.setStartValue(this.mScaleY);
        this.mIsAniming = false;
    }
}
