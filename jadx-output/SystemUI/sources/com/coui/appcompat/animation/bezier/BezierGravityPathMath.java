package com.coui.appcompat.animation.bezier;

import android.graphics.PointF;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class BezierGravityPathMath {
    public static final BezierGravityPathMath INSTANCE = new BezierGravityPathMath();

    public static final float adaptiveGravityPx(float f, float f2, float f3, BezierGravityConfig bezierGravityConfig) {
        float dMin = bezierGravityConfig.getDMin();
        float dMax = bezierGravityConfig.getDMax();
        float gMax = bezierGravityConfig.getGMax();
        float f4 = dMax - dMin;
        float fCoerceIn = 1.0f;
        if (f4 > 1.0E-4f) {
            fCoerceIn = RangesKt___RangesKt.coerceIn((f3 - dMin) / f4, 0.0f, 1.0f);
        } else if (f3 <= dMin) {
            fCoerceIn = 0.0f;
        }
        float fAbs = Math.abs(f);
        float fAbs2 = Math.abs(f2);
        return gMax * fCoerceIn * (Math.min(fAbs, fAbs2) / (Math.max(fAbs, fAbs2) + 1.0E-4f));
    }

    public static final BezierGravityPathGeometry controlPoints(BezierGravityEndpoints bezierGravityEndpoints, BezierGravityConfig bezierGravityConfig, float f, float f2) {
        float ax = bezierGravityEndpoints.getAx();
        float ay = bezierGravityEndpoints.getAy();
        float bx = bezierGravityEndpoints.getBx();
        float by = bezierGravityEndpoints.getBy();
        float f3 = bx - ax;
        float f4 = by - ay;
        float fSqrt = (float) Math.sqrt((f4 * f4) + (f3 * f3));
        float f5 = 1.0f;
        if (fSqrt < 1.0f) {
            return new BezierGravityPathGeometry(ax, ay, ax, ay, bx, by, bx, by);
        }
        BezierPathControlT bezierPathControlTNormalizePathTParameters = normalizePathTParameters(f, f2);
        float effectiveP1T = bezierPathControlTNormalizePathTParameters.getEffectiveP1T();
        float effectiveP2T = bezierPathControlTNormalizePathTParameters.getEffectiveP2T();
        float fAdaptiveGravityPx = adaptiveGravityPx(f3, f4, fSqrt, bezierGravityConfig);
        float f6 = 1.0f / fSqrt;
        float f7 = (-f4) * f6;
        float f8 = f6 * f3;
        float f9 = 0.0f;
        if (f8 < 0.0f) {
            f7 = -f7;
            f8 = -f8;
        }
        if (Math.abs(f8) >= 0.001f) {
            f5 = f8;
            f9 = f7;
        }
        float f10 = f9 * fAdaptiveGravityPx;
        float f11 = fAdaptiveGravityPx * f5;
        return new BezierGravityPathGeometry(ax, ay, (effectiveP1T * f3) + ax + f10, (effectiveP1T * f4) + ay + f11, (f3 * effectiveP2T) + ax + f10, (effectiveP2T * f4) + ay + f11, bx, by);
    }

    public static final BezierPathControlT normalizePathTParameters(float f, float f2) {
        float fCoerceIn = RangesKt___RangesKt.coerceIn(f, 0.05f, 0.95f);
        float fCoerceIn2 = RangesKt___RangesKt.coerceIn(f2, 0.05f, 0.95f);
        if (fCoerceIn <= fCoerceIn2) {
            fCoerceIn2 = fCoerceIn;
            fCoerceIn = fCoerceIn2;
        }
        if (fCoerceIn - fCoerceIn2 < 0.08f) {
            float fCoerceIn3 = RangesKt___RangesKt.coerceIn((fCoerceIn2 + fCoerceIn) * 0.5f, 0.09f, 0.90999997f);
            float fCoerceIn4 = RangesKt___RangesKt.coerceIn(fCoerceIn3 - 0.04f, 0.05f, 0.95f);
            fCoerceIn = RangesKt___RangesKt.coerceIn(fCoerceIn3 + 0.04f, 0.05f, 0.95f);
            fCoerceIn2 = fCoerceIn4;
        }
        return new BezierPathControlT(fCoerceIn2, fCoerceIn);
    }

    public static final PointF pointOnBezier(float f, BezierGravityPathGeometry bezierGravityPathGeometry, PointF pointF) {
        float f2 = 1.0f - f;
        float f3 = f2 * f2;
        float f4 = f * f;
        float f5 = f3 * f2;
        float f6 = f4 * f;
        float f7 = f3 * 3.0f * f;
        float f8 = f2 * 3.0f * f4;
        pointF.x = (bezierGravityPathGeometry.getBx() * f6) + (bezierGravityPathGeometry.getP2x() * f8) + (bezierGravityPathGeometry.getP1x() * f7) + (bezierGravityPathGeometry.getAx() * f5);
        pointF.y = (bezierGravityPathGeometry.getBy() * f6) + (bezierGravityPathGeometry.getP2y() * f8) + (bezierGravityPathGeometry.getP1y() * f7) + (bezierGravityPathGeometry.getAy() * f5);
        return pointF;
    }

    public static final PointF pointOnBezier(float f, BezierGravityPathGeometry bezierGravityPathGeometry) {
        return pointOnBezier(f, bezierGravityPathGeometry, new PointF());
    }
}
