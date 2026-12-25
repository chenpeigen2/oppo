package com.oplus.posteffect;

import android.graphics.Color;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class BlendParam {
    public int blendColorA;
    public int blendColorB;
    public int blendMode;
    public int fgBlendColorA;
    public int fgBlendColorB;
    public int fgBlendMode;

    public BlendParam(int i, int i2, int i3, int i4, int i5, int i6) {
        this.blendMode = i;
        this.blendColorA = i2;
        this.blendColorB = i3;
        this.fgBlendMode = i4;
        this.fgBlendColorA = i5;
        this.fgBlendColorB = i6;
    }

    public static /* synthetic */ BlendParam copy$default(BlendParam blendParam, int i, int i2, int i3, int i4, int i5) {
        int i6 = blendParam.blendMode;
        if ((i5 & 2) != 0) {
            i = blendParam.blendColorA;
        }
        int i7 = i;
        if ((i5 & 4) != 0) {
            i2 = blendParam.blendColorB;
        }
        int i8 = i2;
        int i9 = blendParam.fgBlendMode;
        if ((i5 & 16) != 0) {
            i3 = blendParam.fgBlendColorA;
        }
        int i10 = i3;
        if ((i5 & 32) != 0) {
            i4 = blendParam.fgBlendColorB;
        }
        return blendParam.copy(i6, i7, i8, i9, i10, i4);
    }

    public final BlendParam copy(int i, int i2, int i3, int i4, int i5, int i6) {
        return new BlendParam(i, i2, i3, i4, i5, i6);
    }

    public final void copyFrom(BlendParam blendParam) {
        this.blendMode = blendParam.blendMode;
        this.blendColorA = blendParam.blendColorA;
        this.blendColorB = blendParam.blendColorB;
        this.fgBlendMode = blendParam.fgBlendMode;
        this.fgBlendColorA = blendParam.fgBlendColorA;
        this.fgBlendColorB = blendParam.fgBlendColorB;
    }

    public boolean equals(Object obj) {
        if (obj instanceof BlendParam) {
            return !isDiffBlend((BlendParam) obj);
        }
        return false;
    }

    public final int getBlendColorA() {
        return this.blendColorA;
    }

    public final int getBlendColorB() {
        return this.blendColorB;
    }

    public final int getBlendMode() {
        return this.blendMode;
    }

    public final int getFgBlendColorA() {
        return this.fgBlendColorA;
    }

    public final int getFgBlendColorB() {
        return this.fgBlendColorB;
    }

    public final int getFgBlendMode() {
        return this.fgBlendMode;
    }

    public final int hashCode() {
        return Integer.hashCode(this.fgBlendColorB) + MonoSpline$$ExternalSyntheticOutline0.m(this.fgBlendColorA, MonoSpline$$ExternalSyntheticOutline0.m(this.fgBlendMode, MonoSpline$$ExternalSyntheticOutline0.m(this.blendColorB, MonoSpline$$ExternalSyntheticOutline0.m(this.blendColorA, Integer.hashCode(this.blendMode) * 31, 31), 31), 31), 31);
    }

    public final boolean isDiffBlend(BlendParam blendParam) {
        return (this.blendMode == blendParam.blendMode && this.blendColorA == blendParam.blendColorA && this.blendColorB == blendParam.blendColorB && this.fgBlendMode == blendParam.fgBlendMode && this.fgBlendColorA == blendParam.fgBlendColorA && this.fgBlendColorB == blendParam.fgBlendColorB) ? false : true;
    }

    public final void setBlendColorA(int i) {
        this.blendColorA = i;
    }

    public final void setBlendColorB(int i) {
        this.blendColorB = i;
    }

    public final void setBlendMode(int i) {
        this.blendMode = i;
    }

    public final void setFgBlendColorA(int i) {
        this.fgBlendColorA = i;
    }

    public final void setFgBlendColorB(int i) {
        this.fgBlendColorB = i;
    }

    public final void setFgBlendMode(int i) {
        this.fgBlendMode = i;
    }

    public final void setForegroundBlendParams(ForegroundBlurParam foregroundBlurParam) {
        this.fgBlendMode = foregroundBlurParam != null ? foregroundBlurParam.getBlendMode() : 0;
        this.fgBlendColorA = foregroundBlurParam != null ? foregroundBlurParam.getBlendColorA() : 0;
        this.fgBlendColorB = foregroundBlurParam != null ? foregroundBlurParam.getBlendColorB() : 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("BlendParam(blendMode=");
        sb.append(this.blendMode);
        sb.append(", blendColorA=");
        sb.append(this.blendColorA);
        sb.append(", blendColorB=");
        sb.append(this.blendColorB);
        sb.append(", fgBlendMode=");
        sb.append(this.fgBlendMode);
        sb.append(", fgBlendColorA=");
        sb.append(this.fgBlendColorA);
        sb.append(", fgBlendColorB=");
        return FloatList$$ExternalSyntheticOutline0.m(sb, this.fgBlendColorB, ')');
    }

    public final void writeToFloatArray(float[] fArr) {
        if (fArr.length != 30) {
            fArr[7] = this.blendMode;
            fArr[8] = Color.red(this.blendColorA) / 255.0f;
            fArr[9] = Color.green(this.blendColorA) / 255.0f;
            fArr[10] = Color.blue(this.blendColorA) / 255.0f;
            fArr[11] = Color.alpha(this.blendColorA) / 255.0f;
            fArr[12] = Color.red(this.blendColorB) / 255.0f;
            fArr[13] = Color.green(this.blendColorB) / 255.0f;
            fArr[14] = Color.blue(this.blendColorB) / 255.0f;
            fArr[15] = Color.alpha(this.blendColorB) / 255.0f;
            fArr[19] = this.fgBlendMode;
            fArr[20] = Color.red(this.fgBlendColorA) / 255.0f;
            fArr[21] = Color.green(this.fgBlendColorA) / 255.0f;
            fArr[22] = Color.blue(this.fgBlendColorA) / 255.0f;
            fArr[23] = Color.alpha(this.fgBlendColorA) / 255.0f;
            fArr[24] = Color.red(this.fgBlendColorB) / 255.0f;
            fArr[25] = Color.green(this.fgBlendColorB) / 255.0f;
            fArr[26] = Color.blue(this.fgBlendColorB) / 255.0f;
            fArr[27] = Color.alpha(this.fgBlendColorB) / 255.0f;
        }
    }

    public /* synthetic */ BlendParam() {
        this(0, 0, 0, 0, 0, 0);
    }
}
