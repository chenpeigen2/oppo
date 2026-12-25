package androidx.compose.ui.graphics;

import androidx.appcompat.graphics.drawable.DrawerArrowDrawable$$ExternalSyntheticOutline0;
import androidx.collection.FloatFloatPair;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.ui.util.MathHelpersKt;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class BezierKt {
    public static final long computeCubicVerticalBounds(float f, float f2, float f3, float f4, float[] fArr, int i) {
        float f5 = (f2 - f) * 3.0f;
        float f6 = (f3 - f2) * 3.0f;
        float f7 = (f4 - f3) * 3.0f;
        int iFindQuadraticRoots = findQuadraticRoots(f5, f6, f7, i, fArr);
        float f8 = (f6 - f5) * 2.0f;
        int iWriteValidRootInUnitRange = writeValidRootInUnitRange((-f8) / (((f7 - f6) * 2.0f) - f8), i + iFindQuadraticRoots, fArr) + iFindQuadraticRoots;
        float fMin = Math.min(f, f4);
        float fMax = Math.max(f, f4);
        for (int i2 = 0; i2 < iWriteValidRootInUnitRange; i2++) {
            float fEvaluateCubic = evaluateCubic(f, f2, f3, f4, fArr[i2]);
            fMin = Math.min(fMin, fEvaluateCubic);
            fMax = Math.max(fMax, fEvaluateCubic);
        }
        return FloatFloatPair.m25constructorimpl(fMin, fMax);
    }

    public static final long computeHorizontalBounds(PathSegment pathSegment, float[] fArr, int i) {
        float fM;
        int iFindDerivativeRoots = findDerivativeRoots(pathSegment, true, fArr, i);
        float fMin = Math.min(pathSegment.getPoints()[0], getEndX(pathSegment));
        float fMax = Math.max(pathSegment.getPoints()[0], getEndX(pathSegment));
        for (int i2 = 0; i2 < iFindDerivativeRoots; i2++) {
            float f = fArr[i2];
            float[] points = pathSegment.getPoints();
            int iOrdinal = pathSegment.getType().ordinal();
            if (iOrdinal == 0) {
                fM = points[0];
            } else if (iOrdinal != 1) {
                fM = iOrdinal != 2 ? iOrdinal != 4 ? Float.NaN : evaluateCubic(points[0], points[2], points[4], points[6], f) : evaluateQuadratic(points[0], points[2], points[4], f);
            } else {
                float f2 = points[0];
                fM = DrawerArrowDrawable$$ExternalSyntheticOutline0.m(points[2], f2, f, f2);
            }
            fMin = Math.min(fMin, fM);
            fMax = Math.max(fMax, fM);
        }
        return FloatFloatPair.m25constructorimpl(fMin, fMax);
    }

    public static final long computeVerticalBounds(PathSegment pathSegment, float[] fArr, int i) {
        int iFindDerivativeRoots = findDerivativeRoots(pathSegment, false, fArr, i);
        float fMin = Math.min(pathSegment.getPoints()[1], getEndY(pathSegment));
        float fMax = Math.max(pathSegment.getPoints()[1], getEndY(pathSegment));
        for (int i2 = 0; i2 < iFindDerivativeRoots; i2++) {
            float fEvaluateY = evaluateY(pathSegment, fArr[i2]);
            fMin = Math.min(fMin, fEvaluateY);
            fMax = Math.max(fMax, fEvaluateY);
        }
        return FloatFloatPair.m25constructorimpl(fMin, fMax);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01a5 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final int cubicWinding(float[] r20, float r21, float r22, float[] r23, float[] r24) {
        /*
            Method dump skipped, instructions count: 422
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.graphics.BezierKt.cubicWinding(float[], float, float, float[], float[]):int");
    }

    public static final float evaluateCubic(float f, float f2, float f3, float f4, float f5) {
        float f6 = (((f2 - f3) * 3.0f) + f4) - f;
        return (((((f6 * f5) + (((f3 - (2.0f * f2)) + f) * 3.0f)) * f5) + ((f2 - f) * 3.0f)) * f5) + f;
    }

    public static final float evaluateQuadratic(float f, float f2, float f3, float f4) {
        return (((((f3 - (f2 * 2.0f)) + f) * f4) + ((f2 - f) * 2.0f)) * f4) + f;
    }

    public static final float evaluateY(PathSegment pathSegment, float f) {
        float[] points = pathSegment.getPoints();
        int iOrdinal = pathSegment.getType().ordinal();
        if (iOrdinal == 0) {
            return points[1];
        }
        if (iOrdinal == 1) {
            float f2 = points[1];
            return DrawerArrowDrawable$$ExternalSyntheticOutline0.m(points[3], f2, f, f2);
        }
        if (iOrdinal == 2) {
            return evaluateQuadratic(points[1], points[3], points[5], f);
        }
        if (iOrdinal != 4) {
            return Float.NaN;
        }
        return evaluateCubic(points[1], points[3], points[5], points[7], f);
    }

    public static final int findDerivativeRoots(PathSegment pathSegment, boolean z, float[] fArr, int i) {
        int i2 = !z ? 1 : 0;
        float[] points = pathSegment.getPoints();
        int iOrdinal = pathSegment.getType().ordinal();
        if (iOrdinal == 2) {
            float f = points[i2 + 2];
            float f2 = (f - points[i2]) * 2.0f;
            return writeValidRootInUnitRange((-f2) / (((points[i2 + 4] - f) * 2.0f) - f2), i, fArr);
        }
        if (iOrdinal != 4) {
            return 0;
        }
        float f3 = points[i2 + 2];
        float f4 = (f3 - points[i2]) * 3.0f;
        float f5 = points[i2 + 4];
        float f6 = (f5 - f3) * 3.0f;
        float f7 = (points[i2 + 6] - f5) * 3.0f;
        int iFindQuadraticRoots = findQuadraticRoots(f4, f6, f7, i, fArr);
        float f8 = (f6 - f4) * 2.0f;
        return writeValidRootInUnitRange((-f8) / (((f7 - f6) * 2.0f) - f8), i + iFindQuadraticRoots, fArr) + iFindQuadraticRoots;
    }

    public static final float findFirstCubicRoot(float f, float f2, float f3, float f4) {
        float f5;
        float f6;
        double d = f;
        double d2 = ((d - (f2 * 2.0d)) + f3) * 3.0d;
        double d3 = (f2 - f) * 3.0d;
        double d4 = ((f2 - f3) * 3.0d) + (-f) + f4;
        if (Math.abs(d4 - 0.0d) < 1.0E-7d) {
            if (Math.abs(d2 - 0.0d) < 1.0E-7d) {
                if (Math.abs(d3 - 0.0d) < 1.0E-7d) {
                    return Float.NaN;
                }
                float f7 = (float) ((-d) / d3);
                f5 = f7 >= 0.0f ? f7 : 0.0f;
                f6 = f5 <= 1.0f ? f5 : 1.0f;
                if (Math.abs(f6 - f7) > 1.05E-6f) {
                    return Float.NaN;
                }
                return f6;
            }
            double dSqrt = Math.sqrt((d3 * d3) - ((4.0d * d2) * d));
            double d5 = d2 * 2.0d;
            float f8 = (float) ((dSqrt - d3) / d5);
            float f9 = f8 < 0.0f ? 0.0f : f8;
            if (f9 > 1.0f) {
                f9 = 1.0f;
            }
            if (Math.abs(f9 - f8) > 1.05E-6f) {
                f9 = Float.NaN;
            }
            if (!Float.isNaN(f9)) {
                return f9;
            }
            float f10 = (float) (((-d3) - dSqrt) / d5);
            f5 = f10 >= 0.0f ? f10 : 0.0f;
            f6 = f5 <= 1.0f ? f5 : 1.0f;
            if (Math.abs(f6 - f10) > 1.05E-6f) {
                return Float.NaN;
            }
            return f6;
        }
        double d6 = d2 / d4;
        double d7 = d3 / d4;
        double d8 = d / d4;
        double dM = MonoSpline$$ExternalSyntheticOutline0.m(d6, d6, d7 * 3.0d, 9.0d);
        double d9 = ((d8 * 27.0d) + ((((d6 * 2.0d) * d6) * d6) - ((d6 * 9.0d) * d7))) / 54.0d;
        double d10 = dM * dM * dM;
        double d11 = (d9 * d9) + d10;
        double d12 = d6 / 3.0d;
        if (d11 >= 0.0d) {
            if (d11 != 0.0d) {
                double dSqrt2 = Math.sqrt(d11);
                float fFastCbrt = (float) ((MathHelpersKt.fastCbrt((float) ((-d9) + dSqrt2)) - MathHelpersKt.fastCbrt((float) (d9 + dSqrt2))) - d12);
                f5 = fFastCbrt >= 0.0f ? fFastCbrt : 0.0f;
                f6 = f5 <= 1.0f ? f5 : 1.0f;
                if (Math.abs(f6 - fFastCbrt) > 1.05E-6f) {
                    return Float.NaN;
                }
                return f6;
            }
            float f11 = -MathHelpersKt.fastCbrt((float) d9);
            float f12 = (float) d12;
            float f13 = (2.0f * f11) - f12;
            float f14 = f13 < 0.0f ? 0.0f : f13;
            if (f14 > 1.0f) {
                f14 = 1.0f;
            }
            if (Math.abs(f14 - f13) > 1.05E-6f) {
                f14 = Float.NaN;
            }
            if (!Float.isNaN(f14)) {
                return f14;
            }
            float f15 = (-f11) - f12;
            f5 = f15 >= 0.0f ? f15 : 0.0f;
            f6 = f5 <= 1.0f ? f5 : 1.0f;
            if (Math.abs(f6 - f15) > 1.05E-6f) {
                return Float.NaN;
            }
            return f6;
        }
        double dSqrt3 = Math.sqrt(-d10);
        double d13 = (-d9) / dSqrt3;
        if (d13 < -1.0d) {
            d13 = -1.0d;
        }
        if (d13 > 1.0d) {
            d13 = 1.0d;
        }
        double dAcos = Math.acos(d13);
        double dFastCbrt = MathHelpersKt.fastCbrt((float) dSqrt3) * 2.0f;
        float fCos = (float) ((Math.cos(dAcos / 3.0d) * dFastCbrt) - d12);
        float f16 = fCos < 0.0f ? 0.0f : fCos;
        if (f16 > 1.0f) {
            f16 = 1.0f;
        }
        if (Math.abs(f16 - fCos) > 1.05E-6f) {
            f16 = Float.NaN;
        }
        if (!Float.isNaN(f16)) {
            return f16;
        }
        float fCos2 = (float) ((Math.cos((6.283185307179586d + dAcos) / 3.0d) * dFastCbrt) - d12);
        float f17 = fCos2 < 0.0f ? 0.0f : fCos2;
        if (f17 > 1.0f) {
            f17 = 1.0f;
        }
        if (Math.abs(f17 - fCos2) > 1.05E-6f) {
            f17 = Float.NaN;
        }
        if (!Float.isNaN(f17)) {
            return f17;
        }
        float fCos3 = (float) ((Math.cos((dAcos + 12.566370614359172d) / 3.0d) * dFastCbrt) - d12);
        f5 = fCos3 >= 0.0f ? fCos3 : 0.0f;
        f6 = f5 <= 1.0f ? f5 : 1.0f;
        if (Math.abs(f6 - fCos3) > 1.05E-6f) {
            return Float.NaN;
        }
        return f6;
    }

    public static final float findFirstRoot(PathSegment pathSegment, float f) {
        float f2;
        float f3;
        float[] points = pathSegment.getPoints();
        switch (pathSegment.getType().ordinal()) {
            case 0:
                return Float.NaN;
            case 1:
                float f4 = points[0] - f;
                float f5 = (-f4) / ((points[2] - f) - f4);
                f2 = f5 >= 0.0f ? f5 : 0.0f;
                f3 = f2 <= 1.0f ? f2 : 1.0f;
                if (Math.abs(f3 - f5) > 1.05E-6f) {
                    return Float.NaN;
                }
                return f3;
            case 2:
                double d = points[0] - f;
                double d2 = points[2] - f;
                double d3 = points[4] - f;
                double d4 = d2 * 2.0d;
                double d5 = (d - d4) + d3;
                if (d5 != 0.0d) {
                    double d6 = -Math.sqrt((d2 * d2) - (d3 * d));
                    double d7 = (-d) + d2;
                    float f6 = (float) ((-(d6 + d7)) / d5);
                    float f7 = f6 < 0.0f ? 0.0f : f6;
                    if (f7 > 1.0f) {
                        f7 = 1.0f;
                    }
                    if (Math.abs(f7 - f6) > 1.05E-6f) {
                        f7 = Float.NaN;
                    }
                    if (!Float.isNaN(f7)) {
                        return f7;
                    }
                    float f8 = (float) ((d6 - d7) / d5);
                    f2 = f8 >= 0.0f ? f8 : 0.0f;
                    f3 = f2 <= 1.0f ? f2 : 1.0f;
                    if (Math.abs(f3 - f8) <= 1.05E-6f) {
                        return f3;
                    }
                } else if (d2 != d3) {
                    float f9 = (float) ((d4 - d3) / (d4 - (d3 * 2.0d)));
                    f2 = f9 >= 0.0f ? f9 : 0.0f;
                    f3 = f2 <= 1.0f ? f2 : 1.0f;
                    if (Math.abs(f3 - f9) <= 1.05E-6f) {
                        return f3;
                    }
                }
                return Float.NaN;
            case 3:
                return Float.NaN;
            case 4:
                return findFirstCubicRoot(points[0] - f, points[2] - f, points[4] - f, points[6] - f);
            case 5:
            case 6:
                return Float.NaN;
            default:
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return 0.0f;
        }
    }

    public static final int findQuadraticRoots(float f, float f2, float f3, int i, float[] fArr) {
        double d = f;
        double d2 = f2;
        double d3 = f3;
        double d4 = d2 * 2.0d;
        double d5 = (d - d4) + d3;
        if (d5 == 0.0d) {
            if (d2 == d3) {
                return 0;
            }
            return writeValidRootInUnitRange((float) ((d4 - d3) / (d4 - (d3 * 2.0d))), i, fArr);
        }
        double d6 = -Math.sqrt((d2 * d2) - (d3 * d));
        double d7 = (-d) + d2;
        int iWriteValidRootInUnitRange = writeValidRootInUnitRange((float) ((-(d6 + d7)) / d5), i, fArr);
        int iWriteValidRootInUnitRange2 = writeValidRootInUnitRange((float) ((d6 - d7) / d5), i + iWriteValidRootInUnitRange, fArr) + iWriteValidRootInUnitRange;
        if (iWriteValidRootInUnitRange2 <= 1) {
            return iWriteValidRootInUnitRange2;
        }
        float f4 = fArr[i];
        int i2 = i + 1;
        float f5 = fArr[i2];
        if (f4 <= f5) {
            return f4 == f5 ? iWriteValidRootInUnitRange2 - 1 : iWriteValidRootInUnitRange2;
        }
        fArr[i] = f5;
        fArr[i2] = f4;
        return iWriteValidRootInUnitRange2;
    }

    public static final float getEndX(PathSegment pathSegment) {
        float[] points = pathSegment.getPoints();
        int iOrdinal = pathSegment.getType().ordinal();
        return points[iOrdinal != 1 ? (iOrdinal == 2 || iOrdinal == 3) ? (char) 4 : iOrdinal != 4 ? (char) 0 : (char) 6 : (char) 2];
    }

    public static final float getEndY(PathSegment pathSegment) {
        float[] points = pathSegment.getPoints();
        int iOrdinal = pathSegment.getType().ordinal();
        return points[iOrdinal != 1 ? (iOrdinal == 2 || iOrdinal == 3) ? (char) 5 : iOrdinal != 4 ? (char) 0 : (char) 7 : (char) 3];
    }

    public static final int lineWinding(float[] fArr, float f, float f2) {
        int i;
        float f3;
        if (fArr.length < 4) {
            return 0;
        }
        float f4 = fArr[0];
        float f5 = fArr[1];
        float f6 = fArr[2];
        float f7 = fArr[3];
        float f8 = f7 - f5;
        if (f5 > f7) {
            i = -1;
            f3 = f5;
        } else {
            i = 1;
            f3 = f7;
            f7 = f5;
        }
        if (f2 < f7 || f2 >= f3) {
            return 0;
        }
        float fM = MonoSpline$$ExternalSyntheticOutline0.m(f, f4, f8, (f2 - f5) * (f6 - f4));
        if (fM == 0.0f || ((int) Math.signum(fM)) == i) {
            return 0;
        }
        return i;
    }

    public static final int monotonicQuadraticWinding(float[] fArr, int i, float[] fArr2, float f, float f2) {
        int i2;
        float f3;
        float f4;
        float f5 = fArr[i + 1];
        float f6 = fArr[i + 5];
        if (f5 > f6) {
            i2 = -1;
            f4 = f5;
            f3 = f6;
        } else {
            i2 = 1;
            f3 = f5;
            f4 = f6;
        }
        if (f2 >= f3 && f2 < f4) {
            float f7 = fArr[i + 3];
            float fEvaluateQuadratic = findQuadraticRoots((f5 - (f7 * 2.0f)) + f6, (f7 - f5) * 2.0f, f5 - f2, 0, fArr2) == 0 ? fArr[(1 - i2) * 2] : evaluateQuadratic(fArr[0], fArr[2], fArr[4], fArr2[0]);
            if ((Math.abs(fEvaluateQuadratic - f) >= 1.05E-6f || (f == fArr[4] && f2 == f6)) && fEvaluateQuadratic < f) {
                return i2;
            }
        }
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0078  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final int quadraticWinding(float[] r20, float r21, float r22, float[] r23, float[] r24) {
        /*
            Method dump skipped, instructions count: 256
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.graphics.BezierKt.quadraticWinding(float[], float, float, float[], float[]):int");
    }

    public static final int writeValidRootInUnitRange(float f, int i, float[] fArr) {
        float f2 = f >= 0.0f ? f : 0.0f;
        if (f2 > 1.0f) {
            f2 = 1.0f;
        }
        if (Math.abs(f2 - f) > 1.05E-6f) {
            f2 = Float.NaN;
        }
        fArr[i] = f2;
        return !Float.isNaN(f2) ? 1 : 0;
    }
}
