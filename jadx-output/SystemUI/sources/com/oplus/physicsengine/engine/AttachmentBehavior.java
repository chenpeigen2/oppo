package com.oplus.physicsengine.engine;

import android.graphics.RectF;
import com.oplus.physicsengine.common.Compat;
import com.oplus.physicsengine.common.Debug;
import com.oplus.physicsengine.common.MathUtils;
import com.oplus.physicsengine.common.Vector;
import com.oplus.physicsengine.dynamics.Body;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class AttachmentBehavior extends ConstraintBehavior {
    public int mAttachmentType;
    public float mBottomSideChangedThreshold;
    public int mBoundsSide;
    public final float mChangeSideVelocityLimit;
    public int mCurrentSide;
    public float mCustomLinearDamping;
    public float mLeftSideChangedThreshold;
    public float mOriginLinearDamping;
    public float mRightSideChangedThreshold;
    public float mTopSideChangedThreshold;

    public AttachmentBehavior(RectF rectF) {
        super(rectF, 1);
        this.mChangeSideVelocityLimit = 27.0f * Compat.sPhysicalSizeToPixelsRatio;
        this.mCurrentSide = 5;
        this.mLeftSideChangedThreshold = Float.MAX_VALUE;
        this.mRightSideChangedThreshold = Float.MAX_VALUE;
        this.mTopSideChangedThreshold = Float.MAX_VALUE;
        this.mBottomSideChangedThreshold = Float.MAX_VALUE;
        this.mOriginLinearDamping = 0.0f;
        this.mCustomLinearDamping = 0.0f;
        this.mAttachmentType = 0;
        this.mBoundsSide = 15;
    }

    public final void attachCloseSideWithConstraint() {
        int i = this.mBoundsSide;
        float f = (i & 1) != 0 ? this.mConstraintPointX - this.mPropertyBody.mActiveRect.left : Float.MAX_VALUE;
        float f2 = (i & 2) != 0 ? this.mPropertyBody.mActiveRect.right - this.mConstraintPointX : Float.MAX_VALUE;
        float f3 = (i & 4) != 0 ? this.mConstraintPointY - this.mPropertyBody.mActiveRect.top : Float.MAX_VALUE;
        float f4 = (i & 8) != 0 ? this.mPropertyBody.mActiveRect.bottom - this.mConstraintPointY : Float.MAX_VALUE;
        if (f > this.mLeftSideChangedThreshold && (this.mCurrentSide & 1) != 0) {
            f = Float.MAX_VALUE;
        }
        if (f2 > this.mRightSideChangedThreshold && (this.mCurrentSide & 2) != 0) {
            f2 = Float.MAX_VALUE;
        }
        if (f3 > this.mTopSideChangedThreshold && (this.mCurrentSide & 4) != 0) {
            f3 = Float.MAX_VALUE;
        }
        float f5 = (f4 <= this.mBottomSideChangedThreshold || (this.mCurrentSide & 8) == 0) ? f4 : Float.MAX_VALUE;
        int i2 = this.mAttachmentType;
        if (i2 == 0) {
            float f6 = f3 < f5 ? f3 : f5;
            float f7 = f < f2 ? f : f2;
            if (f6 >= f7) {
                f6 = f7;
            }
            if (MathUtils.floatEquals(f6, f)) {
                convertToLeft();
            } else if (MathUtils.floatEquals(f6, f2)) {
                convertToRight();
            } else if (MathUtils.floatEquals(f6, f3)) {
                convertToTop();
            } else if (MathUtils.floatEquals(f6, f5)) {
                convertToBottom();
            }
        } else if (i2 == 1) {
            float f8 = f < f2 ? f : f2;
            float f9 = f3 < f5 ? f3 : f5;
            if (MathUtils.floatEquals(f8, f)) {
                convertToLeft();
            } else if (MathUtils.floatEquals(f8, f2)) {
                convertToRight();
            }
            if (MathUtils.floatEquals(f9, f3)) {
                convertToTop();
            } else if (MathUtils.floatEquals(f9, f5)) {
                convertToBottom();
            }
        }
        if (Debug.sDebug) {
            Debug.logD("AttachmentBehavior : attachCloseSideWithConstraint mPropertyBody.mActiveRect =:" + this.mPropertyBody.mActiveRect + ",mCurrentSide =:" + this.mCurrentSide);
        }
    }

    @Override // com.oplus.physicsengine.engine.ConstraintBehavior
    public final void calculateConstraintPosition() {
        Vector vector = this.mActiveUIItem.mStartVelocity;
        float f = vector.mX;
        float f2 = vector.mY;
        int i = this.mAttachmentType;
        float f3 = this.mChangeSideVelocityLimit;
        if (i == 0) {
            if (((float) StrictMath.sqrt((f2 * f2) + (f * f))) < ((float) StrictMath.sqrt(f3 * f3)) || this.mOverBoundsState != 0) {
                convertToCloseSide();
                return;
            }
        } else if (i == 1) {
            if (((float) StrictMath.sqrt((f2 * f2) + (f * f))) < ((float) StrictMath.sqrt(f3 * f3))) {
                convertToCloseSide();
                return;
            }
        }
        int i2 = this.mAttachmentType;
        if (i2 != 0) {
            if (i2 != 1) {
                return;
            }
            Vector vector2 = this.mActiveUIItem.mStartVelocity;
            float f4 = vector2.mX;
            float f5 = vector2.mY;
            if (f4 <= 0.0f) {
                convertToLeft();
            } else {
                convertToRight();
            }
            if (f5 <= 0.0f) {
                convertToTop();
                return;
            } else {
                convertToBottom();
                return;
            }
        }
        Vector vector3 = this.mActiveUIItem.mStartVelocity;
        float f6 = vector3.mX;
        float f7 = vector3.mY;
        Vector position = this.mPropertyBody.getPosition();
        RectF rectF = this.mPropertyBody.mActiveRect;
        float f8 = rectF.left;
        float f9 = rectF.right;
        float f10 = rectF.top;
        float f11 = rectF.bottom;
        float f12 = f6 == 0.0f ? Float.MAX_VALUE : f7 / f6;
        if (f6 <= 0.0f) {
            float f13 = position.mY;
            float f14 = position.mX;
            float f15 = f14 - f8;
            float f16 = (f13 - f10) / f15;
            if (f7 <= 0.0f && f12 > f16) {
                this.mConstraintPointY = f10;
                this.mConstraintPointX = getFixedXInActive(((f10 - f13) / f12) + f14);
                attachCloseSideWithConstraint();
                return;
            }
            float f17 = (f13 - f11) / f15;
            if (f7 <= 0.0f || f12 > f17) {
                this.mConstraintPointX = f8;
                this.mConstraintPointY = getFixedYInActive(((f8 - f14) * f12) + f13);
                attachCloseSideWithConstraint();
                return;
            } else {
                this.mConstraintPointY = f11;
                this.mConstraintPointX = getFixedXInActive(((f11 - f13) / f12) + f14);
                attachCloseSideWithConstraint();
                return;
            }
        }
        float f18 = position.mY;
        float f19 = position.mX;
        float f20 = f19 - f9;
        float f21 = (f18 - f10) / f20;
        if (f7 <= 0.0f && f12 <= f21) {
            this.mConstraintPointY = f10;
            this.mConstraintPointX = getFixedXInActive(((f10 - f18) / f12) + f19);
            attachCloseSideWithConstraint();
            return;
        }
        float f22 = (f18 - f11) / f20;
        if (f7 <= 0.0f || f12 <= f22) {
            this.mConstraintPointX = f9;
            this.mConstraintPointY = getFixedYInActive(((f9 - f19) * f12) + f18);
            attachCloseSideWithConstraint();
        } else {
            this.mConstraintPointY = f11;
            this.mConstraintPointX = getFixedXInActive(((f11 - f18) / f12) + f19);
            attachCloseSideWithConstraint();
        }
    }

    public final void convertToBottom() {
        this.mConstraintPointY = this.mPropertyBody.mActiveRect.bottom;
        this.mCurrentSide = ((~(this.mAttachmentType == 1 ? 12 : this.mCurrentSide)) & this.mCurrentSide) | 8;
    }

    public final void convertToCloseSide() {
        this.mConstraintPointX = getFixedXInActive(this.mActiveUIItem.mMoveTarget.mX);
        this.mConstraintPointY = getFixedYInActive(this.mActiveUIItem.mMoveTarget.mY);
        if (Debug.sDebug) {
            Debug.logD("AttachmentBehavior : convertToCloseSide mConstraintPointX =:" + this.mConstraintPointX + ",mConstraintPointY =:" + this.mConstraintPointY + ",mActiveUIItem.mMoveTarget =:" + this.mActiveUIItem.mMoveTarget);
        }
        attachCloseSideWithConstraint();
    }

    public final void convertToLeft() {
        this.mConstraintPointX = this.mPropertyBody.mActiveRect.left;
        this.mCurrentSide = ((~(this.mAttachmentType == 1 ? 3 : this.mCurrentSide)) & this.mCurrentSide) | 1;
    }

    public final void convertToRight() {
        this.mConstraintPointX = this.mPropertyBody.mActiveRect.right;
        this.mCurrentSide = ((~(this.mAttachmentType == 1 ? 3 : this.mCurrentSide)) & this.mCurrentSide) | 2;
    }

    public final void convertToTop() {
        this.mConstraintPointY = this.mPropertyBody.mActiveRect.top;
        this.mCurrentSide = ((~(this.mAttachmentType == 1 ? 12 : this.mCurrentSide)) & this.mCurrentSide) | 4;
    }

    public int getCurrentBodySide() {
        return this.mCurrentSide;
    }

    @Override // com.oplus.physicsengine.engine.ConstraintBehavior, com.oplus.physicsengine.engine.BaseBehavior
    public int getType() {
        return 3;
    }

    @Override // com.oplus.physicsengine.engine.ConstraintBehavior
    public final void handlePositionChanging() {
        int i = this.mAttachmentType;
        if (i != 0) {
            if (i == 1) {
                this.mActiveUIItem.mMoveTarget.set(this.mAssistBody.getPosition());
                transform(this.mActiveUIItem.mMoveTarget);
                return;
            }
            return;
        }
        this.mActiveUIItem.mMoveTarget.set(this.mAssistBody.getPosition());
        if ((this.mCurrentSide & 3) != 0) {
            if (!this.mShouldFixYSide) {
                this.mActiveUIItem.mMoveTarget.mY = this.mPropertyBody.getPosition().mY;
                this.mConstraintPointY = getFixedYInActive(this.mActiveUIItem.mMoveTarget.mY);
            }
            if (isOverYBounds()) {
                this.mShouldFixYSide = true;
            }
        }
        if ((this.mCurrentSide & 12) != 0) {
            if (!this.mShouldFixXSide) {
                this.mActiveUIItem.mMoveTarget.mX = this.mPropertyBody.getPosition().mX;
                this.mConstraintPointX = getFixedXInActive(this.mActiveUIItem.mMoveTarget.mX);
            }
            if (isOverXBounds()) {
                this.mShouldFixXSide = true;
            }
        }
        if (this.mShouldFixXSide && this.mShouldFixYSide) {
            this.mActiveUIItem.mMoveTarget.set(this.mAssistBody.getPosition());
        }
        transform(this.mActiveUIItem.mMoveTarget);
    }

    public void setAttachmentType(int i) {
        this.mAttachmentType = i;
    }

    public void setBottomSideChangedThreshold(float f) {
        this.mBottomSideChangedThreshold = f / Compat.sPhysicalSizeToPixelsRatio;
    }

    public void setBoundsSide(int i) {
        this.mBoundsSide = i;
    }

    public void setLeftSideChangedThreshold(float f) {
        this.mLeftSideChangedThreshold = f / Compat.sPhysicalSizeToPixelsRatio;
    }

    public AttachmentBehavior setLinearDamping(float f) {
        this.mCustomLinearDamping = f;
        return this;
    }

    public void setRightSideChangedThreshold(float f) {
        this.mRightSideChangedThreshold = f / Compat.sPhysicalSizeToPixelsRatio;
    }

    public void setTopSideChangedThreshold(float f) {
        this.mTopSideChangedThreshold = f / Compat.sPhysicalSizeToPixelsRatio;
    }

    public final void start() {
        super.startBehavior();
        float f = this.mCustomLinearDamping;
        if (f != 0.0f) {
            Body body = this.mPropertyBody;
            this.mOriginLinearDamping = body.mLinearDamping;
            body.setLinearDamping(f);
            Body body2 = this.mAssistBody;
            if (body2 != null) {
                body2.setLinearDamping(this.mCustomLinearDamping);
            }
        }
    }

    @Override // com.oplus.physicsengine.engine.ConstraintBehavior, com.oplus.physicsengine.engine.BaseBehavior
    public final boolean stopBehavior() {
        float f = this.mOriginLinearDamping;
        if (f != 0.0f) {
            this.mPropertyBody.setLinearDamping(f);
            Body body = this.mAssistBody;
            if (body != null) {
                body.setLinearDamping(this.mOriginLinearDamping);
            }
        }
        return super.stopBehavior();
    }
}
