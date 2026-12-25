package com.android.wm.shell.bubbles.animation;

import android.graphics.Matrix;
import androidx.dynamicanimation.animation.FloatPropertyCompat;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class AnimatableScaleMatrix extends Matrix {
    public static final FloatPropertyCompat SCALE_X = new FloatPropertyCompat("matrixScaleX") { // from class: com.android.wm.shell.bubbles.animation.AnimatableScaleMatrix.1
        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public float getValue(AnimatableScaleMatrix animatableScaleMatrix) {
            return AnimatableScaleMatrix.getAnimatableValueForScaleFactor(animatableScaleMatrix.mScaleX);
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public void setValue(AnimatableScaleMatrix animatableScaleMatrix, float f) {
            animatableScaleMatrix.setScaleX(f * 0.002f);
        }
    };
    public static final FloatPropertyCompat SCALE_Y = new FloatPropertyCompat("matrixScaleY") { // from class: com.android.wm.shell.bubbles.animation.AnimatableScaleMatrix.2
        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public float getValue(AnimatableScaleMatrix animatableScaleMatrix) {
            return AnimatableScaleMatrix.getAnimatableValueForScaleFactor(animatableScaleMatrix.mScaleY);
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public void setValue(AnimatableScaleMatrix animatableScaleMatrix, float f) {
            animatableScaleMatrix.setScaleY(f * 0.002f);
        }
    };
    private float mScaleX = 1.0f;
    private float mScaleY = 1.0f;
    private float mPivotX = 0.0f;
    private float mPivotY = 0.0f;

    public static float getAnimatableValueForScaleFactor(float f) {
        return f * 499.99997f;
    }

    @Override // android.graphics.Matrix
    public boolean equals(Object obj) {
        return obj == this;
    }

    public float getPivotX() {
        return this.mPivotX;
    }

    public float getPivotY() {
        return this.mPivotY;
    }

    public float getScaleX() {
        return this.mScaleX;
    }

    public float getScaleY() {
        return this.mScaleY;
    }

    @Override // android.graphics.Matrix
    public int hashCode() {
        return System.identityHashCode(this);
    }

    public void setPivotX(float f) {
        this.mPivotX = f;
        super.setScale(this.mScaleX, this.mScaleY, f, this.mPivotY);
    }

    public void setPivotY(float f) {
        this.mPivotY = f;
        super.setScale(this.mScaleX, this.mScaleY, this.mPivotX, f);
    }

    @Override // android.graphics.Matrix
    public void setScale(float f, float f2, float f3, float f4) {
        this.mScaleX = f;
        this.mScaleY = f2;
        this.mPivotX = f3;
        this.mPivotY = f4;
        super.setScale(f, f2, f3, f4);
    }

    public void setScaleX(float f) {
        this.mScaleX = f;
        super.setScale(f, this.mScaleY, this.mPivotX, this.mPivotY);
    }

    public void setScaleY(float f) {
        this.mScaleY = f;
        super.setScale(this.mScaleX, f, this.mPivotX, this.mPivotY);
    }
}
