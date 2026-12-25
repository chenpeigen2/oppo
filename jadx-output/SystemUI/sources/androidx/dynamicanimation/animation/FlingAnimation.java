package androidx.dynamicanimation.animation;

import androidx.dynamicanimation.animation.DynamicAnimation;
import java.lang.invoke.VarHandle;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class FlingAnimation extends DynamicAnimation {
    public final DragForce mFlingForce;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class DragForce {
        public float mFriction;
        public DynamicAnimation.MassState mMassState;
        public float mVelocityThreshold;

        public float getFrictionScalar() {
            return this.mFriction / (-4.2f);
        }

        public void setFrictionScalar(float f) {
            this.mFriction = f * (-4.2f);
        }

        public void setValueThreshold(float f) {
            this.mVelocityThreshold = f * 62.5f;
        }
    }

    public FlingAnimation(FloatPropertyCompat floatPropertyCompat, Object obj) {
        super(floatPropertyCompat, obj);
        DragForce dragForce = new DragForce();
        dragForce.mFriction = -4.2f;
        dragForce.mMassState = new DynamicAnimation.MassState();
        VarHandle.storeStoreFence();
        this.mFlingForce = dragForce;
        dragForce.setValueThreshold(getValueThreshold());
    }

    public float getFriction() {
        return this.mFlingForce.getFrictionScalar();
    }

    public FlingAnimation setFriction(float f) {
        if (f > 0.0f) {
            this.mFlingForce.setFrictionScalar(f);
            return this;
        }
        Path$$ExternalSyntheticBUOutline0.m("Friction must be positive");
        return null;
    }

    @Override // androidx.dynamicanimation.animation.DynamicAnimation
    public void setValueThreshold(float f) {
        this.mFlingForce.setValueThreshold(f);
    }

    @Override // androidx.dynamicanimation.animation.DynamicAnimation
    public final boolean updateValueAndVelocity(long j) {
        float f = this.mValue;
        float f2 = this.mVelocity;
        DragForce dragForce = this.mFlingForce;
        DynamicAnimation.MassState massState = dragForce.mMassState;
        float fExp = (float) (Math.exp((j / 1000.0f) * dragForce.mFriction) * f2);
        massState.mVelocity = fExp;
        massState.mValue = ((fExp - f2) / dragForce.mFriction) + f;
        if (Math.abs(fExp) < dragForce.mVelocityThreshold) {
            massState.mVelocity = 0.0f;
        }
        float f3 = massState.mValue;
        this.mValue = f3;
        float f4 = massState.mVelocity;
        this.mVelocity = f4;
        float f5 = this.mMinValue;
        if (f3 < f5) {
            this.mValue = f5;
            return true;
        }
        float f6 = this.mMaxValue;
        if (f3 <= f6) {
            return f3 >= f6 || f3 <= f5 || Math.abs(f4) < dragForce.mVelocityThreshold;
        }
        this.mValue = f6;
        return true;
    }

    @Override // androidx.dynamicanimation.animation.DynamicAnimation
    public FlingAnimation setMaxValue(float f) {
        super.setMaxValue(f);
        return this;
    }

    @Override // androidx.dynamicanimation.animation.DynamicAnimation
    public FlingAnimation setMinValue(float f) {
        super.setMinValue(f);
        return this;
    }

    @Override // androidx.dynamicanimation.animation.DynamicAnimation
    public FlingAnimation setStartVelocity(float f) {
        super.setStartVelocity(f);
        return this;
    }
}
