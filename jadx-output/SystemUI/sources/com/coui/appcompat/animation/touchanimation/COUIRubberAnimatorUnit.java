package com.coui.appcompat.animation.touchanimation;

import android.content.Context;
import android.util.Log;
import android.view.MotionEvent;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.recyclerview.widget.ChildHelper$$ExternalSyntheticOutline0;
import com.coui.appcompat.animation.dynamicanimation.COUIComposeMotionAnimator;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.touchanimation.COUIIComposeMotionUnit;
import com.coui.appcompat.animation.touchanimation.COUIITouchMotionUnit;
import com.coui.appcompat.animation.touchanimation.COUITouchMotionAnimator;
import com.coui.appcompat.animation.touchanimation.param.ICommonParams;
import com.coui.appcompat.animation.touchanimation.param.ITouchMotionTierParams;
import java.lang.invoke.VarHandle;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class COUIRubberAnimatorUnit extends COUIITouchMotionUnit implements COUIDynamicAnimation.OnAnimationEndListener {
    public static final boolean DEBUG = Log.isLoggable("COUIRubberAnimatorUnit", 3);
    public ITouchMotionTierParams mTierParams;
    public float mTranslateX;
    public COUISpringAnimation mTranslateXSpring;
    public float mTranslateY;
    public COUISpringAnimation mTranslateYSpring;

    public COUIRubberAnimatorUnit(Context context) {
        super(context);
        this.mTranslateX = 0.0f;
        this.mTranslateY = 0.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getTranslateX() {
        return this.mTranslateX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getTranslateY() {
        return this.mTranslateY;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTranslateX(float f) {
        this.mTranslateX = f;
        COUISpringAnimation cOUISpringAnimation = this.mTranslateXSpring;
        COUIComposeMotionAnimator cOUIComposeMotionAnimator = this.mAnimator;
        if (cOUIComposeMotionAnimator != null) {
            cOUIComposeMotionAnimator.onUnitUpdate(cOUISpringAnimation);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTranslateY(float f) {
        this.mTranslateY = f;
        COUISpringAnimation cOUISpringAnimation = this.mTranslateYSpring;
        COUIComposeMotionAnimator cOUIComposeMotionAnimator = this.mAnimator;
        if (cOUIComposeMotionAnimator != null) {
            cOUIComposeMotionAnimator.onUnitUpdate(cOUISpringAnimation);
        }
    }

    public void animateTo(float f, float f2) {
        this.mTranslateXSpring.animateToFinalPosition(f);
        this.mTranslateYSpring.animateToFinalPosition(f2);
    }

    public final float applyRubberBand(float f) {
        ITouchMotionTierParams iTouchMotionTierParams = this.mTierParams;
        if (iTouchMotionTierParams == null) {
            return f;
        }
        float fDp2px = TouchAnimatorParamProvider.dp2px(this.mCtx, iTouchMotionTierParams.getMaxStretchDistance());
        if (DEBUG) {
            Log.d("COUIRubberAnimatorUnit", "applyRubberBand: maxStretchDistance=" + this.mTierParams.getMaxStretchDistance() + " maxDistance=" + fDp2px);
        }
        if (fDp2px <= 0.0f) {
            return 0.0f;
        }
        return TouchMotionRubberBand.apply(f, this.mTierParams.getRubberCurveRatio(), fDp2px);
    }

    public final void backAnimation$1(float f, float f2) {
        TouchAnimatorParamProvider touchAnimatorParamProvider;
        if (this.mTierParams == null || this.mTouchParams == null || (touchAnimatorParamProvider = this.mParamProvider) == null) {
            return;
        }
        if (touchAnimatorParamProvider != null) {
            this.mTierParams = touchAnimatorParamProvider.getTierParams();
        }
        refreshParamsFromProvider();
        float fResolveTotalDistancePx = TouchMotionHandUpHelper.resolveTotalDistancePx(this.mCtx, this.mTierParams);
        float rubberMinimumVisibleChange = this.mTouchParams.getRubberMinimumVisibleChange();
        this.mTranslateXSpring.setMinimumVisibleChange(rubberMinimumVisibleChange);
        this.mTranslateYSpring.setMinimumVisibleChange(rubberMinimumVisibleChange);
        COUISpringAnimation cOUISpringAnimation = this.mTranslateXSpring;
        float f3 = this.mTranslateX;
        applyHandUpSpring(cOUISpringAnimation, f3, f, fResolveTotalDistancePx, Math.abs(f3), this.mTierParams, "translateX");
        COUISpringAnimation cOUISpringAnimation2 = this.mTranslateYSpring;
        float f4 = this.mTranslateY;
        applyHandUpSpring(cOUISpringAnimation2, f4, f2, fResolveTotalDistancePx, Math.abs(f4), this.mTierParams, "translateY");
        if (this.mAnimator != null) {
            scheduleAnimation(this.mTranslateXSpring);
            scheduleAnimation(this.mTranslateYSpring);
        }
        this.mTranslateXSpring.addEndListener(this);
        this.mTranslateYSpring.addEndListener(this);
        animateTo(0.0f, 0.0f);
    }

    @Override // com.coui.appcompat.animation.touchanimation.COUIITouchMotionUnit
    public final float calculateCurrentEffectiveDistanceX() {
        float fInverseRubberBand = inverseRubberBand(this.mTranslateX);
        if (DEBUG) {
            Log.d("COUIRubberAnimatorUnit", "calculateCurrentEffectiveDistance: effectiveX = " + fInverseRubberBand);
        }
        return fInverseRubberBand;
    }

    @Override // com.coui.appcompat.animation.touchanimation.COUIITouchMotionUnit
    public final float calculateCurrentEffectiveDistanceY() {
        float fInverseRubberBand = inverseRubberBand(this.mTranslateY);
        if (DEBUG) {
            Log.d("COUIRubberAnimatorUnit", "calculateCurrentEffectiveDistance: effectiveY = " + fInverseRubberBand);
        }
        return fInverseRubberBand;
    }

    @Override // com.coui.appcompat.animation.touchanimation.COUIIComposeMotionUnit
    public void cancel() {
        unScheduleAnimation(this.mTranslateXSpring);
        unScheduleAnimation(this.mTranslateYSpring);
        this.mTranslateXSpring.cancel();
        this.mTranslateYSpring.cancel();
        this.mIsAniming = false;
    }

    @Override // com.coui.appcompat.animation.touchanimation.COUIITouchMotionUnit
    public final void configureParams() {
        refreshParamsFromProvider();
        TouchAnimatorParamProvider touchAnimatorParamProvider = this.mParamProvider;
        if (touchAnimatorParamProvider != null) {
            this.mTierParams = touchAnimatorParamProvider.getTierParams();
        }
        ICommonParams iCommonParams = this.mTouchParams;
        float fCoerceIn = iCommonParams == null ? RangesKt___RangesKt.coerceIn(0.5f, 0.5f, 2.0f) : RangesKt___RangesKt.coerceIn(iCommonParams.getRubberMinimumVisibleChange(), 0.5f, 2.0f);
        COUISpringAnimation cOUISpringAnimation = this.mTranslateXSpring;
        if (cOUISpringAnimation != null) {
            cOUISpringAnimation.setMinimumVisibleChange(fCoerceIn);
        }
        COUISpringAnimation cOUISpringAnimation2 = this.mTranslateYSpring;
        if (cOUISpringAnimation2 != null) {
            cOUISpringAnimation2.setMinimumVisibleChange(fCoerceIn);
        }
    }

    @Override // com.coui.appcompat.animation.touchanimation.COUIIComposeMotionUnit
    public final void contribute(COUIIComposeMotionUnit.ContributeSink contributeSink) {
        COUITouchMotionAnimator.TouchMotionCollector touchMotionCollector = (COUITouchMotionAnimator.TouchMotionCollector) contributeSink;
        touchMotionCollector.put(COUIIComposeMotionUnit.Property.TRANSLATE_X, this.mTranslateX);
        touchMotionCollector.put(COUIIComposeMotionUnit.Property.TRANSLATE_Y, this.mTranslateY);
    }

    @Override // com.coui.appcompat.animation.touchanimation.COUIITouchMotionUnit, com.coui.appcompat.animation.touchanimation.COUIIComposeMotionUnit
    public CharSequence getTag() {
        return "COUIRubberAnimatorUnit";
    }

    @Override // com.coui.appcompat.animation.touchanimation.COUIITouchMotionUnit
    public final void handleTouchCancel(MotionEvent motionEvent) {
        handleTouchUp(0.0f, 0.0f, motionEvent);
    }

    @Override // com.coui.appcompat.animation.touchanimation.COUIITouchMotionUnit
    public final void handleTouchDown(MotionEvent motionEvent) {
        ICommonParams iCommonParams = this.mTouchParams;
        float fCoerceIn = iCommonParams == null ? RangesKt___RangesKt.coerceIn(0.5f, 0.5f, 2.0f) : RangesKt___RangesKt.coerceIn(iCommonParams.getRubberMinimumVisibleChange(), 0.5f, 2.0f);
        COUISpringAnimation cOUISpringAnimation = this.mTranslateXSpring;
        if (cOUISpringAnimation != null) {
            cOUISpringAnimation.setMinimumVisibleChange(fCoerceIn);
        }
        COUISpringAnimation cOUISpringAnimation2 = this.mTranslateYSpring;
        if (cOUISpringAnimation2 != null) {
            cOUISpringAnimation2.setMinimumVisibleChange(fCoerceIn);
        }
        super.handleTouchDown(motionEvent);
    }

    @Override // com.coui.appcompat.animation.touchanimation.COUIITouchMotionUnit
    public final void handleTouchUp(float f, float f2, MotionEvent motionEvent) {
        if (this.mIsAniming) {
            backAnimation$1(f, f2);
        }
        if (DEBUG) {
            Log.d("COUIRubberAnimatorUnit", "handleTouchUp: velocityX=" + f + " velocityY=" + f2);
        }
        super.handleTouchUp(f, f2, motionEvent);
    }

    public final float inverseRubberBand(float f) {
        ITouchMotionTierParams iTouchMotionTierParams = this.mTierParams;
        if (iTouchMotionTierParams != null) {
            float fDp2px = TouchAnimatorParamProvider.dp2px(this.mCtx, iTouchMotionTierParams.getMaxStretchDistance());
            if (fDp2px > 0.0f) {
                float fInverse = TouchMotionRubberBand.inverse(f, this.mTierParams.getRubberCurveRatio(), fDp2px);
                if (DEBUG) {
                    Log.d("COUIRubberAnimatorUnit", "inverseRubberBand: translate = " + f + " absOffset = " + fInverse);
                }
                return fInverse;
            }
        }
        return f;
    }

    @Override // com.coui.appcompat.animation.touchanimation.COUIITouchMotionUnit
    public final void moveAnimate(float f, float f2, float f3, float f4) {
        if (this.mDragEffectsAllowedForGesture) {
            TouchAnimatorParamProvider touchAnimatorParamProvider = this.mParamProvider;
            if (touchAnimatorParamProvider != null) {
                this.mTierParams = touchAnimatorParamProvider.getTierParams();
            }
            refreshParamsFromProvider();
            if (this.mTierParams == null) {
                return;
            }
            this.mIsAniming = true;
            COUIComposeMotionAnimator cOUIComposeMotionAnimator = this.mAnimator;
            if (cOUIComposeMotionAnimator != null) {
                COUISpringAnimation cOUISpringAnimation = this.mTranslateXSpring;
                if (!cOUISpringAnimation.mRunning) {
                    cOUIComposeMotionAnimator.scheduleAnimation(cOUISpringAnimation);
                }
                COUISpringAnimation cOUISpringAnimation2 = this.mTranslateYSpring;
                if (!cOUISpringAnimation2.mRunning) {
                    this.mAnimator.scheduleAnimation(cOUISpringAnimation2);
                }
            }
            float dragSpringResponse = this.mTierParams.getDragSpringResponse();
            float dragSpringBounce = this.mTierParams.getDragSpringBounce();
            this.mTranslateXSpring.getSpring().setResponse(dragSpringResponse);
            this.mTranslateXSpring.getSpring().setBounce(dragSpringBounce);
            this.mTranslateYSpring.getSpring().setResponse(dragSpringResponse);
            this.mTranslateYSpring.getSpring().setBounce(dragSpringBounce);
            animateTo(applyRubberBand(f), applyRubberBand(f2));
            if (DEBUG) {
                Log.d("COUIRubberAnimatorUnit", "handleTouchMove: rawDx=" + f + " rawDy=" + f2);
            }
        }
    }

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
    public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
        if (!(this.mTranslateXSpring.mRunning || this.mTranslateYSpring.mRunning)) {
            if (DEBUG) {
                ChildHelper$$ExternalSyntheticOutline0.m(f, "COUIRubberAnimatorUnit", MonoSpline$$ExternalSyntheticOutline0.m("onAnimationEnd: ", f, " velocity = ", f2, " value = "));
            }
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
        ITouchMotionTierParams tierParams = this.mParamProvider.getTierParams();
        this.mTierParams = tierParams;
        float dragSpringResponse = tierParams.getDragSpringResponse();
        float dragSpringBounce = this.mTierParams.getDragSpringBounce();
        final int i = 0;
        COUIRubberAnimatorUnit$$ExternalSyntheticLambda0 cOUIRubberAnimatorUnit$$ExternalSyntheticLambda0 = new COUIRubberAnimatorUnit$$ExternalSyntheticLambda0(i);
        cOUIRubberAnimatorUnit$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        COUISpringAnimation cOUISpringAnimationCreateSpringAnimation = COUIITouchMotionUnit.createSpringAnimation("COUIRubberAnimatorUnit translateX", this, dragSpringResponse, dragSpringBounce, cOUIRubberAnimatorUnit$$ExternalSyntheticLambda0, new COUIITouchMotionUnit.GetPropertyCall() { // from class: com.coui.appcompat.animation.touchanimation.COUIRubberAnimatorUnit$$ExternalSyntheticLambda1
            @Override // com.coui.appcompat.animation.touchanimation.COUIITouchMotionUnit.GetPropertyCall
            public final Float get(Object obj) {
                float translateX;
                COUIRubberAnimatorUnit cOUIRubberAnimatorUnit = (COUIRubberAnimatorUnit) obj;
                switch (i) {
                    case 0:
                        translateX = cOUIRubberAnimatorUnit.getTranslateX();
                        break;
                    default:
                        translateX = cOUIRubberAnimatorUnit.getTranslateY();
                        break;
                }
                return Float.valueOf(translateX);
            }
        });
        this.mTranslateXSpring = cOUISpringAnimationCreateSpringAnimation;
        ICommonParams iCommonParams = this.mTouchParams;
        cOUISpringAnimationCreateSpringAnimation.setMinimumVisibleChange(iCommonParams == null ? RangesKt___RangesKt.coerceIn(0.5f, 0.5f, 2.0f) : RangesKt___RangesKt.coerceIn(iCommonParams.getRubberMinimumVisibleChange(), 0.5f, 2.0f));
        COUISpringAnimation cOUISpringAnimation = this.mTranslateXSpring;
        COUIRubberAnimatorUnit$$ExternalSyntheticLambda2 cOUIRubberAnimatorUnit$$ExternalSyntheticLambda2 = new COUIRubberAnimatorUnit$$ExternalSyntheticLambda2(i);
        cOUIRubberAnimatorUnit$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        cOUISpringAnimation.addEndListener(cOUIRubberAnimatorUnit$$ExternalSyntheticLambda2);
        final int i2 = 1;
        COUIRubberAnimatorUnit$$ExternalSyntheticLambda0 cOUIRubberAnimatorUnit$$ExternalSyntheticLambda02 = new COUIRubberAnimatorUnit$$ExternalSyntheticLambda0(i2);
        cOUIRubberAnimatorUnit$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        COUISpringAnimation cOUISpringAnimationCreateSpringAnimation2 = COUIITouchMotionUnit.createSpringAnimation("COUIRubberAnimatorUnit translateY", this, dragSpringResponse, dragSpringBounce, cOUIRubberAnimatorUnit$$ExternalSyntheticLambda02, new COUIITouchMotionUnit.GetPropertyCall() { // from class: com.coui.appcompat.animation.touchanimation.COUIRubberAnimatorUnit$$ExternalSyntheticLambda1
            @Override // com.coui.appcompat.animation.touchanimation.COUIITouchMotionUnit.GetPropertyCall
            public final Float get(Object obj) {
                float translateX;
                COUIRubberAnimatorUnit cOUIRubberAnimatorUnit = (COUIRubberAnimatorUnit) obj;
                switch (i2) {
                    case 0:
                        translateX = cOUIRubberAnimatorUnit.getTranslateX();
                        break;
                    default:
                        translateX = cOUIRubberAnimatorUnit.getTranslateY();
                        break;
                }
                return Float.valueOf(translateX);
            }
        });
        this.mTranslateYSpring = cOUISpringAnimationCreateSpringAnimation2;
        ICommonParams iCommonParams2 = this.mTouchParams;
        cOUISpringAnimationCreateSpringAnimation2.setMinimumVisibleChange(iCommonParams2 == null ? RangesKt___RangesKt.coerceIn(0.5f, 0.5f, 2.0f) : RangesKt___RangesKt.coerceIn(iCommonParams2.getRubberMinimumVisibleChange(), 0.5f, 2.0f));
        COUISpringAnimation cOUISpringAnimation2 = this.mTranslateYSpring;
        COUIRubberAnimatorUnit$$ExternalSyntheticLambda2 cOUIRubberAnimatorUnit$$ExternalSyntheticLambda22 = new COUIRubberAnimatorUnit$$ExternalSyntheticLambda2(i2);
        cOUIRubberAnimatorUnit$$ExternalSyntheticLambda22.f$0 = this;
        VarHandle.storeStoreFence();
        cOUISpringAnimation2.addEndListener(cOUIRubberAnimatorUnit$$ExternalSyntheticLambda22);
    }

    @Override // com.coui.appcompat.animation.touchanimation.COUIITouchMotionUnit
    public final void onUnBind() {
        reset(false);
    }

    @Override // com.coui.appcompat.animation.touchanimation.COUIITouchMotionUnit, com.coui.appcompat.animation.touchanimation.COUIIComposeMotionUnit
    public final void reset(boolean z) {
        super.reset(z);
        if (z) {
            backAnimation$1(0.0f, 0.0f);
            return;
        }
        unScheduleAnimation(this.mTranslateXSpring);
        unScheduleAnimation(this.mTranslateYSpring);
        this.mTranslateX = 0.0f;
        this.mTranslateY = 0.0f;
        this.mTranslateXSpring.reset();
        this.mTranslateYSpring.reset();
        this.mTranslateXSpring.setStartValue(this.mTranslateX);
        this.mTranslateYSpring.setStartValue(this.mTranslateY);
        this.mIsAniming = false;
    }
}
