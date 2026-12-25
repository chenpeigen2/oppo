package com.android.systemui.animation.back;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class BackTransformation {
    public float scale;
    private ScalePivotPosition scalePivotPosition;
    public float translateX;
    public float translateY;

    public BackTransformation(float f, float f2, float f3, ScalePivotPosition scalePivotPosition) {
        this.translateX = f;
        this.translateY = f2;
        this.scale = f3;
        this.scalePivotPosition = scalePivotPosition;
    }

    public final ScalePivotPosition component4() {
        return this.scalePivotPosition;
    }

    public final BackTransformation copy(float f, float f2, float f3, ScalePivotPosition scalePivotPosition) {
        return new BackTransformation(f, f2, f3, scalePivotPosition);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BackTransformation)) {
            return false;
        }
        BackTransformation backTransformation = (BackTransformation) obj;
        return Float.compare(this.translateX, backTransformation.translateX) == 0 && Float.compare(this.translateY, backTransformation.translateY) == 0 && Float.compare(this.scale, backTransformation.scale) == 0 && this.scalePivotPosition == backTransformation.scalePivotPosition;
    }

    public final float getScale() {
        return this.scale;
    }

    public final ScalePivotPosition getScalePivotPosition() {
        return this.scalePivotPosition;
    }

    public final float getTranslateX() {
        return this.translateX;
    }

    public final float getTranslateY() {
        return this.translateY;
    }

    public final int hashCode() {
        int iM = ChangeSize$$ExternalSyntheticOutline0.m(this.scale, ChangeSize$$ExternalSyntheticOutline0.m(this.translateY, Float.hashCode(this.translateX) * 31, 31), 31);
        ScalePivotPosition scalePivotPosition = this.scalePivotPosition;
        return iM + (scalePivotPosition == null ? 0 : scalePivotPosition.hashCode());
    }

    public final void setScale(float f) {
        this.scale = f;
    }

    public final void setScalePivotPosition(ScalePivotPosition scalePivotPosition) {
        this.scalePivotPosition = scalePivotPosition;
    }

    public final void setTranslateX(float f) {
        this.translateX = f;
    }

    public final void setTranslateY(float f) {
        this.translateY = f;
    }

    public String toString() {
        float f = this.translateX;
        float f2 = this.translateY;
        float f3 = this.scale;
        ScalePivotPosition scalePivotPosition = this.scalePivotPosition;
        StringBuilder sbM = MonoSpline$$ExternalSyntheticOutline0.m("BackTransformation(translateX=", f, ", translateY=", f2, ", scale=");
        sbM.append(f3);
        sbM.append(", scalePivotPosition=");
        sbM.append(scalePivotPosition);
        sbM.append(")");
        return sbM.toString();
    }
}
