package com.coui.appcompat.animation.touchanimation;

import android.graphics.Rect;
import com.coui.appcompat.animation.touchanimation.COUITouchMotionAnimator;
import com.coui.appcompat.animation.touchanimation.param.DragDirection;
import com.heytap.accessory.constant.FastPairConstants;
import com.oplus.transition.OplusAnimationController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class TouchMotionParamConfig {
    public COUITouchMotionAnimator.AnimationParamsType mAnimationParamsType;
    public float mDeadZone;
    public float mDeadZoneX;
    public float mDeadZoneY;
    public float mDeformRubberCurveRatio;
    public DragDirection mDragDirection;
    public float mMaxDeformRubberDistance;
    public float mMaxDragDistance;
    public float mMovementStrength;
    public float mPivotX;
    public float mPivotY;
    public float mRubberBandMaxDistance;
    public float mRubberCurveRatio;
    public int mSetFlags = 0;
    public COUITouchMotionAnimator.DeformAnchor mDeformAnchor = COUITouchMotionAnimator.DeformAnchor.CENTER;
    public boolean mAutoDeformAnchorEnable = false;
    public final Rect mDragEffectBoundsRect = new Rect();

    public COUITouchMotionAnimator.AnimationParamsType getAnimationParamsType() {
        return this.mAnimationParamsType;
    }

    public float getDeadZone() {
        return this.mDeadZone;
    }

    @Deprecated
    public float getDeadZoneX() {
        return this.mDeadZoneX;
    }

    @Deprecated
    public float getDeadZoneY() {
        return this.mDeadZoneY;
    }

    public COUITouchMotionAnimator.DeformAnchor getDeformAnchor() {
        return this.mDeformAnchor;
    }

    public float getDeformRubberCurveRatio() {
        return this.mDeformRubberCurveRatio;
    }

    public DragDirection getDragDirection() {
        return this.mDragDirection;
    }

    public Rect getDragEffectBounds() {
        return new Rect(this.mDragEffectBoundsRect);
    }

    public float getMaxDeformRubberDistance() {
        return (this.mSetFlags & FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR) != 0 ? this.mMaxDeformRubberDistance : this.mMaxDragDistance;
    }

    public float getMaxDragDistance() {
        return this.mMaxDragDistance;
    }

    @Deprecated
    public float getMaxGestureDragDistance() {
        return getMaxDeformRubberDistance();
    }

    public float getMaxStretchDistance() {
        return this.mRubberBandMaxDistance;
    }

    @Deprecated
    public float getMovementStrength() {
        return this.mMovementStrength;
    }

    public float getPivotX() {
        return this.mPivotX;
    }

    public float getPivotY() {
        return this.mPivotY;
    }

    public float getRubberBandMaxDistance() {
        return this.mRubberBandMaxDistance;
    }

    public float getRubberCurveRatio() {
        return this.mRubberCurveRatio;
    }

    public TouchMotionParamConfig setAnimationParamsType(COUITouchMotionAnimator.AnimationParamsType animationParamsType) {
        this.mAnimationParamsType = animationParamsType;
        this.mSetFlags |= 256;
        return this;
    }

    public TouchMotionParamConfig setAutoDeformAnchorEnable(boolean z) {
        this.mAutoDeformAnchorEnable = z;
        this.mSetFlags |= 131072;
        return this;
    }

    public TouchMotionParamConfig setDeadZone(float f) {
        this.mDeadZone = f;
        this.mSetFlags |= 1;
        return this;
    }

    @Deprecated
    public TouchMotionParamConfig setDeadZoneX(float f) {
        this.mDeadZoneX = f;
        this.mSetFlags |= 2;
        return this;
    }

    @Deprecated
    public TouchMotionParamConfig setDeadZoneY(float f) {
        this.mDeadZoneY = f;
        this.mSetFlags |= 4;
        return this;
    }

    public TouchMotionParamConfig setDeformAnchor(COUITouchMotionAnimator.DeformAnchor deformAnchor) {
        if (deformAnchor == null) {
            deformAnchor = COUITouchMotionAnimator.DeformAnchor.CENTER;
        }
        this.mDeformAnchor = deformAnchor;
        this.mSetFlags |= OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
        return this;
    }

    public TouchMotionParamConfig setDeformRubberCurveRatio(float f) {
        this.mDeformRubberCurveRatio = f;
        this.mSetFlags |= 32768;
        return this;
    }

    public TouchMotionParamConfig setDragDirection(DragDirection dragDirection) {
        this.mDragDirection = dragDirection;
        this.mSetFlags |= 32;
        return this;
    }

    public TouchMotionParamConfig setDragEffectBounds(Rect rect) {
        this.mSetFlags |= 1024;
        Rect rect2 = this.mDragEffectBoundsRect;
        if (rect == null) {
            rect2.setEmpty();
            return this;
        }
        rect2.set(rect);
        return this;
    }

    public TouchMotionParamConfig setMaxDeformRubberDistance(float f) {
        this.mMaxDeformRubberDistance = f;
        this.mMaxDragDistance = f;
        this.mSetFlags |= 20480;
        return this;
    }

    @Deprecated
    public TouchMotionParamConfig setMaxDragDistance(float f) {
        return setMaxGestureDragDistance(f);
    }

    @Deprecated
    public TouchMotionParamConfig setMaxGestureDragDistance(float f) {
        return setMaxDeformRubberDistance(f);
    }

    public TouchMotionParamConfig setMaxStretchDistance(float f) {
        this.mRubberBandMaxDistance = f;
        this.mSetFlags |= 2048;
        return this;
    }

    @Deprecated
    public TouchMotionParamConfig setMovementStrength(float f) {
        this.mMovementStrength = f;
        this.mSetFlags |= 64;
        return this;
    }

    public TouchMotionParamConfig setPivotX(float f) {
        this.mPivotX = f;
        this.mSetFlags |= 8;
        return this;
    }

    public TouchMotionParamConfig setPivotY(float f) {
        this.mPivotY = f;
        this.mSetFlags |= 16;
        return this;
    }

    @Deprecated
    public TouchMotionParamConfig setRubberBandMaxDistance(float f) {
        return setMaxStretchDistance(f);
    }

    public TouchMotionParamConfig setRubberCurveRatio(float f) {
        this.mRubberCurveRatio = f;
        this.mSetFlags |= 8192;
        return this;
    }
}
