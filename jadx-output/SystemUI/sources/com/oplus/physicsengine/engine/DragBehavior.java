package com.oplus.physicsengine.engine;

import android.graphics.RectF;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import com.oplus.physicsengine.common.Compat;
import com.oplus.physicsengine.common.Debug;
import com.oplus.physicsengine.common.MathUtils;
import com.oplus.physicsengine.common.Vector;
import com.oplus.physicsengine.dynamics.Body;
import com.oplus.physicsengine.dynamics.spring.Spring;
import com.oplus.physicsengine.dynamics.spring.SpringDef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class DragBehavior extends BaseBehavior {
    public boolean mIsDragging = false;
    public boolean mIsEnableOut = true;
    public Body mSimulateBody;
    public Spring mSimulateSpring;
    public final SpringDef mSimulateSpringDef;

    public DragBehavior() {
        SpringDef springDef = new SpringDef();
        this.mSpringDef = springDef;
        springDef.frequencyHz = 4.0f;
        springDef.dampingRatio = 0.2f;
        SpringDef springDef2 = new SpringDef();
        this.mSimulateSpringDef = springDef2;
        springDef2.frequencyHz = 2000000.0f;
        springDef2.dampingRatio = 100.0f;
    }

    @Override // com.oplus.physicsengine.engine.BaseBehavior
    public final void applySizeChanged(float f, float f2) {
        super.applySizeChanged(f, f2);
        Body body = this.mSimulateBody;
        if (body != null) {
            Body body2 = this.mPropertyBody;
            body.setSize(body2.mWidth, body2.mHeight);
        }
    }

    public final void beginDrag(float f, float f2, float f3, float f4) {
        if (Debug.sDebug) {
            StringBuilder sbM = MonoSpline$$ExternalSyntheticOutline0.m("DragBehavior : beginDrag : x =:", f, ",y =:", f2, ",currentX =:");
            sbM.append(f3);
            sbM.append(",currentY =:");
            sbM.append(f4);
            Debug.logD(sbM.toString());
        }
        Body body = this.mPropertyBody;
        Vector vector = body.mHookPosition;
        float f5 = Compat.sPhysicalSizeToPixelsRatio;
        vector.mX = (f - f3) / f5;
        vector.mY = (f2 - f4) / f5;
        body.updateActiveRect(this);
        this.mPropertyBody.mLinearVelocity.setZero();
        Body body2 = this.mSimulateBody;
        if (body2 != null) {
            body2.mLinearVelocity.setZero();
        }
        Vector vector2 = this.mActiveUIItem.mMoveTarget;
        float fixedXInActive = getFixedXInActive(f / Compat.sPhysicalSizeToPixelsRatio);
        float fixedYInActive = getFixedYInActive(f2 / Compat.sPhysicalSizeToPixelsRatio);
        vector2.mX = fixedXInActive;
        vector2.mY = fixedYInActive;
        Vector vector3 = this.mActiveUIItem.mMoveTarget;
        this.mPropertyBody.setPosition(vector3);
        Body body3 = this.mSimulateBody;
        if (body3 != null) {
            body3.setPosition(vector3);
        }
        this.mIsDragging = true;
        super.startBehavior();
        SpringDef springDef = this.mSpringDef;
        if (this.mIsSpringApplied) {
            return;
        }
        Spring springCreateSpring = createSpring(springDef, this.mPropertyBody);
        this.mSpring = springCreateSpring;
        if (springCreateSpring != null) {
            this.mIsSpringApplied = true;
            springCreateSpring.setTarget(this.mActiveUIItem.mMoveTarget);
            Spring springCreateSpring2 = createSpring(this.mSimulateSpringDef, this.mSimulateBody);
            this.mSimulateSpring = springCreateSpring2;
            if (springCreateSpring2 != null) {
                springCreateSpring2.setTarget(this.mActiveUIItem.mMoveTarget);
                this.mSimulateBody.setAwake(true);
            }
        }
    }

    public final void dragTo(float f, float f2) {
        if (Debug.sDebug) {
            Debug.logD("DragBehavior : dragTo : x =:" + f + ",y =:" + f2);
        }
        if (this.mSpring != null) {
            Vector vector = this.mActiveUIItem.mMoveTarget;
            float fixedXInActive = getFixedXInActive(f / Compat.sPhysicalSizeToPixelsRatio);
            float fixedYInActive = getFixedYInActive(f2 / Compat.sPhysicalSizeToPixelsRatio);
            vector.mX = fixedXInActive;
            vector.mY = fixedYInActive;
            this.mSpring.setTarget(this.mActiveUIItem.mMoveTarget);
            Spring spring = this.mSimulateSpring;
            if (spring != null) {
                spring.setTarget(this.mActiveUIItem.mMoveTarget);
            }
        }
    }

    public final void endDrag(float f, float f2) {
        BaseBehavior baseBehavior;
        if (Debug.sDebug) {
            Debug.logD("DragBehavior : endDrag : xVel =:" + f + ",yVel =:" + f2);
        }
        if (this.mIsSpringApplied) {
            this.mAnimator.mWorld.destroySpring(this.mSpring);
            this.mSpring = null;
            this.mIsSpringApplied = false;
            this.mAnimator.mWorld.destroySpring(this.mSimulateSpring);
            this.mSimulateBody.setAwake(false);
        }
        Body body = this.mSimulateBody;
        if (body != null) {
            Vector vector = body.mLinearVelocity;
            float f3 = vector.mX;
            f = f3 == 0.0f ? 0.0f : MathUtils.abs(f) * (f3 / MathUtils.abs(f3));
            float f4 = vector.mY;
            f2 = f4 == 0.0f ? 0.0f : MathUtils.abs(f2) * (f4 / MathUtils.abs(f4));
        }
        Vector vector2 = this.mActiveUIItem.mStartVelocity;
        vector2.mX = f;
        vector2.mY = f2;
        this.mIsDragging = false;
        Body body2 = this.mPropertyBody;
        RectF rectF = body2.mActiveRect;
        if (rectF == null || (baseBehavior = body2.mActiveConstraintOwner) == null || baseBehavior != this) {
            return;
        }
        rectF.setEmpty();
    }

    public final float getFixedXInActive(float f) {
        RectF rectF;
        if (!this.mIsEnableOut && (rectF = this.mPropertyBody.mActiveRect) != null && (this.mIsStarted || !rectF.isEmpty())) {
            RectF rectF2 = this.mPropertyBody.mActiveRect;
            float f2 = rectF2.left;
            if (f < f2) {
                return f2;
            }
            float f3 = rectF2.right;
            if (f > f3) {
                return f3;
            }
        }
        return f;
    }

    public final float getFixedYInActive(float f) {
        RectF rectF;
        if (!this.mIsEnableOut && (rectF = this.mPropertyBody.mActiveRect) != null && (this.mIsStarted || !rectF.isEmpty())) {
            RectF rectF2 = this.mPropertyBody.mActiveRect;
            float f2 = rectF2.top;
            if (f < f2) {
                return f2;
            }
            float f3 = rectF2.bottom;
            if (f > f3) {
                return f3;
            }
        }
        return f;
    }

    @Override // com.oplus.physicsengine.engine.BaseBehavior
    public int getType() {
        return 0;
    }

    @Override // com.oplus.physicsengine.engine.BaseBehavior
    public final boolean isSteady() {
        return !this.mIsDragging;
    }

    @Override // com.oplus.physicsengine.engine.BaseBehavior
    public final void linkGroundToSpring(Body body) {
        SpringDef springDef = this.mSpringDef;
        if (springDef != null) {
            springDef.bodyA = body;
            body.setAwake(true);
        }
        SpringDef springDef2 = this.mSimulateSpringDef;
        if (springDef2 != null) {
            springDef2.bodyA = body;
        }
    }

    @Override // com.oplus.physicsengine.engine.BaseBehavior
    public final void moveToStartValue() {
    }

    @Override // com.oplus.physicsengine.engine.BaseBehavior
    public final void onPropertyBodyCreated() {
        SpringDef springDef = this.mSpringDef;
        if (springDef != null) {
            springDef.bodyB = this.mPropertyBody;
        }
        this.mPropertyBody.setActiveConstraintFrequency(springDef.frequencyHz);
        SpringDef springDef2 = this.mSimulateSpringDef;
        if (springDef2 != null) {
            Body bodyCopyBodyFromPropertyBody = copyBodyFromPropertyBody("SimulateTouch", this.mSimulateBody);
            this.mSimulateBody = bodyCopyBodyFromPropertyBody;
            springDef2.bodyB = bodyCopyBodyFromPropertyBody;
        }
    }

    @Override // com.oplus.physicsengine.engine.BaseBehavior
    public final void onRemove() {
        super.onRemove();
        Body body = this.mSimulateBody;
        if (body != null) {
            this.mAnimator.destroyBody(body);
        }
    }

    public DragBehavior setEnableOut(boolean z) {
        this.mIsEnableOut = z;
        return this;
    }

    public final void setSpringProperty(float f, float f2) {
        Body body = this.mPropertyBody;
        if (body != null) {
            body.setActiveConstraintFrequency(f);
        }
        SpringDef springDef = this.mSpringDef;
        if (springDef != null) {
            springDef.frequencyHz = f;
            springDef.dampingRatio = f2;
            Spring spring = this.mSpring;
            if (spring != null) {
                spring.setFrequency(f);
                this.mSpring.setDampingRatio(f2);
            }
        }
    }

    @Override // com.oplus.physicsengine.engine.BaseBehavior
    public final boolean stopBehavior() {
        if (this.mIsSpringApplied) {
            this.mAnimator.mWorld.destroySpring(this.mSpring);
            this.mSpring = null;
            this.mIsSpringApplied = false;
            this.mAnimator.mWorld.destroySpring(this.mSimulateSpring);
            this.mSimulateBody.setAwake(false);
        }
        return super.stopBehavior();
    }
}
