package com.oplus.physicsengine.dynamics.spring;

import com.oplus.physicsengine.common.Mat22;
import com.oplus.physicsengine.common.Vector;
import com.oplus.physicsengine.dynamics.Body;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class Spring {
    public float mBeta;
    public Body mBodyA;
    public Body mBodyB;
    public float mDampingRatio;
    public Edge mEdgeA;
    public Edge mEdgeB;
    public float mFrequencyHz;
    public float mGamma;
    public Vector mImpulse;
    public Vector mImpulseTemp;
    public float mInvMass;
    public boolean mIsSolved;
    public Vector mLocalAnchor;
    public Mat22 mMass;
    public float mMaxForce;
    public Spring mNext;
    public Vector mPositionCenter;
    public Spring mPrev;
    public Vector mTarget;

    public final Body getBodyA() {
        return this.mBodyA;
    }

    public final Body getBodyB() {
        return this.mBodyB;
    }

    public Vector getTarget() {
        return this.mTarget;
    }

    public void setDampingRatio(float f) {
        this.mDampingRatio = f;
    }

    public void setFrequency(float f) {
        this.mFrequencyHz = f;
    }

    public void setTarget(Vector vector) {
        this.mTarget.set(vector);
    }

    public final String toString() {
        return "Spring{mIsSolved=" + this.mIsSolved + ", mFrequencyHz=" + this.mFrequencyHz + ", mDampingRatio=" + this.mDampingRatio + ", mBeta=" + this.mBeta + ", mMaxForce=" + this.mMaxForce + ", mGamma=" + this.mGamma + ", mInvMass=" + this.mInvMass + ", mTarget=" + this.mTarget + ", mLocalAnchor=" + this.mLocalAnchor + ", mPositionCenter=" + this.mPositionCenter + ", mImpulse=" + this.mImpulse + ", mImpulseTemp=" + this.mImpulseTemp + "}@" + hashCode();
    }
}
