package com.oplus.physicsengine.engine;

import android.graphics.RectF;
import com.oplus.physicsengine.common.Compat;
import com.oplus.physicsengine.common.MathUtils;
import com.oplus.physicsengine.common.Vector;
import com.oplus.physicsengine.dynamics.Body;
import com.oplus.physicsengine.dynamics.spring.Spring;
import com.oplus.physicsengine.dynamics.spring.SpringDef;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class ConstraintBehavior extends BaseBehavior {
    public Body mAssistBody;
    public int mCollisionMode;
    public final RectF mConstraintRect = new RectF();
    public boolean mShouldFixXSide = false;
    public boolean mShouldFixYSide = false;
    public float mConstraintPointX = 0.0f;
    public float mConstraintPointY = 0.0f;
    public int mOverBoundsState = 0;

    public ConstraintBehavior(RectF rectF, int i) {
        this.mCollisionMode = i;
        setConstraintRect(rectF);
        if (isCollisionLimitMode()) {
            SpringDef springDef = new SpringDef();
            this.mSpringDef = springDef;
            springDef.frequencyHz = 1.0f;
            springDef.dampingRatio = 0.4f;
        }
    }

    @Override // com.oplus.physicsengine.engine.BaseBehavior
    public final void applySizeChanged(float f, float f2) {
        super.applySizeChanged(f, f2);
        Body body = this.mAssistBody;
        if (body != null) {
            Body body2 = this.mPropertyBody;
            body.setSize(body2.mWidth, body2.mHeight);
        }
    }

    public void calculateConstraintPosition() {
        this.mShouldFixXSide = isOverXBounds();
        this.mShouldFixYSide = isOverYBounds();
        this.mConstraintPointX = getFixedXInActive(this.mPropertyBody.getPosition().mX);
        this.mConstraintPointY = getFixedYInActive(this.mPropertyBody.getPosition().mY);
    }

    public final void checkOverBoundsState(float f, float f2) {
        this.mOverBoundsState = 0;
        RectF rectF = this.mPropertyBody.mActiveRect;
        if (rectF != null) {
            if (this.mIsStarted || !rectF.isEmpty()) {
                RectF rectF2 = this.mPropertyBody.mActiveRect;
                if (f < rectF2.left) {
                    this.mOverBoundsState |= 1;
                } else if (f > rectF2.right) {
                    this.mOverBoundsState |= 4;
                }
                if (f2 < rectF2.top) {
                    this.mOverBoundsState |= 2;
                } else if (f2 > rectF2.bottom) {
                    this.mOverBoundsState |= 8;
                }
            }
        }
    }

    @Override // com.oplus.physicsengine.engine.BaseBehavior
    public final void dispatchChanging() {
        Body body = this.mPropertyBody;
        if (body.mActiveRect != null) {
            checkOverBoundsState(body.getPosition().mX, this.mPropertyBody.getPosition().mY);
        }
        handlePositionChanging();
        super.dispatchChanging();
    }

    public final float getFixedXInActive(float f) {
        RectF rectF = this.mPropertyBody.mActiveRect;
        if (rectF != null && (this.mIsStarted || !rectF.isEmpty())) {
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
        RectF rectF = this.mPropertyBody.mActiveRect;
        if (rectF != null && (this.mIsStarted || !rectF.isEmpty())) {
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
        return 1;
    }

    public void handlePositionChanging() {
        int i = this.mCollisionMode;
        if (i == 0) {
            this.mActiveUIItem.mMoveTarget.set(this.mPropertyBody.getPosition());
            this.mPropertyBody.setPosition(this.mActiveUIItem.mMoveTarget);
            return;
        }
        if (i == 1) {
            this.mActiveUIItem.mMoveTarget.set(this.mPropertyBody.getPosition());
            boolean z = this.mShouldFixXSide;
            UIItem uIItem = this.mActiveUIItem;
            if (z) {
                uIItem.mMoveTarget.mX = this.mAssistBody.getPosition().mX;
            } else {
                this.mConstraintPointX = getFixedXInActive(uIItem.mMoveTarget.mX);
            }
            if (isOverXBounds()) {
                this.mShouldFixXSide = true;
            }
            boolean z2 = this.mShouldFixYSide;
            UIItem uIItem2 = this.mActiveUIItem;
            if (z2) {
                uIItem2.mMoveTarget.mY = this.mAssistBody.getPosition().mY;
            } else {
                this.mConstraintPointY = getFixedYInActive(uIItem2.mMoveTarget.mY);
            }
            if (isOverYBounds()) {
                this.mShouldFixYSide = true;
            }
            transform(this.mActiveUIItem.mMoveTarget);
            return;
        }
        if (i == 2) {
            if (this.mShouldFixXSide || this.mShouldFixYSide) {
                this.mActiveUIItem.mMoveTarget.set(this.mAssistBody.getPosition());
            } else {
                if (this.mOverBoundsState != 0) {
                    Body body = this.mPropertyBody;
                    Vector linearVelocity = body.getLinearVelocity();
                    linearVelocity.mulLocal(0.5f);
                    linearVelocity.mX = -linearVelocity.mX;
                    linearVelocity.mY = -linearVelocity.mY;
                    body.setLinearVelocity(linearVelocity);
                }
                Vector vector = this.mActiveUIItem.mMoveTarget;
                float fixedXInActive = getFixedXInActive(this.mPropertyBody.getPosition().mX);
                float fixedYInActive = getFixedYInActive(this.mPropertyBody.getPosition().mY);
                vector.mX = fixedXInActive;
                vector.mY = fixedYInActive;
                this.mConstraintPointX = getFixedXInActive(this.mActiveUIItem.mMoveTarget.mX);
                this.mConstraintPointY = getFixedYInActive(this.mActiveUIItem.mMoveTarget.mY);
            }
            transform(this.mActiveUIItem.mMoveTarget);
            return;
        }
        if (i == 3) {
            if (this.mShouldFixXSide || this.mShouldFixYSide) {
                this.mActiveUIItem.mMoveTarget.set(this.mAssistBody.getPosition());
            } else {
                if (this.mOverBoundsState != 0) {
                    this.mPropertyBody.getLinearVelocity().setZero();
                }
                Vector vector2 = this.mActiveUIItem.mMoveTarget;
                float fixedXInActive2 = getFixedXInActive(this.mPropertyBody.getPosition().mX);
                float fixedYInActive2 = getFixedYInActive(this.mPropertyBody.getPosition().mY);
                vector2.mX = fixedXInActive2;
                vector2.mY = fixedYInActive2;
                this.mConstraintPointX = getFixedXInActive(this.mActiveUIItem.mMoveTarget.mX);
                this.mConstraintPointY = getFixedYInActive(this.mActiveUIItem.mMoveTarget.mY);
            }
            transform(this.mActiveUIItem.mMoveTarget);
            return;
        }
        if (i != 4) {
            return;
        }
        this.mActiveUIItem.mMoveTarget.set(this.mPropertyBody.getPosition());
        boolean z3 = this.mShouldFixXSide;
        UIItem uIItem3 = this.mActiveUIItem;
        if (z3) {
            uIItem3.mMoveTarget.mX = this.mAssistBody.getPosition().mX;
        } else {
            this.mConstraintPointX = getFixedXInActive(uIItem3.mMoveTarget.mX);
        }
        if (isOverXBounds()) {
            this.mShouldFixXSide = true;
        } else {
            this.mShouldFixXSide = false;
        }
        boolean z4 = this.mShouldFixYSide;
        UIItem uIItem4 = this.mActiveUIItem;
        if (z4) {
            uIItem4.mMoveTarget.mY = this.mAssistBody.getPosition().mY;
        } else {
            this.mConstraintPointY = getFixedYInActive(uIItem4.mMoveTarget.mY);
        }
        if (isOverYBounds()) {
            this.mShouldFixYSide = true;
        } else {
            this.mShouldFixYSide = false;
        }
        transform(this.mActiveUIItem.mMoveTarget);
    }

    public final boolean isCollisionLimitMode() {
        int i = this.mCollisionMode;
        return i == 1 || i == 3 || i == 2 || i == 4;
    }

    public final boolean isOverXBounds() {
        int i = this.mOverBoundsState;
        return ((i & 1) == 0 && (i & 4) == 0) ? false : true;
    }

    public final boolean isOverYBounds() {
        int i = this.mOverBoundsState;
        return ((i & 2) == 0 && (i & 8) == 0) ? false : true;
    }

    @Override // com.oplus.physicsengine.engine.BaseBehavior
    public final boolean isSteady() {
        boolean zIsCollisionLimitMode = isCollisionLimitMode();
        Body body = this.mPropertyBody;
        if (!zIsCollisionLimitMode) {
            Vector vector = body.mLinearVelocity;
            return MathUtils.abs(vector.mX) < Compat.sSteadyAccuracy && MathUtils.abs(vector.mY) < Compat.sSteadyAccuracy;
        }
        Vector vector2 = body.mLinearVelocity;
        if (MathUtils.abs(vector2.mX) < Compat.sSteadyAccuracy && MathUtils.abs(vector2.mY) < Compat.sSteadyAccuracy) {
            Vector position = this.mPropertyBody.getPosition();
            Spring spring = this.mSpring;
            if (spring != null) {
                if (MathUtils.abs(this.mSpring.getTarget().mY - position.mY) + MathUtils.abs(spring.getTarget().mX - position.mX) < Compat.sSteadyAccuracy) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // com.oplus.physicsengine.engine.BaseBehavior
    public final void linkGroundToSpring(Body body) {
        SpringDef springDef;
        if (!isCollisionLimitMode() || (springDef = this.mSpringDef) == null) {
            return;
        }
        springDef.bodyA = body;
        body.setAwake(true);
    }

    @Override // com.oplus.physicsengine.engine.BaseBehavior
    public final void moveToStartValue() {
        UIItem uIItem = this.mActiveUIItem;
        Vector vector = uIItem.mMoveTarget;
        float f = ((uIItem.mStartPosition.mX / Compat.sPhysicalSizeToPixelsRatio) + this.mPropertyBody.getHookPosition().mX) / this.mValueThreshold;
        float f2 = ((this.mActiveUIItem.mStartPosition.mY / Compat.sPhysicalSizeToPixelsRatio) + this.mPropertyBody.getHookPosition().mY) / this.mValueThreshold;
        vector.mX = f;
        vector.mY = f2;
        this.mPropertyBody.setPosition(this.mActiveUIItem.mMoveTarget);
        Body body = this.mAssistBody;
        if (body != null) {
            body.setPosition(this.mActiveUIItem.mMoveTarget);
        }
    }

    @Override // com.oplus.physicsengine.engine.BaseBehavior
    public final void onPropertyBodyCreated() {
        RectF rectF = this.mConstraintRect;
        if (rectF != null && !rectF.isEmpty()) {
            this.mPropertyBody.setOriginActiveRect(this.mConstraintRect);
            this.mPropertyBody.updateActiveRect(this);
            if (isCollisionLimitMode()) {
                Body body = this.mPropertyBody;
                if (body.mActiveConstraintFrequency == 50.0f) {
                    body.setActiveConstraintFrequency(this.mSpringDef.frequencyHz);
                }
            }
        }
        if (this.mSpringDef != null) {
            Body bodyCopyBodyFromPropertyBody = copyBodyFromPropertyBody(LogUtil.TAG_ASSIST, this.mAssistBody);
            this.mAssistBody = bodyCopyBodyFromPropertyBody;
            this.mSpringDef.bodyB = bodyCopyBodyFromPropertyBody;
        }
    }

    @Override // com.oplus.physicsengine.engine.BaseBehavior
    public final void onRemove() {
        super.onRemove();
        Body body = this.mPropertyBody;
        RectF rectF = body.mOriginActiveRect;
        if (rectF != null && !rectF.isEmpty() && body.mActiveConstraintOwner == this) {
            body.mOriginActiveRect = null;
            body.mActiveRect = null;
            body.setActiveConstraintFrequency(50.0f);
        }
        if (isCollisionLimitMode()) {
            if (this.mIsSpringApplied) {
                this.mAnimator.mWorld.destroySpring(this.mSpring);
                this.mSpring = null;
                this.mIsSpringApplied = false;
            }
            this.mOverBoundsState = 0;
            this.mShouldFixXSide = false;
            this.mShouldFixYSide = false;
            this.mAnimator.destroyBody(this.mAssistBody);
        }
    }

    public void setCollisionLimitMode(int i) {
        if (this.mCollisionMode == 0 || i == 0) {
            return;
        }
        this.mCollisionMode = i;
    }

    public void setConstraintRect(RectF rectF) {
        if (rectF == null || rectF.isEmpty()) {
            return;
        }
        this.mConstraintRect.set(rectF);
        Body body = this.mPropertyBody;
        if (body != null) {
            body.setOriginActiveRect(this.mConstraintRect);
            this.mPropertyBody.updateActiveRect(this);
        }
    }

    public final void setSpringProperty(float f, float f2) {
        if (this.mPropertyBody != null && isCollisionLimitMode()) {
            Body body = this.mPropertyBody;
            if (body.mActiveConstraintFrequency == 50.0f) {
                body.setActiveConstraintFrequency(f);
            }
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
    public void startBehavior() {
        super.startBehavior();
        if (this.mPropertyBody.updateActiveRect(this) && isCollisionLimitMode()) {
            checkOverBoundsState(this.mPropertyBody.getPosition().mX, this.mPropertyBody.getPosition().mY);
            calculateConstraintPosition();
            this.mAssistBody.setAwake(true);
            this.mAssistBody.setLinearVelocity(this.mPropertyBody.getLinearVelocity());
            this.mAssistBody.setPosition(this.mPropertyBody.getPosition());
            SpringDef springDef = this.mSpringDef;
            if (this.mIsSpringApplied) {
                return;
            }
            Spring springCreateSpring = createSpring(springDef, this.mPropertyBody);
            this.mSpring = springCreateSpring;
            if (springCreateSpring != null) {
                this.mIsSpringApplied = true;
                float f = this.mConstraintPointX;
                float f2 = this.mConstraintPointY;
                Vector vector = springCreateSpring.mTarget;
                vector.mX = f;
                vector.mY = f2;
            }
        }
    }

    @Override // com.oplus.physicsengine.engine.BaseBehavior
    public boolean stopBehavior() {
        BaseBehavior baseBehavior;
        Body body = this.mPropertyBody;
        RectF rectF = body.mActiveRect;
        if (rectF != null && (baseBehavior = body.mActiveConstraintOwner) != null && baseBehavior == this) {
            rectF.setEmpty();
        }
        if (isCollisionLimitMode()) {
            if (this.mIsSpringApplied) {
                this.mAnimator.mWorld.destroySpring(this.mSpring);
                this.mSpring = null;
                this.mIsSpringApplied = false;
            }
            this.mOverBoundsState = 0;
            this.mShouldFixXSide = false;
            this.mShouldFixYSide = false;
            this.mAssistBody.setAwake(false);
        }
        return super.stopBehavior();
    }

    @Override // com.oplus.physicsengine.engine.BaseBehavior
    public final String toString() {
        return "ConstraintBehavior{sPhysicalSizeToPixelsRatio=" + Compat.sPhysicalSizeToPixelsRatio + ", mConstraintRect=" + this.mConstraintRect + ", mShouldFixXSide=" + this.mShouldFixXSide + ", mShouldFixYSide=" + this.mShouldFixYSide + ", mConstraintPointX=" + this.mConstraintPointX + ", mConstraintPointY=" + this.mConstraintPointY + ", mOverBoundsState=" + this.mOverBoundsState + ", mCollisionMode=" + this.mCollisionMode + ", type=" + getType() + ", mFirstProperty=" + this.mFirstProperty + ", mValueThreshold=" + this.mValueThreshold + ", mTarget=" + this.mTarget + ", mPropertyBody=" + this.mPropertyBody + ", mActiveUIItem=" + this.mActiveUIItem + ", mSpring=" + this.mSpring + ", mSpringDef=" + this.mSpringDef + ", mIsSpringApplied=" + this.mIsSpringApplied + ", mIsStarted=" + this.mIsStarted + ", mHasCustomStartVelocity=" + this.mHasCustomStartVelocity + ", mAssistBody=" + this.mAssistBody + "}@" + hashCode();
    }

    public final void transform(Vector vector) {
        this.mPropertyBody.setPosition(vector);
        Spring spring = this.mSpring;
        if (spring != null) {
            float f = this.mConstraintPointX;
            float f2 = this.mConstraintPointY;
            Vector vector2 = spring.mTarget;
            vector2.mX = f;
            vector2.mY = f2;
            this.mAssistBody.setPosition(vector);
        }
    }
}
