package com.coui.appcompat.animation.touchanimation;

import android.content.Context;
import android.graphics.Rect;
import android.util.Log;
import android.view.MotionEvent;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import androidx.dynamicanimation.animation.FloatPropertyCompat;
import androidx.recyclerview.widget.ChildHelper$$ExternalSyntheticOutline0;
import com.android.mechanics.effects.VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0;
import com.coui.appcompat.animation.dynamicanimation.COUIComposeMotionAnimator;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringForce;
import com.coui.appcompat.animation.touchanimation.param.ICommonParams;
import com.coui.appcompat.animation.touchanimation.param.ITouchMotionTierParams;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class COUIITouchMotionUnit implements COUIIComposeMotionUnit {
    public static final boolean DEBUG = Log.isLoggable("COUIITouchMotionUnit", 3);
    public COUIComposeMotionAnimator mAnimationEndListener;
    public COUIComposeMotionAnimator mAnimator;
    public TouchMotionHandUpSpringResult mCachedHandUpSpringResult;
    public final Context mCtx;
    public TouchAnimatorParamProvider mParamProvider;
    public int mTargetHeight;
    public int mTargetWidth;
    public ICommonParams mTouchParams;
    public int mActivePointerId = -1;
    public float mDragStartX = 0.0f;
    public float mDragStartY = 0.0f;
    public float mAccumulatedDragX = 0.0f;
    public float mAccumulatedDragY = 0.0f;
    public boolean mIsAniming = false;
    public boolean mDragEffectsAllowedForGesture = true;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface GetPropertyCall {
        Float get(Object obj);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface SetPropertyCall {
        void set(Object obj, float f);
    }

    public COUIITouchMotionUnit(Context context) {
        this.mCtx = context;
    }

    public static COUISpringAnimation createSpringAnimation(String str, COUIITouchMotionUnit cOUIITouchMotionUnit, float f, float f2, final SetPropertyCall setPropertyCall, final GetPropertyCall getPropertyCall) {
        FloatPropertyCompat floatPropertyCompat = new FloatPropertyCompat(str) { // from class: com.coui.appcompat.animation.touchanimation.COUIITouchMotionUnit.1
            @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
            public final float getValue(Object obj) {
                return getPropertyCall.get(obj).floatValue();
            }

            @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
            public final void setValue(Object obj, float f3) {
                setPropertyCall.set(obj, f3);
            }
        };
        COUISpringForce cOUISpringForce = new COUISpringForce();
        cOUISpringForce.setResponse(f);
        cOUISpringForce.setBounce(f2);
        COUISpringAnimation cOUISpringAnimation = new COUISpringAnimation(floatPropertyCompat, cOUIITouchMotionUnit);
        cOUISpringAnimation.setSpring(cOUISpringForce);
        return cOUISpringAnimation;
    }

    @Override // com.coui.appcompat.animation.touchanimation.COUIIComposeMotionUnit
    public final void addEndListener(OnAnimationEndListener onAnimationEndListener) {
        this.mAnimationEndListener = (COUIComposeMotionAnimator) onAnimationEndListener;
    }

    public final void applyHandUpSpring(COUISpringAnimation cOUISpringAnimation, float f, float f2, float f3, float f4, ITouchMotionTierParams iTouchMotionTierParams, String str) {
        float fMin;
        float fSignum;
        float f5 = f3 > 0.0f ? f2 / f3 : 0.0f;
        float handUpMaxInitialVelocity = iTouchMotionTierParams.getHandUpMaxInitialVelocity();
        if (f3 <= 0.0f) {
            handUpMaxInitialVelocity = 0.0f;
        } else {
            float f6 = (f2 / f3) * f4;
            float f7 = -handUpMaxInitialVelocity;
            if (f6 < f7) {
                handUpMaxInitialVelocity = f7;
            } else if (f6 <= handUpMaxInitialVelocity) {
                handUpMaxInitialVelocity = f6;
            }
        }
        TouchMotionHandUpSpringResult touchMotionHandUpSpringResultResolve = this.mCachedHandUpSpringResult;
        if (touchMotionHandUpSpringResultResolve == null) {
            touchMotionHandUpSpringResultResolve = TouchMotionHandUpSpringResolver.resolve(this.mCtx, this.mTargetWidth, this.mTargetHeight, iTouchMotionTierParams);
            this.mCachedHandUpSpringResult = touchMotionHandUpSpringResultResolve;
        }
        float f8 = touchMotionHandUpSpringResultResolve.response;
        float f9 = touchMotionHandUpSpringResultResolve.bounce;
        if (TouchMotionDebugFlags.useNormalizedHandUpVelocity) {
            float handUpMaxInitialVelocity2 = iTouchMotionTierParams.getHandUpMaxInitialVelocity();
            fMin = 1.0f;
            if (handUpMaxInitialVelocity2 <= 0.0f) {
                fSignum = 0.0f;
            } else {
                float fMin2 = Math.min(Math.abs(handUpMaxInitialVelocity) / handUpMaxInitialVelocity2, 1.0f) * TouchMotionDebugFlags.handUpBounceGain;
                if (fMin2 > 1.0f) {
                    fMin2 = 1.0f;
                }
                fSignum = Math.signum(handUpMaxInitialVelocity == 0.0f ? 1.0f : handUpMaxInitialVelocity) * fMin2;
            }
            float f10 = f9 * TouchMotionDebugFlags.handUpBounceGain;
            if (f10 > 1.0f) {
                f10 = 1.0f;
            } else if (f10 < -1.0f) {
                f10 = -1.0f;
            }
            float fMax = Math.max(Math.abs(fSignum), Math.abs(f10));
            if (fMax <= 1.0f) {
                fMin = fMax;
            }
        } else {
            if (f9 <= 0.0f) {
                f9 = 0.6f;
            }
            fMin = Math.min(0.4f, 0.65f * f9);
            float handUpMaxInitialVelocity3 = iTouchMotionTierParams.getHandUpMaxInitialVelocity();
            if (handUpMaxInitialVelocity3 > 0.0f) {
                float fAbs = Math.abs(f2);
                if (fAbs > handUpMaxInitialVelocity3) {
                    fAbs = handUpMaxInitialVelocity3;
                }
                float f11 = (((f9 - fMin) / handUpMaxInitialVelocity3) * fAbs) + fMin;
                if (f11 >= fMin) {
                    fMin = f11 > f9 ? f9 : f11;
                }
            }
        }
        if (TouchMotionDebugFlags.clearDragSpringVelocityOnHandUp) {
            cOUISpringAnimation.cancel();
        }
        cOUISpringAnimation.setStartValue(f);
        cOUISpringAnimation.getSpring().setResponse(f8);
        cOUISpringAnimation.getSpring().setBounce(fMin);
        cOUISpringAnimation.getSpring().setBlendDuration(0.0f);
        if (TouchMotionDebugFlags.useNormalizedHandUpVelocity) {
            cOUISpringAnimation.setStartVelocity(handUpMaxInitialVelocity);
        }
        boolean z = TouchMotionDebugFlags.clearDragSpringVelocityOnHandUp;
        boolean z2 = TouchMotionDebugFlags.useNormalizedHandUpVelocity;
        if (TouchMotionDebugFlags.logHandUpKinematics || Log.isLoggable(TouchMotionDebugFlags.TAG_HAND_UP, 3)) {
            StringBuilder sbM = ConstraintSet$$ExternalSyntheticOutline0.m("axis=", str, " pan=", f2, " totalDist=");
            VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sbM, f3, " rest=", f4, " norm=");
            VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sbM, f5, " init=", handUpMaxInitialVelocity, " prevVel=0.0 response=");
            VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sbM, f8, " bounce=", fMin, " normHandUp=");
            sbM.append(z2);
            sbM.append(" clearDragVel=");
            sbM.append(z);
            Log.d(TouchMotionDebugFlags.TAG_HAND_UP, sbM.toString());
        }
    }

    @Override // com.coui.appcompat.animation.touchanimation.COUIIComposeMotionUnit
    public final void bind(COUIComposeMotionAnimator cOUIComposeMotionAnimator) {
        if (this.mAnimator != null) {
            if (DEBUG) {
                Log.d("COUIITouchMotionUnit", "bind repeat");
                return;
            }
            return;
        }
        this.mAnimator = cOUIComposeMotionAnimator;
        if (cOUIComposeMotionAnimator instanceof COUITouchMotionAnimator) {
            TouchAnimatorParamProvider paramProvider = ((COUITouchMotionAnimator) cOUIComposeMotionAnimator).getParamProvider();
            this.mParamProvider = paramProvider;
            if (paramProvider != null) {
                this.mTouchParams = paramProvider.getCommonParams();
            }
        }
        onBind();
    }

    public abstract float calculateCurrentEffectiveDistanceX();

    public abstract float calculateCurrentEffectiveDistanceY();

    public void configureParams() {
        refreshParamsFromProvider();
    }

    @Override // com.coui.appcompat.animation.touchanimation.COUIIComposeMotionUnit
    public abstract /* synthetic */ CharSequence getTag();

    public final void handlePointerSwitch(MotionEvent motionEvent, int i, int i2, int i3) {
        int iFindPointerIndex = motionEvent.findPointerIndex(i2);
        if (iFindPointerIndex >= 0) {
            float x = motionEvent.getX(iFindPointerIndex);
            float y = motionEvent.getY(iFindPointerIndex);
            this.mAccumulatedDragX = x - this.mDragStartX;
            this.mAccumulatedDragY = y - this.mDragStartY;
        }
        float x2 = motionEvent.getX(i);
        float y2 = motionEvent.getY(i);
        this.mDragStartX = x2 - this.mAccumulatedDragX;
        this.mDragStartY = y2 - this.mAccumulatedDragY;
        if (DEBUG) {
            StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("handlePointerSwitch: from pointer ", i2, i3, " to ", " mAccumulatedDragX=");
            sbM.append(this.mAccumulatedDragX);
            sbM.append(" mAccumulatedDragY=");
            sbM.append(this.mAccumulatedDragY);
            sbM.append(" newStartX=");
            sbM.append(this.mDragStartX);
            sbM.append(" newStartY=");
            ChildHelper$$ExternalSyntheticOutline0.m(this.mDragStartY, "COUIITouchMotionUnit", sbM);
        }
    }

    public abstract void handleTouchCancel(MotionEvent motionEvent);

    public void handleTouchDown(MotionEvent motionEvent) {
        boolean z = this.mIsAniming;
        cancel();
        int pointerId = motionEvent.getPointerId(0);
        this.mActivePointerId = pointerId;
        int iFindPointerIndex = motionEvent.findPointerIndex(pointerId);
        int i = iFindPointerIndex >= -1 ? iFindPointerIndex : 0;
        if (z) {
            this.mIsAniming = true;
            this.mDragStartX = motionEvent.getX(i) - calculateCurrentEffectiveDistanceX();
            this.mDragStartY = motionEvent.getY(i) - calculateCurrentEffectiveDistanceY();
        } else {
            this.mDragStartX = motionEvent.getX(i);
            this.mDragStartY = motionEvent.getY(i);
        }
        this.mAccumulatedDragX = 0.0f;
        this.mAccumulatedDragY = 0.0f;
        this.mCachedHandUpSpringResult = null;
        refreshDragEffectsAllowedForLocalPosition(motionEvent.getX(i), motionEvent.getY(i));
        if (DEBUG) {
            StringBuilder sb = new StringBuilder("handleTouchDown: mDragStartX: ");
            sb.append(this.mDragStartX);
            sb.append(" mDragStartY: ");
            sb.append(this.mDragStartY);
            sb.append(" dragEffectsAllowed=");
            ChildHelper$$ExternalSyntheticOutline0.m("COUIITouchMotionUnit", sb, this.mDragEffectsAllowedForGesture);
        }
    }

    public void handleTouchUp(float f, float f2, MotionEvent motionEvent) {
        this.mAccumulatedDragX = 0.0f;
        this.mAccumulatedDragY = 0.0f;
        this.mActivePointerId = -1;
    }

    @Override // com.coui.appcompat.animation.touchanimation.COUIIComposeMotionUnit
    public final boolean isAnimationEnded() {
        return !this.mIsAniming;
    }

    public abstract void moveAnimate(float f, float f2, float f3, float f4);

    public void onBind() {
    }

    @Override // com.coui.appcompat.animation.touchanimation.COUIIComposeMotionUnit
    public final void onSizeChanged(int i, int i2) {
        this.mTargetWidth = i;
        this.mTargetHeight = i2;
        configureParams();
    }

    public void onUnBind() {
    }

    public final void refreshDragEffectsAllowedForLocalPosition(float f, float f2) {
        Rect dragEffectBoundsForHitTest;
        TouchAnimatorParamProvider touchAnimatorParamProvider = this.mParamProvider;
        boolean zContains = true;
        if (touchAnimatorParamProvider != null && (dragEffectBoundsForHitTest = touchAnimatorParamProvider.getDragEffectBoundsForHitTest()) != null && !dragEffectBoundsForHitTest.isEmpty()) {
            zContains = true ^ dragEffectBoundsForHitTest.contains(Math.round(f), Math.round(f2));
        }
        this.mDragEffectsAllowedForGesture = zContains;
    }

    public final void refreshParamsFromProvider() {
        TouchAnimatorParamProvider touchAnimatorParamProvider = this.mParamProvider;
        if (touchAnimatorParamProvider != null) {
            this.mTouchParams = touchAnimatorParamProvider.getCommonParams();
        }
    }

    @Override // com.coui.appcompat.animation.touchanimation.COUIIComposeMotionUnit
    public void reset(boolean z) {
        if (!z) {
            this.mDragStartX = 0.0f;
            this.mDragStartY = 0.0f;
            this.mAccumulatedDragX = 0.0f;
            this.mAccumulatedDragY = 0.0f;
            this.mActivePointerId = -1;
            this.mIsAniming = false;
            this.mDragEffectsAllowedForGesture = true;
        }
        if (DEBUG) {
            Log.d("COUIITouchMotionUnit", "reset: unit state reset");
        }
    }

    public final void scheduleAnimation(Object obj) {
        COUIComposeMotionAnimator cOUIComposeMotionAnimator = this.mAnimator;
        if (cOUIComposeMotionAnimator != null) {
            cOUIComposeMotionAnimator.scheduleAnimation(obj);
        }
    }

    public final void unScheduleAnimation(Object obj) {
        COUIComposeMotionAnimator cOUIComposeMotionAnimator = this.mAnimator;
        if (cOUIComposeMotionAnimator != null) {
            cOUIComposeMotionAnimator.unScheduleAnimation(obj);
        }
    }

    @Override // com.coui.appcompat.animation.touchanimation.COUIIComposeMotionUnit
    public final void unbind() {
        onUnBind();
        this.mAnimator = null;
    }
}
