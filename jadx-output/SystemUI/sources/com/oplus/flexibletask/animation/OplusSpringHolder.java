package com.oplus.flexibletask.animation;

import android.util.Log;
import com.oplus.animation.FloatPropertyCompat;
import com.oplus.flexibletask.animation.SurfaceAnimValueHolder;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class OplusSpringHolder {
    private static final int FIFTY = 50;
    private static final int ONE_THOUSAND = 1000;
    private static final String TAG = "OplusSpringHolder";
    private static final float THRESHOLD_MULTIPLIER = 0.75f;
    private static final float UNSET = Float.MAX_VALUE;
    private float mMinVisibleChange;
    private boolean mPrimaryProperty;
    final FloatPropertyCompat mProperty;
    final Object mTarget;
    float mVelocity = 0.0f;
    float mMaxValue = UNSET;
    float mMinValue = -UNSET;
    float mValue = UNSET;
    private float mPendingPosition = UNSET;
    private SpringForce mSpring = null;
    private long mElapsedTime = 0;
    private boolean mIsLogicallyEnd = false;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class MassState {
        float mValue;
        float mVelocity;
    }

    public OplusSpringHolder(SurfaceAnimValueHolder surfaceAnimValueHolder, SurfaceAnimValueHolder.SurfaceProperty surfaceProperty) {
        this.mTarget = surfaceAnimValueHolder;
        this.mProperty = surfaceProperty;
        this.mPrimaryProperty = surfaceProperty.isPrimaryProperty();
        SpringForce springForce = new SpringForce();
        springForce.setDampingRatio(surfaceProperty.getDampingRatio());
        springForce.setStiffness(surfaceProperty.getStiffness());
        setStartValue(surfaceProperty.getStartVal());
        setStartVelocity(surfaceProperty.getStartVelocity());
        springForce.setFinalPosition(surfaceProperty.getFinalVal());
        setMinimumVisibleChange(surfaceProperty.getMinimumVisibleChange());
        setSpring(springForce);
    }

    private float getSpringResponse() {
        SpringForce springForce = this.mSpring;
        return (float) (6.283185307179586d / Math.sqrt((springForce == null || springForce.getStiffness() == 0.0f) ? 1.0f : this.mSpring.getStiffness()));
    }

    private float getValueThreshold() {
        return this.mMinVisibleChange * 0.75f;
    }

    private boolean isAtEquilibrium(float f, float f2) {
        return this.mSpring.isAtEquilibrium(f, f2);
    }

    private void setValueThreshold(float f) {
    }

    public void animateToFinalPosition(float f) {
        if (this.mSpring == null) {
            this.mSpring = new SpringForce(f);
        }
        this.mSpring.setFinalPosition(f);
    }

    public float getAcceleration(float f, float f2) {
        SpringForce springForce = this.mSpring;
        if (springForce == null) {
            return 1.0f;
        }
        return springForce.getAcceleration(f, f2);
    }

    public FloatPropertyCompat getProperty() {
        return this.mProperty;
    }

    public SpringForce getSpring() {
        return this.mSpring;
    }

    public Object getTarget() {
        return this.mTarget;
    }

    public void initStart() {
        SpringForce springForce = this.mSpring;
        if (springForce == null) {
            return;
        }
        springForce.setValueThreshold(getValueThreshold());
    }

    public boolean isIsLogicallyEnd() {
        return this.mIsLogicallyEnd;
    }

    public boolean isLogicEnd(long j) {
        return ((float) j) >= (getSpringResponse() * 1000.0f) + 50.0f;
    }

    public boolean isPrimaryProperty() {
        return this.mPrimaryProperty;
    }

    public void onLogicallyEnd(boolean z) {
        if (this.mIsLogicallyEnd) {
            return;
        }
        this.mIsLogicallyEnd = true;
    }

    public void onStartAnimation() {
        this.mElapsedTime = 0L;
        this.mIsLogicallyEnd = false;
    }

    public OplusSpringHolder setMaxValue(float f) {
        this.mMaxValue = f;
        return this;
    }

    public OplusSpringHolder setMinValue(float f) {
        this.mMinValue = f;
        return this;
    }

    public OplusSpringHolder setMinimumVisibleChange(float f) {
        if (f <= 0.0f) {
            Path$$ExternalSyntheticBUOutline0.m("Minimum visible change must be positive.");
            return null;
        }
        this.mMinVisibleChange = f;
        setValueThreshold(f * 0.75f);
        return this;
    }

    public OplusSpringHolder setSpring(SpringForce springForce) {
        this.mSpring = springForce;
        return this;
    }

    public void setStartCalLogic(boolean z) {
        onStartAnimation();
    }

    public OplusSpringHolder setStartValue(float f) {
        this.mValue = f;
        return this;
    }

    public OplusSpringHolder setStartVelocity(float f) {
        this.mVelocity = f;
        return this;
    }

    public String toString() {
        return "OplusSpringHolder{mProperty=" + this.mProperty + ", mTarget=" + this.mTarget + '}';
    }

    public boolean updateValueAndVelocity(long j, boolean z) {
        SpringForce springForce = this.mSpring;
        if (springForce == null) {
            Log.w(TAG, " updateValueAndVelocity not set spring.");
            return true;
        }
        this.mElapsedTime += j;
        float f = this.mPendingPosition;
        if (z) {
            if (f != UNSET) {
                springForce.setFinalPosition(f);
                this.mPendingPosition = UNSET;
            }
            this.mValue = this.mSpring.getFinalPosition();
            this.mVelocity = 0.0f;
            return true;
        }
        if (f != UNSET) {
            springForce.getFinalPosition();
            long j2 = j / 2;
            MassState massStateUpdateValues = this.mSpring.updateValues(this.mValue, this.mVelocity, j2);
            this.mSpring.setFinalPosition(this.mPendingPosition);
            this.mPendingPosition = UNSET;
            MassState massStateUpdateValues2 = this.mSpring.updateValues(massStateUpdateValues.mValue, massStateUpdateValues.mVelocity, j2);
            this.mValue = massStateUpdateValues2.mValue;
            this.mVelocity = massStateUpdateValues2.mVelocity;
        } else {
            MassState massStateUpdateValues3 = springForce.updateValues(this.mValue, this.mVelocity, j);
            this.mValue = massStateUpdateValues3.mValue;
            this.mVelocity = massStateUpdateValues3.mVelocity;
        }
        float fMax = Math.max(this.mValue, this.mMinValue);
        this.mValue = fMax;
        float fMin = Math.min(fMax, this.mMaxValue);
        this.mValue = fMin;
        if (!isAtEquilibrium(fMin, this.mVelocity)) {
            return false;
        }
        this.mValue = this.mSpring.getFinalPosition();
        this.mVelocity = 0.0f;
        return true;
    }

    public boolean isLogicEnd() {
        return this.mPrimaryProperty && isLogicEnd(this.mElapsedTime);
    }

    public <K> OplusSpringHolder(K k, FloatPropertyCompat<K> floatPropertyCompat) {
        this.mTarget = k;
        this.mProperty = floatPropertyCompat;
    }
}
