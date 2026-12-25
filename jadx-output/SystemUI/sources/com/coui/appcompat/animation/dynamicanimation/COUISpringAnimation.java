package com.coui.appcompat.animation.dynamicanimation;

import android.os.Looper;
import android.util.AndroidRuntimeException;
import androidx.dynamicanimation.animation.FloatPropertyCompat;
import androidx.dynamicanimation.animation.FloatValueHolder;
import com.coe.expr.Expressions$28$$ExternalSyntheticBUOutline0;
import com.coui.appcompat.animation.COUIAnimatorMonitor;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class COUISpringAnimation extends COUIDynamicAnimation {
    public boolean mEndRequested;
    public float mPendingPosition;
    public COUISpringForce mSpring;

    public COUISpringAnimation(final FloatValueHolder floatValueHolder) {
        this.mAnimatorMonitor = new COUIAnimatorMonitor();
        this.mLogicallyCompleteListeners = new ArrayList();
        this.mVelocity = 0.0f;
        this.mValue = Float.MAX_VALUE;
        this.mStartValueIsSet = false;
        this.mEnableNonMainThread = false;
        this.mAnimationHandler = null;
        this.mRunning = false;
        this.mMaxValue = Float.MAX_VALUE;
        this.mMinValue = -3.4028235E38f;
        this.mLastFrameTime = 0L;
        this.mEndListeners = new ArrayList();
        this.mUpdateListeners = new ArrayList();
        this.mElapsedTime = 0L;
        this.mIsLogicallyEnd = false;
        this.mTarget = null;
        this.mProperty = new FloatPropertyCompat() { // from class: com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.15
            public final /* synthetic */ COUIDynamicAnimation this$0;

            public AnonymousClass15() {
                super("FloatValueHolder");
            }

            @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
            public final float getValue(Object obj) {
                return floatValueHolder.getValue();
            }

            @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
            public final void setValue(Object obj, float f) {
                floatValueHolder.setValue(f);
            }
        };
        this.mMinVisibleChange = 1.0f;
        this.mSpring = null;
        this.mPendingPosition = Float.MAX_VALUE;
        this.mEndRequested = false;
    }

    public final void animateToFinalPosition(float f) {
        if (this.mRunning) {
            this.mPendingPosition = f;
            return;
        }
        if (this.mSpring == null) {
            this.mSpring = new COUISpringForce(f);
        }
        this.mSpring.setFinalPosition(f);
        start();
    }

    public final boolean canSkipToEnd() {
        return this.mSpring.mDampingRatio > 0.0d;
    }

    public final void cancelComplete() {
        cancel();
        this.mPendingPosition = Float.MAX_VALUE;
        this.mVelocity = 0.0f;
        this.mEndRequested = false;
    }

    public COUISpringForce getSpring() {
        return this.mSpring;
    }

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation
    public final boolean isLogicEnd(long j) {
        return ((float) j) >= (getSpring().getFinalResponse() * 1000.0f) + 50.0f;
    }

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation
    public final void onAnimate(long j) {
        this.mElapsedTime += j;
        float blendDuration = getSpring().getBlendDuration();
        if (blendDuration > 0.0f) {
            float f = j;
            setStartValue(this.mValue);
            setStartVelocity(this.mVelocity);
            if (f >= blendDuration) {
                getSpring().updateResponse(getSpring().getFinalResponse());
                getSpring().setBlendDuration(0.0f);
                return;
            }
            float response = getSpring().getResponse();
            getSpring().updateResponse(((getSpring().getFinalResponse() - response) * (f / blendDuration)) + response);
            getSpring().setBlendDuration(blendDuration - f);
        }
    }

    public final void reset() {
        if (!canSkipToEnd()) {
            Expressions$28$$ExternalSyntheticBUOutline0.m("Spring animations can only come to an end when there is damping");
            return;
        }
        cancel();
        float f = this.mPendingPosition;
        if (f != Float.MAX_VALUE) {
            this.mSpring.setFinalPosition(f);
            this.mPendingPosition = Float.MAX_VALUE;
        }
        this.mValue = this.mSpring.getFinalPosition();
        this.mVelocity = 0.0f;
        this.mEndRequested = false;
    }

    public COUISpringAnimation setSpring(COUISpringForce cOUISpringForce) {
        this.mSpring = cOUISpringForce;
        return this;
    }

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation
    public void setValueThreshold(float f) {
    }

    public final void skipToEnd() {
        if (!canSkipToEnd()) {
            Expressions$28$$ExternalSyntheticBUOutline0.m("Spring animations can only come to an end when there is damping");
        } else {
            if (!this.mEnableNonMainThread && Looper.myLooper() != Looper.getMainLooper()) {
                throw new AndroidRuntimeException("Animations may only be started on the main thread");
            }
            if (this.mRunning) {
                this.mEndRequested = true;
            }
        }
    }

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation
    public final void start() {
        COUISpringForce cOUISpringForce = this.mSpring;
        if (cOUISpringForce == null) {
            Expressions$28$$ExternalSyntheticBUOutline0.m("Incomplete SpringAnimation: Either final position or a spring force needs to be set.");
            return;
        }
        double finalPosition = cOUISpringForce.getFinalPosition();
        if (finalPosition > this.mMaxValue) {
            Expressions$28$$ExternalSyntheticBUOutline0.m("Final position of the spring cannot be greater than the max value.");
        } else if (finalPosition < this.mMinValue) {
            Expressions$28$$ExternalSyntheticBUOutline0.m("Final position of the spring cannot be less than the min value.");
        } else {
            this.mSpring.setValueThreshold(getValueThreshold());
            super.start();
        }
    }

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation
    public final boolean updateValueAndVelocity(long j) {
        boolean z = this.mEndRequested;
        float f = this.mPendingPosition;
        if (z) {
            if (f != Float.MAX_VALUE) {
                this.mSpring.setFinalPosition(f);
                this.mPendingPosition = Float.MAX_VALUE;
            }
            this.mValue = this.mSpring.getFinalPosition();
            this.mVelocity = 0.0f;
            this.mEndRequested = false;
            return true;
        }
        COUISpringForce cOUISpringForce = this.mSpring;
        if (f != Float.MAX_VALUE) {
            cOUISpringForce.getFinalPosition();
            long j2 = j / 2;
            COUIDynamicAnimation.MassState massStateUpdateValues = this.mSpring.updateValues(this.mValue, this.mVelocity, j2);
            this.mSpring.setFinalPosition(this.mPendingPosition);
            this.mPendingPosition = Float.MAX_VALUE;
            COUIDynamicAnimation.MassState massStateUpdateValues2 = this.mSpring.updateValues(massStateUpdateValues.mValue, massStateUpdateValues.mVelocity, j2);
            this.mValue = massStateUpdateValues2.mValue;
            this.mVelocity = massStateUpdateValues2.mVelocity;
        } else {
            COUIDynamicAnimation.MassState massStateUpdateValues3 = cOUISpringForce.updateValues(this.mValue, this.mVelocity, j);
            this.mValue = massStateUpdateValues3.mValue;
            this.mVelocity = massStateUpdateValues3.mVelocity;
        }
        float fMax = Math.max(this.mValue, this.mMinValue);
        this.mValue = fMax;
        float fMin = Math.min(fMax, this.mMaxValue);
        this.mValue = fMin;
        if (!this.mSpring.isAtEquilibrium(fMin, this.mVelocity)) {
            return false;
        }
        this.mValue = this.mSpring.getFinalPosition();
        this.mVelocity = 0.0f;
        return true;
    }

    public COUISpringAnimation(Object obj, FloatPropertyCompat floatPropertyCompat, float f) {
        super(floatPropertyCompat, obj);
        this.mSpring = null;
        this.mPendingPosition = Float.MAX_VALUE;
        this.mEndRequested = false;
        this.mSpring = new COUISpringForce(f);
    }

    public COUISpringAnimation(FloatPropertyCompat floatPropertyCompat, Object obj) {
        super(floatPropertyCompat, obj);
        this.mSpring = null;
        this.mPendingPosition = Float.MAX_VALUE;
        this.mEndRequested = false;
    }
}
