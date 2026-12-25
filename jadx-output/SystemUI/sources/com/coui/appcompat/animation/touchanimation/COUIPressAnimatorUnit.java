package com.coui.appcompat.animation.touchanimation;

import android.content.Context;
import android.util.Log;
import android.view.MotionEvent;
import androidx.recyclerview.widget.ChildHelper$$ExternalSyntheticOutline0;
import com.coui.appcompat.animation.dynamicanimation.COUIComposeMotionAnimator;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.touchanimation.COUIIComposeMotionUnit;
import com.coui.appcompat.animation.touchanimation.COUITouchMotionAnimator;
import com.coui.appcompat.animation.touchanimation.PressPhysicsEngine;
import com.coui.appcompat.animation.touchanimation.param.ICommonParams;
import com.coui.appcompat.animation.touchanimation.param.olivelink.PressParams;
import com.coui.iola.SpringData;
import java.lang.invoke.VarHandle;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class COUIPressAnimatorUnit extends COUIITouchMotionUnit implements COUIDynamicAnimation.OnAnimationEndListener {
    public static final boolean DEBUG = Log.isLoggable("COUIPressAnimatorUnit", 3);
    public float mEnlargeScale;
    public PressParams mPressParams;
    public PressEngineConfig mPressableConfig;
    public float mProgress;
    public float mScale;
    public COUISpringAnimation mScaleProgressSpring;
    public float mScaleVelocity;
    public float mTargetScale;
    public boolean mUseCandy;
    public boolean mUseEnlargePressSpring;

    public COUIPressAnimatorUnit(Context context) {
        super(context);
        this.mProgress = 1.0f;
        this.mScale = 1.0f;
        this.mUseCandy = false;
        this.mUseEnlargePressSpring = false;
        this.mEnlargeScale = Float.NaN;
        this.mTargetScale = 1.0f;
        this.mScaleVelocity = 0.0f;
    }

    private float getCardScaleRatio() {
        if (this.mPressParams == null || this.mPressableConfig == null) {
            return this.mTargetScale;
        }
        this.mScaleProgressSpring.getSpring().setResponse(this.mPressableConfig.responsePress);
        this.mScaleProgressSpring.getSpring().setBounce(this.mPressableConfig.bouncePress);
        this.mScaleProgressSpring.setStartVelocity(this.mScaleVelocity);
        if (DEBUG) {
            StringBuilder sb = new StringBuilder("handleTouchDown backAnimation:  按压参数尺寸: ");
            sb.append(this.mPressParams.getClass().getSimpleName());
            sb.append(" mTargetHeight: ");
            sb.append(this.mTargetHeight);
            sb.append(" mTargetWidth: ");
            sb.append(this.mTargetWidth);
            sb.append(" 面积: ");
            sb.append(this.mTargetHeight * this.mTargetWidth);
            sb.append(" targetScale: ");
            sb.append(this.mTargetScale);
            sb.append(" 按压速度 velocity: ");
            sb.append(this.mScaleVelocity);
            sb.append(" 按压 bounce: ");
            sb.append(this.mPressableConfig.bouncePress);
            sb.append(" 按压 response: ");
            sb.append(this.mPressableConfig.responsePress);
            sb.append(" mUseCandy: ");
            ChildHelper$$ExternalSyntheticOutline0.m("COUIPressAnimatorUnit", sb, this.mUseCandy);
        }
        return this.mTargetScale;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getProgress() {
        return this.mProgress;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setProgress(float f) {
        if (DEBUG) {
            Log.d("COUIPressAnimatorUnit", "setProgress: " + f);
        }
        this.mProgress = f;
        this.mScale = f;
        COUISpringAnimation cOUISpringAnimation = this.mScaleProgressSpring;
        COUIComposeMotionAnimator cOUIComposeMotionAnimator = this.mAnimator;
        if (cOUIComposeMotionAnimator != null) {
            cOUIComposeMotionAnimator.onUnitUpdate(cOUISpringAnimation);
        }
    }

    public void animateTo(float f) {
        this.mScaleProgressSpring.animateToFinalPosition(f);
    }

    public final void backAnimation() {
        COUISpringAnimation cOUISpringAnimation = this.mScaleProgressSpring;
        if (!cOUISpringAnimation.mRunning) {
            scheduleAnimation(cOUISpringAnimation);
        }
        if (this.mPressableConfig != null) {
            this.mScaleProgressSpring.getSpring().setResponse(this.mPressableConfig.responseRelease);
            this.mScaleProgressSpring.getSpring().setBounce(this.mPressableConfig.bounceRelease);
        }
        ICommonParams iCommonParams = this.mTouchParams;
        this.mScaleProgressSpring.setMinimumVisibleChange(iCommonParams != null ? iCommonParams.getPressHandUpMinimumVisibleChange() : 1.0E-4f);
        this.mScaleProgressSpring.addEndListener(this);
        animateTo(1.0f);
    }

    @Override // com.coui.appcompat.animation.touchanimation.COUIITouchMotionUnit
    public final float calculateCurrentEffectiveDistanceX() {
        return 0.0f;
    }

    @Override // com.coui.appcompat.animation.touchanimation.COUIITouchMotionUnit
    public final float calculateCurrentEffectiveDistanceY() {
        return 0.0f;
    }

    @Override // com.coui.appcompat.animation.touchanimation.COUIIComposeMotionUnit
    public void cancel() {
        unScheduleAnimation(this.mScaleProgressSpring);
        this.mScaleProgressSpring.cancel();
        this.mIsAniming = false;
    }

    @Override // com.coui.appcompat.animation.touchanimation.COUIITouchMotionUnit
    public final void configureParams() {
        refreshParamsFromProvider();
        refreshPressParamsForTouch();
        COUISpringAnimation cOUISpringAnimation = this.mScaleProgressSpring;
        if (cOUISpringAnimation != null) {
            ICommonParams iCommonParams = this.mTouchParams;
            cOUISpringAnimation.setMinimumVisibleChange(iCommonParams == null ? RangesKt___RangesKt.coerceIn(0.001f, 8.0E-4f, 0.002f) : RangesKt___RangesKt.coerceIn(iCommonParams.getPressMinimumVisibleChange(), 8.0E-4f, 0.002f));
        }
    }

    @Override // com.coui.appcompat.animation.touchanimation.COUIIComposeMotionUnit
    public final void contribute(COUIIComposeMotionUnit.ContributeSink contributeSink) {
        COUITouchMotionAnimator.TouchMotionCollector touchMotionCollector = (COUITouchMotionAnimator.TouchMotionCollector) contributeSink;
        touchMotionCollector.put(COUIIComposeMotionUnit.Property.SCALE_X, this.mScale);
        touchMotionCollector.put(COUIIComposeMotionUnit.Property.SCALE_Y, this.mScale);
        if (DEBUG) {
            ChildHelper$$ExternalSyntheticOutline0.m(this.mScale, "COUIPressAnimatorUnit", new StringBuilder("contribute mScale: "));
        }
    }

    @Override // com.coui.appcompat.animation.touchanimation.COUIITouchMotionUnit, com.coui.appcompat.animation.touchanimation.COUIIComposeMotionUnit
    public CharSequence getTag() {
        return "COUIPressAnimatorUnit";
    }

    @Override // com.coui.appcompat.animation.touchanimation.COUIITouchMotionUnit
    public final void handleTouchCancel(MotionEvent motionEvent) {
        handleTouchUp(0.0f, 0.0f, motionEvent);
    }

    @Override // com.coui.appcompat.animation.touchanimation.COUIITouchMotionUnit
    public final void handleTouchDown(MotionEvent motionEvent) {
        super.handleTouchDown(motionEvent);
        this.mIsAniming = true;
        refreshPressParamsForTouch();
        COUISpringAnimation cOUISpringAnimation = this.mScaleProgressSpring;
        if (cOUISpringAnimation != null) {
            ICommonParams iCommonParams = this.mTouchParams;
            cOUISpringAnimation.setMinimumVisibleChange(iCommonParams == null ? RangesKt___RangesKt.coerceIn(0.001f, 8.0E-4f, 0.002f) : RangesKt___RangesKt.coerceIn(iCommonParams.getPressMinimumVisibleChange(), 8.0E-4f, 0.002f));
        }
        COUISpringAnimation cOUISpringAnimation2 = this.mScaleProgressSpring;
        if (!cOUISpringAnimation2.mRunning) {
            scheduleAnimation(cOUISpringAnimation2);
        }
        animateTo(getCardScaleRatio());
    }

    @Override // com.coui.appcompat.animation.touchanimation.COUIITouchMotionUnit
    public final void handleTouchUp(float f, float f2, MotionEvent motionEvent) {
        if (this.mIsAniming) {
            backAnimation();
        }
        if (DEBUG) {
            ChildHelper$$ExternalSyntheticOutline0.m("COUIPressAnimatorUnit", new StringBuilder("handleTouchUp: "), this.mScaleProgressSpring.mRunning);
        }
        super.handleTouchUp(f, f2, motionEvent);
    }

    @Override // com.coui.appcompat.animation.touchanimation.COUIITouchMotionUnit
    public void moveAnimate(float f, float f2, float f3, float f4) {
    }

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
    public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
        if (!this.mScaleProgressSpring.mRunning) {
            if (DEBUG) {
                Log.d("COUIPressAnimatorUnit", "onAnimationEnd: " + f + " velocity = " + f2);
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
        TouchAnimatorParamProvider touchAnimatorParamProvider = this.mParamProvider;
        if (touchAnimatorParamProvider != null) {
            this.mPressParams = touchAnimatorParamProvider.getPressParams();
        }
        COUIPressAnimatorUnit$$ExternalSyntheticLambda0 cOUIPressAnimatorUnit$$ExternalSyntheticLambda0 = new COUIPressAnimatorUnit$$ExternalSyntheticLambda0();
        cOUIPressAnimatorUnit$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        COUISpringAnimation cOUISpringAnimationCreateSpringAnimation = COUIITouchMotionUnit.createSpringAnimation("COUIPressAnimatorUnit scale progress", this, 0.2f, 0.35f, cOUIPressAnimatorUnit$$ExternalSyntheticLambda0, new COUIPressAnimatorUnit$$ExternalSyntheticLambda1());
        this.mScaleProgressSpring = cOUISpringAnimationCreateSpringAnimation;
        ICommonParams iCommonParams = this.mTouchParams;
        cOUISpringAnimationCreateSpringAnimation.setMinimumVisibleChange(iCommonParams == null ? RangesKt___RangesKt.coerceIn(0.001f, 8.0E-4f, 0.002f) : RangesKt___RangesKt.coerceIn(iCommonParams.getPressMinimumVisibleChange(), 8.0E-4f, 0.002f));
        COUISpringAnimation cOUISpringAnimation = this.mScaleProgressSpring;
        COUIPressAnimatorUnit$$ExternalSyntheticLambda2 cOUIPressAnimatorUnit$$ExternalSyntheticLambda2 = new COUIPressAnimatorUnit$$ExternalSyntheticLambda2();
        cOUIPressAnimatorUnit$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        cOUISpringAnimation.addEndListener(cOUIPressAnimatorUnit$$ExternalSyntheticLambda2);
    }

    @Override // com.coui.appcompat.animation.touchanimation.COUIITouchMotionUnit
    public final void onUnBind() {
        reset(false);
    }

    public final void refreshPressParamsForTouch() {
        SpringData jellyPressSpring;
        SpringData jellyHandupSpring;
        float fMin;
        float fMax;
        float f;
        float f2;
        float fMin2 = Math.min(this.mTargetWidth, this.mTargetHeight);
        boolean z = false;
        if (fMin2 > 0.0f && Math.max(this.mTargetWidth, this.mTargetHeight) / fMin2 > 2.0f) {
            z = true;
        }
        this.mUseCandy = z;
        TouchAnimatorParamProvider touchAnimatorParamProvider = this.mParamProvider;
        if (touchAnimatorParamProvider != null) {
            this.mPressParams = touchAnimatorParamProvider.getPressParams();
        }
        PressParams pressParams = this.mPressParams;
        if (pressParams != null) {
            if (this.mPressableConfig == null) {
                this.mPressableConfig = new PressEngineConfig();
            }
            if (this.mUseEnlargePressSpring) {
                jellyPressSpring = pressParams.getEnlargePressSpring();
                jellyHandupSpring = this.mPressParams.getEnlargeHandUpSpring();
            } else if (this.mUseCandy) {
                jellyPressSpring = pressParams.getCandyPressSpring();
                jellyHandupSpring = this.mPressParams.getCandyHandUpSpring();
            } else {
                jellyPressSpring = pressParams.getJellyPressSpring();
                jellyHandupSpring = this.mPressParams.getJellyHandupSpring();
            }
            if (this.mUseEnlargePressSpring) {
                boolean zIsNaN = Float.isNaN(this.mEnlargeScale);
                PressEngineConfig pressEngineConfig = this.mPressableConfig;
                if (zIsNaN) {
                    pressEngineConfig.setScaleRange(this.mPressParams.getEnlargeScaleRangeMin(), this.mPressParams.getEnlargeScaleRangeMax());
                } else {
                    float f3 = this.mEnlargeScale;
                    pressEngineConfig.setScaleRange(f3, f3);
                }
            } else {
                this.mPressableConfig.setScaleRange(this.mPressParams.getScaleRangeMin(), this.mPressParams.getScaleRangeMax());
            }
            this.mPressableConfig.setPressPhysics(jellyPressSpring.getResponse(), jellyPressSpring.getBounce()).setReleasePhysics(jellyHandupSpring.getResponse(), jellyHandupSpring.getBounce());
            if (!this.mUseEnlargePressSpring) {
                fMin = 0.4f;
                fMax = 1.0f;
            } else {
                if (!Float.isNaN(this.mEnlargeScale)) {
                    f = this.mEnlargeScale;
                    f2 = f;
                    float f4 = this.mTargetWidth;
                    float f5 = this.mTargetHeight;
                    PressEngineConfig pressEngineConfig2 = this.mPressableConfig;
                    float f6 = pressEngineConfig2.minScale;
                    float f7 = pressEngineConfig2.maxScale;
                    float fDp2px = TouchAnimatorParamProvider.dp2px(this.mCtx, this.mPressParams.getMinAreaWidthDp());
                    float f8 = fDp2px * fDp2px;
                    float fDp2px2 = TouchAnimatorParamProvider.dp2px(this.mCtx, this.mPressParams.getMaxAreaWidthDp());
                    float f9 = PressPhysicsEngine.calculateTargetScaleBreakdown(f4, f5, f6, f7, new PressPhysicsEngine.PressScaleTuning(f8, fDp2px2 * fDp2px2, this.mPressParams.getAspectActivationThreshold(), this.mPressParams.getAspectExtremeRatio(), this.mPressParams.getAspectBaseScale(), this.mPressParams.getAspectExtremeScale(), this.mPressParams.getBezier()), f, f2, this.mUseEnlargePressSpring).scaleClamped;
                    this.mTargetScale = f9;
                    this.mScaleVelocity = -((this.mScale - f9) * this.mPressableConfig.impactFactor * 80.0f);
                }
                fMin = Math.min(this.mPressParams.getEnlargeScaleRangeMin(), this.mPressParams.getEnlargeScaleRangeMax());
                fMax = Math.max(this.mPressParams.getEnlargeScaleRangeMin(), this.mPressParams.getEnlargeScaleRangeMax());
            }
            f = fMin;
            f2 = fMax;
            float f42 = this.mTargetWidth;
            float f52 = this.mTargetHeight;
            PressEngineConfig pressEngineConfig22 = this.mPressableConfig;
            float f62 = pressEngineConfig22.minScale;
            float f72 = pressEngineConfig22.maxScale;
            float fDp2px3 = TouchAnimatorParamProvider.dp2px(this.mCtx, this.mPressParams.getMinAreaWidthDp());
            float f82 = fDp2px3 * fDp2px3;
            float fDp2px22 = TouchAnimatorParamProvider.dp2px(this.mCtx, this.mPressParams.getMaxAreaWidthDp());
            float f92 = PressPhysicsEngine.calculateTargetScaleBreakdown(f42, f52, f62, f72, new PressPhysicsEngine.PressScaleTuning(f82, fDp2px22 * fDp2px22, this.mPressParams.getAspectActivationThreshold(), this.mPressParams.getAspectExtremeRatio(), this.mPressParams.getAspectBaseScale(), this.mPressParams.getAspectExtremeScale(), this.mPressParams.getBezier()), f, f2, this.mUseEnlargePressSpring).scaleClamped;
            this.mTargetScale = f92;
            this.mScaleVelocity = -((this.mScale - f92) * this.mPressableConfig.impactFactor * 80.0f);
        }
    }

    @Override // com.coui.appcompat.animation.touchanimation.COUIITouchMotionUnit, com.coui.appcompat.animation.touchanimation.COUIIComposeMotionUnit
    public final void reset(boolean z) {
        super.reset(z);
        if (z) {
            backAnimation();
            return;
        }
        unScheduleAnimation(this.mScaleProgressSpring);
        this.mScale = 1.0f;
        this.mScaleProgressSpring.reset();
        this.mScaleProgressSpring.setStartValue(this.mScale);
        this.mIsAniming = false;
    }

    public void setEnlargeScale(float f) {
        this.mEnlargeScale = f;
    }

    public void setUseEnlargePressSpring(boolean z) {
        this.mUseEnlargePressSpring = z;
    }
}
