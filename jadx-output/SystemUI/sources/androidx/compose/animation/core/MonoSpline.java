package androidx.compose.animation.core;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class MonoSpline {
    private final float[] slopeTemp;
    private final float[][] tangents;
    private final float[] timePoints;
    private final float[][] values;

    public MonoSpline(float[] fArr, float[][] fArr2, float f) {
        int i;
        int length = fArr.length;
        int i2 = 0;
        int length2 = fArr2[0].length;
        this.slopeTemp = new float[length2];
        int i3 = length - 1;
        float[][] fArr3 = new float[i3][];
        for (int i4 = 0; i4 < i3; i4++) {
            fArr3[i4] = new float[length2];
        }
        float[][] fArr4 = new float[length][];
        for (int i5 = 0; i5 < length; i5++) {
            fArr4[i5] = new float[length2];
        }
        for (int i6 = 0; i6 < length2; i6++) {
            int i7 = 0;
            while (i7 < i3) {
                int i8 = i7 + 1;
                float f2 = fArr[i8] - fArr[i7];
                float[] fArr5 = fArr3[i7];
                float f3 = (fArr2[i8][i6] - fArr2[i7][i6]) / f2;
                fArr5[i6] = f3;
                if (i7 == 0) {
                    fArr4[i7][i6] = f3;
                } else {
                    fArr4[i7][i6] = (fArr3[i7 - 1][i6] + f3) * 0.5f;
                }
                i7 = i8;
            }
            fArr4[i3][i6] = fArr3[length - 2][i6];
        }
        if (!Float.isNaN(f)) {
            for (int i9 = 0; i9 < length2; i9++) {
                float[] fArr6 = fArr3[length - 2];
                float f4 = (1.0f - f) * fArr6[i9];
                float[] fArr7 = fArr3[0];
                float f5 = (fArr7[i9] * f) + f4;
                fArr7[i9] = f5;
                fArr6[i9] = f5;
                fArr4[i3][i9] = f5;
                fArr4[0][i9] = f5;
            }
        }
        int i10 = 0;
        while (i10 < i3) {
            int i11 = i2;
            while (i11 < length2) {
                float f6 = fArr3[i10][i11];
                if (f6 == 0.0f) {
                    fArr4[i10][i11] = 0.0f;
                    fArr4[i10 + 1][i11] = 0.0f;
                    i = length2;
                } else {
                    float f7 = fArr4[i10][i11] / f6;
                    int i12 = i10 + 1;
                    float f8 = fArr4[i12][i11] / f6;
                    i = length2;
                    float fHypot = (float) Math.hypot(f7, f8);
                    if (fHypot > 9.0d) {
                        float f9 = 3.0f / fHypot;
                        float[] fArr8 = fArr4[i10];
                        float[] fArr9 = fArr3[i10];
                        fArr8[i11] = f7 * f9 * fArr9[i11];
                        fArr4[i12][i11] = f9 * f8 * fArr9[i11];
                    }
                }
                i11++;
                length2 = i;
            }
            i10++;
            i2 = 0;
        }
        this.timePoints = fArr;
        this.values = fArr2;
        this.tangents = fArr4;
    }

    public final void getPos(float f, AnimationVector animationVector, int i) {
        int i2;
        float[] fArr = this.timePoints;
        int length = fArr.length;
        int i3 = 0;
        float[] fArr2 = this.values[0];
        int length2 = fArr2.length;
        float f2 = fArr[0];
        if (f <= f2) {
            i2 = 0;
        } else {
            i2 = length - 1;
            if (f < fArr[i2]) {
                i2 = -1;
            }
        }
        if (i2 == -1) {
            int i4 = length - 1;
            int i5 = i;
            while (i5 < i4) {
                float[] fArr3 = this.timePoints;
                float f3 = fArr3[i5];
                if (f == f3) {
                    while (i3 < length2) {
                        animationVector.set$animation_core(this.values[i5][i3], i3);
                        i3++;
                    }
                    return;
                }
                int i6 = i5 + 1;
                float f4 = fArr3[i6];
                if (f < f4) {
                    float f5 = f4 - f3;
                    float f6 = (f - f3) / f5;
                    while (i3 < length2) {
                        float[][] fArr4 = this.values;
                        float f7 = fArr4[i5][i3];
                        float f8 = fArr4[i6][i3];
                        float[][] fArr5 = this.tangents;
                        float f9 = f6 * f6;
                        float f10 = f9 * f6;
                        animationVector.set$animation_core(MonoSpline$$ExternalSyntheticOutline0.m(f7, f8, (3.0f * f9) - (2.0f * f10), ((f10 - f9) * fArr5[i6][i3] * f5) + (((f6 - (2.0f * f9)) + f10) * fArr5[i5][i3] * f5) + f7), i3);
                        i3++;
                    }
                    return;
                }
                i5 = i6;
            }
            return;
        }
        float f11 = fArr[i2];
        float[] fArr6 = this.slopeTemp;
        int length3 = fArr2.length;
        int length4 = fArr.length - 1;
        float f12 = fArr[length4];
        if (f11 >= f2) {
            f2 = f11;
        }
        if (f2 <= f12) {
            f12 = f2;
        }
        if (fArr6.length >= length3) {
            int i7 = 0;
            while (true) {
                if (i7 >= length4) {
                    break;
                }
                float[] fArr7 = this.timePoints;
                int i8 = i7 + 1;
                float f13 = fArr7[i8];
                if (f12 <= f13) {
                    float f14 = fArr7[i7];
                    float f15 = f13 - f14;
                    float f16 = (f12 - f14) / f15;
                    for (int i9 = 0; i9 < length3; i9++) {
                        float[][] fArr8 = this.values;
                        float f17 = fArr8[i7][i9];
                        float f18 = fArr8[i8][i9];
                        float[][] fArr9 = this.tangents;
                        fArr6[i9] = MonoSplineKt.hermiteDifferential(f15, f16, f17, f18, fArr9[i7][i9], fArr9[i8][i9]) / f15;
                    }
                } else {
                    i7 = i8;
                }
            }
        }
        while (i3 < length2) {
            animationVector.set$animation_core(((f - this.timePoints[i2]) * this.slopeTemp[i3]) + this.values[i2][i3], i3);
            i3++;
        }
    }

    public final void getSlope(float f, AnimationVector animationVector, int i) {
        int i2;
        float[] fArr = this.timePoints;
        float[][] fArr2 = this.values;
        float[][] fArr3 = this.tangents;
        int length = fArr.length;
        int i3 = 0;
        int length2 = fArr2[0].length;
        if (f <= fArr[0]) {
            i2 = 0;
        } else {
            i2 = length - 1;
            if (f < fArr[i2]) {
                i2 = -1;
            }
        }
        if (i2 != -1) {
            float[] fArr4 = fArr3[i2];
            if (fArr4.length < length2) {
                return;
            }
            while (i3 < length2) {
                animationVector.set$animation_core(fArr4[i3], i3);
                i3++;
            }
            return;
        }
        int i4 = length - 1;
        int i5 = i;
        while (i5 < i4) {
            int i6 = i5 + 1;
            float f2 = fArr[i6];
            if (f <= f2) {
                float f3 = fArr[i5];
                float f4 = f2 - f3;
                float f5 = (f - f3) / f4;
                while (i3 < length2) {
                    animationVector.set$animation_core(MonoSplineKt.hermiteDifferential(f4, f5, fArr2[i5][i3], fArr2[i6][i3], fArr3[i5][i3], fArr3[i6][i3]) / f4, i3);
                    i3++;
                }
                return;
            }
            i5 = i6;
        }
    }
}
