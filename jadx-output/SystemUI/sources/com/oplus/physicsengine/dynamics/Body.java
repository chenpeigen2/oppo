package com.oplus.physicsengine.dynamics;

import android.graphics.RectF;
import com.oplus.physicsengine.common.Compat;
import com.oplus.physicsengine.common.Vector;
import com.oplus.physicsengine.dynamics.spring.Edge;
import com.oplus.physicsengine.engine.BaseBehavior;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class Body {
    public float mActiveConstraintFrequency;
    public BaseBehavior mActiveConstraintOwner;
    public RectF mActiveRect;
    public float mDensity;
    public Edge mEdgeList;
    public final Vector mForce;
    public final boolean mHasSetCenter;
    public float mHeight;
    public final Vector mHookPosition;
    public float mInvMass;
    public boolean mIsAwake;
    public boolean mIsSolved;
    public float mLinearDamping;
    public final Vector mLinearVelocity;
    public float mMass;
    public final Vector mMassCenter;
    public Body mNext;
    public RectF mOriginActiveRect;
    public final Vector mOriginPosition;
    public Body mPrev;
    public int mProperty;
    public String mTag;
    public int mType;
    public float mWidth;
    public final Vector mWorldCenter;

    public Body(Vector vector, int i, int i2, float f, float f2) {
        Vector vector2 = new Vector();
        this.mOriginPosition = vector2;
        this.mMassCenter = new Vector();
        this.mWorldCenter = new Vector();
        this.mHookPosition = new Vector(0.0f, 0.0f);
        this.mLinearVelocity = new Vector();
        this.mForce = new Vector();
        this.mActiveConstraintOwner = null;
        this.mIsAwake = false;
        this.mActiveConstraintFrequency = 50.0f;
        this.mHasSetCenter = false;
        this.mIsSolved = false;
        this.mTag = "";
        setType(i);
        setProperty(i2);
        vector2.set(vector);
        this.mDensity = 1.0f;
        setSize(f, f2);
        this.mHasSetCenter = true;
        this.mEdgeList = null;
        this.mPrev = null;
        this.mNext = null;
    }

    private final void setMass(float f) {
        if (f < 1.0f) {
            f = 1.0f;
        }
        this.mMass = f;
        this.mInvMass = 1.0f / f;
    }

    private void setProperty(int i) {
        this.mProperty = i;
    }

    private void setType(int i) {
        this.mType = i;
    }

    public final Vector getHookPosition() {
        return this.mHookPosition;
    }

    public final float getLinearDamping() {
        return this.mLinearDamping;
    }

    public final Vector getLinearVelocity() {
        return this.mLinearVelocity;
    }

    public final float getMass() {
        return this.mMass;
    }

    public final Vector getPosition() {
        return this.mOriginPosition;
    }

    public int getProperty() {
        return this.mProperty;
    }

    public String getTag() {
        return this.mTag;
    }

    public int getType() {
        return this.mType;
    }

    public final Vector getWorldCenter() {
        return this.mWorldCenter;
    }

    public void setActiveConstraintFrequency(float f) {
        this.mActiveConstraintFrequency = f;
    }

    public void setAwake(boolean z) {
        this.mIsAwake = z;
    }

    public void setDensity(float f) {
        this.mDensity = f;
    }

    public final void setLinearDamping(float f) {
        this.mLinearDamping = f;
    }

    public final void setLinearVelocity(Vector vector) {
        if (this.mType == 0) {
            return;
        }
        this.mLinearVelocity.set(vector);
    }

    public void setOriginActiveRect(RectF rectF) {
        if (rectF == null || rectF.isEmpty()) {
            return;
        }
        if (this.mOriginActiveRect == null) {
            this.mOriginActiveRect = new RectF();
        }
        RectF rectF2 = this.mOriginActiveRect;
        float f = rectF.left;
        float f2 = Compat.sPhysicalSizeToPixelsRatio;
        rectF2.set(f / f2, rectF.top / f2, rectF.right / f2, rectF.bottom / f2);
    }

    public final void setPosition(Vector vector) {
        this.mOriginPosition.set(vector);
        this.mWorldCenter.set(vector).addLocal(this.mMassCenter);
    }

    public final void setSize(float f, float f2) {
        this.mWidth = f;
        this.mHeight = f2;
        if (this.mType == 0) {
            setMass(1.0f);
            setLinearDamping(0.0f);
            return;
        }
        setMass(f * f2 * this.mDensity);
        setLinearDamping((((float) StrictMath.sqrt(this.mMass)) * 2.8600001f) + 2.2141f);
        if (!this.mHasSetCenter || this.mProperty == 1) {
            float f3 = this.mWidth * 0.5f;
            float f4 = this.mHeight * 0.5f;
            Vector vector = this.mMassCenter;
            vector.mX = f3;
            vector.mY = f4;
            this.mWorldCenter.set(this.mOriginPosition).addLocal(vector);
        }
    }

    public void setTag(String str) {
        this.mTag = str;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Body{mType=");
        sb.append(this.mType);
        sb.append(", mProperty=");
        sb.append(this.mProperty);
        sb.append(", mLinearVelocity=");
        Vector vector = this.mLinearVelocity;
        sb.append(vector);
        sb.append(", mLinearDamping=");
        sb.append(this.mLinearDamping);
        sb.append(", mPosition=");
        sb.append(this.mOriginPosition);
        sb.append(", mHookPosition=");
        sb.append(this.mHookPosition);
        sb.append(", mOriginActiveRect=");
        sb.append(this.mOriginActiveRect);
        sb.append(", mActiveRect=");
        sb.append(this.mActiveRect);
        sb.append(", mMassCenter='");
        sb.append(this.mMassCenter);
        sb.append(", mWorldCenter='");
        sb.append(this.mWorldCenter);
        sb.append(", mLinearVelocity='");
        sb.append(vector);
        sb.append(", mForce='");
        sb.append(this.mForce);
        sb.append(", mWidth='");
        sb.append(this.mWidth);
        sb.append(", mHeight='");
        sb.append(this.mHeight);
        sb.append(", mDensity='");
        sb.append(this.mDensity);
        sb.append(", mMass='");
        sb.append(this.mMass);
        sb.append(", mInvMass='");
        sb.append(this.mInvMass);
        sb.append(", mLinearDamping='");
        sb.append(this.mLinearDamping);
        sb.append(", mType='");
        sb.append(this.mType);
        sb.append(", mIsSolved='");
        sb.append(this.mIsSolved);
        sb.append(", mTag='");
        sb.append(this.mTag);
        sb.append("}@");
        sb.append(hashCode());
        return sb.toString();
    }

    public final boolean updateActiveRect(BaseBehavior baseBehavior) {
        RectF rectF = this.mOriginActiveRect;
        if (rectF == null || rectF.isEmpty()) {
            return false;
        }
        this.mActiveConstraintOwner = baseBehavior;
        if (this.mActiveRect == null) {
            this.mActiveRect = new RectF();
        }
        RectF rectF2 = this.mActiveRect;
        RectF rectF3 = this.mOriginActiveRect;
        float f = rectF3.left;
        Vector vector = this.mHookPosition;
        float f2 = vector.mX;
        float f3 = rectF3.top;
        float f4 = vector.mY;
        rectF2.set(f + f2, f3 + f4, rectF3.right - (this.mWidth - f2), rectF3.bottom - (this.mHeight - f4));
        return true;
    }
}
